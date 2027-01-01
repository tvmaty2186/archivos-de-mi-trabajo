package com.tencent.mmkv;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import androidx.annotation.Nullable;
import com.getkeepsafe.relinker.MissingLibraryException;
import dalvik.annotation.optimization.FastNative;
import defpackage.b4a;
import defpackage.i36;
import defpackage.j2b;
import defpackage.jw;
import defpackage.my5;
import defpackage.pz;
import defpackage.ug8;
import defpackage.xj6;
import defpackage.xz1;
import defpackage.yz0;
import defpackage.zg0;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class MMKV implements SharedPreferences, SharedPreferences.Editor {
    public static final EnumMap a;
    public static final EnumMap b;
    public static final MMKVLogLevel[] c;
    public static final HashSet d;
    public static boolean e;
    public static String f;
    public static boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f2495h;
    private final long nativeHandle;

    static {
        EnumMap enumMap = new EnumMap(MMKVRecoverStrategic.class);
        a = enumMap;
        enumMap.put(MMKVRecoverStrategic.OnErrorDiscard, 0);
        enumMap.put(MMKVRecoverStrategic.OnErrorRecover, 1);
        EnumMap enumMap2 = new EnumMap(MMKVLogLevel.class);
        b = enumMap2;
        MMKVLogLevel mMKVLogLevel = MMKVLogLevel.LevelDebug;
        enumMap2.put(mMKVLogLevel, 0);
        MMKVLogLevel mMKVLogLevel2 = MMKVLogLevel.LevelInfo;
        enumMap2.put(mMKVLogLevel2, 1);
        MMKVLogLevel mMKVLogLevel3 = MMKVLogLevel.LevelWarning;
        enumMap2.put(mMKVLogLevel3, 2);
        MMKVLogLevel mMKVLogLevel4 = MMKVLogLevel.LevelError;
        enumMap2.put(mMKVLogLevel4, 3);
        MMKVLogLevel mMKVLogLevel5 = MMKVLogLevel.LevelNone;
        enumMap2.put(mMKVLogLevel5, 4);
        c = new MMKVLogLevel[]{mMKVLogLevel, mMKVLogLevel2, mMKVLogLevel3, mMKVLogLevel4, mMKVLogLevel5};
        d = new HashSet();
        e = false;
        f = null;
        g = true;
        new HashMap();
        f2495h = false;
    }

    public MMKV(long j) {
        this.nativeHandle = j;
    }

    private native long actualSize(long j);

    private native String[] allKeys(long j, boolean z);

    public static native long backupAllToDirectory(String str);

    public static native boolean backupOneToDirectory(String str, String str2, @Nullable String str3);

    public static native boolean checkExist(String str, @Nullable String str2);

    private static native boolean checkProcessMode(long j);

    private native boolean containsKey(long j, String str);

    private native long count(long j, boolean z);

    private static native long createNB(int i2);

    private native boolean decodeBool(long j, String str, boolean z);

    @Nullable
    private native byte[] decodeBytes(long j, String str);

    private native double decodeDouble(long j, String str, double d2);

    private native float decodeFloat(long j, String str, float f2);

    private native int decodeInt(long j, String str, int i2);

    private native long decodeLong(long j, String str, long j2);

    @Nullable
    private native String decodeString(long j, String str, @Nullable String str2);

    @Nullable
    private native String[] decodeStringSet(long j, String str);

    private static native void destroyNB(long j, int i2);

    private static native void enableDisableProcessMode(boolean z);

    private native boolean encodeBool(long j, String str, boolean z);

    private native boolean encodeBool_2(long j, String str, boolean z, int i2);

    private native boolean encodeBytes(long j, String str, @Nullable byte[] bArr);

    private native boolean encodeBytes_2(long j, String str, @Nullable byte[] bArr, int i2);

    private native boolean encodeDouble(long j, String str, double d2);

    private native boolean encodeDouble_2(long j, String str, double d2, int i2);

    private native boolean encodeFloat(long j, String str, float f2);

    private native boolean encodeFloat_2(long j, String str, float f2, int i2);

    private native boolean encodeInt(long j, String str, int i2);

    private native boolean encodeInt_2(long j, String str, int i2, int i3);

    private native boolean encodeLong(long j, String str, long j2);

    private native boolean encodeLong_2(long j, String str, long j2, int i2);

    private native boolean encodeSet(long j, String str, @Nullable String[] strArr);

    private native boolean encodeSet_2(long j, String str, @Nullable String[] strArr, int i2);

    private native boolean encodeString(long j, String str, @Nullable String str2);

    private native boolean encodeString_2(long j, String str, @Nullable String str2, int i2);

    private static native long getDefaultMMKV(int i2, @Nullable String str);

    private static native long getMMKVWithAshmemFD(String str, int i2, int i3, @Nullable String str2);

    public static native long getMMKVWithID(String str, int i2, @Nullable String str2, @Nullable String str3, long j);

    private static native long getMMKVWithIDAndSize(String str, int i2, int i3, @Nullable String str2);

    private static native boolean getNameSpace(String str);

    private native long importFrom(long j, long j2);

    private native boolean isCompareBeforeSetEnabled();

    @FastNative
    private native boolean isEncryptionEnabled();

    @FastNative
    private native boolean isExpirationEnabled();

    public static native boolean isFileValid(String str, @Nullable String str2);

    private static native void jniInitialize(String str, String str2, int i2, boolean z, boolean z2, long j);

    private static void mmkvLogImp(int i2, String str, int i3, String str2, String str3) {
        int i4 = i36.a[c[i2].ordinal()];
        if (i4 == 3) {
            Log.e("MMKV", str3);
        } else {
            if (i4 != 5) {
                return;
            }
            Log.i("MMKV", str3);
        }
    }

    @FastNative
    private native void nativeEnableCompareBeforeSet();

    public static native void onExit();

    private static int onMMKVCRCCheckFail(String str) {
        MMKVRecoverStrategic mMKVRecoverStrategic = MMKVRecoverStrategic.OnErrorDiscard;
        u(MMKVLogLevel.LevelInfo, "Recover strategic for " + str + " is " + mMKVRecoverStrategic);
        Integer num = (Integer) a.get(mMKVRecoverStrategic);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    private static int onMMKVFileLengthError(String str) {
        MMKVRecoverStrategic mMKVRecoverStrategic = MMKVRecoverStrategic.OnErrorDiscard;
        u(MMKVLogLevel.LevelInfo, "Recover strategic for " + str + " is " + mMKVRecoverStrategic);
        Integer num = (Integer) a.get(mMKVRecoverStrategic);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX WARN: Code duplicated, block: B:110:0x020f A[PHI: r1
      0x020f: PHI (r1v35 int) = (r1v34 int), (r1v36 int) binds: [B:106:0x0208, B:108:0x020b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:159:0x026c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void p(Context context, xz1 xz1Var, MMKVLogLevel mMKVLogLevel) throws Throwable {
        pz pzVarI;
        pz pzVar;
        pz pzVar2;
        String[] strArrL;
        String str;
        InputStream inputStream;
        InputStream inputStream2;
        FileOutputStream fileOutputStream;
        int i2;
        int i3;
        String str2 = context.getFilesDir().getAbsolutePath() + "/mmkv";
        String absolutePath = context.getCacheDir().getAbsolutePath();
        boolean z = f2495h;
        if (e) {
            str = str2;
            i2 = 1;
        } else {
            Context context2 = xz1Var.a;
            jw jwVar = new jw();
            if (context2 == null) {
                zg0.p("Given context is null");
                return;
            }
            jw.o("Beginning load of %s...", "mmkv");
            b4a b4aVar = (b4a) jwVar.b;
            HashSet hashSet = (HashSet) jwVar.c;
            if (hashSet.contains("mmkv")) {
                jw.o("%s already loaded previously!", "mmkv");
            } else {
                try {
                    b4aVar.getClass();
                    System.loadLibrary("mmkv");
                    hashSet.add("mmkv");
                    jw.o("%s (%s) was loaded normally!", "mmkv", null);
                } catch (UnsatisfiedLinkError e2) {
                    jw.o("Loading the library normally failed: %s", Log.getStackTraceString(e2));
                    jw.o("%s (%s) was not loaded normally, re-linking...", "mmkv", null);
                    File fileM = jwVar.m(context2);
                    if (fileM.exists()) {
                        str = str2;
                        break;
                    }
                    File dir = context2.getDir("lib", 0);
                    File fileM2 = jwVar.m(context2);
                    b4aVar.getClass();
                    File[] fileArrListFiles = dir.listFiles(new ug8(System.mapLibraryName("mmkv")));
                    if (fileArrListFiles != null) {
                        for (File file : fileArrListFiles) {
                            if (!file.getAbsolutePath().equals(fileM2.getAbsolutePath())) {
                                file.delete();
                            }
                        }
                    }
                    xj6 xj6Var = (xj6) jwVar.d;
                    String[] strArr = Build.SUPPORTED_ABIS;
                    if (strArr.length <= 0) {
                        String str3 = Build.CPU_ABI2;
                        strArr = (str3 == null || str3.length() == 0) ? new String[]{Build.CPU_ABI} : new String[]{Build.CPU_ABI, str3};
                    }
                    String strMapLibraryName = System.mapLibraryName("mmkv");
                    xj6Var.getClass();
                    try {
                        pzVarI = xj6.i(context2, strArr, strMapLibraryName);
                        try {
                            if (pzVarI == null) {
                                pzVar2 = pzVarI;
                                try {
                                    strArrL = xj6.l(context2, strMapLibraryName);
                                } catch (Exception e3) {
                                    strArrL = new String[]{e3.toString()};
                                }
                                throw new MissingLibraryException(strMapLibraryName, strArr, strArrL);
                            }
                            ZipFile zipFile = (ZipFile) pzVarI.a;
                            int i4 = 0;
                            while (true) {
                                int i5 = i4 + 1;
                                if (i4 >= 5) {
                                    str = str2;
                                    try {
                                        zipFile.close();
                                        break;
                                    } catch (IOException unused) {
                                        break;
                                    }
                                }
                                try {
                                    jw.o("Found %s! Extracting...", strMapLibraryName);
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (!fileM.exists()) {
                                                        try {
                                                            if (!fileM.createNewFile()) {
                                                                pzVarI = pzVarI;
                                                            }
                                                            str2 = str2;
                                                            i4 = i5;
                                                            str2 = str2;
                                                            pzVarI = pzVarI;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            pzVar = pzVarI;
                                                            if (pzVar != null) {
                                                                try {
                                                                    ((ZipFile) pzVar.a).close();
                                                                } catch (IOException unused2) {
                                                                }
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    byte[] bArr = new byte[4096];
                                                    long j = 0;
                                                    while (true) {
                                                        int i6 = inputStream2.read(bArr);
                                                        pzVarI = pzVarI;
                                                        if (i6 == -1) {
                                                            try {
                                                                break;
                                                            } catch (FileNotFoundException unused3) {
                                                                str2 = str2;
                                                                xj6.f(inputStream2);
                                                                xj6.f(fileOutputStream);
                                                                i4 = i5;
                                                                str2 = str2;
                                                                pzVarI = pzVarI;
                                                            } catch (IOException unused4) {
                                                                str2 = str2;
                                                                xj6.f(inputStream2);
                                                                xj6.f(fileOutputStream);
                                                                i4 = i5;
                                                                str2 = str2;
                                                                pzVarI = pzVarI;
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                inputStream = inputStream2;
                                                                xj6.f(inputStream);
                                                                xj6.f(fileOutputStream);
                                                                throw th;
                                                            }
                                                        } else {
                                                            fileOutputStream.write(bArr, 0, i6);
                                                            j += (long) i6;
                                                            str2 = str2;
                                                            pzVarI = pzVarI;
                                                        }
                                                    }
                                                    fileOutputStream.flush();
                                                    fileOutputStream.getFD().sync();
                                                    if (j == fileM.length()) {
                                                        xj6.f(inputStream2);
                                                        xj6.f(fileOutputStream);
                                                        fileM.setReadable(true, false);
                                                        fileM.setExecutable(true, false);
                                                        fileM.setWritable(true);
                                                        try {
                                                            zipFile.close();
                                                        } catch (IOException unused5) {
                                                        }
                                                        str = str2;
                                                        break;
                                                    }
                                                    xj6.f(inputStream2);
                                                    xj6.f(fileOutputStream);
                                                    str2 = str2;
                                                    i4 = i5;
                                                    str2 = str2;
                                                    pzVarI = pzVarI;
                                                } catch (FileNotFoundException unused6) {
                                                    pzVarI = pzVarI;
                                                } catch (IOException unused7) {
                                                    pzVarI = pzVarI;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                }
                                                fileOutputStream = new FileOutputStream(fileM);
                                            } catch (FileNotFoundException unused8) {
                                                fileOutputStream = null;
                                                xj6.f(inputStream2);
                                                xj6.f(fileOutputStream);
                                                i4 = i5;
                                                str2 = str2;
                                                pzVarI = pzVarI;
                                            } catch (IOException unused9) {
                                                fileOutputStream = null;
                                                xj6.f(inputStream2);
                                                xj6.f(fileOutputStream);
                                                i4 = i5;
                                                str2 = str2;
                                                pzVarI = pzVarI;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                inputStream = inputStream2;
                                                fileOutputStream = null;
                                                xj6.f(inputStream);
                                                xj6.f(fileOutputStream);
                                                throw th;
                                            }
                                            inputStream2 = zipFile.getInputStream((ZipEntry) pzVarI.b);
                                        } catch (FileNotFoundException unused10) {
                                            inputStream2 = null;
                                        } catch (IOException unused11) {
                                            inputStream2 = null;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            inputStream = null;
                                        }
                                    } catch (IOException unused12) {
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    pzVar2 = pzVarI;
                                    pzVar = pzVar2;
                                    if (pzVar != null) {
                                        ((ZipFile) pzVar.a).close();
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                        }
                        pzVar = pzVar2;
                    } catch (Throwable th8) {
                        th = th8;
                        pzVarI = null;
                    }
                    if (pzVar != null) {
                        ((ZipFile) pzVar.a).close();
                    }
                    throw th;
                    String absolutePath2 = fileM.getAbsolutePath();
                    b4aVar.getClass();
                    System.load(absolutePath2);
                    hashSet.add("mmkv");
                    jw.o("%s (%s) was re-linked!", "mmkv", null);
                }
            }
            str = str2;
            i2 = 1;
            e = true;
        }
        int i7 = i36.a[mMKVLogLevel.ordinal()];
        if (i7 == i2) {
            i3 = 0;
        } else if (i7 != 2) {
            int i8 = 3;
            if (i7 != 3) {
                i8 = 4;
                if (i7 != 4) {
                    i3 = 1;
                } else {
                    i3 = i8;
                }
            } else {
                i3 = i8;
            }
        } else {
            i3 = 2;
        }
        String str4 = str;
        jniInitialize(str4, absolutePath, i3, z, false, 0L);
        f = str4;
        if ((context.getApplicationInfo().flags & 2) == 0) {
            synchronized (d) {
                g = false;
            }
            enableDisableProcessMode(false);
            Log.i("MMKV", "Disable checkProcessMode()");
            return;
        }
        synchronized (d) {
            g = true;
        }
        enableDisableProcessMode(true);
        Log.i("MMKV", "Enable checkProcessMode()");
    }

    public static native int pageSize();

    public static MMKV q(int i2, int i3, String str, String str2) {
        long mMKVWithAshmemFD = getMMKVWithAshmemFD(str, i2, i3, str2);
        if (mMKVWithAshmemFD != 0) {
            return new MMKV(mMKVWithAshmemFD);
        }
        my5.h(yz0.h("Fail to create an ashmem MMKV instance [", str, "] in JNI"));
        return null;
    }

    public static MMKV r(Context context, String str, int i2, int i3, String str2) {
        MMKV mmkv;
        if (f == null) {
            j2b.h("You should Call MMKV.initialize() first.");
            return null;
        }
        String strB = MMKVContentProvider.b(Process.myPid(), context);
        if (strB == null || strB.isEmpty()) {
            u(MMKVLogLevel.LevelError, "process name detect fail, try again later");
            j2b.h("process name detect fail, try again later");
            return null;
        }
        if (strB.contains(":")) {
            Uri uriA = MMKVContentProvider.a(context);
            if (uriA == null) {
                u(MMKVLogLevel.LevelError, "MMKVContentProvider has invalid authority");
                j2b.h("MMKVContentProvider has invalid authority");
                return null;
            }
            MMKVLogLevel mMKVLogLevel = MMKVLogLevel.LevelInfo;
            u(mMKVLogLevel, "getting parcelable mmkv in process, Uri = " + uriA);
            Bundle bundle = new Bundle();
            bundle.putInt("KEY_SIZE", i2);
            bundle.putInt("KEY_MODE", i3);
            if (str2 != null) {
                bundle.putString("KEY_CRYPT", str2);
            }
            Bundle bundleCall = context.getContentResolver().call(uriA, "mmkvFromAshmemID", str, bundle);
            if (bundleCall != null) {
                bundleCall.setClassLoader(ParcelableMMKV.class.getClassLoader());
                ParcelableMMKV parcelableMMKV = (ParcelableMMKV) bundleCall.getParcelable("KEY");
                if (parcelableMMKV != null && (mmkv = parcelableMMKV.toMMKV()) != null) {
                    u(mMKVLogLevel, mmkv.mmapID() + " fd = " + mmkv.ashmemFD() + ", meta fd = " + mmkv.ashmemMetaFD());
                    return mmkv;
                }
            }
        }
        u(MMKVLogLevel.LevelInfo, "getting mmkv in main process");
        long mMKVWithIDAndSize = getMMKVWithIDAndSize(str, i2, i3 | 8, str2);
        if (mMKVWithIDAndSize != 0) {
            return new MMKV(mMKVWithIDAndSize);
        }
        j2b.h(yz0.h("Fail to create an Ashmem MMKV instance [", str, "]"));
        return null;
    }

    public static native boolean removeStorage(String str, @Nullable String str2);

    private native void removeValueForKey(long j, String str);

    public static native long restoreAllFromDirectory(String str);

    public static native boolean restoreOneMMKVFromDirectory(String str, String str2, @Nullable String str3);

    public static MMKV s(String str) {
        if (f == null) {
            j2b.h("You should Call MMKV.initialize() first.");
            return null;
        }
        long mMKVWithID = getMMKVWithID(str, 1, null, null, 0L);
        if (mMKVWithID == 0) {
            my5.h(yz0.h("Fail to create an MMKV instance [", str, "] in JNI"));
            return null;
        }
        if (!g) {
            return new MMKV(mMKVWithID);
        }
        HashSet hashSet = d;
        synchronized (hashSet) {
            try {
                if (!hashSet.contains(Long.valueOf(mMKVWithID))) {
                    if (!checkProcessMode(mMKVWithID)) {
                        throw new IllegalArgumentException("Opening a multi-process MMKV instance [" + str + "] with SINGLE_PROCESS_MODE!");
                    }
                    hashSet.add(Long.valueOf(mMKVWithID));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new MMKV(mMKVWithID);
    }

    private static native void setCallbackHandler(boolean z, boolean z2, long j);

    private static native void setLogLevel(int i2);

    private static native void setWantsContentChangeNotify(boolean z);

    private native void sync(boolean z);

    private native long totalSize(long j);

    public static void u(MMKVLogLevel mMKVLogLevel, String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        StackTraceElement stackTraceElement = stackTrace[stackTrace.length - 1];
        Integer num = (Integer) b.get(mMKVLogLevel);
        mmkvLogImp(num == null ? 0 : num.intValue(), stackTraceElement.getFileName(), stackTraceElement.getLineNumber(), stackTraceElement.getMethodName(), str);
    }

    private native int valueSize(long j, String str, boolean z);

    public static native String version();

    private native int writeValueToNB(long j, String str, long j2, int i2);

    public final boolean a(String str) {
        return containsKey(this.nativeHandle, str);
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        sync(false);
    }

    public native int ashmemFD();

    public native int ashmemMetaFD();

    public final boolean b(String str, boolean z) {
        return decodeBool(this.nativeHandle, str, z);
    }

    public final double c(String str) {
        return decodeDouble(this.nativeHandle, str, 0.0d);
    }

    public native void checkContentChangedByOuterProcess();

    public native void checkReSetCryptKey(@Nullable String str);

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor clear() {
        clearAll();
        return this;
    }

    public native void clearAll();

    public native void clearAllWithKeepingSpace();

    public native void clearMemoryCache();

    public native void close();

    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        sync(true);
        return true;
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        return containsKey(this.nativeHandle, str);
    }

    @Nullable
    public native String cryptKey();

    public final float d(String str, float f2) {
        return decodeFloat(this.nativeHandle, str, f2);
    }

    public native boolean disableAutoKeyExpire();

    public native void disableCompareBeforeSet();

    public final int e(int i2, String str) {
        return decodeInt(this.nativeHandle, str, i2);
    }

    public native boolean enableAutoKeyExpire(int i2);

    public final long f(long j, String str) {
        return decodeLong(this.nativeHandle, str, j);
    }

    public final String g(String str) {
        return decodeString(this.nativeHandle, str, null);
    }

    @Override // android.content.SharedPreferences
    public final Map getAll() {
        throw new UnsupportedOperationException("Intentionally Not Supported. Use allKeys() instead, getAll() not implement because type-erasure inside mmkv");
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z) {
        return decodeBool(this.nativeHandle, str, z);
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f2) {
        return decodeFloat(this.nativeHandle, str, f2);
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i2) {
        return decodeInt(this.nativeHandle, str, i2);
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j) {
        return decodeLong(this.nativeHandle, str, j);
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String str, Set set) {
        String[] strArrDecodeStringSet = decodeStringSet(this.nativeHandle, str);
        if (strArrDecodeStringSet != null) {
            try {
                Set set2 = (Set) HashSet.class.newInstance();
                set2.addAll(Arrays.asList(strArrDecodeStringSet));
                return set2;
            } catch (IllegalAccessException | InstantiationException unused) {
            }
        }
        return set;
    }

    public final String h(String str, String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    public final void i() {
        if (isExpirationEnabled()) {
            Log.e("MMKV", "enableCompareBeforeSet is invalid when Expiration is on");
        }
        if (isEncryptionEnabled()) {
            Log.e("MMKV", "enableCompareBeforeSet is invalid when key encryption is on");
        }
        nativeEnableCompareBeforeSet();
    }

    public native boolean isMultiProcess();

    public native boolean isReadOnly();

    public final void j(String str, double d2) {
        encodeDouble(this.nativeHandle, str, d2);
    }

    public final void k(String str, float f2) {
        encodeFloat(this.nativeHandle, str, f2);
    }

    public final void l(String str, boolean z) {
        encodeBool(this.nativeHandle, str, z);
    }

    public native void lock();

    public final boolean m(int i2, String str) {
        return encodeInt(this.nativeHandle, str, i2);
    }

    public native String mmapID();

    public final boolean n(long j, String str) {
        return encodeLong(this.nativeHandle, str, j);
    }

    public final boolean o(String str, String str2) {
        return encodeString(this.nativeHandle, str, str2);
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String str, boolean z) {
        encodeBool(this.nativeHandle, str, z);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String str, float f2) {
        encodeFloat(this.nativeHandle, str, f2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String str, int i2) {
        encodeInt(this.nativeHandle, str, i2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String str, long j) {
        encodeLong(this.nativeHandle, str, j);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String str, String str2) {
        encodeString(this.nativeHandle, str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putStringSet(String str, Set set) {
        encodeSet(this.nativeHandle, str, set == null ? null : (String[]) set.toArray(new String[0]));
        return this;
    }

    public native boolean reKey(@Nullable String str);

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor remove(String str) {
        t(str);
        return this;
    }

    public native void removeValuesForKeys(String[] strArr);

    public final void t(String str) {
        removeValueForKey(this.nativeHandle, str);
    }

    public native void trim();

    public native boolean tryLock();

    public native void unlock();

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }

    public final void v() {
        sync(true);
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return this;
    }

    private static void onContentChangedByOuterProcess(String str) {
    }
}
