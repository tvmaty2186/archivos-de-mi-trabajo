package defpackage;

import android.app.Activity;
import android.os.Handler;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapters.MolocoMediationAdapter;
import com.moloco.sdk.internal.unity_bridge.MolocoUnityLoadCallback;
import com.moloco.sdk.internal.unity_bridge.internal.a;
import com.moloco.sdk.internal.unity_bridge.internal.b;
import com.moloco.sdk.internal.unity_bridge.internal.e;
import com.moloco.sdk.publisher.InterstitialAd;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.NativeAd;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class nm6 implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ nm6(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        Object obj7 = this.b;
        switch (i2) {
            case 0:
                return ((MolocoMediationAdapter) obj7).lambda$loadAdViewAd$4((MaxAdFormat) obj6, (MaxAdViewAdapterListener) obj5, (MaxAdapterResponseParameters) obj4, (Activity) obj3, (NativeAd) obj, (MolocoAdError.AdCreateError) obj2);
            default:
                Handler handler = (Handler) obj7;
                e eVar = (e) obj6;
                String str = (String) obj5;
                String str2 = (String) obj4;
                MolocoUnityLoadCallback molocoUnityLoadCallback = (MolocoUnityLoadCallback) obj3;
                InterstitialAd interstitialAd = (InterstitialAd) obj;
                MolocoAdError.AdCreateError adCreateError = (MolocoAdError.AdCreateError) obj2;
                if (adCreateError != null) {
                    handler.post(new shb(molocoUnityLoadCallback, 13, str, adCreateError));
                    return Unit.a;
                }
                interstitialAd.getClass();
                InterstitialAd interstitialAd2 = (InterstitialAd) eVar.a.a.get(str);
                if (interstitialAd2 == null) {
                    interstitialAd.load(str2, new b(eVar, str, interstitialAd, handler, molocoUnityLoadCallback));
                } else if (interstitialAd2.isLoaded()) {
                    handler.post(new a(molocoUnityLoadCallback, str, 0));
                } else {
                    interstitialAd2.destroy();
                    interstitialAd.load(str2, new b(eVar, str, interstitialAd, handler, molocoUnityLoadCallback));
                }
                return Unit.a;
        }
    }
}
