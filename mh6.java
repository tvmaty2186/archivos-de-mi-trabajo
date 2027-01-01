package defpackage;

import android.view.MenuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class mh6 {
    public final Runnable a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public final HashMap c = new HashMap();

    public mh6(Runnable runnable) {
        this.a = runnable;
    }

    public final boolean a(MenuItem menuItem) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            if (((k04) ((di6) it.next())).a.p(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void b(di6 di6Var) {
        this.b.remove(di6Var);
        lh6 lh6Var = (lh6) this.c.remove(di6Var);
        if (lh6Var != null) {
            lh6Var.a();
        }
        this.a.run();
    }
}
