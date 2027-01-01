package com.cms.ad.sdk.cache;

import android.util.Log;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0011J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0018J\u001e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0018J\u001e\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u000f2\b\b\u0002\u0010\u001a\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\u001eJ\u0016\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/cms/ad/sdk/cache/SubSlotAdStatusManager;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "adCacheStatusMap", "", "Lcom/cms/ad/sdk/cache/SubSlotAdStatus;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "SPLIT_S", "updateSubSlotIdLoading", "", "subSlotId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSubSlotIdShow", "isShowing", "", "isLoading", "removeSubSlotIdStatus", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "printCache", "pre", "isAdUnitShare", "subSlot", "Lcom/cms/ad/sdk/serviceconfig/SubSlot;", "(Lcom/cms/ad/sdk/serviceconfig/SubSlot;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAdUnitShareSubSlotShow", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SubSlotAdStatusManager {

    @NotNull
    public static final String SPLIT_S = "#";

    @NotNull
    public static final SubSlotAdStatusManager INSTANCE = new SubSlotAdStatusManager();

    @NotNull
    private static final String TAG = "SubSlotAdStatusManager";

    @NotNull
    private static final Map<String, SubSlotAdStatus> adCacheStatusMap = new LinkedHashMap();

    @NotNull
    private static final Mutex mutex = rv.a();

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotAdStatusManager$isAdUnitShare$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotAdStatusManager", f = "SubSlotAdStatusManager.kt", i = {0, 0, 0, 0, 0, 0}, l = {98}, m = "isAdUnitShare", n = {"subSlot", "$this$firstOrNull$iv", "element$iv", "it", "$i$f$firstOrNull", "$i$a$-firstOrNull-SubSlotAdStatusManager$isAdUnitShare$list$1"}, nl = {112}, s = {"L$0", "L$1", "L$3", "L$4", "I$0", "I$1"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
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
            return SubSlotAdStatusManager.this.isAdUnitShare(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotAdStatusManager$isAdUnitShareSubSlotShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotAdStatusManager", f = "SubSlotAdStatusManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {103, 105, 106}, m = "isAdUnitShareSubSlotShow", n = {"subSlot", "$this$filter$iv", "$this$filterTo$iv$iv", "destination$iv$iv", "element$iv$iv", "it", "$i$f$filter", "$i$f$filterTo", "$i$a$-filter-SubSlotAdStatusManager$isAdUnitShareSubSlotShow$list$1", "subSlot", "list", "$this$forEach$iv", "element$iv", "unitConfig", "$i$f$forEach", "$i$a$-forEach-SubSlotAdStatusManager$isAdUnitShareSubSlotShow$2", "subSlot", "list", "$this$forEach$iv", "element$iv", "unitConfig", "shareSubSlotIdList", "$this$firstOrNull$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-SubSlotAdStatusManager$isAdUnitShareSubSlotShow$2", "$i$f$firstOrNull", "$i$a$-firstOrNull-SubSlotAdStatusManager$isAdUnitShareSubSlotShow$2$showingSlotId$1"}, nl = {113, 106, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$4", "L$5", "I$0", "I$1", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3"}, v = 2)
    public static final class C05151 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$10;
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

        public C05151(Continuation<? super C05151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotAdStatusManager.this.isAdUnitShareSubSlotShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotAdStatusManager$isLoading$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotAdStatusManager", f = "SubSlotAdStatusManager.kt", i = {0, 0, 0}, l = {Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, m = "isLoading", n = {"subSlotId", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE}, s = {"L$0", "L$1", "I$0"}, v = 2)
    public static final class C05161 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05161(Continuation<? super C05161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotAdStatusManager.this.isLoading(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotAdStatusManager$isLoading$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotAdStatusManager", f = "SubSlotAdStatusManager.kt", i = {0, 0, 0, 0}, l = {Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, m = "isLoading", n = {"subSlotId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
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
            return SubSlotAdStatusManager.this.isLoading(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotAdStatusManager$isShowing$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotAdStatusManager", f = "SubSlotAdStatusManager.kt", i = {0, 0, 0}, l = {Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, m = "isShowing", n = {"subSlotId", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE}, s = {"L$0", "L$1", "I$0"}, v = 2)
    public static final class C05171 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05171(Continuation<? super C05171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotAdStatusManager.this.isShowing(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotAdStatusManager$printCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotAdStatusManager", f = "SubSlotAdStatusManager.kt", i = {0, 0, 0}, l = {Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, m = "printCache", n = {"pre", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE}, s = {"L$0", "L$1", "I$0"}, v = 2)
    public static final class C05181 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05181(Continuation<? super C05181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotAdStatusManager.this.printCache(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotAdStatusManager$removeSubSlotIdStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotAdStatusManager", f = "SubSlotAdStatusManager.kt", i = {0, 0, 0}, l = {Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, m = "removeSubSlotIdStatus", n = {"subSlotId", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE}, s = {"L$0", "L$1", "I$0"}, v = 2)
    public static final class C05191 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05191(Continuation<? super C05191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotAdStatusManager.this.removeSubSlotIdStatus(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotAdStatusManager$removeSubSlotIdStatus$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotAdStatusManager", f = "SubSlotAdStatusManager.kt", i = {0, 0, 0, 0}, l = {Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, m = "removeSubSlotIdStatus", n = {"subSlotId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
    public static final class C05203 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C05203(Continuation<? super C05203> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotAdStatusManager.this.removeSubSlotIdStatus(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotAdStatusManager$updateSubSlotIdLoading$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotAdStatusManager", f = "SubSlotAdStatusManager.kt", i = {0, 0, 0}, l = {Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, m = "updateSubSlotIdLoading", n = {"subSlotId", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE}, s = {"L$0", "L$1", "I$0"}, v = 2)
    public static final class C05211 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05211(Continuation<? super C05211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotAdStatusManager.this.updateSubSlotIdLoading(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotAdStatusManager$updateSubSlotIdLoading$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotAdStatusManager", f = "SubSlotAdStatusManager.kt", i = {0, 0, 0, 0}, l = {Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, m = "updateSubSlotIdLoading", n = {"subSlotId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
    public static final class C05223 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C05223(Continuation<? super C05223> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotAdStatusManager.this.updateSubSlotIdLoading(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.cache.SubSlotAdStatusManager$updateSubSlotIdShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.cache.SubSlotAdStatusManager", f = "SubSlotAdStatusManager.kt", i = {0, 0, 0}, l = {Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, m = "updateSubSlotIdShow", n = {"subSlotId", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE}, s = {"L$0", "L$1", "I$0"}, v = 2)
    public static final class C05231 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05231(Continuation<? super C05231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubSlotAdStatusManager.this.updateSubSlotIdShow(null, this);
        }
    }

    private SubSlotAdStatusManager() {
    }

    public static /* synthetic */ Object printCache$default(SubSlotAdStatusManager subSlotAdStatusManager, String str, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        return subSlotAdStatusManager.printCache(str, continuation);
    }

    @NotNull
    public final String getTAG() {
        return TAG;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    /* JADX WARN: Code duplicated, block: B:19:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x008b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0097  */
    /* JADX WARN: Code duplicated, block: B:24:0x0099  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x008b -> B:21:0x008f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object isAdUnitShare(@org.jetbrains.annotations.NotNull com.cms.ad.sdk.serviceconfig.SubSlot r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.cms.ad.sdk.cache.SubSlotAdStatusManager.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r14
            com.cms.ad.sdk.cache.SubSlotAdStatusManager$isAdUnitShare$1 r0 = (com.cms.ad.sdk.cache.SubSlotAdStatusManager.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.cms.ad.sdk.cache.SubSlotAdStatusManager$isAdUnitShare$1 r0 = new com.cms.ad.sdk.cache.SubSlotAdStatusManager$isAdUnitShare$1
            r0.<init>(r14)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r14 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 0
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L45
            if (r1 != r4) goto L3f
            int r13 = r0.I$0
            java.lang.Object r1 = r0.L$4
            com.cms.ad.sdk.serviceconfig.UnitConfig r1 = (com.cms.ad.sdk.serviceconfig.UnitConfig) r1
            java.lang.Object r1 = r0.L$3
            java.lang.Object r5 = r0.L$2
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r6 = r0.L$1
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.lang.Object r7 = r0.L$0
            com.cms.ad.sdk.serviceconfig.SubSlot r7 = (com.cms.ad.sdk.serviceconfig.SubSlot) r7
            kotlin.b.b(r12)
            goto L8f
        L3f:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r12)
            return r2
        L45:
            kotlin.b.b(r12)
            java.util.List r12 = r13.getAdUnitList()
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r1 = r12.iterator()
            r6 = r12
            r5 = r1
            r12 = r3
        L55:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L9c
            java.lang.Object r1 = r5.next()
            r7 = r1
            com.cms.ad.sdk.serviceconfig.UnitConfig r7 = (com.cms.ad.sdk.serviceconfig.UnitConfig) r7
            com.cms.ad.sdk.cache.AdUnitStatusManager r8 = com.cms.ad.sdk.cache.AdUnitStatusManager.INSTANCE
            java.lang.String r9 = r7.getAdUnitId()
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
            r0.L$0 = r10
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r10
            r0.L$2 = r5
            r0.L$3 = r1
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$4 = r7
            r0.I$0 = r12
            r0.I$1 = r3
            r0.label = r4
            java.lang.Object r7 = r8.isShareAdUnit(r9, r0)
            if (r7 != r14) goto L8b
            return r14
        L8b:
            r11 = r13
            r13 = r12
            r12 = r7
            r7 = r11
        L8f:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L99
            r2 = r1
            goto L9c
        L99:
            r12 = r13
            r13 = r7
            goto L55
        L9c:
            com.cms.ad.sdk.serviceconfig.UnitConfig r2 = (com.cms.ad.sdk.serviceconfig.UnitConfig) r2
            if (r2 == 0) goto La1
            r3 = r4
        La1:
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.cache.SubSlotAdStatusManager.isAdUnitShare(com.cms.ad.sdk.serviceconfig.SubSlot, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0141  */
    /* JADX WARN: Code duplicated, block: B:35:0x018a  */
    /* JADX WARN: Code duplicated, block: B:39:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:42:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:47:0x0213  */
    /* JADX WARN: Code duplicated, block: B:50:0x021a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0221  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x011b -> B:25:0x0120). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x01fb -> B:43:0x01fe). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0213 -> B:45:0x0206). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object isAdUnitShareSubSlotShow(@org.jetbrains.annotations.NotNull com.cms.ad.sdk.serviceconfig.SubSlot r22, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r23) {
        /*
            Method dump skipped, instruction units count: 558
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.cache.SubSlotAdStatusManager.isAdUnitShareSubSlotShow(com.cms.ad.sdk.serviceconfig.SubSlot, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object isLoading(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        C05161 c05161;
        Mutex mutex2;
        if (continuation instanceof C05161) {
            c05161 = (C05161) continuation;
            int i2 = c05161.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05161.label = i2 - Integer.MIN_VALUE;
            } else {
                c05161 = new C05161(continuation);
            }
        } else {
            c05161 = new C05161(continuation);
        }
        Object obj = c05161.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05161.label;
        if (i3 == 0) {
            b.b(obj);
            mutex2 = mutex;
            c05161.L$0 = str;
            c05161.L$1 = mutex2;
            c05161.I$0 = 0;
            c05161.label = 1;
            if (mutex2.a(c05161) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex3 = (Mutex) c05161.L$1;
            String str2 = (String) c05161.L$0;
            b.b(obj);
            mutex2 = mutex3;
            str = str2;
        }
        try {
            Map<String, SubSlotAdStatus> map = adCacheStatusMap;
            if (map.containsKey(str) && Intrinsics.b(map.get(str), SubSlotAdStatus.Loading.INSTANCE)) {
                Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                mutex2.b(null);
                return boolBoxBoolean;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, SubSlotAdStatus> entry : map.entrySet()) {
                if (Intrinsics.b(CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default(entry.getKey(), new String[]{SPLIT_S}, false, 0, 6, null)), str)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Boolean boolBoxBoolean2 = Boxing.boxBoolean(!linkedHashMap.isEmpty());
            mutex2.b(null);
            return boolBoxBoolean2;
        } catch (Throwable th) {
            mutex2.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object isShowing(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        C05171 c05171;
        Mutex mutex2;
        if (continuation instanceof C05171) {
            c05171 = (C05171) continuation;
            int i2 = c05171.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05171.label = i2 - Integer.MIN_VALUE;
            } else {
                c05171 = new C05171(continuation);
            }
        } else {
            c05171 = new C05171(continuation);
        }
        Object obj = c05171.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05171.label;
        boolean z = false;
        if (i3 == 0) {
            b.b(obj);
            mutex2 = mutex;
            c05171.L$0 = str;
            c05171.L$1 = mutex2;
            c05171.I$0 = 0;
            c05171.label = 1;
            if (mutex2.a(c05171) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex3 = (Mutex) c05171.L$1;
            String str2 = (String) c05171.L$0;
            b.b(obj);
            mutex2 = mutex3;
            str = str2;
        }
        try {
            Map<String, SubSlotAdStatus> map = adCacheStatusMap;
            if (map.containsKey(str) && Intrinsics.b(map.get(str), SubSlotAdStatus.Show.INSTANCE)) {
                z = true;
            }
            return Boxing.boxBoolean(z);
        } finally {
            mutex2.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Nullable
    public final Object printCache(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        C05181 c05181;
        Mutex mutex2;
        if (continuation instanceof C05181) {
            c05181 = (C05181) continuation;
            int i2 = c05181.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05181.label = i2 - Integer.MIN_VALUE;
            } else {
                c05181 = new C05181(continuation);
            }
        } else {
            c05181 = new C05181(continuation);
        }
        Object obj = c05181.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05181.label;
        if (i3 == 0) {
            b.b(obj);
            mutex2 = mutex;
            c05181.L$0 = str;
            c05181.L$1 = mutex2;
            c05181.I$0 = 0;
            c05181.label = 1;
            if (mutex2.a(c05181) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex3 = (Mutex) c05181.L$1;
            String str2 = (String) c05181.L$0;
            b.b(obj);
            mutex2 = mutex3;
            str = str2;
        }
        try {
            Logger.Companion companion = Logger.INSTANCE;
            String str3 = TAG;
            if (AdSdkCoreKt.getDebugLog()) {
                StringBuilder sb = new StringBuilder(" thread: ");
                sb.append(Thread.currentThread().getName());
                sb.append(' ');
                sb.append(str + " 子展示位当前状态 status: " + adCacheStatusMap);
                Log.i("CmsAdSdk_" + str3, sb.toString());
            }
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            mutex2.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object removeSubSlotIdStatus(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation) {
        C05203 c05203;
        Mutex mutex2;
        if (continuation instanceof C05203) {
            c05203 = (C05203) continuation;
            int i2 = c05203.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05203.label = i2 - Integer.MIN_VALUE;
            } else {
                c05203 = new C05203(continuation);
            }
        } else {
            c05203 = new C05203(continuation);
        }
        Object obj = c05203.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05203.label;
        if (i3 == 0) {
            b.b(obj);
            mutex2 = mutex;
            c05203.L$0 = str;
            c05203.L$1 = str2;
            c05203.L$2 = mutex2;
            c05203.I$0 = 0;
            c05203.label = 1;
            if (mutex2.a(c05203) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex3 = (Mutex) c05203.L$2;
            str2 = (String) c05203.L$1;
            String str3 = (String) c05203.L$0;
            b.b(obj);
            mutex2 = mutex3;
            str = str3;
        }
        try {
            adCacheStatusMap.remove(str + '#' + str2);
            return Unit.a;
        } finally {
            mutex2.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object updateSubSlotIdLoading(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation) {
        C05223 c05223;
        Mutex mutex2;
        if (continuation instanceof C05223) {
            c05223 = (C05223) continuation;
            int i2 = c05223.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05223.label = i2 - Integer.MIN_VALUE;
            } else {
                c05223 = new C05223(continuation);
            }
        } else {
            c05223 = new C05223(continuation);
        }
        Object obj = c05223.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05223.label;
        if (i3 == 0) {
            b.b(obj);
            mutex2 = mutex;
            c05223.L$0 = str;
            c05223.L$1 = str2;
            c05223.L$2 = mutex2;
            c05223.I$0 = 0;
            c05223.label = 1;
            if (mutex2.a(c05223) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex3 = (Mutex) c05223.L$2;
            str2 = (String) c05223.L$1;
            String str3 = (String) c05223.L$0;
            b.b(obj);
            mutex2 = mutex3;
            str = str3;
        }
        try {
            adCacheStatusMap.put(str + '#' + str2, SubSlotAdStatus.Loading.INSTANCE);
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            mutex2.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object updateSubSlotIdShow(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        C05231 c05231;
        Mutex mutex2;
        if (continuation instanceof C05231) {
            c05231 = (C05231) continuation;
            int i2 = c05231.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05231.label = i2 - Integer.MIN_VALUE;
            } else {
                c05231 = new C05231(continuation);
            }
        } else {
            c05231 = new C05231(continuation);
        }
        Object obj = c05231.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05231.label;
        if (i3 == 0) {
            b.b(obj);
            mutex2 = mutex;
            c05231.L$0 = str;
            c05231.L$1 = mutex2;
            c05231.I$0 = 0;
            c05231.label = 1;
            if (mutex2.a(c05231) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex3 = (Mutex) c05231.L$1;
            String str2 = (String) c05231.L$0;
            b.b(obj);
            mutex2 = mutex3;
            str = str2;
        }
        try {
            adCacheStatusMap.put(str, SubSlotAdStatus.Show.INSTANCE);
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            mutex2.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object removeSubSlotIdStatus(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        C05191 c05191;
        Mutex mutex2;
        if (continuation instanceof C05191) {
            c05191 = (C05191) continuation;
            int i2 = c05191.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05191.label = i2 - Integer.MIN_VALUE;
            } else {
                c05191 = new C05191(continuation);
            }
        } else {
            c05191 = new C05191(continuation);
        }
        Object obj = c05191.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05191.label;
        if (i3 == 0) {
            b.b(obj);
            mutex2 = mutex;
            c05191.L$0 = str;
            c05191.L$1 = mutex2;
            c05191.I$0 = 0;
            c05191.label = 1;
            if (mutex2.a(c05191) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex3 = (Mutex) c05191.L$1;
            String str2 = (String) c05191.L$0;
            b.b(obj);
            mutex2 = mutex3;
            str = str2;
        }
        try {
            adCacheStatusMap.remove(str);
            return Unit.a;
        } finally {
            mutex2.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object updateSubSlotIdLoading(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        C05211 c05211;
        Mutex mutex2;
        if (continuation instanceof C05211) {
            c05211 = (C05211) continuation;
            int i2 = c05211.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05211.label = i2 - Integer.MIN_VALUE;
            } else {
                c05211 = new C05211(continuation);
            }
        } else {
            c05211 = new C05211(continuation);
        }
        Object obj = c05211.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05211.label;
        if (i3 == 0) {
            b.b(obj);
            mutex2 = mutex;
            c05211.L$0 = str;
            c05211.L$1 = mutex2;
            c05211.I$0 = 0;
            c05211.label = 1;
            if (mutex2.a(c05211) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex3 = (Mutex) c05211.L$1;
            String str2 = (String) c05211.L$0;
            b.b(obj);
            mutex2 = mutex3;
            str = str2;
        }
        try {
            adCacheStatusMap.put(str, SubSlotAdStatus.Loading.INSTANCE);
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            mutex2.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object isLoading(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Boolean> continuation) {
        AnonymousClass3 anonymousClass3;
        Mutex mutex2;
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
        boolean z = false;
        if (i3 == 0) {
            b.b(obj);
            mutex2 = mutex;
            anonymousClass3.L$0 = str;
            anonymousClass3.L$1 = str2;
            anonymousClass3.L$2 = mutex2;
            anonymousClass3.I$0 = 0;
            anonymousClass3.label = 1;
            if (mutex2.a(anonymousClass3) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex3 = (Mutex) anonymousClass3.L$2;
            str2 = (String) anonymousClass3.L$1;
            String str3 = (String) anonymousClass3.L$0;
            b.b(obj);
            mutex2 = mutex3;
            str = str3;
        }
        try {
            String str4 = str + '#' + str2;
            Map<String, SubSlotAdStatus> map = adCacheStatusMap;
            if (map.containsKey(str4) && Intrinsics.b(map.get(str4), SubSlotAdStatus.Loading.INSTANCE)) {
                return Boxing.boxBoolean(true);
            }
            if (map.containsKey(str) && Intrinsics.b(map.get(str), SubSlotAdStatus.Loading.INSTANCE)) {
                z = true;
            }
            return Boxing.boxBoolean(z);
        } finally {
            mutex2.b(null);
        }
    }
}
