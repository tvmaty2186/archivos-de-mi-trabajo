package defpackage;

import androidx.appcompat.widget.ActionMenuView;
import androidx.work.impl.d;
import com.google.android.material.bottomappbar.BottomAppBar;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class yq0 implements Runnable {
    public final /* synthetic */ int a = 0;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;

    public yq0(w78 w78Var, mu9 mu9Var, boolean z, int i2) {
        w78Var.getClass();
        mu9Var.getClass();
        this.d = w78Var;
        this.e = mu9Var;
        this.b = z;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVarB;
        switch (this.a) {
            case 0:
                ActionMenuView actionMenuView = (ActionMenuView) this.d;
                actionMenuView.setTranslationX(((BottomAppBar) this.e).D(actionMenuView, this.c, this.b));
                return;
            default:
                boolean z = this.b;
                w78 w78Var = (w78) this.d;
                mu9 mu9Var = (mu9) this.e;
                if (!z) {
                    int i2 = this.c;
                    w78Var.getClass();
                    String str = mu9Var.a.a;
                    synchronized (w78Var.k) {
                        try {
                            if (w78Var.f.get(str) != null) {
                                vy5.c().getClass();
                            } else {
                                Set set = (Set) w78Var.f4463h.get(str);
                                if (set != null && set.contains(mu9Var)) {
                                    w78.d(w78Var.b(str), i2);
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    break;
                } else {
                    int i3 = this.c;
                    w78Var.getClass();
                    String str2 = mu9Var.a.a;
                    synchronized (w78Var.k) {
                        dVarB = w78Var.b(str2);
                        break;
                    }
                    w78.d(dVarB, i3);
                }
                vy5 vy5VarC = vy5.c();
                vy5.e("StopWorkRunnable");
                String str3 = ((mu9) this.e).a.a;
                vy5VarC.getClass();
                return;
        }
    }

    public yq0(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i2, boolean z) {
        this.e = bottomAppBar;
        this.d = actionMenuView;
        this.c = i2;
        this.b = z;
    }
}
