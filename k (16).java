package io.adjoe.core.net;

import android.view.View;
import io.adjoe.sdk.internal.AdjoeActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k implements View.OnClickListener {
    public final /* synthetic */ AdjoeActivity a;
    public final /* synthetic */ String b;

    public k(AdjoeActivity adjoeActivity, String str) {
        this.a = adjoeActivity;
        this.b = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.a.b("onSnackbarClick(" + this.b + ");");
    }
}
