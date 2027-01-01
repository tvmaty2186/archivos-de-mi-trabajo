package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.b;
import com.google.android.flexbox.FlexItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class xm3 implements p13, ne0, zl5 {
    public final Path a;
    public final vm5 b;
    public final ue0 c;
    public final String d;
    public final boolean e;
    public final ArrayList f;
    public final rd1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final rd1 f4573h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public hza f4574i;
    public final b j;
    public re0 k;
    public float l;

    public xm3(b bVar, ue0 ue0Var, gh9 gh9Var) {
        Path path = new Path();
        this.a = path;
        this.b = new vm5(1, 0);
        this.f = new ArrayList();
        this.c = ue0Var;
        String str = gh9Var.c;
        wm wmVar = gh9Var.e;
        wm wmVar2 = gh9Var.d;
        this.d = str;
        this.e = gh9Var.f;
        this.j = bVar;
        if (ue0Var.k() != null) {
            pq3 pq3VarC = ((xm) ue0Var.k().b).c();
            this.k = pq3VarC;
            pq3VarC.a(this);
            ue0Var.d(this.k);
        }
        if (wmVar2 == null) {
            this.g = null;
            this.f4573h = null;
            return;
        }
        path.setFillType(gh9Var.b);
        re0 re0VarC = wmVar2.c();
        this.g = (rd1) re0VarC;
        re0VarC.a(this);
        ue0Var.d(re0VarC);
        re0 re0VarC2 = wmVar.c();
        this.f4573h = (rd1) re0VarC2;
        re0VarC2.a(this);
        ue0Var.d(re0VarC2);
    }

    @Override // defpackage.yl5
    public final void a(xl5 xl5Var, int i2, ArrayList arrayList, xl5 xl5Var2) {
        fl6.g(xl5Var, i2, arrayList, xl5Var2, this);
    }

    @Override // defpackage.p13
    public final void b(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.a;
        path.reset();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i2 >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((xl7) arrayList.get(i2)).getPath(), matrix);
                i2++;
            }
        }
    }

    @Override // defpackage.yl5
    public final void c(j72 j72Var, Object obj) {
        PointF pointF = q26.a;
        if (obj == 1) {
            this.g.k(j72Var);
            return;
        }
        if (obj == 4) {
            this.f4573h.k(j72Var);
            return;
        }
        ColorFilter colorFilter = q26.F;
        ue0 ue0Var = this.c;
        if (obj == colorFilter) {
            hza hzaVar = this.f4574i;
            if (hzaVar != null) {
                ue0Var.n(hzaVar);
            }
            hza hzaVar2 = new hza(j72Var, null);
            this.f4574i = hzaVar2;
            hzaVar2.a(this);
            ue0Var.d(this.f4574i);
            return;
        }
        if (obj == q26.e) {
            re0 re0Var = this.k;
            if (re0Var != null) {
                re0Var.k(j72Var);
                return;
            }
            hza hzaVar3 = new hza(j72Var, null);
            this.k = hzaVar3;
            hzaVar3.a(this);
            ue0Var.d(this.k);
        }
    }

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
    public final void e(Canvas canvas, Matrix matrix, int i2, m23 m23Var) {
        MaskFilter maskFilter;
        if (this.e) {
            return;
        }
        AsyncUpdates asyncUpdates = um5.a;
        rd1 rd1Var = this.g;
        int iM = rd1Var.m(rd1Var.b(), rd1Var.d());
        float fIntValue = ((Integer) this.f4573h.f()).intValue() / 100.0f;
        int iC = (fl6.c((int) (i2 * fIntValue)) << 24) | (iM & FlexItem.MAX_SIZE);
        vm5 vm5Var = this.b;
        vm5Var.setColor(iC);
        hza hzaVar = this.f4574i;
        if (hzaVar != null) {
            vm5Var.setColorFilter((ColorFilter) hzaVar.f());
        }
        re0 re0Var = this.k;
        if (re0Var != null) {
            float fFloatValue = ((Float) re0Var.f()).floatValue();
            if (fFloatValue == 0.0f) {
                vm5Var.setMaskFilter(null);
            } else if (fFloatValue != this.l) {
                ue0 ue0Var = this.c;
                if (ue0Var.A == fFloatValue) {
                    maskFilter = ue0Var.B;
                } else {
                    BlurMaskFilter blurMaskFilter = new BlurMaskFilter(fFloatValue / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    ue0Var.B = blurMaskFilter;
                    ue0Var.A = fFloatValue;
                    maskFilter = blurMaskFilter;
                }
                vm5Var.setMaskFilter(maskFilter);
            }
            this.l = fFloatValue;
        }
        if (m23Var != null) {
            m23Var.a((int) (fIntValue * 255.0f), vm5Var);
        } else {
            vm5Var.clearShadowLayer();
        }
        Path path = this.a;
        path.reset();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i3 >= arrayList.size()) {
                canvas.drawPath(path, vm5Var);
                AsyncUpdates asyncUpdates2 = um5.a;
                return;
            } else {
                path.addPath(((xl7) arrayList.get(i3)).getPath(), matrix);
                i3++;
            }
        }
    }

    @Override // defpackage.ne0
    public final void f() {
        this.j.invalidateSelf();
    }

    @Override // defpackage.fp1
    public final void g(List list, List list2) {
        for (int i2 = 0; i2 < list2.size(); i2++) {
            fp1 fp1Var = (fp1) list2.get(i2);
            if (fp1Var instanceof xl7) {
                this.f.add((xl7) fp1Var);
            }
        }
    }

    @Override // defpackage.fp1
    public final String getName() {
        return this.d;
    }
}
