package defpackage;

import androidx.appcompat.widget.SearchView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class o89 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ SearchView b;

    public /* synthetic */ o89(SearchView searchView, int i2) {
        this.a = i2;
        this.b = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        SearchView searchView = this.b;
        switch (i2) {
            case 0:
                searchView.s();
                break;
            default:
                nx1 nx1Var = searchView.O;
                if (nx1Var instanceof h2a) {
                    nx1Var.b(null);
                }
                break;
        }
    }
}
