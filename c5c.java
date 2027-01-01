package defpackage;

import io.bidmachine.AdResponseAdProcessCallback;
import io.bidmachine.ExpirationHandler;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c5c implements ExpirationHandler.Listener {
    public final AdResponseAdProcessCallback a;

    public c5c(AdResponseAdProcessCallback adResponseAdProcessCallback) {
        this.a = adResponseAdProcessCallback;
    }

    @Override // io.bidmachine.ExpirationHandler.Listener
    public final void onExpired() {
        this.a.processLoadFail(new eb0(eb0.f, -1, "Creative loading timeout reached"));
    }
}
