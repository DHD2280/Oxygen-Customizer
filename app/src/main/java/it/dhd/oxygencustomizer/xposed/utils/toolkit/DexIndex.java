package it.dhd.oxygencustomizer.xposed.utils.toolkit;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class DexIndex {

    private static final int CLASS_DEF_SIZE = 32;

    public record MethodRef(String className, String methodName) {
    }

    private final List<Dex> mDexes = new ArrayList<>();

    public static DexIndex open(String dexPath) throws IOException {
        DexIndex index = new DexIndex();
        for (String path : dexPath.split(File.pathSeparator)) {
            if (!new File(path).isFile()) continue;
            try (ZipFile zip = new ZipFile(path)) {
                for (int i = 1; ; i++) {
                    ZipEntry entry = zip.getEntry(i == 1 ? "classes.dex" : "classes" + i + ".dex");
                    if (entry == null) break;
                    try (InputStream in = zip.getInputStream(entry)) {
                        index.mDexes.add(new Dex(readFully(in, (int) entry.getSize())));
                    }
                }
            }
        }
        return index;
    }

    public List<String> findImplementers(String interfaceName) {
        Set<String> found = new LinkedHashSet<>();
        for (Dex dex : mDexes) dex.collectImplementers(descriptor(interfaceName), found);
        return classNames(found);
    }

    public List<MethodRef> findMethods(String returnType, String... parameterTypes) {
        Set<MethodRef> found = new LinkedHashSet<>();
        for (Dex dex : mDexes) dex.collectMethods(returnType, Arrays.asList(parameterTypes), found);
        return new ArrayList<>(found);
    }

    public List<String> findFieldOwners(String fieldClassName) {
        Set<String> found = new LinkedHashSet<>();
        for (Dex dex : mDexes) dex.collectFieldOwners(descriptor(fieldClassName), found);
        return classNames(found);
    }

    public static String descriptor(String className) {
        return "L" + className.replace('.', '/') + ";";
    }

    private static String className(String descriptor) {
        return descriptor.substring(1, descriptor.length() - 1).replace('/', '.');
    }

    private static List<String> classNames(Set<String> descriptors) {
        List<String> names = new ArrayList<>(descriptors.size());
        for (String descriptor : descriptors) names.add(className(descriptor));
        return names;
    }

    private static byte[] readFully(InputStream in, int size) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream(Math.max(size, 1024));
        byte[] buffer = new byte[65536];
        int read;
        while ((read = in.read(buffer)) != -1) out.write(buffer, 0, read);
        return out.toByteArray();
    }

    private static class Dex {

        private final ByteBuffer mData;
        private final int mStringIds;
        private final int mTypeCount;
        private final int mTypeIds;
        private final int mProtoCount;
        private final int mProtoIds;
        private final int mFieldCount;
        private final int mFieldIds;
        private final int mMethodCount;
        private final int mMethodIds;
        private final int mClassCount;
        private final int mClassDefs;

        Dex(byte[] bytes) {
            mData = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN);
            mStringIds = mData.getInt(60);
            mTypeCount = mData.getInt(64);
            mTypeIds = mData.getInt(68);
            mProtoCount = mData.getInt(72);
            mProtoIds = mData.getInt(76);
            mFieldCount = mData.getInt(80);
            mFieldIds = mData.getInt(84);
            mMethodCount = mData.getInt(88);
            mMethodIds = mData.getInt(92);
            mClassCount = mData.getInt(96);
            mClassDefs = mData.getInt(100);
        }

        void collectImplementers(String descriptor, Set<String> out) {
            int target = typeIndex(descriptor);
            if (target < 0) return;
            for (int i = 0; i < mClassCount; i++) {
                int def = mClassDefs + i * CLASS_DEF_SIZE;
                for (int type : typeList(mData.getInt(def + 12))) {
                    if (type == target) {
                        out.add(type(mData.getInt(def)));
                        break;
                    }
                }
            }
        }

        void collectMethods(String returnType, List<String> parameterTypes, Set<MethodRef> out) {
            for (int proto = 0; proto < mProtoCount; proto++) {
                int id = mProtoIds + proto * 12;
                int[] parameters = typeList(mData.getInt(id + 8));
                if (parameters.length != parameterTypes.size()) continue;
                if (!returnType.equals(type(mData.getInt(id + 4)))) continue;
                boolean matches = true;
                for (int i = 0; matches && i < parameters.length; i++) {
                    matches = parameterTypes.get(i).equals(type(parameters[i]));
                }
                if (!matches) continue;
                for (int method = 0; method < mMethodCount; method++) {
                    int methodId = mMethodIds + method * 8;
                    if (unsignedShort(methodId + 2) != proto) continue;
                    out.add(new MethodRef(className(type(unsignedShort(methodId))), string(mData.getInt(methodId + 4))));
                }
            }
        }

        void collectFieldOwners(String descriptor, Set<String> out) {
            int target = typeIndex(descriptor);
            if (target < 0) return;
            for (int i = 0; i < mFieldCount; i++) {
                int field = mFieldIds + i * 8;
                if (unsignedShort(field + 2) == target) out.add(type(unsignedShort(field)));
            }
        }

        private int typeIndex(String descriptor) {
            for (int i = 0; i < mTypeCount; i++) {
                if (descriptor.equals(type(i))) return i;
            }
            return -1;
        }

        private int[] typeList(int offset) {
            if (offset == 0) return new int[0];
            int[] types = new int[mData.getInt(offset)];
            for (int i = 0; i < types.length; i++) types[i] = unsignedShort(offset + 4 + i * 2);
            return types;
        }

        private String type(int index) {
            return string(mData.getInt(mTypeIds + index * 4));
        }

        private String string(int index) {
            int start = mData.getInt(mStringIds + index * 4);
            while (mData.get(start++) < 0) ;
            int end = start;
            while (mData.get(end) != 0) end++;
            return new String(mData.array(), start, end - start, StandardCharsets.UTF_8);
        }

        private int unsignedShort(int offset) {
            return mData.getShort(offset) & 0xFFFF;
        }
    }
}
