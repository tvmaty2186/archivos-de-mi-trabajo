package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.b;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class bh0 implements ne0, zl5, p13 {
    public final b e;
    public final ue0 f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f347h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final vm5 f348i;
    public final pq3 j;
    public final rd1 k;
    public final ArrayList l;
    public final pq3 m;
    public hza n;
    public re0 o;
    public float p;
    public final PathMeasure a = new PathMeasure();
    public final Path b = new Path();
    public final Path c = new Path();
    public final RectF d = new RectF();
    public final ArrayList g = new ArrayList();

    public bh0(b bVar, ue0 ue0Var, Paint.Cap cap, Paint.Join join, float f, wm wmVar, xm xmVar, ArrayList arrayList, xm xmVar2) {
        vm5 vm5Var = new vm5(1, 0);
        this.f348i = vm5Var;
        this.p = 0.0f;
        this.e = bVar;
        this.f = ue0Var;
        vm5Var.setStyle(Paint.Style.STROKE);
        vm5Var.setStrokeCap(cap);
        vm5Var.setStrokeJoin(join);
        vm5Var.setStrokeMiter(f);
        this.k = (rd1) wmVar.c();
        this.j = xmVar.c();
        if (xmVar2 == null) {
            this.m = null;
        } else {
            this.m = xmVar2.c();
        }
        this.l = new ArrayList(arrayList.size());
        this.f347h = new float[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            this.l.add(((xm) arrayList.get(i2)).c());
        }
        ue0Var.d(this.k);
        ue0Var.d(this.j);
        for (int i3 = 0; i3 < this.l.size(); i3++) {
            ue0Var.d((re0) this.l.get(i3));
        }
        pq3 pq3Var = this.m;
        if (pq3Var != null) {
            ue0Var.d(pq3Var);
        }
        this.k.a(this);
        this.j.a(this);
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            ((re0) this.l.get(i4)).a(this);
        }
        pq3 pq3Var2 = this.m;
        if (pq3Var2 != null) {
            pq3Var2.a(this);
        }
        if (ue0Var.k() != null) {
            pq3 pq3VarC = ((xm) ue0Var.k().b).c();
            this.o = pq3VarC;
            pq3VarC.a(this);
            ue0Var.d(this.o);
        }
    }

    @Override // defpackage.yl5
    public final void a(xl5 xl5Var, int i2, ArrayList arrayList, xl5 xl5Var2) {
        fl6.g(xl5Var, i2, arrayList, xl5Var2, this);
    }

    @Override // defpackage.p13
    public final void b(RectF rectF, Matrix matrix, boolean z) {
        AsyncUpdates asyncUpdates = um5.a;
        Path path = this.b;
        path.reset();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i2 >= arrayList.size()) {
                RectF rectF2 = this.d;
                path.computeBounds(rectF2, false);
                float fM = this.j.m() / 2.0f;
                rectF2.set(rectF2.left - fM, rectF2.top - fM, rectF2.right + fM, rectF2.bottom + fM);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                AsyncUpdates asyncUpdates2 = um5.a;
                return;
            }
            ah0 ah0Var = (ah0) arrayList.get(i2);
            for (int i3 = 0; i3 < ah0Var.a.size(); i3++) {
                path.addPath(((xl7) ah0Var.a.get(i3)).getPath(), matrix);
            }
            i2++;
        }
    }

    @Override // defpackage.yl5
    public void c(j72 j72Var, Object obj) {
        PointF pointF = q26.a;
        if (obj == 4) {
            this.k.k(j72Var);
            return;
        }
        if (obj == q26.n) {
            this.j.k(j72Var);
            return;
        }
        ColorFilter colorFilter = q26.F;
        ue0 ue0Var = this.f;
        if (obj == colorFilter) {
            hza hzaVar = this.n;
            if (hzaVar != null) {
                ue0Var.n(hzaVar);
            }
            hza hzaVar2 = new hza(j72Var, null);
            this.n = hzaVar2;
            hzaVar2.a(this);
            ue0Var.d(this.n);
            return;
        }
        if (obj == q26.e) {
            re0 re0Var = this.o;
            if (re0Var != null) {
                re0Var.k(j72Var);
                return;
            }
            hza hzaVar3 = new hza(j72Var, null);
            this.o = hzaVar3;
            hzaVar3.a(this);
            ue0Var.d(this.o);
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x01f8  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.p13
    public void e(Canvas canvas, Matrix matrix, int i2, m23 m23Var) {
        int i3;
        float f;
        MaskFilter maskFilter;
        float[] fArr;
        bh0 bh0Var = this;
        AsyncUpdates asyncUpdates = um5.a;
        float[] fArr2 = (float[]) tya.e.get();
        boolean z = false;
        fArr2[0] = 0.0f;
        int i4 = 1;
        fArr2[1] = 0.0f;
        fArr2[2] = 37394.73f;
        fArr2[3] = 39575.234f;
        matrix.mapPoints(fArr2);
        if (fArr2[0] == fArr2[2] || fArr2[1] == fArr2[3]) {
            return;
        }
        float f2 = 100.0f;
        float fIntValue = ((Integer) bh0Var.k.f()).intValue() / 100.0f;
        int iC = fl6.c((int) (i2 * fIntValue));
        vm5 vm5Var = bh0Var.f348i;
        vm5Var.setAlpha(iC);
        vm5Var.setStrokeWidth(bh0Var.j.m());
        if (vm5Var.getStrokeWidth() <= 0.0f) {
            return;
        }
        ArrayList arrayList = bh0Var.l;
        if (!arrayList.isEmpty()) {
            int i5 = 0;
            while (true) {
                int size = arrayList.size();
                fArr = bh0Var.f347h;
                if (i5 >= size) {
                    break;
                }
                float fFloatValue = ((Float) ((re0) arrayList.get(i5)).f()).floatValue();
                fArr[i5] = fFloatValue;
                if (i5 % 2 == 0) {
                    if (fFloatValue < 1.0f) {
                        fArr[i5] = 1.0f;
                    }
                } else if (fFloatValue < 0.1f) {
                    fArr[i5] = 0.1f;
                }
                i5++;
            }
            pq3 pq3Var = bh0Var.m;
            vm5Var.setPathEffect(new DashPathEffect(fArr, pq3Var == null ? 0.0f : ((Float) pq3Var.f()).floatValue()));
            AsyncUpdates asyncUpdates2 = um5.a;
        }
        hza hzaVar = bh0Var.n;
        if (hzaVar != null) {
            vm5Var.setColorFilter((ColorFilter) hzaVar.f());
        }
        re0 re0Var = bh0Var.o;
        if (re0Var != null) {
            float fFloatValue2 = ((Float) re0Var.f()).floatValue();
            if (fFloatValue2 == 0.0f) {
                vm5Var.setMaskFilter(null);
            } else if (fFloatValue2 != bh0Var.p) {
                ue0 ue0Var = bh0Var.f;
                if (ue0Var.A == fFloatValue2) {
                    maskFilter = ue0Var.B;
                } else {
                    BlurMaskFilter blurMaskFilter = new BlurMaskFilter(fFloatValue2 / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    ue0Var.B = blurMaskFilter;
                    ue0Var.A = fFloatValue2;
                    maskFilter = blurMaskFilter;
                }
                vm5Var.setMaskFilter(maskFilter);
            }
            bh0Var.p = fFloatValue2;
        }
        if (m23Var != null) {
            m23Var.a((int) (fIntValue * 255.0f), vm5Var);
        }
        canvas.save();
        canvas.concat(matrix);
        int i6 = 0;
        while (true) {
            ArrayList arrayList2 = bh0Var.g;
            if (i6 >= arrayList2.size()) {
                canvas.restore();
                AsyncUpdates asyncUpdates3 = um5.a;
                return;
            }
            ah0 ah0Var = (ah0) arrayList2.get(i6);
            vka vkaVar = ah0Var.b;
            ArrayList arrayList3 = ah0Var.a;
            Path path = bh0Var.b;
            if (vkaVar != null) {
                AsyncUpdates asyncUpdates4 = um5.a;
                path.reset();
                for (int size2 = arrayList3.size() - i4; size2 >= 0; size2--) {
                    path.addPath(((xl7) arrayList3.get(size2)).getPath());
                }
                float fFloatValue3 = ((Float) vkaVar.d.f()).floatValue() / f2;
                float fFloatValue4 = ((Float) vkaVar.e.f()).floatValue() / f2;
                float fFloatValue5 = ((Float) vkaVar.f.f()).floatValue() / 360.0f;
                if (fFloatValue3 >= 0.01f || fFloatValue4 <= 0.99f) {
                    PathMeasure pathMeasure = bh0Var.a;
                    pathMeasure.setPath(path, z);
                    float length = pathMeasure.getLength();
                    while (pathMeasure.nextContour()) {
                        length += pathMeasure.getLength();
                    }
                    float f3 = fFloatValue5 * length;
                    float f4 = (fFloatValue3 * length) + f3;
                    float fMin = Math.min((fFloatValue4 * length) + f3, (f4 + length) - 1.0f);
                    int size3 = arrayList3.size() - i4;
                    float f5 = 0.0f;
                    while (size3 >= 0) {
                        int i7 = i4;
                        Path path2 = ((xl7) arrayList3.get(size3)).getPath();
                        Path path3 = bh0Var.c;
                        path3.set(path2);
                        pathMeasure.setPath(path3, z);
                        float length2 = pathMeasure.getLength();
                        if (fMin > length) {
                            float f6 = fMin - length;
                            if (f6 >= f5 + length2 || f5 >= f6) {
                                f = f5 + length2;
                                if (f < f4 && f5 <= fMin) {
                                    if (f > fMin || f4 >= f5) {
                                        tya.a(path3, f4 < f5 ? 0.0f : (f4 - f5) / length2, fMin > f ? 1.0f : (fMin - f5) / length2, 0.0f);
                                        canvas.drawPath(path3, vm5Var);
                                    } else {
                                        canvas.drawPath(path3, vm5Var);
                                    }
                                }
                            } else {
                                tya.a(path3, f4 > length ? (f4 - length) / length2 : 0.0f, Math.min(f6 / length2, 1.0f), 0.0f);
                                canvas.drawPath(path3, vm5Var);
                            }
                        } else {
                            f = f5 + length2;
                            if (f < f4) {
                            }
                        }
                        f5 += length2;
                        size3--;
                        bh0Var = this;
                        i4 = i7;
                        z = false;
                    }
                    i3 = i4;
                    AsyncUpdates asyncUpdates5 = um5.a;
                } else {
                    canvas.drawPath(path, vm5Var);
                    AsyncUpdates asyncUpdates6 = um5.a;
                    i3 = i4;
                }
            } else {
                i3 = i4;
                AsyncUpdates asyncUpdates7 = um5.a;
                path.reset();
                for (int size4 = arrayList3.size() - 1; size4 >= 0; size4--) {
                    path.addPath(((xl7) arrayList3.get(size4)).getPath());
                }
                AsyncUpdates asyncUpdates8 = um5.a;
                canvas.drawPath(path, vm5Var);
            }
            i6++;
            bh0Var = this;
            i4 = i3;
            z = false;
            f2 = 100.0f;
        }
    }

    @Override // defpackage.ne0
    public final void f() {
        this.e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065 A[SYNTHETIC] */
    @Override // defpackage.fp1
    public final void g(List list, List list2) {
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) list;
        ah0 ah0Var = null;
        vka vkaVar = null;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            fp1 fp1Var = (fp1) arrayList2.get(size);
            if (fp1Var instanceof vka) {
                vka vkaVar2 = (vka) fp1Var;
                if (vkaVar2.c == ShapeTrimPath$Type.INDIVIDUALLY) {
                    vkaVar = vkaVar2;
                }
            }
        }
        if (vkaVar != null) {
            vkaVar.a(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            arrayList = this.g;
            if (size2 < 0) {
                break;
            }
            fp1 fp1Var2 = (fp1) list2.get(size2);
            if (fp1Var2 instanceof vka) {
                vka vkaVar3 = (vka) fp1Var2;
                if (vkaVar3.c == ShapeTrimPath$Type.INDIVIDUALLY) {
                    if (ah0Var != null) {
                        arrayList.add(ah0Var);
                    }
                    ah0 ah0Var2 = new ah0(vkaVar3);
                    vkaVar3.a(this);
                    ah0Var = ah0Var2;
                } else if (!(fp1Var2 instanceof xl7)) {
                    if (ah0Var == null) {
                        ah0Var = new ah0(vkaVar);
                    }
                    ah0Var.a.add((xl7) fp1Var2);
                }
            } else if (!(fp1Var2 instanceof xl7)) {
                if (ah0Var == null) {
                    ah0Var = new ah0(vkaVar);
                }
                ah0Var.a.add((xl7) fp1Var2);
            }
        }
        if (ah0Var != null) {
            arrayList.add(ah0Var);
        }
    }
}
