package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.tapjoy.TJAdUnitConstants;
import defpackage.beb;
import defpackage.fcb;
import defpackage.gn6;
import defpackage.kn6;
import defpackage.qn6;
import defpackage.rx;
import defpackage.uy0;
import defpackage.we8;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class MotionTelltales extends MockView {
    public final Paint l;
    public MotionLayout m;
    public final float[] n;
    public final Matrix o;
    public int p;
    public int q;
    public float r;

    public MotionTelltales(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = new Paint();
        this.n = new float[2];
        this.o = new Matrix();
        this.p = 0;
        this.q = -65281;
        this.r = 0.25f;
        b(context, attributeSet);
    }

    public final void b(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, we8.t);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == 0) {
                    this.q = typedArrayObtainStyledAttributes.getColor(index, this.q);
                } else if (index == 2) {
                    this.p = typedArrayObtainStyledAttributes.getInt(index, this.p);
                } else if (index == 1) {
                    this.r = typedArrayObtainStyledAttributes.getFloat(index, this.r);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        int i3 = this.q;
        Paint paint = this.l;
        paint.setColor(i3);
        paint.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i2;
        Matrix matrix;
        int i3;
        float f;
        float[] fArr;
        int i4;
        int i5;
        int i6;
        char c;
        fcb fcbVar;
        double[] dArr;
        uy0 uy0Var;
        MotionTelltales motionTelltales = this;
        super.onDraw(canvas);
        Matrix matrix2 = motionTelltales.getMatrix();
        Matrix matrix3 = motionTelltales.o;
        matrix2.invert(matrix3);
        if (motionTelltales.m == null) {
            ViewParent parent = motionTelltales.getParent();
            if (parent instanceof MotionLayout) {
                motionTelltales.m = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = motionTelltales.getWidth();
        int height = motionTelltales.getHeight();
        int i7 = 5;
        float[] fArr2 = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        int i8 = 0;
        while (i8 < i7) {
            float f2 = fArr2[i8];
            int i9 = 0;
            while (i9 < i7) {
                float f3 = fArr2[i9];
                MotionLayout motionLayout = motionTelltales.m;
                int i10 = motionTelltales.p;
                float fA = motionLayout.v;
                float f4 = motionLayout.G;
                if (motionLayout.t != null) {
                    float fSignum = Math.signum(motionLayout.I - f4);
                    float interpolation = motionLayout.t.getInterpolation(motionLayout.G + 1.0E-5f);
                    float interpolation2 = motionLayout.t.getInterpolation(motionLayout.G);
                    fA = (((interpolation - interpolation2) / 1.0E-5f) * fSignum) / motionLayout.E;
                    f4 = interpolation2;
                }
                kn6 kn6Var = motionLayout.t;
                if (kn6Var != null) {
                    fA = kn6Var.a();
                }
                float f5 = fA;
                gn6 gn6Var = (gn6) motionLayout.C.get(motionTelltales);
                int i11 = i10 & 1;
                float[] fArr3 = motionTelltales.n;
                if (i11 == 0) {
                    int width2 = motionTelltales.getWidth();
                    int height2 = motionTelltales.getHeight();
                    float[] fArr4 = gn6Var.v;
                    c = 0;
                    qn6 qn6Var = gn6Var.f;
                    float fB = gn6Var.b(fArr4, f4);
                    f = f5;
                    HashMap map = gn6Var.y;
                    fArr = fArr2;
                    beb bebVar = map == null ? null : (beb) map.get("translationX");
                    i4 = i8;
                    HashMap map2 = gn6Var.y;
                    beb bebVar2 = map2 == null ? null : (beb) map2.get("translationY");
                    float f6 = f2;
                    HashMap map3 = gn6Var.y;
                    beb bebVar3 = map3 == null ? null : (beb) map3.get(TJAdUnitConstants.String.ROTATION);
                    i5 = i9;
                    HashMap map4 = gn6Var.y;
                    i3 = height;
                    beb bebVar4 = map4 == null ? null : (beb) map4.get("scaleX");
                    i2 = width;
                    HashMap map5 = gn6Var.y;
                    matrix = matrix3;
                    beb bebVar5 = map5 == null ? null : (beb) map5.get("scaleY");
                    HashMap map6 = gn6Var.z;
                    fcb fcbVar2 = map6 == null ? null : (fcb) map6.get("translationX");
                    HashMap map7 = gn6Var.z;
                    fcb fcbVar3 = map7 == null ? null : (fcb) map7.get("translationY");
                    HashMap map8 = gn6Var.z;
                    fcb fcbVar4 = map8 == null ? null : (fcb) map8.get(TJAdUnitConstants.String.ROTATION);
                    HashMap map9 = gn6Var.z;
                    fcb fcbVar5 = map9 == null ? null : (fcb) map9.get("scaleX");
                    HashMap map10 = gn6Var.z;
                    fcb fcbVar6 = map10 != null ? (fcb) map10.get("scaleY") : null;
                    uy0 uy0Var2 = new uy0();
                    i6 = i10;
                    uy0Var2.e = 0.0f;
                    uy0Var2.d = 0.0f;
                    uy0Var2.c = 0.0f;
                    uy0Var2.b = 0.0f;
                    uy0Var2.a = 0.0f;
                    if (bebVar3 != null) {
                        uy0Var2.e = (float) bebVar3.a.v(fB);
                        uy0Var2.f = bebVar3.a(fB);
                    }
                    if (bebVar != null) {
                        uy0Var2.c = (float) bebVar.a.v(fB);
                    }
                    if (bebVar2 != null) {
                        uy0Var2.d = (float) bebVar2.a.v(fB);
                    }
                    if (bebVar4 != null) {
                        uy0Var2.a = (float) bebVar4.a.v(fB);
                    }
                    if (bebVar5 != null) {
                        uy0Var2.b = (float) bebVar5.a.v(fB);
                    }
                    if (fcbVar4 != null) {
                        uy0Var2.e = fcbVar4.b(fB);
                    }
                    if (fcbVar2 != null) {
                        uy0Var2.c = fcbVar2.b(fB);
                    }
                    if (fcbVar3 != null) {
                        uy0Var2.d = fcbVar3.b(fB);
                    }
                    fcb fcbVar7 = fcbVar5;
                    if (fcbVar5 != null) {
                        uy0Var2.a = fcbVar7.b(fB);
                    }
                    if (fcbVar6 != null) {
                        fcbVar = fcbVar6;
                        uy0Var2.b = fcbVar.b(fB);
                    } else {
                        fcbVar = fcbVar6;
                    }
                    rx rxVar = gn6Var.k;
                    if (rxVar != null) {
                        double[] dArr2 = gn6Var.p;
                        if (dArr2.length > 0) {
                            double d = fB;
                            rxVar.s(d, dArr2);
                            gn6Var.k.w(d, gn6Var.q);
                            int[] iArr = gn6Var.o;
                            double[] dArr3 = gn6Var.q;
                            double[] dArr4 = gn6Var.p;
                            qn6Var.getClass();
                            qn6.f(f3, f6, fArr3, iArr, dArr3, dArr4);
                            fArr3 = fArr3;
                            f2 = f6;
                            f3 = f3;
                            uy0Var = uy0Var2;
                        } else {
                            uy0Var = uy0Var2;
                            f3 = f3;
                            f2 = f6;
                            fArr3 = fArr3;
                        }
                        uy0Var.a(f3, f2, width2, height2, fArr3);
                    } else if (gn6Var.j != null) {
                        fArr3 = fArr3;
                        double dB = gn6Var.b(fArr4, fB);
                        gn6Var.j[0].w(dB, gn6Var.q);
                        gn6Var.j[0].s(dB, gn6Var.p);
                        float f7 = fArr4[0];
                        int i12 = 0;
                        while (true) {
                            dArr = gn6Var.q;
                            if (i12 >= dArr.length) {
                                break;
                            }
                            dArr[i12] = dArr[i12] * ((double) f7);
                            i12++;
                        }
                        int[] iArr2 = gn6Var.o;
                        double[] dArr5 = gn6Var.p;
                        qn6Var.getClass();
                        qn6.f(f3, f6, fArr3, iArr2, dArr, dArr5);
                        fArr3 = fArr3;
                        f2 = f6;
                        f3 = f3;
                        uy0Var2.a(f3, f2, width2, height2, fArr3);
                    } else {
                        qn6 qn6Var2 = gn6Var.g;
                        float f8 = qn6Var2.e - qn6Var.e;
                        float f9 = qn6Var2.f - qn6Var.f;
                        float f10 = qn6Var2.g - qn6Var.g;
                        float f11 = f9 + (qn6Var2.f3979h - qn6Var.f3979h);
                        fArr3[0] = ((f8 + f10) * f3) + ((1.0f - f3) * f8);
                        fArr3[1] = (f11 * f6) + ((1.0f - f6) * f9);
                        uy0Var2.e = 0.0f;
                        uy0Var2.d = 0.0f;
                        uy0Var2.c = 0.0f;
                        uy0Var2.b = 0.0f;
                        uy0Var2.a = 0.0f;
                        if (bebVar3 != null) {
                            uy0Var2.e = (float) bebVar3.a.v(fB);
                            uy0Var2.f = bebVar3.a(fB);
                        }
                        if (bebVar != null) {
                            fArr3 = fArr3;
                            fArr3 = fArr3;
                            uy0Var2.c = (float) bebVar.a.v(fB);
                        }
                        if (bebVar2 != null) {
                            uy0Var2.d = (float) bebVar2.a.v(fB);
                        }
                        if (bebVar4 != null) {
                            uy0Var2.a = (float) bebVar4.a.v(fB);
                        }
                        if (bebVar5 != null) {
                            uy0Var2.b = (float) bebVar5.a.v(fB);
                        }
                        if (fcbVar4 != null) {
                            uy0Var2.e = fcbVar4.b(fB);
                        }
                        if (fcbVar2 != null) {
                            uy0Var2.c = fcbVar2.b(fB);
                        }
                        if (fcbVar3 != null) {
                            uy0Var2.d = fcbVar3.b(fB);
                        }
                        if (fcbVar7 != null) {
                            uy0Var2.a = fcbVar7.b(fB);
                        }
                        if (fcbVar != null) {
                            uy0Var2.b = fcbVar.b(fB);
                        }
                        f3 = f3;
                        f2 = f6;
                        uy0Var2.a(f3, f2, width2, height2, fArr3);
                    }
                } else {
                    i2 = width;
                    matrix = matrix3;
                    i3 = height;
                    f = f5;
                    fArr = fArr2;
                    i4 = i8;
                    i5 = i9;
                    i6 = i10;
                    c = 0;
                    gn6Var.d(f4, f3, f2, fArr3);
                }
                if (i6 < 2) {
                    fArr3[c] = fArr3[c] * f;
                    fArr3[1] = fArr3[1] * f;
                }
                motionTelltales = this;
                float[] fArr5 = motionTelltales.n;
                matrix3 = matrix;
                matrix3.mapVectors(fArr5);
                int i13 = i2;
                float f12 = i13 * f3;
                int i14 = i3;
                float f13 = i14 * f2;
                float f14 = fArr5[c];
                float f15 = motionTelltales.r;
                float f16 = f13 - (fArr5[1] * f15);
                matrix3.mapVectors(fArr5);
                canvas.drawLine(f12, f13, f12 - (f14 * f15), f16, motionTelltales.l);
                i9 = i5 + 1;
                width = i13;
                height = i14;
                fArr2 = fArr;
                i8 = i4;
                i7 = 5;
            }
            i8++;
            height = height;
            i7 = 5;
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        postInvalidate();
    }

    public void setText(CharSequence charSequence) {
        this.f = charSequence.toString();
        requestLayout();
    }

    public MotionTelltales(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.l = new Paint();
        this.n = new float[2];
        this.o = new Matrix();
        this.p = 0;
        this.q = -65281;
        this.r = 0.25f;
        b(context, attributeSet);
    }
}
