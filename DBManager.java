package com.cms.ad.sdk.store;

import android.content.Context;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import defpackage.xz8;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0017H\u0086@¢\u0006\u0002\u0010\u0018J\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001cJ\u001c\u0010\u001d\u001a\u00020\r2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u0017H\u0086@¢\u0006\u0002\u0010\u001fJ\u0018\u0010 \u001a\u0004\u0018\u00010\u00122\u0006\u0010!\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\"R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/cms/ad/sdk/store/DBManager;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "adPointDao", "Lcom/cms/ad/sdk/store/AdPointDao;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "initDB", "", "context", "Landroid/content/Context;", "insertPoint", "adPoint", "Lcom/cms/ad/sdk/store/AdPoint;", "(Lcom/cms/ad/sdk/store/AdPoint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePoint", "deletePoint", "getAllPoint", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPoint", TJAdUnitConstants.String.SIZE, "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deletePoints", "points", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPointFromTime", "time", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DBManager {

    @Nullable
    private static AdPointDao adPointDao;

    @NotNull
    public static final DBManager INSTANCE = new DBManager();

    @NotNull
    private static final String TAG = "DBManager";

    @NotNull
    private static final Mutex mutex = rv.a();

    /* JADX INFO: renamed from: com.cms.ad.sdk.store.DBManager$deletePoint$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.store.DBManager", f = "DBManager.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {127, 90}, m = "deletePoint", n = {"adPoint", "$this$withLock_u24default$iv", "$i$f$withLock", "adPoint", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-DBManager$deletePoint$2"}, nl = {128, 129}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "I$1"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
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
            return DBManager.this.deletePoint(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.store.DBManager$deletePoints$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.store.DBManager", f = "DBManager.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {127, 111}, m = "deletePoints", n = {"points", "$this$withLock_u24default$iv", "$i$f$withLock", "points", "$this$withLock_u24default$iv", "ids", "$i$f$withLock", "$i$a$-withLock$default-DBManager$deletePoints$2"}, nl = {128, 113}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0", "I$1"}, v = 2)
    public static final class C05941 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C05941(Continuation<? super C05941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DBManager.this.deletePoints(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.store.DBManager$getAllPoint$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.store.DBManager", f = "DBManager.kt", i = {0, 0, 1, 1, 1}, l = {127, 96}, m = "getAllPoint", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-DBManager$getAllPoint$2"}, nl = {128, Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE}, s = {"L$0", "I$0", "L$0", "I$0", "I$1"}, v = 2)
    public static final class C05951 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C05951(Continuation<? super C05951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DBManager.this.getAllPoint(this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.store.DBManager$getPoint$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.store.DBManager", f = "DBManager.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {127, 103}, m = "getPoint", n = {"$this$withLock_u24default$iv", TJAdUnitConstants.String.SIZE, "$i$f$withLock", "$this$withLock_u24default$iv", TJAdUnitConstants.String.SIZE, "$i$f$withLock", "$i$a$-withLock$default-DBManager$getPoint$2"}, nl = {128, Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE}, s = {"L$0", "I$0", "I$1", "L$0", "I$0", "I$1", "I$2"}, v = 2)
    public static final class C05961 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C05961(Continuation<? super C05961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DBManager.this.getPoint(0, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.store.DBManager$getPointFromTime$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.store.DBManager", f = "DBManager.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {127, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE}, m = "getPointFromTime", n = {"time", "$this$withLock_u24default$iv", "$i$f$withLock", "time", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-DBManager$getPointFromTime$2"}, nl = {128, Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "I$1"}, v = 2)
    public static final class C05971 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05971(Continuation<? super C05971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DBManager.this.getPointFromTime(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.store.DBManager$insertPoint$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.store.DBManager", f = "DBManager.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {127, 78}, m = "insertPoint", n = {"adPoint", "$this$withLock_u24default$iv", "$i$f$withLock", "adPoint", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-DBManager$insertPoint$2"}, nl = {128, 129}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "I$1"}, v = 2)
    public static final class C05981 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05981(Continuation<? super C05981> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DBManager.this.insertPoint(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.store.DBManager$updatePoint$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.store.DBManager", f = "DBManager.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {127, 84}, m = "updatePoint", n = {"adPoint", "$this$withLock_u24default$iv", "$i$f$withLock", "adPoint", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-DBManager$updatePoint$2"}, nl = {128, 129}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "I$1"}, v = 2)
    public static final class C05991 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C05991(Continuation<? super C05991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DBManager.this.updatePoint(null, this);
        }
    }

    private DBManager() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object deletePoint(@NotNull AdPoint adPoint, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Mutex mutex2;
        int i2;
        Mutex mutex3;
        Throwable th;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = anonymousClass1.label;
        try {
            if (i4 == 0) {
                b.b(obj);
                mutex2 = mutex;
                anonymousClass1.L$0 = adPoint;
                anonymousClass1.L$1 = mutex2;
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 1;
                if (mutex2.a(anonymousClass1) != coroutine_suspended) {
                    i2 = 0;
                }
                return coroutine_suspended;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex3 = (Mutex) anonymousClass1.L$1;
                try {
                    b.b(obj);
                    Unit unit = Unit.a;
                    mutex2 = mutex3;
                    mutex2.b(null);
                    return Unit.a;
                } catch (Throwable th2) {
                    th = th2;
                    mutex3.b(null);
                    throw th;
                }
            }
            int i5 = anonymousClass1.I$0;
            Mutex mutex4 = (Mutex) anonymousClass1.L$1;
            AdPoint adPoint2 = (AdPoint) anonymousClass1.L$0;
            b.b(obj);
            mutex2 = mutex4;
            i2 = i5;
            adPoint = adPoint2;
            AdPointDao adPointDao2 = adPointDao;
            if (adPointDao2 != null) {
                String pointId = adPoint.getPointId();
                if (pointId == null) {
                    pointId = "";
                }
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(adPoint);
                anonymousClass1.L$1 = mutex2;
                anonymousClass1.I$0 = i2;
                anonymousClass1.I$1 = 0;
                anonymousClass1.label = 2;
                if (adPointDao2.deleteByPointId(pointId, anonymousClass1) != coroutine_suspended) {
                    mutex3 = mutex2;
                    Unit unit2 = Unit.a;
                    mutex2 = mutex3;
                }
                return coroutine_suspended;
            }
            mutex2.b(null);
            return Unit.a;
        } catch (Throwable th3) {
            mutex3 = mutex2;
            th = th3;
            mutex3.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bb, code lost:
    
        if (r4.deleteByIds(r6, r0) == r11) goto L36;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object deletePoints(@org.jetbrains.annotations.NotNull java.util.List<com.cms.ad.sdk.store.AdPoint> r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.store.DBManager.deletePoints(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getAllPoint(@NotNull Continuation<? super List<AdPoint>> continuation) throws Throwable {
        C05951 c05951;
        Mutex mutex2;
        int i2;
        Mutex mutex3;
        Throwable th;
        List list;
        if (continuation instanceof C05951) {
            c05951 = (C05951) continuation;
            int i3 = c05951.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c05951.label = i3 - Integer.MIN_VALUE;
            } else {
                c05951 = new C05951(continuation);
            }
        } else {
            c05951 = new C05951(continuation);
        }
        Object obj = c05951.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = c05951.label;
        try {
            if (i4 == 0) {
                b.b(obj);
                mutex2 = mutex;
                c05951.L$0 = mutex2;
                c05951.I$0 = 0;
                c05951.label = 1;
                if (mutex2.a(c05951) != coroutine_suspended) {
                    i2 = 0;
                }
                return coroutine_suspended;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex3 = (Mutex) c05951.L$0;
                try {
                    b.b(obj);
                    list = (List) obj;
                    mutex3.b(null);
                    return list;
                } catch (Throwable th2) {
                    th = th2;
                    mutex3.b(null);
                    throw th;
                }
            }
            i2 = c05951.I$0;
            Mutex mutex4 = (Mutex) c05951.L$0;
            b.b(obj);
            mutex2 = mutex4;
            AdPointDao adPointDao2 = adPointDao;
            if (adPointDao2 != null) {
                c05951.L$0 = mutex2;
                c05951.I$0 = i2;
                c05951.I$1 = 0;
                c05951.label = 2;
                Object all = adPointDao2.getAll(c05951);
                if (all != coroutine_suspended) {
                    mutex3 = mutex2;
                    obj = all;
                    list = (List) obj;
                }
                return coroutine_suspended;
            }
            mutex3 = mutex2;
            list = null;
            mutex3.b(null);
            return list;
        } catch (Throwable th3) {
            mutex3 = mutex2;
            th = th3;
            mutex3.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getPoint(int i2, @NotNull Continuation<? super List<AdPoint>> continuation) throws Throwable {
        C05961 c05961;
        Mutex mutex2;
        int i3;
        Mutex mutex3;
        Throwable th;
        List list;
        if (continuation instanceof C05961) {
            c05961 = (C05961) continuation;
            int i4 = c05961.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c05961.label = i4 - Integer.MIN_VALUE;
            } else {
                c05961 = new C05961(continuation);
            }
        } else {
            c05961 = new C05961(continuation);
        }
        Object obj = c05961.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i5 = c05961.label;
        try {
            if (i5 == 0) {
                b.b(obj);
                mutex2 = mutex;
                c05961.L$0 = mutex2;
                c05961.I$0 = i2;
                c05961.I$1 = 0;
                c05961.label = 1;
                if (mutex2.a(c05961) != coroutine_suspended) {
                    i3 = 0;
                }
                return coroutine_suspended;
            }
            if (i5 != 1) {
                if (i5 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex3 = (Mutex) c05961.L$0;
                try {
                    b.b(obj);
                    list = (List) obj;
                    mutex3.b(null);
                    return list;
                } catch (Throwable th2) {
                    th = th2;
                    mutex3.b(null);
                    throw th;
                }
            }
            int i6 = c05961.I$1;
            int i7 = c05961.I$0;
            Mutex mutex4 = (Mutex) c05961.L$0;
            b.b(obj);
            i3 = i6;
            i2 = i7;
            mutex2 = mutex4;
            AdPointDao adPointDao2 = adPointDao;
            if (adPointDao2 != null) {
                c05961.L$0 = mutex2;
                c05961.I$0 = i2;
                c05961.I$1 = i3;
                c05961.I$2 = 0;
                c05961.label = 2;
                Object pointsByLimit = adPointDao2.getPointsByLimit(i2, c05961);
                if (pointsByLimit != coroutine_suspended) {
                    mutex3 = mutex2;
                    obj = pointsByLimit;
                    list = (List) obj;
                }
                return coroutine_suspended;
            }
            mutex3 = mutex2;
            list = null;
            mutex3.b(null);
            return list;
        } catch (Throwable th3) {
            mutex3 = mutex2;
            th = th3;
            mutex3.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getPointFromTime(@NotNull String str, @NotNull Continuation<? super AdPoint> continuation) throws Throwable {
        C05971 c05971;
        Mutex mutex2;
        int i2;
        Mutex mutex3;
        Throwable th;
        AdPoint adPoint;
        if (continuation instanceof C05971) {
            c05971 = (C05971) continuation;
            int i3 = c05971.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c05971.label = i3 - Integer.MIN_VALUE;
            } else {
                c05971 = new C05971(continuation);
            }
        } else {
            c05971 = new C05971(continuation);
        }
        Object obj = c05971.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = c05971.label;
        try {
            if (i4 == 0) {
                b.b(obj);
                mutex2 = mutex;
                c05971.L$0 = str;
                c05971.L$1 = mutex2;
                c05971.I$0 = 0;
                c05971.label = 1;
                if (mutex2.a(c05971) != coroutine_suspended) {
                    i2 = 0;
                }
                return coroutine_suspended;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex3 = (Mutex) c05971.L$1;
                try {
                    b.b(obj);
                    adPoint = (AdPoint) obj;
                    mutex3.b(null);
                    return adPoint;
                } catch (Throwable th2) {
                    th = th2;
                    mutex3.b(null);
                    throw th;
                }
            }
            int i5 = c05971.I$0;
            Mutex mutex4 = (Mutex) c05971.L$1;
            String str2 = (String) c05971.L$0;
            b.b(obj);
            mutex2 = mutex4;
            i2 = i5;
            str = str2;
            AdPointDao adPointDao2 = adPointDao;
            if (adPointDao2 != null) {
                c05971.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c05971.L$1 = mutex2;
                c05971.I$0 = i2;
                c05971.I$1 = 0;
                c05971.label = 2;
                Object pointFromTime = adPointDao2.getPointFromTime(str, c05971);
                if (pointFromTime != coroutine_suspended) {
                    mutex3 = mutex2;
                    obj = pointFromTime;
                    adPoint = (AdPoint) obj;
                }
                return coroutine_suspended;
            }
            mutex3 = mutex2;
            adPoint = null;
            mutex3.b(null);
            return adPoint;
        } catch (Throwable th3) {
            mutex3 = mutex2;
            th = th3;
            mutex3.b(null);
            throw th;
        }
    }

    @NotNull
    public final String getTAG() {
        return TAG;
    }

    public final void initDB(@NotNull Context context) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        adPointDao = ((AppDatabase) xz8.y(applicationContext, AppDatabase.class, "cms-db").b()).adPointDao();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object insertPoint(@NotNull AdPoint adPoint, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        C05981 c05981;
        Mutex mutex2;
        int i2;
        Mutex mutex3;
        Throwable th;
        if (continuation instanceof C05981) {
            c05981 = (C05981) continuation;
            int i3 = c05981.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c05981.label = i3 - Integer.MIN_VALUE;
            } else {
                c05981 = new C05981(continuation);
            }
        } else {
            c05981 = new C05981(continuation);
        }
        Object obj = c05981.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = c05981.label;
        try {
            if (i4 == 0) {
                b.b(obj);
                mutex2 = mutex;
                c05981.L$0 = adPoint;
                c05981.L$1 = mutex2;
                c05981.I$0 = 0;
                c05981.label = 1;
                if (mutex2.a(c05981) != coroutine_suspended) {
                    i2 = 0;
                }
                return coroutine_suspended;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex3 = (Mutex) c05981.L$1;
                try {
                    b.b(obj);
                    Unit unit = Unit.a;
                    mutex2 = mutex3;
                    mutex2.b(null);
                    return Unit.a;
                } catch (Throwable th2) {
                    th = th2;
                    mutex3.b(null);
                    throw th;
                }
            }
            int i5 = c05981.I$0;
            Mutex mutex4 = (Mutex) c05981.L$1;
            AdPoint adPoint2 = (AdPoint) c05981.L$0;
            b.b(obj);
            mutex2 = mutex4;
            i2 = i5;
            adPoint = adPoint2;
            AdPointDao adPointDao2 = adPointDao;
            if (adPointDao2 != null) {
                c05981.L$0 = SpillingKt.nullOutSpilledVariable(adPoint);
                c05981.L$1 = mutex2;
                c05981.I$0 = i2;
                c05981.I$1 = 0;
                c05981.label = 2;
                if (adPointDao2.insert(adPoint, c05981) != coroutine_suspended) {
                    mutex3 = mutex2;
                    Unit unit2 = Unit.a;
                    mutex2 = mutex3;
                }
                return coroutine_suspended;
            }
            mutex2.b(null);
            return Unit.a;
        } catch (Throwable th3) {
            mutex3 = mutex2;
            th = th3;
            mutex3.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object updatePoint(@NotNull AdPoint adPoint, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        C05991 c05991;
        Mutex mutex2;
        int i2;
        Mutex mutex3;
        Throwable th;
        if (continuation instanceof C05991) {
            c05991 = (C05991) continuation;
            int i3 = c05991.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c05991.label = i3 - Integer.MIN_VALUE;
            } else {
                c05991 = new C05991(continuation);
            }
        } else {
            c05991 = new C05991(continuation);
        }
        Object obj = c05991.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = c05991.label;
        try {
            if (i4 == 0) {
                b.b(obj);
                mutex2 = mutex;
                c05991.L$0 = adPoint;
                c05991.L$1 = mutex2;
                c05991.I$0 = 0;
                c05991.label = 1;
                if (mutex2.a(c05991) != coroutine_suspended) {
                    i2 = 0;
                }
                return coroutine_suspended;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex3 = (Mutex) c05991.L$1;
                try {
                    b.b(obj);
                    Unit unit = Unit.a;
                    mutex2 = mutex3;
                    mutex2.b(null);
                    return Unit.a;
                } catch (Throwable th2) {
                    th = th2;
                    mutex3.b(null);
                    throw th;
                }
            }
            int i5 = c05991.I$0;
            Mutex mutex4 = (Mutex) c05991.L$1;
            AdPoint adPoint2 = (AdPoint) c05991.L$0;
            b.b(obj);
            mutex2 = mutex4;
            i2 = i5;
            adPoint = adPoint2;
            AdPointDao adPointDao2 = adPointDao;
            if (adPointDao2 != null) {
                c05991.L$0 = SpillingKt.nullOutSpilledVariable(adPoint);
                c05991.L$1 = mutex2;
                c05991.I$0 = i2;
                c05991.I$1 = 0;
                c05991.label = 2;
                if (adPointDao2.update(adPoint, c05991) != coroutine_suspended) {
                    mutex3 = mutex2;
                    Unit unit2 = Unit.a;
                    mutex2 = mutex3;
                }
                return coroutine_suspended;
            }
            mutex2.b(null);
            return Unit.a;
        } catch (Throwable th3) {
            mutex3 = mutex2;
            th = th3;
            mutex3.b(null);
            throw th;
        }
    }
}
