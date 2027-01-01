package com.moloco.sdk.internal.publisher.nativead;

import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.moloco.sdk.internal.e0;
import com.moloco.sdk.internal.n0;
import com.moloco.sdk.internal.ortb.model.z;
import com.moloco.sdk.internal.publisher.k0;
import com.moloco.sdk.internal.publisher.nativead.model.m;
import com.moloco.sdk.internal.publisher.q;
import com.moloco.sdk.publisher.MolocoAdKt;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.b46;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ws1;
import defpackage.yg4;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c {
    public final z a;
    public final com.moloco.sdk.internal.publisher.nativead.model.g b;
    public final m c;

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.nativead.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", i = {0, 0, 0}, l = {242}, m = "fetchAssets-8Mi8wO0", n = {"this", "adType", "nativeAdPrepareTime"}, s = {"L$0", "L$1", "L$2"})
    public final class C0325c extends ContinuationImpl {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public final /* synthetic */ com.moloco.sdk.internal.publisher.nativead.d e;
        public int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0325c(com.moloco.sdk.internal.publisher.nativead.d dVar, Continuation<? super C0325c> continuation) {
            super(continuation);
            this.e = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return com.moloco.sdk.internal.publisher.nativead.d.b(this.e, null, 0L, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader$fireAdLoadFailedEventOnUiThread$2", f = "NativeAdLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class d extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ k0 b;
        public final /* synthetic */ e0 c;
        public final /* synthetic */ com.moloco.sdk.internal.ortb.model.i d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(k0 k0Var, e0 e0Var, com.moloco.sdk.internal.ortb.model.i iVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.b = k0Var;
            this.c = e0Var;
            this.d = iVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((d) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.b, this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            ((q) this.b).a(this.c, this.d);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", i = {0, 0, 0, 1, 2}, l = {192, 205, 212}, m = "handleAssetsFetching-yxL6bBk", n = {"this", "sdkEvents", "adLoadTracker", "timeoutError", "error"}, s = {"L$0", "L$1", "L$2", "L$0", "L$0"})
    public final class e extends ContinuationImpl {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public final /* synthetic */ com.moloco.sdk.internal.publisher.nativead.d e;
        public int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(com.moloco.sdk.internal.publisher.nativead.d dVar, Continuation<? super e> continuation) {
            super(continuation);
            this.e = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            Object objA = this.e.a(null, null, null, 0L, this);
            return objA == m55.getCOROUTINE_SUSPENDED() ? objA : Result.m805boximpl(objA);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader$handleAssetsFetching$result$1", f = "NativeAdLoader.kt", i = {}, l = {193}, m = "invokeSuspend", n = {}, s = {})
    public final class f extends SuspendLambda implements Function2<ws1, Continuation<? super n0>, Object> {
        public int a;
        public final /* synthetic */ com.moloco.sdk.internal.publisher.nativead.d b;
        public final /* synthetic */ com.moloco.sdk.internal.publisher.nativead.model.g c;
        public final /* synthetic */ long d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(com.moloco.sdk.internal.publisher.nativead.d dVar, com.moloco.sdk.internal.publisher.nativead.model.g gVar, long j, Continuation<? super f> continuation) {
            super(2, continuation);
            this.b = dVar;
            this.c = gVar;
            this.d = j;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super n0> continuation) {
            return ((f) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.b, this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 != 0) {
                if (i2 == 1) {
                    kotlin.b.b(obj);
                    return obj;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            com.moloco.sdk.internal.publisher.nativead.d dVar = this.b;
            com.moloco.sdk.internal.publisher.nativead.model.g gVar = this.c;
            long j = this.d;
            this.a = 1;
            Object objB = com.moloco.sdk.internal.publisher.nativead.d.b(dVar, gVar, j, this);
            return objB == coroutine_suspended ? coroutine_suspended : objB;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", i = {0, 0, 0, 1}, l = {143, 159}, m = "handleBidParsing-BWLJW6A", n = {"this", "acmLoadTimerEvent", "adLoadTracker", "it"}, s = {"L$0", "L$1", "L$2", "L$0"})
    public final class g extends ContinuationImpl {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public final /* synthetic */ com.moloco.sdk.internal.publisher.nativead.d e;
        public int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(com.moloco.sdk.internal.publisher.nativead.d dVar, Continuation<? super g> continuation) {
            super(continuation);
            this.e = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            Object objC = com.moloco.sdk.internal.publisher.nativead.d.c(this.e, null, null, null, this);
            return objC == m55.getCOROUTINE_SUSPENDED() ? objC : Result.m805boximpl(objC);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", i = {0}, l = {175}, m = "handleOrtbParsing-BWLJW6A", n = {"result"}, s = {"L$0"})
    public final class h extends ContinuationImpl {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public final /* synthetic */ com.moloco.sdk.internal.publisher.nativead.d d;
        public int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(com.moloco.sdk.internal.publisher.nativead.d dVar, Continuation<? super h> continuation) {
            super(continuation);
            this.d = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            Object objD = com.moloco.sdk.internal.publisher.nativead.d.d(this.d, null, null, null, this);
            return objD == m55.getCOROUTINE_SUSPENDED() ? objD : Result.m805boximpl(objD);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", i = {}, l = {99}, m = "load-BWLJW6A", n = {}, s = {})
    public final class i extends ContinuationImpl {
        public /* synthetic */ Object a;
        public final /* synthetic */ com.moloco.sdk.internal.publisher.nativead.d b;
        public int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(com.moloco.sdk.internal.publisher.nativead.d dVar, Continuation<? super i> continuation) {
            super(continuation);
            this.b = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objG = this.b.g(null, null, null, this);
            return objG == m55.getCOROUTINE_SUSPENDED() ? objG : Result.m805boximpl(objG);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader$load$2", f = "NativeAdLoader.kt", i = {0, 1, 1, 2, 2, 3, 3}, l = {111, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, 126, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE}, m = "invokeSuspend", n = {"adLoadStartTimeMs", BidResponsed.KEY_BID_ID, "adLoadStartTimeMs", BidResponsed.KEY_BID_ID, "adLoadStartTimeMs", BidResponsed.KEY_BID_ID, "ortbResponse"}, s = {"J$0", "L$0", "J$0", "L$0", "J$0", "L$0", "L$1"})
    public final class j extends SuspendLambda implements Function2<ws1, Continuation<? super Result<? extends c>>, Object> {
        public long a;
        public Object b;
        public Object c;
        public int d;
        public final /* synthetic */ com.moloco.sdk.internal.publisher.nativead.d e;
        public final /* synthetic */ com.moloco.sdk.acm.i f;
        public final /* synthetic */ String g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ k0 f1674h;

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader$load$2$1", f = "NativeAdLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            public int a;
            public final /* synthetic */ k0 b;
            public final /* synthetic */ com.moloco.sdk.internal.publisher.nativead.d c;
            public final /* synthetic */ z d;
            public final /* synthetic */ long e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(k0 k0Var, com.moloco.sdk.internal.publisher.nativead.d dVar, z zVar, long j, Continuation<? super a> continuation) {
                super(2, continuation);
                this.b = k0Var;
                this.c = dVar;
                this.d = zVar;
                this.e = j;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.b, this.c, this.d, this.e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                m55.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                ((q) this.b).b(MolocoAdKt.createAdInfo(this.c.b, Boxing.boxFloat(this.d.b), this.d.e), this.e, this.d.d.d);
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(com.moloco.sdk.internal.publisher.nativead.d dVar, com.moloco.sdk.acm.i iVar, String str, k0 k0Var, Continuation<? super j> continuation) {
            super(2, continuation);
            this.e = dVar;
            this.f = iVar;
            this.g = str;
            this.f1674h = k0Var;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Result<c>> continuation) {
            return ((j) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.e, this.f, this.g, this.f1674h, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0103  */
        /* JADX WARN: Code duplicated, block: B:30:0x010a  */
        /* JADX WARN: Code duplicated, block: B:33:0x0123  */
        /* JADX WARN: Code duplicated, block: B:36:0x012b  */
        /* JADX WARN: Code duplicated, block: B:38:0x013b  */
        /* JADX WARN: Code duplicated, block: B:40:0x0149  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC;
            long j;
            z zVar;
            long j2;
            Object objD;
            long j3;
            Throwable thM809exceptionOrNullimpl;
            com.moloco.sdk.internal.publisher.nativead.model.g gVar;
            Object objA;
            z zVar2;
            com.moloco.sdk.internal.publisher.nativead.model.g gVar2;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.d;
            if (i2 == 0) {
                kotlin.b.b(obj);
                com.moloco.sdk.internal.services.g gVar3 = this.e.f;
                long jCurrentTimeMillis = System.currentTimeMillis();
                ((AtomicLong) this.f.a.a).set(System.currentTimeMillis());
                com.moloco.sdk.internal.publisher.nativead.d dVar = this.e;
                ((com.moloco.sdk.acm.recorder.c) dVar.e).b(dVar.f1675h);
                com.moloco.sdk.acm.recorder.b bVar = this.e.e;
                com.moloco.sdk.acm.d dVar2 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.LoadAdAttempt.c());
                String strC = com.moloco.sdk.internal.client_metrics_data.d.AdType.c();
                String lowerCase = this.e.g.name().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                dVar2.a(strC, lowerCase);
                ((com.moloco.sdk.acm.recorder.c) bVar).a(dVar2);
                com.moloco.sdk.internal.publisher.nativead.d dVar3 = this.e;
                String str = this.g;
                com.moloco.sdk.acm.i iVar = this.f;
                k0 k0Var = this.f1674h;
                this.a = jCurrentTimeMillis;
                this.d = 1;
                objC = com.moloco.sdk.internal.publisher.nativead.d.c(dVar3, str, iVar, k0Var, this);
                if (objC != coroutine_suspended) {
                    j = jCurrentTimeMillis;
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                long j4 = this.a;
                kotlin.b.b(obj);
                objC = ((Result) obj).getValue();
                j = j4;
            } else {
                if (i2 == 2) {
                    j2 = this.a;
                    zVar = (z) this.b;
                    kotlin.b.b(obj);
                    com.moloco.sdk.internal.publisher.nativead.d dVar4 = this.e;
                    String str2 = zVar.a;
                    com.moloco.sdk.internal.ortb.model.i iVar2 = zVar.d.d;
                    k0 k0Var2 = this.f1674h;
                    this.b = zVar;
                    this.a = j2;
                    this.d = 3;
                    objD = com.moloco.sdk.internal.publisher.nativead.d.d(dVar4, str2, iVar2, k0Var2, this);
                    if (objD != coroutine_suspended) {
                        j3 = j2;
                        thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objD);
                        if (thM809exceptionOrNullimpl != null) {
                            return Result.m805boximpl(Result.m806constructorimpl(new Result.Failure(thM809exceptionOrNullimpl)));
                        }
                        gVar = (com.moloco.sdk.internal.publisher.nativead.model.g) objD;
                        com.moloco.sdk.internal.publisher.nativead.d dVar5 = this.e;
                        com.moloco.sdk.internal.ortb.model.i iVar3 = zVar.d.d;
                        k0 k0Var3 = this.f1674h;
                        this.b = zVar;
                        this.c = gVar;
                        this.d = 4;
                        objA = dVar5.a(iVar3, gVar, k0Var3, j3, this);
                        if (objA != coroutine_suspended) {
                            zVar2 = zVar;
                            gVar2 = gVar;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i2 == 3) {
                    long j5 = this.a;
                    zVar = (z) this.b;
                    kotlin.b.b(obj);
                    objD = ((Result) obj).getValue();
                    j3 = j5;
                    thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objD);
                    if (thM809exceptionOrNullimpl != null) {
                        return Result.m805boximpl(Result.m806constructorimpl(new Result.Failure(thM809exceptionOrNullimpl)));
                    }
                    gVar = (com.moloco.sdk.internal.publisher.nativead.model.g) objD;
                    com.moloco.sdk.internal.publisher.nativead.d dVar6 = this.e;
                    com.moloco.sdk.internal.ortb.model.i iVar4 = zVar.d.d;
                    k0 k0Var4 = this.f1674h;
                    this.b = zVar;
                    this.c = gVar;
                    this.d = 4;
                    objA = dVar6.a(iVar4, gVar, k0Var4, j3, this);
                    if (objA != coroutine_suspended) {
                        zVar2 = zVar;
                        gVar2 = gVar;
                    }
                    return coroutine_suspended;
                }
                if (i2 != 4) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gVar2 = (com.moloco.sdk.internal.publisher.nativead.model.g) this.c;
                zVar2 = (z) this.b;
                kotlin.b.b(obj);
                objA = ((Result) obj).getValue();
            }
            Throwable thM809exceptionOrNullimpl2 = Result.m809exceptionOrNullimpl(objA);
            return thM809exceptionOrNullimpl2 == null ? Result.m805boximpl(Result.m806constructorimpl(new c(zVar2, gVar2, (m) objA))) : Result.m805boximpl(Result.m806constructorimpl(new Result.Failure(thM809exceptionOrNullimpl2)));
            Throwable thM809exceptionOrNullimpl3 = Result.m809exceptionOrNullimpl(objC);
            if (thM809exceptionOrNullimpl3 != null) {
                return Result.m805boximpl(Result.m806constructorimpl(new Result.Failure(thM809exceptionOrNullimpl3)));
            }
            z zVar3 = (z) objC;
            this.e.f1676i.getClass();
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            a aVar = new a(this.f1674h, this.e, zVar3, j, null);
            this.b = zVar3;
            this.a = j;
            this.d = 2;
            if (ki1.S(yg4Var, aVar, this) != coroutine_suspended) {
                zVar = zVar3;
                j2 = j;
                com.moloco.sdk.internal.publisher.nativead.d dVar7 = this.e;
                String str3 = zVar.a;
                com.moloco.sdk.internal.ortb.model.i iVar5 = zVar.d.d;
                k0 k0Var5 = this.f1674h;
                this.b = zVar;
                this.a = j2;
                this.d = 3;
                objD = com.moloco.sdk.internal.publisher.nativead.d.d(dVar7, str3, iVar5, k0Var5, this);
                if (objD != coroutine_suspended) {
                    j3 = j2;
                    thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objD);
                    if (thM809exceptionOrNullimpl != null) {
                        return Result.m805boximpl(Result.m806constructorimpl(new Result.Failure(thM809exceptionOrNullimpl)));
                    }
                    gVar = (com.moloco.sdk.internal.publisher.nativead.model.g) objD;
                    com.moloco.sdk.internal.publisher.nativead.d dVar8 = this.e;
                    com.moloco.sdk.internal.ortb.model.i iVar6 = zVar.d.d;
                    k0 k0Var6 = this.f1674h;
                    this.b = zVar;
                    this.c = gVar;
                    this.d = 4;
                    objA = dVar8.a(iVar6, gVar, k0Var6, j3, this);
                    if (objA != coroutine_suspended) {
                        zVar2 = zVar;
                        gVar2 = gVar;
                        Throwable thM809exceptionOrNullimpl4 = Result.m809exceptionOrNullimpl(objA);
                        if (thM809exceptionOrNullimpl4 == null) {
                        }
                    }
                }
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", i = {}, l = {289}, m = "prepareAssets-8Mi8wO0", n = {}, s = {})
    public final class k extends ContinuationImpl {
        public /* synthetic */ Object a;
        public final /* synthetic */ com.moloco.sdk.internal.publisher.nativead.d b;
        public int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(com.moloco.sdk.internal.publisher.nativead.d dVar, Continuation<? super k> continuation) {
            super(continuation);
            this.b = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return this.b.f(null, 0L, this);
        }
    }

    public c(z zVar, com.moloco.sdk.internal.publisher.nativead.model.g gVar, m mVar) {
        zVar.getClass();
        gVar.getClass();
        mVar.getClass();
        this.a = zVar;
        this.b = gVar;
        this.c = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.b(this.a, cVar.a) && Intrinsics.b(this.b, cVar.b) && Intrinsics.b(this.c, cVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LoadedNativeAd(bid=" + this.a + ", ortbResponse=" + this.b + ", preparedAssets=" + this.c + ')';
    }
}
