package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import com.google.android.flexbox.FlexItem;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class u0b {
    public static final Matrix p = new Matrix();
    public final Path a;
    public final Path b;
    public final Matrix c;
    public Paint d;
    public Paint e;
    public PathMeasure f;
    public final r0b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4245h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4246i;
    public float j;
    public float k;
    public int l;
    public String m;
    public Boolean n;
    public final uy o;

    public u0b(u0b u0bVar) {
        this.c = new Matrix();
        this.f4245h = 0.0f;
        this.f4246i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 255;
        this.m = null;
        this.n = null;
        uy uyVar = new uy(0);
        this.o = uyVar;
        this.g = new r0b(u0bVar.g, uyVar);
        this.a = new Path(u0bVar.a);
        this.b = new Path(u0bVar.b);
        this.f4245h = u0bVar.f4245h;
        this.f4246i = u0bVar.f4246i;
        this.j = u0bVar.j;
        this.k = u0bVar.k;
        this.l = u0bVar.l;
        this.m = u0bVar.m;
        String str = u0bVar.m;
        if (str != null) {
            uyVar.put(str, this);
        }
        this.n = u0bVar.n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(r0b r0bVar, Matrix matrix, Canvas canvas, int i2, int i3) {
        int i4;
        float f;
        int i5;
        Matrix matrix2 = r0bVar.a;
        ArrayList arrayList = r0bVar.b;
        matrix2.set(matrix);
        Matrix matrix3 = r0bVar.a;
        matrix3.preConcat(r0bVar.j);
        canvas.save();
        char c = 0;
        int i6 = 0;
        while (i6 < arrayList.size()) {
            s0b s0bVar = (s0b) arrayList.get(i6);
            if (s0bVar instanceof r0b) {
                a((r0b) s0bVar, matrix3, canvas, i2, i3);
            } else {
                if (s0bVar instanceof t0b) {
                    t0b t0bVar = (t0b) s0bVar;
                    float f2 = i2 / this.j;
                    float f3 = i3 / this.k;
                    float fMin = Math.min(f2, f3);
                    Matrix matrix4 = this.c;
                    matrix4.set(matrix3);
                    matrix4.postScale(f2, f3);
                    float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                    matrix3.mapVectors(fArr);
                    float fHypot = (float) Math.hypot(fArr[c], fArr[1]);
                    boolean z = c;
                    i4 = i6;
                    float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                    float f4 = (fArr[z ? 1 : 0] * fArr[3]) - (fArr[1] * fArr[2]);
                    float fMax = Math.max(fHypot, fHypot2);
                    float fAbs = fMax > 0.0f ? Math.abs(f4) / fMax : 0.0f;
                    if (fAbs != 0.0f) {
                        Path path = this.a;
                        path.reset();
                        xm7[] xm7VarArr = t0bVar.a;
                        if (xm7VarArr != null) {
                            xm7.b(xm7VarArr, path);
                        }
                        Path path2 = this.b;
                        path2.reset();
                        if (t0bVar instanceof p0b) {
                            path2.setFillType(t0bVar.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            path2.addPath(path, matrix4);
                            canvas.clipPath(path2);
                        } else {
                            q0b q0bVar = (q0b) t0bVar;
                            float f5 = q0bVar.f3926i;
                            if (f5 != 0.0f || q0bVar.j != 1.0f) {
                                float f6 = q0bVar.k;
                                float f7 = (f5 + f6) % 1.0f;
                                float f8 = (q0bVar.j + f6) % 1.0f;
                                if (this.f == null) {
                                    this.f = new PathMeasure();
                                }
                                this.f.setPath(path, z);
                                float length = this.f.getLength();
                                float f9 = f7 * length;
                                float f10 = f8 * length;
                                path.reset();
                                PathMeasure pathMeasure = this.f;
                                if (f9 > f10) {
                                    pathMeasure.getSegment(f9, length, path, true);
                                    f = 0.0f;
                                    this.f.getSegment(0.0f, f10, path, true);
                                } else {
                                    f = 0.0f;
                                    pathMeasure.getSegment(f9, f10, path, true);
                                }
                                path.rLineTo(f, f);
                            }
                            path2.addPath(path, matrix4);
                            wj1 wj1Var = q0bVar.f;
                            float f11 = 255.0f;
                            if (((Shader) wj1Var.c) == null && wj1Var.b == 0) {
                                f11 = 255.0f;
                                i5 = FlexItem.MAX_SIZE;
                            } else {
                                if (this.e == null) {
                                    i5 = FlexItem.MAX_SIZE;
                                    Paint paint = new Paint(1);
                                    this.e = paint;
                                    paint.setStyle(Paint.Style.FILL);
                                } else {
                                    i5 = FlexItem.MAX_SIZE;
                                }
                                Paint paint2 = this.e;
                                Shader shader = (Shader) wj1Var.c;
                                if (shader != null) {
                                    shader.setLocalMatrix(matrix4);
                                    paint2.setShader(shader);
                                    paint2.setAlpha(Math.round(q0bVar.f3925h * 255.0f));
                                } else {
                                    paint2.setShader(null);
                                    paint2.setAlpha(255);
                                    int i7 = wj1Var.b;
                                    float f12 = q0bVar.f3925h;
                                    PorterDuff.Mode mode = x0b.j;
                                    paint2.setColor((i7 & i5) | (((int) (Color.alpha(i7) * f12)) << 24));
                                }
                                paint2.setColorFilter(null);
                                path2.setFillType(q0bVar.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                canvas.drawPath(path2, paint2);
                            }
                            wj1 wj1Var2 = q0bVar.d;
                            if (((Shader) wj1Var2.c) != null || wj1Var2.b != 0) {
                                if (this.d == null) {
                                    Paint paint3 = new Paint(1);
                                    this.d = paint3;
                                    paint3.setStyle(Paint.Style.STROKE);
                                }
                                Paint paint4 = this.d;
                                Paint.Join join = q0bVar.m;
                                if (join != null) {
                                    paint4.setStrokeJoin(join);
                                }
                                Paint.Cap cap = q0bVar.l;
                                if (cap != null) {
                                    paint4.setStrokeCap(cap);
                                }
                                paint4.setStrokeMiter(q0bVar.n);
                                Shader shader2 = (Shader) wj1Var2.c;
                                if (shader2 != null) {
                                    shader2.setLocalMatrix(matrix4);
                                    paint4.setShader(shader2);
                                    paint4.setAlpha(Math.round(q0bVar.g * f11));
                                } else {
                                    paint4.setShader(null);
                                    paint4.setAlpha(255);
                                    int i8 = wj1Var2.b;
                                    float f13 = q0bVar.g;
                                    PorterDuff.Mode mode2 = x0b.j;
                                    paint4.setColor((i8 & i5) | (((int) (Color.alpha(i8) * f13)) << 24));
                                }
                                paint4.setColorFilter(null);
                                paint4.setStrokeWidth(q0bVar.e * fMin * fAbs);
                                canvas.drawPath(path2, paint4);
                            }
                        }
                    }
                }
                i6 = i4 + 1;
                c = 0;
            }
            i4 = i6;
            i6 = i4 + 1;
            c = 0;
        }
        canvas.restore();
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.l;
    }

    public void setAlpha(float f) {
        setRootAlpha((int) (f * 255.0f));
    }

    public void setRootAlpha(int i2) {
        this.l = i2;
    }

    public u0b() {
        this.c = new Matrix();
        this.f4245h = 0.0f;
        this.f4246i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 255;
        this.m = null;
        this.n = null;
        this.o = new uy(0);
        this.g = new r0b();
        this.a = new Path();
        this.b = new Path();
    }
}
