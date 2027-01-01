package com.moloco.sdk.internal.unity_bridge.internal;

import com.moloco.sdk.internal.unity_bridge.MolocoUnityShowCallback;
import com.moloco.sdk.publisher.MolocoAd;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ MolocoUnityShowCallback b;
    public final /* synthetic */ MolocoAd c;

    public /* synthetic */ c(MolocoUnityShowCallback molocoUnityShowCallback, MolocoAd molocoAd, int i2) {
        this.a = i2;
        this.b = molocoUnityShowCallback;
        this.c = molocoAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        MolocoAd molocoAd = this.c;
        MolocoUnityShowCallback molocoUnityShowCallback = this.b;
        switch (i2) {
            case 0:
                molocoUnityShowCallback.onAdHidden(molocoAd.getAdUnitId());
                break;
            case 1:
                molocoUnityShowCallback.onAdClicked(molocoAd.getAdUnitId());
                break;
            default:
                molocoUnityShowCallback.onAdShowSuccess(molocoAd.getAdUnitId());
                break;
        }
    }
}
