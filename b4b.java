package defpackage;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.Log;
import com.google.android.exoplayer2.util.GlUtil$GlException;
import com.google.android.exoplayer2.video.VideoDecoderGLSurfaceView;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class b4b implements GLSurfaceView.Renderer {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f314h = {"y_tex", "u_tex", "v_tex"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final FloatBuffer f315i = in7.t(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});
    public final VideoDecoderGLSurfaceView a;
    public final int[] b = new int[3];
    public final int[] c = new int[3];
    public final int[] d = new int[3];
    public final int[] e = new int[3];
    public final AtomicReference f = new AtomicReference();
    public rha g;

    public b4b(VideoDecoderGLSurfaceView videoDecoderGLSurfaceView) {
        this.a = videoDecoderGLSurfaceView;
        for (int i2 = 0; i2 < 3; i2++) {
            int[] iArr = this.d;
            this.e[i2] = -1;
            iArr[i2] = -1;
        }
    }

    public final void a() {
        int[] iArr = this.b;
        try {
            GLES20.glGenTextures(3, iArr, 0);
            for (int i2 = 0; i2 < 3; i2++) {
                rha rhaVar = this.g;
                GLES20.glUniform1i(GLES20.glGetUniformLocation(rhaVar.b, f314h[i2]), i2);
                GLES20.glActiveTexture(33984 + i2);
                in7.j(3553, iArr[i2]);
            }
            in7.n();
        } catch (GlUtil$GlException e) {
            Log.e("VideoDecoderGLSV", "Failed to set up the textures", e);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        if (this.f.getAndSet(null) == null) {
            return;
        }
        j2b.c();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i2, int i3) {
        GLES20.glViewport(0, 0, i2, i3);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        int[] iArr = this.c;
        try {
            rha rhaVar = new rha("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n", 3);
            this.g = rhaVar;
            GLES20.glVertexAttribPointer(rhaVar.e("in_pos"), 2, 5126, false, 0, (Buffer) f315i);
            iArr[0] = this.g.e("in_tc_y");
            iArr[1] = this.g.e("in_tc_u");
            iArr[2] = this.g.e("in_tc_v");
            GLES20.glGetUniformLocation(this.g.b, "mColorConversion");
            in7.n();
            a();
            in7.n();
        } catch (GlUtil$GlException e) {
            Log.e("VideoDecoderGLSV", "Failed to set up the textures and program", e);
        }
    }
}
