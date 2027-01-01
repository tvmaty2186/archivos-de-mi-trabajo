package com.applovin.mediation.adapters;

import com.google.android.gms.ads.nativead.MediaView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ MediaView b;

    public /* synthetic */ a(MediaView mediaView, int i2) {
        this.a = i2;
        this.b = mediaView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        MediaView mediaView = this.b;
        switch (i2) {
            case 0:
                ((GoogleAdManagerMediationAdapter.AutoMeasuringMediaView) mediaView).lambda$requestLayout$0();
                break;
            default:
                ((GoogleMediationAdapter.AutoMeasuringMediaView) mediaView).lambda$requestLayout$0();
                break;
        }
    }
}
