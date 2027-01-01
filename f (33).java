package io.bidmachine.iab.vast.activity;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f implements View.OnClickListener {
    public final /* synthetic */ VastView a;

    public f(VastView vastView) {
        this.a = vastView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VastView vastView = this.a;
        if (vastView.C() || vastView.u.j) {
            vastView.K();
        }
    }
}
