package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ow3 extends rp8 {
    public final /* synthetic */ int a;

    @Override // defpackage.rp8
    public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
        switch (this.a) {
            case 0:
                if (i2 == 0) {
                    throw null;
                }
                return;
            case 1:
            default:
                return;
        }
    }

    @Override // defpackage.rp8
    public void onScrolled(RecyclerView recyclerView, int i2, int i3) {
        int i4 = this.a;
    }

    private final void a(RecyclerView recyclerView, int i2) {
    }

    private final void b(RecyclerView recyclerView, int i2) {
    }

    private final void c(RecyclerView recyclerView, int i2, int i3) {
    }
}
