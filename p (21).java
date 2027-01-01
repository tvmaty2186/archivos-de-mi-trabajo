package androidx.recyclerview.widget;

import defpackage.nf;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class p {
    public final /* synthetic */ RecyclerView a;

    public p(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    public final void a(nf nfVar) {
        int i2 = nfVar.a;
        RecyclerView recyclerView = this.a;
        if (i2 == 1) {
            recyclerView.mLayout.onItemsAdded(recyclerView, nfVar.b, nfVar.d);
            return;
        }
        if (i2 == 2) {
            recyclerView.mLayout.onItemsRemoved(recyclerView, nfVar.b, nfVar.d);
        } else if (i2 == 4) {
            recyclerView.mLayout.onItemsUpdated(recyclerView, nfVar.b, nfVar.d, nfVar.c);
        } else {
            if (i2 != 8) {
                return;
            }
            recyclerView.mLayout.onItemsMoved(recyclerView, nfVar.b, nfVar.d, 1);
        }
    }
}
