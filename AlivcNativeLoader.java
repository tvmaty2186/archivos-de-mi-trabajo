package com.aliyun.common;

import android.text.TextUtils;
import android.util.Log;
import com.aliyun.aio.keep.API;
import com.mbridge.msdk.foundation.tools.SameMD5;
import defpackage.v10;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class AlivcNativeLoader {
    private static String a = null;
    private static final String b = "AlivcNativeLoader";
    private static final List<String> c = new ArrayList();
    private static final byte[] d = new byte[0];
    private static LoadLibraryCallback e = null;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    @API
    public interface LoadLibraryCallback {
        void loadResult(String str, boolean z, LoaderMessage loaderMessage);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @API
    public static class LoaderMessage {
        public String fileMd5;
        public int type = 0;
        public String loadPath = "system";

        public String toString() {
            StringBuilder sb = new StringBuilder("type:");
            sb.append(this.type == 0 ? "system" : "custom");
            sb.append(" loadPath:");
            sb.append(this.loadPath);
            sb.append(" fileMd5:");
            sb.append(this.fileMd5);
            return sb.toString();
        }
    }

    public static String a(File file) {
        int i2;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[8192];
            while (true) {
                try {
                    int i3 = fileInputStream.read(bArr);
                    if (i3 <= 0) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i3);
                } catch (Throwable th) {
                    fileInputStream.close();
                    throw th;
                }
            }
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b2 : bArrDigest) {
                String hexString = Integer.toHexString(b2 & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            String string = sb.toString();
            fileInputStream.close();
            return string;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private static boolean b(String str) {
        boolean z;
        String strJ = v10.j(new StringBuilder(), a, "/lib", str, ".so");
        try {
            System.load(strJ);
            z = true;
        } catch (Throwable th) {
            a.a("failed to System.load lib" + str + ".so", th);
            z = false;
        }
        if (z) {
            synchronized (d) {
                try {
                    List<String> list = c;
                    if (!list.contains(str)) {
                        list.add(str);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            a(str);
        } else {
            LoaderMessage loaderMessage = new LoaderMessage();
            loaderMessage.type = 1;
            loaderMessage.loadPath = strJ;
            loaderMessage.fileMd5 = a(new File(strJ));
            a(str, loaderMessage);
        }
        return z;
    }

    private static boolean c(String str) {
        boolean z;
        try {
            System.loadLibrary(str);
            z = true;
        } catch (Throwable th) {
            a.a("failed to System.loadLibrary lib" + str + ".so", th);
            z = false;
        }
        if (z) {
            synchronized (d) {
                try {
                    List<String> list = c;
                    if (!list.contains(str)) {
                        list.add(str);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            a(str);
        } else {
            a(str, new LoaderMessage());
        }
        return z;
    }

    @API
    public static String getNativePath() {
        return a;
    }

    @API
    public static boolean loadLibrary(String str) {
        synchronized (d) {
            try {
                if (c.contains(str)) {
                    return true;
                }
                if (TextUtils.isEmpty(a)) {
                    return c(str);
                }
                if (!new File(a).exists()) {
                    return c(str);
                }
                boolean zB = b(str);
                if (!zB) {
                    a.a("load " + str + " from custom error, try to load from system");
                    zB = c(str);
                    if (!zB) {
                        a.a("load " + str + " from system error");
                    }
                }
                return zB;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @API
    public static boolean setNativePath(String str, LoadLibraryCallback loadLibraryCallback) {
        if (!new File(str).exists()) {
            return false;
        }
        a = str;
        b();
        e = loadLibraryCallback;
        a.a = true;
        return true;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class a {
        public static boolean a = true;

        public static void a(String str) {
            if (a) {
                Log.e(AlivcNativeLoader.b, str);
            }
        }

        public static void b(String str) {
            if (a) {
                Log.i(AlivcNativeLoader.b, str);
            }
        }

        public static void a(String str, Throwable th) {
            if (a) {
                Log.e(AlivcNativeLoader.b, str, th);
            }
        }
    }

    @API
    public static boolean setNativePath(String str) {
        if (!new File(str).exists()) {
            return false;
        }
        a = str;
        b();
        a.a = true;
        return true;
    }

    private static void a(String str) {
        LoaderMessage loaderMessage = new LoaderMessage();
        a.b("onLoadSuccess soName:" + str + " message: " + loaderMessage);
        LoadLibraryCallback loadLibraryCallback = e;
        if (loadLibraryCallback != null) {
            loadLibraryCallback.loadResult(str, true, loaderMessage);
        }
    }

    private static void a(String str, LoaderMessage loaderMessage) {
        a.a("onLoadFailed soName:" + str + " message: " + loaderMessage);
        LoadLibraryCallback loadLibraryCallback = e;
        if (loadLibraryCallback != null) {
            loadLibraryCallback.loadResult(str, false, loaderMessage);
        }
    }

    private static void b() {
        b("alivcffmpeg");
        b("all_in_one");
    }
}
