package defpackage;

import android.opengl.GLES20;
import android.util.Log;
import io.bidmachine.media3.common.util.GlUtil$GlException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class oa8 {
    public static final float[] j = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    public static final float[] k = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};
    public static final float[] l = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    public static final float[] m = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    public static final float[] n = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};
    public static final float[] o = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f3788h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f3789i;

    public /* synthetic */ oa8(int i2) {
        this.a = i2;
    }

    public static boolean b(la8 la8Var) {
        ia8 ia8Var = la8Var.a;
        ia8 ia8Var2 = la8Var.b;
        ka8[] ka8VarArr = ia8Var.a;
        if (ka8VarArr.length == 1 && ka8VarArr[0].a == 0) {
            ka8[] ka8VarArr2 = ia8Var2.a;
            if (ka8VarArr2.length == 1 && ka8VarArr2[0].a == 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean c(ma8 ma8Var) {
        ja8 ja8Var = ma8Var.a;
        ja8 ja8Var2 = ma8Var.b;
        ka8[] ka8VarArr = ja8Var.a;
        if (ka8VarArr.length == 1 && ka8VarArr[0].a == 0) {
            ka8[] ka8VarArr2 = ja8Var2.a;
            if (ka8VarArr2.length == 1 && ka8VarArr2[0].a == 0) {
                return true;
            }
        }
        return false;
    }

    public final void a() {
        switch (this.a) {
            case 0:
                try {
                    rha rhaVar = new rha("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n", 2);
                    this.f3789i = rhaVar;
                    this.c = GLES20.glGetUniformLocation(rhaVar.b, "uMvpMatrix");
                    this.d = GLES20.glGetUniformLocation(((rha) this.f3789i).b, "uTexMatrix");
                    this.e = ((rha) this.f3789i).e("aPosition");
                    this.f = ((rha) this.f3789i).e("aTexCoords");
                    this.g = GLES20.glGetUniformLocation(((rha) this.f3789i).b, "uTexture");
                } catch (GlUtil$GlException e) {
                    Log.e("ProjectionRenderer", "Failed to initialize the program", e);
                }
                break;
            default:
                try {
                    rha rhaVar2 = new rha("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n", 3);
                    this.f3789i = rhaVar2;
                    this.c = GLES20.glGetUniformLocation(rhaVar2.b, "uMvpMatrix");
                    this.d = GLES20.glGetUniformLocation(((rha) this.f3789i).b, "uTexMatrix");
                    this.e = ((rha) this.f3789i).e("aPosition");
                    this.f = ((rha) this.f3789i).e("aTexCoords");
                    this.g = GLES20.glGetUniformLocation(((rha) this.f3789i).b, "uTexture");
                } catch (com.google.android.exoplayer2.util.GlUtil$GlException e2) {
                    Log.e("ProjectionRenderer", "Failed to initialize the program", e2);
                    return;
                }
                break;
        }
    }
}
