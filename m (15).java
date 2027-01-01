package io.adjoe.core.net;

import io.adjoe.sdk.internal.AdjoeActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m implements nf {
    public final /* synthetic */ n a;

    public m(n nVar) {
        this.a = nVar;
    }

    @Override // io.adjoe.core.net.nf
    public final void onError(String str) {
        AdjoeActivity adjoeActivityA = this.a.a();
        if (adjoeActivityA == null) {
            return;
        }
        adjoeActivityA.runOnUiThread(new l(adjoeActivityA, str));
    }

    @Override // io.adjoe.core.net.nf
    public final void onSuccess(String str) {
        AdjoeActivity adjoeActivityA = this.a.a();
        if (adjoeActivityA == null) {
            return;
        }
        adjoeActivityA.runOnUiThread(new l(adjoeActivityA, str));
    }
}
