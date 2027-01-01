package io.bidmachine.iab.vast.activity;

import android.view.View;
import defpackage.yza;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g implements View.OnClickListener {
    public final /* synthetic */ VastView a;

    public g(VastView vastView) {
        this.a = vastView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VastView vastView = this.a;
        yza yzaVar = vastView.t;
        if (yzaVar == null || !yzaVar.p || vastView.u.l || !vastView.z()) {
            if (vastView.I) {
                vastView.u();
            } else {
                vastView.x();
            }
        }
    }
}
