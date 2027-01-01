package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.util.Log;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import io.bidmachine.media3.common.util.GlUtil$GlException;
import java.nio.Buffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class nr9 implements GLSurfaceView.Renderer, th7, uh7 {
    public final /* synthetic */ int a;
    public final float[] b;
    public final float[] c;
    public final float[] d;
    public final float[] e;
    public final float[] f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3752h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f3753i;
    public final float[] j;
    public final Object k;
    public final /* synthetic */ GLSurfaceView l;

    public nr9(SphericalGLSurfaceView sphericalGLSurfaceView, i69 i69Var) {
        this.a = 1;
        this.l = sphericalGLSurfaceView;
        this.b = new float[16];
        this.c = new float[16];
        float[] fArr = new float[16];
        this.d = fArr;
        float[] fArr2 = new float[16];
        this.e = fArr2;
        float[] fArr3 = new float[16];
        this.f = fArr3;
        this.f3753i = new float[16];
        this.j = new float[16];
        this.k = i69Var;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr2, 0);
        Matrix.setIdentityM(fArr3, 0);
        this.f3752h = 3.1415927f;
    }

    private final void b(GL10 gl10) {
        float[] fArr;
        Object objD;
        synchronized (this) {
            Matrix.multiplyMM(this.j, 0, this.d, 0, this.f, 0);
            Matrix.multiplyMM(this.f3753i, 0, this.e, 0, this.j, 0);
        }
        Matrix.multiplyMM(this.c, 0, this.b, 0, this.f3753i, 0);
        h69 h69Var = (h69) this.k;
        float[] fArr2 = this.c;
        GLES20.glClear(16384);
        try {
            yk7.l();
        } catch (GlUtil$GlException e) {
            te6.c0("SceneRenderer", "Failed to draw a frame", e);
        }
        if (h69Var.a.compareAndSet(true, false)) {
            SurfaceTexture surfaceTexture = h69Var.j;
            surfaceTexture.getClass();
            surfaceTexture.updateTexImage();
            try {
                yk7.l();
            } catch (GlUtil$GlException e2) {
                te6.c0("SceneRenderer", "Failed to draw a frame", e2);
            }
            if (h69Var.b.compareAndSet(true, false)) {
                Matrix.setIdentityM(h69Var.g, 0);
            }
            long timestamp = h69Var.j.getTimestamp();
            dda ddaVar = h69Var.e;
            synchronized (ddaVar) {
                objD = ddaVar.d(timestamp, false);
            }
            Long l = (Long) objD;
            if (l != null) {
                h20 h20Var = h69Var.d;
                float[] fArr3 = h69Var.g;
                float[] fArr4 = (float[]) ((dda) h20Var.d).f(l.longValue());
                if (fArr4 != null) {
                    float[] fArr5 = (float[]) h20Var.c;
                    float f = fArr4[0];
                    float f2 = -fArr4[1];
                    float f3 = -fArr4[2];
                    float length = Matrix.length(f, f2, f3);
                    if (length != 0.0f) {
                        Matrix.setRotateM(fArr5, 0, (float) Math.toDegrees(length), f / length, f2 / length, f3 / length);
                    } else {
                        Matrix.setIdentityM(fArr5, 0);
                    }
                    if (!h20Var.a) {
                        h20.d((float[]) h20Var.b, (float[]) h20Var.c);
                        h20Var.a = true;
                    }
                    Matrix.multiplyMM(fArr3, 0, (float[]) h20Var.b, 0, (float[]) h20Var.c, 0);
                }
            }
            la8 la8Var = (la8) h69Var.f.f(timestamp);
            if (la8Var != null) {
                oa8 oa8Var = h69Var.c;
                oa8Var.getClass();
                if (oa8.b(la8Var)) {
                    oa8Var.b = la8Var.c;
                    oa8Var.f3788h = new na8(la8Var.a.a[0]);
                    if (!la8Var.d) {
                        ka8 ka8Var = la8Var.b.a[0];
                        float[] fArr6 = ka8Var.c;
                        int length2 = fArr6.length;
                        yk7.p(fArr6);
                        yk7.p(ka8Var.d);
                    }
                }
            }
        }
        Matrix.multiplyMM(h69Var.f2913h, 0, fArr2, 0, h69Var.g, 0);
        oa8 oa8Var2 = h69Var.c;
        int i2 = h69Var.f2914i;
        float[] fArr7 = h69Var.f2913h;
        na8 na8Var = (na8) oa8Var2.f3788h;
        if (na8Var == null) {
            return;
        }
        int i3 = oa8Var2.b;
        if (i3 == 1) {
            fArr = oa8.k;
        } else {
            fArr = i3 == 2 ? oa8.l : oa8.j;
        }
        GLES20.glUniformMatrix3fv(oa8Var2.d, 1, false, fArr, 0);
        GLES20.glUniformMatrix4fv(oa8Var2.c, 1, false, fArr7, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i2);
        GLES20.glUniform1i(oa8Var2.g, 0);
        try {
            yk7.l();
        } catch (GlUtil$GlException e3) {
            Log.e("ProjectionRenderer", "Failed to bind uniforms", e3);
        }
        GLES20.glVertexAttribPointer(oa8Var2.e, 3, 5126, false, 12, (Buffer) na8Var.b);
        try {
            yk7.l();
        } catch (GlUtil$GlException e4) {
            Log.e("ProjectionRenderer", "Failed to load position data", e4);
        }
        GLES20.glVertexAttribPointer(oa8Var2.f, 2, 5126, false, 8, (Buffer) na8Var.c);
        try {
            yk7.l();
        } catch (GlUtil$GlException e5) {
            Log.e("ProjectionRenderer", "Failed to load texture data", e5);
        }
        GLES20.glDrawArrays(na8Var.d, 0, na8Var.a);
        try {
            yk7.l();
        } catch (GlUtil$GlException e6) {
            Log.e("ProjectionRenderer", "Failed to render", e6);
        }
    }

    @Override // defpackage.th7, defpackage.uh7
    public final synchronized void a(float[] fArr, float f) {
        int i2 = this.a;
        synchronized (this) {
            switch (i2) {
                case 0:
                    float[] fArr2 = this.d;
                    System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
                    float f2 = -f;
                    this.f3752h = f2;
                    Matrix.setRotateM(this.e, 0, -this.g, (float) Math.cos(f2), (float) Math.sin(this.f3752h), 0.0f);
                    return;
                default:
                    float[] fArr3 = this.d;
                    System.arraycopy(fArr, 0, fArr3, 0, fArr3.length);
                    float f3 = -f;
                    this.f3752h = f3;
                    Matrix.setRotateM(this.e, 0, -this.g, (float) Math.cos(f3), (float) Math.sin(this.f3752h), 0.0f);
                    return;
            }
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        Object objD;
        Object objD2;
        Object objD3;
        switch (this.a) {
            case 0:
                b(gl10);
                return;
            default:
                synchronized (this) {
                    Matrix.multiplyMM(this.j, 0, this.d, 0, this.f, 0);
                    Matrix.multiplyMM(this.f3753i, 0, this.e, 0, this.j, 0);
                    break;
                }
                Matrix.multiplyMM(this.c, 0, this.b, 0, this.f3753i, 0);
                i69 i69Var = (i69) this.k;
                float[] fArr = this.c;
                GLES20.glClear(16384);
                try {
                    in7.n();
                } catch (com.google.android.exoplayer2.util.GlUtil$GlException e) {
                    hw6.X("SceneRenderer", "Failed to draw a frame", e);
                }
                if (i69Var.a.compareAndSet(true, false)) {
                    SurfaceTexture surfaceTexture = i69Var.j;
                    surfaceTexture.getClass();
                    surfaceTexture.updateTexImage();
                    try {
                        in7.n();
                    } catch (com.google.android.exoplayer2.util.GlUtil$GlException e2) {
                        hw6.X("SceneRenderer", "Failed to draw a frame", e2);
                    }
                    if (i69Var.b.compareAndSet(true, false)) {
                        Matrix.setIdentityM(i69Var.g, 0);
                    }
                    long timestamp = i69Var.j.getTimestamp();
                    dda ddaVar = i69Var.e;
                    synchronized (ddaVar) {
                        objD = ddaVar.d(timestamp, false);
                    }
                    Long l = (Long) objD;
                    if (l != null) {
                        h20 h20Var = i69Var.d;
                        float[] fArr2 = i69Var.g;
                        long jLongValue = l.longValue();
                        dda ddaVar2 = (dda) h20Var.d;
                        synchronized (ddaVar2) {
                            objD3 = ddaVar2.d(jLongValue, true);
                        }
                        float[] fArr3 = (float[]) objD3;
                        if (fArr3 != null) {
                            float[] fArr4 = (float[]) h20Var.c;
                            float f = fArr3[0];
                            float f2 = -fArr3[1];
                            float f3 = -fArr3[2];
                            float length = Matrix.length(f, f2, f3);
                            if (length != 0.0f) {
                                Matrix.setRotateM(fArr4, 0, (float) Math.toDegrees(length), f / length, f2 / length, f3 / length);
                            } else {
                                Matrix.setIdentityM(fArr4, 0);
                            }
                            if (!h20Var.a) {
                                h20.e((float[]) h20Var.b, (float[]) h20Var.c);
                                h20Var.a = true;
                            }
                            Matrix.multiplyMM(fArr2, 0, (float[]) h20Var.b, 0, (float[]) h20Var.c, 0);
                        }
                    }
                    dda ddaVar3 = i69Var.f;
                    synchronized (ddaVar3) {
                        objD2 = ddaVar3.d(timestamp, true);
                    }
                    ma8 ma8Var = (ma8) objD2;
                    if (ma8Var != null) {
                        oa8 oa8Var = i69Var.c;
                        oa8Var.getClass();
                        if (oa8.c(ma8Var)) {
                            oa8Var.b = ma8Var.c;
                            oa8Var.f3788h = new na8(ma8Var.a.a[0], false);
                            if (!ma8Var.d) {
                                ka8 ka8Var = ma8Var.b.a[0];
                                float[] fArr5 = ka8Var.c;
                                int length2 = fArr5.length;
                                in7.t(fArr5);
                                in7.t(ka8Var.d);
                            }
                        }
                    }
                }
                Matrix.multiplyMM(i69Var.f2995h, 0, fArr, 0, i69Var.g, 0);
                oa8 oa8Var2 = i69Var.c;
                int i2 = i69Var.f2996i;
                float[] fArr6 = i69Var.f2995h;
                na8 na8Var = (na8) oa8Var2.f3788h;
                if (na8Var == null) {
                    return;
                }
                int i3 = oa8Var2.b;
                GLES20.glUniformMatrix3fv(oa8Var2.d, 1, false, i3 == 1 ? oa8.n : i3 == 2 ? oa8.o : oa8.m, 0);
                GLES20.glUniformMatrix4fv(oa8Var2.c, 1, false, fArr6, 0);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(36197, i2);
                GLES20.glUniform1i(oa8Var2.g, 0);
                try {
                    in7.n();
                } catch (com.google.android.exoplayer2.util.GlUtil$GlException e3) {
                    Log.e("ProjectionRenderer", "Failed to bind uniforms", e3);
                }
                GLES20.glVertexAttribPointer(oa8Var2.e, 3, 5126, false, 12, (Buffer) na8Var.b);
                try {
                    in7.n();
                } catch (com.google.android.exoplayer2.util.GlUtil$GlException e4) {
                    Log.e("ProjectionRenderer", "Failed to load position data", e4);
                }
                GLES20.glVertexAttribPointer(oa8Var2.f, 2, 5126, false, 8, (Buffer) na8Var.c);
                try {
                    in7.n();
                } catch (com.google.android.exoplayer2.util.GlUtil$GlException e5) {
                    Log.e("ProjectionRenderer", "Failed to load texture data", e5);
                }
                GLES20.glDrawArrays(na8Var.d, 0, na8Var.a);
                try {
                    in7.n();
                    return;
                } catch (com.google.android.exoplayer2.util.GlUtil$GlException e6) {
                    Log.e("ProjectionRenderer", "Failed to render", e6);
                    return;
                }
                break;
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i2, int i3) {
        switch (this.a) {
            case 0:
                GLES20.glViewport(0, 0, i2, i3);
                float f = i2 / i3;
                Matrix.perspectiveM(this.b, 0, f > 1.0f ? (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f))) * 2.0d) : 90.0f, f, 0.1f, 100.0f);
                break;
            default:
                GLES20.glViewport(0, 0, i2, i3);
                float f2 = i2 / i3;
                Matrix.perspectiveM(this.b, 0, f2 > 1.0f ? (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f2))) * 2.0d) : 90.0f, f2, 0.1f, 100.0f);
                break;
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        int i2 = this.a;
        synchronized (this) {
            switch (i2) {
                case 0:
                    io.bidmachine.media3.exoplayer.video.spherical.SphericalGLSurfaceView sphericalGLSurfaceView = (io.bidmachine.media3.exoplayer.video.spherical.SphericalGLSurfaceView) this.l;
                    sphericalGLSurfaceView.e.post(new fr7(27, sphericalGLSurfaceView, ((h69) this.k).d()));
                    return;
                default:
                    SphericalGLSurfaceView sphericalGLSurfaceView2 = (SphericalGLSurfaceView) this.l;
                    sphericalGLSurfaceView2.e.post(new fr7(26, sphericalGLSurfaceView2, ((i69) this.k).d()));
                    return;
            }
        }
    }

    public nr9(io.bidmachine.media3.exoplayer.video.spherical.SphericalGLSurfaceView sphericalGLSurfaceView, h69 h69Var) {
        this.a = 0;
        this.l = sphericalGLSurfaceView;
        this.b = new float[16];
        this.c = new float[16];
        float[] fArr = new float[16];
        this.d = fArr;
        float[] fArr2 = new float[16];
        this.e = fArr2;
        float[] fArr3 = new float[16];
        this.f = fArr3;
        this.f3753i = new float[16];
        this.j = new float[16];
        this.k = h69Var;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr2, 0);
        Matrix.setIdentityM(fArr3, 0);
        this.f3752h = 3.1415927f;
    }
}
