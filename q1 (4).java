package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class q1 {
    public static final LogTag a = f7.a;

    /* JADX WARN: Code duplicated, block: B:52:0x009b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static byte[] a(File file) throws Throwable {
        FileInputStream fileInputStream;
        if (!file.exists() || file.isDirectory()) {
            return new byte[0];
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i2 = fileInputStream.read(bArr);
                    if (i2 <= 0) {
                        byte[] bArrDigest = messageDigest.digest();
                        try {
                            fileInputStream.close();
                            return bArrDigest;
                        } catch (IOException e) {
                            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Unexpected error");
                            logWarn.withTag(a);
                            logWarn.withError(e);
                            logWarn.log();
                            return bArrDigest;
                        }
                    }
                    messageDigest.update(bArr, 0, i2);
                }
            } catch (IOException e2) {
                e = e2;
                try {
                    JoeLogger.Log logWarn2 = ((JoeLogger) e7.a.getValue()).warn("Unexpected error");
                    logWarn2.withTag(a);
                    logWarn2.withError(e);
                    logWarn2.log();
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e3) {
                            JoeLogger.Log logWarn3 = ((JoeLogger) e7.a.getValue()).warn("Unexpected error");
                            logWarn3.withTag(a);
                            logWarn3.withError(e3);
                            logWarn3.log();
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e4) {
                            JoeLogger.Log logWarn4 = ((JoeLogger) e7.a.getValue()).warn("Unexpected error");
                            logWarn4.withTag(a);
                            logWarn4.withError(e4);
                            logWarn4.log();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = fileInputStream2;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            throw th;
        }
    }

    public static byte[] a(String str) {
        if (str == null) {
            return new byte[0];
        }
        return MessageDigest.getInstance("SHA-256").digest(str.getBytes(Cif.a));
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }
}
