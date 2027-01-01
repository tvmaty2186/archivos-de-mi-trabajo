package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.g;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.StaticAdActivity;
import defpackage.cd1;
import defpackage.cv9;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.l57;
import defpackage.m55;
import defpackage.rj9;
import defpackage.ws1;
import defpackage.xh5;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.StaticFullscreenAdImpl$show$1", f = "StaticFullscreenAd.kt", i = {0}, l = {104}, m = "invokeSuspend", n = {"eventHandlers"}, s = {"L$0"})
public final class H$b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ j c;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.k d;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i e;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        public a(Object obj) {
            super(0, obj, j.class, "onClose", "onClose()V", 0);
        }

        public final void a() {
            kotlinx.coroutines.flow.f0 f0Var = ((j) this.receiver).f1726h;
            Boolean bool = Boolean.FALSE;
            f0Var.getClass();
            f0Var.k(null, bool);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.StaticFullscreenAdImpl$show$1$eventHandlers$1", f = "StaticFullscreenAd.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ j b;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i c;

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.StaticFullscreenAdImpl$show$1$eventHandlers$1$error$1", f = "StaticFullscreenAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<g, Continuation<? super Boolean>, Object> {
            public int a;
            public /* synthetic */ Object b;

            public a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(g gVar, Continuation<? super Boolean> continuation) {
                return ((a) create(gVar, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(continuation);
                aVar.b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                m55.getCOROUTINE_SUSPENDED();
                if (this.a == 0) {
                    kotlin.b.b(obj);
                    return Boxing.boxBoolean(((g) this.b) != null);
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(j jVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i iVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.b = jVar;
            this.c = iVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i iVar;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.j jVar;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                cv9 unrecoverableError = this.b.f.getUnrecoverableError();
                a aVar = new a(null);
                this.a = 1;
                obj = kotlinx.coroutines.flow.e.k(unrecoverableError, aVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            g gVar = (g) obj;
            if (gVar != null && (iVar = this.c) != null) {
                int i3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.h.a[gVar.ordinal()];
                if (i3 == 1) {
                    jVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.j.STATIC_FULLSCREEN_AD_UNKNOWN_ERROR;
                } else if (i3 == 2) {
                    jVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.j.STATIC_FULLSCREEN_AD_WEBVIEW_DATA_WITH_DEFAULT_BASE_URL_ERROR;
                } else if (i3 == 3) {
                    jVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.j.STATIC_FULLSCREEN_AD_WEBVIEW_RECEIVED_ERROR;
                } else if (i3 == 4) {
                    jVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.j.STATIC_FULLSCREEN_AD_WEBVIEW_RENDER_PROCESS_GONE_ERROR;
                } else {
                    if (i3 != 5) {
                        l2c.g();
                        return null;
                    }
                    jVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.j.STATIC_FULLSCREEN_AD_NON_HTML_ADM_ERROR;
                }
                iVar.a(jVar);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.StaticFullscreenAdImpl$show$1$eventHandlers$2", f = "StaticFullscreenAd.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ j b;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(j jVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i iVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.b = jVar;
            this.c = iVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((c) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                rj9 clickthroughEvent = this.b.f.getClickthroughEvent();
                com.moloco.sdk.internal.publisher.a0 a0Var = new com.moloco.sdk.internal.publisher.a0(this.c, 3);
                this.a = 1;
                if (clickthroughEvent.collect(a0Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            l57.j();
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H$b(j jVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.k kVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i iVar, Continuation<? super H$b> continuation) {
        super(2, continuation);
        this.c = jVar;
        this.d = kVar;
        this.e = iVar;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((H$b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        H$b h$b = new H$b(this.c, this.d, this.e, continuation);
        h$b.b = obj;
        return h$b;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00a3 A[LOOP:0: B:20:0x009d->B:22:0x00a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x00cc A[LOOP:1: B:30:0x00c6->B:32:0x00cc, LOOP_END] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z;
        List list;
        Iterator it;
        Iterator it2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.a;
        if (i2 != 0) {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = (List) this.b;
            try {
                kotlin.b.b(obj);
                z = false;
                it2 = list.iterator();
                while (it2.hasNext()) {
                    ((xh5) it2.next()).h(null);
                }
                this.c.f1726h.j(Boxing.boxBoolean(z));
                return Unit.a;
            } catch (Throwable th) {
                th = th;
                z = false;
                it = list.iterator();
                while (it.hasNext()) {
                    ((xh5) it.next()).h(null);
                }
                this.c.f1726h.j(Boxing.boxBoolean(z));
                throw th;
            }
        }
        kotlin.b.b(obj);
        ws1 ws1Var = (ws1) this.b;
        List listI = cd1.i(ki1.C(ws1Var, null, null, new b(this.c, this.e, null), 3), ki1.C(ws1Var, null, null, new c(this.c, this.e, null), 3));
        try {
            this.c.f1726h.j(Boxing.boxBoolean(true));
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.b bVar = StaticAdActivity.x;
            j jVar = this.c;
            Context context = jVar.a;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a aVar = jVar.f;
            a aVar2 = new a(this.c);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i iVar = this.e;
            com.moloco.sdk.acm.services.d dVar = new com.moloco.sdk.acm.services.d(iVar, 10);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.k kVar = this.d;
            j jVar2 = this.c;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar2 = jVar2.b;
            com.moloco.sdk.acm.recorder.b bVar3 = jVar2.c;
            z = false;
            try {
                com.moloco.sdk.acm.db.b bVar4 = new com.moloco.sdk.acm.db.b(iVar, 7);
                this.b = listI;
                this.a = 1;
                if (bVar.a(context, aVar, aVar2, dVar, kVar, bVar2, bVar3, bVar4, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list = listI;
                it2 = list.iterator();
                while (it2.hasNext()) {
                    ((xh5) it2.next()).h(null);
                }
                this.c.f1726h.j(Boxing.boxBoolean(z));
                return Unit.a;
            } catch (Throwable th2) {
                th = th2;
                list = listI;
                it = list.iterator();
                while (it.hasNext()) {
                    ((xh5) it.next()).h(null);
                }
                this.c.f1726h.j(Boxing.boxBoolean(z));
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            z = false;
        }
    }

    public static final Unit a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i iVar) {
        if (iVar != null) {
            iVar.b();
        }
        return Unit.a;
    }

    public static final Unit a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i iVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar) {
        if (iVar != null) {
            iVar.a(cVar);
        }
        return Unit.a;
    }
}
