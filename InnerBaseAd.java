package com.cms.ad.sdk.inner;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.api.ad.TriggerAction;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.cms.ad.sdk.cache.SubSlotCacheManager;
import com.cms.ad.sdk.core.AdInitLifecycle;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.report.AdRevenuePriceResolver;
import com.cms.ad.sdk.report.ReportManager;
import com.cms.ad.sdk.request.AdLinkInfo;
import com.cms.ad.sdk.request.AdUnitState;
import com.cms.ad.sdk.request.SubSlotState;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.cms.ad.sdk.serviceconfig.SubSlot;
import com.cms.ad.sdk.serviceconfig.UnitConfig;
import com.cms.ad.sdk.strategy.StrategyBaseAd;
import com.cms.ad.sdk.util.NumberExtensionsKt;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.by4;
import defpackage.do3;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ws1;
import defpackage.zg0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0004J\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0016H\u0004J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0016H\u0002J\u001a\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$H\u0002J\u000e\u0010%\u001a\u00020&H\u0086@¢\u0006\u0002\u0010'J\u001e\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010+J\u0016\u0010,\u001a\u00020&2\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0005J\u001e\u0010-\u001a\u00020&2\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010+J\u001e\u0010.\u001a\u00020&2\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010+J\u001e\u0010/\u001a\u00020&2\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010+J\b\u00100\u001a\u00020\u0005H&J\u0018\u00101\u001a\u00020\u000b2\b\b\u0002\u00102\u001a\u00020\u000bH¦@¢\u0006\u0002\u00103J\b\u00104\u001a\u00020\u0018H&J\n\u00105\u001a\u0004\u0018\u00010\u001cH&J\u0015\u00106\u001a\u00020&2\u0006\u00107\u001a\u000208H\u0000¢\u0006\u0002\b9J\u0018\u0010:\u001a\u0004\u0018\u00010\u00052\u0006\u0010*\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010;\u001a\u00020&2\u0006\u0010)\u001a\u00020\u0005J\u000e\u0010<\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020>R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006?"}, d2 = {"Lcom/cms/ad/sdk/inner/InnerBaseAd;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "setTAG", "(Ljava/lang/String;)V", "isShow", "", "()Z", "setShow", "(Z)V", "triggerAction", "Lcom/cms/ad/sdk/api/ad/TriggerAction;", "getTriggerAction", "()Lcom/cms/ad/sdk/api/ad/TriggerAction;", "setTriggerAction", "(Lcom/cms/ad/sdk/api/ad/TriggerAction;)V", "resolveDisplayAdUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "strategyAd", "Lcom/cms/ad/sdk/strategy/StrategyBaseAd;", "resolveDisplayResponseInfo", "Lcom/cms/ad/sdk/api/ResponseInfo;", "responseInfo", "adUnitState", "loadedAdUnitState", "bundleToReadableString", TJAdUnitConstants.String.BUNDLE, "Landroid/os/Bundle;", "maxLength", "", "checkCache", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onAdUnitCallShow", "subSlotId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onAdUnitShowSuccess", "onAdUnitShowFail", "onAdUnitClose", "clearCache", "getLinkedId", "isReadyInner", "isInnerCall", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCmsAdLinkInfo", "getInnerResponseInfo", "updateGamDeliveryCpmFrom", "newConfig", "Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;", "updateGamDeliveryCpmFrom$cms_ad_sdk_release", "getBaseStrategy", "removeAdFromSubDpId", "isActivityValid", "activity", "Landroid/app/Activity;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class InnerBaseAd {

    @NotNull
    private String TAG = "InnerBaseAd";
    private boolean isShow;

    @Nullable
    private TriggerAction triggerAction;

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerBaseAd$clearCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerBaseAd", f = "InnerBaseAd.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5}, l = {145, 146, 147, 148, 149, 150}, m = "clearCache", n = {"subSlotId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "subSlotId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "subSlotId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "subSlotId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "subSlotId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "subSlotId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID}, nl = {146, 147, 148, 149, 150, 151}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 2)
    public static final class C05561 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05561(Continuation<? super C05561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerBaseAd.this.clearCache(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerBaseAd$onAdUnitCallShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerBaseAd", f = "InnerBaseAd.kt", i = {0, 0, 1, 1, 2, 2}, l = {Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 128}, m = "onAdUnitCallShow", n = {"subSlotId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "subSlotId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "subSlotId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID}, nl = {Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 126, 130}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 2)
    public static final class C05571 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05571(Continuation<? super C05571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerBaseAd.this.onAdUnitCallShow(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerBaseAd$removeAdFromSubDpId$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerBaseAd$removeAdFromSubDpId$1", f = "InnerBaseAd.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, nl = {TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173}, s = {}, v = 2)
    public static final class C05581 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $subSlotId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05581(String str, Continuation<? super C05581> continuation) {
            super(2, continuation);
            this.$subSlotId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05581(this.$subSlotId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05581) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                SubSlotCacheManager subSlotCacheManager = SubSlotCacheManager.INSTANCE;
                String str = this.$subSlotId;
                this.label = 1;
                if (subSlotCacheManager.removeAdFromMap(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
            return Unit.a;
        }
    }

    public InnerBaseAd() {
        setTriggerAction(new TriggerAction() { // from class: com.cms.ad.sdk.inner.InnerBaseAd.1
            @Override // com.cms.ad.sdk.api.ad.TriggerAction
            public void action(String action, Object params, AdUnitState adUnitState) {
                action.getClass();
                adUnitState.getClass();
                AdLinkInfo cmsAdLinkInfo = InnerBaseAd.this.getAdLinkInfo();
                AdUnitState adUnitStateResolveDisplayAdUnitState = InnerBaseAd.this.resolveDisplayAdUnitState(cmsAdLinkInfo, adUnitState);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(ReportManager.KEY_SUB_SLOT_ID, cmsAdLinkInfo.getSubSlotId());
                linkedHashMap.put(ReportManager.KEY_SUB_SLOT_LINK_ID, cmsAdLinkInfo.getLinkId());
                linkedHashMap.put("unit_id", adUnitStateResolveDisplayAdUnitState.getAdUnitId());
                linkedHashMap.put(HandleInvocationsFromAdViewer.KEY_ACTION, action);
                linkedHashMap.put("ad_type", String.valueOf(cmsAdLinkInfo.getSubSlotAdType().getValue()));
                int iHashCode = action.hashCode();
                if (iHashCode != -180345401) {
                    if (iHashCode != 1949950608) {
                        if (iHashCode == 1976220260 && action.equals(ReportManager.KEY_ACTION_GET_ECPM) && (params instanceof ResponseInfo)) {
                            Bundle responseExtras = ((ResponseInfo) params).getResponseExtras();
                            responseExtras.getClass();
                        }
                    } else if (action.equals(ReportManager.KEY_ACTION_ON_USER_EARNED_REWARD_LISTENER) && (params instanceof RewardItem)) {
                        RewardItem rewardItem = (RewardItem) params;
                        String strMo484getType = rewardItem.mo484getType();
                        strMo484getType.getClass();
                        linkedHashMap.put("reward_type", strMo484getType);
                        linkedHashMap.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, String.valueOf(rewardItem.getAmount()));
                    }
                } else if (action.equals(ReportManager.KEY_ACTION_ON_PAID_EVENT) && (params instanceof AdValue)) {
                    AdRevenuePriceResolver adRevenuePriceResolver = AdRevenuePriceResolver.INSTANCE;
                    AdValue adValue = (AdValue) params;
                    linkedHashMap.put("precision_type", adRevenuePriceResolver.resolvePrecisionType(String.valueOf(adValue.getPrecisionType()), adUnitStateResolveDisplayAdUnitState));
                    linkedHashMap.put("currency_code", adRevenuePriceResolver.resolveCurrencyCode(adValue.getCurrencyCode(), adUnitStateResolveDisplayAdUnitState));
                    linkedHashMap.put("value_micros", adRevenuePriceResolver.resolveValueMicros(String.valueOf(adValue.getValueMicros()), adUnitStateResolveDisplayAdUnitState));
                }
                AdInitLifecycle.action$default(AdSdkCore.INSTANCE.getAdInitLifecycle(), action, linkedHashMap, null, 4, null);
            }
        });
    }

    private final String bundleToReadableString(Bundle bundle, int maxLength) {
        Set<String> setKeySet = bundle.keySet();
        setKeySet.getClass();
        String strU = CollectionsKt.U(setKeySet, ", ", null, null, new by4(0, bundle), 30);
        if (strU.length() <= maxLength) {
            return strU;
        }
        return strU.substring(0, maxLength) + "...[truncated,total=" + strU.length() + ']';
    }

    public static /* synthetic */ String bundleToReadableString$default(InnerBaseAd innerBaseAd, Bundle bundle, int i2, int i3, Object obj) {
        if (obj != null) {
            zg0.v("Super calls with default arguments not supported in this target, function: bundleToReadableString");
            return null;
        }
        if ((i3 & 2) != 0) {
            i2 = 1024;
        }
        return innerBaseAd.bundleToReadableString(bundle, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence bundleToReadableString$lambda$0(Bundle bundle, String str) {
        String string;
        StringBuilder sbM = do3.m(str, '=');
        Object obj = bundle.get(str);
        if (obj == null || (string = obj.toString()) == null) {
            string = "null";
        }
        sbM.append(string);
        return sbM.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x009a  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b5 A[PHI: r7 r8
      0x00b5: PHI (r7v9 java.lang.String) = (r7v6 java.lang.String), (r7v11 java.lang.String) binds: [B:26:0x00b2, B:15:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x00b5: PHI (r8v8 java.lang.String) = (r8v5 java.lang.String), (r8v10 java.lang.String) binds: [B:26:0x00b2, B:15:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x00cd A[PHI: r7 r8
      0x00cd: PHI (r7v12 java.lang.String) = (r7v9 java.lang.String), (r7v14 java.lang.String) binds: [B:29:0x00ca, B:14:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r8v11 java.lang.String) = (r8v8 java.lang.String), (r8v13 java.lang.String) binds: [B:29:0x00ca, B:14:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00e5 A[PHI: r7 r8
      0x00e5: PHI (r7v15 java.lang.String) = (r7v12 java.lang.String), (r7v19 java.lang.String) binds: [B:32:0x00e2, B:13:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r8v14 java.lang.String) = (r8v11 java.lang.String), (r8v17 java.lang.String) binds: [B:32:0x00e2, B:13:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f8, code lost:
    
        if (checkCache(r0) == r1) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object clearCache(java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.inner.InnerBaseAd.clearCache(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object isReadyInner$default(InnerBaseAd innerBaseAd, boolean z, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            zg0.v("Super calls with default arguments not supported in this target, function: isReadyInner");
            return null;
        }
        if ((i2 & 1) != 0) {
            z = true;
        }
        return innerBaseAd.isReadyInner(z, continuation);
    }

    @Nullable
    public final Object checkCache(@NotNull Continuation<? super Unit> continuation) {
        AdServiceConfig adServiceConfig = AdSdkCore.INSTANCE.getAdServiceConfig();
        if (adServiceConfig == null || !adServiceConfig.getPreloadSwitch()) {
            Object objCheckCache = SubSlotCacheManager.INSTANCE.checkCache(continuation);
            return objCheckCache == m55.getCOROUTINE_SUSPENDED() ? objCheckCache : Unit.a;
        }
        Object objCheckCache2 = SubSlotCacheManager.INSTANCE.checkCache(getAdLinkInfo().getSubSlotId(), continuation);
        return objCheckCache2 == m55.getCOROUTINE_SUSPENDED() ? objCheckCache2 : Unit.a;
    }

    @Nullable
    public final String getBaseStrategy(@NotNull String adUnitId, @NotNull AdLinkInfo adLinkInfo) {
        SubSlot subSlot;
        List<UnitConfig> adUnitList;
        Object next;
        adUnitId.getClass();
        adLinkInfo.getClass();
        SubSlotState subSlotState = adLinkInfo.getSubSlotState();
        if (subSlotState != null && (subSlot = subSlotState.getSubSlot()) != null && (adUnitList = subSlot.getAdUnitList()) != null) {
            Iterator<T> it = adUnitList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.b(((UnitConfig) next).getAdUnitId(), adUnitId));
            UnitConfig unitConfig = (UnitConfig) next;
            if (unitConfig != null) {
                return unitConfig.getStrategy();
            }
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: getCmsAdLinkInfo */
    public abstract AdLinkInfo getAdLinkInfo();

    @Nullable
    public abstract com.cms.ad.sdk.api.ResponseInfo getInnerResponseInfo();

    @NotNull
    public abstract String getLinkedId();

    @NotNull
    public String getTAG() {
        return this.TAG;
    }

    @Nullable
    public TriggerAction getTriggerAction() {
        return this.triggerAction;
    }

    public final boolean isActivityValid(@NotNull Activity activity) {
        activity.getClass();
        return (activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }

    @Nullable
    public abstract Object isReadyInner(boolean z, @NotNull Continuation<? super Boolean> continuation);

    /* JADX INFO: renamed from: isShow, reason: from getter */
    public boolean getIsShow() {
        return this.isShow;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0091, code lost:
    
        if (clearCache(r9, r8, r0) == r1) goto L29;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onAdUnitCallShow(@org.jetbrains.annotations.NotNull java.lang.String r8, @org.jetbrains.annotations.NotNull java.lang.String r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.cms.ad.sdk.inner.InnerBaseAd.C05571
            if (r0 == 0) goto L13
            r0 = r10
            com.cms.ad.sdk.inner.InnerBaseAd$onAdUnitCallShow$1 r0 = (com.cms.ad.sdk.inner.InnerBaseAd.C05571) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.cms.ad.sdk.inner.InnerBaseAd$onAdUnitCallShow$1 r0 = new com.cms.ad.sdk.inner.InnerBaseAd$onAdUnitCallShow$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L57
            if (r2 == r5) goto L4a
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L37
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r7 = r0.L$0
            java.lang.String r7 = (java.lang.String) r7
            kotlin.b.b(r10)
            goto L94
        L37:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            r7 = 0
            return r7
        L3e:
            java.lang.Object r8 = r0.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r0.L$0
            java.lang.String r9 = (java.lang.String) r9
            kotlin.b.b(r10)
            goto L7b
        L4a:
            java.lang.Object r8 = r0.L$1
            r9 = r8
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r0.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.b.b(r10)
            goto L69
        L57:
            kotlin.b.b(r10)
            com.cms.ad.sdk.cache.SubSlotAdStatusManager r10 = com.cms.ad.sdk.cache.SubSlotAdStatusManager.INSTANCE
            r0.L$0 = r8
            r0.L$1 = r9
            r0.label = r5
            java.lang.Object r10 = r10.removeSubSlotIdStatus(r8, r0)
            if (r10 != r1) goto L69
            goto L93
        L69:
            com.cms.ad.sdk.cache.SubSlotAdStatusManager r10 = com.cms.ad.sdk.cache.SubSlotAdStatusManager.INSTANCE
            r0.L$0 = r8
            r0.L$1 = r9
            r0.label = r4
            java.lang.Object r10 = r10.updateSubSlotIdShow(r8, r0)
            if (r10 != r1) goto L78
            goto L93
        L78:
            r6 = r9
            r9 = r8
            r8 = r6
        L7b:
            boolean r10 = r7 instanceof com.cms.ad.sdk.inner.InnerNative
            if (r10 == 0) goto L97
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r10
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r10
            r0.label = r3
            java.lang.Object r7 = r7.clearCache(r9, r8, r0)
            if (r7 != r1) goto L94
        L93:
            return r1
        L94:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L97:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.inner.InnerBaseAd.onAdUnitCallShow(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public final Object onAdUnitClose(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation) {
        Object objClearCache = clearCache(str, str2, continuation);
        return objClearCache == m55.getCOROUTINE_SUSPENDED() ? objClearCache : Unit.a;
    }

    @Nullable
    public final Object onAdUnitShowFail(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation) {
        Object objRemoveSubSlotIdStatus = SubSlotAdStatusManager.INSTANCE.removeSubSlotIdStatus(str, continuation);
        return objRemoveSubSlotIdStatus == m55.getCOROUTINE_SUSPENDED() ? objRemoveSubSlotIdStatus : Unit.a;
    }

    public final void onAdUnitShowSuccess(@NotNull String subSlotId, @NotNull String adUnitId) {
        subSlotId.getClass();
        adUnitId.getClass();
        Logger.Companion companion = Logger.INSTANCE;
        String tag = getTAG();
        if (AdSdkCoreKt.getDebugLog()) {
            String strH = jl5.h("CmsAdSdk_", tag);
            StringBuilder sb = new StringBuilder(" thread: ");
            sb.append(Thread.currentThread().getName());
            sb.append(' ');
            sb.append("onAdUnitShowSuccess subSlotId=" + subSlotId + " adUnitId=" + adUnitId);
            Log.i(strH, sb.toString());
        }
    }

    public final void removeAdFromSubDpId(@NotNull String subSlotId) {
        subSlotId.getClass();
        ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new C05581(subSlotId, null), 3);
    }

    @Nullable
    public final AdUnitState resolveDisplayAdUnitState(@NotNull AdLinkInfo adLinkInfo, @Nullable StrategyBaseAd strategyAd) {
        AdUnitState adUnitState;
        adLinkInfo.getClass();
        if (strategyAd == null || (adUnitState = strategyAd.getAdUnitState()) == null) {
            return null;
        }
        return resolveDisplayAdUnitState(adLinkInfo, adUnitState);
    }

    @Nullable
    public final com.cms.ad.sdk.api.ResponseInfo resolveDisplayResponseInfo(@Nullable com.cms.ad.sdk.api.ResponseInfo responseInfo, @Nullable AdUnitState adUnitState) {
        UnitConfig unitConfig;
        if (adUnitState != null && (unitConfig = adUnitState.getUnitConfig()) != null && unitConfig.isGamDirect()) {
            double dResolveReportPrice = AdRevenuePriceResolver.INSTANCE.resolveReportPrice(0.0d, adUnitState);
            if (responseInfo != null) {
                responseInfo.overrideEcpm$cms_ad_sdk_release(NumberExtensionsKt.toPlainString(dResolveReportPrice));
            }
        }
        return responseInfo;
    }

    public void setShow(boolean z) {
        this.isShow = z;
    }

    public void setTAG(@NotNull String str) {
        str.getClass();
        this.TAG = str;
    }

    public void setTriggerAction(@Nullable TriggerAction triggerAction) {
        this.triggerAction = triggerAction;
    }

    public final void updateGamDeliveryCpmFrom$cms_ad_sdk_release(@NotNull AdServiceConfig newConfig) {
        newConfig.getClass();
        SubSlotState subSlotState = getAdLinkInfo().getSubSlotState();
        if (subSlotState != null) {
            subSlotState.updateGamDeliveryCpmFrom$cms_ad_sdk_release(newConfig);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdUnitState resolveDisplayAdUnitState(AdLinkInfo adLinkInfo, AdUnitState loadedAdUnitState) {
        AdUnitState adUnitState;
        SubSlotState subSlotState = adLinkInfo.getSubSlotState();
        return (subSlotState == null || (adUnitState = subSlotState.getAdUnitState(loadedAdUnitState.getAdUnitId())) == null) ? loadedAdUnitState : adUnitState;
    }
}
