package com.cms.ad.sdk.cache;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.cms.ad.sdk.serviceconfig.SubSlot;
import com.cms.ad.sdk.serviceconfig.UnitConfig;
import com.cms.ad.sdk.strategy.CoroutineResult;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.abc;
import defpackage.as6;
import defpackage.cv9;
import defpackage.gn8;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.m55;
import defpackage.rv;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0011\u0010\u000fJ\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0012\u0010\u000fJ\u0018\u0010\u0013\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0013\u0010\u000fJ\u0018\u0010\u0014\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0014\u0010\u000fJ \u0010\u0017\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u001b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0019H\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010 J \u0010#\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!H\u0086@¢\u0006\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020\u000b8\u0006X\u0086D¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R&\u0010+\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/cms/ad/sdk/cache/AdUnitStatusManager;", "", "<init>", "()V", "", "printCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;", "adServiceConfig", "updateCacheStatus", "(Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "", "isShareAdUnit", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getAdUnitShareSubSlotId", "isLoading", "updateLoading", "updateIdle", "Lcom/cms/ad/sdk/strategy/CoroutineResult$Failure;", "fail", "updateFail", "(Ljava/lang/String;Lcom/cms/ad/sdk/strategy/CoroutineResult$Failure;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/cms/ad/sdk/strategy/CoroutineResult$Success;", "result", "updateSuccess", "(Ljava/lang/String;Lcom/cms/ad/sdk/strategy/CoroutineResult$Success;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcv9;", "Lcom/cms/ad/sdk/cache/AdUnitStatus;", "getAdUnitStatusFlow", "(Ljava/lang/String;)Lcv9;", "Lcom/cms/ad/sdk/cache/AdUnitLoadStatus;", NotificationCompat.CATEGORY_STATUS, "updateAdUnitStatus", "(Ljava/lang/String;Lcom/cms/ad/sdk/cache/AdUnitLoadStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "", "Las6;", "adCacheStatusMap", "Ljava/util/Map;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdUnitStatusManager {

    @NotNull
    public static final AdUnitStatusManager INSTANCE = new AdUnitStatusManager();

    @NotNull
    private static final String TAG = "AdUnitStatusManager";

    @NotNull
    private static final Map<String, as6> adCacheStatusMap = new LinkedHashMap();

    @NotNull
    private static final Mutex mutex = rv.a();

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitStatusManager$getAdUnitShareSubSlotId$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitStatusManager", f = "AdUnitStatusManager.kt", i = {0, 0, 0}, l = {175}, m = "getAdUnitShareSubSlotId", n = {HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {176}, s = {"L$0", "L$1", "I$0"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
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
            return AdUnitStatusManager.this.getAdUnitShareSubSlotId(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitStatusManager$isLoading$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitStatusManager", f = "AdUnitStatusManager.kt", i = {0, 0, 0}, l = {175}, m = "isLoading", n = {HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {176}, s = {"L$0", "L$1", "I$0"}, v = 2)
    public static final class C05061 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05061(Continuation<? super C05061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitStatusManager.this.isLoading(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitStatusManager$isShareAdUnit$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitStatusManager", f = "AdUnitStatusManager.kt", i = {0, 0, 0}, l = {175}, m = "isShareAdUnit", n = {HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {176}, s = {"L$0", "L$1", "I$0"}, v = 2)
    public static final class C05071 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05071(Continuation<? super C05071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitStatusManager.this.isShareAdUnit(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitStatusManager$printCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitStatusManager", f = "AdUnitStatusManager.kt", i = {0, 0}, l = {175}, m = "printCache", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {176}, s = {"L$0", "I$0"}, v = 2)
    public static final class C05081 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C05081(Continuation<? super C05081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitStatusManager.this.printCache(this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitStatusManager$updateAdUnitStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitStatusManager", f = "AdUnitStatusManager.kt", i = {0, 0, 0, 0}, l = {175}, m = "updateAdUnitStatus", n = {HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, NotificationCompat.CATEGORY_STATUS, "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {176}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
    public static final class C05091 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C05091(Continuation<? super C05091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitStatusManager.this.updateAdUnitStatus(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitStatusManager$updateCacheStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitStatusManager", f = "AdUnitStatusManager.kt", i = {0, 0, 0}, l = {175}, m = "updateCacheStatus", n = {"adServiceConfig", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {176}, s = {"L$0", "L$1", "I$0"}, v = 2)
    public static final class C05101 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05101(Continuation<? super C05101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitStatusManager.this.updateCacheStatus(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitStatusManager$updateFail$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitStatusManager", f = "AdUnitStatusManager.kt", i = {0, 0, 0, 0}, l = {178}, m = "updateFail", n = {HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "fail", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {179}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
    public static final class C05111 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C05111(Continuation<? super C05111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitStatusManager.this.updateFail(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitStatusManager$updateIdle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitStatusManager", f = "AdUnitStatusManager.kt", i = {0, 0, 0}, l = {175}, m = "updateIdle", n = {HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {176}, s = {"L$0", "L$1", "I$0"}, v = 2)
    public static final class C05121 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05121(Continuation<? super C05121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitStatusManager.this.updateIdle(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitStatusManager$updateLoading$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitStatusManager", f = "AdUnitStatusManager.kt", i = {0, 0, 0}, l = {175}, m = "updateLoading", n = {HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {176}, s = {"L$0", "L$1", "I$0"}, v = 2)
    public static final class C05131 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05131(Continuation<? super C05131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitStatusManager.this.updateLoading(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.AdUnitStatusManager$updateSuccess$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.AdUnitStatusManager", f = "AdUnitStatusManager.kt", i = {0, 0, 0, 0}, l = {178}, m = "updateSuccess", n = {HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "result", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {179}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
    public static final class C05141 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C05141(Continuation<? super C05141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitStatusManager.this.updateSuccess(null, null, this);
        }
    }

    private AdUnitStatusManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object printCache(Continuation<? super Unit> continuation) {
        C05081 c05081;
        Mutex mutex2;
        if (continuation instanceof C05081) {
            c05081 = (C05081) continuation;
            int i2 = c05081.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05081.label = i2 - Integer.MIN_VALUE;
            } else {
                c05081 = new C05081(continuation);
            }
        } else {
            c05081 = new C05081(continuation);
        }
        Object obj = c05081.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05081.label;
        if (i3 == 0) {
            b.b(obj);
            Mutex mutex3 = mutex;
            c05081.L$0 = mutex3;
            c05081.I$0 = 0;
            c05081.label = 1;
            if (mutex3.a(c05081) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex2 = mutex3;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mutex2 = (Mutex) c05081.L$0;
            b.b(obj);
        }
        try {
            Logger.Companion companion = Logger.INSTANCE;
            String str = TAG;
            if (AdSdkCoreKt.getDebugLog()) {
                StringBuilder sb = new StringBuilder(" thread: ");
                sb.append(Thread.currentThread().getName());
                sb.append(' ');
                sb.append("当前广告单元数量: " + adCacheStatusMap.size());
                Log.i("CmsAdSdk_" + str, sb.toString());
            }
            for (Map.Entry<String, as6> entry : adCacheStatusMap.entrySet()) {
                String key = entry.getKey();
                as6 value = entry.getValue();
                Logger.Companion companion2 = Logger.INSTANCE;
                String str2 = TAG;
                if (AdSdkCoreKt.getDebugLog()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(" thread: ");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(' ');
                    sb2.append("广告单元: " + key + ", 状态: " + ((f0) value).getValue());
                    Log.i("CmsAdSdk_" + str2, sb2.toString());
                }
            }
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            mutex2.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getAdUnitShareSubSlotId(@NotNull String str, @NotNull Continuation<? super List<String>> continuation) {
        AnonymousClass1 anonymousClass1;
        Mutex mutex2;
        List<String> subSlots;
        AdUnitStatus adUnitStatus;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            b.b(obj);
            mutex2 = mutex;
            anonymousClass1.L$0 = str;
            anonymousClass1.L$1 = mutex2;
            anonymousClass1.I$0 = 0;
            anonymousClass1.label = 1;
            if (mutex2.a(anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex3 = (Mutex) anonymousClass1.L$1;
            String str2 = (String) anonymousClass1.L$0;
            b.b(obj);
            mutex2 = mutex3;
            str = str2;
        }
        try {
            as6 as6Var = adCacheStatusMap.get(str);
            if (as6Var == null || (adUnitStatus = (AdUnitStatus) ((f0) as6Var).getValue()) == null || (subSlots = adUnitStatus.getSubSlots()) == null) {
                subSlots = EmptyList.INSTANCE;
            }
            return subSlots;
        } finally {
            mutex2.b(null);
        }
    }

    @Nullable
    public final cv9 getAdUnitStatusFlow(@NotNull String adUnitId) {
        adUnitId.getClass();
        as6 as6Var = adCacheStatusMap.get(adUnitId);
        if (as6Var != null) {
            return new gn8(as6Var);
        }
        return null;
    }

    @NotNull
    public final String getTAG() {
        return TAG;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object isLoading(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        C05061 c05061;
        Mutex mutex2;
        AdUnitStatus adUnitStatus;
        if (continuation instanceof C05061) {
            c05061 = (C05061) continuation;
            int i2 = c05061.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05061.label = i2 - Integer.MIN_VALUE;
            } else {
                c05061 = new C05061(continuation);
            }
        } else {
            c05061 = new C05061(continuation);
        }
        Object obj = c05061.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05061.label;
        if (i3 == 0) {
            b.b(obj);
            mutex2 = mutex;
            c05061.L$0 = str;
            c05061.L$1 = mutex2;
            c05061.I$0 = 0;
            c05061.label = 1;
            if (mutex2.a(c05061) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex3 = (Mutex) c05061.L$1;
            String str2 = (String) c05061.L$0;
            b.b(obj);
            mutex2 = mutex3;
            str = str2;
        }
        try {
            as6 as6Var = adCacheStatusMap.get(str);
            return Boxing.boxBoolean(((as6Var == null || (adUnitStatus = (AdUnitStatus) ((f0) as6Var).getValue()) == null) ? null : adUnitStatus.getStatus()) instanceof AdUnitLoadStatus.Loading);
        } finally {
            mutex2.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object isShareAdUnit(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        C05071 c05071;
        Mutex mutex2;
        AdUnitStatus adUnitStatus;
        if (continuation instanceof C05071) {
            c05071 = (C05071) continuation;
            int i2 = c05071.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05071.label = i2 - Integer.MIN_VALUE;
            } else {
                c05071 = new C05071(continuation);
            }
        } else {
            c05071 = new C05071(continuation);
        }
        Object obj = c05071.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05071.label;
        boolean zIsSharedUnitId = false;
        if (i3 == 0) {
            b.b(obj);
            mutex2 = mutex;
            c05071.L$0 = str;
            c05071.L$1 = mutex2;
            c05071.I$0 = 0;
            c05071.label = 1;
            if (mutex2.a(c05071) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex3 = (Mutex) c05071.L$1;
            String str2 = (String) c05071.L$0;
            b.b(obj);
            mutex2 = mutex3;
            str = str2;
        }
        try {
            as6 as6Var = adCacheStatusMap.get(str);
            if (as6Var != null && (adUnitStatus = (AdUnitStatus) ((f0) as6Var).getValue()) != null) {
                zIsSharedUnitId = adUnitStatus.isSharedUnitId();
            }
            return Boxing.boxBoolean(zIsSharedUnitId);
        } finally {
            mutex2.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Nullable
    public final Object updateAdUnitStatus(@NotNull String str, @NotNull AdUnitLoadStatus adUnitLoadStatus, @NotNull Continuation<? super Unit> continuation) {
        C05091 c05091;
        Mutex mutex2;
        if (continuation instanceof C05091) {
            c05091 = (C05091) continuation;
            int i2 = c05091.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05091.label = i2 - Integer.MIN_VALUE;
            } else {
                c05091 = new C05091(continuation);
            }
        } else {
            c05091 = new C05091(continuation);
        }
        Object obj = c05091.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05091.label;
        if (i3 == 0) {
            b.b(obj);
            mutex2 = mutex;
            c05091.L$0 = str;
            c05091.L$1 = adUnitLoadStatus;
            c05091.L$2 = mutex2;
            c05091.I$0 = 0;
            c05091.label = 1;
            if (mutex2.a(c05091) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex3 = (Mutex) c05091.L$2;
            adUnitLoadStatus = (AdUnitLoadStatus) c05091.L$1;
            String str2 = (String) c05091.L$0;
            b.b(obj);
            mutex2 = mutex3;
            str = str2;
        }
        AdUnitLoadStatus adUnitLoadStatus2 = adUnitLoadStatus;
        try {
            as6 as6Var = adCacheStatusMap.get(str);
            if (as6Var != null) {
                AdUnitStatus adUnitStatus = (AdUnitStatus) ((f0) as6Var).getValue();
                AdUnitStatus adUnitStatus2 = new AdUnitStatus(adUnitStatus.getAdUnitId(), adUnitLoadStatus2, null, 4, null);
                adUnitStatus2.getSubSlots().addAll(adUnitStatus.getSubSlots());
                ((f0) as6Var).k(null, adUnitStatus2);
                Logger.Companion companion = Logger.INSTANCE;
                String str3 = TAG;
                if (AdSdkCoreKt.getDebugLog()) {
                    StringBuilder sb = new StringBuilder(" thread: ");
                    sb.append(Thread.currentThread().getName());
                    sb.append(' ');
                    sb.append("updateAdUnitStatus: " + str + " -> " + adUnitLoadStatus2);
                    Log.i("CmsAdSdk_" + str3, sb.toString());
                }
            } else {
                Logger.Companion companion2 = Logger.INSTANCE;
                String str4 = TAG;
                if (AdSdkCoreKt.getDebugLog()) {
                    StringBuilder sb2 = new StringBuilder(" thread: ");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(' ');
                    sb2.append("updateAdUnitStatus: 广告单元 " + str + " 不存在，无法更新状态");
                    Log.e("CmsAdSdk_" + str4, sb2.toString());
                }
            }
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            mutex2.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List] */
    @Nullable
    public final Object updateCacheStatus(@NotNull AdServiceConfig adServiceConfig, @NotNull Continuation<? super Unit> continuation) {
        C05101 c05101;
        Mutex mutex2;
        ?? arrayList;
        if (continuation instanceof C05101) {
            c05101 = (C05101) continuation;
            int i2 = c05101.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05101.label = i2 - Integer.MIN_VALUE;
            } else {
                c05101 = new C05101(continuation);
            }
        } else {
            c05101 = new C05101(continuation);
        }
        Object obj = c05101.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05101.label;
        if (i3 == 0) {
            b.b(obj);
            mutex2 = mutex;
            c05101.L$0 = adServiceConfig;
            c05101.L$1 = mutex2;
            c05101.I$0 = 0;
            c05101.label = 1;
            if (mutex2.a(c05101) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex3 = (Mutex) c05101.L$1;
            AdServiceConfig adServiceConfig2 = (AdServiceConfig) c05101.L$0;
            b.b(obj);
            mutex2 = mutex3;
            adServiceConfig = adServiceConfig2;
        }
        try {
            for (SubSlot subSlot : adServiceConfig.getSubSlots()) {
                for (UnitConfig unitConfig : subSlot.getAdUnitList()) {
                    Map<String, as6> map = adCacheStatusMap;
                    String adUnitId = unitConfig.getAdUnitId();
                    as6 as6VarD = map.get(adUnitId);
                    if (as6VarD == null) {
                        as6VarD = abc.d(new AdUnitStatus(unitConfig.getAdUnitId(), null, null, 6, null));
                        map.put(adUnitId, as6VarD);
                    }
                    as6 as6Var = as6VarD;
                    AdUnitStatus adUnitStatus = (AdUnitStatus) ((f0) as6Var).getValue();
                    if (adUnitStatus.getSubSlots().contains(subSlot.getSubSlotId())) {
                        arrayList = adUnitStatus.getSubSlots();
                    } else {
                        arrayList = new ArrayList();
                        arrayList.addAll(adUnitStatus.getSubSlots());
                        arrayList.add(subSlot.getSubSlotId());
                    }
                    AdUnitStatus adUnitStatus2 = new AdUnitStatus(adUnitStatus.getAdUnitId(), adUnitStatus.getStatus(), null, 4, null);
                    adUnitStatus2.getSubSlots().clear();
                    adUnitStatus2.getSubSlots().addAll((Collection) arrayList);
                    ((f0) as6Var).k(null, adUnitStatus2);
                }
            }
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            mutex2.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Nullable
    public final Object updateFail(@NotNull String str, @NotNull CoroutineResult.Failure failure, @NotNull Continuation<? super Unit> continuation) {
        C05111 c05111;
        Mutex mutex2;
        CoroutineResult.Failure failure2;
        String str2 = str;
        if (continuation instanceof C05111) {
            c05111 = (C05111) continuation;
            int i2 = c05111.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05111.label = i2 - Integer.MIN_VALUE;
            } else {
                c05111 = new C05111(continuation);
            }
        } else {
            c05111 = new C05111(continuation);
        }
        Object obj = c05111.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05111.label;
        if (i3 == 0) {
            b.b(obj);
            Logger.Companion companion = Logger.INSTANCE;
            String str3 = TAG;
            if (AdSdkCoreKt.getDebugLog()) {
                String strH = jl5.h("CmsAdSdk_", str3);
                StringBuilder sb = new StringBuilder(" thread: ");
                sb.append(Thread.currentThread().getName());
                sb.append(' ');
                sb.append("updateFail: " + str2);
                Log.i(strH, sb.toString());
            }
            mutex2 = mutex;
            c05111.L$0 = str2;
            c05111.L$1 = failure;
            c05111.L$2 = mutex2;
            c05111.I$0 = 0;
            c05111.label = 1;
            if (mutex2.a(c05111) == coroutine_suspended) {
                return coroutine_suspended;
            }
            failure2 = failure;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex3 = (Mutex) c05111.L$2;
            failure2 = (CoroutineResult.Failure) c05111.L$1;
            String str4 = (String) c05111.L$0;
            b.b(obj);
            mutex2 = mutex3;
            str2 = str4;
        }
        try {
            as6 as6Var = adCacheStatusMap.get(str2);
            if (as6Var != null) {
                AdUnitStatus adUnitStatus = (AdUnitStatus) ((f0) as6Var).getValue();
                AdUnitStatus adUnitStatus2 = new AdUnitStatus(adUnitStatus.getAdUnitId(), new AdUnitLoadStatus.Fail(failure2), null, 4, null);
                adUnitStatus2.getSubSlots().addAll(adUnitStatus.getSubSlots());
                Logger.Companion companion2 = Logger.INSTANCE;
                String str5 = TAG;
                if (AdSdkCoreKt.getDebugLog()) {
                    StringBuilder sb2 = new StringBuilder(" thread: ");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(' ');
                    sb2.append("updatevalue: " + str2 + ", subSlots: " + adUnitStatus2.getSubSlots());
                    Log.i("CmsAdSdk_" + str5, sb2.toString());
                }
                ((f0) as6Var).k(null, adUnitStatus2);
                Unit unit = Unit.a;
            }
            return Unit.a;
        } finally {
            mutex2.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object updateIdle(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        C05121 c05121;
        Mutex mutex2;
        if (continuation instanceof C05121) {
            c05121 = (C05121) continuation;
            int i2 = c05121.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05121.label = i2 - Integer.MIN_VALUE;
            } else {
                c05121 = new C05121(continuation);
            }
        } else {
            c05121 = new C05121(continuation);
        }
        Object obj = c05121.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05121.label;
        if (i3 == 0) {
            b.b(obj);
            mutex2 = mutex;
            c05121.L$0 = str;
            c05121.L$1 = mutex2;
            c05121.I$0 = 0;
            c05121.label = 1;
            if (mutex2.a(c05121) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex3 = (Mutex) c05121.L$1;
            String str2 = (String) c05121.L$0;
            b.b(obj);
            mutex2 = mutex3;
            str = str2;
        }
        try {
            as6 as6Var = adCacheStatusMap.get(str);
            if (as6Var != null) {
                AdUnitStatus adUnitStatus = (AdUnitStatus) ((f0) as6Var).getValue();
                AdUnitStatus adUnitStatus2 = new AdUnitStatus(adUnitStatus.getAdUnitId(), AdUnitLoadStatus.Idle.INSTANCE, null, 4, null);
                adUnitStatus2.getSubSlots().addAll(adUnitStatus.getSubSlots());
                ((f0) as6Var).k(null, adUnitStatus2);
                Unit unit = Unit.a;
            }
            mutex2.b(null);
            Logger.Companion companion = Logger.INSTANCE;
            String str3 = TAG;
            if (AdSdkCoreKt.getDebugLog()) {
                String strH = jl5.h("CmsAdSdk_", str3);
                StringBuilder sb = new StringBuilder(" thread: ");
                sb.append(Thread.currentThread().getName());
                sb.append(' ');
                sb.append("updateIdle: " + str);
                Log.i(strH, sb.toString());
            }
            return Unit.a;
        } catch (Throwable th) {
            mutex2.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object updateLoading(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        C05131 c05131;
        Mutex mutex2;
        if (continuation instanceof C05131) {
            c05131 = (C05131) continuation;
            int i2 = c05131.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05131.label = i2 - Integer.MIN_VALUE;
            } else {
                c05131 = new C05131(continuation);
            }
        } else {
            c05131 = new C05131(continuation);
        }
        Object obj = c05131.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05131.label;
        if (i3 == 0) {
            b.b(obj);
            mutex2 = mutex;
            c05131.L$0 = str;
            c05131.L$1 = mutex2;
            c05131.I$0 = 0;
            c05131.label = 1;
            if (mutex2.a(c05131) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex3 = (Mutex) c05131.L$1;
            String str2 = (String) c05131.L$0;
            b.b(obj);
            mutex2 = mutex3;
            str = str2;
        }
        try {
            as6 as6Var = adCacheStatusMap.get(str);
            if (as6Var != null) {
                AdUnitStatus adUnitStatus = (AdUnitStatus) ((f0) as6Var).getValue();
                AdUnitStatus adUnitStatus2 = new AdUnitStatus(adUnitStatus.getAdUnitId(), AdUnitLoadStatus.Loading.INSTANCE, null, 4, null);
                adUnitStatus2.getSubSlots().addAll(adUnitStatus.getSubSlots());
                ((f0) as6Var).k(null, adUnitStatus2);
                Unit unit = Unit.a;
            }
            mutex2.b(null);
            Logger.Companion companion = Logger.INSTANCE;
            String str3 = TAG;
            if (AdSdkCoreKt.getDebugLog()) {
                String strH = jl5.h("CmsAdSdk_", str3);
                StringBuilder sb = new StringBuilder(" thread: ");
                sb.append(Thread.currentThread().getName());
                sb.append(' ');
                sb.append("updateLoading: " + str);
                Log.i(strH, sb.toString());
            }
            return Unit.a;
        } catch (Throwable th) {
            mutex2.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Nullable
    public final Object updateSuccess(@NotNull String str, @NotNull CoroutineResult.Success<?> success, @NotNull Continuation<? super Unit> continuation) {
        C05141 c05141;
        Mutex mutex2;
        CoroutineResult.Success<?> success2;
        String str2 = str;
        if (continuation instanceof C05141) {
            c05141 = (C05141) continuation;
            int i2 = c05141.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05141.label = i2 - Integer.MIN_VALUE;
            } else {
                c05141 = new C05141(continuation);
            }
        } else {
            c05141 = new C05141(continuation);
        }
        Object obj = c05141.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05141.label;
        if (i3 == 0) {
            b.b(obj);
            Logger.Companion companion = Logger.INSTANCE;
            String str3 = TAG;
            if (AdSdkCoreKt.getDebugLog()) {
                String strH = jl5.h("CmsAdSdk_", str3);
                StringBuilder sb = new StringBuilder(" thread: ");
                sb.append(Thread.currentThread().getName());
                sb.append(' ');
                sb.append("updateSuccess: " + str2);
                Log.i(strH, sb.toString());
            }
            mutex2 = mutex;
            c05141.L$0 = str2;
            c05141.L$1 = success;
            c05141.L$2 = mutex2;
            c05141.I$0 = 0;
            c05141.label = 1;
            if (mutex2.a(c05141) == coroutine_suspended) {
                return coroutine_suspended;
            }
            success2 = success;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex3 = (Mutex) c05141.L$2;
            success2 = (CoroutineResult.Success) c05141.L$1;
            String str4 = (String) c05141.L$0;
            b.b(obj);
            mutex2 = mutex3;
            str2 = str4;
        }
        try {
            as6 as6Var = adCacheStatusMap.get(str2);
            if (as6Var != null) {
                AdUnitStatus adUnitStatus = (AdUnitStatus) ((f0) as6Var).getValue();
                AdUnitStatus adUnitStatus2 = new AdUnitStatus(adUnitStatus.getAdUnitId(), new AdUnitLoadStatus.Success(success2), null, 4, null);
                adUnitStatus2.getSubSlots().addAll(adUnitStatus.getSubSlots());
                Logger.Companion companion2 = Logger.INSTANCE;
                String str5 = TAG;
                if (AdSdkCoreKt.getDebugLog()) {
                    StringBuilder sb2 = new StringBuilder(" thread: ");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(' ');
                    sb2.append("updatevalue: " + str2 + ", subSlots: " + adUnitStatus2.getSubSlots());
                    Log.i("CmsAdSdk_" + str5, sb2.toString());
                }
                ((f0) as6Var).k(null, adUnitStatus2);
                Unit unit = Unit.a;
            }
            return Unit.a;
        } finally {
            mutex2.b(null);
        }
    }
}
