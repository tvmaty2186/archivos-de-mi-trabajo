package com.facebook.imagepipeline.platform;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.MemoryFile;
import com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder;
import defpackage.arb;
import defpackage.c38;
import defpackage.c94;
import defpackage.eb1;
import defpackage.ps5;
import defpackage.qx2;
import defpackage.u62;
import defpackage.zg6;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@qx2
public class GingerbreadPurgeableDecoder extends DalvikPurgeableDecoder {
    public static Method c;

    @qx2
    public GingerbreadPurgeableDecoder() {
        if (arb.a) {
            return;
        }
        try {
            if (Class.forName("com.facebook.webpsupport.WebpBitmapFactoryImpl").newInstance() != null) {
                throw new ClassCastException();
            }
        } catch (Throwable unused) {
        }
        arb.a = true;
    }

    public static MemoryFile g(u62 u62Var, int i2, byte[] bArr) throws Throwable {
        OutputStream outputStream;
        ps5 ps5Var;
        c38 c38Var = null;
        OutputStream outputStream2 = null;
        MemoryFile memoryFile = new MemoryFile(null, (bArr == null ? 0 : bArr.length) + i2);
        memoryFile.allowPurging(false);
        try {
            c38 c38Var2 = new c38((zg6) u62Var.r());
            try {
                ps5Var = new ps5(c38Var2, i2);
                try {
                    outputStream2 = memoryFile.getOutputStream();
                    outputStream2.getClass();
                    byte[] bArr2 = new byte[4096];
                    while (true) {
                        int i3 = ps5Var.read(bArr2);
                        if (i3 == -1) {
                            break;
                        }
                        outputStream2.write(bArr2, 0, i3);
                    }
                    if (bArr != null) {
                        memoryFile.writeBytes(bArr, 0, i2, bArr.length);
                    }
                    u62Var.close();
                    eb1.b(c38Var2);
                    eb1.b(ps5Var);
                    eb1.a(outputStream2);
                    return memoryFile;
                } catch (Throwable th) {
                    th = th;
                    outputStream = outputStream2;
                    c38Var = c38Var2;
                    u62Var.close();
                    eb1.b(c38Var);
                    eb1.b(ps5Var);
                    eb1.a(outputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                outputStream = null;
                ps5Var = null;
            }
        } catch (Throwable th3) {
            th = th3;
            outputStream = null;
            ps5Var = null;
        }
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    public final Bitmap c(u62 u62Var, BitmapFactory.Options options) throws Throwable {
        h(u62Var, ((zg6) u62Var.r()).k(), null);
        throw null;
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    public final Bitmap d(u62 u62Var, int i2, BitmapFactory.Options options) throws Throwable {
        h(u62Var, i2, DalvikPurgeableDecoder.e(u62Var, i2) ? null : DalvikPurgeableDecoder.b);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x001f  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void h(u62 u62Var, int i2, byte[] bArr) throws Throwable {
        MemoryFile memoryFile = 0;
        try {
            try {
                try {
                    i(g(u62Var, i2, bArr));
                    throw new IllegalStateException("WebpBitmapFactory is null");
                } catch (IOException e) {
                    e = e;
                    c94.y(e);
                    throw null;
                }
            } catch (Throwable th) {
                th = th;
                memoryFile = u62Var;
                if (memoryFile != 0) {
                    memoryFile.close();
                }
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
            if (memoryFile != 0) {
                memoryFile.close();
            }
            throw th;
        }
    }

    public final void i(MemoryFile memoryFile) throws Throwable {
        Method method;
        try {
            synchronized (this) {
                if (c == null) {
                    try {
                        c = MemoryFile.class.getDeclaredMethod("getFileDescriptor", null);
                    } catch (Exception e) {
                        c94.y(e);
                        throw null;
                    }
                }
                method = c;
            }
            Object objInvoke = method.invoke(memoryFile, null);
            objInvoke.getClass();
        } catch (Exception e2) {
            c94.y(e2);
            throw null;
        }
    }
}
