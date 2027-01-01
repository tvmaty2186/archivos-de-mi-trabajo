package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.net.URLConnection;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a07 extends e07 {
    @Override // defpackage.e07
    public final byte[] a(URLConnection uRLConnection, byte[] bArr) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        if (!"gzip".equals(uRLConnection.getContentEncoding())) {
            return bArr;
        }
        GZIPInputStream gZIPInputStream = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    GZIPInputStream gZIPInputStream2 = new GZIPInputStream(byteArrayInputStream);
                    try {
                        byte[] bArr2 = new byte[1024];
                        while (true) {
                            int i2 = gZIPInputStream2.read(bArr2);
                            if (i2 == -1) {
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                rya.d(byteArrayOutputStream);
                                rya.a(byteArrayOutputStream);
                                rya.a(byteArrayInputStream);
                                rya.a(gZIPInputStream2);
                                return byteArray;
                            }
                            byteArrayOutputStream.write(bArr2, 0, i2);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        gZIPInputStream = gZIPInputStream2;
                        rya.d(byteArrayOutputStream);
                        rya.a(byteArrayOutputStream);
                        rya.a(byteArrayInputStream);
                        rya.a(gZIPInputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                byteArrayInputStream = null;
            }
        } catch (Throwable th5) {
            byteArrayInputStream = null;
            th = th5;
            byteArrayOutputStream = null;
        }
    }

    @Override // defpackage.e07
    public final byte[] b(byte[] bArr) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream2.write(bArr);
                    rya.a(gZIPOutputStream2);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    rya.d(byteArrayOutputStream);
                    rya.a(byteArrayOutputStream);
                    return byteArray;
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = gZIPOutputStream2;
                    rya.d(byteArrayOutputStream);
                    rya.a(byteArrayOutputStream);
                    rya.d(gZIPOutputStream);
                    rya.a(gZIPOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
    }
}
