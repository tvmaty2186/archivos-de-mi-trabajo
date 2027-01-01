package com.mbridge.msdk.foundation.tools;

import com.applovin.shadow.okio.Utf8;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.js1;
import defpackage.zg0;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class FastKV {
    static final int ASYNC_BLOCKING = 1;
    private static final String A_SUFFIX = ".kva";
    private static final int BASE_GC_BYTES_THRESHOLD = 4096;
    private static final int BASE_GC_KEYS_THRESHOLD = 80;
    private static final String BOTH_FILES_ERROR = "both files error";
    private static final String B_SUFFIX = ".kvb";
    private static final String C_SUFFIX = ".kvc";
    private static final int DATA_SIZE_LIMIT = 536870912;
    private static final int DATA_START = 12;
    private static final int DOUBLE_LIMIT;
    private static final byte[] EMPTY_ARRAY = new byte[0];
    static final String GC_FINISH = "gc finish";
    private static final int INTERNAL_LIMIT = 2048;
    private static final String MAP_FAILED = "map failed";
    static final int NON_BLOCKING = 0;
    private static final String OPEN_FILE_FAILED = "open file failed";
    private static final int PAGE_SIZE;
    private static final String PARSE_DATA_FAILED = "parse dara failed";
    static final int SYNC_BLOCKING = 2;
    private static final String TEMP_SUFFIX = ".tmp";
    static final String TRUNCATE_FINISH = "truncate finish";
    private static final int TRUNCATE_THRESHOLD;
    private static final int[] TYPE_SIZE;
    private MappedByteBuffer aBuffer;
    private FileChannel aChannel;
    private MappedByteBuffer bBuffer;
    private FileChannel bChannel;
    private long checksum;
    private int dataEnd;
    private final Map<String, b> encoderMap;
    private b0 fastBuffer;
    private int invalidBytes;
    private final String name;
    private final String path;
    private int removeStart;
    private boolean sizeChanged;
    private String tempExternalName;
    private int updateSize;
    private int updateStart;
    private int writingMode;
    private final Map<String, j> data = new HashMap();
    private final Executor executor = new e0();
    private final ArrayList<d> invalids = new ArrayList<>();
    private final c logger = c0.b;
    private boolean autoCommit = true;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Builder {
        private static final Map<String, FastKV> INSTANCE_MAP = new ConcurrentHashMap();
        private b[] encoders;
        private final String name;
        private final String path;
        private int writingMode = 0;

        public Builder(String str, String str2) {
            if (str == null || str.isEmpty()) {
                zg0.p("path is empty");
                throw null;
            }
            if (str2 == null || str2.isEmpty()) {
                zg0.p("name is empty");
                throw null;
            }
            this.path = str.endsWith("/") ? str : str.concat("/");
            this.name = str2;
        }

        public Builder asyncBlocking() {
            this.writingMode = 1;
            return this;
        }

        public Builder blocking() {
            this.writingMode = 2;
            return this;
        }

        public FastKV build() {
            FastKV fastKV;
            String str = this.path + this.name;
            Map<String, FastKV> map = INSTANCE_MAP;
            FastKV fastKV2 = map.get(str);
            if (fastKV2 != null) {
                return fastKV2;
            }
            synchronized (Builder.class) {
                try {
                    fastKV = map.get(str);
                    if (fastKV == null) {
                        fastKV = new FastKV(this.path, this.name, this.encoders, this.writingMode);
                        map.put(str, fastKV);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return fastKV;
        }

        public Builder encoder(b[] bVarArr) {
            this.encoders = bVarArr;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FastKV.this.writeToCFile();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface b<T> {
        T a(byte[] bArr, int i2, int i3);

        String a();

        byte[] a(T t);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface c {
        void a(String str, Exception exc);

        void a(String str, String str2);

        void b(String str, Exception exc);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class d implements Comparable<d> {
        int a;
        int b;

        public d(int i2, int i3) {
            this.b = i2;
            this.a = i3;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return this.b - dVar.b;
        }
    }

    static {
        int iA = d1.a();
        PAGE_SIZE = iA;
        int iMax = Math.max(iA << 1, 16384);
        DOUBLE_LIMIT = iMax;
        TRUNCATE_THRESHOLD = iMax << 1;
        TYPE_SIZE = new int[]{0, 1, 4, 4, 8, 8};
    }

    public FastKV(String str, String str2, b[] bVarArr, int i2) {
        this.path = str;
        this.name = str2;
        this.writingMode = i2;
        HashMap map = new HashMap();
        z0 z0Var = z0.a;
        map.put(z0Var.a(), z0Var);
        if (bVarArr != null && bVarArr.length > 0) {
            for (b bVar : bVarArr) {
                String strA = bVar.a();
                if (map.containsKey(strA)) {
                    error(jl5.h("duplicate encoder tag:", strA));
                } else {
                    map.put(strA, bVar);
                }
            }
        }
        this.encoderMap = map;
        loadData();
    }

    private void addObject(String str, Object obj, byte[] bArr, byte b2) {
        Object obj2;
        int length;
        j iVar;
        int iSaveArray = saveArray(str, bArr, b2);
        if (iSaveArray != 0) {
            String str2 = this.tempExternalName;
            boolean z = str2 != null;
            if (z) {
                this.tempExternalName = null;
                length = 32;
                obj2 = str2;
            } else {
                obj2 = obj;
                length = bArr.length;
            }
            if (b2 == 6) {
                iVar = new q(this.updateStart, iSaveArray, (String) obj2, length, z);
            } else {
                int i2 = this.updateStart;
                iVar = b2 == 7 ? new i(i2, iSaveArray, obj2, length, z) : new p(i2, iSaveArray, obj2, length, z);
            }
            this.data.put(str, iVar);
            updateChange();
        }
    }

    private void addOrUpdate(String str, Object obj, byte[] bArr, r rVar, byte b2) {
        if (rVar == null) {
            addObject(str, obj, bArr, b2);
        } else if (rVar.b || rVar.e != bArr.length) {
            updateObject(str, obj, bArr, rVar);
        } else {
            updateBytes(rVar.a, bArr);
            rVar.d = obj;
        }
        checkIfCommit();
    }

    private int bytesThreshold() {
        int i2 = this.dataEnd;
        if (i2 <= 16384) {
            return 4096;
        }
        return i2 <= 65536 ? 8192 : 16384;
    }

    private void checkGC() {
        if (this.invalidBytes < (bytesThreshold() << 1)) {
            if (this.invalids.size() < (this.dataEnd < 16384 ? 80 : 160)) {
                return;
            }
        }
        gc(0);
    }

    private void checkIfCommit() {
        if (this.writingMode == 0 || !this.autoCommit) {
            return;
        }
        commitToCFile();
    }

    private void checkKey(String str) {
        if (str == null || str.isEmpty()) {
            zg0.p("key is empty");
        }
    }

    private void checkKeySize(int i2) {
        if (i2 <= 255) {
            return;
        }
        zg0.p("key's length must less than 256");
    }

    private void checkValueSize(int i2, boolean z) {
        if (z) {
            if (i2 == 32) {
                return;
            }
            j2b.h("name size not match");
        } else if (i2 < 0 || i2 >= 2048) {
            j2b.h("value size out of bound");
        }
    }

    private void clearData() {
        this.dataEnd = 12;
        this.checksum = 0L;
        clearInvalid();
        this.data.clear();
        b0 b0Var = this.fastBuffer;
        if (b0Var == null || b0Var.a.length != PAGE_SIZE) {
            this.fastBuffer = new b0(PAGE_SIZE);
        } else {
            b0Var.b(0, 0);
            this.fastBuffer.a(4, 0L);
        }
    }

    private void clearInvalid() {
        this.invalidBytes = 0;
        this.invalids.clear();
    }

    private boolean commitToCFile() {
        int i2 = this.writingMode;
        if (i2 == 1) {
            this.executor.execute(new a());
        } else if (i2 == 2) {
            return writeToCFile();
        }
        return true;
    }

    private void copyBuffer(MappedByteBuffer mappedByteBuffer, MappedByteBuffer mappedByteBuffer2, int i2) {
        if (mappedByteBuffer.capacity() != mappedByteBuffer2.capacity()) {
            try {
                MappedByteBuffer map = (mappedByteBuffer2 == this.bBuffer ? this.bChannel : this.aChannel).map(FileChannel.MapMode.READ_WRITE, 0L, mappedByteBuffer.capacity());
                map.order(ByteOrder.LITTLE_ENDIAN);
                if (mappedByteBuffer2 == this.bBuffer) {
                    this.bBuffer = map;
                } else {
                    this.aBuffer = map;
                }
                mappedByteBuffer2 = map;
            } catch (IOException e) {
                error(e);
                toBlockingMode();
                return;
            }
        }
        mappedByteBuffer.rewind();
        mappedByteBuffer2.rewind();
        mappedByteBuffer.limit(i2);
        mappedByteBuffer2.put(mappedByteBuffer);
        mappedByteBuffer.limit(mappedByteBuffer.capacity());
    }

    private void countInvalid(int i2, int i3) {
        this.invalidBytes = (i3 - i2) + this.invalidBytes;
        this.invalids.add(new d(i2, i3));
    }

    private void deleteCFiles() {
        try {
            d1.a(new File(this.path, this.name + C_SUFFIX));
            d1.a(new File(this.path, this.name + TEMP_SUFFIX));
        } catch (Exception e) {
            error(e);
        }
    }

    private void ensureSize(int i2) {
        int length = this.fastBuffer.a.length;
        int i3 = this.dataEnd + i2;
        if (i3 >= length) {
            int i4 = this.invalidBytes;
            if (i4 > i2 && i4 > bytesThreshold()) {
                gc(i2);
                return;
            }
            int newCapacity = getNewCapacity(length, i3);
            byte[] bArr = new byte[newCapacity];
            System.arraycopy(this.fastBuffer.a, 0, bArr, 0, this.dataEnd);
            this.fastBuffer.a = bArr;
            if (this.writingMode == 0) {
                try {
                    FileChannel fileChannel = this.aChannel;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    long j = newCapacity;
                    MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
                    this.aBuffer = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    MappedByteBuffer map2 = this.bChannel.map(mapMode, 0L, j);
                    this.bBuffer = map2;
                    map2.order(byteOrder);
                } catch (IOException e) {
                    error(new Exception(MAP_FAILED, e));
                    this.fastBuffer.b(0, this.dataEnd - 12);
                    this.fastBuffer.a(4, this.checksum);
                    toBlockingMode();
                }
            }
        }
    }

    private void error(String str) {
        c cVar = this.logger;
        if (cVar != null) {
            cVar.b(this.name, new Exception(str));
        }
    }

    private void fastPutString(String str, String str2, q qVar) {
        int iB = b0.b(str2);
        if (qVar == null) {
            int iB2 = b0.b(str);
            checkKeySize(iB2);
            int i2 = iB2 + 4;
            this.updateSize = i2 + iB;
            preparePutBytes();
            this.fastBuffer.a((byte) 6);
            putKey(str, iB2);
            putStringValue(str2, iB);
            Map<String, j> map = this.data;
            int i3 = this.updateStart;
            map.put(str, new q(i3, i2 + i3, str2, iB, false));
            updateChange();
        } else {
            int i4 = qVar.a;
            int i5 = i4 - qVar.c;
            int i6 = qVar.e;
            boolean z = false;
            String str3 = null;
            if (i6 == iB) {
                this.checksum = this.fastBuffer.a(i4, i6) ^ this.checksum;
                int length = str2.length();
                b0 b0Var = this.fastBuffer;
                if (iB == length) {
                    str2.getBytes(0, iB, b0Var.a, qVar.a);
                } else {
                    b0Var.b = qVar.a;
                    b0Var.c(str2);
                }
                this.updateStart = qVar.a;
                this.updateSize = iB;
            } else {
                this.updateSize = i5 + iB;
                preparePutBytes();
                this.fastBuffer.a((byte) 6);
                int i7 = i5 - 3;
                b0 b0Var2 = this.fastBuffer;
                byte[] bArr = b0Var2.a;
                System.arraycopy(bArr, qVar.c + 1, bArr, b0Var2.b, i7);
                this.fastBuffer.b += i7;
                putStringValue(str2, iB);
                remove((byte) 6, qVar.c, qVar.a + qVar.e);
                str3 = qVar.b ? (String) qVar.d : null;
                qVar.b = false;
                int i8 = this.updateStart;
                qVar.c = i8;
                qVar.a = i8 + i5;
                qVar.e = iB;
                z = true;
            }
            qVar.d = str2;
            updateChange();
            if (z) {
                checkGC();
            }
            if (str3 != null) {
                d1.a(new File(this.path + this.name, str3));
            }
        }
        checkIfCommit();
    }

    private byte[] getArrayFromFile(i iVar) {
        try {
            byte[] bArrC = d1.c(new File(this.path + this.name, (String) iVar.d));
            return bArrC != null ? bArrC : EMPTY_ARRAY;
        } catch (Exception e) {
            error(e);
            return EMPTY_ARRAY;
        }
    }

    private int getNewCapacity(int i2, int i3) {
        if (i3 > DATA_SIZE_LIMIT) {
            j2b.h("data size out of limit");
            return 0;
        }
        int i4 = PAGE_SIZE;
        if (i3 <= i4) {
            return i4;
        }
        while (i2 < i3) {
            int i5 = DOUBLE_LIMIT;
            i2 = i2 <= i5 ? i2 << 1 : i2 + i5;
        }
        return i2;
    }

    private Object getObjectFromFile(p pVar) {
        try {
            byte[] bArrC = d1.c(new File(this.path + this.name, (String) pVar.d));
            if (bArrC == null) {
                warning(new Exception("Read object data failed"));
                return null;
            }
            int i2 = bArrC[0] & 255;
            String str = new String(bArrC, 1, i2, StandardCharsets.UTF_8);
            b bVar = this.encoderMap.get(str);
            if (bVar != null) {
                int i3 = i2 + 1;
                return bVar.a(bArrC, i3, bArrC.length - i3);
            }
            warning(new Exception("No encoder for tag:".concat(str)));
            return null;
        } catch (Exception e) {
            error(e);
            return null;
        }
    }

    private String getStringFromFile(q qVar) {
        try {
            byte[] bArrC = d1.c(new File(this.path + this.name, (String) qVar.d));
            return (bArrC == null || bArrC.length == 0) ? "" : new String(bArrC, StandardCharsets.UTF_8);
        } catch (Exception e) {
            error(e);
        }
        return "";
    }

    private void info(String str) {
        c cVar = this.logger;
        if (cVar != null) {
            cVar.a(this.name, str);
        }
    }

    private boolean isABFileEqual() {
        b0 b0Var = new b0(this.dataEnd);
        this.bBuffer.rewind();
        this.bBuffer.get(b0Var.a, 0, this.dataEnd);
        byte[] bArr = this.fastBuffer.a;
        byte[] bArr2 = b0Var.a;
        for (int i2 = 0; i2 < this.dataEnd; i2++) {
            if (bArr[i2] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private synchronized void loadData() {
        try {
            long jNanoTime = System.nanoTime();
            if (!loadFromCFile() && this.writingMode == 0) {
                loadFromABFile();
            }
            if (this.fastBuffer == null) {
                this.fastBuffer = new b0(PAGE_SIZE);
            }
            if (this.logger != null) {
                info("loading finish, data len:" + this.dataEnd + ", get keys:" + this.data.size() + ", use time:" + ((System.nanoTime() - jNanoTime) / 1000000) + " ms");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void loadFromABFile() {
        long j;
        File file = new File(this.path, dv9.l(new StringBuilder(), this.name, A_SUFFIX));
        File file2 = new File(this.path, dv9.l(new StringBuilder(), this.name, B_SUFFIX));
        try {
            if (d1.d(file) && d1.d(file2)) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                long length = randomAccessFile.length();
                long length2 = randomAccessFile2.length();
                this.aChannel = randomAccessFile.getChannel();
                this.bChannel = randomAccessFile2.getChannel();
                try {
                    FileChannel fileChannel = this.aChannel;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    MappedByteBuffer map = fileChannel.map(mapMode, 0L, length > 0 ? length : PAGE_SIZE);
                    this.aBuffer = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    MappedByteBuffer map2 = this.bChannel.map(mapMode, 0L, length2 > 0 ? length2 : PAGE_SIZE);
                    this.bBuffer = map2;
                    map2.order(byteOrder);
                    this.fastBuffer = new b0(this.aBuffer.capacity());
                    if (length == 0 && length2 == 0) {
                        this.dataEnd = 12;
                        return;
                    }
                    int i2 = this.aBuffer.getInt();
                    long j2 = this.aBuffer.getLong();
                    int i3 = this.bBuffer.getInt();
                    long j3 = this.bBuffer.getLong();
                    if (i2 < 0) {
                        j = 12;
                    } else if (i2 <= length - 12) {
                        this.dataEnd = i2 + 12;
                        this.aBuffer.rewind();
                        j = 12;
                        this.aBuffer.get(this.fastBuffer.a, 0, this.dataEnd);
                        if (j2 == this.fastBuffer.a(12, i2) && parseData() == 0) {
                            this.checksum = j2;
                            if (length == length2 && isABFileEqual()) {
                                return;
                            }
                            warning(new Exception("B file error"));
                            copyBuffer(this.aBuffer, this.bBuffer, this.dataEnd);
                            return;
                        }
                    } else {
                        j = 12;
                    }
                    if (i3 >= 0 && i3 <= length2 - j) {
                        this.data.clear();
                        clearInvalid();
                        this.dataEnd = i3 + 12;
                        if (this.fastBuffer.a.length != this.bBuffer.capacity()) {
                            this.fastBuffer = new b0(this.bBuffer.capacity());
                        }
                        this.bBuffer.rewind();
                        this.bBuffer.get(this.fastBuffer.a, 0, this.dataEnd);
                        if (j3 == this.fastBuffer.a(12, i3) && parseData() == 0) {
                            warning(new Exception("A file error"));
                            copyBuffer(this.bBuffer, this.aBuffer, this.dataEnd);
                            this.checksum = j3;
                            return;
                        }
                    }
                    error(BOTH_FILES_ERROR);
                    resetData();
                    return;
                } catch (IOException e) {
                    error(e);
                    toBlockingMode();
                    tryBlockingIO(file, file2);
                    return;
                }
            }
            error(new Exception(OPEN_FILE_FAILED));
            toBlockingMode();
        } catch (Exception e2) {
            error(e2);
            clearData();
            toBlockingMode();
        }
    }

    private boolean loadFromCFile() {
        File file = new File(this.path, dv9.l(new StringBuilder(), this.name, C_SUFFIX));
        File file2 = new File(this.path, dv9.l(new StringBuilder(), this.name, TEMP_SUFFIX));
        boolean z = false;
        try {
            if (!file.exists()) {
                file = file2.exists() ? file2 : null;
            }
            if (file != null) {
                if (!loadWithBlockingIO(file)) {
                    clearData();
                    deleteCFiles();
                    return false;
                }
                if (this.writingMode == 0) {
                    if (!writeToABFile(this.fastBuffer)) {
                        this.writingMode = 1;
                        return false;
                    }
                    info("recover from c file");
                    try {
                        deleteCFiles();
                        return true;
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        error(e);
                        return z;
                    }
                }
            } else if (this.writingMode != 0) {
                File file3 = new File(this.path, this.name + A_SUFFIX);
                File file4 = new File(this.path, this.name + B_SUFFIX);
                if (file3.exists() && file4.exists()) {
                    tryBlockingIO(file3, file4);
                }
            }
            return false;
        } catch (Exception e2) {
            e = e2;
        }
    }

    private boolean loadWithBlockingIO(File file) throws IOException {
        long length = file.length();
        if (length != 0 && length <= 536870912) {
            int i2 = (int) length;
            int newCapacity = getNewCapacity(PAGE_SIZE, i2);
            b0 b0Var = this.fastBuffer;
            if (b0Var == null || b0Var.a.length != newCapacity) {
                b0Var = new b0(new byte[newCapacity]);
                this.fastBuffer = b0Var;
            } else {
                b0Var.b = 0;
            }
            d1.a(file, b0Var.a, i2);
            int iD = b0Var.d();
            long jE = b0Var.e();
            this.dataEnd = iD + 12;
            if (iD >= 0 && iD <= i2 - 12 && jE == b0Var.a(12, iD) && parseData() == 0) {
                this.checksum = jE;
                return true;
            }
        }
        return false;
    }

    private void mergeInvalids() {
        int size = this.invalids.size() - 1;
        d dVar = this.invalids.get(size);
        while (size > 0) {
            int i2 = size - 1;
            d dVar2 = this.invalids.get(i2);
            if (dVar.b == dVar2.a) {
                dVar2.a = dVar.a;
                this.invalids.remove(size);
            }
            dVar = dVar2;
            size = i2;
        }
    }

    private int parseData() {
        b0 b0Var = this.fastBuffer;
        b0Var.b = 12;
        while (true) {
            try {
                int i2 = b0Var.b;
                int i3 = this.dataEnd;
                if (i2 >= i3) {
                    if (i2 == i3) {
                        return 0;
                    }
                    warning(new Exception(PARSE_DATA_FAILED));
                    return -1;
                }
                byte bA = b0Var.a();
                byte b2 = (byte) (bA & Utf8.REPLACEMENT_BYTE);
                if (b2 < 1 || b2 > 8) {
                    throw new Exception(PARSE_DATA_FAILED);
                }
                int iA = b0Var.a() & 255;
                if (bA < 0) {
                    b0Var.b += iA;
                    int iF = b2 <= 5 ? TYPE_SIZE[b2] : b0Var.f() & 65535;
                    b0 b0Var2 = this.fastBuffer;
                    int i4 = b0Var2.b + iF;
                    b0Var2.b = i4;
                    countInvalid(i2, i4);
                } else {
                    String strE = b0Var.e(iA);
                    int i5 = b0Var.b;
                    if (b2 > 5) {
                        int iF2 = 65535 & b0Var.f();
                        boolean z = (bA & 64) != 0;
                        checkValueSize(iF2, z);
                        if (b2 == 6) {
                            this.data.put(strE, new q(i2, i5 + 2, b0Var.e(iF2), iF2, z));
                        } else if (b2 == 7) {
                            this.data.put(strE, new i(i2, i5 + 2, z ? b0Var.e(iF2) : b0Var.b(iF2), iF2, z));
                        } else if (z) {
                            this.data.put(strE, new p(i2, i5 + 2, b0Var.e(iF2), iF2, true));
                        } else {
                            int iA2 = b0Var.a() & 255;
                            String strE2 = b0Var.e(iA2);
                            b bVar = this.encoderMap.get(strE2);
                            int i6 = iF2 - (iA2 + 1);
                            if (i6 < 0) {
                                throw new Exception(PARSE_DATA_FAILED);
                            }
                            if (bVar != null) {
                                try {
                                    Object objA = bVar.a(b0Var.a, b0Var.b, i6);
                                    if (objA != null) {
                                        this.data.put(strE, new p(i2, i5 + 2, objA, iF2, false));
                                    }
                                } catch (Exception e) {
                                    error(e);
                                }
                            } else {
                                error("object with tag: " + strE2 + " without encoder");
                            }
                            b0Var.b += i6;
                        }
                    } else if (b2 == 1) {
                        this.data.put(strE, new k(i5, b0Var.a() == 1));
                    } else if (b2 == 2) {
                        this.data.put(strE, new n(i5, b0Var.d()));
                    } else if (b2 != 3) {
                        Map<String, j> map = this.data;
                        if (b2 != 4) {
                            map.put(strE, new l(i5, b0Var.b()));
                        } else {
                            map.put(strE, new o(i5, b0Var.e()));
                        }
                    } else {
                        this.data.put(strE, new m(i5, b0Var.c()));
                    }
                }
            } catch (Exception e2) {
                warning(e2);
                return -1;
            }
        }
    }

    private void preparePutBytes() {
        ensureSize(this.updateSize);
        int i2 = this.dataEnd;
        this.updateStart = i2;
        this.dataEnd = this.updateSize + i2;
        this.fastBuffer.b = i2;
        this.sizeChanged = true;
    }

    private void putKey(String str, int i2) {
        this.fastBuffer.a((byte) i2);
        int length = str.length();
        b0 b0Var = this.fastBuffer;
        if (i2 != length) {
            b0Var.c(str);
            return;
        }
        str.getBytes(0, i2, b0Var.a, b0Var.b);
        this.fastBuffer.b += i2;
    }

    private void putStringValue(String str, int i2) {
        this.fastBuffer.a((short) i2);
        int length = str.length();
        b0 b0Var = this.fastBuffer;
        if (i2 == length) {
            str.getBytes(0, i2, b0Var.a, b0Var.b);
        } else {
            b0Var.c(str);
        }
    }

    private void resetBuffer(MappedByteBuffer mappedByteBuffer) throws IOException {
        int iCapacity = mappedByteBuffer.capacity();
        int i2 = PAGE_SIZE;
        if (iCapacity != i2) {
            FileChannel fileChannel = mappedByteBuffer == this.aBuffer ? this.aChannel : this.bChannel;
            long j = i2;
            fileChannel.truncate(j);
            MappedByteBuffer map = fileChannel.map(FileChannel.MapMode.READ_WRITE, 0L, j);
            map.order(ByteOrder.LITTLE_ENDIAN);
            if (mappedByteBuffer == this.aBuffer) {
                this.aBuffer = map;
            } else {
                this.bBuffer = map;
            }
            mappedByteBuffer = map;
        }
        mappedByteBuffer.putInt(0, 0);
        mappedByteBuffer.putLong(4, 0L);
    }

    private void resetData() {
        if (this.writingMode == 0) {
            try {
                resetBuffer(this.aBuffer);
                resetBuffer(this.bBuffer);
            } catch (IOException unused) {
                toBlockingMode();
            }
        }
        clearData();
        d1.a(new File(this.path + this.name));
    }

    private int saveArray(String str, byte[] bArr, byte b2) {
        this.tempExternalName = null;
        if (bArr.length < 2048) {
            return wrapArray(str, bArr, b2);
        }
        StringBuilder sbO = js1.o("large value, key: ", str, ", size: ");
        sbO.append(bArr.length);
        info(sbO.toString());
        String strB = d1.b();
        if (!d1.a(new File(this.path + this.name, strB), bArr)) {
            error("save large value failed");
            return 0;
        }
        this.tempExternalName = strB;
        byte[] bArr2 = new byte[32];
        strB.getBytes(0, 32, bArr2, 0);
        return wrapArray(str, bArr2, (byte) (b2 | 64));
    }

    private long shiftCheckSum(long j, int i2) {
        int i3 = (i2 & 7) << 3;
        return (j >>> (64 - i3)) | (j << i3);
    }

    private void syncABBuffer(MappedByteBuffer mappedByteBuffer) {
        if (this.sizeChanged && mappedByteBuffer != this.aBuffer) {
            mappedByteBuffer.putInt(0, this.dataEnd - 12);
        }
        mappedByteBuffer.putLong(4, this.checksum);
        int i2 = this.removeStart;
        if (i2 != 0) {
            mappedByteBuffer.put(i2, this.fastBuffer.a[i2]);
        }
        if (this.updateSize != 0) {
            mappedByteBuffer.position(this.updateStart);
            mappedByteBuffer.put(this.fastBuffer.a, this.updateStart, this.updateSize);
        }
    }

    private void toBlockingMode() {
        this.writingMode = 1;
        d1.a(this.aChannel);
        d1.a(this.bChannel);
        this.aChannel = null;
        this.bChannel = null;
        this.aBuffer = null;
        this.bBuffer = null;
    }

    private void truncate(int i2) {
        int i3 = PAGE_SIZE;
        int newCapacity = getNewCapacity(i3, i2 + i3);
        byte[] bArr = this.fastBuffer.a;
        if (newCapacity >= bArr.length) {
            return;
        }
        byte[] bArr2 = new byte[newCapacity];
        System.arraycopy(bArr, 0, bArr2, 0, this.dataEnd);
        this.fastBuffer.a = bArr2;
        if (this.writingMode == 0) {
            try {
                long j = newCapacity;
                this.aChannel.truncate(j);
                FileChannel fileChannel = this.aChannel;
                FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
                this.aBuffer = map;
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                map.order(byteOrder);
                this.bChannel.truncate(j);
                MappedByteBuffer map2 = this.bChannel.map(mapMode, 0L, j);
                this.bBuffer = map2;
                map2.order(byteOrder);
            } catch (IOException e) {
                error(new Exception(MAP_FAILED, e));
                toBlockingMode();
            }
        }
        info(TRUNCATE_FINISH);
    }

    private void tryBlockingIO(File file, File file2) {
        try {
            if (loadWithBlockingIO(file)) {
                return;
            }
        } catch (IOException e) {
            warning(e);
        }
        clearData();
        try {
            if (loadWithBlockingIO(file2)) {
                return;
            }
        } catch (IOException e2) {
            warning(e2);
        }
        clearData();
    }

    private void updateBoolean(byte b2, int i2) {
        long jShiftCheckSum = this.checksum ^ shiftCheckSum(1L, i2);
        this.checksum = jShiftCheckSum;
        if (this.writingMode == 0) {
            this.aBuffer.putLong(4, jShiftCheckSum);
            this.aBuffer.put(i2, b2);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.put(i2, b2);
        } else {
            this.fastBuffer.a(4, jShiftCheckSum);
        }
        this.fastBuffer.a[i2] = b2;
    }

    private void updateBytes(int i2, byte[] bArr) {
        int length = bArr.length;
        this.checksum ^= this.fastBuffer.a(i2, length);
        b0 b0Var = this.fastBuffer;
        b0Var.b = i2;
        b0Var.a(bArr);
        long jA = this.checksum ^ this.fastBuffer.a(i2, length);
        this.checksum = jA;
        if (this.writingMode != 0) {
            this.fastBuffer.a(4, jA);
            return;
        }
        this.aBuffer.putInt(0, -1);
        this.aBuffer.putLong(4, this.checksum);
        this.aBuffer.position(i2);
        this.aBuffer.put(bArr);
        this.aBuffer.putInt(0, this.dataEnd - 12);
        this.bBuffer.putLong(4, this.checksum);
        this.bBuffer.position(i2);
        this.bBuffer.put(bArr);
    }

    private void updateChange() {
        this.checksum ^= this.fastBuffer.a(this.updateStart, this.updateSize);
        if (this.writingMode == 0) {
            this.aBuffer.putInt(0, -1);
            syncABBuffer(this.aBuffer);
            this.aBuffer.putInt(0, this.dataEnd - 12);
            syncABBuffer(this.bBuffer);
        } else {
            if (this.sizeChanged) {
                this.fastBuffer.b(0, this.dataEnd - 12);
            }
            this.fastBuffer.a(4, this.checksum);
        }
        this.sizeChanged = false;
        this.removeStart = 0;
        this.updateSize = 0;
    }

    private void updateInt32(int i2, long j, int i3) {
        long jShiftCheckSum = shiftCheckSum(j, i3) ^ this.checksum;
        this.checksum = jShiftCheckSum;
        if (this.writingMode == 0) {
            this.aBuffer.putLong(4, jShiftCheckSum);
            this.aBuffer.putInt(i3, i2);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.putInt(i3, i2);
        } else {
            this.fastBuffer.a(4, jShiftCheckSum);
        }
        this.fastBuffer.b(i3, i2);
    }

    private void updateInt64(long j, long j2, int i2) {
        long jShiftCheckSum = shiftCheckSum(j2, i2) ^ this.checksum;
        this.checksum = jShiftCheckSum;
        if (this.writingMode == 0) {
            this.aBuffer.putLong(4, jShiftCheckSum);
            this.aBuffer.putLong(i2, j);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.putLong(i2, j);
        } else {
            this.fastBuffer.a(4, jShiftCheckSum);
        }
        this.fastBuffer.a(i2, j);
    }

    private void updateObject(String str, Object obj, byte[] bArr, r rVar) {
        int iSaveArray = saveArray(str, bArr, rVar.a());
        if (iSaveArray != 0) {
            String str2 = rVar.b ? (String) rVar.d : null;
            remove(rVar.a(), rVar.c, rVar.a + rVar.e);
            String str3 = this.tempExternalName;
            boolean z = str3 != null;
            rVar.c = this.updateStart;
            rVar.a = iSaveArray;
            rVar.b = z;
            if (z) {
                rVar.d = str3;
                rVar.e = 32;
                this.tempExternalName = null;
            } else {
                rVar.d = obj;
                rVar.e = bArr.length;
            }
            updateChange();
            checkGC();
            if (str2 != null) {
                d1.a(new File(this.path + this.name, str2));
            }
        }
    }

    private void updateOffset(int i2, int[] iArr) {
        for (j jVar : this.data.values()) {
            int i3 = jVar.a;
            if (i3 > i2) {
                int i4 = iArr[(d1.a(iArr, i3) << 1) + 1];
                jVar.a -= i4;
                if (jVar.a() >= 6) {
                    ((r) jVar).c -= i4;
                }
            }
        }
    }

    private void warning(Exception exc) {
        c cVar = this.logger;
        if (cVar != null) {
            cVar.a(this.name, exc);
        }
    }

    private int wrapArray(String str, byte[] bArr, byte b2) {
        wrapHeader(str, b2, bArr.length + 2);
        this.fastBuffer.a((short) bArr.length);
        b0 b0Var = this.fastBuffer;
        int i2 = b0Var.b;
        b0Var.a(bArr);
        return i2;
    }

    private void wrapHeader(String str, byte b2, int i2) {
        int iB = b0.b(str);
        checkKeySize(iB);
        this.updateSize = iB + 2 + i2;
        preparePutBytes();
        this.fastBuffer.a(b2);
        putKey(str, iB);
    }

    private boolean writeToABFile(b0 b0Var) {
        int length = b0Var.a.length;
        File file = new File(this.path, dv9.l(new StringBuilder(), this.name, A_SUFFIX));
        File file2 = new File(this.path, dv9.l(new StringBuilder(), this.name, B_SUFFIX));
        try {
            if (!d1.d(file) || !d1.d(file2)) {
                throw new Exception(OPEN_FILE_FAILED);
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
            long j = length;
            randomAccessFile.setLength(j);
            randomAccessFile2.setLength(j);
            this.aChannel = randomAccessFile.getChannel();
            this.bChannel = randomAccessFile2.getChannel();
            FileChannel fileChannel = this.aChannel;
            FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
            MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
            this.aBuffer = map;
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            map.order(byteOrder);
            MappedByteBuffer map2 = this.bChannel.map(mapMode, 0L, j);
            this.bBuffer = map2;
            map2.order(byteOrder);
            this.aBuffer.put(b0Var.a, 0, this.dataEnd);
            this.bBuffer.put(b0Var.a, 0, this.dataEnd);
            return true;
        } catch (Exception e) {
            error(e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean writeToCFile() {
        try {
            try {
                File file = new File(this.path, this.name + TEMP_SUFFIX);
                if (d1.d(file)) {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                    randomAccessFile.setLength(this.dataEnd);
                    randomAccessFile.write(this.fastBuffer.a, 0, this.dataEnd);
                    randomAccessFile.close();
                    File file2 = new File(this.path, this.name + C_SUFFIX);
                    if (!file2.exists() || file2.delete()) {
                        if (file.renameTo(file2)) {
                            return true;
                        }
                        warning(new Exception("rename failed"));
                    }
                }
            } catch (Exception e) {
                error(e);
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void clear() {
        resetData();
        if (this.writingMode != 0) {
            deleteCFiles();
        }
    }

    public synchronized boolean commit() {
        this.autoCommit = true;
        return commitToCFile();
    }

    public synchronized boolean contains(String str) {
        return this.data.containsKey(str);
    }

    public synchronized void disableAutoCommit() {
        this.autoCommit = false;
    }

    public synchronized void force() {
        if (this.writingMode == 0) {
            this.aBuffer.force();
            this.bBuffer.force();
        }
    }

    public void gc(int i2) {
        Collections.sort(this.invalids);
        mergeInvalids();
        d dVar = this.invalids.get(0);
        int i3 = dVar.b;
        int i4 = this.dataEnd;
        int i5 = i4 - this.invalidBytes;
        int i6 = i5 - 12;
        int i7 = i5 - i3;
        int i8 = i4 - i3;
        boolean z = true;
        boolean z2 = i6 < i8 + i7;
        if (!z2) {
            this.checksum ^= this.fastBuffer.a(i3, i8);
        }
        int size = this.invalids.size();
        int i9 = size - 1;
        int i10 = this.dataEnd - this.invalids.get(i9).a;
        int[] iArr = new int[(i10 > 0 ? size : i9) << 1];
        int i11 = dVar.b;
        int i12 = dVar.a;
        int i13 = 1;
        while (i13 < size) {
            d dVar2 = this.invalids.get(i13);
            boolean z3 = z;
            int i14 = dVar2.b - i12;
            byte[] bArr = this.fastBuffer.a;
            System.arraycopy(bArr, i12, bArr, i11, i14);
            int i15 = (i13 - 1) << 1;
            iArr[i15] = i12;
            iArr[i15 + 1] = i12 - i11;
            i11 += i14;
            i12 = dVar2.a;
            i13++;
            z = z3;
        }
        if (i10 > 0) {
            byte[] bArr2 = this.fastBuffer.a;
            System.arraycopy(bArr2, i12, bArr2, i11, i10);
            int i16 = i9 << 1;
            iArr[i16] = i12;
            iArr[i16 + 1] = i12 - i11;
        }
        clearInvalid();
        if (z2) {
            this.checksum = this.fastBuffer.a(12, i6);
        } else {
            this.checksum ^= this.fastBuffer.a(i3, i7);
        }
        this.dataEnd = i5;
        if (this.writingMode == 0) {
            this.aBuffer.putInt(0, -1);
            this.aBuffer.putLong(4, this.checksum);
            this.aBuffer.position(i3);
            this.aBuffer.put(this.fastBuffer.a, i3, i7);
            this.aBuffer.putInt(0, i6);
            this.bBuffer.putInt(0, i6);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.position(i3);
            this.bBuffer.put(this.fastBuffer.a, i3, i7);
        } else {
            this.fastBuffer.b(0, i6);
            this.fastBuffer.a(4, this.checksum);
        }
        updateOffset(i3, iArr);
        int i17 = i5 + i2;
        if (this.fastBuffer.a.length - i17 > TRUNCATE_THRESHOLD) {
            truncate(i17);
        }
        info(GC_FINISH);
    }

    public synchronized Map<String, Object> getAll() {
        Object objValueOf;
        int size = this.data.size();
        if (size == 0) {
            return new HashMap();
        }
        HashMap map = new HashMap(((size * 4) / 3) + 1);
        for (Map.Entry<String, j> entry : this.data.entrySet()) {
            String key = entry.getKey();
            j value = entry.getValue();
            switch (value.a()) {
                case 1:
                    objValueOf = Boolean.valueOf(((k) value).b);
                    break;
                case 2:
                    objValueOf = Integer.valueOf(((n) value).b);
                    break;
                case 3:
                    objValueOf = Float.valueOf(((m) value).b);
                    break;
                case 4:
                    objValueOf = Long.valueOf(((o) value).b);
                    break;
                case 5:
                    objValueOf = Double.valueOf(((l) value).b);
                    break;
                case 6:
                    q qVar = (q) value;
                    objValueOf = qVar.b ? getStringFromFile(qVar) : qVar.d;
                    break;
                case 7:
                    i iVar = (i) value;
                    objValueOf = iVar.b ? getArrayFromFile(iVar) : iVar.d;
                    break;
                case 8:
                    p pVar = (p) value;
                    objValueOf = pVar.b ? getObjectFromFile(pVar) : pVar.d;
                    break;
                default:
                    objValueOf = null;
                    break;
            }
            map.put(key, objValueOf);
        }
        return map;
    }

    public synchronized byte[] getArray(String str, byte[] bArr) {
        try {
            i iVar = (i) this.data.get(str);
            if (iVar != null) {
                return iVar.b ? getArrayFromFile(iVar) : (byte[]) iVar.d;
            }
            return bArr;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean getBoolean(String str, boolean z) {
        k kVar = (k) this.data.get(str);
        if (kVar != null) {
            z = kVar.b;
        }
        return z;
    }

    public synchronized double getDouble(String str, double d2) {
        l lVar = (l) this.data.get(str);
        if (lVar != null) {
            d2 = lVar.b;
        }
        return d2;
    }

    public synchronized float getFloat(String str, float f) {
        m mVar = (m) this.data.get(str);
        if (mVar != null) {
            f = mVar.b;
        }
        return f;
    }

    public synchronized int getInt(String str, int i2) {
        n nVar = (n) this.data.get(str);
        if (nVar != null) {
            i2 = nVar.b;
        }
        return i2;
    }

    public synchronized long getLong(String str) {
        o oVar;
        oVar = (o) this.data.get(str);
        return oVar == null ? 0L : oVar.b;
    }

    public synchronized <T> T getObject(String str) {
        try {
            p pVar = (p) this.data.get(str);
            if (pVar != null) {
                return pVar.b ? (T) getObjectFromFile(pVar) : (T) pVar.d;
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized String getString(String str, String str2) {
        try {
            q qVar = (q) this.data.get(str);
            if (qVar != null) {
                return qVar.b ? getStringFromFile(qVar) : (String) qVar.d;
            }
            return str2;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized Set<String> getStringSet(String str) {
        return (Set) getObject(str);
    }

    public synchronized void putAll(Map<String, Object> map, Map<Class, b> map2) {
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && !key.isEmpty()) {
                    if (value instanceof String) {
                        putString(key, (String) value);
                    } else if (value instanceof Boolean) {
                        putBoolean(key, ((Boolean) value).booleanValue());
                    } else if (value instanceof Integer) {
                        putInt(key, ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        putLong(key, ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        putFloat(key, ((Float) value).floatValue());
                    } else if (value instanceof Double) {
                        putDouble(key, ((Double) value).doubleValue());
                    } else if (value instanceof Set) {
                        Set<String> set = (Set) value;
                        if (!set.isEmpty() && (set.iterator().next() instanceof String)) {
                            putStringSet(key, set);
                        }
                    } else if (value instanceof byte[]) {
                        putArray(key, (byte[]) value);
                    } else if (map2 != null) {
                        b bVar = map2.get(value.getClass());
                        if (bVar != null) {
                            putObject(key, value, bVar);
                        } else {
                            warning(new Exception("missing encoder for type:" + value.getClass()));
                        }
                    } else {
                        warning(new Exception("missing encoders"));
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putArray(String str, byte[] bArr) throws Throwable {
        Throwable th;
        FastKV fastKV;
        try {
            try {
                checkKey(str);
                if (bArr == null) {
                    try {
                        remove(str);
                        fastKV = this;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    fastKV = this;
                    fastKV.addOrUpdate(str, bArr, bArr, (i) this.data.get(str), (byte) 7);
                }
                return;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
        throw th;
    }

    public synchronized void putBoolean(String str, boolean z) {
        try {
            checkKey(str);
            k kVar = (k) this.data.get(str);
            if (kVar == null) {
                wrapHeader(str, (byte) 1);
                b0 b0Var = this.fastBuffer;
                int i2 = b0Var.b;
                b0Var.a(z ? (byte) 1 : (byte) 0);
                updateChange();
                this.data.put(str, new k(i2, z));
                checkIfCommit();
            } else if (kVar.b != z) {
                kVar.b = z;
                updateBoolean(z ? (byte) 1 : (byte) 0, kVar.a);
                checkIfCommit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putDouble(String str, double d2) throws Throwable {
        Throwable th;
        FastKV fastKV;
        try {
            try {
                checkKey(str);
                l lVar = (l) this.data.get(str);
                if (lVar != null) {
                    if (lVar.b != d2) {
                        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d2);
                        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(lVar.b) ^ jDoubleToRawLongBits;
                        lVar.b = d2;
                        fastKV = this;
                        fastKV.updateInt64(jDoubleToRawLongBits, jDoubleToRawLongBits2, lVar.a);
                        fastKV.checkIfCommit();
                    }
                    return;
                }
                try {
                    wrapHeader(str, (byte) 5);
                    b0 b0Var = this.fastBuffer;
                    int i2 = b0Var.b;
                    b0Var.a(Double.doubleToRawLongBits(d2));
                    updateChange();
                    this.data.put(str, new l(i2, d2));
                    checkIfCommit();
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
                fastKV = this;
                return;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
        throw th;
    }

    public synchronized void putFloat(String str, float f) {
        try {
            checkKey(str);
            m mVar = (m) this.data.get(str);
            if (mVar == null) {
                wrapHeader(str, (byte) 3);
                b0 b0Var = this.fastBuffer;
                int i2 = b0Var.b;
                b0Var.g(Float.floatToRawIntBits(f));
                updateChange();
                this.data.put(str, new m(i2, f));
                checkIfCommit();
            } else if (mVar.b != f) {
                int iFloatToRawIntBits = Float.floatToRawIntBits(f);
                long jFloatToRawIntBits = ((long) (Float.floatToRawIntBits(mVar.b) ^ iFloatToRawIntBits)) & 4294967295L;
                mVar.b = f;
                updateInt32(iFloatToRawIntBits, jFloatToRawIntBits, mVar.a);
                checkIfCommit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putInt(String str, int i2) {
        try {
            checkKey(str);
            n nVar = (n) this.data.get(str);
            if (nVar == null) {
                wrapHeader(str, (byte) 2);
                b0 b0Var = this.fastBuffer;
                int i3 = b0Var.b;
                b0Var.g(i2);
                updateChange();
                this.data.put(str, new n(i3, i2));
                checkIfCommit();
            } else {
                int i4 = nVar.b;
                if (i4 != i2) {
                    nVar.b = i2;
                    updateInt32(i2, ((long) (i4 ^ i2)) & 4294967295L, nVar.a);
                    checkIfCommit();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putLong(String str, long j) {
        Throwable th;
        FastKV fastKV;
        try {
            try {
                checkKey(str);
                o oVar = (o) this.data.get(str);
                if (oVar != null) {
                    long j2 = oVar.b;
                    if (j2 != j) {
                        long j3 = j ^ j2;
                        oVar.b = j;
                        fastKV = this;
                        fastKV.updateInt64(j, j3, oVar.a);
                        fastKV.checkIfCommit();
                    }
                    return;
                }
                try {
                    wrapHeader(str, (byte) 4);
                    b0 b0Var = this.fastBuffer;
                    int i2 = b0Var.b;
                    b0Var.a(j);
                    updateChange();
                    this.data.put(str, new o(i2, j));
                    checkIfCommit();
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
                fastKV = this;
                return;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
        throw th;
    }

    public synchronized <T> void putObject(String str, T t, b<T> bVar) throws Throwable {
        Throwable th;
        byte[] bArrA;
        try {
            try {
                checkKey(str);
                if (bVar == null) {
                    throw new IllegalArgumentException("Encoder is null");
                }
                String strA = bVar.a();
                if (strA == null || strA.isEmpty() || strA.length() > 50) {
                    throw new IllegalArgumentException("Invalid encoder tag:" + strA);
                }
                if (!this.encoderMap.containsKey(strA)) {
                    throw new IllegalArgumentException("Encoder hasn't been registered");
                }
                try {
                    if (t == null) {
                        remove(str);
                        return;
                    }
                    try {
                        bArrA = bVar.a(t);
                    } catch (Exception e) {
                        error(e);
                        bArrA = null;
                    }
                    if (bArrA == null) {
                        remove(str);
                        return;
                    }
                    int iB = b0.b(strA);
                    b0 b0Var = new b0(iB + 1 + bArrA.length);
                    b0Var.a((byte) iB);
                    b0Var.c(strA);
                    b0Var.a(bArrA);
                    addOrUpdate(str, t, b0Var.a, (p) this.data.get(str), (byte) 8);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        throw th;
    }

    public synchronized void putString(String str, String str2) {
        Throwable th;
        FastKV fastKV;
        try {
            try {
                checkKey(str);
                try {
                    if (str2 != null) {
                        q qVar = (q) this.data.get(str);
                        if (str2.length() * 3 < 2048) {
                            fastPutString(str, str2, qVar);
                        } else {
                            fastKV = this;
                            fastKV.addOrUpdate(str, str2, str2.isEmpty() ? EMPTY_ARRAY : str2.getBytes(StandardCharsets.UTF_8), qVar, (byte) 6);
                        }
                        return;
                    }
                    remove(str);
                    fastKV = this;
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
        throw th;
    }

    public synchronized void putStringSet(String str, Set<String> set) {
        try {
            if (set == null) {
                remove(str);
            } else {
                putObject(str, set, z0.a);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void remove(String str) {
        try {
            j jVar = this.data.get(str);
            if (jVar != null) {
                this.data.remove(str);
                byte bA = jVar.a();
                String str2 = null;
                if (bA <= 5) {
                    int iB = b0.b(str);
                    int i2 = jVar.a;
                    remove(bA, i2 - (iB + 2), i2 + TYPE_SIZE[bA]);
                } else {
                    r rVar = (r) jVar;
                    remove(bA, rVar.c, rVar.a + rVar.e);
                    if (rVar.b) {
                        str2 = (String) rVar.d;
                    }
                }
                byte b2 = (byte) (bA | (-128));
                if (this.writingMode == 0) {
                    this.aBuffer.putLong(4, this.checksum);
                    this.aBuffer.put(this.removeStart, b2);
                    this.bBuffer.putLong(4, this.checksum);
                    this.bBuffer.put(this.removeStart, b2);
                } else {
                    this.fastBuffer.a(4, this.checksum);
                }
                this.removeStart = 0;
                if (str2 != null) {
                    d1.a(new File(this.path + this.name, str2));
                }
                checkGC();
                checkIfCommit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized String toString() {
        return "FastKV: path:" + this.path + " name:" + this.name;
    }

    private void error(Exception exc) {
        c cVar = this.logger;
        if (cVar != null) {
            cVar.b(this.name, exc);
        }
    }

    public synchronized boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    public double getDouble(String str) {
        return getDouble(str, 0.0d);
    }

    public float getFloat(String str) {
        return getFloat(str, 0.0f);
    }

    public int getInt(String str) {
        return getInt(str, 0);
    }

    public synchronized long getLong(String str, long j) {
        o oVar = (o) this.data.get(str);
        if (oVar != null) {
            j = oVar.b;
        }
        return j;
    }

    private void wrapHeader(String str, byte b2) {
        wrapHeader(str, b2, TYPE_SIZE[b2]);
    }

    public byte[] getArray(String str) {
        return getArray(str, EMPTY_ARRAY);
    }

    public String getString(String str) {
        return getString(str, "");
    }

    private void remove(byte b2, int i2, int i3) {
        countInvalid(i2, i3);
        byte b3 = (byte) (b2 | (-128));
        byte[] bArr = this.fastBuffer.a;
        this.checksum = ((((long) (bArr[i2] ^ b3)) & 255) << ((i2 & 7) << 3)) ^ this.checksum;
        bArr[i2] = b3;
        this.removeStart = i2;
    }

    public void putAll(Map<String, Object> map) {
        putAll(map, null);
    }
}
