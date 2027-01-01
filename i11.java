package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.player.view.CatalogView;
import com.newleaf.app.android.victor.view.RecyclerViewAtBottomSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i11 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;
    public final /* synthetic */ CatalogView c;

    public /* synthetic */ i11(RecyclerViewAtBottomSheetBehavior recyclerViewAtBottomSheetBehavior, CatalogView catalogView, int i2) {
        this.a = i2;
        this.b = recyclerViewAtBottomSheetBehavior;
        this.c = catalogView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        CatalogView catalogView = this.c;
        switch (i2) {
            case 0:
                CatalogView.a(catalogView);
                break;
            default:
                CatalogView.a(catalogView);
                break;
        }
    }
}
