package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ss8 implements p13, xl7, ub4, ne0, zl5 {
    public final Matrix a = new Matrix();
    public final Path b = new Path();
    public final b c;
    public final ue0 d;
    public final String e;
    public final boolean f;
    public final pq3 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final pq3 f4143h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ria f4144i;
    public lp1 j;

    public ss8(b bVar, ue0 ue0Var, ep8 ep8Var) {
        this.c = bVar;
        this.d = ue0Var;
        this.e = (String) ep8Var.b;
        this.f = ep8Var.d;
        pq3 pq3VarC = ep8Var.c.c();
        this.g = pq3VarC;
        ue0Var.d(pq3VarC);
        pq3VarC.a(this);
        pq3 pq3VarC2 = ((xm) ep8Var.e).c();
        this.f4143h = pq3VarC2;
        ue0Var.d(pq3VarC2);
        pq3VarC2.a(this);
        dn dnVar = (dn) ep8Var.f;
        dnVar.getClass();
        ria riaVar = new ria(dnVar);
        this.f4144i = riaVar;
        riaVar.a(ue0Var);
        riaVar.b(this);
    }

    @Override // defpackage.yl5
    public final void a(xl5 xl5Var, int i2, ArrayList arrayList, xl5 xl5Var2) {
        fl6.g(xl5Var, i2, arrayList, xl5Var2, this);
        for (int i3 = 0; i3 < this.j.f3585i.size(); i3++) {
            fp1 fp1Var = (fp1) this.j.f3585i.get(i3);
            if (fp1Var instanceof zl5) {
                fl6.g(xl5Var, i2, arrayList, xl5Var2, (zl5) fp1Var);
            }
        }
    }

    @Override // defpackage.p13
    public final void b(RectF rectF, Matrix matrix, boolean z) {
        this.j.b(rectF, matrix, z);
    }

    @Override // defpackage.yl5
    public final void c(j72 j72Var, Object obj) {
        if (this.f4144i.c(j72Var, obj)) {
            return;
        }
        if (obj == q26.p) {
            this.g.k(j72Var);
        } else if (obj == q26.q) {
            this.f4143h.k(j72Var);
        }
    }

    @Override // defpackage.ub4
    public final void d(ListIterator listIterator) {
        if (this.j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((fp1) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.j = new lp1(this.c, this.d, "Repeater", this.f, arrayList, null);
    }

    @Override // defpackage.p13
    public final void e(Canvas canvas, Matrix matrix, int i2, m23 m23Var) {
        float fFloatValue = ((Float) this.g.f()).floatValue();
        float fFloatValue2 = ((Float) this.f4143h.f()).floatValue();
        ria riaVar = this.f4144i;
        float fFloatValue3 = ((Float) riaVar.m.f()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) riaVar.n.f()).floatValue() / 100.0f;
        for (int i3 = ((int) fFloatValue) - 1; i3 >= 0; i3--) {
            Matrix matrix2 = this.a;
            matrix2.set(matrix);
            float f = i3;
            matrix2.preConcat(riaVar.f(f + fFloatValue2));
            this.j.e(canvas, matrix2, (int) (fl6.f(fFloatValue3, fFloatValue4, f / fFloatValue) * i2), m23Var);
        }
    }

    @Override // defpackage.ne0
    public final void f() {
        this.c.invalidateSelf();
    }

    @Override // defpackage.fp1
    public final void g(List list, List list2) {
        this.j.g(list, list2);
    }

    @Override // defpackage.fp1
    public final String getName() {
        return this.e;
    }

    @Override // defpackage.xl7
    public final Path getPath() {
        Path path = this.j.getPath();
        Path path2 = this.b;
        path2.reset();
        float fFloatValue = ((Float) this.g.f()).floatValue();
        float fFloatValue2 = ((Float) this.f4143h.f()).floatValue();
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            Matrix matrixF = this.f4144i.f(i2 + fFloatValue2);
            Matrix matrix = this.a;
            matrix.set(matrixF);
            path2.addPath(path, matrix);
        }
        return path2;
    }
}
