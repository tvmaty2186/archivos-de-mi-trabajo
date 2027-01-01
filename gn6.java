package defpackage;

import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.constraintlayout.utils.widget.MotionLabel;
import com.tapjoy.TJAdUnitConstants;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class gn6 {
    public final View b;
    public final int c;
    public jx6[] j;
    public rx k;
    public int[] o;
    public double[] p;
    public double[] q;
    public String[] r;
    public int[] s;
    public HashMap x;
    public HashMap y;
    public HashMap z;
    public final Rect a = new Rect();
    public boolean d = false;
    public int e = -1;
    public final qn6 f = new qn6();
    public final qn6 g = new qn6();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final en6 f2871h = new en6();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final en6 f2872i = new en6();
    public float l = Float.NaN;
    public float m = 0.0f;
    public float n = 1.0f;
    public final float[] t = new float[4];
    public final ArrayList u = new ArrayList();
    public final float[] v = new float[1];
    public final ArrayList w = new ArrayList();
    public int A = -1;
    public int B = -1;
    public View C = null;
    public int D = -1;
    public float E = Float.NaN;
    public Interpolator F = null;
    public boolean G = false;

    public gn6(View view) {
        this.b = view;
        this.c = view.getId();
        view.getLayoutParams();
    }

    public static void g(Rect rect, Rect rect2, int i2, int i3, int i4) {
        if (i2 == 1) {
            int i5 = rect.left + rect.right;
            rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
            rect2.top = i4 - ((rect.height() + i5) / 2);
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        if (i2 == 2) {
            int i6 = rect.left + rect.right;
            rect2.left = i3 - ((rect.width() + (rect.top + rect.bottom)) / 2);
            rect2.top = (i6 - rect.height()) / 2;
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        if (i2 == 3) {
            int i7 = rect.left + rect.right;
            rect2.left = ((rect.height() / 2) + rect.top) - (i7 / 2);
            rect2.top = i4 - ((rect.height() + i7) / 2);
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        if (i2 != 4) {
            return;
        }
        int i8 = rect.left + rect.right;
        rect2.left = i3 - ((rect.width() + (rect.bottom + rect.top)) / 2);
        rect2.top = (i8 - rect.height()) / 2;
        rect2.right = rect.width() + rect2.left;
        rect2.bottom = rect.height() + rect2.top;
    }

    public final void a(kl5 kl5Var) {
        this.w.add(kl5Var);
    }

    public final float b(float[] fArr, float f) {
        float f2 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f3 = this.n;
            if (f3 != 1.0d) {
                float f4 = this.m;
                if (f < f4) {
                    f = 0.0f;
                }
                if (f > f4 && f < 1.0d) {
                    f = Math.min((f - f4) * f3, 1.0f);
                }
            }
        }
        a53 a53Var = this.f.a;
        ArrayList arrayList = this.u;
        int size = arrayList.size();
        float f5 = Float.NaN;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            qn6 qn6Var = (qn6) obj;
            a53 a53Var2 = qn6Var.a;
            if (a53Var2 != null) {
                float f6 = qn6Var.c;
                if (f6 < f) {
                    a53Var = a53Var2;
                    f2 = f6;
                } else if (Float.isNaN(f5)) {
                    f5 = qn6Var.c;
                }
            }
        }
        if (a53Var == null) {
            return f;
        }
        float f7 = (Float.isNaN(f5) ? 1.0f : f5) - f2;
        double d = (f - f2) / f7;
        float fD = (((float) a53Var.d(d)) * f7) + f2;
        if (fArr != null) {
            fArr[0] = (float) a53Var.e(d);
        }
        return fD;
    }

    public final void c(double d, float[] fArr, float[] fArr2) {
        char c;
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.j[0].s(d, dArr);
        this.j[0].w(d, dArr2);
        float f = 0.0f;
        Arrays.fill(fArr2, 0.0f);
        int[] iArr = this.o;
        qn6 qn6Var = this.f;
        float f2 = qn6Var.e;
        float f3 = qn6Var.f;
        float f4 = qn6Var.g;
        float f5 = qn6Var.f3979h;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        int i2 = 0;
        while (i2 < iArr.length) {
            double[] dArr3 = dArr;
            float f9 = (float) dArr3[i2];
            float f10 = (float) dArr2[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                c = 4;
                f2 = f9;
                f6 = f10;
            } else if (i3 == 2) {
                c = 4;
                f3 = f9;
                f = f10;
            } else if (i3 != 3) {
                c = 4;
                if (i3 == 4) {
                    f5 = f9;
                    f8 = f10;
                }
            } else {
                c = 4;
                f4 = f9;
                f7 = f10;
            }
            i2++;
            dArr = dArr3;
        }
        float f11 = (f7 / 2.0f) + f6;
        float f12 = (f8 / 2.0f) + f;
        gn6 gn6Var = qn6Var.m;
        if (gn6Var != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            gn6Var.c(d, fArr3, fArr4);
            float f13 = fArr3[0];
            float f14 = fArr3[1];
            float f15 = fArr4[0];
            float f16 = fArr4[1];
            double d2 = f2;
            double d3 = f3;
            float fSin = (float) (((Math.sin(d3) * d2) + ((double) f13)) - ((double) (f4 / 2.0f)));
            float fCos = (float) ((((double) f14) - (Math.cos(d3) * d2)) - ((double) (f5 / 2.0f)));
            double d4 = f6;
            double d5 = f;
            float fCos2 = (float) ((Math.cos(d3) * d5) + (Math.sin(d3) * d4) + ((double) f15));
            float fSin2 = (float) ((Math.sin(d3) * d5) + (((double) f16) - (Math.cos(d3) * d4)));
            f2 = fSin;
            f3 = fCos;
            f11 = fCos2;
            f12 = fSin2;
        }
        fArr[0] = (f4 / 2.0f) + f2 + 0.0f;
        fArr[1] = (f5 / 2.0f) + f3 + 0.0f;
        fArr2[0] = f11;
        fArr2[1] = f12;
    }

    public final void d(float f, float f2, float f3, float[] fArr) {
        double[] dArr;
        float[] fArr2 = this.v;
        float fB = b(fArr2, f);
        jx6[] jx6VarArr = this.j;
        qn6 qn6Var = this.f;
        int i2 = 0;
        if (jx6VarArr == null) {
            qn6 qn6Var2 = this.g;
            float f4 = qn6Var2.e - qn6Var.e;
            float f5 = qn6Var2.f - qn6Var.f;
            float f6 = qn6Var2.g - qn6Var.g;
            float f7 = (qn6Var2.f3979h - qn6Var.f3979h) + f5;
            fArr[0] = ((f6 + f4) * f2) + ((1.0f - f2) * f4);
            fArr[1] = (f7 * f3) + ((1.0f - f3) * f5);
            return;
        }
        double d = fB;
        jx6VarArr[0].w(d, this.q);
        this.j[0].s(d, this.p);
        float f8 = fArr2[0];
        while (true) {
            dArr = this.q;
            if (i2 >= dArr.length) {
                break;
            }
            dArr[i2] = dArr[i2] * ((double) f8);
            i2++;
        }
        rx rxVar = this.k;
        if (rxVar == null) {
            int[] iArr = this.o;
            double[] dArr2 = this.p;
            qn6Var.getClass();
            qn6.f(f2, f3, fArr, iArr, dArr, dArr2);
            return;
        }
        double[] dArr3 = this.p;
        if (dArr3.length > 0) {
            rxVar.s(d, dArr3);
            this.k.w(d, this.q);
            int[] iArr2 = this.o;
            double[] dArr4 = this.q;
            double[] dArr5 = this.p;
            qn6Var.getClass();
            qn6.f(f2, f3, fArr, iArr2, dArr4, dArr5);
        }
    }

    public final boolean e(float f, long j, m94 m94Var, View view) {
        boolean zB;
        View view2;
        boolean z;
        float f2;
        boolean z2;
        float f3;
        float f4;
        float f5;
        boolean z3;
        View view3 = view;
        peb pebVar = null;
        float fB = b(null, f);
        int i2 = this.D;
        if (i2 != -1) {
            float f6 = 1.0f / i2;
            float fFloor = ((float) Math.floor(fB / f6)) * f6;
            float f7 = (fB % f6) / f6;
            if (!Float.isNaN(this.E)) {
                f7 = (f7 + this.E) % 1.0f;
            }
            Interpolator interpolator = this.F;
            fB = ((interpolator != null ? interpolator.getInterpolation(f7) : ((double) f7) > 0.5d ? 1.0f : 0.0f) * f6) + fFloor;
        }
        HashMap map = this.y;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((beb) it.next()).c(view3, fB);
            }
        }
        HashMap map2 = this.x;
        if (map2 != null) {
            peb pebVar2 = null;
            zB = false;
            for (reb rebVar : map2.values()) {
                if (rebVar instanceof peb) {
                    pebVar2 = (peb) rebVar;
                } else {
                    zB |= rebVar.b(fB, j, m94Var, view3);
                    view3 = view;
                }
            }
            pebVar = pebVar2;
        } else {
            zB = false;
        }
        jx6[] jx6VarArr = this.j;
        qn6 qn6Var = this.f;
        if (jx6VarArr != null) {
            double d = fB;
            jx6VarArr[0].s(d, this.p);
            this.j[0].w(d, this.q);
            rx rxVar = this.k;
            if (rxVar != null) {
                double[] dArr = this.p;
                f2 = 0.0f;
                if (dArr.length > 0) {
                    rxVar.s(d, dArr);
                    this.k.w(d, this.q);
                }
            } else {
                f2 = 0.0f;
            }
            if (this.G) {
                view2 = view;
                z2 = zB;
                f3 = 2.0f;
            } else {
                int[] iArr = this.o;
                double[] dArr2 = this.p;
                f3 = 2.0f;
                double[] dArr3 = this.q;
                boolean z4 = this.d;
                float f8 = qn6Var.e;
                float f9 = qn6Var.f;
                float f10 = qn6Var.g;
                int i3 = 1;
                float f11 = qn6Var.f3979h;
                if (iArr.length != 0) {
                    f4 = f10;
                    if (qn6Var.p.length <= iArr[iArr.length - 1]) {
                        int i4 = iArr[iArr.length - 1] + 1;
                        qn6Var.p = new double[i4];
                        qn6Var.q = new double[i4];
                    }
                } else {
                    f4 = f10;
                }
                Arrays.fill(qn6Var.p, Double.NaN);
                for (int i5 = 0; i5 < iArr.length; i5++) {
                    double[] dArr4 = qn6Var.p;
                    int i6 = iArr[i5];
                    dArr4[i6] = dArr2[i5];
                    qn6Var.q[i6] = dArr3[i5];
                }
                float f12 = Float.NaN;
                float f13 = f2;
                float f14 = f13;
                float f15 = f14;
                int i7 = 0;
                float f16 = f4;
                float f17 = f15;
                while (true) {
                    double[] dArr5 = qn6Var.p;
                    f5 = f11;
                    if (i7 >= dArr5.length) {
                        break;
                    }
                    if (Double.isNaN(dArr5[i7])) {
                        z3 = zB;
                    } else {
                        float f18 = (float) (Double.isNaN(qn6Var.p[i7]) ? 0.0d : qn6Var.p[i7] + 0.0d);
                        z3 = zB;
                        float f19 = (float) qn6Var.q[i7];
                        if (i7 == i3) {
                            f8 = f18;
                            f13 = f19;
                        } else if (i7 == 2) {
                            f9 = f18;
                            f14 = f19;
                        } else if (i7 != 3) {
                            if (i7 == 4) {
                                f11 = f18;
                                f15 = f19;
                            } else if (i7 == 5) {
                                f12 = f18;
                            }
                            i7++;
                            zB = z3;
                            i3 = 1;
                        } else {
                            f16 = f18;
                            f17 = f19;
                        }
                    }
                    f11 = f5;
                    i7++;
                    zB = z3;
                    i3 = 1;
                }
                z2 = zB;
                gn6 gn6Var = qn6Var.m;
                if (gn6Var != null) {
                    float[] fArr = new float[2];
                    float[] fArr2 = new float[2];
                    gn6Var.c(d, fArr, fArr2);
                    float f20 = fArr[0];
                    float f21 = fArr[1];
                    float f22 = fArr2[0];
                    float f23 = fArr2[1];
                    double d2 = f8;
                    double d3 = f9;
                    float fSin = (float) (((Math.sin(d3) * d2) + ((double) f20)) - ((double) (f16 / 2.0f)));
                    float fCos = (float) ((((double) f21) - (Math.cos(d3) * d2)) - ((double) (f5 / 2.0f)));
                    double d4 = f13;
                    double d5 = f14;
                    float fCos2 = (float) ((Math.cos(d3) * d2 * d5) + (Math.sin(d3) * d4) + ((double) f22));
                    float fSin2 = (float) ((Math.sin(d3) * d2 * d5) + (((double) f23) - (Math.cos(d3) * d4)));
                    if (dArr3.length >= 2) {
                        dArr3[0] = fCos2;
                        dArr3[1] = fSin2;
                    }
                    if (Float.isNaN(f12)) {
                        view2 = view;
                    } else {
                        double degrees = Math.toDegrees(Math.atan2(fSin2, fCos2));
                        view2 = view;
                        view2.setRotation((float) (degrees + ((double) f12)));
                    }
                    f8 = fSin;
                    f9 = fCos;
                } else {
                    view2 = view;
                    if (!Float.isNaN(f12)) {
                        view2.setRotation((float) (Math.toDegrees(Math.atan2((f15 / 2.0f) + f14, (f17 / 2.0f) + f13)) + ((double) f12) + 0.0d));
                    }
                }
                if (view2 instanceof MotionLabel) {
                    ((MotionLabel) view2).c(f8, f9, f8 + f16, f9 + f5);
                } else {
                    float f24 = f8 + 0.5f;
                    int i8 = (int) f24;
                    float f25 = f9 + 0.5f;
                    int i9 = (int) f25;
                    int i10 = (int) (f24 + f16);
                    int i11 = (int) (f25 + f5);
                    int i12 = i10 - i8;
                    int i13 = i11 - i9;
                    if (i12 != view2.getMeasuredWidth() || i13 != view2.getMeasuredHeight() || z4) {
                        view2.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(i13, 1073741824));
                    }
                    view2.layout(i8, i9, i10, i11);
                }
                this.d = false;
            }
            if (this.B != -1) {
                if (this.C == null) {
                    this.C = ((View) view2.getParent()).findViewById(this.B);
                }
                View view4 = this.C;
                if (view4 != null) {
                    float bottom = (this.C.getBottom() + view4.getTop()) / f3;
                    float right = (this.C.getRight() + this.C.getLeft()) / f3;
                    if (view2.getRight() - view2.getLeft() > 0 && view2.getBottom() - view2.getTop() > 0) {
                        float left = right - view2.getLeft();
                        float top = bottom - view2.getTop();
                        view2.setPivotX(left);
                        view2.setPivotY(top);
                    }
                }
            }
            HashMap map3 = this.y;
            if (map3 != null) {
                for (beb bebVar : map3.values()) {
                    if (bebVar instanceof zdb) {
                        double[] dArr6 = this.q;
                        if (dArr6.length > 1) {
                            view2.setRotation(((zdb) bebVar).a(fB) + ((float) Math.toDegrees(Math.atan2(dArr6[1], dArr6[0]))));
                        }
                    }
                }
            }
            if (pebVar != null) {
                double[] dArr7 = this.q;
                double d6 = dArr7[0];
                double d7 = dArr7[1];
                peb pebVar3 = pebVar;
                view2.setRotation(pebVar3.a(fB, j, m94Var, view2) + ((float) Math.toDegrees(Math.atan2(d7, d6))));
                z = z2 | pebVar3.d;
            } else {
                z = z2;
            }
            int i14 = 1;
            while (true) {
                jx6[] jx6VarArr2 = this.j;
                if (i14 >= jx6VarArr2.length) {
                    break;
                }
                jx6 jx6Var = jx6VarArr2[i14];
                float[] fArr3 = this.t;
                jx6Var.t(d, fArr3);
                yk7.c0((vn1) qn6Var.n.get(this.r[i14 - 1]), view2, fArr3);
                i14++;
            }
            en6 en6Var = this.f2871h;
            if (en6Var.b == 0) {
                if (fB <= f2) {
                    view2.setVisibility(en6Var.c);
                } else {
                    en6 en6Var2 = this.f2872i;
                    if (fB >= 1065353216) {
                        view2.setVisibility(en6Var2.c);
                    } else if (en6Var2.c != en6Var.c) {
                        view2.setVisibility(0);
                    }
                }
            }
        } else {
            view2 = view;
            boolean z5 = zB;
            float f26 = qn6Var.e;
            qn6 qn6Var2 = this.g;
            float fA = y02.a(qn6Var2.e, f26, fB, f26);
            float f27 = qn6Var.f;
            float fA2 = y02.a(qn6Var2.f, f27, fB, f27);
            float f28 = qn6Var.g;
            float f29 = qn6Var2.g;
            float fA3 = y02.a(f29, f28, fB, f28);
            float f30 = qn6Var.f3979h;
            float f31 = qn6Var2.f3979h;
            float f32 = fA + 0.5f;
            int i15 = (int) f32;
            float f33 = fA2 + 0.5f;
            int i16 = (int) f33;
            int i17 = (int) (f32 + fA3);
            int iA = (int) (f33 + y02.a(f31, f30, fB, f30));
            int i18 = i17 - i15;
            int i19 = iA - i16;
            if (f29 != f28 || f31 != f30 || this.d) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(i18, 1073741824), View.MeasureSpec.makeMeasureSpec(i19, 1073741824));
                this.d = false;
            }
            view2.layout(i15, i16, i17, iA);
            z = z5;
        }
        HashMap map4 = this.z;
        if (map4 != null) {
            for (fcb fcbVar : map4.values()) {
                if (fcbVar instanceof dcb) {
                    double[] dArr8 = this.q;
                    view2.setRotation(((dcb) fcbVar).a(fB) + ((float) Math.toDegrees(Math.atan2(dArr8[1], dArr8[0]))));
                } else {
                    fcbVar.d(view2, fB);
                }
            }
        }
        return z;
    }

    public final void f(qn6 qn6Var) {
        qn6Var.e((int) this.b.getX(), (int) this.b.getY(), this.b.getWidth(), this.b.getHeight());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:175:0x0518  */
    /* JADX WARN: Code duplicated, block: B:178:0x053f  */
    /* JADX WARN: Code duplicated, block: B:241:0x070e A[PHI: r3 r8
      0x070e: PHI (r3v63 java.lang.String) = (r3v60 java.lang.String), (r3v61 java.lang.String), (r3v62 java.lang.String), (r3v65 java.lang.String) binds: [B:240:0x070c, B:236:0x06e3, B:231:0x06b8, B:227:0x06a7] A[DONT_GENERATE, DONT_INLINE]
      0x070e: PHI (r8v68 java.lang.String) = (r8v65 java.lang.String), (r8v66 java.lang.String), (r8v67 java.lang.String), (r8v70 java.lang.String) binds: [B:240:0x070c, B:236:0x06e3, B:231:0x06b8, B:227:0x06a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:317:0x09f4  */
    /* JADX WARN: Code duplicated, block: B:528:0x0da9  */
    /* JADX WARN: Code duplicated, block: B:530:0x0db1  */
    /* JADX WARN: Code duplicated, block: B:666:0x0554 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:511:0x0d37. Please report as an issue. */
    /* JADX WARN: Instruction removed from duplicated block: B:175:0x0518, please report this as an issue */
    public final void h(int i2, int i3, long j) {
        HashMap map;
        ArrayList arrayList;
        String str;
        String str2;
        String str3;
        String str4;
        HashSet hashSet;
        String str5;
        qn6 qn6Var;
        String str6;
        qn6 qn6Var2;
        Object obj;
        ArrayList arrayList2;
        Object obj2;
        String str7;
        Object obj3;
        String str8;
        gn6 gn6Var;
        String[] strArr;
        int i4;
        String str9;
        int i5;
        vn1 vn1Var;
        String str10;
        HashSet hashSet2;
        HashMap map2;
        byte b;
        reb nebVar;
        oeb oebVar;
        reb rebVar;
        vn1 vn1Var2;
        Integer num;
        int i6;
        byte b2;
        Iterator it;
        String str11;
        String str12;
        String str13;
        String str14;
        HashSet hashSet3;
        String str15;
        qn6 qn6Var3;
        String str16;
        qn6 qn6Var4;
        Object obj4;
        ArrayList arrayList3;
        Object obj5;
        String str17;
        Object obj6;
        byte b3;
        byte b4;
        byte b5;
        xdb xdbVar;
        beb xdbVar2;
        vn1 vn1Var3;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        int iBinarySearch;
        int i7;
        float fMin;
        float fA;
        gn6 gn6Var2 = this;
        new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet<String> hashSet6 = new HashSet();
        HashMap map3 = new HashMap();
        int i8 = gn6Var2.A;
        qn6 qn6Var5 = gn6Var2.f;
        if (i8 != -1) {
            qn6Var5.j = i8;
        }
        en6 en6Var = gn6Var2.f2871h;
        float f = en6Var.a;
        en6 en6Var2 = gn6Var2.f2872i;
        if (en6.b(f, en6Var2.a)) {
            hashSet5.add("alpha");
        }
        String str23 = "elevation";
        if (en6.b(en6Var.d, en6Var2.d)) {
            hashSet5.add("elevation");
        }
        int i9 = en6Var.c;
        int i10 = en6Var2.c;
        if (i9 != i10 && en6Var.b == 0 && (i9 == 0 || i10 == 0)) {
            hashSet5.add("alpha");
        }
        boolean zB = en6.b(en6Var.e, en6Var2.e);
        String str24 = TJAdUnitConstants.String.ROTATION;
        if (zB) {
            hashSet5.add(TJAdUnitConstants.String.ROTATION);
        }
        if (!Float.isNaN(en6Var.o) || !Float.isNaN(en6Var2.o)) {
            hashSet5.add("transitionPathRotate");
        }
        String str25 = "progress";
        if (!Float.isNaN(en6Var.p) || !Float.isNaN(en6Var2.p)) {
            hashSet5.add("progress");
        }
        if (en6.b(en6Var.f, en6Var2.f)) {
            hashSet5.add("rotationX");
        }
        if (en6.b(en6Var.g, en6Var2.g)) {
            hashSet5.add("rotationY");
        }
        if (en6.b(en6Var.j, en6Var2.j)) {
            hashSet5.add("transformPivotX");
        }
        if (en6.b(en6Var.k, en6Var2.k)) {
            hashSet5.add("transformPivotY");
        }
        String str26 = "scaleX";
        if (en6.b(en6Var.f2699h, en6Var2.f2699h)) {
            hashSet5.add("scaleX");
        }
        String str27 = "scaleY";
        if (en6.b(en6Var.f2700i, en6Var2.f2700i)) {
            hashSet5.add("scaleY");
        }
        Object obj7 = "rotationX";
        if (en6.b(en6Var.l, en6Var2.l)) {
            hashSet5.add("translationX");
        }
        Object obj8 = "rotationY";
        String str28 = "translationY";
        if (en6.b(en6Var.m, en6Var2.m)) {
            hashSet5.add("translationY");
        }
        if (en6.b(en6Var.n, en6Var2.n)) {
            hashSet5.add("translationZ");
        }
        qn6 qn6Var6 = gn6Var2.g;
        ArrayList arrayList4 = gn6Var2.u;
        ArrayList arrayList5 = gn6Var2.w;
        Object obj9 = "translationX";
        if (arrayList5 != null) {
            int size = arrayList5.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj10 = arrayList5.get(i11);
                int i12 = i11 + 1;
                kl5 kl5Var = (kl5) obj10;
                int i13 = size;
                if (kl5Var instanceof bm5) {
                    bm5 bm5Var = (bm5) kl5Var;
                    qn6 qn6Var7 = new qn6();
                    str22 = str25;
                    qn6Var7.b = 0;
                    qn6Var7.f3980i = Float.NaN;
                    qn6Var7.j = -1;
                    qn6Var7.k = -1;
                    qn6Var7.l = Float.NaN;
                    qn6Var7.m = null;
                    qn6Var7.n = new LinkedHashMap();
                    qn6Var7.o = 0;
                    str19 = str26;
                    qn6Var7.p = new double[18];
                    qn6Var7.q = new double[18];
                    if (qn6Var5.k != -1) {
                        float f2 = bm5Var.a / 100.0f;
                        qn6Var7.c = f2;
                        qn6Var7.b = bm5Var.f366h;
                        qn6Var7.o = bm5Var.m;
                        float f3 = Float.isNaN(bm5Var.f367i) ? f2 : bm5Var.f367i;
                        str18 = str27;
                        float f4 = Float.isNaN(bm5Var.j) ? f2 : bm5Var.j;
                        str21 = str24;
                        float f5 = qn6Var6.g;
                        float f6 = qn6Var5.g;
                        float f7 = f5 - f6;
                        float f8 = qn6Var6.f3979h;
                        float f9 = qn6Var5.f3979h;
                        qn6Var7.d = qn6Var7.c;
                        qn6Var7.g = (int) ((f7 * f3) + f6);
                        qn6Var7.f3979h = (int) (((f8 - f9) * f4) + f9);
                        int i14 = bm5Var.m;
                        str20 = str23;
                        float f10 = bm5Var.k;
                        if (i14 == 1) {
                            float f11 = Float.isNaN(f10) ? f2 : bm5Var.k;
                            float f12 = qn6Var6.e;
                            float f13 = qn6Var5.e;
                            qn6Var7.e = y02.a(f12, f13, f11, f13);
                            if (!Float.isNaN(bm5Var.l)) {
                                f2 = bm5Var.l;
                            }
                            float f14 = qn6Var6.f;
                            float f15 = qn6Var5.f;
                            qn6Var7.f = y02.a(f14, f15, f2, f15);
                        } else if (i14 != 2) {
                            float f16 = Float.isNaN(f10) ? f2 : bm5Var.k;
                            float f17 = qn6Var6.e;
                            float f18 = qn6Var5.e;
                            qn6Var7.e = y02.a(f17, f18, f16, f18);
                            if (!Float.isNaN(bm5Var.l)) {
                                f2 = bm5Var.l;
                            }
                            float f19 = qn6Var6.f;
                            float f20 = qn6Var5.f;
                            qn6Var7.f = y02.a(f19, f20, f2, f20);
                        } else {
                            if (Float.isNaN(f10)) {
                                float f21 = qn6Var6.e;
                                float f22 = qn6Var5.e;
                                fMin = y02.a(f21, f22, f2, f22);
                            } else {
                                fMin = Math.min(f4, f3) * bm5Var.k;
                            }
                            qn6Var7.e = fMin;
                            if (Float.isNaN(bm5Var.l)) {
                                float f23 = qn6Var6.f;
                                float f24 = qn6Var5.f;
                                fA = y02.a(f23, f24, f2, f24);
                            } else {
                                fA = bm5Var.l;
                            }
                            qn6Var7.f = fA;
                        }
                        qn6Var7.k = qn6Var5.k;
                        qn6Var7.a = a53.f(bm5Var.f);
                        qn6Var7.j = bm5Var.g;
                    } else {
                        str18 = str27;
                        str20 = str23;
                        str21 = str24;
                        int i15 = bm5Var.m;
                        int i16 = bm5Var.a;
                        if (i15 == 1) {
                            float f25 = i16 / 100.0f;
                            qn6Var7.c = f25;
                            qn6Var7.b = bm5Var.f366h;
                            float f26 = Float.isNaN(bm5Var.f367i) ? f25 : bm5Var.f367i;
                            float f27 = Float.isNaN(bm5Var.j) ? f25 : bm5Var.j;
                            float f28 = qn6Var6.g - qn6Var5.g;
                            float f29 = qn6Var6.f3979h - qn6Var5.f3979h;
                            qn6Var7.d = qn6Var7.c;
                            if (!Float.isNaN(bm5Var.k)) {
                                f25 = bm5Var.k;
                            }
                            float f30 = qn6Var5.e;
                            float f31 = qn6Var5.g;
                            float f32 = (f31 / 2.0f) + f30;
                            float f33 = qn6Var5.f;
                            float f34 = qn6Var5.f3979h;
                            float f35 = ((qn6Var6.g / 2.0f) + qn6Var6.e) - f32;
                            float f36 = ((qn6Var6.f3979h / 2.0f) + qn6Var6.f) - ((f34 / 2.0f) + f33);
                            float f37 = f35 * f25;
                            float f38 = f26 * f28;
                            float f39 = f38 / 2.0f;
                            qn6Var7.e = (int) ((f30 + f37) - f39);
                            float f40 = f36 * f25;
                            float f41 = f27 * f29;
                            float f42 = f41 / 2.0f;
                            qn6Var7.f = (int) ((f33 + f40) - f42);
                            qn6Var7.g = (int) (f31 + f38);
                            qn6Var7.f3979h = (int) (f34 + f41);
                            float f43 = Float.isNaN(bm5Var.l) ? 0.0f : bm5Var.l;
                            qn6Var7.o = 1;
                            float f44 = (int) ((qn6Var5.e + f37) - f39);
                            float f45 = (int) ((qn6Var5.f + f40) - f42);
                            qn6Var7.e = f44 + ((-f36) * f43);
                            qn6Var7.f = f45 + (f35 * f43);
                            qn6Var7.k = qn6Var7.k;
                            qn6Var7.a = a53.f(bm5Var.f);
                            qn6Var7.j = bm5Var.g;
                        } else if (i15 != 2) {
                            float f46 = i16 / 100.0f;
                            qn6Var7.c = f46;
                            qn6Var7.b = bm5Var.f366h;
                            float f47 = Float.isNaN(bm5Var.f367i) ? f46 : bm5Var.f367i;
                            float f48 = Float.isNaN(bm5Var.j) ? f46 : bm5Var.j;
                            float f49 = qn6Var6.g;
                            float f50 = qn6Var5.g;
                            float f51 = f49 - f50;
                            float f52 = qn6Var6.f3979h;
                            float f53 = qn6Var5.f3979h;
                            float f54 = f52 - f53;
                            qn6Var7.d = qn6Var7.c;
                            float f55 = qn6Var5.e;
                            float f56 = (f50 / 2.0f) + f55;
                            float f57 = qn6Var5.f;
                            float f58 = ((f49 / 2.0f) + qn6Var6.e) - f56;
                            float f59 = ((f52 / 2.0f) + qn6Var6.f) - ((f53 / 2.0f) + f57);
                            float f60 = f51 * f47;
                            float f61 = f60 / 2.0f;
                            qn6Var7.e = (int) (((f58 * f46) + f55) - f61);
                            float f62 = f54 * f48;
                            float f63 = f62 / 2.0f;
                            qn6Var7.f = (int) (((f59 * f46) + f57) - f63);
                            qn6Var7.g = (int) (f50 + f60);
                            qn6Var7.f3979h = (int) (f53 + f62);
                            float f64 = Float.isNaN(bm5Var.k) ? f46 : bm5Var.k;
                            float f65 = Float.isNaN(Float.NaN) ? 0.0f : Float.NaN;
                            float f66 = f64;
                            float f67 = Float.isNaN(bm5Var.l) ? f46 : bm5Var.l;
                            float f68 = Float.isNaN(Float.NaN) ? 0.0f : Float.NaN;
                            qn6Var7.o = 0;
                            qn6Var7.e = (int) (((f68 * f59) + ((f66 * f58) + qn6Var5.e)) - f61);
                            qn6Var7.f = (int) (((f59 * f67) + ((f58 * f65) + qn6Var5.f)) - f63);
                            qn6Var7.a = a53.f(bm5Var.f);
                            qn6Var7.j = bm5Var.g;
                        } else {
                            float f69 = i16 / 100.0f;
                            qn6Var7.c = f69;
                            qn6Var7.b = bm5Var.f366h;
                            float f70 = Float.isNaN(bm5Var.f367i) ? f69 : bm5Var.f367i;
                            float f71 = Float.isNaN(bm5Var.j) ? f69 : bm5Var.j;
                            float f72 = qn6Var6.g;
                            float f73 = qn6Var5.g;
                            float f74 = f72 - f73;
                            float f75 = qn6Var6.f3979h;
                            float f76 = qn6Var5.f3979h;
                            float f77 = f75 - f76;
                            qn6Var7.d = qn6Var7.c;
                            float f78 = qn6Var5.e;
                            float f79 = (f73 / 2.0f) + f78;
                            float f80 = qn6Var5.f;
                            float f81 = (f72 / 2.0f) + qn6Var6.e;
                            float f82 = ((f75 / 2.0f) + qn6Var6.f) - ((f76 / 2.0f) + f80);
                            float f83 = f74 * f70;
                            qn6Var7.e = (int) ((((f81 - f79) * f69) + f78) - (f83 / 2.0f));
                            float f84 = f77 * f71;
                            qn6Var7.f = (int) (((f82 * f69) + f80) - (f84 / 2.0f));
                            qn6Var7.g = (int) (f73 + f83);
                            qn6Var7.f3979h = (int) (f76 + f84);
                            qn6Var7.o = 2;
                            if (!Float.isNaN(bm5Var.k)) {
                                qn6Var7.e = (int) (bm5Var.k * ((int) (i2 - qn6Var7.g)));
                            }
                            if (!Float.isNaN(bm5Var.l)) {
                                qn6Var7.f = (int) (bm5Var.l * ((int) (i3 - qn6Var7.f3979h)));
                            }
                            qn6Var7.k = qn6Var7.k;
                            qn6Var7.a = a53.f(bm5Var.f);
                            qn6Var7.j = bm5Var.g;
                        }
                        iBinarySearch = Collections.binarySearch(arrayList4, qn6Var7);
                        if (iBinarySearch == 0) {
                            Log.e("MotionController", " KeyPath position \"" + qn6Var7.d + "\" outside of range");
                        }
                        arrayList4.add((-iBinarySearch) - 1, qn6Var7);
                        i7 = bm5Var.e;
                        if (i7 != -1) {
                            gn6Var2.e = i7;
                        }
                    }
                    iBinarySearch = Collections.binarySearch(arrayList4, qn6Var7);
                    if (iBinarySearch == 0) {
                        Log.e("MotionController", " KeyPath position \"" + qn6Var7.d + "\" outside of range");
                    }
                    arrayList4.add((-iBinarySearch) - 1, qn6Var7);
                    i7 = bm5Var.e;
                    if (i7 != -1) {
                        gn6Var2.e = i7;
                    }
                } else {
                    str18 = str27;
                    str19 = str26;
                    str20 = str23;
                    str21 = str24;
                    str22 = str25;
                    kl5Var.d(map3);
                    kl5Var.b(hashSet5);
                }
                size = i13;
                i11 = i12;
                str25 = str22;
                str26 = str19;
                str27 = str18;
                str24 = str21;
                str23 = str20;
            }
        }
        String str29 = str27;
        String str30 = str26;
        String str31 = str23;
        String str32 = str24;
        String str33 = str25;
        String str34 = "CUSTOM,";
        String str35 = ",";
        if (hashSet5.isEmpty()) {
            map = map3;
            arrayList = arrayList5;
            str = str30;
            str2 = str29;
            str3 = str32;
            str4 = str31;
            hashSet = hashSet5;
            str5 = str33;
            qn6Var = qn6Var5;
            str6 = "translationY";
            qn6Var2 = qn6Var6;
            obj = obj9;
            arrayList2 = arrayList4;
            obj2 = obj8;
            str7 = ",";
            obj3 = obj7;
            str8 = "CUSTOM,";
        } else {
            gn6Var2.y = new HashMap();
            Iterator it2 = hashSet5.iterator();
            while (it2.hasNext()) {
                String str36 = (String) it2.next();
                if (!str36.startsWith(str34)) {
                    it = it2;
                    switch (str36.hashCode()) {
                        case -1249320806:
                            str11 = str30;
                            str12 = str29;
                            str13 = str32;
                            str14 = str31;
                            hashSet3 = hashSet5;
                            str15 = str33;
                            qn6Var3 = qn6Var5;
                            str16 = str28;
                            qn6Var4 = qn6Var6;
                            obj4 = obj9;
                            arrayList3 = arrayList4;
                            obj5 = obj8;
                            str17 = str35;
                            obj6 = obj7;
                            b3 = str36.equals(obj6) ? (byte) 0 : (byte) -1;
                            break;
                        case -1249320805:
                            str11 = str30;
                            str12 = str29;
                            str13 = str32;
                            str14 = str31;
                            hashSet3 = hashSet5;
                            str15 = str33;
                            qn6Var3 = qn6Var5;
                            str16 = str28;
                            qn6Var4 = qn6Var6;
                            obj4 = obj9;
                            arrayList3 = arrayList4;
                            obj5 = obj8;
                            if (str36.equals(obj5)) {
                                str17 = str35;
                                obj6 = obj7;
                                b3 = 1;
                            } else {
                                str17 = str35;
                                obj6 = obj7;
                            }
                            break;
                        case -1225497657:
                            str11 = str30;
                            str12 = str29;
                            str13 = str32;
                            str14 = str31;
                            hashSet3 = hashSet5;
                            str15 = str33;
                            qn6Var3 = qn6Var5;
                            str16 = str28;
                            qn6Var4 = qn6Var6;
                            obj4 = obj9;
                            if (str36.equals(obj4)) {
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                                b3 = 2;
                            } else {
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                            }
                            break;
                        case -1225497656:
                            str11 = str30;
                            str12 = str29;
                            str13 = str32;
                            str14 = str31;
                            hashSet3 = hashSet5;
                            str15 = str33;
                            qn6Var3 = qn6Var5;
                            str16 = str28;
                            if (str36.equals(str16)) {
                                qn6Var4 = qn6Var6;
                                obj4 = obj9;
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                                b3 = 3;
                            } else {
                                qn6Var4 = qn6Var6;
                                obj4 = obj9;
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                            }
                            break;
                        case -1225497655:
                            str11 = str30;
                            str12 = str29;
                            str13 = str32;
                            str14 = str31;
                            hashSet3 = hashSet5;
                            str15 = str33;
                            qn6Var3 = qn6Var5;
                            if (str36.equals("translationZ")) {
                                str16 = str28;
                                qn6Var4 = qn6Var6;
                                obj4 = obj9;
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                                b3 = 4;
                            } else {
                                str16 = str28;
                                qn6Var4 = qn6Var6;
                                obj4 = obj9;
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                            }
                            break;
                        case -1001078227:
                            str11 = str30;
                            str12 = str29;
                            str13 = str32;
                            str14 = str31;
                            hashSet3 = hashSet5;
                            str15 = str33;
                            if (str36.equals(str15)) {
                                qn6Var3 = qn6Var5;
                                str16 = str28;
                                qn6Var4 = qn6Var6;
                                obj4 = obj9;
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                                b3 = 5;
                            } else {
                                qn6Var3 = qn6Var5;
                                str16 = str28;
                                qn6Var4 = qn6Var6;
                                obj4 = obj9;
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                            }
                            break;
                        case -908189618:
                            str11 = str30;
                            str12 = str29;
                            str13 = str32;
                            str14 = str31;
                            if (str36.equals(str11)) {
                                hashSet3 = hashSet5;
                                str15 = str33;
                                qn6Var3 = qn6Var5;
                                str16 = str28;
                                qn6Var4 = qn6Var6;
                                obj4 = obj9;
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                                b3 = 6;
                            } else {
                                hashSet3 = hashSet5;
                                str15 = str33;
                                qn6Var3 = qn6Var5;
                                str16 = str28;
                                qn6Var4 = qn6Var6;
                                obj4 = obj9;
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                            }
                            break;
                        case -908189617:
                            str12 = str29;
                            str13 = str32;
                            str14 = str31;
                            if (str36.equals(str12)) {
                                str11 = str30;
                                hashSet3 = hashSet5;
                                str15 = str33;
                                qn6Var3 = qn6Var5;
                                str16 = str28;
                                qn6Var4 = qn6Var6;
                                obj4 = obj9;
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                                b3 = 7;
                            } else {
                                str11 = str30;
                                hashSet3 = hashSet5;
                                str15 = str33;
                                qn6Var3 = qn6Var5;
                                str16 = str28;
                                qn6Var4 = qn6Var6;
                                obj4 = obj9;
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                            }
                            break;
                        case -797520672:
                            str13 = str32;
                            str14 = str31;
                            if (str36.equals("waveVariesBy")) {
                                str11 = str30;
                                str12 = str29;
                                hashSet3 = hashSet5;
                                str15 = str33;
                                qn6Var3 = qn6Var5;
                                str16 = str28;
                                qn6Var4 = qn6Var6;
                                obj4 = obj9;
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                                b3 = 8;
                            } else {
                                str11 = str30;
                                str12 = str29;
                                hashSet3 = hashSet5;
                                str15 = str33;
                                qn6Var3 = qn6Var5;
                                str16 = str28;
                                qn6Var4 = qn6Var6;
                                obj4 = obj9;
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                            }
                            break;
                        case -760884510:
                            str13 = str32;
                            str14 = str31;
                            if (str36.equals("transformPivotX")) {
                                str11 = str30;
                                str12 = str29;
                                hashSet3 = hashSet5;
                                str15 = str33;
                                qn6Var3 = qn6Var5;
                                str16 = str28;
                                qn6Var4 = qn6Var6;
                                obj4 = obj9;
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                                b3 = 9;
                            } else {
                                str11 = str30;
                                str12 = str29;
                                hashSet3 = hashSet5;
                                str15 = str33;
                                qn6Var3 = qn6Var5;
                                str16 = str28;
                                qn6Var4 = qn6Var6;
                                obj4 = obj9;
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                            }
                            break;
                        case -760884509:
                            str13 = str32;
                            str14 = str31;
                            if (str36.equals("transformPivotY")) {
                                b4 = 10;
                                str11 = str30;
                                hashSet3 = hashSet5;
                                str15 = str33;
                                qn6Var3 = qn6Var5;
                                str16 = str28;
                                qn6Var4 = qn6Var6;
                                obj4 = obj9;
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                                b3 = b4;
                                str12 = str29;
                            }
                            str11 = str30;
                            str12 = str29;
                            hashSet3 = hashSet5;
                            str15 = str33;
                            qn6Var3 = qn6Var5;
                            str16 = str28;
                            qn6Var4 = qn6Var6;
                            obj4 = obj9;
                            arrayList3 = arrayList4;
                            obj5 = obj8;
                            str17 = str35;
                            obj6 = obj7;
                            break;
                        case -40300674:
                            str13 = str32;
                            str14 = str31;
                            if (str36.equals(str13)) {
                                b4 = 11;
                                str11 = str30;
                                hashSet3 = hashSet5;
                                str15 = str33;
                                qn6Var3 = qn6Var5;
                                str16 = str28;
                                qn6Var4 = qn6Var6;
                                obj4 = obj9;
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                                b3 = b4;
                                str12 = str29;
                            }
                            str11 = str30;
                            str12 = str29;
                            hashSet3 = hashSet5;
                            str15 = str33;
                            qn6Var3 = qn6Var5;
                            str16 = str28;
                            qn6Var4 = qn6Var6;
                            obj4 = obj9;
                            arrayList3 = arrayList4;
                            obj5 = obj8;
                            str17 = str35;
                            obj6 = obj7;
                            break;
                        case -4379043:
                            str14 = str31;
                            if (str36.equals(str14)) {
                                str11 = str30;
                                str12 = str29;
                                hashSet3 = hashSet5;
                                str15 = str33;
                                qn6Var3 = qn6Var5;
                                str16 = str28;
                                qn6Var4 = qn6Var6;
                                obj4 = obj9;
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                                b3 = 12;
                                str13 = str32;
                            } else {
                                str11 = str30;
                                str12 = str29;
                                str13 = str32;
                                hashSet3 = hashSet5;
                                str15 = str33;
                                qn6Var3 = qn6Var5;
                                str16 = str28;
                                qn6Var4 = qn6Var6;
                                obj4 = obj9;
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                            }
                            break;
                        case 37232917:
                            if (str36.equals("transitionPathRotate")) {
                                b5 = 13;
                                str11 = str30;
                                str12 = str29;
                                str13 = str32;
                                hashSet3 = hashSet5;
                                str15 = str33;
                                qn6Var3 = qn6Var5;
                                str16 = str28;
                                qn6Var4 = qn6Var6;
                                obj4 = obj9;
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                                b3 = b5;
                                str14 = str31;
                            }
                            str11 = str30;
                            str12 = str29;
                            str13 = str32;
                            str14 = str31;
                            hashSet3 = hashSet5;
                            str15 = str33;
                            qn6Var3 = qn6Var5;
                            str16 = str28;
                            qn6Var4 = qn6Var6;
                            obj4 = obj9;
                            arrayList3 = arrayList4;
                            obj5 = obj8;
                            str17 = str35;
                            obj6 = obj7;
                            break;
                        case 92909918:
                            if (str36.equals("alpha")) {
                                b5 = 14;
                                str11 = str30;
                                str12 = str29;
                                str13 = str32;
                                hashSet3 = hashSet5;
                                str15 = str33;
                                qn6Var3 = qn6Var5;
                                str16 = str28;
                                qn6Var4 = qn6Var6;
                                obj4 = obj9;
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                                b3 = b5;
                                str14 = str31;
                            }
                            str11 = str30;
                            str12 = str29;
                            str13 = str32;
                            str14 = str31;
                            hashSet3 = hashSet5;
                            str15 = str33;
                            qn6Var3 = qn6Var5;
                            str16 = str28;
                            qn6Var4 = qn6Var6;
                            obj4 = obj9;
                            arrayList3 = arrayList4;
                            obj5 = obj8;
                            str17 = str35;
                            obj6 = obj7;
                            break;
                        case 156108012:
                            if (str36.equals("waveOffset")) {
                                b5 = 15;
                                str11 = str30;
                                str12 = str29;
                                str13 = str32;
                                hashSet3 = hashSet5;
                                str15 = str33;
                                qn6Var3 = qn6Var5;
                                str16 = str28;
                                qn6Var4 = qn6Var6;
                                obj4 = obj9;
                                arrayList3 = arrayList4;
                                obj5 = obj8;
                                str17 = str35;
                                obj6 = obj7;
                                b3 = b5;
                                str14 = str31;
                            }
                            str11 = str30;
                            str12 = str29;
                            str13 = str32;
                            str14 = str31;
                            hashSet3 = hashSet5;
                            str15 = str33;
                            qn6Var3 = qn6Var5;
                            str16 = str28;
                            qn6Var4 = qn6Var6;
                            obj4 = obj9;
                            arrayList3 = arrayList4;
                            obj5 = obj8;
                            str17 = str35;
                            obj6 = obj7;
                            break;
                        default:
                            str11 = str30;
                            str12 = str29;
                            str13 = str32;
                            str14 = str31;
                            hashSet3 = hashSet5;
                            str15 = str33;
                            qn6Var3 = qn6Var5;
                            str16 = str28;
                            qn6Var4 = qn6Var6;
                            obj4 = obj9;
                            arrayList3 = arrayList4;
                            obj5 = obj8;
                            str17 = str35;
                            obj6 = obj7;
                            break;
                    }
                    switch (b3) {
                        case 0:
                            map3 = map3;
                            str34 = str34;
                            xdbVar2 = new xdb(5);
                            break;
                        case 1:
                            map3 = map3;
                            str34 = str34;
                            xdbVar2 = new xdb(6);
                            break;
                        case 2:
                            map3 = map3;
                            str34 = str34;
                            xdbVar2 = new xdb(9);
                            break;
                        case 3:
                            map3 = map3;
                            str34 = str34;
                            xdbVar2 = new xdb(10);
                            break;
                        case 4:
                            map3 = map3;
                            str34 = str34;
                            xdbVar2 = new xdb(11);
                            break;
                        case 5:
                            map3 = map3;
                            str34 = str34;
                            aeb aebVar = new aeb();
                            aebVar.f = false;
                            xdbVar2 = aebVar;
                            break;
                        case 6:
                            map3 = map3;
                            str34 = str34;
                            xdbVar2 = new xdb(7);
                            break;
                        case 7:
                            map3 = map3;
                            str34 = str34;
                            xdbVar2 = new xdb(8);
                            break;
                        case 8:
                            map3 = map3;
                            str34 = str34;
                            xdbVar2 = new xdb(0);
                            break;
                        case 9:
                            map3 = map3;
                            str34 = str34;
                            xdbVar2 = new xdb(2);
                            break;
                        case 10:
                            map3 = map3;
                            str34 = str34;
                            xdbVar2 = new xdb(3);
                            break;
                        case 11:
                            map3 = map3;
                            str34 = str34;
                            xdbVar2 = new xdb(4);
                            break;
                        case 12:
                            map3 = map3;
                            str34 = str34;
                            xdbVar2 = new xdb(1);
                            break;
                        case 13:
                            map3 = map3;
                            str34 = str34;
                            xdbVar2 = new zdb();
                            break;
                        case 14:
                            xdbVar = new xdb(0);
                            xdbVar2 = xdbVar;
                            break;
                        case 15:
                            xdbVar = new xdb(0);
                            xdbVar2 = xdbVar;
                            break;
                        default:
                            map3 = map3;
                            str34 = str34;
                            xdbVar2 = null;
                            break;
                    }
                } else {
                    SparseArray sparseArray = new SparseArray();
                    String str37 = str36.split(str35)[1];
                    int size2 = arrayList5.size();
                    it = it2;
                    int i17 = 0;
                    while (i17 < size2) {
                        Object obj11 = arrayList5.get(i17);
                        int i18 = i17 + 1;
                        kl5 kl5Var2 = (kl5) obj11;
                        int i19 = size2;
                        HashMap map4 = kl5Var2.d;
                        if (map4 != null && (vn1Var3 = (vn1) map4.get(str37)) != null) {
                            sparseArray.append(kl5Var2.a, vn1Var3);
                        }
                        size2 = i19;
                        i17 = i18;
                    }
                    ydb ydbVar = new ydb();
                    String str38 = str36.split(str35)[1];
                    ydbVar.f = sparseArray;
                    str11 = str30;
                    str12 = str29;
                    str13 = str32;
                    hashSet3 = hashSet5;
                    map3 = map3;
                    str15 = str33;
                    xdbVar2 = ydbVar;
                    qn6Var3 = qn6Var5;
                    str16 = str28;
                    str14 = str31;
                    qn6Var4 = qn6Var6;
                    obj4 = obj9;
                    arrayList3 = arrayList4;
                    obj5 = obj8;
                    str17 = str35;
                    obj6 = obj7;
                    str34 = str34;
                }
                if (xdbVar2 != null) {
                    xdbVar2.e = str36;
                    gn6Var2.y.put(str36, xdbVar2);
                }
                str31 = str14;
                str32 = str13;
                str34 = str34;
                map3 = map3;
                it2 = it;
                obj7 = obj6;
                str29 = str12;
                str35 = str17;
                obj8 = obj5;
                arrayList4 = arrayList3;
                obj9 = obj4;
                qn6Var6 = qn6Var4;
                str28 = str16;
                qn6Var5 = qn6Var3;
                str33 = str15;
                hashSet5 = hashSet3;
                str30 = str11;
            }
            str = str30;
            str2 = str29;
            str3 = str32;
            str4 = str31;
            hashSet = hashSet5;
            HashMap map5 = map3;
            str5 = str33;
            qn6Var = qn6Var5;
            str6 = str28;
            qn6Var2 = qn6Var6;
            obj = obj9;
            arrayList2 = arrayList4;
            obj2 = obj8;
            str7 = str35;
            obj3 = obj7;
            str8 = str34;
            if (arrayList5 != null) {
                int size3 = arrayList5.size();
                for (int i20 = 0; i20 < size3; i20 = i6) {
                    Object obj12 = arrayList5.get(i20);
                    i6 = i20 + 1;
                    kl5 kl5Var3 = (kl5) obj12;
                    int i21 = size3;
                    if (kl5Var3 instanceof pl5) {
                        HashMap map6 = gn6Var2.y;
                        pl5 pl5Var = (pl5) kl5Var3;
                        for (String str39 : map6.keySet()) {
                            int i22 = i6;
                            HashMap map7 = map6;
                            beb bebVar = (beb) map6.get(str39);
                            if (bebVar != null) {
                                ArrayList arrayList6 = arrayList5;
                                if (!str39.startsWith("CUSTOM")) {
                                    switch (str39.hashCode()) {
                                        case -1249320806:
                                            if (str39.equals(obj3)) {
                                                b2 = 0;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        case -1249320805:
                                            if (str39.equals(obj2)) {
                                                b2 = 1;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        case -1225497657:
                                            if (str39.equals(obj)) {
                                                b2 = 2;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        case -1225497656:
                                            if (str39.equals(str6)) {
                                                b2 = 3;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        case -1225497655:
                                            if (str39.equals("translationZ")) {
                                                b2 = 4;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        case -1001078227:
                                            if (str39.equals(str5)) {
                                                b2 = 5;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        case -908189618:
                                            if (str39.equals(str)) {
                                                b2 = 6;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        case -908189617:
                                            if (str39.equals(str2)) {
                                                b2 = 7;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        case -760884510:
                                            if (str39.equals("transformPivotX")) {
                                                b2 = 8;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        case -760884509:
                                            if (str39.equals("transformPivotY")) {
                                                b2 = 9;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        case -40300674:
                                            if (str39.equals(str3)) {
                                                b2 = 10;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        case -4379043:
                                            if (str39.equals(str4)) {
                                                b2 = 11;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        case 37232917:
                                            if (str39.equals("transitionPathRotate")) {
                                                b2 = 12;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        case 92909918:
                                            if (str39.equals("alpha")) {
                                                b2 = 13;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        default:
                                            b2 = -1;
                                            break;
                                    }
                                    switch (b2) {
                                        case 0:
                                            if (!Float.isNaN(pl5Var.f3890i)) {
                                                bebVar.b(pl5Var.f3890i, pl5Var.a);
                                            }
                                            break;
                                        case 1:
                                            if (!Float.isNaN(pl5Var.j)) {
                                                bebVar.b(pl5Var.j, pl5Var.a);
                                            }
                                            break;
                                        case 2:
                                            if (!Float.isNaN(pl5Var.p)) {
                                                bebVar.b(pl5Var.p, pl5Var.a);
                                            }
                                            break;
                                        case 3:
                                            if (!Float.isNaN(pl5Var.q)) {
                                                bebVar.b(pl5Var.q, pl5Var.a);
                                            }
                                            break;
                                        case 4:
                                            if (!Float.isNaN(pl5Var.r)) {
                                                bebVar.b(pl5Var.r, pl5Var.a);
                                            }
                                            break;
                                        case 5:
                                            if (!Float.isNaN(pl5Var.s)) {
                                                bebVar.b(pl5Var.s, pl5Var.a);
                                            }
                                            break;
                                        case 6:
                                            if (!Float.isNaN(pl5Var.n)) {
                                                bebVar.b(pl5Var.n, pl5Var.a);
                                            }
                                            break;
                                        case 7:
                                            if (!Float.isNaN(pl5Var.o)) {
                                                bebVar.b(pl5Var.o, pl5Var.a);
                                            }
                                            break;
                                        case 8:
                                            if (!Float.isNaN(pl5Var.f3890i)) {
                                                bebVar.b(pl5Var.k, pl5Var.a);
                                            }
                                            break;
                                        case 9:
                                            if (!Float.isNaN(pl5Var.j)) {
                                                bebVar.b(pl5Var.l, pl5Var.a);
                                            }
                                            break;
                                        case 10:
                                            if (!Float.isNaN(pl5Var.f3889h)) {
                                                bebVar.b(pl5Var.f3889h, pl5Var.a);
                                            }
                                            break;
                                        case 11:
                                            if (!Float.isNaN(pl5Var.g)) {
                                                bebVar.b(pl5Var.g, pl5Var.a);
                                            }
                                            break;
                                        case 12:
                                            if (!Float.isNaN(pl5Var.m)) {
                                                bebVar.b(pl5Var.m, pl5Var.a);
                                            }
                                            break;
                                        case 13:
                                            if (!Float.isNaN(pl5Var.f)) {
                                                bebVar.b(pl5Var.f, pl5Var.a);
                                            }
                                            break;
                                    }
                                } else {
                                    vn1 vn1Var4 = (vn1) pl5Var.d.get(str39.substring(7));
                                    if (vn1Var4 != null) {
                                        ((ydb) bebVar).f.append(pl5Var.a, vn1Var4);
                                    }
                                }
                                arrayList5 = arrayList6;
                            }
                            i6 = i22;
                            map6 = map7;
                        }
                    }
                    size3 = i21;
                    arrayList5 = arrayList5;
                }
            }
            arrayList = arrayList5;
            en6Var.a(0, gn6Var2.y);
            en6Var2.a(100, gn6Var2.y);
            Iterator it3 = gn6Var2.y.keySet().iterator();
            while (it3.hasNext()) {
                String str40 = (String) it3.next();
                HashMap map8 = map5;
                int iIntValue = (!map8.containsKey(str40) || (num = (Integer) map8.get(str40)) == null) ? 0 : num.intValue();
                Iterator it4 = it3;
                beb bebVar2 = (beb) gn6Var2.y.get(str40);
                if (bebVar2 != null) {
                    bebVar2.d(iIntValue);
                }
                map5 = map8;
                it3 = it4;
            }
            map = map5;
        }
        if (hashSet4.isEmpty()) {
            gn6Var = gn6Var2;
        } else {
            if (gn6Var2.x == null) {
                gn6Var2.x = new HashMap();
            }
            Iterator it5 = hashSet4.iterator();
            while (it5.hasNext()) {
                String str41 = (String) it5.next();
                if (!gn6Var2.x.containsKey(str41)) {
                    String str42 = str8;
                    if (str41.startsWith(str42)) {
                        it5 = it5;
                        SparseArray sparseArray2 = new SparseArray();
                        str8 = str42;
                        String str43 = str7;
                        map2 = map;
                        String str44 = str41.split(str43)[1];
                        int size4 = arrayList.size();
                        Object obj13 = obj3;
                        int i23 = 0;
                        while (i23 < size4) {
                            int i24 = size4;
                            Object obj14 = arrayList.get(i23);
                            int i25 = i23 + 1;
                            kl5 kl5Var4 = (kl5) obj14;
                            HashMap map9 = kl5Var4.d;
                            if (map9 != null && (vn1Var2 = (vn1) map9.get(str44)) != null) {
                                sparseArray2.append(kl5Var4.a, vn1Var2);
                            }
                            size4 = i24;
                            i23 = i25;
                        }
                        oeb oebVar2 = new oeb();
                        oebVar2.f3798i = new SparseArray();
                        oebVar2.g = str41.split(str43)[1];
                        oebVar2.f3797h = sparseArray2;
                        obj3 = obj13;
                        str7 = str43;
                        oebVar = oebVar2;
                    } else {
                        it5 = it5;
                        map2 = map;
                        str8 = str42;
                        String str45 = str7;
                        Object obj15 = obj3;
                        switch (str41.hashCode()) {
                            case -1249320806:
                                obj3 = obj15;
                                b = str41.equals(obj3) ? (byte) 0 : (byte) -1;
                                break;
                            case -1249320805:
                                if (str41.equals(obj2)) {
                                    obj3 = obj15;
                                    b = 1;
                                } else {
                                    obj3 = obj15;
                                }
                                break;
                            case -1225497657:
                                if (str41.equals(obj)) {
                                    obj3 = obj15;
                                    b = 2;
                                } else {
                                    obj3 = obj15;
                                }
                                break;
                            case -1225497656:
                                if (str41.equals(str6)) {
                                    obj3 = obj15;
                                    b = 3;
                                } else {
                                    obj3 = obj15;
                                }
                                break;
                            case -1225497655:
                                if (str41.equals("translationZ")) {
                                    obj3 = obj15;
                                    b = 4;
                                } else {
                                    obj3 = obj15;
                                }
                                break;
                            case -1001078227:
                                if (str41.equals(str5)) {
                                    obj3 = obj15;
                                    b = 5;
                                } else {
                                    obj3 = obj15;
                                }
                                break;
                            case -908189618:
                                if (str41.equals(str)) {
                                    obj3 = obj15;
                                    b = 6;
                                } else {
                                    obj3 = obj15;
                                }
                                break;
                            case -908189617:
                                if (str41.equals(str2)) {
                                    obj3 = obj15;
                                    b = 7;
                                } else {
                                    obj3 = obj15;
                                }
                                break;
                            case -40300674:
                                if (str41.equals(str3)) {
                                    obj3 = obj15;
                                    b = 8;
                                } else {
                                    obj3 = obj15;
                                }
                                break;
                            case -4379043:
                                if (str41.equals(str4)) {
                                    obj3 = obj15;
                                    b = 9;
                                } else {
                                    obj3 = obj15;
                                }
                                break;
                            case 37232917:
                                if (str41.equals("transitionPathRotate")) {
                                    b = 10;
                                    obj3 = obj15;
                                } else {
                                    obj3 = obj15;
                                }
                                break;
                            case 92909918:
                                if (str41.equals("alpha")) {
                                    b = 11;
                                    obj3 = obj15;
                                } else {
                                    obj3 = obj15;
                                }
                                break;
                            default:
                                obj3 = obj15;
                                break;
                        }
                        switch (b) {
                            case 0:
                                nebVar = new neb(3);
                                str7 = str45;
                                nebVar.e = j;
                                rebVar = nebVar;
                                break;
                            case 1:
                                nebVar = new neb(4);
                                str7 = str45;
                                nebVar.e = j;
                                rebVar = nebVar;
                                break;
                            case 2:
                                nebVar = new neb(7);
                                str7 = str45;
                                nebVar.e = j;
                                rebVar = nebVar;
                                break;
                            case 3:
                                nebVar = new neb(8);
                                str7 = str45;
                                nebVar.e = j;
                                rebVar = nebVar;
                                break;
                            case 4:
                                nebVar = new neb(9);
                                str7 = str45;
                                nebVar.e = j;
                                rebVar = nebVar;
                                break;
                            case 5:
                                qeb qebVar = new qeb();
                                qebVar.g = false;
                                nebVar = qebVar;
                                str7 = str45;
                                nebVar.e = j;
                                rebVar = nebVar;
                                break;
                            case 6:
                                nebVar = new neb(5);
                                str7 = str45;
                                nebVar.e = j;
                                rebVar = nebVar;
                                break;
                            case 7:
                                nebVar = new neb(6);
                                str7 = str45;
                                nebVar.e = j;
                                rebVar = nebVar;
                                break;
                            case 8:
                                nebVar = new neb(2);
                                str7 = str45;
                                nebVar.e = j;
                                rebVar = nebVar;
                                break;
                            case 9:
                                nebVar = new neb(1);
                                str7 = str45;
                                nebVar.e = j;
                                rebVar = nebVar;
                                break;
                            case 10:
                                nebVar = new peb();
                                str7 = str45;
                                nebVar.e = j;
                                rebVar = nebVar;
                                break;
                            case 11:
                                nebVar = new neb(0);
                                str7 = str45;
                                nebVar.e = j;
                                rebVar = nebVar;
                                break;
                            default:
                                str7 = str45;
                                oebVar = null;
                                break;
                        }
                        if (rebVar == null) {
                            gn6Var2 = this;
                        } else {
                            rebVar.b = str41;
                            this.x.put(str41, rebVar);
                            gn6Var2 = this;
                            obj2 = obj2;
                        }
                        map = map2;
                    }
                    rebVar = oebVar;
                    if (rebVar == null) {
                        gn6Var2 = this;
                    } else {
                        rebVar.b = str41;
                        this.x.put(str41, rebVar);
                        gn6Var2 = this;
                        obj2 = obj2;
                    }
                    map = map2;
                }
            }
            gn6Var = gn6Var2;
            HashMap map10 = map;
            if (arrayList != null) {
                int size5 = arrayList.size();
                int i26 = 0;
                while (i26 < size5) {
                    Object obj16 = arrayList.get(i26);
                    i26++;
                }
            }
            for (String str46 : gn6Var.x.keySet()) {
                HashMap map11 = map10;
                ((reb) gn6Var.x.get(str46)).c(map11.containsKey(str46) ? ((Integer) map11.get(str46)).intValue() : 0);
                map10 = map11;
            }
        }
        int size6 = arrayList2.size();
        int i27 = size6 + 2;
        qn6[] qn6VarArr = new qn6[i27];
        qn6VarArr[0] = qn6Var;
        qn6VarArr[size6 + 1] = qn6Var2;
        if (arrayList2.size() > 0 && gn6Var.e == -1) {
            gn6Var.e = 0;
        }
        int size7 = arrayList2.size();
        int i28 = 0;
        int i29 = 1;
        while (i28 < size7) {
            Object obj17 = arrayList2.get(i28);
            i28++;
            qn6VarArr[i29] = (qn6) obj17;
            i29++;
        }
        HashSet hashSet7 = new HashSet();
        for (String str47 : qn6Var2.n.keySet()) {
            qn6 qn6Var8 = qn6Var;
            if (qn6Var8.n.containsKey(str47)) {
                str10 = str8;
                hashSet2 = hashSet;
                if (!hashSet2.contains(str10 + str47)) {
                    hashSet7.add(str47);
                }
            } else {
                str10 = str8;
                hashSet2 = hashSet;
            }
            qn6Var = qn6Var8;
            hashSet = hashSet2;
            str8 = str10;
        }
        String[] strArr2 = (String[]) hashSet7.toArray(new String[0]);
        gn6Var.r = strArr2;
        gn6Var.s = new int[strArr2.length];
        int i30 = 0;
        while (true) {
            strArr = gn6Var.r;
            if (i30 >= strArr.length) {
                break;
            }
            String str48 = strArr[i30];
            gn6Var.s[i30] = 0;
            for (int i31 = 0; i31 < i27; i31++) {
                if (qn6VarArr[i31].n.containsKey(str48) && (vn1Var = (vn1) qn6VarArr[i31].n.get(str48)) != null) {
                    int[] iArr = gn6Var.s;
                    iArr[i30] = vn1Var.c() + iArr[i30];
                    break;
                }
            }
            i30++;
        }
        boolean z = qn6VarArr[0].j != -1;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i32 = 1; i32 < i27; i32++) {
            qn6 qn6Var9 = qn6VarArr[i32];
            qn6 qn6Var10 = qn6VarArr[i32 - 1];
            boolean zB2 = qn6.b(qn6Var9.e, qn6Var10.e);
            boolean zB3 = qn6.b(qn6Var9.f, qn6Var10.f);
            zArr[0] = zArr[0] | qn6.b(qn6Var9.d, qn6Var10.d);
            boolean z2 = zB2 | zB3 | z;
            zArr[1] = zArr[1] | z2;
            zArr[2] = z2 | zArr[2];
            zArr[3] = zArr[3] | qn6.b(qn6Var9.g, qn6Var10.g);
            zArr[4] = qn6.b(qn6Var9.f3979h, qn6Var10.f3979h) | zArr[4];
        }
        int i33 = 0;
        for (int i34 = 1; i34 < length; i34++) {
            if (zArr[i34]) {
                i33++;
            }
        }
        gn6Var.o = new int[i33];
        int iMax = Math.max(2, i33);
        gn6Var.p = new double[iMax];
        gn6Var.q = new double[iMax];
        int i35 = 0;
        for (int i36 = 1; i36 < length; i36++) {
            if (zArr[i36]) {
                gn6Var.o[i35] = i36;
                i35++;
            }
        }
        int[] iArr2 = {i27, gn6Var.o.length};
        Class cls = Double.TYPE;
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr2);
        double[] dArr2 = new double[i27];
        int i37 = 0;
        while (i37 < i27) {
            qn6 qn6Var11 = qn6VarArr[i37];
            double[] dArr3 = dArr[i37];
            int[] iArr3 = gn6Var.o;
            qn6[] qn6VarArr2 = qn6VarArr;
            int i38 = i37;
            int i39 = 6;
            float[] fArr = {qn6Var11.d, qn6Var11.e, qn6Var11.f, qn6Var11.g, qn6Var11.f3979h, qn6Var11.f3980i};
            int i40 = 0;
            int i41 = 0;
            while (i40 < iArr3.length) {
                int i42 = iArr3[i40];
                if (i42 < i39) {
                    dArr3[i41] = fArr[i42];
                    i41++;
                }
                i40++;
                i39 = 6;
            }
            dArr2[i38] = qn6VarArr2[i38].c;
            i37 = i38 + 1;
            qn6VarArr = qn6VarArr2;
        }
        qn6[] qn6VarArr3 = qn6VarArr;
        int i43 = 0;
        while (true) {
            int[] iArr4 = gn6Var.o;
            if (i43 >= iArr4.length) {
                break;
            }
            if (iArr4[i43] < 6) {
                String strL = dv9.l(new StringBuilder(), qn6.r[gn6Var.o[i43]], " [");
                for (int i44 = 0; i44 < i27; i44++) {
                    StringBuilder sbN = js1.n(strL);
                    sbN.append(dArr[i44][i43]);
                    strL = sbN.toString();
                }
            }
            i43++;
        }
        gn6Var.j = new jx6[gn6Var.r.length + 1];
        int i45 = 0;
        while (true) {
            String[] strArr3 = gn6Var.r;
            if (i45 >= strArr3.length) {
                break;
            }
            String str49 = strArr3[i45];
            int i46 = 0;
            int i47 = 0;
            double[] dArr4 = null;
            double[][] dArr5 = null;
            while (i46 < i27) {
                if (qn6VarArr3[i46].n.containsKey(str49)) {
                    if (dArr5 == null) {
                        dArr4 = new double[i27];
                        vn1 vn1Var5 = (vn1) qn6VarArr3[i46].n.get(str49);
                        dArr5 = (double[][]) Array.newInstance((Class<?>) cls, i27, vn1Var5 == null ? 0 : vn1Var5.c());
                    }
                    qn6 qn6Var12 = qn6VarArr3[i46];
                    dArr4[i47] = qn6Var12.c;
                    double[] dArr6 = dArr5[i47];
                    vn1 vn1Var6 = (vn1) qn6Var12.n.get(str49);
                    if (vn1Var6 != null) {
                        if (vn1Var6.c() == 1) {
                            dArr6[0] = vn1Var6.a();
                        } else {
                            int iC = vn1Var6.c();
                            float[] fArr2 = new float[iC];
                            vn1Var6.b(fArr2);
                            int i48 = 0;
                            int i49 = 0;
                            while (i48 < iC) {
                                dArr6[i49] = fArr2[i48];
                                i48++;
                                str49 = str49;
                                i49++;
                                i45 = i45;
                                i46 = i46;
                            }
                        }
                    }
                    i4 = i45;
                    str9 = str49;
                    i5 = i46;
                    i47++;
                } else {
                    i4 = i45;
                    str9 = str49;
                    i5 = i46;
                }
                i46 = i5 + 1;
                str49 = str9;
                i45 = i4;
            }
            int i50 = i45;
            double[] dArrCopyOf = Arrays.copyOf(dArr4, i47);
            double[][] dArr7 = (double[][]) Arrays.copyOf(dArr5, i47);
            int i51 = i50 + 1;
            gn6Var.j[i51] = jx6.m(gn6Var.e, dArrCopyOf, dArr7);
            i45 = i51;
        }
        int i52 = 0;
        gn6Var.j[0] = jx6.m(gn6Var.e, dArr2, dArr);
        if (qn6VarArr3[0].j != -1) {
            int[] iArr5 = new int[i27];
            double[] dArr8 = new double[i27];
            double[][] dArr9 = (double[][]) Array.newInstance((Class<?>) cls, i27, 2);
            for (int i53 = 0; i53 < i27; i53++) {
                qn6 qn6Var13 = qn6VarArr3[i53];
                iArr5[i53] = qn6Var13.j;
                dArr8[i53] = qn6Var13.c;
                double[] dArr10 = dArr9[i53];
                dArr10[0] = qn6Var13.e;
                dArr10[1] = qn6Var13.f;
            }
            i52 = 0;
            gn6Var.k = new rx(iArr5, dArr8, dArr9);
        }
        gn6Var.z = new HashMap();
        if (arrayList != null) {
            for (String str50 : hashSet6) {
                fcb fcbVarC = fcb.c(str50);
                if (fcbVarC != null) {
                    fcbVarC.b = str50;
                    gn6Var.z.put(str50, fcbVarC);
                }
            }
            int size8 = arrayList.size();
            int i54 = i52;
            while (i54 < size8) {
                Object obj18 = arrayList.get(i54);
                i54++;
            }
            Iterator it6 = gn6Var.z.values().iterator();
            while (it6.hasNext()) {
                ((fcb) it6.next()).e();
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(" start: x: ");
        qn6 qn6Var = this.f;
        sb.append(qn6Var.e);
        sb.append(" y: ");
        sb.append(qn6Var.f);
        sb.append(" end: x: ");
        qn6 qn6Var2 = this.g;
        sb.append(qn6Var2.e);
        sb.append(" y: ");
        sb.append(qn6Var2.f);
        return sb.toString();
    }
}
