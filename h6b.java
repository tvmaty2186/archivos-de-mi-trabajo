package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class h6b {
    public final g6b a;
    public final dt9 b;

    public h6b(g6b g6bVar) {
        this.a = g6bVar;
        dt9 dt9Var = new dt9();
        dt9Var.a = 0;
        this.b = dt9Var;
    }

    public final View a(int i2, int i3, int i4, int i5) {
        g6b g6bVar = this.a;
        int iA = g6bVar.a();
        int iB = g6bVar.b();
        int i6 = i3 > i2 ? 1 : -1;
        View view = null;
        while (i2 != i3) {
            View viewC = g6bVar.c(i2);
            int iD = g6bVar.d(viewC);
            int iE = g6bVar.e(viewC);
            dt9 dt9Var = this.b;
            dt9Var.b = iA;
            dt9Var.c = iB;
            dt9Var.d = iD;
            dt9Var.e = iE;
            if (i4 != 0) {
                dt9Var.a = i4;
                if (dt9Var.a()) {
                    return viewC;
                }
            }
            if (i5 != 0) {
                dt9Var.a = i5;
                if (dt9Var.a()) {
                    view = viewC;
                }
            }
            i2 += i6;
        }
        return view;
    }

    public final boolean b(View view) {
        g6b g6bVar = this.a;
        int iA = g6bVar.a();
        int iB = g6bVar.b();
        int iD = g6bVar.d(view);
        int iE = g6bVar.e(view);
        dt9 dt9Var = this.b;
        dt9Var.b = iA;
        dt9Var.c = iB;
        dt9Var.d = iD;
        dt9Var.e = iE;
        dt9Var.a = 24579;
        return dt9Var.a();
    }
}
