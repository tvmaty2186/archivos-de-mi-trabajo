package com.moloco.sdk.internal.unity_bridge.internal;

import android.os.Handler;
import com.moloco.sdk.internal.unity_bridge.MolocoUnityLoadCallback;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.InterstitialAd;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.MolocoAdError;
import defpackage.shb;
import io.ktor.util.collections.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b implements AdLoad.Listener {
    public final /* synthetic */ e a;
    public final /* synthetic */ String b;
    public final /* synthetic */ InterstitialAd c;
    public final /* synthetic */ Handler d;
    public final /* synthetic */ MolocoUnityLoadCallback e;

    public b(e eVar, String str, InterstitialAd interstitialAd, Handler handler, MolocoUnityLoadCallback molocoUnityLoadCallback) {
        this.a = eVar;
        this.b = str;
        this.c = interstitialAd;
        this.d = handler;
        this.e = molocoUnityLoadCallback;
    }

    @Override // com.moloco.sdk.publisher.AdLoad.Listener
    public final void onAdLoadFailed(MolocoAdError molocoAdError) {
        molocoAdError.getClass();
        this.d.post(new shb(this.e, 14, this.b, molocoAdError));
    }

    @Override // com.moloco.sdk.publisher.AdLoad.Listener
    public final void onAdLoadSuccess(MolocoAd molocoAd) {
        molocoAd.getClass();
        ConcurrentMap concurrentMap = this.a.a;
        InterstitialAd interstitialAd = this.c;
        String str = this.b;
        concurrentMap.put(str, interstitialAd);
        this.d.post(new a(this.e, str, 1));
    }
}
