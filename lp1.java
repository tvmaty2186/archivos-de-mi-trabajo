package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class lp1 implements p13, xl7, ne0, yl5 {
    public final m10 a;
    public final RectF b;
    public final uc7 c;
    public final Matrix d;
    public final Path e;
    public final RectF f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3584h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f3585i;
    public final b j;
    public ArrayList k;
    public final ria l;

    public lp1(b bVar, ue0 ue0Var, String str, boolean z, ArrayList arrayList, dn dnVar) {
        this.a = new m10(12);
        this.b = new RectF();
        this.c = new uc7();
        this.d = new Matrix();
        this.e = new Path();
        this.f = new RectF();
        this.g = str;
        this.j = bVar;
        this.f3584h = z;
        this.f3585i = arrayList;
        if (dnVar != null) {
            ria riaVar = new ria(dnVar);
            this.l = riaVar;
            riaVar.a(ue0Var);
            riaVar.b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            fp1 fp1Var = (fp1) arrayList.get(size);
            if (fp1Var instanceof ub4) {
                arrayList2.add((ub4) fp1Var);
            }
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ((ub4) arrayList2.get(size2)).d(arrayList.listIterator(arrayList.size()));
        }
    }

    @Override // defpackage.yl5
    public final void a(xl5 xl5Var, int i2, ArrayList arrayList, xl5 xl5Var2) {
        String str = this.g;
        if (!xl5Var.c(i2, str) && !"__container".equals(str)) {
            return;
        }
        if (!"__container".equals(str)) {
            xl5 xl5Var3 = new xl5(xl5Var2);
            xl5Var3.a.add(str);
            if (xl5Var.a(i2, str)) {
                xl5 xl5Var4 = new xl5(xl5Var3);
                xl5Var4.b = this;
                arrayList.add(xl5Var4);
            }
            xl5Var2 = xl5Var3;
        }
        if (!xl5Var.d(i2, str)) {
            return;
        }
        int iB = xl5Var.b(i2, str) + i2;
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = this.f3585i;
            if (i3 >= arrayList2.size()) {
                return;
            }
            fp1 fp1Var = (fp1) arrayList2.get(i3);
            if (fp1Var instanceof yl5) {
                ((yl5) fp1Var).a(xl5Var, iB, arrayList, xl5Var2);
            }
            i3++;
        }
    }

    @Override // defpackage.p13
    public final void b(RectF rectF, Matrix matrix, boolean z) {
        Matrix matrix2 = this.d;
        matrix2.set(matrix);
        ria riaVar = this.l;
        if (riaVar != null) {
            matrix2.preConcat(riaVar.e());
        }
        RectF rectF2 = this.f;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        ArrayList arrayList = this.f3585i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            fp1 fp1Var = (fp1) arrayList.get(size);
            if (fp1Var instanceof p13) {
                ((p13) fp1Var).b(rectF2, matrix2, z);
                rectF.union(rectF2);
            }
        }
    }

    @Override // defpackage.yl5
    public final void c(j72 j72Var, Object obj) {
        ria riaVar = this.l;
        if (riaVar != null) {
            riaVar.c(j72Var, obj);
        }
    }

    public final List d() {
        if (this.k == null) {
            this.k = new ArrayList();
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.f3585i;
                if (i2 >= arrayList.size()) {
                    break;
                }
                fp1 fp1Var = (fp1) arrayList.get(i2);
                if (fp1Var instanceof xl7) {
                    this.k.add((xl7) fp1Var);
                }
                i2++;
            }
        }
        return this.k;
    }

    @Override // defpackage.p13
    public final void e(Canvas canvas, Matrix matrix, int i2, m23 m23Var) {
        if (this.f3584h) {
            return;
        }
        Matrix matrix2 = this.d;
        matrix2.set(matrix);
        ria riaVar = this.l;
        if (riaVar != null) {
            matrix2.preConcat(riaVar.e());
            re0 re0Var = riaVar.j;
            i2 = (int) (((((re0Var == null ? 100 : ((Integer) re0Var.f()).intValue()) / 100.0f) * i2) / 255.0f) * 255.0f);
        }
        b bVar = this.j;
        boolean z = (bVar.v && h() && i2 != 255) || (m23Var != null && bVar.w && h());
        int i3 = z ? 255 : i2;
        uc7 uc7Var = this.c;
        if (z) {
            RectF rectF = this.b;
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            b(rectF, matrix, true);
            m10 m10Var = this.a;
            m10Var.b = i2;
            if (m23Var != null) {
                if (Color.alpha(m23Var.d) > 0) {
                    m10Var.c = m23Var;
                } else {
                    m10Var.c = null;
                }
                m23Var = null;
            } else {
                m10Var.c = null;
            }
            canvas = uc7Var.e(canvas, rectF, m10Var);
        } else if (m23Var != null) {
            m23 m23Var2 = new m23(m23Var);
            m23Var2.b(i3);
            m23Var = m23Var2;
        }
        ArrayList arrayList = this.f3585i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Object obj = arrayList.get(size);
            if (obj instanceof p13) {
                ((p13) obj).e(canvas, matrix2, i3, m23Var);
            }
        }
        if (z) {
            uc7Var.c();
        }
    }

    @Override // defpackage.ne0
    public final void f() {
        this.j.invalidateSelf();
    }

    @Override // defpackage.fp1
    public final void g(List list, List list2) {
        int size = list.size();
        ArrayList arrayList = this.f3585i;
        ArrayList arrayList2 = new ArrayList(arrayList.size() + size);
        arrayList2.addAll(list);
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            fp1 fp1Var = (fp1) arrayList.get(size2);
            fp1Var.g(arrayList2, arrayList.subList(0, size2));
            arrayList2.add(fp1Var);
        }
    }

    @Override // defpackage.fp1
    public final String getName() {
        throw null;
    }

    @Override // defpackage.xl7
    public final Path getPath() {
        Matrix matrix = this.d;
        matrix.reset();
        ria riaVar = this.l;
        if (riaVar != null) {
            matrix.set(riaVar.e());
        }
        Path path = this.e;
        path.reset();
        if (!this.f3584h) {
            ArrayList arrayList = this.f3585i;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                fp1 fp1Var = (fp1) arrayList.get(size);
                if (fp1Var instanceof xl7) {
                    path.addPath(((xl7) fp1Var).getPath(), matrix);
                }
            }
        }
        return path;
    }

    public final boolean h() {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f3585i;
            if (i2 >= arrayList.size()) {
                return false;
            }
            if ((arrayList.get(i2) instanceof p13) && (i3 = i3 + 1) >= 2) {
                return true;
            }
            i2++;
        }
    }

    public lp1(b bVar, ue0 ue0Var, ih9 ih9Var, v16 v16Var) {
        dn dnVar;
        String str = ih9Var.a;
        boolean z = ih9Var.c;
        List list = ih9Var.b;
        ArrayList arrayList = new ArrayList(list.size());
        int i2 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            fp1 fp1VarA = ((up1) list.get(i3)).a(bVar, v16Var, ue0Var);
            if (fp1VarA != null) {
                arrayList.add(fp1VarA);
            }
        }
        while (true) {
            if (i2 >= list.size()) {
                dnVar = null;
                break;
            }
            up1 up1Var = (up1) list.get(i2);
            if (up1Var instanceof dn) {
                dnVar = (dn) up1Var;
                break;
            }
            i2++;
        }
        this(bVar, ue0Var, str, z, arrayList, dnVar);
    }
}
