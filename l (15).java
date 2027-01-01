package io.adjoe.core.net;

import defpackage.dv9;
import io.adjoe.sdk.internal.AdjoeActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class l implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ AdjoeActivity b;

    public l(AdjoeActivity adjoeActivity, String str) {
        this.a = str;
        this.b = adjoeActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.b(dv9.l(new StringBuilder("document.onTrackingLinkLoaded && document.onTrackingLinkLoaded('"), this.a, "');"));
    }
}
