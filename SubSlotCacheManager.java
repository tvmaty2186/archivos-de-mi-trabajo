package com.cms.ad.sdk.cache;

import android.util.Log;
import com.cms.ad.sdk.api.CmsAd;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.inner.InnerBaseAd;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.cms.ad.sdk.serviceconfig.SubSlot;
import com.cms.ad.sdk.serviceconfig.UnitConfig;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.abc;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.m55;
import defpackage.rv;
import defpackage.ws1;
import defpackage.xh5;
import defpackage.yz0;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetConstant;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\r\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0010\u0010\fJ\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0003J\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0003J\u0018\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0018\u0010\fJ\u0010\u0010\u0019\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0019\u0010\u0011J\u0010\u0010\u001a\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u001a\u0010\u0011J\u0018\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0082@¢\u0006\u0004\b\u001a\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u001e\u0010\u0011J\u0018\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0082@¢\u0006\u0004\b\u001e\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u001f\u0010\u0011J\u0018\u0010 \u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0082@¢\u0006\u0004\b \u0010\u001dJ \u0010!\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b!\u0010\nJ\u001a\u0010\"\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\"\u0010\fR\u001a\u0010#\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00100\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010,¨\u00061"}, d2 = {"Lcom/cms/ad/sdk/cache/SubSlotCacheManager;", "", "<init>", "()V", "", "subSlotId", "Lcom/cms/ad/sdk/api/CmsAd;", "cmsAd", "", "addAdToCache", "(Ljava/lang/String;Lcom/cms/ad/sdk/api/CmsAd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAd", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLinkIdFromSubSlotId", "", "hasAdInCache", "checkCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startAutoCheck", "stopAutoCheck", "Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;", "newConfig", "updateGamDeliveryCpmFrom", "(Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeAdFromMap", "showAdCacheMap", "requestAdUnitForCache", "Lcom/cms/ad/sdk/serviceconfig/SubSlot;", "subSlot", "(Lcom/cms/ad/sdk/serviceconfig/SubSlot;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestSubSlotPointForCache", "clearAllCanNotShowSubSlotId", "clearCanNotShowSubSlot", "putAdToMap", "getAdFromMap", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "", "adCacheMap", "Ljava/util/Map;", "Lkotlinx/coroutines/sync/Mutex;", "mutexCache", "Lkotlinx/coroutines/sync/Mutex;", "Lxh5;", "autoCheckJob", "Lxh5;", "mutexCheck", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SubSlotCacheManager {

    @Nullable
    private static xh5 autoCheckJob;

    @NotNull
    public static final SubSlotCacheManager INSTANCE = new SubSlotCacheManager();

    @NotNull
    private static final String TAG = "SubSlotCacheManager";

    @NotNull
    private static final Map<String, CmsAd> adCacheMap = new LinkedHashMap();

    @NotNull
    private static final Mutex mutexCache = rv.a();

    @NotNull
    private static final Mutex mutexCheck = rv.a();

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotCacheManager$checkCache$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotCacheManager", f = "SubSlotCacheManager.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4}, l = {Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 66, 68, 70, 72}, m = "checkCache", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-SubSlotCacheManager$checkCache$2", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-SubSlotCacheManager$checkCache$2", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-SubSlotCacheManager$checkCache$2", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-SubSlotCacheManager$checkCache$2"}, nl = {Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 68, 70, 72, 73}, s = {"L$0", "I$0", "L$0", "I$0", "I$1", "L$0", "I$0", "I$1", "L$0", "I$0", "I$1", "L$0", "I$0", "I$1"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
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
            return SubSlotCacheManager.this.checkCache(this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotCacheManager$checkCache$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotCacheManager", f = "SubSlotCacheManager.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4}, l = {Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 83, 84, 85, 86}, m = "checkCache", n = {"subSlotId", "$this$withLock_u24default$iv", "$i$f$withLock", "subSlotId", "$this$withLock_u24default$iv", "subSlot", "$i$f$withLock", "$i$a$-withLock$default-SubSlotCacheManager$checkCache$4", "subSlotId", "$this$withLock_u24default$iv", "subSlot", "$i$f$withLock", "$i$a$-withLock$default-SubSlotCacheManager$checkCache$4", "subSlotId", "$this$withLock_u24default$iv", "subSlot", "$i$f$withLock", "$i$a$-withLock$default-SubSlotCacheManager$checkCache$4", "subSlotId", "$this$withLock_u24default$iv", "subSlot", "$i$f$withLock", "$i$a$-withLock$default-SubSlotCacheManager$checkCache$4"}, nl = {Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 84, 85, 86, 87}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1"}, v = 2)
    public static final class AnonymousClass3 extends ContinuationImpl {
        int I$0;
        int I$1;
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
            return SubSlotCacheManager.this.checkCache(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotCacheManager$clearAllCanNotShowSubSlotId$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotCacheManager", f = "SubSlotCacheManager.kt", i = {0, 0, 0, 0, 0}, l = {AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA, 156}, m = "clearAllCanNotShowSubSlotId", n = {"$this$forEach$iv", "element$iv", "subSlot", "$i$f$forEach", "$i$a$-forEach-SubSlotCacheManager$clearAllCanNotShowSubSlotId$2"}, nl = {154, 157}, s = {"L$0", "L$2", "L$3", "I$0", "I$1"}, v = 2)
    public static final class C05241 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C05241(Continuation<? super C05241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotCacheManager.this.clearAllCanNotShowSubSlotId(this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotCacheManager$clearCanNotShowSubSlot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotCacheManager", f = "SubSlotCacheManager.kt", i = {0, 1, 1, 1}, l = {161, 168}, m = "clearCanNotShowSubSlot", n = {"subSlot", "subSlot", "adUnitList", "map"}, nl = {162, 169}, s = {"L$0", "L$0", "L$1", "L$2"}, v = 2)
    public static final class C05251 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C05251(Continuation<? super C05251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotCacheManager.this.clearCanNotShowSubSlot(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotCacheManager$getAd$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotCacheManager", f = "SubSlotCacheManager.kt", i = {0, 1, 2}, l = {43, 45, 47}, m = "getAd", n = {"subSlotId", "subSlotId", "subSlotId"}, nl = {45, 47, -1}, s = {"L$0", "L$0", "L$0"}, v = 2)
    public static final class C05261 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C05261(Continuation<? super C05261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotCacheManager.this.getAd(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotCacheManager$getAdFromMap$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotCacheManager", f = "SubSlotCacheManager.kt", i = {0, 0, 0}, l = {Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE}, m = "getAdFromMap", n = {"subSlotId", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE}, s = {"L$0", "L$1", "I$0"}, v = 2)
    public static final class C05271 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05271(Continuation<? super C05271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotCacheManager.this.getAdFromMap(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotCacheManager$getLinkIdFromSubSlotId$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotCacheManager", f = "SubSlotCacheManager.kt", i = {0}, l = {51}, m = "getLinkIdFromSubSlotId", n = {"subSlotId"}, nl = {52}, s = {"L$0"}, v = 2)
    public static final class C05281 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C05281(Continuation<? super C05281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotCacheManager.this.getLinkIdFromSubSlotId(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotCacheManager$hasAdInCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotCacheManager", f = "SubSlotCacheManager.kt", i = {0}, l = {59}, m = "hasAdInCache", n = {"subSlotId"}, nl = {-1}, s = {"L$0"}, v = 2)
    public static final class C05291 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C05291(Continuation<? super C05291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotCacheManager.this.hasAdInCache(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotCacheManager$putAdToMap$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotCacheManager", f = "SubSlotCacheManager.kt", i = {0, 0, 0, 0, 1, 1}, l = {Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 175}, m = "putAdToMap", n = {"subSlotId", "cmsAd", "$this$withLock_u24default$iv", "$i$f$withLock", "subSlotId", "cmsAd"}, nl = {Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 176}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1"}, v = 2)
    public static final class C05301 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C05301(Continuation<? super C05301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotCacheManager.this.putAdToMap(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotCacheManager$removeAdFromMap$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotCacheManager", f = "SubSlotCacheManager.kt", i = {0, 0, 0, 1}, l = {Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 197}, m = "removeAdFromMap", n = {"subSlotId", "$this$withLock_u24default$iv", "$i$f$withLock", "subSlotId"}, nl = {Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 198}, s = {"L$0", "L$1", "I$0", "L$0"}, v = 2)
    public static final class C05311 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05311(Continuation<? super C05311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotCacheManager.this.removeAdFromMap(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotCacheManager$requestAdUnitForCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotCacheManager", f = "SubSlotCacheManager.kt", i = {0, 0, 0, 0, 0}, l = {113}, m = "requestAdUnitForCache", n = {"$this$forEach$iv", "element$iv", "subSlot", "$i$f$forEach", "$i$a$-forEach-SubSlotCacheManager$requestAdUnitForCache$2"}, nl = {114}, s = {"L$0", "L$2", "L$3", "I$0", "I$1"}, v = 2)
    public static final class C05321 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C05321(Continuation<? super C05321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotCacheManager.this.requestAdUnitForCache(this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotCacheManager$requestAdUnitForCache$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotCacheManager", f = "SubSlotCacheManager.kt", i = {0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 126, 129}, m = "requestAdUnitForCache", n = {"subSlot", "subSlot", "$this$forEach$iv", "element$iv", "unitConfig", "$i$f$forEach", "$i$a$-forEach-SubSlotCacheManager$requestAdUnitForCache$4", "subSlot", "$this$forEach$iv", "element$iv", "unitConfig", "$i$f$forEach", "$i$a$-forEach-SubSlotCacheManager$requestAdUnitForCache$4", "inAdUnitCache", "subSlot", "$this$forEach$iv", "element$iv", "unitConfig", "linkId", "adLinkInfo", "$i$f$forEach", "$i$a$-forEach-SubSlotCacheManager$requestAdUnitForCache$4", "inAdUnitCache", "$i$a$-let-SubSlotCacheManager$requestAdUnitForCache$4$2"}, nl = {120, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, 127, 130}, s = {"L$0", "L$0", "L$1", "L$3", "L$4", "I$0", "I$1", "L$0", "L$1", "L$3", "L$4", "I$0", "I$1", "Z$0", "L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "Z$0", "I$2"}, v = 2)
    public static final class C05333 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C05333(Continuation<? super C05333> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotCacheManager.this.requestAdUnitForCache(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotCacheManager$requestSubSlotPointForCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotCacheManager", f = "SubSlotCacheManager.kt", i = {0, 0, 0, 0, 0}, l = {Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE}, m = "requestSubSlotPointForCache", n = {"$this$forEach$iv", "element$iv", "subSlot", "$i$f$forEach", "$i$a$-forEach-SubSlotCacheManager$requestSubSlotPointForCache$2"}, nl = {138}, s = {"L$0", "L$2", "L$3", "I$0", "I$1"}, v = 2)
    public static final class C05341 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C05341(Continuation<? super C05341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotCacheManager.this.requestSubSlotPointForCache(this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotCacheManager$requestSubSlotPointForCache$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotCacheManager", f = "SubSlotCacheManager.kt", i = {0, 1, 1, 2, 2}, l = {143, 144, 145}, m = "requestSubSlotPointForCache", n = {"subSlot", "subSlot", "ad", "subSlot", "ad"}, nl = {144, 145, 146}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"}, v = 2)
    public static final class C05353 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05353(Continuation<? super C05353> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotCacheManager.this.requestSubSlotPointForCache(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotCacheManager$showAdCacheMap$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotCacheManager", f = "SubSlotCacheManager.kt", i = {0, 0}, l = {Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE}, m = "showAdCacheMap", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE}, s = {"L$0", "I$0"}, v = 2)
    public static final class C05361 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C05361(Continuation<? super C05361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotCacheManager.this.showAdCacheMap(this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotCacheManager$startAutoCheck$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotCacheManager$startAutoCheck$1", f = "SubSlotCacheManager.kt", i = {0, 1}, l = {96, 100}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, nl = {97, 102}, s = {"L$0", "L$0"}, v = 2)
    public static final class C05371 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C05371(Continuation<? super C05371> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05371 c05371 = new C05371(continuation);
            c05371.L$0 = obj;
            return c05371;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05371) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0023  */
        /* JADX WARN: Code duplicated, block: B:16:0x0029  */
        /* JADX WARN: Code duplicated, block: B:29:0x0085  */
        /* JADX WARN: Code duplicated, block: B:30:0x008a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0095 -> B:14:0x0023). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AdServiceConfig adServiceConfig;
            long adCacheRefreshTime;
            ws1 ws1Var = (ws1) this.L$0;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    try {
                        b.b(obj);
                    } catch (Throwable th) {
                        Logger.Companion companion = Logger.INSTANCE;
                        String tag = SubSlotCacheManager.INSTANCE.getTAG();
                        if (AdSdkCoreKt.getDebugLog()) {
                            String strH = jl5.h("CmsAdSdk_", tag);
                            StringBuilder sb = new StringBuilder(" thread: ");
                            StringBuilder sbK = yz0.k(' ', "autoCheck error: ", sb);
                            sbK.append(th.getMessage());
                            sb.append(sbK.toString());
                            Log.e(strH, sb.toString());
                        }
                    }
                } else if (i2 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AdServiceConfig adServiceConfig2 = AdSdkCore.INSTANCE.getAdServiceConfig();
                if (adServiceConfig2 != null) {
                    adCacheRefreshTime = adServiceConfig2.getAdCacheRefreshTime();
                } else {
                    adCacheRefreshTime = 120000;
                }
                this.L$0 = ws1Var;
                this.label = 2;
                if (l8c.e(adCacheRefreshTime, this) != coroutine_suspended) {
                    if (abc.C(ws1Var) || ((adServiceConfig = AdSdkCore.INSTANCE.getAdServiceConfig()) != null && adServiceConfig.getPreloadSwitch())) {
                        return Unit.a;
                    }
                    SubSlotCacheManager subSlotCacheManager = SubSlotCacheManager.INSTANCE;
                    this.L$0 = ws1Var;
                    this.label = 1;
                    if (subSlotCacheManager.checkCache(this) != coroutine_suspended) {
                        AdServiceConfig adServiceConfig3 = AdSdkCore.INSTANCE.getAdServiceConfig();
                        if (adServiceConfig3 != null) {
                            adCacheRefreshTime = adServiceConfig3.getAdCacheRefreshTime();
                        } else {
                            adCacheRefreshTime = 120000;
                        }
                        this.L$0 = ws1Var;
                        this.label = 2;
                        if (l8c.e(adCacheRefreshTime, this) != coroutine_suspended) {
                            if (abc.C(ws1Var)) {
                            }
                            return Unit.a;
                        }
                    }
                }
                return coroutine_suspended;
            }
            b.b(obj);
            if (abc.C(ws1Var)) {
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotCacheManager$updateGamDeliveryCpmFrom$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotCacheManager", f = "SubSlotCacheManager.kt", i = {0, 0, 0}, l = {Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE}, m = "updateGamDeliveryCpmFrom", n = {"newConfig", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE}, s = {"L$0", "L$1", "I$0"}, v = 2)
    public static final class C05381 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05381(Continuation<? super C05381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotCacheManager.this.updateGamDeliveryCpmFrom(null, this);
        }
    }

    private SubSlotCacheManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009f, code lost:
    
        if (showAdCacheMap(r0) == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object clearAllCanNotShowSubSlotId(kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof com.cms.ad.sdk.cache.SubSlotCacheManager.C05241
            if (r0 == 0) goto L13
            r0 = r13
            com.cms.ad.sdk.cache.SubSlotCacheManager$clearAllCanNotShowSubSlotId$1 r0 = (com.cms.ad.sdk.cache.SubSlotCacheManager.C05241) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.cms.ad.sdk.cache.SubSlotCacheManager$clearAllCanNotShowSubSlotId$1 r0 = new com.cms.ad.sdk.cache.SubSlotCacheManager$clearAllCanNotShowSubSlotId$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L47
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2f
            kotlin.b.b(r13)
            goto La2
        L2f:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r12)
            return r6
        L35:
            int r2 = r0.I$0
            java.lang.Object r7 = r0.L$3
            com.cms.ad.sdk.serviceconfig.SubSlot r7 = (com.cms.ad.sdk.serviceconfig.SubSlot) r7
            java.lang.Object r7 = r0.L$1
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r8 = r0.L$0
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            kotlin.b.b(r13)
            goto L61
        L47:
            kotlin.b.b(r13)
            com.cms.ad.sdk.core.AdSdkCore r13 = com.cms.ad.sdk.core.AdSdkCore.INSTANCE
            com.cms.ad.sdk.serviceconfig.AdServiceConfig r13 = r13.getAdServiceConfig()
            if (r13 == 0) goto L91
            java.util.List r13 = r13.getSubSlots()
            if (r13 == 0) goto L91
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r2 = r13.iterator()
            r8 = r13
            r7 = r2
            r2 = r3
        L61:
            boolean r13 = r7.hasNext()
            if (r13 == 0) goto L91
            java.lang.Object r13 = r7.next()
            r9 = r13
            com.cms.ad.sdk.serviceconfig.SubSlot r9 = (com.cms.ad.sdk.serviceconfig.SubSlot) r9
            com.cms.ad.sdk.cache.SubSlotCacheManager r10 = com.cms.ad.sdk.cache.SubSlotCacheManager.INSTANCE
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r11
            r0.L$1 = r7
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
            r0.L$2 = r13
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$3 = r13
            r0.I$0 = r2
            r0.I$1 = r3
            r0.label = r5
            java.lang.Object r13 = r10.clearCanNotShowSubSlot(r9, r0)
            if (r13 != r1) goto L61
            goto La1
        L91:
            r0.L$0 = r6
            r0.L$1 = r6
            r0.L$2 = r6
            r0.L$3 = r6
            r0.label = r4
            java.lang.Object r12 = r12.showAdCacheMap(r0)
            if (r12 != r1) goto La2
        La1:
            return r1
        La2:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.cache.SubSlotCacheManager.clearAllCanNotShowSubSlotId(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00c2, code lost:
    
        if (removeAdFromMap(r2, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object clearCanNotShowSubSlot(com.cms.ad.sdk.serviceconfig.SubSlot r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.cms.ad.sdk.cache.SubSlotCacheManager.C05251
            if (r0 == 0) goto L13
            r0 = r12
            com.cms.ad.sdk.cache.SubSlotCacheManager$clearCanNotShowSubSlot$1 r0 = (com.cms.ad.sdk.cache.SubSlotCacheManager.C05251) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.cms.ad.sdk.cache.SubSlotCacheManager$clearCanNotShowSubSlot$1 r0 = new com.cms.ad.sdk.cache.SubSlotCacheManager$clearCanNotShowSubSlot$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L48
            if (r2 == r4) goto L40
            if (r2 != r3) goto L39
            java.lang.Object r10 = r0.L$2
            java.util.Map r10 = (java.util.Map) r10
            java.lang.Object r10 = r0.L$1
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r10 = r0.L$0
            com.cms.ad.sdk.serviceconfig.SubSlot r10 = (com.cms.ad.sdk.serviceconfig.SubSlot) r10
            kotlin.b.b(r12)
            goto Lc5
        L39:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r10)
            r10 = 0
            return r10
        L40:
            java.lang.Object r11 = r0.L$0
            com.cms.ad.sdk.serviceconfig.SubSlot r11 = (com.cms.ad.sdk.serviceconfig.SubSlot) r11
            kotlin.b.b(r12)
            goto L5c
        L48:
            kotlin.b.b(r12)
            com.cms.ad.sdk.cache.AdUnitCacheManager r12 = com.cms.ad.sdk.cache.AdUnitCacheManager.INSTANCE
            java.lang.String r2 = r11.getSubSlotId()
            r0.L$0 = r11
            r0.label = r4
            java.lang.Object r12 = r12.checkInAdUnitCache(r2, r0)
            if (r12 != r1) goto L5c
            goto Lc4
        L5c:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L67
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        L67:
            java.util.List r12 = r11.getAdUnitList()
            r4 = r12
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            it8 r8 = new it8
            r12 = 20
            r8.<init>(r12)
            r9 = 30
            java.lang.String r5 = "，"
            r6 = 0
            r7 = 0
            java.lang.String r12 = kotlin.collections.CollectionsKt.U(r4, r5, r6, r7, r8, r9)
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            java.lang.String r2 = "subdp_id"
            java.lang.String r4 = r11.getSubSlotId()
            r6.put(r2, r4)
            java.lang.String r2 = "unit_id"
            r6.put(r2, r12)
            java.lang.String r2 = "msg"
            java.lang.String r4 = "clearAllCanNotShowSubSlotId ad unit cache is empty clear subslot cache "
            r6.put(r2, r4)
            com.cms.ad.sdk.core.AdSdkCore r2 = com.cms.ad.sdk.core.AdSdkCore.INSTANCE
            com.cms.ad.sdk.core.AdInitLifecycle r4 = r2.getAdInitLifecycle()
            r8 = 4
            r9 = 0
            java.lang.String r5 = "clear_can_not_show_ad_in_sub_slot"
            com.cms.ad.sdk.core.AdInitLifecycle.action$default(r4, r5, r6, r7, r8, r9)
            java.lang.String r2 = r11.getSubSlotId()
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r0.L$0 = r11
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r0.L$1 = r11
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$2 = r11
            r0.label = r3
            java.lang.Object r10 = r10.removeAdFromMap(r2, r0)
            if (r10 != r1) goto Lc5
        Lc4:
            return r1
        Lc5:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.cache.SubSlotCacheManager.clearCanNotShowSubSlot(com.cms.ad.sdk.serviceconfig.SubSlot, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence clearCanNotShowSubSlot$lambda$0(UnitConfig unitConfig) {
        unitConfig.getClass();
        return unitConfig.getAdUnitId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getAdFromMap(String str, Continuation<? super CmsAd> continuation) {
        C05271 c05271;
        Mutex mutex;
        if (continuation instanceof C05271) {
            c05271 = (C05271) continuation;
            int i2 = c05271.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05271.label = i2 - Integer.MIN_VALUE;
            } else {
                c05271 = new C05271(continuation);
            }
        } else {
            c05271 = new C05271(continuation);
        }
        Object obj = c05271.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05271.label;
        if (i3 == 0) {
            b.b(obj);
            mutex = mutexCache;
            c05271.L$0 = str;
            c05271.L$1 = mutex;
            c05271.I$0 = 0;
            c05271.label = 1;
            if (mutex.a(c05271) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex2 = (Mutex) c05271.L$1;
            String str2 = (String) c05271.L$0;
            b.b(obj);
            mutex = mutex2;
            str = str2;
        }
        try {
            return adCacheMap.get(str);
        } finally {
            mutex.b(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0082, code lost:
    
        if (showAdCacheMap(r0) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object putAdToMap(java.lang.String r7, com.cms.ad.sdk.api.CmsAd r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.cms.ad.sdk.cache.SubSlotCacheManager.C05301
            if (r0 == 0) goto L13
            r0 = r9
            com.cms.ad.sdk.cache.SubSlotCacheManager$putAdToMap$1 r0 = (com.cms.ad.sdk.cache.SubSlotCacheManager.C05301) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.cms.ad.sdk.cache.SubSlotCacheManager$putAdToMap$1 r0 = new com.cms.ad.sdk.cache.SubSlotCacheManager$putAdToMap$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L35
            java.lang.Object r6 = r0.L$1
            com.cms.ad.sdk.api.CmsAd r6 = (com.cms.ad.sdk.api.CmsAd) r6
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.b.b(r9)
            goto L85
        L35:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r5
        L3b:
            java.lang.Object r7 = r0.L$2
            kotlinx.coroutines.sync.Mutex r7 = (kotlinx.coroutines.sync.Mutex) r7
            java.lang.Object r8 = r0.L$1
            com.cms.ad.sdk.api.CmsAd r8 = (com.cms.ad.sdk.api.CmsAd) r8
            java.lang.Object r2 = r0.L$0
            java.lang.String r2 = (java.lang.String) r2
            kotlin.b.b(r9)
            r9 = r7
            r7 = r2
            goto L64
        L4d:
            kotlin.b.b(r9)
            kotlinx.coroutines.sync.Mutex r9 = com.cms.ad.sdk.cache.SubSlotCacheManager.mutexCache
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r2 = 0
            r0.I$0 = r2
            r0.label = r4
            java.lang.Object r2 = r9.a(r0)
            if (r2 != r1) goto L64
            goto L84
        L64:
            java.util.Map<java.lang.String, com.cms.ad.sdk.api.CmsAd> r2 = com.cms.ad.sdk.cache.SubSlotCacheManager.adCacheMap     // Catch: java.lang.Throwable -> L88
            r2.put(r7, r8)     // Catch: java.lang.Throwable -> L88
            kotlin.Unit r2 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L88
            r9.b(r5)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r7
            r0.L$2 = r5
            r0.label = r3
            java.lang.Object r6 = r6.showAdCacheMap(r0)
            if (r6 != r1) goto L85
        L84:
            return r1
        L85:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L88:
            r6 = move-exception
            r9.b(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.cache.SubSlotCacheManager.putAdToMap(java.lang.String, com.cms.ad.sdk.api.CmsAd, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:39:0x0117  */
    /* JADX WARN: Code duplicated, block: B:42:0x012b  */
    /* JADX WARN: Code duplicated, block: B:44:0x015a  */
    /* JADX WARN: Code duplicated, block: B:45:0x015d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0172  */
    /* JADX WARN: Code duplicated, block: B:51:0x0199  */
    /* JADX WARN: Code duplicated, block: B:54:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:59:0x0206  */
    /* JADX WARN: Code duplicated, block: B:60:0x020a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x01ff -> B:58:0x0201). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0206 -> B:58:0x0201). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x020a -> B:61:0x020b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object requestAdUnitForCache(com.cms.ad.sdk.serviceconfig.SubSlot r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) {
        /*
            Method dump skipped, instruction units count: 531
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.cache.SubSlotCacheManager.requestAdUnitForCache(com.cms.ad.sdk.serviceconfig.SubSlot, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    /* JADX WARN: Code duplicated, block: B:29:0x0088  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0094, code lost:
    
        if (r9 == r1) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object requestSubSlotPointForCache(com.cms.ad.sdk.serviceconfig.SubSlot r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.cms.ad.sdk.cache.SubSlotCacheManager.C05353
            if (r0 == 0) goto L13
            r0 = r9
            com.cms.ad.sdk.cache.SubSlotCacheManager$requestSubSlotPointForCache$3 r0 = (com.cms.ad.sdk.cache.SubSlotCacheManager.C05353) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.cms.ad.sdk.cache.SubSlotCacheManager$requestSubSlotPointForCache$3 r0 = new com.cms.ad.sdk.cache.SubSlotCacheManager$requestSubSlotPointForCache$3
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L53
            if (r2 == r5) goto L4a
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L37
            java.lang.Object r7 = r0.L$1
            com.cms.ad.sdk.api.CmsAd r7 = (com.cms.ad.sdk.api.CmsAd) r7
            java.lang.Object r8 = r0.L$0
            com.cms.ad.sdk.serviceconfig.SubSlot r8 = (com.cms.ad.sdk.serviceconfig.SubSlot) r8
            kotlin.b.b(r9)
            goto L97
        L37:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            r7 = 0
            return r7
        L3e:
            java.lang.Object r7 = r0.L$1
            com.cms.ad.sdk.api.CmsAd r7 = (com.cms.ad.sdk.api.CmsAd) r7
            java.lang.Object r8 = r0.L$0
            com.cms.ad.sdk.serviceconfig.SubSlot r8 = (com.cms.ad.sdk.serviceconfig.SubSlot) r8
            kotlin.b.b(r9)
            goto L7d
        L4a:
            java.lang.Object r7 = r0.L$0
            r8 = r7
            com.cms.ad.sdk.serviceconfig.SubSlot r8 = (com.cms.ad.sdk.serviceconfig.SubSlot) r8
            kotlin.b.b(r9)
            goto L65
        L53:
            kotlin.b.b(r9)
            java.lang.String r9 = r8.getSubSlotId()
            r0.L$0 = r8
            r0.label = r5
            java.lang.Object r9 = r7.getAdFromMap(r9, r0)
            if (r9 != r1) goto L65
            goto L96
        L65:
            com.cms.ad.sdk.api.CmsAd r9 = (com.cms.ad.sdk.api.CmsAd) r9
            com.cms.ad.sdk.cache.SubSlotAdStatusManager r7 = com.cms.ad.sdk.cache.SubSlotAdStatusManager.INSTANCE
            java.lang.String r2 = r8.getSubSlotId()
            r0.L$0 = r8
            r0.L$1 = r9
            r0.label = r4
            java.lang.Object r7 = r7.isShowing(r2, r0)
            if (r7 != r1) goto L7a
            goto L96
        L7a:
            r6 = r9
            r9 = r7
            r7 = r6
        L7d:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L88
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L88:
            com.cms.ad.sdk.cache.SubSlotAdStatusManager r9 = com.cms.ad.sdk.cache.SubSlotAdStatusManager.INSTANCE
            r0.L$0 = r8
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r9 = r9.isAdUnitShareSubSlotShow(r8, r0)
            if (r9 != r1) goto L97
        L96:
            return r1
        L97:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto La2
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        La2:
            if (r7 != 0) goto Lad
            com.cms.ad.sdk.core.AdSdkCore r7 = com.cms.ad.sdk.core.AdSdkCore.INSTANCE
            com.cms.ad.sdk.core.AdRequestManager r7 = r7.getAdRequestManager()
            r7.loadAdInSubSlotPointId(r8)
        Lad:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.cache.SubSlotCacheManager.requestSubSlotPointForCache(com.cms.ad.sdk.serviceconfig.SubSlot, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public final Object addAdToCache(@NotNull String str, @NotNull CmsAd cmsAd, @NotNull Continuation<? super Unit> continuation) {
        Object objPutAdToMap = putAdToMap(str, cmsAd, continuation);
        return objPutAdToMap == m55.getCOROUTINE_SUSPENDED() ? objPutAdToMap : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0105  */
    /* JADX WARN: Code duplicated, block: B:53:0x0106 A[Catch: all -> 0x0159, PHI: r2 r5 r6
      0x0106: PHI (r2v9 kotlinx.coroutines.sync.Mutex) = (r2v10 kotlinx.coroutines.sync.Mutex), (r2v13 kotlinx.coroutines.sync.Mutex) binds: [B:51:0x0103, B:29:0x0072] A[DONT_GENERATE, DONT_INLINE]
      0x0106: PHI (r5v5 int) = (r5v6 int), (r5v8 int) binds: [B:51:0x0103, B:29:0x0072] A[DONT_GENERATE, DONT_INLINE]
      0x0106: PHI (r6v2 int) = (r6v3 int), (r6v6 int) binds: [B:51:0x0103, B:29:0x0072] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0159, blocks: (B:59:0x0128, B:61:0x0132, B:64:0x015b, B:56:0x0117, B:53:0x0106, B:50:0x00f5), top: B:72:0x00f5 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0116  */
    /* JADX WARN: Code duplicated, block: B:56:0x0117 A[Catch: all -> 0x0159, PHI: r2 r5 r6
      0x0117: PHI (r2v8 kotlinx.coroutines.sync.Mutex) = (r2v9 kotlinx.coroutines.sync.Mutex), (r2v15 kotlinx.coroutines.sync.Mutex) binds: [B:54:0x0114, B:24:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x0117: PHI (r5v4 int) = (r5v5 int), (r5v9 int) binds: [B:54:0x0114, B:24:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x0117: PHI (r6v1 int) = (r6v2 int), (r6v9 int) binds: [B:54:0x0114, B:24:0x005d] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0159, blocks: (B:59:0x0128, B:61:0x0132, B:64:0x015b, B:56:0x0117, B:53:0x0106, B:50:0x00f5), top: B:72:0x00f5 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0125, code lost:
    
        if (r0.requestAdUnitForCache(r3) == r4) goto L58;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object checkCache(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.cache.SubSlotCacheManager.checkCache(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getAd(@NotNull String str, @NotNull Continuation<? super CmsAd> continuation) {
        C05261 c05261;
        if (continuation instanceof C05261) {
            c05261 = (C05261) continuation;
            int i2 = c05261.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05261.label = i2 - Integer.MIN_VALUE;
            } else {
                c05261 = new C05261(continuation);
            }
        } else {
            c05261 = new C05261(continuation);
        }
        Object obj = c05261.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05261.label;
        if (i3 == 0) {
            b.b(obj);
            AdServiceConfig adServiceConfig = AdSdkCore.INSTANCE.getAdServiceConfig();
            if (adServiceConfig == null || !adServiceConfig.getPreloadSwitch()) {
                c05261.L$0 = str;
                c05261.label = 2;
                if (checkCache(c05261) != coroutine_suspended) {
                }
            } else {
                c05261.L$0 = str;
                c05261.label = 1;
                if (checkCache(str, c05261) != coroutine_suspended) {
                }
            }
        }
        if (i3 != 1 && i3 != 2) {
            if (i3 != 3) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            return obj;
        }
        str = (String) c05261.L$0;
        b.b(obj);
        c05261.L$0 = SpillingKt.nullOutSpilledVariable(str);
        c05261.label = 3;
        Object adFromMap = getAdFromMap(str, c05261);
        return adFromMap == coroutine_suspended ? coroutine_suspended : adFromMap;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getLinkIdFromSubSlotId(@NotNull String str, @NotNull Continuation<? super String> continuation) {
        C05281 c05281;
        if (continuation instanceof C05281) {
            c05281 = (C05281) continuation;
            int i2 = c05281.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05281.label = i2 - Integer.MIN_VALUE;
            } else {
                c05281 = new C05281(continuation);
            }
        } else {
            c05281 = new C05281(continuation);
        }
        Object adFromMap = c05281.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05281.label;
        if (i3 == 0) {
            b.b(adFromMap);
            c05281.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c05281.label = 1;
            adFromMap = getAdFromMap(str, c05281);
            if (adFromMap == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(adFromMap);
        }
        Object obj = (CmsAd) adFromMap;
        if (obj instanceof InnerBaseAd) {
            return ((InnerBaseAd) obj).getLinkedId();
        }
        return null;
    }

    @NotNull
    public final String getTAG() {
        return TAG;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object hasAdInCache(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        C05291 c05291;
        if (continuation instanceof C05291) {
            c05291 = (C05291) continuation;
            int i2 = c05291.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05291.label = i2 - Integer.MIN_VALUE;
            } else {
                c05291 = new C05291(continuation);
            }
        } else {
            c05291 = new C05291(continuation);
        }
        Object adFromMap = c05291.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05291.label;
        if (i3 == 0) {
            b.b(adFromMap);
            c05291.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c05291.label = 1;
            adFromMap = getAdFromMap(str, c05291);
            if (adFromMap == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(adFromMap);
        }
        return Boxing.boxBoolean(adFromMap != null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0075, code lost:
    
        if (r5.removeAdFromMap(r6, r0) == r7) goto L22;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object removeAdFromMap(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.cms.ad.sdk.cache.SubSlotCacheManager.C05311
            if (r0 == 0) goto L13
            r0 = r7
            com.cms.ad.sdk.cache.SubSlotCacheManager$removeAdFromMap$1 r0 = (com.cms.ad.sdk.cache.SubSlotCacheManager.C05311) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.cms.ad.sdk.cache.SubSlotCacheManager$removeAdFromMap$1 r0 = new com.cms.ad.sdk.cache.SubSlotCacheManager$removeAdFromMap$1
            r0.<init>(r7)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r7 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L45
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.b.b(r5)
            goto L78
        L31:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r5)
            return r4
        L37:
            java.lang.Object r6 = r0.L$1
            kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
            java.lang.Object r1 = r0.L$0
            java.lang.String r1 = (java.lang.String) r1
            kotlin.b.b(r5)
            r5 = r6
            r6 = r1
            goto L5a
        L45:
            kotlin.b.b(r5)
            kotlinx.coroutines.sync.Mutex r5 = com.cms.ad.sdk.cache.SubSlotCacheManager.mutexCache
            r0.L$0 = r6
            r0.L$1 = r5
            r1 = 0
            r0.I$0 = r1
            r0.label = r3
            java.lang.Object r1 = r5.a(r0)
            if (r1 != r7) goto L5a
            goto L77
        L5a:
            java.util.Map<java.lang.String, com.cms.ad.sdk.api.CmsAd> r1 = com.cms.ad.sdk.cache.SubSlotCacheManager.adCacheMap     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r1 = r1.remove(r6)     // Catch: java.lang.Throwable -> L7b
            com.cms.ad.sdk.api.CmsAd r1 = (com.cms.ad.sdk.api.CmsAd) r1     // Catch: java.lang.Throwable -> L7b
            r5.b(r4)
            com.cms.ad.sdk.cache.AdUnitCacheManager r5 = com.cms.ad.sdk.cache.AdUnitCacheManager.INSTANCE
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r1
            r0.L$1 = r4
            r0.label = r2
            java.lang.Object r5 = r5.removeAdFromMap(r6, r0)
            if (r5 != r7) goto L78
        L77:
            return r7
        L78:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        L7b:
            r6 = move-exception
            r5.b(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.cache.SubSlotCacheManager.removeAdFromMap(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object showAdCacheMap(@NotNull Continuation<? super Unit> continuation) {
        C05361 c05361;
        Mutex mutex;
        if (continuation instanceof C05361) {
            c05361 = (C05361) continuation;
            int i2 = c05361.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05361.label = i2 - Integer.MIN_VALUE;
            } else {
                c05361 = new C05361(continuation);
            }
        } else {
            c05361 = new C05361(continuation);
        }
        Object obj = c05361.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05361.label;
        if (i3 == 0) {
            b.b(obj);
            Mutex mutex2 = mutexCache;
            c05361.L$0 = mutex2;
            c05361.I$0 = 0;
            c05361.label = 1;
            if (mutex2.a(c05361) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mutex = (Mutex) c05361.L$0;
            b.b(obj);
        }
        try {
            Map mapP = kotlin.collections.b.p(adCacheMap);
            mutex.b(null);
            Logger.Companion companion = Logger.INSTANCE;
            String str = TAG;
            if (AdSdkCoreKt.getDebugLog()) {
                String strH = jl5.h("CmsAdSdk_", str);
                StringBuilder sb = new StringBuilder(" thread: ");
                sb.append(Thread.currentThread().getName());
                sb.append(' ');
                sb.append("cache subSlotMap= " + mapP);
                Log.i(strH, sb.toString());
            }
            return Unit.a;
        } catch (Throwable th) {
            mutex.b(null);
            throw th;
        }
    }

    public final void startAutoCheck() {
        xh5 xh5Var = autoCheckJob;
        if (xh5Var == null || !xh5Var.isActive()) {
            autoCheckJob = ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new C05371(null), 3);
        }
    }

    public final void stopAutoCheck() {
        xh5 xh5Var = autoCheckJob;
        if (xh5Var != null) {
            xh5Var.h(null);
        }
        autoCheckJob = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object updateGamDeliveryCpmFrom(@NotNull AdServiceConfig adServiceConfig, @NotNull Continuation<? super Unit> continuation) {
        C05381 c05381;
        Mutex mutex;
        if (continuation instanceof C05381) {
            c05381 = (C05381) continuation;
            int i2 = c05381.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05381.label = i2 - Integer.MIN_VALUE;
            } else {
                c05381 = new C05381(continuation);
            }
        } else {
            c05381 = new C05381(continuation);
        }
        Object obj = c05381.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05381.label;
        if (i3 == 0) {
            b.b(obj);
            mutex = mutexCache;
            c05381.L$0 = adServiceConfig;
            c05381.L$1 = mutex;
            c05381.I$0 = 0;
            c05381.label = 1;
            if (mutex.a(c05381) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex2 = (Mutex) c05381.L$1;
            AdServiceConfig adServiceConfig2 = (AdServiceConfig) c05381.L$0;
            b.b(obj);
            mutex = mutex2;
            adServiceConfig = adServiceConfig2;
        }
        try {
            for (Object obj2 : adCacheMap.values()) {
                InnerBaseAd innerBaseAd = obj2 instanceof InnerBaseAd ? (InnerBaseAd) obj2 : null;
                if (innerBaseAd != null) {
                    innerBaseAd.updateGamDeliveryCpmFrom$cms_ad_sdk_release(adServiceConfig);
                }
            }
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            mutex.b(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object requestSubSlotPointForCache(Continuation<? super Unit> continuation) {
        C05341 c05341;
        List<SubSlot> subSlots;
        Iterable iterable;
        Iterator it;
        int i2;
        if (continuation instanceof C05341) {
            c05341 = (C05341) continuation;
            int i3 = c05341.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c05341.label = i3 - Integer.MIN_VALUE;
            } else {
                c05341 = new C05341(continuation);
            }
        } else {
            c05341 = new C05341(continuation);
        }
        Object obj = c05341.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = c05341.label;
        if (i4 == 0) {
            b.b(obj);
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
        i2 = c05341.I$0;
        it = (Iterator) c05341.L$1;
        iterable = (Iterable) c05341.L$0;
        b.b(obj);
        while (it.hasNext()) {
            Object next = it.next();
            SubSlot subSlot = (SubSlot) next;
            SubSlotCacheManager subSlotCacheManager = INSTANCE;
            c05341.L$0 = SpillingKt.nullOutSpilledVariable(iterable);
            c05341.L$1 = it;
            c05341.L$2 = SpillingKt.nullOutSpilledVariable(next);
            c05341.L$3 = SpillingKt.nullOutSpilledVariable(subSlot);
            c05341.I$0 = i2;
            c05341.I$1 = 0;
            c05341.label = 1;
            if (subSlotCacheManager.requestSubSlotPointForCache(subSlot, c05341) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x010d  */
    /* JADX WARN: Code duplicated, block: B:54:0x010e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0127  */
    /* JADX WARN: Code duplicated, block: B:58:0x0128 A[Catch: all -> 0x0044, PHI: r1 r2 r5 r7 r13
      0x0128: PHI (r1v6 int) = (r1v5 int), (r1v14 int) binds: [B:56:0x0125, B:24:0x0060] A[DONT_GENERATE, DONT_INLINE]
      0x0128: PHI (r2v3 int) = (r2v2 int), (r2v10 int) binds: [B:56:0x0125, B:24:0x0060] A[DONT_GENERATE, DONT_INLINE]
      0x0128: PHI (r5v4 ??) = (r5v10 ??), (r5v11 ??) binds: [B:56:0x0125, B:24:0x0060] A[DONT_GENERATE, DONT_INLINE]
      0x0128: PHI (r7v6 com.cms.ad.sdk.serviceconfig.SubSlot) = (r7v5 com.cms.ad.sdk.serviceconfig.SubSlot), (r7v13 com.cms.ad.sdk.serviceconfig.SubSlot) binds: [B:56:0x0125, B:24:0x0060] A[DONT_GENERATE, DONT_INLINE]
      0x0128: PHI (r13v10 kotlinx.coroutines.sync.Mutex) = (r13v29 kotlinx.coroutines.sync.Mutex), (r13v22 kotlinx.coroutines.sync.Mutex) binds: [B:56:0x0125, B:24:0x0060] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0044, blocks: (B:16:0x003f, B:64:0x014b, B:58:0x0128, B:55:0x010f, B:51:0x00f5), top: B:71:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0142, code lost:
    
        if (r12.requestAdUnitForCache(r7, r0) == r14) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.cms.ad.sdk.serviceconfig.AdServiceConfig] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.cms.ad.sdk.cache.AdUnitCacheManager] */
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
    public final java.lang.Object checkCache(@org.jetbrains.annotations.NotNull java.lang.String r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instruction units count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.cache.SubSlotCacheManager.checkCache(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object requestAdUnitForCache(Continuation<? super Unit> continuation) {
        C05321 c05321;
        List<SubSlot> subSlots;
        Iterable iterable;
        Iterator it;
        int i2;
        if (continuation instanceof C05321) {
            c05321 = (C05321) continuation;
            int i3 = c05321.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c05321.label = i3 - Integer.MIN_VALUE;
            } else {
                c05321 = new C05321(continuation);
            }
        } else {
            c05321 = new C05321(continuation);
        }
        Object obj = c05321.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = c05321.label;
        if (i4 == 0) {
            b.b(obj);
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
        i2 = c05321.I$0;
        it = (Iterator) c05321.L$1;
        iterable = (Iterable) c05321.L$0;
        b.b(obj);
        while (it.hasNext()) {
            Object next = it.next();
            SubSlot subSlot = (SubSlot) next;
            SubSlotCacheManager subSlotCacheManager = INSTANCE;
            c05321.L$0 = SpillingKt.nullOutSpilledVariable(iterable);
            c05321.L$1 = it;
            c05321.L$2 = SpillingKt.nullOutSpilledVariable(next);
            c05321.L$3 = SpillingKt.nullOutSpilledVariable(subSlot);
            c05321.I$0 = i2;
            c05321.I$1 = 0;
            c05321.label = 1;
            if (subSlotCacheManager.requestAdUnitForCache(subSlot, c05321) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.a;
    }
}
