package io.bidmachine.iab.vast.activity;

import defpackage.uq4;
import io.bidmachine.iab.measurer.VastAdMeasurer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i implements uq4 {
    public final List a;
    public final /* synthetic */ VastView b;

    public i(VastView vastView, List list) {
        this.b = vastView;
        this.a = list;
    }

    @Override // defpackage.uq4
    public final void a() {
        VastView vastView = this.b;
        if (vastView.u.j) {
            vastView.setLoadingViewVisibility(false);
        } else if (vastView.E) {
            vastView.H();
        } else {
            vastView.G();
        }
    }

    @Override // defpackage.uq4
    public final void b() {
        int i2 = VastView.i0;
        VastView vastView = this.b;
        vastView.g(this.a);
        VastAdMeasurer vastAdMeasurer = vastView.x;
        if (vastAdMeasurer != null) {
            vastAdMeasurer.onAdClicked();
        }
    }
}
