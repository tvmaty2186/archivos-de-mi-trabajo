package defpackage;

import android.app.Activity;
import android.util.SparseArray;
import com.newleaf.app.android.victor.ad.i;
import com.tapjoy.TJConnectListener;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qc7 extends TJConnectListener {
    public final /* synthetic */ WeakReference b;
    public final /* synthetic */ i c;

    public qc7(WeakReference weakReference, i iVar) {
        this.b = weakReference;
        this.c = iVar;
    }

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectFailure(int i2, String str) {
        super.onConnectFailure(i2, str);
        rv.C("OfferWallManager", "connectToTapjoy onConnectFailure " + i2 + " - " + str);
        i iVar = this.c;
        if (iVar == null || iVar.a) {
            return;
        }
        iVar.b(false);
    }

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectSuccess() {
        SparseArray sparseArray = rc7.a;
        rc7.b((Activity) this.b.get());
    }
}
