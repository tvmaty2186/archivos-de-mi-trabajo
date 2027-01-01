package com.cms.ad.sdk.cache;

import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitCacheManager", f = "AdUnitCacheManager.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2}, l = {362, 264, 286}, m = "clearCanNotShowAd$cms_ad_sdk_release", n = {"subSlotId", "$this$withLock_u24default$iv", "$i$f$withLock", "subSlotId", "$this$withLock_u24default$iv", "updatedMap", "cacheAdUnitMap", "$this$forEach$iv", "element$iv", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "list", "$this$filter$iv", "$this$filterTo$iv$iv", "destination$iv$iv", "element$iv$iv", "it", "$i$f$withLock", "$i$a$-withLock$default-AdUnitCacheManager$clearCanNotShowAd$2", "$i$f$forEach", "$i$a$-forEach-AdUnitCacheManager$clearCanNotShowAd$2$1", "$i$f$filter", "$i$f$filterTo", "$i$a$-filter-AdUnitCacheManager$clearCanNotShowAd$2$1$readyAds$1", "subSlotId"}, nl = {363, 367, MBSupportMuteAdType.INTERSTITIAL_VIDEO}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$13", "L$14", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "L$0"}, v = 2)
public final class AdUnitCacheManager$clearCanNotShowAd$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdUnitCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdUnitCacheManager$clearCanNotShowAd$1(AdUnitCacheManager adUnitCacheManager, Continuation<? super AdUnitCacheManager$clearCanNotShowAd$1> continuation) {
        super(continuation);
        this.this$0 = adUnitCacheManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.clearCanNotShowAd$cms_ad_sdk_release(null, this);
    }
}
