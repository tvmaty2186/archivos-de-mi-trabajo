package defpackage;

import io.bidmachine.BidMachineTrackingObject;
import io.bidmachine.HeaderBiddingAdapter;
import io.bidmachine.InternalNetworkInitializationCallback;
import io.bidmachine.NetworkAdapter;
import io.bidmachine.TrackEventType;
import io.bidmachine.l;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class wz6 implements InternalNetworkInitializationCallback {
    public final WeakReference a;

    public wz6(l lVar) {
        this.a = new WeakReference(lVar);
    }

    @Override // io.bidmachine.InternalNetworkInitializationCallback
    public final void onFail(NetworkAdapter networkAdapter, String str) {
        l lVar = (l) this.a.get();
        if (lVar != null) {
            lVar.a(str);
        }
    }

    @Override // io.bidmachine.InternalNetworkInitializationCallback
    public final void onSuccess(NetworkAdapter networkAdapter) {
        l lVar = (l) this.a.get();
        if (lVar != null) {
            String str = lVar.e;
            az5.b(str, new kw3(networkAdapter, 23));
            boolean z = networkAdapter instanceof HeaderBiddingAdapter;
            BidMachineTrackingObject bidMachineTrackingObject = lVar.f;
            if (z) {
                TrackEventType trackEventType = TrackEventType.HeaderBiddingNetworkInitialize;
                ac3 ac3Var = new ac3();
                ac3Var.b = str;
                bidMachineTrackingObject.eventFinish(trackEventType, null, ac3Var, null);
            } else {
                bidMachineTrackingObject.clearEvent(TrackEventType.HeaderBiddingNetworkInitialize);
            }
            l.f3203i.remove(lVar);
        }
    }
}
