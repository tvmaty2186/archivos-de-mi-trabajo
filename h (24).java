package io.bidmachine.iab.vast.activity;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h implements View.OnClickListener {
    public final /* synthetic */ VastView a;

    public h(VastView vastView) {
        this.a = vastView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = VastView.i0;
        VastView vastView = this.a;
        if (vastView.B()) {
            VastView.C c = vastView.u;
            c.j = false;
            c.d = 0;
            vastView.F();
            vastView.y(vastView.t.d.getAppodealExtension());
            vastView.I("restartPlayback");
        }
    }
}
