package defpackage;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.common.util.GlUtil$GlException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class h69 implements h4b, dz0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2914i;
    public SurfaceTexture j;
    public byte[] m;
    public final AtomicBoolean a = new AtomicBoolean();
    public final AtomicBoolean b = new AtomicBoolean(true);
    public final oa8 c = new oa8(0);
    public final h20 d = new h20(3);
    public final dda e = new dda(0);
    public final dda f = new dda(0);
    public final float[] g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f2913h = new float[16];
    public volatile int k = 0;
    public int l = -1;

    @Override // defpackage.dz0
    public final void a(long j, float[] fArr) {
        ((dda) this.d.d).a(j, fArr);
    }

    @Override // defpackage.dz0
    public final void b() {
        this.e.b();
        h20 h20Var = this.d;
        ((dda) h20Var.d).b();
        h20Var.a = false;
        this.b.set(true);
    }

    @Override // defpackage.h4b
    public final void c(long j, long j2, b bVar, MediaFormat mediaFormat) {
        float f;
        float f2;
        ArrayList arrayListK;
        this.e.a(j2, Long.valueOf(j));
        byte[] bArr = bVar.z;
        int i2 = bVar.A;
        byte[] bArr2 = this.m;
        int i3 = this.l;
        this.m = bArr;
        if (i2 == -1) {
            i2 = this.k;
        }
        this.l = i2;
        if (i3 == i2 && Arrays.equals(bArr2, this.m)) {
            return;
        }
        byte[] bArr3 = this.m;
        int i4 = 1;
        la8 la8Var = null;
        if (bArr3 != null) {
            int i5 = this.l;
            gl7 gl7Var = new gl7(bArr3);
            try {
                gl7Var.G(4);
                int iG = gl7Var.g();
                gl7Var.F(0);
                if (iG == 1886547818) {
                    gl7Var.G(8);
                    int i6 = gl7Var.b;
                    int i7 = gl7Var.c;
                    while (true) {
                        if (i6 < i7) {
                            int iG2 = gl7Var.g() + i6;
                            if (iG2 > i6 && iG2 <= i7) {
                                int iG3 = gl7Var.g();
                                if (iG3 != 2037673328 && iG3 != 1836279920) {
                                    gl7Var.F(iG2);
                                    i6 = iG2;
                                }
                                gl7Var.E(iG2);
                                arrayListK = qhc.K(gl7Var);
                            }
                        }
                        arrayListK = null;
                    }
                } else {
                    arrayListK = qhc.K(gl7Var);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            if (arrayListK != null) {
                int size = arrayListK.size();
                if (size == 1) {
                    ia8 ia8Var = (ia8) arrayListK.get(0);
                    la8Var = new la8(ia8Var, ia8Var, i5);
                } else if (size == 2) {
                    la8Var = new la8((ia8) arrayListK.get(0), (ia8) arrayListK.get(1), i5);
                }
            }
        }
        if (la8Var == null || !oa8.b(la8Var)) {
            int i8 = this.l;
            float radians = (float) Math.toRadians(180.0d);
            float radians2 = (float) Math.toRadians(360.0d);
            float f3 = radians / 36.0f;
            float f4 = radians2 / 72.0f;
            float[] fArr = new float[15984];
            float[] fArr2 = new float[10656];
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (i9 < 36) {
                float f5 = radians / 2.0f;
                float f6 = (i9 * f3) - f5;
                int i12 = i9 + 1;
                float f7 = (i12 * f3) - f5;
                float f8 = radians;
                int i13 = 0;
                while (i13 < 73) {
                    float f9 = radians2;
                    int i14 = 0;
                    int i15 = 2;
                    while (i14 < i15) {
                        if (i14 == 0) {
                            f = f6;
                            f2 = f;
                        } else {
                            f = f7;
                            f2 = f6;
                        }
                        float f10 = i13 * f4;
                        float f11 = f3;
                        double d = (f10 + 3.1415927f) - (f9 / 2.0f);
                        double d2 = f;
                        fArr[i10] = -((float) (Math.cos(d2) * Math.sin(d) * 50.0d));
                        fArr[i10 + 1] = (float) (Math.sin(d2) * 50.0d);
                        int i16 = i10 + 3;
                        int i17 = i12;
                        fArr[i10 + 2] = (float) (Math.cos(d2) * Math.cos(d) * 50.0d);
                        fArr2[i11] = f10 / f9;
                        int i18 = i11 + 2;
                        fArr2[i11 + 1] = ((i9 + i14) * f11) / f8;
                        if ((i13 == 0 && i14 == 0) || (i13 == 72 && i14 == 1)) {
                            System.arraycopy(fArr, i10, fArr, i16, 3);
                            i10 += 6;
                            i15 = 2;
                            System.arraycopy(fArr2, i11, fArr2, i18, 2);
                            i11 += 4;
                        } else {
                            i15 = 2;
                            i10 = i16;
                            i11 = i18;
                        }
                        i14++;
                        f6 = f2;
                        i12 = i17;
                        f3 = f11;
                    }
                    i13++;
                    radians2 = f9;
                    i12 = i12;
                }
                radians = f8;
                i9 = i12;
                i4 = 1;
            }
            ia8 ia8Var2 = new ia8(new ka8(fArr, 0, fArr2, i4, 0));
            la8Var = new la8(ia8Var2, ia8Var2, i8);
        }
        this.f.a(j2, la8Var);
    }

    public final SurfaceTexture d() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            yk7.l();
            this.c.a();
            yk7.l();
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            yk7.l();
            int i2 = iArr[0];
            yk7.j(36197, i2);
            this.f2914i = i2;
        } catch (GlUtil$GlException e) {
            te6.c0("SceneRenderer", "Failed to initialize the renderer", e);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f2914i);
        this.j = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new g69(this, 0));
        return this.j;
    }
}
