package com.cms.ad.sdk.cache;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.cms.ad.sdk.api.CmsAd;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.core.AdInitLifecycle;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.report.ReportManager;
import com.cms.ad.sdk.request.AdLinkInfo;
import com.cms.ad.sdk.request.AdUnitState;
import com.cms.ad.sdk.request.SubSlotState;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.cms.ad.sdk.serviceconfig.SubSlot;
import com.cms.ad.sdk.serviceconfig.UnitConfig;
import com.cms.ad.sdk.strategy.StrategyBaseAd;
import com.cms.ad.sdk.strategy.metas2s.MetaS2sBaseAd;
import com.mbridge.msdk.foundation.entity.b;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.m55;
import defpackage.rv;
import defpackage.t76;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001FB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0086@¢\u0006\u0002\u0010\u001aJ\"\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u001fJ*\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u000fH\u0080@¢\u0006\u0004\b!\u0010\"J \u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\u000bH\u0082@¢\u0006\u0002\u0010&J$\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\u001fJ4\u0010)\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\n2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tH\u0002J\u0018\u0010,\u001a\u00020-2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020-H\u0002J\u0012\u0010/\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J2\u00100\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\n2\b\u00101\u001a\u0004\u0018\u00010\u00052\u0006\u0010 \u001a\u00020\u000fH\u0002J \u00102\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\nH\u0002J\u001e\u00103\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u00104J \u0010\u001b\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u00104J\u0016\u00103\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u00105J\u000e\u00106\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u00107J\u0018\u00108\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u0005H\u0080@¢\u0006\u0004\b9\u00105J,\u0010:\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0082@¢\u0006\u0002\u0010\u001aJ\u0016\u0010;\u001a\u00020\u00162\u0006\u0010<\u001a\u00020=H\u0086@¢\u0006\u0002\u0010>J*\u0010?\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0018\u00010@2\u0006\u0010\u0017\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u00105J \u0010?\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u00104J\u0016\u0010A\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u00105J\u0016\u0010B\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u00105J\u001e\u0010C\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u00104J\u0018\u0010D\u001a\u00020\u00162\b\b\u0002\u0010E\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u00105R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R,\u0010\b\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012¨\u0006G"}, d2 = {"Lcom/cms/ad/sdk/cache/AdUnitCacheManager;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "adCacheMap", "", "", "Lcom/cms/ad/sdk/api/CmsAd;", "mutexCache", "Lkotlinx/coroutines/sync/Mutex;", "isFastAdUnitLoad", "", "()Z", "setFastAdUnitLoad", "(Z)V", "isFastAdUnitShow", "setFastAdUnitShow", "addAdToCache", "", "subDisplayPointId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, b.JSON_KEY_ADS, "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAdUnit", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "bookId", "(Lcom/cms/ad/sdk/request/AdLinkInfo;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consumeFast", "getAdUnit$cms_ad_sdk_release", "(Lcom/cms/ad/sdk/request/AdLinkInfo;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "notifyMetaS2sAuctionResult", "subSlotId", "selected", "(Ljava/lang/String;Lcom/cms/ad/sdk/api/CmsAd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getReadyCandidates", "Lcom/cms/ad/sdk/cache/AdUnitCacheManager$ReadyAdCandidate;", "selectFromMultiple", "candidates", "reportMap", "resolvePriceUnitConfig", "Lcom/cms/ad/sdk/serviceconfig/UnitConfig;", "cachedUnitConfig", "getFastAdUnitId", "getUnitByFast", "fastAdUnitId", "getUnitByWeight", "checkInAdUnitCache", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAllCanNotShowAd", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearCanNotShowAd", "clearCanNotShowAd$cms_ad_sdk_release", "putAdToMap", "updateGamDeliveryCpmFrom", "newConfig", "Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;", "(Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAdFromMap", "", "removeShareAdFromMap", "removeAdFromMap", "removeAdFromMapUnit", "showAdCacheMap", "methodName", "ReadyAdCandidate", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdUnitCacheManager {
    private static boolean isFastAdUnitLoad;
    private static boolean isFastAdUnitShow;

    @NotNull
    public static final AdUnitCacheManager INSTANCE = new AdUnitCacheManager();

    @NotNull
    private static final String TAG = "AdUnitCacheManager";

    @NotNull
    private static final Map<String, Map<String, List<CmsAd>>> adCacheMap = new LinkedHashMap();

    @NotNull
    private static final Mutex mutexCache = rv.a();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/cms/ad/sdk/cache/AdUnitCacheManager$ReadyAdCandidate;", "", "unitConfig", "Lcom/cms/ad/sdk/serviceconfig/UnitConfig;", "ad", "Lcom/cms/ad/sdk/api/CmsAd;", "<init>", "(Lcom/cms/ad/sdk/serviceconfig/UnitConfig;Lcom/cms/ad/sdk/api/CmsAd;)V", "getUnitConfig", "()Lcom/cms/ad/sdk/serviceconfig/UnitConfig;", "getAd", "()Lcom/cms/ad/sdk/api/CmsAd;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReadyAdCandidate {

        @NotNull
        private final CmsAd ad;

        @NotNull
        private final UnitConfig unitConfig;

        public ReadyAdCandidate(@NotNull UnitConfig unitConfig, @NotNull CmsAd cmsAd) {
            unitConfig.getClass();
            cmsAd.getClass();
            this.unitConfig = unitConfig;
            this.ad = cmsAd;
        }

        public static /* synthetic */ ReadyAdCandidate copy$default(ReadyAdCandidate readyAdCandidate, UnitConfig unitConfig, CmsAd cmsAd, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                unitConfig = readyAdCandidate.unitConfig;
            }
            if ((i2 & 2) != 0) {
                cmsAd = readyAdCandidate.ad;
            }
            return readyAdCandidate.copy(unitConfig, cmsAd);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UnitConfig getUnitConfig() {
            return this.unitConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CmsAd getAd() {
            return this.ad;
        }

        @NotNull
        public final ReadyAdCandidate copy(@NotNull UnitConfig unitConfig, @NotNull CmsAd ad) {
            unitConfig.getClass();
            ad.getClass();
            return new ReadyAdCandidate(unitConfig, ad);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReadyAdCandidate)) {
                return false;
            }
            ReadyAdCandidate readyAdCandidate = (ReadyAdCandidate) other;
            return Intrinsics.b(this.unitConfig, readyAdCandidate.unitConfig) && Intrinsics.b(this.ad, readyAdCandidate.ad);
        }

        @NotNull
        public final CmsAd getAd() {
            return this.ad;
        }

        @NotNull
        public final UnitConfig getUnitConfig() {
            return this.unitConfig;
        }

        public int hashCode() {
            return this.ad.hashCode() + (this.unitConfig.hashCode() * 31);
        }

        @NotNull
        public String toString() {
            return "ReadyAdCandidate(unitConfig=" + this.unitConfig + ", ad=" + this.ad + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GamPackageCandidateGroup.values().length];
            try {
                iArr[GamPackageCandidateGroup.MATCHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GamPackageCandidateGroup.FALLBACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GamPackageCandidateGroup.UNMATCHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitCacheManager$checkInAdUnitCache$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitCacheManager", f = "AdUnitCacheManager.kt", i = {0, 0}, l = {241}, m = "checkInAdUnitCache", n = {"subDisplayPointId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID}, nl = {-1}, s = {"L$0", "L$1"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitCacheManager.this.checkInAdUnitCache(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitCacheManager$checkInAdUnitCache$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitCacheManager", f = "AdUnitCacheManager.kt", i = {0}, l = {249}, m = "checkInAdUnitCache", n = {"subDisplayPointId"}, nl = {249}, s = {"L$0"}, v = 2)
    public static final class AnonymousClass2 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitCacheManager.this.checkInAdUnitCache(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitCacheManager$clearAllCanNotShowAd$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitCacheManager", f = "AdUnitCacheManager.kt", i = {0, 0, 0, 0, 0}, l = {254}, m = "clearAllCanNotShowAd", n = {"$this$forEach$iv", "element$iv", "subDisplayPoint", "$i$f$forEach", "$i$a$-forEach-AdUnitCacheManager$clearAllCanNotShowAd$2"}, nl = {255}, s = {"L$0", "L$2", "L$3", "I$0", "I$1"}, v = 2)
    public static final class C04951 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C04951(Continuation<? super C04951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitCacheManager.this.clearAllCanNotShowAd(this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitCacheManager$getAdFromMap$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitCacheManager", f = "AdUnitCacheManager.kt", i = {0, 0, 0}, l = {362}, m = "getAdFromMap", n = {"subDisplayPointId", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {363}, s = {"L$0", "L$1", "I$0"}, v = 2)
    public static final class C04961 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04961(Continuation<? super C04961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitCacheManager.this.getAdFromMap(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitCacheManager$getAdFromMap$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitCacheManager", f = "AdUnitCacheManager.kt", i = {0, 0, 0, 0}, l = {362}, m = "getAdFromMap", n = {"subDisplayPointId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {363}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
    public static final class AnonymousClass3 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitCacheManager.this.getAdFromMap(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitCacheManager$getAdUnit$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitCacheManager", f = "AdUnitCacheManager.kt", i = {0, 0, 0, 0}, l = {55}, m = "getAdUnit$cms_ad_sdk_release", n = {"adLinkInfo", "bookId", "reportMap", "consumeFast"}, nl = {56}, s = {"L$0", "L$1", "L$2", "Z$0"}, v = 2)
    public static final class C04972 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C04972(Continuation<? super C04972> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitCacheManager.this.getAdUnit$cms_ad_sdk_release(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitCacheManager$getReadyCandidates$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitCacheManager", f = "AdUnitCacheManager.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {97, 106}, m = "getReadyCandidates", n = {"adLinkInfo", "bookId", "subSlot", "adLinkInfo", "bookId", "subSlot", "cachedAds", "bookPackageContext", "matchedGamCandidates", "unmatchedGamCandidates", "fallbackGamCandidates", "aggregationCandidates", "$this$forEach$iv", "element$iv", "unitConfig", "$this$firstOrNull$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-AdUnitCacheManager$getReadyCandidates$2", "$i$f$firstOrNull", "$i$a$-firstOrNull-AdUnitCacheManager$getReadyCandidates$2$readyAd$1"}, nl = {97, 358}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$11", "L$12", "L$13", "L$15", "L$16", "I$0", "I$1", "I$2", "I$3"}, v = 2)
    public static final class C04981 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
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

        public C04981(Continuation<? super C04981> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitCacheManager.this.getReadyCandidates(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitCacheManager$notifyMetaS2sAuctionResult$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitCacheManager", f = "AdUnitCacheManager.kt", i = {0, 0, 0}, l = {83}, m = "notifyMetaS2sAuctionResult", n = {"subSlotId", "selected", "clearingPrice"}, nl = {84}, s = {"L$0", "L$1", "D$0"}, v = 2)
    public static final class C04991 extends ContinuationImpl {
        double D$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04991(Continuation<? super C04991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitCacheManager.this.notifyMetaS2sAuctionResult(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitCacheManager$putAdToMap$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitCacheManager", f = "AdUnitCacheManager.kt", i = {0, 0, 0, 0, 0}, l = {362}, m = "putAdToMap", n = {"subDisplayPointId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, b.JSON_KEY_ADS, "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {363}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
    public static final class C05001 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C05001(Continuation<? super C05001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitCacheManager.this.putAdToMap(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitCacheManager$removeAdFromMap$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitCacheManager", f = "AdUnitCacheManager.kt", i = {0, 0, 0, 1}, l = {362, 340}, m = "removeAdFromMap", n = {"subSlotId", "$this$withLock_u24default$iv", "$i$f$withLock", "subSlotId"}, nl = {363, 341}, s = {"L$0", "L$1", "I$0", "L$0"}, v = 2)
    public static final class C05011 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05011(Continuation<? super C05011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitCacheManager.this.removeAdFromMap(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitCacheManager$removeAdFromMapUnit$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitCacheManager", f = "AdUnitCacheManager.kt", i = {0, 0, 0, 0, 1, 1}, l = {362, 347}, m = "removeAdFromMapUnit", n = {"subSlotId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "$this$withLock_u24default$iv", "$i$f$withLock", "subSlotId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID}, nl = {363, 348}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1"}, v = 2)
    public static final class C05021 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C05021(Continuation<? super C05021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitCacheManager.this.removeAdFromMapUnit(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitCacheManager$removeShareAdFromMap$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitCacheManager", f = "AdUnitCacheManager.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3}, l = {362, 327, 328, 333}, m = "removeShareAdFromMap", n = {HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "$this$withLock_u24default$iv", "$i$f$withLock", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-AdUnitCacheManager$removeShareAdFromMap$2", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-AdUnitCacheManager$removeShareAdFromMap$2", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID}, nl = {363, 328, 365, 334}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1", "L$0"}, v = 2)
    public static final class C05031 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05031(Continuation<? super C05031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitCacheManager.this.removeShareAdFromMap(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitCacheManager$showAdCacheMap$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitCacheManager", f = "AdUnitCacheManager.kt", i = {0, 0, 0}, l = {362}, m = "showAdCacheMap", n = {"methodName", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {363}, s = {"L$0", "L$1", "I$0"}, v = 2)
    public static final class C05041 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05041(Continuation<? super C05041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitCacheManager.this.showAdCacheMap(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitCacheManager$updateGamDeliveryCpmFrom$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitCacheManager", f = "AdUnitCacheManager.kt", i = {0, 0, 0}, l = {362}, m = "updateGamDeliveryCpmFrom", n = {"newConfig", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {363}, s = {"L$0", "L$1", "I$0"}, v = 2)
    public static final class C05051 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05051(Continuation<? super C05051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitCacheManager.this.updateGamDeliveryCpmFrom(null, this);
        }
    }

    private AdUnitCacheManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getAdFromMap(String str, Continuation<? super Map<String, ? extends List<? extends CmsAd>>> continuation) {
        C04961 c04961;
        Mutex mutex;
        LinkedHashMap linkedHashMap;
        if (continuation instanceof C04961) {
            c04961 = (C04961) continuation;
            int i2 = c04961.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04961.label = i2 - Integer.MIN_VALUE;
            } else {
                c04961 = new C04961(continuation);
            }
        } else {
            c04961 = new C04961(continuation);
        }
        Object obj = c04961.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c04961.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            mutex = mutexCache;
            c04961.L$0 = str;
            c04961.L$1 = mutex;
            c04961.I$0 = 0;
            c04961.label = 1;
            if (mutex.a(c04961) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex2 = (Mutex) c04961.L$1;
            String str2 = (String) c04961.L$0;
            kotlin.b.b(obj);
            mutex = mutex2;
            str = str2;
        }
        try {
            Map<String, List<CmsAd>> map = adCacheMap.get(str);
            if (map != null) {
                linkedHashMap = new LinkedHashMap(t76.b(map.size()));
                for (Object obj2 : map.entrySet()) {
                    linkedHashMap.put(((Map.Entry) obj2).getKey(), CollectionsKt.q0((Iterable) ((Map.Entry) obj2).getValue()));
                }
            } else {
                linkedHashMap = null;
            }
            mutex.b(null);
            return linkedHashMap;
        } catch (Throwable th) {
            mutex.b(null);
            throw th;
        }
    }

    public static /* synthetic */ Object getAdUnit$default(AdUnitCacheManager adUnitCacheManager, AdLinkInfo adLinkInfo, String str, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = "";
        }
        return adUnitCacheManager.getAdUnit(adLinkInfo, str, (Continuation<? super CmsAd>) continuation);
    }

    private final String getFastAdUnitId(AdLinkInfo adLinkInfo) {
        List<AdUnitState> adUnitList;
        Object next;
        UnitConfig unitConfig;
        SubSlotState subSlotState = adLinkInfo.getSubSlotState();
        if (subSlotState != null && (adUnitList = subSlotState.getAdUnitList()) != null) {
            Iterator<T> it = adUnitList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((AdUnitState) next).getUnitConfig().getIsAdLoadFastAdUnit());
            AdUnitState adUnitState = (AdUnitState) next;
            if (adUnitState != null && (unitConfig = adUnitState.getUnitConfig()) != null) {
                return unitConfig.getAdUnitId();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x0168  */
    /* JADX WARN: Code duplicated, block: B:39:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:42:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:43:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x01c8 -> B:40:0x01dc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0201 -> B:45:0x0215). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object getReadyCandidates(com.cms.ad.sdk.request.AdLinkInfo r24, java.lang.String r25, kotlin.coroutines.Continuation<? super java.util.List<com.cms.ad.sdk.cache.AdUnitCacheManager.ReadyAdCandidate>> r26) {
        /*
            Method dump skipped, instruction units count: 658
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.cache.AdUnitCacheManager.getReadyCandidates(com.cms.ad.sdk.request.AdLinkInfo, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final CmsAd getUnitByFast(AdLinkInfo adLinkInfo, List<ReadyAdCandidate> candidates, String fastAdUnitId, boolean consumeFast) {
        CmsAd ad;
        Object next;
        if (!AdSdkCoreKt.isStartCold() || fastAdUnitId == null || isFastAdUnitShow) {
            ad = null;
        } else {
            Iterator<T> it = candidates.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.b(((ReadyAdCandidate) next).getUnitConfig().getAdUnitId(), fastAdUnitId));
            ReadyAdCandidate readyAdCandidate = (ReadyAdCandidate) next;
            ad = readyAdCandidate != null ? readyAdCandidate.getAd() : null;
            if (ad != null && consumeFast) {
                isFastAdUnitShow = true;
            }
        }
        Logger.Companion companion = Logger.INSTANCE;
        String str = TAG;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH = jl5.h("CmsAdSdk_", str);
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "getUnitByFast subSlotId=", sb);
            sbK.append(adLinkInfo.getSubSlotId());
            sbK.append(" unitId=");
            sbK.append(ad != null ? ad.getAdUnitId() : null);
            sbK.append(" ecpm=");
            sbK.append(ad != null ? Double.valueOf(ad.getEcpm()) : null);
            sbK.append(" ad=");
            sbK.append(ad);
            sb.append(sbK.toString());
            Log.i(strH, sb.toString());
        }
        return ad;
    }

    private final CmsAd getUnitByWeight(AdLinkInfo adLinkInfo, List<ReadyAdCandidate> candidates) {
        Object next;
        Iterator<T> it = candidates.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int weight = ((ReadyAdCandidate) next).getUnitConfig().getWeight();
                do {
                    Object next2 = it.next();
                    int weight2 = ((ReadyAdCandidate) next2).getUnitConfig().getWeight();
                    if (weight > weight2) {
                        next = next2;
                        weight = weight2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        ReadyAdCandidate readyAdCandidate = (ReadyAdCandidate) next;
        CmsAd ad = readyAdCandidate != null ? readyAdCandidate.getAd() : null;
        Logger.Companion companion = Logger.INSTANCE;
        String str = TAG;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH = jl5.h("CmsAdSdk_", str);
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "getUnitByWeight subSlotId=", sb);
            sbK.append(adLinkInfo.getSubSlotId());
            sbK.append(" unitId=");
            sbK.append(ad != null ? ad.getAdUnitId() : null);
            sbK.append(" ecpm=");
            sbK.append(ad != null ? Double.valueOf(ad.getEcpm()) : null);
            sb.append(sbK.toString());
            Log.i(strH, sb.toString());
        }
        return ad;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object notifyMetaS2sAuctionResult(String str, CmsAd cmsAd, Continuation<? super Unit> continuation) {
        C04991 c04991;
        double d;
        Collection collectionValues;
        if (continuation instanceof C04991) {
            c04991 = (C04991) continuation;
            int i2 = c04991.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04991.label = i2 - Integer.MIN_VALUE;
            } else {
                c04991 = new C04991(continuation);
            }
        } else {
            c04991 = new C04991(continuation);
        }
        Object adFromMap = c04991.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c04991.label;
        if (i3 == 0) {
            kotlin.b.b(adFromMap);
            if (cmsAd == null) {
                return Unit.a;
            }
            double comparablePrice = cmsAd.getComparablePrice() * 1000.0d;
            c04991.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c04991.L$1 = cmsAd;
            c04991.D$0 = comparablePrice;
            c04991.label = 1;
            adFromMap = getAdFromMap(str, c04991);
            if (adFromMap == coroutine_suspended) {
                return coroutine_suspended;
            }
            d = comparablePrice;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d = c04991.D$0;
            cmsAd = (CmsAd) c04991.L$1;
            kotlin.b.b(adFromMap);
        }
        Map map = (Map) adFromMap;
        if (map != null && (collectionValues = map.values()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                Object objFirstOrNull = CollectionsKt.firstOrNull((List) it.next());
                MetaS2sBaseAd metaS2sBaseAd = objFirstOrNull instanceof MetaS2sBaseAd ? (MetaS2sBaseAd) objFirstOrNull : null;
                if (metaS2sBaseAd != null) {
                    arrayList.add(metaS2sBaseAd);
                }
            }
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                MetaS2sBaseAd metaS2sBaseAd2 = (MetaS2sBaseAd) obj;
                metaS2sBaseAd2.onAuctionResult(metaS2sBaseAd2 == cmsAd, d);
            }
        }
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object putAdToMap(String str, String str2, List<? extends CmsAd> list, Continuation<? super Unit> continuation) {
        C05001 c05001;
        Mutex mutex;
        if (continuation instanceof C05001) {
            c05001 = (C05001) continuation;
            int i2 = c05001.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05001.label = i2 - Integer.MIN_VALUE;
            } else {
                c05001 = new C05001(continuation);
            }
        } else {
            c05001 = new C05001(continuation);
        }
        Object obj = c05001.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05001.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            mutex = mutexCache;
            c05001.L$0 = str;
            c05001.L$1 = str2;
            c05001.L$2 = list;
            c05001.L$3 = mutex;
            c05001.I$0 = 0;
            c05001.label = 1;
            if (mutex.a(c05001) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex2 = (Mutex) c05001.L$3;
            list = (List) c05001.L$2;
            str2 = (String) c05001.L$1;
            String str3 = (String) c05001.L$0;
            kotlin.b.b(obj);
            mutex = mutex2;
            str = str3;
        }
        try {
            Map<String, Map<String, List<CmsAd>>> map = adCacheMap;
            Map linkedHashMap = map.get(str);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                map.put(str, (Map<String, List<CmsAd>>) linkedHashMap);
            }
            linkedHashMap.put(str2, list);
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            mutex.b(null);
        }
    }

    private final UnitConfig resolvePriceUnitConfig(AdLinkInfo adLinkInfo, UnitConfig cachedUnitConfig) {
        UnitConfig unitConfigResolveCurrentGamUnitConfig$cms_ad_sdk_release;
        AdServiceConfig adServiceConfig = AdSdkCore.INSTANCE.getAdServiceConfig();
        return (adServiceConfig == null || (unitConfigResolveCurrentGamUnitConfig$cms_ad_sdk_release = adServiceConfig.resolveCurrentGamUnitConfig$cms_ad_sdk_release(adLinkInfo.getSubSlotId(), cachedUnitConfig)) == null) ? cachedUnitConfig : unitConfigResolveCurrentGamUnitConfig$cms_ad_sdk_release;
    }

    private final CmsAd selectFromMultiple(AdLinkInfo adLinkInfo, List<ReadyAdCandidate> candidates, Map<String, String> reportMap) {
        if (!adLinkInfo.comparePriceOpen()) {
            reportMap.put(NotificationCompat.CATEGORY_MESSAGE, "getAdUnit 比价关闭，使用权重获取展示广告");
            return getUnitByWeight(adLinkInfo, candidates);
        }
        List<ReadyAdCandidate> list = candidates;
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator<T> it = list.iterator();
        int i2 = 0;
        while (true) {
            StrategyBaseAd strategyBaseAd = null;
            if (!it.hasNext()) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    AdPriceSnapshot adPriceSnapshot = (AdPriceSnapshot) obj;
                    ReadyAdCandidate readyAdCandidate = candidates.get(adPriceSnapshot.getIndex());
                    UnitConfig unitConfigResolvePriceUnitConfig = INSTANCE.resolvePriceUnitConfig(adLinkInfo, readyAdCandidate.getUnitConfig());
                    Logger.Companion companion = Logger.INSTANCE;
                    String str = TAG;
                    if (AdSdkCoreKt.getDebugLog()) {
                        String strH = jl5.h("CmsAdSdk_", str);
                        StringBuilder sb = new StringBuilder(" thread: ");
                        StringBuilder sbK = yz0.k(' ', "getUnitByEcpm subSlotId=", sb);
                        sbK.append(adLinkInfo.getSubSlotId());
                        sbK.append(" unitId=");
                        sbK.append(readyAdCandidate.getUnitConfig().getAdUnitId());
                        sbK.append(" ecpm=");
                        sbK.append(readyAdCandidate.getAd().getEcpm());
                        sbK.append(" deliveryCpm=");
                        sbK.append(unitConfigResolvePriceUnitConfig.getRuntimeDeliveryCpm());
                        sbK.append(" price=");
                        sbK.append(adPriceSnapshot.getBasePrice());
                        sbK.append(" bidPrice=");
                        sbK.append(adPriceSnapshot.getBidPrice());
                        sb.append(sbK.toString());
                        Log.i(strH, sb.toString());
                    }
                    strategyBaseAd = strategyBaseAd;
                }
                StrategyBaseAd strategyBaseAd2 = strategyBaseAd;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size2) {
                            break;
                        }
                        Object obj2 = arrayList.get(i4);
                        i4++;
                        if (((AdPriceSnapshot) obj2).getBasePrice() > 0.0d) {
                            reportMap.put(NotificationCompat.CATEGORY_MESSAGE, "getAdUnit 比价开启，使用系数处理后的价格获取展示广告");
                            Integer numSelectIndex = AdPriceSelectionPolicy.INSTANCE.selectIndex(arrayList);
                            return numSelectIndex != null ? candidates.get(numSelectIndex.intValue()).getAd() : strategyBaseAd2;
                        }
                    }
                }
                reportMap.put(NotificationCompat.CATEGORY_MESSAGE, "getAdUnit 比价开启但价格均为0，使用权重获取展示广告");
                return getUnitByWeight(adLinkInfo, candidates);
            }
            Object next = it.next();
            int i5 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            ReadyAdCandidate readyAdCandidate2 = (ReadyAdCandidate) next;
            double dResolveComparePrice = INSTANCE.resolvePriceUnitConfig(adLinkInfo, readyAdCandidate2.getUnitConfig()).resolveComparePrice(readyAdCandidate2.getUnitConfig().isGamDirect() ? 0.0d : readyAdCandidate2.getAd().getComparablePrice());
            Double comparePriceCoefficient = readyAdCandidate2.getUnitConfig().getComparePriceCoefficient();
            double dDoubleValue = (comparePriceCoefficient != null ? comparePriceCoefficient.doubleValue() : 1.0d) * dResolveComparePrice;
            boolean z = readyAdCandidate2.getAd() instanceof StrategyBaseAd;
            CmsAd ad = readyAdCandidate2.getAd();
            strategyBaseAd = ad instanceof StrategyBaseAd ? (StrategyBaseAd) ad : null;
            arrayList.add(new AdPriceSnapshot(i2, dResolveComparePrice, dDoubleValue, z, strategyBaseAd != null ? strategyBaseAd.getCreatedTime() : Long.MAX_VALUE));
            i2 = i5;
        }
    }

    public static /* synthetic */ Object showAdCacheMap$default(AdUnitCacheManager adUnitCacheManager, String str, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        return adUnitCacheManager.showAdCacheMap(str, continuation);
    }

    @Nullable
    public final Object addAdToCache(@NotNull String str, @NotNull String str2, @NotNull List<? extends CmsAd> list, @NotNull Continuation<? super Unit> continuation) {
        Object objPutAdToMap = putAdToMap(str, str2, list, continuation);
        return objPutAdToMap == m55.getCOROUTINE_SUSPENDED() ? objPutAdToMap : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object checkInAdUnitCache(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        AnonymousClass2 anonymousClass2;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            int i2 = anonymousClass2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        } else {
            anonymousClass2 = new AnonymousClass2(continuation);
        }
        Object adFromMap = anonymousClass2.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass2.label;
        if (i3 == 0) {
            kotlin.b.b(adFromMap);
            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass2.label = 1;
            adFromMap = getAdFromMap(str, anonymousClass2);
            if (adFromMap == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(adFromMap);
        }
        Map map = (Map) adFromMap;
        return Boxing.boxBoolean(!(map == null || map.isEmpty()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object clearAllCanNotShowAd(@NotNull Continuation<? super Unit> continuation) {
        C04951 c04951;
        List<SubSlot> subSlots;
        Iterable iterable;
        Iterator it;
        int i2;
        if (continuation instanceof C04951) {
            c04951 = (C04951) continuation;
            int i3 = c04951.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c04951.label = i3 - Integer.MIN_VALUE;
            } else {
                c04951 = new C04951(continuation);
            }
        } else {
            c04951 = new C04951(continuation);
        }
        Object obj = c04951.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = c04951.label;
        if (i4 == 0) {
            kotlin.b.b(obj);
            AdServiceConfig adServiceConfig = AdSdkCore.INSTANCE.getAdServiceConfig();
            if (adServiceConfig != null && (subSlots = adServiceConfig.getSubSlots()) != null) {
                List<SubSlot> list = subSlots;
                iterable = list;
                it = list.iterator();
                i2 = 0;
            }
            return Unit.a;
        }
        if (i4 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i2 = c04951.I$0;
        it = (Iterator) c04951.L$1;
        iterable = (Iterable) c04951.L$0;
        kotlin.b.b(obj);
        while (it.hasNext()) {
            Object next = it.next();
            SubSlot subSlot = (SubSlot) next;
            AdUnitCacheManager adUnitCacheManager = INSTANCE;
            String subSlotId = subSlot.getSubSlotId();
            c04951.L$0 = SpillingKt.nullOutSpilledVariable(iterable);
            c04951.L$1 = it;
            c04951.L$2 = SpillingKt.nullOutSpilledVariable(next);
            c04951.L$3 = SpillingKt.nullOutSpilledVariable(subSlot);
            c04951.I$0 = i2;
            c04951.I$1 = 0;
            c04951.label = 1;
            if (adUnitCacheManager.clearCanNotShowAd$cms_ad_sdk_release(subSlotId, c04951) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x014a A[Catch: all -> 0x01d1, TRY_LEAVE, TryCatch #0 {all -> 0x01d1, blocks: (B:35:0x0144, B:37:0x014a), top: B:71:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:42:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:45:0x01c0 A[Catch: all -> 0x00b4, TryCatch #1 {all -> 0x00b4, blocks: (B:17:0x0095, B:43:0x01b8, B:45:0x01c0, B:39:0x015b, B:49:0x01d6, B:51:0x01e4, B:52:0x01e9, B:54:0x0212, B:55:0x0258), top: B:73:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x012e -> B:71:0x0144). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x01ad -> B:43:0x01b8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object clearCanNotShowAd$cms_ad_sdk_release(@org.jetbrains.annotations.NotNull java.lang.String r32, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r33) {
        /*
            Method dump skipped, instruction units count: 727
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.cache.AdUnitCacheManager.clearCanNotShowAd$cms_ad_sdk_release(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public final Object getAdUnit(@NotNull AdLinkInfo adLinkInfo, @NotNull String str, @NotNull Continuation<? super CmsAd> continuation) {
        return getAdUnit$cms_ad_sdk_release(adLinkInfo, str, true, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getAdUnit$cms_ad_sdk_release(@NotNull AdLinkInfo adLinkInfo, @NotNull String str, boolean z, @NotNull Continuation<? super CmsAd> continuation) {
        C04972 c04972;
        Map<String, String> map;
        CmsAd ad;
        if (continuation instanceof C04972) {
            c04972 = (C04972) continuation;
            int i2 = c04972.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04972.label = i2 - Integer.MIN_VALUE;
            } else {
                c04972 = new C04972(continuation);
            }
        } else {
            c04972 = new C04972(continuation);
        }
        Object obj = c04972.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c04972.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            Map<String, String> mapI = kotlin.collections.b.i(new Pair(ReportManager.KEY_SUB_SLOT_ID, adLinkInfo.getSubSlotId()), new Pair(ReportManager.KEY_SUB_SLOT_LINK_ID, adLinkInfo.getLinkId()));
            c04972.L$0 = adLinkInfo;
            c04972.L$1 = SpillingKt.nullOutSpilledVariable(str);
            c04972.L$2 = mapI;
            c04972.Z$0 = z;
            c04972.label = 1;
            Object readyCandidates = getReadyCandidates(adLinkInfo, str, c04972);
            if (readyCandidates == coroutine_suspended) {
                return coroutine_suspended;
            }
            map = mapI;
            obj = readyCandidates;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = c04972.Z$0;
            Map<String, String> map2 = (Map) c04972.L$2;
            AdLinkInfo adLinkInfo2 = (AdLinkInfo) c04972.L$0;
            kotlin.b.b(obj);
            map = map2;
            adLinkInfo = adLinkInfo2;
        }
        List<ReadyAdCandidate> list = (List) obj;
        String fastAdUnitId = getFastAdUnitId(adLinkInfo);
        CmsAd unitByFast = getUnitByFast(adLinkInfo, list, fastAdUnitId, z);
        if (unitByFast != null && fastAdUnitId != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (!Intrinsics.b(((ReadyAdCandidate) obj2).getUnitConfig().getAdUnitId(), fastAdUnitId)) {
                    arrayList.add(obj2);
                }
            }
            list = arrayList;
        }
        if (unitByFast == null) {
            int size = list.size();
            if (size == 0) {
                ad = null;
            } else if (size != 1) {
                ad = selectFromMultiple(adLinkInfo, list, map);
            } else {
                map.put(NotificationCompat.CATEGORY_MESSAGE, "getAdUnit 不需要比较，只有一个可用广告单元");
                ad = ((ReadyAdCandidate) CollectionsKt.P(list)).getAd();
            }
        } else {
            ad = unitByFast;
        }
        if (unitByFast != null) {
            map.put(NotificationCompat.CATEGORY_MESSAGE, "getAdUnit 使用 fast 获取展示广告");
        }
        String adUnitId = ad != null ? ad.getAdUnitId() : null;
        if (adUnitId == null) {
            adUnitId = "";
        }
        map.put("unit_id", adUnitId);
        AdInitLifecycle.action$default(AdSdkCore.INSTANCE.getAdInitLifecycle(), ReportManager.KEY_GET_AD_UNIT, map, null, 4, null);
        return ad;
    }

    @NotNull
    public final String getTAG() {
        return TAG;
    }

    public final boolean isFastAdUnitLoad() {
        return isFastAdUnitLoad;
    }

    public final boolean isFastAdUnitShow() {
        return isFastAdUnitShow;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0081, code lost:
    
        if (showAdCacheMap(r8, r0) == r1) goto L22;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object removeAdFromMap(@org.jetbrains.annotations.NotNull java.lang.String r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.cms.ad.sdk.cache.AdUnitCacheManager.C05011
            if (r0 == 0) goto L13
            r0 = r8
            com.cms.ad.sdk.cache.AdUnitCacheManager$removeAdFromMap$1 r0 = (com.cms.ad.sdk.cache.AdUnitCacheManager.C05011) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.cms.ad.sdk.cache.AdUnitCacheManager$removeAdFromMap$1 r0 = new com.cms.ad.sdk.cache.AdUnitCacheManager$removeAdFromMap$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L45
            if (r2 == r4) goto L37
            if (r2 != r3) goto L31
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.b.b(r8)
            goto L84
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r5
        L37:
            java.lang.Object r7 = r0.L$1
            kotlinx.coroutines.sync.Mutex r7 = (kotlinx.coroutines.sync.Mutex) r7
            java.lang.Object r2 = r0.L$0
            java.lang.String r2 = (java.lang.String) r2
            kotlin.b.b(r8)
            r8 = r7
            r7 = r2
            goto L5a
        L45:
            kotlin.b.b(r8)
            kotlinx.coroutines.sync.Mutex r8 = com.cms.ad.sdk.cache.AdUnitCacheManager.mutexCache
            r0.L$0 = r7
            r0.L$1 = r8
            r2 = 0
            r0.I$0 = r2
            r0.label = r4
            java.lang.Object r2 = r8.a(r0)
            if (r2 != r1) goto L5a
            goto L83
        L5a:
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.util.List<com.cms.ad.sdk.api.CmsAd>>> r2 = com.cms.ad.sdk.cache.AdUnitCacheManager.adCacheMap     // Catch: java.lang.Throwable -> L87
            java.lang.Object r2 = r2.remove(r7)     // Catch: java.lang.Throwable -> L87
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L87
            r8.b(r5)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r2 = "removeAdFromMap subSlotId="
            r8.<init>(r2)
            r8.append(r7)
            java.lang.String r8 = r8.toString()
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r6 = r6.showAdCacheMap(r8, r0)
            if (r6 != r1) goto L84
        L83:
            return r1
        L84:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L87:
            r6 = move-exception
            r8.b(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.cache.AdUnitCacheManager.removeAdFromMap(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a5, code lost:
    
        if (showAdCacheMap(r9, r0) == r1) goto L27;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object removeAdFromMapUnit(@org.jetbrains.annotations.NotNull java.lang.String r7, @org.jetbrains.annotations.NotNull java.lang.String r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.cms.ad.sdk.cache.AdUnitCacheManager.C05021
            if (r0 == 0) goto L13
            r0 = r9
            com.cms.ad.sdk.cache.AdUnitCacheManager$removeAdFromMapUnit$1 r0 = (com.cms.ad.sdk.cache.AdUnitCacheManager.C05021) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.cms.ad.sdk.cache.AdUnitCacheManager$removeAdFromMapUnit$1 r0 = new com.cms.ad.sdk.cache.AdUnitCacheManager$removeAdFromMapUnit$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L4e
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L36
            java.lang.Object r6 = r0.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.b.b(r9)
            goto La8
        L36:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r5
        L3c:
            java.lang.Object r7 = r0.L$2
            kotlinx.coroutines.sync.Mutex r7 = (kotlinx.coroutines.sync.Mutex) r7
            java.lang.Object r8 = r0.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r2 = r0.L$0
            java.lang.String r2 = (java.lang.String) r2
            kotlin.b.b(r9)
            r9 = r7
            r7 = r2
            goto L65
        L4e:
            kotlin.b.b(r9)
            kotlinx.coroutines.sync.Mutex r9 = com.cms.ad.sdk.cache.AdUnitCacheManager.mutexCache
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r2 = 0
            r0.I$0 = r2
            r0.label = r4
            java.lang.Object r2 = r9.a(r0)
            if (r2 != r1) goto L65
            goto La7
        L65:
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.util.List<com.cms.ad.sdk.api.CmsAd>>> r2 = com.cms.ad.sdk.cache.AdUnitCacheManager.adCacheMap     // Catch: java.lang.Throwable -> L76
            java.lang.Object r2 = r2.get(r7)     // Catch: java.lang.Throwable -> L76
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L76
            if (r2 == 0) goto L78
            java.lang.Object r2 = r2.remove(r8)     // Catch: java.lang.Throwable -> L76
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L76
            goto L78
        L76:
            r6 = move-exception
            goto Lab
        L78:
            r9.b(r5)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r2 = "removeAdFromMapUnit subSlotId="
            r9.<init>(r2)
            r9.append(r7)
            java.lang.String r2 = ", adUnitId="
            r9.append(r2)
            r9.append(r8)
            java.lang.String r9 = r9.toString()
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r7
            r0.L$2 = r5
            r0.label = r3
            java.lang.Object r6 = r6.showAdCacheMap(r9, r0)
            if (r6 != r1) goto La8
        La7:
            return r1
        La8:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        Lab:
            r9.b(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.cache.AdUnitCacheManager.removeAdFromMapUnit(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ac A[Catch: all -> 0x004c, TryCatch #2 {all -> 0x004c, blocks: (B:18:0x0047, B:42:0x00c0, B:43:0x00c6, B:45:0x00cc, B:47:0x00dc, B:49:0x00e4, B:36:0x00a4, B:38:0x00ac), top: B:63:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00be  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cc A[Catch: all -> 0x004c, TryCatch #2 {all -> 0x004c, blocks: (B:18:0x0047, B:42:0x00c0, B:43:0x00c6, B:45:0x00cc, B:47:0x00dc, B:49:0x00e4, B:36:0x00a4, B:38:0x00ac), top: B:63:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e4 A[Catch: all -> 0x004c, PHI: r6 r11
      0x00e4: PHI (r6v4 ??) = (r6v8 ??), (r6v5 ??) binds: [B:37:0x00aa, B:48:0x00e3] A[DONT_GENERATE, DONT_INLINE]
      0x00e4: PHI (r11v7 ??) = (r11v20 ??), (r11v21 ??) binds: [B:37:0x00aa, B:48:0x00e3] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {all -> 0x004c, blocks: (B:18:0x0047, B:42:0x00c0, B:43:0x00c6, B:45:0x00cc, B:47:0x00dc, B:49:0x00e4, B:36:0x00a4, B:38:0x00ac), top: B:63:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0105, code lost:
    
        if (showAdCacheMap(r11, r0) == r1) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.cms.ad.sdk.cache.AdUnitCacheManager] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r12v8, types: [com.cms.ad.sdk.cache.AdUnitStatusManager] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.cms.ad.sdk.cache.AdUnitStatusManager] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object removeShareAdFromMap(@org.jetbrains.annotations.NotNull java.lang.String r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.cache.AdUnitCacheManager.removeShareAdFromMap(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setFastAdUnitLoad(boolean z) {
        isFastAdUnitLoad = z;
    }

    public final void setFastAdUnitShow(boolean z) {
        isFastAdUnitShow = z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Nullable
    public final Object showAdCacheMap(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        C05041 c05041;
        Mutex mutex;
        if (continuation instanceof C05041) {
            c05041 = (C05041) continuation;
            int i2 = c05041.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05041.label = i2 - Integer.MIN_VALUE;
            } else {
                c05041 = new C05041(continuation);
            }
        } else {
            c05041 = new C05041(continuation);
        }
        Object obj = c05041.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05041.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            mutex = mutexCache;
            c05041.L$0 = str;
            c05041.L$1 = mutex;
            c05041.I$0 = 0;
            c05041.label = 1;
            if (mutex.a(c05041) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex2 = (Mutex) c05041.L$1;
            String str2 = (String) c05041.L$0;
            kotlin.b.b(obj);
            mutex = mutex2;
            str = str2;
        }
        try {
            Logger.Companion companion = Logger.INSTANCE;
            String str3 = TAG;
            if (AdSdkCoreKt.getDebugLog()) {
                StringBuilder sb = new StringBuilder(" thread: ");
                sb.append(Thread.currentThread().getName());
                sb.append(' ');
                sb.append(str + " cache adUnitMap=" + adCacheMap);
                Log.i("CmsAdSdk_" + str3, sb.toString());
            }
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            mutex.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object updateGamDeliveryCpmFrom(@NotNull AdServiceConfig adServiceConfig, @NotNull Continuation<? super Unit> continuation) {
        C05051 c05051;
        AdServiceConfig adServiceConfig2;
        Mutex mutex;
        AdUnitState adUnitState;
        SubSlotState subSlotState;
        if (continuation instanceof C05051) {
            c05051 = (C05051) continuation;
            int i2 = c05051.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05051.label = i2 - Integer.MIN_VALUE;
            } else {
                c05051 = new C05051(continuation);
            }
        } else {
            c05051 = new C05051(continuation);
        }
        Object obj = c05051.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05051.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            Mutex mutex2 = mutexCache;
            c05051.L$0 = adServiceConfig;
            c05051.L$1 = mutex2;
            c05051.I$0 = 0;
            c05051.label = 1;
            if (mutex2.a(c05051) == coroutine_suspended) {
                return coroutine_suspended;
            }
            adServiceConfig2 = adServiceConfig;
            mutex = mutex2;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mutex = (Mutex) c05051.L$1;
            adServiceConfig2 = (AdServiceConfig) c05051.L$0;
            kotlin.b.b(obj);
        }
        try {
            Iterator<T> it = adCacheMap.values().iterator();
            while (it.hasNext()) {
                ArrayList arrayListP = dd1.p(((Map) it.next()).values());
                int size = arrayListP.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayListP.get(i4);
                    i4++;
                    CmsAd cmsAd = (CmsAd) obj2;
                    StrategyBaseAd strategyBaseAd = cmsAd instanceof StrategyBaseAd ? (StrategyBaseAd) cmsAd : null;
                    if (strategyBaseAd != null && (adUnitState = strategyBaseAd.getAdUnitState()) != null && (subSlotState = adUnitState.getSubSlotState()) != null) {
                        subSlotState.updateGamDeliveryCpmFrom$cms_ad_sdk_release(adServiceConfig2);
                    }
                }
            }
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            mutex.b(null);
        }
    }

    @Nullable
    public final Object getAdUnit(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super CmsAd> continuation) {
        return getAdFromMap(str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object checkInAdUnitCache(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object adFromMap = anonymousClass1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            kotlin.b.b(adFromMap);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass1.label = 1;
            adFromMap = getAdFromMap(str, str2, anonymousClass1);
            if (adFromMap == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(adFromMap);
        }
        return Boxing.boxBoolean(adFromMap != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getAdFromMap(String str, String str2, Continuation<? super CmsAd> continuation) {
        AnonymousClass3 anonymousClass3;
        Mutex mutex;
        List<CmsAd> list;
        if (continuation instanceof AnonymousClass3) {
            anonymousClass3 = (AnonymousClass3) continuation;
            int i2 = anonymousClass3.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass3.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass3 = new AnonymousClass3(continuation);
            }
        } else {
            anonymousClass3 = new AnonymousClass3(continuation);
        }
        Object obj = anonymousClass3.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass3.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            mutex = mutexCache;
            anonymousClass3.L$0 = str;
            anonymousClass3.L$1 = str2;
            anonymousClass3.L$2 = mutex;
            anonymousClass3.I$0 = 0;
            anonymousClass3.label = 1;
            if (mutex.a(anonymousClass3) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex2 = (Mutex) anonymousClass3.L$2;
            str2 = (String) anonymousClass3.L$1;
            String str3 = (String) anonymousClass3.L$0;
            kotlin.b.b(obj);
            mutex = mutex2;
            str = str3;
        }
        try {
            Map<String, List<CmsAd>> map = adCacheMap.get(str);
            return (map == null || (list = map.get(str2)) == null) ? null : (CmsAd) CollectionsKt.firstOrNull(list);
        } finally {
            mutex.b(null);
        }
    }
}
