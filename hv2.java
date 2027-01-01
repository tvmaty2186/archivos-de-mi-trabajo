package defpackage;

import android.os.SystemClock;
import com.facebook.react.bridge.ReactApplicationContext;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class hv2 {
    public long a;
    public final int b;
    public final Serializable c;
    public final Object d;

    public hv2(File file) {
        this.c = new LinkedHashMap(16, 0.75f, true);
        this.a = 0L;
        this.d = file;
        this.b = 5242880;
    }

    public static String a(String str) {
        int length = str.length() / 2;
        StringBuilder sbN = js1.n(String.valueOf(str.substring(0, length).hashCode()));
        sbN.append(String.valueOf(str.substring(length).hashCode()));
        return sbN.toString();
    }

    public static int e(tv0 tv0Var) throws IOException {
        int i2 = tv0Var.read();
        if (i2 != -1) {
            return i2;
        }
        zg0.g();
        return 0;
    }

    public static int f(tv0 tv0Var) {
        return (e(tv0Var) << 24) | e(tv0Var) | (e(tv0Var) << 8) | (e(tv0Var) << 16);
    }

    public static long g(tv0 tv0Var) {
        return (((long) e(tv0Var)) & 255) | ((((long) e(tv0Var)) & 255) << 8) | ((((long) e(tv0Var)) & 255) << 16) | ((((long) e(tv0Var)) & 255) << 24) | ((((long) e(tv0Var)) & 255) << 32) | ((((long) e(tv0Var)) & 255) << 40) | ((((long) e(tv0Var)) & 255) << 48) | ((255 & ((long) e(tv0Var))) << 56);
    }

    public static String h(tv0 tv0Var) {
        return new String(i(tv0Var, g(tv0Var)), C.UTF8_NAME);
    }

    public static byte[] i(tv0 tv0Var, long j) throws IOException {
        long j2 = tv0Var.b - tv0Var.c;
        if (j >= 0 && j <= j2) {
            int i2 = (int) j;
            if (i2 == j) {
                byte[] bArr = new byte[i2];
                new DataInputStream(tv0Var).readFully(bArr);
                return bArr;
            }
        }
        StringBuilder sbR = ij6.r(j, "streamToBytes length=", ", maxLength=");
        sbR.append(j2);
        throw new IOException(sbR.toString());
    }

    public static void j(BufferedOutputStream bufferedOutputStream, int i2) throws IOException {
        bufferedOutputStream.write(i2 & 255);
        bufferedOutputStream.write((i2 >> 8) & 255);
        bufferedOutputStream.write((i2 >> 16) & 255);
        bufferedOutputStream.write((i2 >> 24) & 255);
    }

    public static void k(BufferedOutputStream bufferedOutputStream, long j) throws IOException {
        bufferedOutputStream.write((byte) j);
        bufferedOutputStream.write((byte) (j >>> 8));
        bufferedOutputStream.write((byte) (j >>> 16));
        bufferedOutputStream.write((byte) (j >>> 24));
        bufferedOutputStream.write((byte) (j >>> 32));
        bufferedOutputStream.write((byte) (j >>> 40));
        bufferedOutputStream.write((byte) (j >>> 48));
        bufferedOutputStream.write((byte) (j >>> 56));
    }

    public static void l(BufferedOutputStream bufferedOutputStream, String str) throws IOException {
        byte[] bytes = str.getBytes(C.UTF8_NAME);
        k(bufferedOutputStream, bytes.length);
        bufferedOutputStream.write(bytes, 0, bytes.length);
    }

    public void b(int i2) {
        long j = i2;
        long j2 = this.a + j;
        int i3 = this.b;
        if (j2 < i3) {
            return;
        }
        int i4 = 0;
        if (vib.a) {
            vib.c("Pruning old cache entries.", new Object[0]);
        }
        long j3 = this.a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Iterator it = ((LinkedHashMap) this.c).entrySet().iterator();
        while (it.hasNext()) {
            gv2 gv2Var = (gv2) ((Map.Entry) it.next()).getValue();
            if (new File((File) this.d, a(gv2Var.b)).delete()) {
                this.a -= gv2Var.a;
            } else {
                String str = gv2Var.b;
                vib.a("Could not delete cache entry for key=%s, filename=%s", str, a(str));
            }
            it.remove();
            i4++;
            if (this.a + j < i3 * 0.9f) {
                break;
            }
        }
        if (vib.a) {
            vib.c("pruned %d files, %d bytes, %d ms", Integer.valueOf(i4), Long.valueOf(this.a - j3), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }

    public synchronized void c(String str, hx0 hx0Var) {
        b(hx0Var.a.length);
        File file = new File((File) this.d, a(str));
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            gv2 gv2Var = new gv2(str, hx0Var);
            if (!gv2Var.c(bufferedOutputStream)) {
                bufferedOutputStream.close();
                vib.a("Failed to write header for %s", file.getAbsolutePath());
                throw new IOException();
            }
            bufferedOutputStream.write(hx0Var.a);
            bufferedOutputStream.close();
            d(str, gv2Var);
        } catch (IOException unused) {
            if (file.delete()) {
                return;
            }
            vib.a("Could not clean up file %s", file.getAbsolutePath());
        }
    }

    public void d(String str, gv2 gv2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
        if (linkedHashMap.containsKey(str)) {
            this.a = (gv2Var.a - ((gv2) linkedHashMap.get(str)).a) + this.a;
        } else {
            this.a += gv2Var.a;
        }
        linkedHashMap.put(str, gv2Var);
    }

    public hv2(String str, ReactApplicationContext reactApplicationContext, int i2) {
        this.c = str;
        this.d = reactApplicationContext;
        this.b = i2;
        this.a = System.nanoTime();
    }
}
