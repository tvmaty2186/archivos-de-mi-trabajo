package defpackage;

import com.crazymaple.eventtracking.TrackingCallback;
import com.crazymaple.im.tracking.e;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ib1 implements TrackingCallback {
    public final /* synthetic */ kb1 a;

    public ib1(kb1 kb1Var) {
        this.a = kb1Var;
    }

    @Override // com.crazymaple.eventtracking.TrackingCallback
    public final void onFailure(Throwable th) {
        th.getClass();
        e.a.f(this.a);
    }

    @Override // com.crazymaple.eventtracking.TrackingCallback
    public final void onSuccess() {
        e.a.f(this.a);
    }
}
