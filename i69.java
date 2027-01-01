package defpackage;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.EGL14;
import android.opengl.GLES20;
import com.google.android.exoplayer2.util.GlUtil$GlException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class i69 implements i4b, ez0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2996i;
    public SurfaceTexture j;
    public byte[] m;
    public final AtomicBoolean a = new AtomicBoolean();
    public final AtomicBoolean b = new AtomicBoolean(true);
    public final oa8 c = new oa8(1);
    public final h20 d = new h20(4);
    public final dda e = new dda(1);
    public final dda f = new dda(1);
    public final float[] g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f2995h = new float[16];
    public volatile int k = 0;
    public int l = -1;

    @Override // defpackage.ez0
    public final void a(long j, float[] fArr) {
        ((dda) this.d.d).a(j, fArr);
    }

    @Override // defpackage.ez0
    public final void b() {
        this.e.b();
        h20 h20Var = this.d;
        ((dda) h20Var.d).b();
        h20Var.a = false;
        this.b.set(true);
    }

    @Override // defpackage.i4b
    public final void c(long j, long j2, ox3 ox3Var, MediaFormat mediaFormat) {
        float f;
        float f2;
        ArrayList arrayListF0;
        this.e.a(j2, Long.valueOf(j));
        byte[] bArr = ox3Var.v;
        int i2 = ox3Var.w;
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
        ma8 ma8Var = null;
        if (bArr3 != null) {
            int i5 = this.l;
            hl7 hl7Var = new hl7(bArr3);
            try {
                hl7Var.B(4);
                int iD = hl7Var.d();
                hl7Var.A(0);
                if (iD == 1886547818) {
                    hl7Var.B(8);
                    int i6 = hl7Var.b;
                    int i7 = hl7Var.c;
                    while (true) {
                        if (i6 < i7) {
                            int iD2 = hl7Var.d() + i6;
                            if (iD2 > i6 && iD2 <= i7) {
                                int iD3 = hl7Var.d();
                                if (iD3 != 2037673328 && iD3 != 1836279920) {
                                    hl7Var.A(iD2);
                                    i6 = iD2;
                                }
                                hl7Var.z(iD2);
                                arrayListF0 = hya.f0(hl7Var);
                            }
                        }
                        arrayListF0 = null;
                    }
                } else {
                    arrayListF0 = hya.f0(hl7Var);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            if (arrayListF0 != null) {
                int size = arrayListF0.size();
                if (size == 1) {
                    ja8 ja8Var = (ja8) arrayListF0.get(0);
                    ma8Var = new ma8(ja8Var, ja8Var, i5);
                } else if (size == 2) {
                    ma8Var = new ma8((ja8) arrayListF0.get(0), (ja8) arrayListF0.get(1), i5);
                }
            }
        }
        if (ma8Var == null || !oa8.c(ma8Var)) {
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
            ja8 ja8Var2 = new ja8(new ka8(fArr, 0, fArr2, i4, 1));
            ma8Var = new ma8(ja8Var2, ja8Var2, i8);
        }
        this.f.a(j2, ma8Var);
    }

    public final SurfaceTexture d() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            in7.n();
            this.c.a();
            in7.n();
            in7.o("No current context", !iya.a(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT));
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            in7.n();
            int i2 = iArr[0];
            in7.j(36197, i2);
            this.f2996i = i2;
        } catch (GlUtil$GlException e) {
            hw6.X("SceneRenderer", "Failed to initialize the renderer", e);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f2996i);
        this.j = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new g69(this, 1));
        return this.j;
    }
}
