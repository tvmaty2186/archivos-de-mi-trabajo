package com.cms.ad.sdk.api.interstitial;

import android.app.Activity;
import com.cms.ad.sdk.api.CmsAd;
import defpackage.zg0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.b;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\tH¦@¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/cms/ad/sdk/api/interstitial/InterstitialAd;", "Lcom/cms/ad/sdk/api/CmsAd;", "show", "", "activity", "Landroid/app/Activity;", "bookId", "", "mapForPoint", "", "(Landroid/app/Activity;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setInterstitialAdCallback", "interstitialAdCallback", "Lcom/cms/ad/sdk/api/interstitial/InterstitialAdCallback;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface InterstitialAd extends CmsAd {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static double getComparablePrice(@NotNull InterstitialAd interstitialAd) {
            return InterstitialAd.super.getComparablePrice();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object show$default(InterstitialAd interstitialAd, Activity activity, String str, Map map, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            zg0.v("Super calls with default arguments not supported in this target, function: show");
            return null;
        }
        if ((i2 & 4) != 0) {
            map = b.d();
        }
        return interstitialAd.show(activity, str, map, continuation);
    }

    void setInterstitialAdCallback(@NotNull InterstitialAdCallback interstitialAdCallback);

    @Nullable
    Object show(@NotNull Activity activity, @Nullable String str, @NotNull Map<String, String> map, @NotNull Continuation<? super Unit> continuation);
}
