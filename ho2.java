package defpackage;

import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class ho2 extends ObservableListMultiTypeAdapter {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HallBookShelf f2944i;
    public int j;
    public int k;
    public c l;

    public ho2(c cVar) {
        cVar.getClass();
        this.l = cVar;
    }

    public final int a() {
        HallBookShelf hallBookShelf = this.f2944i;
        if (hallBookShelf != null) {
            return hallBookShelf.getBs_id();
        }
        return 0;
    }

    public final void b(le0 le0Var) {
        le0Var.getClass();
        this.f2944i = le0Var.b;
        this.j = le0Var.c;
        this.k = le0Var.d;
    }
}
