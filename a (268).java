package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad;

import android.content.Context;
import com.facebook.login.j;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.s;
import defpackage.abc;
import defpackage.b46;
import defpackage.cv9;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u44;
import defpackage.uq1;
import defpackage.vr9;
import defpackage.ws1;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a implements h, f, p {
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a a;
    public final uq1 b;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.b c;
    public final c d;
    public final com.facebook.d e;
    public final Lazy f;
    public final f0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f1750h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.loader.a f1751i;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.WebviewAd$isAdDisplaying$2$1", f = "WebviewAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class b extends SuspendLambda implements u44 {
        public int a;
        public /* synthetic */ boolean b;
        public /* synthetic */ boolean c;

        public b(Continuation<? super b> continuation) {
            super(3, continuation);
        }

        public final Object a(boolean z, boolean z2, Continuation<? super Boolean> continuation) {
            b bVar = new b(continuation);
            bVar.b = z;
            bVar.c = z2;
            return bVar.invokeSuspend(Unit.a);
        }

        @Override // defpackage.u44
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (Continuation) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a == 0) {
                kotlin.b.b(obj);
                return Boxing.boxBoolean(this.b && this.c);
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.WebviewAd$show$1", f = "WebviewAd.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
    public final class d extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ s c;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.WebviewAd$show$1$error$1", f = "WebviewAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0343a extends SuspendLambda implements Function2<l, Continuation<? super Boolean>, Object> {
            public int a;
            public /* synthetic */ Object b;

            public C0343a(Continuation<? super C0343a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(l lVar, Continuation<? super Boolean> continuation) {
                return ((C0343a) create(lVar, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0343a c0343a = new C0343a(continuation);
                c0343a.b = obj;
                return c0343a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                m55.getCOROUTINE_SUSPENDED();
                if (this.a == 0) {
                    kotlin.b.b(obj);
                    return Boxing.boxBoolean(((l) this.b) != null);
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(s sVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.c = sVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((d) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new d(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                a.this.g.j(Boxing.boxBoolean(true));
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "WebviewAd", "Ad show called, isAdDisplaying: " + ((Boolean) a.this.g.getValue()).booleanValue(), null, false, 12, null);
                cv9 unrecoverableError = a.this.d.getUnrecoverableError();
                C0343a c0343a = new C0343a(null);
                this.a = 1;
                obj = e.k(unrecoverableError, c0343a, this);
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
            l lVar = (l) obj;
            if (lVar != null) {
                s sVar = this.c;
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "WebviewAd", "Ad show error: " + lVar, null, false, 12, null);
                sVar.a(lVar);
            }
            return Unit.a;
        }
    }

    public a(Context context, String str, Set set, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.b bVar, i iVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.h hVar, com.moloco.sdk.acm.recorder.b bVar2, boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a aVar) {
        str.getClass();
        set.getClass();
        bVar2.getClass();
        this.a = aVar;
        pa2 pa2Var = ow2.a;
        this.b = abc.b(b46.a);
        set.getClass();
        bVar2.getClass();
        j jVar = new j();
        jVar.a = set;
        jVar.b = bVar2;
        jVar.c = kotlin.a.b(new com.moloco.sdk.acm.services.d(jVar, 15));
        c cVar = new c(context, iVar, hVar, bVar2, z);
        cVar.addJavascriptInterface(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b(jVar), "AndroidTemplateBridge");
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.b bVar3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.b(context, cVar, bVar);
        this.c = bVar3;
        cVar.addJavascriptInterface(bVar3.f, "AndroidMraid");
        this.d = cVar;
        this.e = new com.facebook.d(cVar, bVar2);
        Lazy lazyB = kotlin.a.b(new vr9(29, str, this));
        this.f = lazyB;
        this.g = abc.d(Boolean.FALSE);
        this.f1750h = kotlin.a.b(new com.moloco.sdk.acm.services.d(this, 14));
        this.f1751i = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.loader.a) lazyB.getValue();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final void a(long j, g gVar) {
        ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.loader.a) this.f.getValue()).a(j, new com.facebook.d(14, this, gVar));
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "WebviewAd", "Ad destroy called", null, false, 12, null);
        Boolean bool = Boolean.FALSE;
        f0 f0Var = this.g;
        f0Var.getClass();
        f0Var.k(null, bool);
        this.c.b.removeJavascriptInterface("AndroidMraid");
        this.d.destroy();
        abc.m(this.b, null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final cv9 isLoaded() {
        return this.f1751i.e;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f
    public final cv9 l() {
        return (cv9) this.f1750h.getValue();
    }
}
