package defpackage;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n88 extends c0 {
    public final gd5 c;
    public final u88 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n88(gd5 gd5Var, tp8 tp8Var) {
        super(gd5Var.d);
        gd5Var.getClass();
        tp8Var.getClass();
        this.c = gd5Var;
        u88 u88Var = new u88(0);
        this.d = u88Var;
        RecyclerView recyclerView = gd5Var.q;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(u88Var);
        recyclerView.setRecycledViewPool(tp8Var);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.addItemDecoration(new r88());
    }
}
