package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class t00 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final s00 f4159h = new s00();
    public final oz6 a;
    public final j8c b;
    public List e;
    public int g;
    public final CopyOnWriteArrayList d = new CopyOnWriteArrayList();
    public List f = Collections.EMPTY_LIST;
    public final s00 c = f4159h;

    public t00(oz6 oz6Var, j8c j8cVar) {
        this.a = oz6Var;
        this.b = j8cVar;
    }

    public final void a(Runnable runnable) {
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            yt5 yt5Var = ((xt5) it.next()).a;
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void b(List list, Runnable runnable) {
        int i2 = this.g + 1;
        this.g = i2;
        List list2 = this.e;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        oz6 oz6Var = this.a;
        if (list == null) {
            int size = list2.size();
            this.e = null;
            this.f = Collections.EMPTY_LIST;
            oz6Var.r(0, size);
            a(runnable);
            return;
        }
        if (list2 != null) {
            ((Executor) this.b.a).execute(new r00(this, list2, list, i2, runnable));
            return;
        }
        this.e = list;
        this.f = Collections.unmodifiableList(list);
        oz6Var.p(0, list.size());
        a(runnable);
    }
}
