package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class li6 implements xl7, ub4 {
    public final Path a = new Path();
    public final Path b = new Path();
    public final Path c = new Path();
    public final ArrayList d = new ArrayList();
    public final ji6 e;

    public li6(ji6 ji6Var) {
        this.e = ji6Var;
    }

    public final void a(Path.Op op) {
        Path path = this.b;
        path.reset();
        Path path2 = this.a;
        path2.reset();
        ArrayList arrayList = this.d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            xl7 xl7Var = (xl7) arrayList.get(size);
            if (xl7Var instanceof lp1) {
                lp1 lp1Var = (lp1) xl7Var;
                ArrayList arrayList2 = (ArrayList) lp1Var.d();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path path3 = ((xl7) arrayList2.get(size2)).getPath();
                    Matrix matrixE = lp1Var.d;
                    ria riaVar = lp1Var.l;
                    if (riaVar != null) {
                        matrixE = riaVar.e();
                    } else {
                        matrixE.reset();
                    }
                    path3.transform(matrixE);
                    path.addPath(path3);
                }
            } else {
                path.addPath(xl7Var.getPath());
            }
        }
        int i2 = 0;
        xl7 xl7Var2 = (xl7) arrayList.get(0);
        if (xl7Var2 instanceof lp1) {
            lp1 lp1Var2 = (lp1) xl7Var2;
            List listD = lp1Var2.d();
            while (true) {
                ArrayList arrayList3 = (ArrayList) listD;
                if (i2 >= arrayList3.size()) {
                    break;
                }
                Path path4 = ((xl7) arrayList3.get(i2)).getPath();
                Matrix matrixE2 = lp1Var2.d;
                ria riaVar2 = lp1Var2.l;
                if (riaVar2 != null) {
                    matrixE2 = riaVar2.e();
                } else {
                    matrixE2.reset();
                }
                path4.transform(matrixE2);
                path2.addPath(path4);
                i2++;
            }
        } else {
            path2.set(xl7Var2.getPath());
        }
        this.c.op(path2, path, op);
    }

    @Override // defpackage.ub4
    public final void d(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            fp1 fp1Var = (fp1) listIterator.previous();
            if (fp1Var instanceof xl7) {
                this.d.add((xl7) fp1Var);
                listIterator.remove();
            }
        }
    }

    @Override // defpackage.fp1
    public final void g(List list, List list2) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((xl7) arrayList.get(i2)).g(list, list2);
            i2++;
        }
    }

    @Override // defpackage.xl7
    public final Path getPath() {
        Path path = this.c;
        path.reset();
        ji6 ji6Var = this.e;
        if (!ji6Var.b) {
            int i2 = ki6.a[ji6Var.a.ordinal()];
            if (i2 == 1) {
                int i3 = 0;
                while (true) {
                    ArrayList arrayList = this.d;
                    if (i3 >= arrayList.size()) {
                        break;
                    }
                    path.addPath(((xl7) arrayList.get(i3)).getPath());
                    i3++;
                }
            } else {
                if (i2 == 2) {
                    a(Path.Op.UNION);
                    return path;
                }
                if (i2 == 3) {
                    a(Path.Op.REVERSE_DIFFERENCE);
                    return path;
                }
                if (i2 == 4) {
                    a(Path.Op.INTERSECT);
                    return path;
                }
                if (i2 == 5) {
                    a(Path.Op.XOR);
                    return path;
                }
            }
        }
        return path;
    }
}
