package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class wp0 extends rp8 {
    public final /* synthetic */ qp0 a;

    public wp0(qp0 qp0Var) {
        this.a = qp0Var;
    }

    @Override // defpackage.rp8
    public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
        if (i2 == 0) {
            this.a.invoke();
        }
    }
}
