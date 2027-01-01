package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class x62 implements mn1 {
    public final Context a;
    public final lv8 b;

    public x62(Context context, lv8 lv8Var) {
        this.a = context.getApplicationContext();
        this.b = lv8Var;
    }

    @Override // defpackage.yr5
    public final void onStart() {
        hm9 hm9VarB = hm9.b(this.a);
        lv8 lv8Var = this.b;
        synchronized (hm9VarB) {
            ((HashSet) hm9VarB.d).add(lv8Var);
            if (!hm9VarB.b && !((HashSet) hm9VarB.d).isEmpty()) {
                h20 h20Var = (h20) hm9VarB.c;
                h93 h93Var = (h93) h20Var.c;
                boolean z = false;
                h20Var.a = ((ConnectivityManager) h93Var.get()).getActiveNetwork() != null;
                try {
                    ((ConnectivityManager) h93Var.get()).registerDefaultNetworkCallback((hi2) h20Var.d);
                    z = true;
                } catch (RuntimeException unused) {
                }
                hm9VarB.b = z;
            }
        }
    }

    @Override // defpackage.yr5
    public final void onStop() {
        hm9 hm9VarB = hm9.b(this.a);
        lv8 lv8Var = this.b;
        synchronized (hm9VarB) {
            ((HashSet) hm9VarB.d).remove(lv8Var);
            if (hm9VarB.b && ((HashSet) hm9VarB.d).isEmpty()) {
                h20 h20Var = (h20) hm9VarB.c;
                ((ConnectivityManager) ((h93) h20Var.c).get()).unregisterNetworkCallback((hi2) h20Var.d);
                hm9VarB.b = false;
            }
        }
    }

    @Override // defpackage.yr5
    public final void onDestroy() {
    }
}
