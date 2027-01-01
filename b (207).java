package com.moloco.sdk.internal.publisher;

import android.content.Context;
import com.google.ads.mediation.moloco.MolocoMediationAdapter;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.internal.n0;
import com.moloco.sdk.internal.o0;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdShowListener;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.s0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.e62;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.rv;
import defpackage.ws1;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b implements a {
    public final AdShowListener a;
    public final com.moloco.sdk.internal.services.p b;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i c;
    public final Function0 d;
    public final Function0 e;
    public final o0 f;
    public final com.moloco.sdk.internal.t g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AdFormatType f1646h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.moloco.sdk.acm.recorder.b f1647i;
    public final com.facebook.d j;
    public final Function0 k;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdCreator", f = "AdCreator.kt", i = {0, 0, 0}, l = {EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE}, m = "awaitAdFactoryWithTimeoutOrNull", n = {"createAdType", "metricsRecorder", "awaitTimer"}, s = {"L$0", "L$1", "L$2"})
    public final class c extends ContinuationImpl {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public final /* synthetic */ com.moloco.sdk.internal.publisher.k e;
        public int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(com.moloco.sdk.internal.publisher.k kVar, Continuation<? super c> continuation) {
            super(continuation);
            this.e = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return com.moloco.sdk.internal.publisher.k.b(this.e, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdCreator$awaitAdFactoryWithTimeoutOrNull$2", f = "AdCreator.kt", i = {}, l = {EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public final class d extends SuspendLambda implements Function2<ws1, Continuation<? super com.moloco.sdk.internal.h>, Object> {
        public int a;
        public final /* synthetic */ Function1<Continuation<? super com.moloco.sdk.internal.h>, Object> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super Continuation<? super com.moloco.sdk.internal.h>, ? extends Object> function1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.b = function1;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super com.moloco.sdk.internal.h> continuation) {
            return ((d) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.b, continuation);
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
            Function1<Continuation<? super com.moloco.sdk.internal.h>, Object> function1 = this.b;
            this.a = 1;
            Object objInvoke = function1.invoke(this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdCreator$createAdaptiveBanner$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public final class e extends SuspendLambda implements Function2<ws1, Continuation<? super n0>, Object> {
        public Object a;
        public Object b;
        public Object c;
        public long d;
        public int e;
        public final /* synthetic */ com.moloco.sdk.internal.publisher.k f;
        public final /* synthetic */ com.moloco.sdk.acm.recorder.b g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f1648h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f1649i;
        public final /* synthetic */ String j;
        public final /* synthetic */ Integer k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(com.moloco.sdk.internal.publisher.k kVar, com.moloco.sdk.acm.recorder.b bVar, String str, String str2, String str3, Integer num, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f = kVar;
            this.g = bVar;
            this.f1648h = str;
            this.f1649i = str2;
            this.j = str3;
            this.k = num;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super n0> continuation) {
            return ((e) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f, this.g, this.f1648h, this.f1649i, this.j, this.k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            t tVar;
            String strC;
            Object objB;
            com.moloco.sdk.acm.i iVar;
            long j;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.e;
            if (i2 == 0) {
                kotlin.b.b(obj);
                tVar = t.INLINE_ADAPTIVE_BANNER;
                this.f.b.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                strC = com.moloco.sdk.internal.publisher.k.c(this.f);
                com.moloco.sdk.acm.i iVarC = ((com.moloco.sdk.acm.recorder.c) this.g).c(com.moloco.sdk.internal.client_metrics_data.e.CreateAd.c());
                iVarC.a(com.moloco.sdk.internal.client_metrics_data.d.AdType.c(), tVar.name());
                iVarC.a("initial_sdk_init_state", strC);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Creating " + tVar + " ad with adUnitId: " + this.f1648h, null, false, 12, null);
                com.moloco.sdk.internal.publisher.k kVar = this.f;
                Function1 function1 = kVar.d;
                com.moloco.sdk.acm.recorder.b bVar = this.g;
                this.a = tVar;
                this.b = strC;
                this.c = iVarC;
                this.d = jCurrentTimeMillis;
                this.e = 1;
                objB = com.moloco.sdk.internal.publisher.k.b(kVar, function1, tVar, bVar, this);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
                iVar = iVarC;
                j = jCurrentTimeMillis;
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = this.d;
                com.moloco.sdk.acm.i iVar2 = (com.moloco.sdk.acm.i) this.c;
                strC = (String) this.b;
                tVar = (t) this.a;
                kotlin.b.b(obj);
                iVar = iVar2;
                objB = obj;
            }
            String str = strC;
            t tVar2 = tVar;
            com.moloco.sdk.internal.h hVar = (com.moloco.sdk.internal.h) objB;
            if (hVar == null) {
                MolocoAdError.AdCreateError adCreateErrorA = com.moloco.sdk.internal.publisher.k.a(this.f, this.f1648h, str, iVar, tVar2, this.g);
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdCreator", "Failed to create " + tVar2 + " with reason: " + adCreateErrorA, null, false, 12, null);
                return new l0(adCreateErrorA);
            }
            Context contextB = w.b(null);
            com.moloco.sdk.internal.services.p pVarA = com.moloco.sdk.service_locator.b.a();
            String str2 = this.f1648h;
            s0 s0Var = new s0();
            p0 p0VarA = com.moloco.sdk.service_locator.h.a();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b(this.f1649i);
            AdFormatType adFormatType = AdFormatType.INLINE_ADAPTIVE_BANNER;
            e62 e62Var = new e62(adFormatType, com.facebook.appevents.i.a(this.j));
            com.moloco.sdk.internal.b bVarC = com.moloco.sdk.service_locator.h.c();
            com.moloco.sdk.internal.x xVar = new com.moloco.sdk.internal.x(this.k);
            com.moloco.sdk.acm.recorder.b bVar3 = this.g;
            com.moloco.sdk.internal.i iVar3 = (com.moloco.sdk.internal.i) hVar;
            pVarA.getClass();
            str2.getClass();
            bVarC.getClass();
            bVar3.getClass();
            n nVarD = w.d(contextB, pVarA, iVar3.b, str2, iVar3.a(), p0VarA, bVar2, e62Var, bVarC, xVar, iVar3.c, bVar3, s0Var, adFormatType);
            com.moloco.sdk.acm.recorder.b bVar4 = this.g;
            com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.CreateAd.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.Result;
            dVar.a(dVar2.c(), "success");
            dVar.a(com.moloco.sdk.internal.client_metrics_data.d.AdType.c(), tVar2.name());
            dVar.a("initial_sdk_init_state", str.toString());
            ((com.moloco.sdk.acm.recorder.c) bVar4).a(dVar);
            com.moloco.sdk.acm.recorder.b bVar5 = this.g;
            iVar.a(dVar2.c(), "success");
            ((com.moloco.sdk.acm.recorder.c) bVar5).b(iVar);
            this.f.b.getClass();
            nVarD.a(j, System.currentTimeMillis());
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Created " + tVar2 + " ad with adUnitId: " + this.f1648h, null, false, 12, null);
            return new m0(nVarD);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdCreator$createAnchoredAdaptiveBanner$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {263}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public final class f extends SuspendLambda implements Function2<ws1, Continuation<? super n0>, Object> {
        public Object a;
        public Object b;
        public Object c;
        public long d;
        public int e;
        public final /* synthetic */ com.moloco.sdk.internal.publisher.k f;
        public final /* synthetic */ com.moloco.sdk.acm.recorder.b g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f1650h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f1651i;
        public final /* synthetic */ String j;
        public final /* synthetic */ Integer k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(com.moloco.sdk.internal.publisher.k kVar, com.moloco.sdk.acm.recorder.b bVar, String str, String str2, String str3, Integer num, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f = kVar;
            this.g = bVar;
            this.f1650h = str;
            this.f1651i = str2;
            this.j = str3;
            this.k = num;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super n0> continuation) {
            return ((f) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f, this.g, this.f1650h, this.f1651i, this.j, this.k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            t tVar;
            String strC;
            Object objB;
            com.moloco.sdk.acm.i iVar;
            long j;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.e;
            if (i2 == 0) {
                kotlin.b.b(obj);
                tVar = t.ANCHORED_ADAPTIVE_BANNER;
                this.f.b.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                strC = com.moloco.sdk.internal.publisher.k.c(this.f);
                com.moloco.sdk.acm.i iVarC = ((com.moloco.sdk.acm.recorder.c) this.g).c(com.moloco.sdk.internal.client_metrics_data.e.CreateAd.c());
                iVarC.a(com.moloco.sdk.internal.client_metrics_data.d.AdType.c(), tVar.name());
                iVarC.a("initial_sdk_init_state", strC);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Creating " + tVar + " ad with adUnitId: " + this.f1650h, null, false, 12, null);
                com.moloco.sdk.internal.publisher.k kVar = this.f;
                Function1 function1 = kVar.d;
                com.moloco.sdk.acm.recorder.b bVar = this.g;
                this.a = tVar;
                this.b = strC;
                this.c = iVarC;
                this.d = jCurrentTimeMillis;
                this.e = 1;
                objB = com.moloco.sdk.internal.publisher.k.b(kVar, function1, tVar, bVar, this);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
                iVar = iVarC;
                j = jCurrentTimeMillis;
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = this.d;
                com.moloco.sdk.acm.i iVar2 = (com.moloco.sdk.acm.i) this.c;
                strC = (String) this.b;
                tVar = (t) this.a;
                kotlin.b.b(obj);
                iVar = iVar2;
                objB = obj;
            }
            String str = strC;
            t tVar2 = tVar;
            com.moloco.sdk.internal.h hVar = (com.moloco.sdk.internal.h) objB;
            if (hVar == null) {
                MolocoAdError.AdCreateError adCreateErrorA = com.moloco.sdk.internal.publisher.k.a(this.f, this.f1650h, str, iVar, tVar2, this.g);
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdCreator", "Failed to create " + tVar2 + " with reason: " + adCreateErrorA, null, false, 12, null);
                return new l0(adCreateErrorA);
            }
            Context contextB = w.b(null);
            com.moloco.sdk.internal.services.p pVarA = com.moloco.sdk.service_locator.b.a();
            String str2 = this.f1650h;
            s0 s0Var = new s0();
            p0 p0VarA = com.moloco.sdk.service_locator.h.a();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b(this.f1651i);
            AdFormatType adFormatType = AdFormatType.ANCHORED_ADAPTIVE_BANNER;
            e62 e62Var = new e62(adFormatType, com.facebook.appevents.i.a(this.j));
            com.moloco.sdk.internal.b bVarC = com.moloco.sdk.service_locator.h.c();
            com.moloco.sdk.internal.v vVar = new com.moloco.sdk.internal.v(this.k);
            com.moloco.sdk.acm.recorder.b bVar3 = this.g;
            com.moloco.sdk.internal.i iVar3 = (com.moloco.sdk.internal.i) hVar;
            pVarA.getClass();
            str2.getClass();
            bVarC.getClass();
            bVar3.getClass();
            n nVarD = w.d(contextB, pVarA, iVar3.b, str2, iVar3.a(), p0VarA, bVar2, e62Var, bVarC, vVar, iVar3.c, bVar3, s0Var, adFormatType);
            com.moloco.sdk.acm.recorder.b bVar4 = this.g;
            com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.CreateAd.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.Result;
            dVar.a(dVar2.c(), "success");
            dVar.a(com.moloco.sdk.internal.client_metrics_data.d.AdType.c(), tVar2.name());
            dVar.a("initial_sdk_init_state", str.toString());
            ((com.moloco.sdk.acm.recorder.c) bVar4).a(dVar);
            com.moloco.sdk.acm.recorder.b bVar5 = this.g;
            iVar.a(dVar2.c(), "success");
            ((com.moloco.sdk.acm.recorder.c) bVar5).b(iVar);
            this.f.b.getClass();
            nVarD.a(j, System.currentTimeMillis());
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Created " + tVar2 + " ad with adUnitId: " + this.f1650h, null, false, 12, null);
            return new m0(nVarD);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdCreator$createBanner$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {71}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public final class g extends SuspendLambda implements Function2<ws1, Continuation<? super n0>, Object> {
        public Object a;
        public Object b;
        public Object c;
        public long d;
        public int e;
        public final /* synthetic */ com.moloco.sdk.internal.publisher.k f;
        public final /* synthetic */ com.moloco.sdk.acm.recorder.b g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f1652h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f1653i;
        public final /* synthetic */ String j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(com.moloco.sdk.internal.publisher.k kVar, com.moloco.sdk.acm.recorder.b bVar, String str, String str2, String str3, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f = kVar;
            this.g = bVar;
            this.f1652h = str;
            this.f1653i = str2;
            this.j = str3;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super n0> continuation) {
            return ((g) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f, this.g, this.f1652h, this.f1653i, this.j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            t tVar;
            String strC;
            Object objB;
            com.moloco.sdk.acm.i iVar;
            long j;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.e;
            if (i2 == 0) {
                kotlin.b.b(obj);
                tVar = t.BANNER;
                this.f.b.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                strC = com.moloco.sdk.internal.publisher.k.c(this.f);
                com.moloco.sdk.acm.i iVarC = ((com.moloco.sdk.acm.recorder.c) this.g).c(com.moloco.sdk.internal.client_metrics_data.e.CreateAd.c());
                iVarC.a(com.moloco.sdk.internal.client_metrics_data.d.AdType.c(), tVar.name());
                iVarC.a("initial_sdk_init_state", strC);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Creating " + tVar + " ad with adUnitId: " + this.f1652h, null, false, 12, null);
                com.moloco.sdk.internal.publisher.k kVar = this.f;
                Function1 function1 = kVar.d;
                com.moloco.sdk.acm.recorder.b bVar = this.g;
                this.a = tVar;
                this.b = strC;
                this.c = iVarC;
                this.d = jCurrentTimeMillis;
                this.e = 1;
                objB = com.moloco.sdk.internal.publisher.k.b(kVar, function1, tVar, bVar, this);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
                iVar = iVarC;
                j = jCurrentTimeMillis;
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = this.d;
                com.moloco.sdk.acm.i iVar2 = (com.moloco.sdk.acm.i) this.c;
                strC = (String) this.b;
                tVar = (t) this.a;
                kotlin.b.b(obj);
                iVar = iVar2;
                objB = obj;
            }
            String str = strC;
            t tVar2 = tVar;
            com.moloco.sdk.internal.h hVar = (com.moloco.sdk.internal.h) objB;
            if (hVar == null) {
                MolocoAdError.AdCreateError adCreateErrorA = com.moloco.sdk.internal.publisher.k.a(this.f, this.f1652h, str, iVar, tVar2, this.g);
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdCreator", "Failed to create " + tVar2 + " with reason: " + adCreateErrorA, null, false, 12, null);
                return new l0(adCreateErrorA);
            }
            Context contextB = w.b(null);
            com.moloco.sdk.internal.services.p pVarA = com.moloco.sdk.service_locator.b.a();
            String str2 = this.f1652h;
            s0 s0Var = new s0();
            p0 p0VarA = com.moloco.sdk.service_locator.h.a();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b(this.f1653i);
            AdFormatType adFormatType = AdFormatType.BANNER;
            e62 e62Var = new e62(adFormatType, com.facebook.appevents.i.a(this.j));
            com.moloco.sdk.internal.b bVarC = com.moloco.sdk.service_locator.h.c();
            com.moloco.sdk.internal.y yVar = com.moloco.sdk.internal.y.d;
            com.moloco.sdk.acm.recorder.b bVar3 = this.g;
            com.moloco.sdk.internal.i iVar3 = (com.moloco.sdk.internal.i) hVar;
            pVarA.getClass();
            str2.getClass();
            bVarC.getClass();
            bVar3.getClass();
            n nVarD = w.d(contextB, pVarA, iVar3.b, str2, iVar3.a(), p0VarA, bVar2, e62Var, bVarC, yVar, iVar3.c, bVar3, s0Var, adFormatType);
            com.moloco.sdk.acm.recorder.b bVar4 = this.g;
            com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.CreateAd.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.Result;
            dVar.a(dVar2.c(), "success");
            dVar.a(com.moloco.sdk.internal.client_metrics_data.d.AdType.c(), tVar2.name());
            dVar.a("initial_sdk_init_state", str);
            ((com.moloco.sdk.acm.recorder.c) bVar4).a(dVar);
            com.moloco.sdk.acm.recorder.b bVar5 = this.g;
            iVar.a(dVar2.c(), "success");
            ((com.moloco.sdk.acm.recorder.c) bVar5).b(iVar);
            this.f.b.getClass();
            nVarD.a(j, System.currentTimeMillis());
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Created " + tVar2 + " ad with adUnitId: " + this.f1652h, null, false, 12, null);
            return new m0(nVarD);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdCreator$createBannerTablet$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public final class h extends SuspendLambda implements Function2<ws1, Continuation<? super n0>, Object> {
        public Object a;
        public Object b;
        public Object c;
        public long d;
        public int e;
        public final /* synthetic */ com.moloco.sdk.internal.publisher.k f;
        public final /* synthetic */ com.moloco.sdk.acm.recorder.b g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f1654h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f1655i;
        public final /* synthetic */ String j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(com.moloco.sdk.internal.publisher.k kVar, com.moloco.sdk.acm.recorder.b bVar, String str, String str2, String str3, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f = kVar;
            this.g = bVar;
            this.f1654h = str;
            this.f1655i = str2;
            this.j = str3;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super n0> continuation) {
            return ((h) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f, this.g, this.f1654h, this.f1655i, this.j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            t tVar;
            String strC;
            Object objB;
            com.moloco.sdk.acm.i iVar;
            long j;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.e;
            if (i2 == 0) {
                kotlin.b.b(obj);
                tVar = t.BANNER_TABLET;
                this.f.b.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                strC = com.moloco.sdk.internal.publisher.k.c(this.f);
                com.moloco.sdk.acm.i iVarC = ((com.moloco.sdk.acm.recorder.c) this.g).c(com.moloco.sdk.internal.client_metrics_data.e.CreateAd.c());
                iVarC.a(com.moloco.sdk.internal.client_metrics_data.d.AdType.c(), tVar.name());
                iVarC.a("initial_sdk_init_state", strC);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Creating " + tVar + " ad with adUnitId: " + this.f1654h, null, false, 12, null);
                com.moloco.sdk.internal.publisher.k kVar = this.f;
                Function1 function1 = kVar.d;
                com.moloco.sdk.acm.recorder.b bVar = this.g;
                this.a = tVar;
                this.b = strC;
                this.c = iVarC;
                this.d = jCurrentTimeMillis;
                this.e = 1;
                objB = com.moloco.sdk.internal.publisher.k.b(kVar, function1, tVar, bVar, this);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
                iVar = iVarC;
                j = jCurrentTimeMillis;
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = this.d;
                com.moloco.sdk.acm.i iVar2 = (com.moloco.sdk.acm.i) this.c;
                strC = (String) this.b;
                tVar = (t) this.a;
                kotlin.b.b(obj);
                iVar = iVar2;
                objB = obj;
            }
            String str = strC;
            t tVar2 = tVar;
            com.moloco.sdk.internal.h hVar = (com.moloco.sdk.internal.h) objB;
            if (hVar == null) {
                MolocoAdError.AdCreateError adCreateErrorA = com.moloco.sdk.internal.publisher.k.a(this.f, this.f1654h, str, iVar, tVar2, this.g);
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdCreator", "Failed to create " + tVar2 + " with reason: " + adCreateErrorA, null, false, 12, null);
                return new l0(adCreateErrorA);
            }
            Context contextB = w.b(null);
            com.moloco.sdk.internal.services.p pVarA = com.moloco.sdk.service_locator.b.a();
            String str2 = this.f1654h;
            s0 s0Var = new s0();
            p0 p0VarA = com.moloco.sdk.service_locator.h.a();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b(this.f1655i);
            AdFormatType adFormatType = AdFormatType.BANNER;
            e62 e62Var = new e62(adFormatType, com.facebook.appevents.i.a(this.j));
            com.moloco.sdk.internal.b bVarC = com.moloco.sdk.service_locator.h.c();
            com.moloco.sdk.internal.y yVar = com.moloco.sdk.internal.y.e;
            com.moloco.sdk.acm.recorder.b bVar3 = this.g;
            com.moloco.sdk.internal.i iVar3 = (com.moloco.sdk.internal.i) hVar;
            pVarA.getClass();
            str2.getClass();
            bVarC.getClass();
            bVar3.getClass();
            n nVarD = w.d(contextB, pVarA, iVar3.b, str2, iVar3.a(), p0VarA, bVar2, e62Var, bVarC, yVar, iVar3.c, bVar3, s0Var, adFormatType);
            com.moloco.sdk.acm.recorder.b bVar4 = this.g;
            com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.CreateAd.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.Result;
            dVar.a(dVar2.c(), "success");
            dVar.a(com.moloco.sdk.internal.client_metrics_data.d.AdType.c(), tVar2.name());
            dVar.a("initial_sdk_init_state", str);
            ((com.moloco.sdk.acm.recorder.c) bVar4).a(dVar);
            com.moloco.sdk.acm.recorder.b bVar5 = this.g;
            iVar.a(dVar2.c(), "success");
            ((com.moloco.sdk.acm.recorder.c) bVar5).b(iVar);
            this.f.b.getClass();
            nVarD.a(j, System.currentTimeMillis());
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Created " + tVar2 + " ad with adUnitId: " + this.f1654h, null, false, 12, null);
            return new m0(nVarD);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdCreator$createInterstitial$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {357}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public final class i extends SuspendLambda implements Function2<ws1, Continuation<? super n0>, Object> {
        public Object a;
        public Object b;
        public Object c;
        public long d;
        public int e;
        public final /* synthetic */ com.moloco.sdk.internal.publisher.k f;
        public final /* synthetic */ com.moloco.sdk.acm.recorder.b g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f1656h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f1657i;
        public final /* synthetic */ String j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(com.moloco.sdk.internal.publisher.k kVar, com.moloco.sdk.acm.recorder.b bVar, String str, String str2, String str3, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f = kVar;
            this.g = bVar;
            this.f1656h = str;
            this.f1657i = str2;
            this.j = str3;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super n0> continuation) {
            return ((i) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f, this.g, this.f1656h, this.f1657i, this.j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            t tVar;
            String strC;
            Object objB;
            com.moloco.sdk.acm.i iVar;
            long j;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.e;
            if (i2 == 0) {
                kotlin.b.b(obj);
                tVar = t.INTERSTITIAL;
                this.f.b.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                strC = com.moloco.sdk.internal.publisher.k.c(this.f);
                com.moloco.sdk.acm.i iVarC = ((com.moloco.sdk.acm.recorder.c) this.g).c(com.moloco.sdk.internal.client_metrics_data.e.CreateAd.c());
                iVarC.a(com.moloco.sdk.internal.client_metrics_data.d.AdType.c(), tVar.name());
                iVarC.a("initial_sdk_init_state", strC);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Creating " + tVar + " ad with adUnitId: " + this.f1656h, null, false, 12, null);
                com.moloco.sdk.internal.publisher.k kVar = this.f;
                Function1 function1 = kVar.d;
                com.moloco.sdk.acm.recorder.b bVar = this.g;
                this.a = tVar;
                this.b = strC;
                this.c = iVarC;
                this.d = jCurrentTimeMillis;
                this.e = 1;
                objB = com.moloco.sdk.internal.publisher.k.b(kVar, function1, tVar, bVar, this);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
                iVar = iVarC;
                j = jCurrentTimeMillis;
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = this.d;
                com.moloco.sdk.acm.i iVar2 = (com.moloco.sdk.acm.i) this.c;
                strC = (String) this.b;
                tVar = (t) this.a;
                kotlin.b.b(obj);
                iVar = iVar2;
                objB = obj;
            }
            String str = strC;
            t tVar2 = tVar;
            com.moloco.sdk.internal.h hVar = (com.moloco.sdk.internal.h) objB;
            if (hVar == null) {
                MolocoAdError.AdCreateError adCreateErrorA = com.moloco.sdk.internal.publisher.k.a(this.f, this.f1656h, str, iVar, tVar2, this.g);
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdCreator", "Failed to create " + tVar2 + " with reason: " + adCreateErrorA, null, false, 12, null);
                return new l0(adCreateErrorA);
            }
            Context contextB = w.b(null);
            com.moloco.sdk.internal.services.p pVarA = com.moloco.sdk.service_locator.b.a();
            String str2 = this.f1656h;
            p0 p0VarA = com.moloco.sdk.service_locator.h.a();
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f fVarB = com.moloco.sdk.service_locator.j.b();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b(this.f1657i);
            AdFormatType adFormatType = AdFormatType.INTERSTITIAL;
            e62 e62Var = new e62(adFormatType, com.facebook.appevents.i.o(this.j));
            com.moloco.sdk.acm.recorder.b bVar3 = this.g;
            pVarA.getClass();
            str2.getClass();
            fVarB.getClass();
            bVar3.getClass();
            com.moloco.sdk.internal.publisher.c cVar = new com.moloco.sdk.internal.publisher.c(new i0(contextB, pVarA, ((com.moloco.sdk.internal.i) hVar).b, str2, fVarB, p0VarA, new com.moloco.sdk.acm.http.b(2), new com.facebook.react.d(), adFormatType, bVar2, e62Var, bVar3));
            com.moloco.sdk.acm.recorder.b bVar4 = this.g;
            com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.CreateAd.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.Result;
            dVar.a(dVar2.c(), "success");
            dVar.a(com.moloco.sdk.internal.client_metrics_data.d.AdType.c(), tVar2.name());
            dVar.a("initial_sdk_init_state", str.toString());
            ((com.moloco.sdk.acm.recorder.c) bVar4).a(dVar);
            com.moloco.sdk.acm.recorder.b bVar5 = this.g;
            iVar.a(dVar2.c(), "success");
            ((com.moloco.sdk.acm.recorder.c) bVar5).b(iVar);
            this.f.b.getClass();
            cVar.a(j, System.currentTimeMillis());
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Created " + tVar2 + " ad with adUnitId: " + this.f1656h, null, false, 12, null);
            return new m0(cVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdCreator$createMREC$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {171}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public final class j extends SuspendLambda implements Function2<ws1, Continuation<? super n0>, Object> {
        public Object a;
        public Object b;
        public Object c;
        public long d;
        public int e;
        public final /* synthetic */ com.moloco.sdk.internal.publisher.k f;
        public final /* synthetic */ com.moloco.sdk.acm.recorder.b g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f1658h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f1659i;
        public final /* synthetic */ String j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(com.moloco.sdk.internal.publisher.k kVar, com.moloco.sdk.acm.recorder.b bVar, String str, String str2, String str3, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f = kVar;
            this.g = bVar;
            this.f1658h = str;
            this.f1659i = str2;
            this.j = str3;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super n0> continuation) {
            return ((j) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f, this.g, this.f1658h, this.f1659i, this.j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            t tVar;
            String strC;
            Object objB;
            com.moloco.sdk.acm.i iVar;
            long j;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.e;
            if (i2 == 0) {
                kotlin.b.b(obj);
                tVar = t.MREC;
                this.f.b.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                strC = com.moloco.sdk.internal.publisher.k.c(this.f);
                com.moloco.sdk.acm.i iVarC = ((com.moloco.sdk.acm.recorder.c) this.g).c(com.moloco.sdk.internal.client_metrics_data.e.CreateAd.c());
                iVarC.a(com.moloco.sdk.internal.client_metrics_data.d.AdType.c(), tVar.name());
                iVarC.a("initial_sdk_init_state", strC);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Creating " + tVar + " ad with adUnitId: " + this.f1658h, null, false, 12, null);
                com.moloco.sdk.internal.publisher.k kVar = this.f;
                Function1 function1 = kVar.d;
                com.moloco.sdk.acm.recorder.b bVar = this.g;
                this.a = tVar;
                this.b = strC;
                this.c = iVarC;
                this.d = jCurrentTimeMillis;
                this.e = 1;
                objB = com.moloco.sdk.internal.publisher.k.b(kVar, function1, tVar, bVar, this);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
                iVar = iVarC;
                j = jCurrentTimeMillis;
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = this.d;
                com.moloco.sdk.acm.i iVar2 = (com.moloco.sdk.acm.i) this.c;
                strC = (String) this.b;
                tVar = (t) this.a;
                kotlin.b.b(obj);
                iVar = iVar2;
                objB = obj;
            }
            String str = strC;
            t tVar2 = tVar;
            com.moloco.sdk.internal.h hVar = (com.moloco.sdk.internal.h) objB;
            if (hVar == null) {
                MolocoAdError.AdCreateError adCreateErrorA = com.moloco.sdk.internal.publisher.k.a(this.f, this.f1658h, str, iVar, tVar2, this.g);
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdCreator", "Failed to create " + tVar2 + " with reason: " + adCreateErrorA, null, false, 12, null);
                return new l0(adCreateErrorA);
            }
            Context contextB = w.b(null);
            com.moloco.sdk.internal.services.p pVarA = com.moloco.sdk.service_locator.b.a();
            String str2 = this.f1658h;
            s0 s0Var = new s0();
            p0 p0VarA = com.moloco.sdk.service_locator.h.a();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b(this.f1659i);
            AdFormatType adFormatType = AdFormatType.MREC;
            e62 e62Var = new e62(adFormatType, com.facebook.appevents.i.a(this.j));
            com.moloco.sdk.internal.b bVarC = com.moloco.sdk.service_locator.h.c();
            com.moloco.sdk.internal.y yVar = com.moloco.sdk.internal.y.c;
            com.moloco.sdk.acm.recorder.b bVar3 = this.g;
            com.moloco.sdk.internal.i iVar3 = (com.moloco.sdk.internal.i) hVar;
            pVarA.getClass();
            str2.getClass();
            bVarC.getClass();
            bVar3.getClass();
            n nVarD = w.d(contextB, pVarA, iVar3.b, str2, iVar3.a(), p0VarA, bVar2, e62Var, bVarC, yVar, iVar3.c, bVar3, s0Var, adFormatType);
            com.moloco.sdk.acm.recorder.b bVar4 = this.g;
            com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.CreateAd.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.Result;
            dVar.a(dVar2.c(), "success");
            dVar.a(com.moloco.sdk.internal.client_metrics_data.d.AdType.c(), tVar2.name());
            dVar.a("initial_sdk_init_state", str.toString());
            ((com.moloco.sdk.acm.recorder.c) bVar4).a(dVar);
            com.moloco.sdk.acm.recorder.b bVar5 = this.g;
            iVar.a(dVar2.c(), "success");
            ((com.moloco.sdk.acm.recorder.c) bVar5).b(iVar);
            this.f.b.getClass();
            nVarD.a(j, System.currentTimeMillis());
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Created " + tVar2 + " ad with adUnitId: " + this.f1658h, null, false, 12, null);
            return new m0(nVarD);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdCreator$createNativeAd$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {307}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public final class k extends SuspendLambda implements Function2<ws1, Continuation<? super n0>, Object> {
        public Object a;
        public Object b;
        public Object c;
        public long d;
        public int e;
        public final /* synthetic */ com.moloco.sdk.internal.publisher.k f;
        public final /* synthetic */ com.moloco.sdk.acm.recorder.b g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f1660h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f1661i;
        public final /* synthetic */ String j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(com.moloco.sdk.internal.publisher.k kVar, com.moloco.sdk.acm.recorder.b bVar, String str, String str2, String str3, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f = kVar;
            this.g = bVar;
            this.f1660h = str;
            this.f1661i = str2;
            this.j = str3;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super n0> continuation) {
            return ((k) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.f, this.g, this.f1660h, this.f1661i, this.j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            t tVar;
            String strC;
            Object objB;
            com.moloco.sdk.acm.i iVar;
            long j;
            long jP0;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.e;
            if (i2 == 0) {
                kotlin.b.b(obj);
                tVar = t.NATIVE_AD_MEDIATION;
                this.f.b.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                strC = com.moloco.sdk.internal.publisher.k.c(this.f);
                com.moloco.sdk.acm.i iVarC = ((com.moloco.sdk.acm.recorder.c) this.g).c(com.moloco.sdk.internal.client_metrics_data.e.CreateAd.c());
                iVarC.a(com.moloco.sdk.internal.client_metrics_data.d.AdType.c(), tVar.name());
                iVarC.a("initial_sdk_init_state", strC);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Creating " + tVar + " ad with adUnitId: " + this.f1660h, null, false, 12, null);
                com.moloco.sdk.internal.publisher.k kVar = this.f;
                Function1 function1 = kVar.d;
                com.moloco.sdk.acm.recorder.b bVar = this.g;
                this.a = tVar;
                this.b = strC;
                this.c = iVarC;
                this.d = jCurrentTimeMillis;
                this.e = 1;
                objB = com.moloco.sdk.internal.publisher.k.b(kVar, function1, tVar, bVar, this);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
                iVar = iVarC;
                j = jCurrentTimeMillis;
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = this.d;
                com.moloco.sdk.acm.i iVar2 = (com.moloco.sdk.acm.i) this.c;
                strC = (String) this.b;
                tVar = (t) this.a;
                kotlin.b.b(obj);
                iVar = iVar2;
                objB = obj;
            }
            String str = strC;
            t tVar2 = tVar;
            com.moloco.sdk.internal.h hVar = (com.moloco.sdk.internal.h) objB;
            if (hVar == null) {
                MolocoAdError.AdCreateError adCreateErrorA = com.moloco.sdk.internal.publisher.k.a(this.f, this.f1660h, str, iVar, tVar2, this.g);
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdCreator", "Failed to create " + tVar2 + " with reason: " + adCreateErrorA, null, false, 12, null);
                return new l0(adCreateErrorA);
            }
            Context contextB = w.b(null);
            com.moloco.sdk.internal.services.p pVarA = com.moloco.sdk.service_locator.b.a();
            com.moloco.sdk.internal.services.u uVar = (com.moloco.sdk.internal.services.u) com.moloco.sdk.service_locator.e.c.getValue();
            String str2 = this.f1660h;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r rVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r();
            p0 p0VarA = com.moloco.sdk.service_locator.h.a();
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f fVarB = com.moloco.sdk.service_locator.j.b();
            com.moloco.sdk.internal.b bVarC = com.moloco.sdk.service_locator.h.c();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b(this.f1661i);
            AdFormatType adFormatType = AdFormatType.NATIVE;
            String str3 = this.j;
            if (Intrinsics.b(str3, "MAX")) {
                jP0 = rv.p0(8, DurationUnit.SECONDS);
            } else {
                jP0 = Intrinsics.b(str3, MolocoMediationAdapter.MEDIATION_PLATFORM_NAME) ? rv.p0(58, DurationUnit.SECONDS) : rv.p0(60, DurationUnit.SECONDS);
            }
            e62 e62Var = new e62(adFormatType, jP0);
            com.moloco.sdk.internal.services.g gVarB = com.moloco.sdk.service_locator.h.b();
            com.moloco.sdk.acm.recorder.b bVar3 = this.g;
            com.moloco.sdk.internal.i iVar3 = (com.moloco.sdk.internal.i) hVar;
            pVarA.getClass();
            uVar.getClass();
            str2.getClass();
            fVarB.getClass();
            bVarC.getClass();
            gVarB.getClass();
            bVar3.getClass();
            com.moloco.sdk.internal.publisher.nativead.b bVar4 = new com.moloco.sdk.internal.publisher.nativead.b(str2, new com.moloco.sdk.internal.publisher.nativead.d(contextB, str2, new d0((com.moloco.sdk.internal.ortb.d) com.moloco.sdk.internal.ortb.e.a.getValue(), new c0()), new com.facebook.l(17), e62Var, bVar3, gVarB), new com.moloco.sdk.internal.publisher.nativead.a(contextB, rVar, bVarC, bVar2, new com.moloco.sdk.internal.b.a(iVar3, p0VarA, contextB), bVar3), pVarA, iVar3.b, p0VarA, fVarB, e62Var, bVar3);
            com.moloco.sdk.acm.recorder.b bVar5 = this.g;
            com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.CreateAd.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.Result;
            dVar.a(dVar2.c(), "success");
            dVar.a(com.moloco.sdk.internal.client_metrics_data.d.AdType.c(), tVar2.name());
            dVar.a("initial_sdk_init_state", str.toString());
            ((com.moloco.sdk.acm.recorder.c) bVar5).a(dVar);
            com.moloco.sdk.acm.recorder.b bVar6 = this.g;
            iVar.a(dVar2.c(), "success");
            ((com.moloco.sdk.acm.recorder.c) bVar6).b(iVar);
            this.f.b.getClass();
            bVar4.a(j, System.currentTimeMillis());
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Created " + tVar2 + " ad with adUnitId: " + this.f1660h, null, false, 12, null);
            return new m0(bVar4);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdCreator$createRewardedInterstitial$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {404}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public final class l extends SuspendLambda implements Function2<ws1, Continuation<? super n0>, Object> {
        public Object a;
        public Object b;
        public Object c;
        public long d;
        public int e;
        public final /* synthetic */ com.moloco.sdk.internal.publisher.k f;
        public final /* synthetic */ com.moloco.sdk.acm.recorder.b g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f1662h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f1663i;
        public final /* synthetic */ String j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(com.moloco.sdk.internal.publisher.k kVar, com.moloco.sdk.acm.recorder.b bVar, String str, String str2, String str3, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f = kVar;
            this.g = bVar;
            this.f1662h = str;
            this.f1663i = str2;
            this.j = str3;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super n0> continuation) {
            return ((l) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.f, this.g, this.f1662h, this.f1663i, this.j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            t tVar;
            String strC;
            Object objB;
            com.moloco.sdk.acm.i iVar;
            long j;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.e;
            if (i2 == 0) {
                kotlin.b.b(obj);
                tVar = t.REWARDED;
                this.f.b.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                strC = com.moloco.sdk.internal.publisher.k.c(this.f);
                com.moloco.sdk.acm.i iVarC = ((com.moloco.sdk.acm.recorder.c) this.g).c(com.moloco.sdk.internal.client_metrics_data.e.CreateAd.c());
                iVarC.a(com.moloco.sdk.internal.client_metrics_data.d.AdType.c(), tVar.name());
                iVarC.a("initial_sdk_init_state", strC);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Creating " + tVar + " ad with adUnitId: " + this.f1662h, null, false, 12, null);
                com.moloco.sdk.internal.publisher.k kVar = this.f;
                Function1 function1 = kVar.d;
                com.moloco.sdk.acm.recorder.b bVar = this.g;
                this.a = tVar;
                this.b = strC;
                this.c = iVarC;
                this.d = jCurrentTimeMillis;
                this.e = 1;
                objB = com.moloco.sdk.internal.publisher.k.b(kVar, function1, tVar, bVar, this);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
                iVar = iVarC;
                j = jCurrentTimeMillis;
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = this.d;
                com.moloco.sdk.acm.i iVar2 = (com.moloco.sdk.acm.i) this.c;
                strC = (String) this.b;
                tVar = (t) this.a;
                kotlin.b.b(obj);
                iVar = iVar2;
                objB = obj;
            }
            String str = strC;
            t tVar2 = tVar;
            com.moloco.sdk.internal.h hVar = (com.moloco.sdk.internal.h) objB;
            if (hVar == null) {
                MolocoAdError.AdCreateError adCreateErrorA = com.moloco.sdk.internal.publisher.k.a(this.f, this.f1662h, str, iVar, tVar2, this.g);
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdCreator", "Failed to create " + tVar2 + " with reason: " + adCreateErrorA, null, false, 12, null);
                return new l0(adCreateErrorA);
            }
            Context contextB = w.b(null);
            com.moloco.sdk.internal.services.p pVarA = com.moloco.sdk.service_locator.b.a();
            String str2 = this.f1662h;
            p0 p0VarA = com.moloco.sdk.service_locator.h.a();
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f fVarB = com.moloco.sdk.service_locator.j.b();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b(this.f1663i);
            AdFormatType adFormatType = AdFormatType.REWARDED;
            e62 e62Var = new e62(adFormatType, com.facebook.appevents.i.o(this.j));
            com.moloco.sdk.acm.recorder.b bVar3 = this.g;
            com.moloco.sdk.internal.services.config.a aVar = (com.moloco.sdk.internal.services.config.a) com.moloco.sdk.service_locator.c.a.getValue();
            pVarA.getClass();
            str2.getClass();
            fVarB.getClass();
            bVar3.getClass();
            aVar.getClass();
            com.moloco.sdk.internal.publisher.g gVar = new com.moloco.sdk.internal.publisher.g(new i0(contextB, pVarA, ((com.moloco.sdk.internal.i) hVar).b, str2, fVarB, p0VarA, new com.moloco.sdk.acm.http.b(3), new com.facebook.react.d(), adFormatType, bVar2, e62Var, bVar3), str2, aVar, bVar3);
            com.moloco.sdk.acm.recorder.b bVar4 = this.g;
            com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.CreateAd.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.Result;
            dVar.a(dVar2.c(), "success");
            dVar.a(com.moloco.sdk.internal.client_metrics_data.d.AdType.c(), tVar2.name());
            dVar.a("initial_sdk_init_state", str);
            ((com.moloco.sdk.acm.recorder.c) bVar4).a(dVar);
            com.moloco.sdk.acm.recorder.b bVar5 = this.g;
            iVar.a(dVar2.c(), "success");
            ((com.moloco.sdk.acm.recorder.c) bVar5).b(iVar);
            this.f.b.getClass();
            gVar.a(j, System.currentTimeMillis());
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Created " + tVar2 + " ad with adUnitId: " + this.f1662h, null, false, 12, null);
            return new m0(gVar);
        }
    }

    public b(AdShowListener adShowListener, com.moloco.sdk.internal.services.p pVar, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar, Function0 function0, Function0 function1, o0 o0Var, com.moloco.sdk.internal.t tVar, AdFormatType adFormatType, com.moloco.sdk.acm.recorder.b bVar, com.facebook.d dVar, Function0 function2) {
        pVar.getClass();
        iVar.getClass();
        adFormatType.getClass();
        bVar.getClass();
        this.a = adShowListener;
        this.b = pVar;
        this.c = iVar;
        this.d = function0;
        this.e = function1;
        this.f = o0Var;
        this.g = tVar;
        this.f1646h = adFormatType;
        this.f1647i = bVar;
        this.j = dVar;
        this.k = function2;
    }

    public final void b(com.moloco.sdk.internal.e0 e0Var) {
        String str;
        e0Var.getClass();
        MolocoAdError molocoAdError = e0Var.a;
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, "InternalAdShowListenerImpl", "onAdShowFailed: " + e0Var, false, 4, null);
        com.moloco.sdk.internal.ortb.model.i iVar = (com.moloco.sdk.internal.ortb.model.i) this.d.invoke();
        if (iVar != null && (str = iVar.d) != null) {
            this.f.a(str, System.currentTimeMillis(), e0Var);
        }
        com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.ShowAdFailed.c());
        String strC = com.moloco.sdk.internal.client_metrics_data.d.AdType.c();
        String lowerCase = this.f1646h.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        dVar.a(strC, lowerCase);
        dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), String.valueOf(molocoAdError.getErrorType()));
        ((com.moloco.sdk.acm.recorder.c) this.f1647i).a(dVar);
        AdShowListener adShowListener = this.a;
        if (adShowListener != null) {
            adShowListener.onAdShowFailed(molocoAdError);
        }
    }

    @Override // com.moloco.sdk.internal.publisher.a
    public final void e(MolocoAd molocoAd, String str) {
        String str2;
        molocoAd.getClass();
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sb = new StringBuilder("onAdShowSuccess: ");
        sb.append(molocoAd);
        sb.append(", creativeType: ");
        Function0 function0 = this.k;
        sb.append(function0 != null ? (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j) function0.invoke() : null);
        MolocoLogger.debug$default(molocoLogger, "InternalAdShowListenerImpl", sb.toString(), false, 4, null);
        com.moloco.sdk.internal.ortb.model.i iVar = (com.moloco.sdk.internal.ortb.model.i) this.d.invoke();
        if (iVar != null && (str2 = iVar.e) != null) {
            this.f.a(str2, System.currentTimeMillis(), null);
        }
        ((AtomicBoolean) this.j.c).set(false);
        s sVar = (s) this.e.invoke();
        if (sVar != null) {
            ki1.C(com.moloco.sdk.internal.scheduling.a.a, null, null, new B$b(this, System.currentTimeMillis(), sVar, null), 3);
        }
        com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.ShowAdSuccess.c());
        String strC = com.moloco.sdk.internal.client_metrics_data.d.AdType.c();
        String lowerCase = this.f1646h.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        dVar.a(strC, lowerCase);
        h1.g(dVar, function0);
        if (str != null) {
            dVar.a(com.moloco.sdk.internal.client_metrics_data.d.ParentViewType.c(), str);
        }
        ((com.moloco.sdk.acm.recorder.c) this.f1647i).a(dVar);
        AdShowListener adShowListener = this.a;
        if (adShowListener != null) {
            adShowListener.onAdShowSuccess(molocoAd);
        }
    }

    @Override // com.moloco.sdk.internal.publisher.a
    public final void onAdClicked(MolocoAd molocoAd) {
        String str;
        molocoAd.getClass();
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.debug$default(molocoLogger, "InternalAdShowListenerImpl", "onAdClicked: " + molocoAd, false, 4, null);
        com.moloco.sdk.internal.services.p pVar = this.b;
        ki1.C(pVar.c, null, null, new com.moloco.sdk.internal.services.g.c(pVar, null), 3);
        com.moloco.sdk.internal.ortb.model.i iVar = (com.moloco.sdk.internal.ortb.model.i) this.d.invoke();
        if (iVar != null && (str = iVar.f) != null) {
            this.f.a(str, System.currentTimeMillis(), null);
        }
        com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.AdClicked.c());
        com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.AdType;
        String strC = dVar2.c();
        AdFormatType adFormatType = this.f1646h;
        String strName = adFormatType.name();
        Locale locale = Locale.ROOT;
        String lowerCase = strName.toLowerCase(locale);
        lowerCase.getClass();
        dVar.a(strC, lowerCase);
        h1.g(dVar, this.k);
        ((com.moloco.sdk.acm.recorder.c) this.f1647i).a(dVar);
        com.facebook.d dVar3 = this.j;
        AtomicBoolean atomicBoolean = (AtomicBoolean) dVar3.c;
        if (atomicBoolean.compareAndSet(false, true)) {
            MolocoLogger.info$default(molocoLogger, "AcmClickDeduper", "Deduped click logged", null, false, 12, null);
            com.moloco.sdk.acm.recorder.b bVar = (com.moloco.sdk.acm.recorder.b) dVar3.b;
            com.moloco.sdk.acm.d dVar4 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.AdClickedDeduped.c());
            String strC2 = dVar2.c();
            String lowerCase2 = adFormatType.name().toLowerCase(locale);
            lowerCase2.getClass();
            dVar4.a(strC2, lowerCase2);
            ((com.moloco.sdk.acm.recorder.c) bVar).a(dVar4);
        }
        atomicBoolean.set(true);
        AdShowListener adShowListener = this.a;
        if (adShowListener != null) {
            adShowListener.onAdClicked(molocoAd);
        }
    }

    @Override // com.moloco.sdk.internal.publisher.a
    public final void onAdHidden(MolocoAd molocoAd) {
        String str;
        molocoAd.getClass();
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, "InternalAdShowListenerImpl", "onAdHidden: " + molocoAd, false, 4, null);
        com.moloco.sdk.internal.ortb.model.i iVar = (com.moloco.sdk.internal.ortb.model.i) this.d.invoke();
        if (iVar != null && (str = iVar.g) != null) {
            this.f.a(str, System.currentTimeMillis(), null);
        }
        com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.AdHidden.c());
        String strC = com.moloco.sdk.internal.client_metrics_data.d.AdType.c();
        String lowerCase = this.f1646h.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        dVar.a(strC, lowerCase);
        h1.g(dVar, this.k);
        ((com.moloco.sdk.acm.recorder.c) this.f1647i).a(dVar);
        AdShowListener adShowListener = this.a;
        if (adShowListener != null) {
            adShowListener.onAdHidden(molocoAd);
        }
    }

    @Override // com.moloco.sdk.internal.publisher.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g
    public final void a() {
    }

    @Override // com.moloco.sdk.internal.publisher.a
    public final void b() {
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, "InternalAdShowListenerImpl", "onCloseOrSkipButtonShown triggered in InternalAdShowListenerImpl", false, 4, null);
    }
}
