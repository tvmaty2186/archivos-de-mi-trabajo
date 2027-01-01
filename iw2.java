package defpackage;

import android.view.View;
import java.util.ArrayDeque;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class iw2 implements afb {
    public boolean a;
    public boolean b;
    public boolean c;
    public final Object d;

    public iw2() {
        this.a = true;
        this.d = new ArrayDeque();
    }

    public void a() {
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        if (this.c) {
            return;
        }
        try {
            this.c = true;
            while (!arrayDeque.isEmpty()) {
                if (!(this.b || !this.a)) {
                    break;
                }
                Runnable runnable = (Runnable) arrayDeque.poll();
                if (runnable != null) {
                    runnable.run();
                }
            }
        } finally {
            this.c = false;
        }
    }

    @Override // defpackage.afb
    public ktb r(View view, ktb ktbVar, cw5 cw5Var) {
        if (this.a) {
            cw5Var.d = ktbVar.a() + cw5Var.d;
        }
        boolean zY = f94.y(view);
        if (this.b) {
            if (zY) {
                cw5Var.c = ktbVar.b() + cw5Var.c;
            } else {
                cw5Var.a = ktbVar.b() + cw5Var.a;
            }
        }
        if (this.c) {
            if (zY) {
                cw5Var.a = ktbVar.c() + cw5Var.a;
            } else {
                cw5Var.c = ktbVar.c() + cw5Var.c;
            }
        }
        int i2 = cw5Var.a;
        int i3 = cw5Var.b;
        int i4 = cw5Var.c;
        int i5 = cw5Var.d;
        WeakHashMap weakHashMap = d7b.a;
        view.setPaddingRelative(i2, i3, i4, i5);
        ((wt9) this.d).r(view, ktbVar, cw5Var);
        return ktbVar;
    }

    public iw2(boolean z, boolean z2, boolean z3, wt9 wt9Var) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = wt9Var;
    }
}
