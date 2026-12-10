package it.dhd.oxygencustomizer.utils;

import static it.dhd.oxygencustomizer.OxygenCustomizer.getAppContext;
import static it.dhd.oxygencustomizer.utils.ModuleConstants.TEMP_MODULE_DIR;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.database.Cursor;
import android.net.Uri;
import android.provider.OpenableColumns;
import android.util.Log;

import androidx.activity.result.ActivityResultLauncher;

import com.topjohnwu.superuser.Shell;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {

    public static final String DATA_DIR = getAppContext().getFilesDir().toString();

    public static void copyAssets(String assetFolder) throws IOException {
        cleanDir(assetFolder);
        createDir(assetFolder);
        copyFileOrDirectory(getAppContext(), assetFolder, DATA_DIR + "/" + assetFolder);
    }

    public static void cleanDir(String dirName) {
        Shell.cmd("rm -rf " + DATA_DIR + "/" + dirName).exec();
    }

    private static void createDir(String dirName) {
        File new_folder = new File(DATA_DIR + "/" + dirName + "/");
        new_folder.mkdirs();
    }

    public static void extractBanner() {
        AssetManager assetManager = getAppContext().getAssets();
        try (InputStream in = assetManager.open("banner.png");
             OutputStream out = new FileOutputStream(TEMP_MODULE_DIR + "/banner.png")) {

            byte[] buffer = new byte[8192];
            int read;
            while ((read = in.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
            out.flush();
        } catch (IOException e) {
            Log.e("OxygenCustomizer", "Failed to extract banner.png", e);
        }
    }

    private static void copyFileOrDirectory(Context context, String dirName, String outPath) throws IOException {
        String[] srcFiles = context.getAssets().list(dirName);
        if (srcFiles == null) return;

        for (String srcFileName : srcFiles) {
            String outFileName = outPath + File.separator + srcFileName;
            String inFileName = dirName + File.separator + srcFileName;
            if (dirName.equals("")) {
                inFileName = srcFileName;
            }
            try {
                InputStream inputStream = context.getAssets().open(inFileName);
                copyAndClose(inputStream, Files.newOutputStream(Paths.get(outFileName)));
            } catch (IOException e) {
                new File(outFileName).mkdir();
                copyFileOrDirectory(context, inFileName, outFileName);
            }
        }
    }

    public static void closeQuietly(AutoCloseable autoCloseable) {
        try {
            if (autoCloseable != null) {
                autoCloseable.close();
            }
        } catch (Exception ignored) {
        }
    }

    public static void copyAndClose(InputStream input, OutputStream output) throws IOException {
        copy(input, output);
        closeQuietly(input);
        closeQuietly(output);
    }

    public static void copy(InputStream input, OutputStream output) throws IOException {
        byte[] buffer = new byte[1024];
        int n = 0;
        while (-1 != (n = input.read(buffer))) {
            output.write(buffer, 0, n);
        }
    }

    public static String getRealPath(Object obj) {
        if (obj instanceof Intent) {
            return getRealPathFromURI(((Intent) obj).getData());
        } else if (obj instanceof Uri) {
            return getRealPathFromURI((Uri) obj);
        } else {
            throw new IllegalArgumentException("Object must be an Intent or Uri");
        }
    }

    private static String getRealPathFromURI(Uri uri) {
        File file;
        try {
            @SuppressLint("Recycle") Cursor returnCursor = getAppContext().getContentResolver().query(uri, null, null, null, null);

            if (returnCursor == null) return null;

            int nameIndex = returnCursor.getColumnIndex(OpenableColumns.DISPLAY_NAME);
            returnCursor.moveToFirst();
            String name = returnCursor.getString(nameIndex);
            file = new File(getAppContext().getFilesDir(), name);
            @SuppressLint("Recycle") InputStream inputStream = getAppContext().getContentResolver().openInputStream(uri);
            FileOutputStream outputStream = new FileOutputStream(file);
            int read;
            int maxBufferSize = 1024 * 1024;

            if (inputStream == null) return null;

            int bytesAvailable = inputStream.available();
            int bufferSize = Math.min(bytesAvailable, maxBufferSize);
            final byte[] buffers = new byte[bufferSize];
            while ((read = inputStream.read(buffers)) != -1) {
                outputStream.write(buffers, 0, read);
            }
            inputStream.close();
            outputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        return file.getPath();
    }

    public static boolean moveToOCHiddenDir(String source, String destination) {
        try {
            File target = new File(destination);
            File parent = target.getParentFile();
            if (parent != null && !parent.isDirectory() && !parent.mkdirs()) throw new IOException();
            Files.move(Paths.get(source), target.toPath(), StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (Throwable ignored) {
        }
        return Shell.cmd(
                new String[]{
                        "mkdir -p " + Constants.XPOSED_RESOURCE_TEMP_DIR,
                        "rm -f \"" + destination + "\"",
                        "mv -f \"" + source + "\" \"" + destination + "\""}
                ).exec().isSuccess();
    }

    public static int saveQsShowcasePhotos(Intent data) {
        List<String> paths = new ArrayList<>();
        ClipData clipData = data.getClipData();
        if (clipData != null) {
            for (int i = 0; i < clipData.getItemCount(); i++) {
                String path = getRealPath(clipData.getItemAt(i).getUri());
                if (path != null) paths.add(path);
            }
        } else if (data.getData() != null) {
            String path = getRealPath(data.getData());
            if (path != null) paths.add(path);
        }
        if (paths.isEmpty()) return 0;
        File[] old = new File(Constants.XPOSED_RESOURCE_TEMP_DIR).listFiles((dir, name) ->
                name.startsWith("qs_photo_") && name.endsWith(".png"));
        if (old != null) {
            for (File file : old) {
                if (!file.delete()) Shell.cmd("rm -f \"" + file.getAbsolutePath() + "\"").exec();
            }
        }
        int count = 0;
        for (String path : paths) {
            if (moveToOCHiddenDir(path, String.format(Constants.QS_PHOTO_SHOWCASE_FILES, count))) count++;
        }
        return count;
    }

    public static void launchFilePicker(ActivityResultLauncher<Intent> launcher, String type) {
        launchFilePicker(launcher, type, false);
    }

    public static void launchFilePicker(ActivityResultLauncher<Intent> launcher, String type, boolean allowMultiple) {
        Intent chooseFile = new Intent(Intent.ACTION_GET_CONTENT);
        chooseFile.addCategory(Intent.CATEGORY_OPENABLE);
        chooseFile.setType(type);
        chooseFile.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, allowMultiple);
        launcher.launch(chooseFile);
    }
}
