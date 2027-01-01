package com.moloco.sdk.internal.publisher.nativead;

import android.view.ViewParent;
import androidx.compose.ui.platform.ComposeView;
import com.facebook.soloader.r;
import com.moloco.sdk.acm.i;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.f0;
import com.moloco.sdk.internal.o0;
import com.moloco.sdk.internal.ortb.model.z;
import com.moloco.sdk.internal.publisher.e0;
import com.moloco.sdk.internal.publisher.k0;
import com.moloco.sdk.internal.publisher.nativead.model.g;
import com.moloco.sdk.internal.publisher.nativead.model.k;
import com.moloco.sdk.internal.publisher.nativead.model.m;
import com.moloco.sdk.internal.publisher.q;
import com.moloco.sdk.internal.publisher.w;
import com.moloco.sdk.internal.services.p;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.MolocoAdKt;
import com.moloco.sdk.publisher.NativeAd;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p0;
import defpackage.abc;
import defpackage.b46;
import defpackage.e62;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.uq1;
import defpackage.ws1;
import defpackage.yt9;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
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
public final class b implements NativeAd, e0 {
    public final String a;
    public final d b;
    public final a c;
    public final p d;
    public final com.moloco.sdk.internal.services.events.a e;
    public final p0 f;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e62 f1672h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.moloco.sdk.acm.recorder.b f1673i;
    public NativeAd.InteractionListener j;
    public final AdFormatType k;
    public final uq1 l;
    public final i m;
    public f n;
    public yt9 o;

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.nativead.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdImpl$load$1", f = "NativeAdImpl.kt", i = {0}, l = {112}, m = "invokeSuspend", n = {"adLoadListenerWithTracker"}, s = {"L$0"})
    public final class C0324b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public Object a;
        public int b;
        public final /* synthetic */ AdLoad.Listener d;
        public final /* synthetic */ String e;

        /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.nativead.b$b$a */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
            public a(Object obj) {
                super(0, obj, b.class, "handleGeneralAdClick", "handleGeneralAdClick()V", 0);
            }

            public final void a() {
                ((b) this.receiver).handleGeneralAdClick();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0324b(AdLoad.Listener listener, String str, Continuation<? super C0324b> continuation) {
            super(2, continuation);
            this.d = listener;
            this.e = str;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C0324b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new C0324b(this.d, this.e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objG;
            k0 k0Var;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.b;
            if (i2 == 0) {
                kotlin.b.b(obj);
                b bVar = b.this;
                i iVar = bVar.m;
                AdLoad.Listener listener = this.d;
                AdFormatType adFormatType = bVar.k;
                com.moloco.sdk.acm.recorder.b bVar2 = bVar.f1673i;
                iVar.getClass();
                adFormatType.getClass();
                bVar2.getClass();
                q qVar = new q(listener, (o0) com.moloco.sdk.internal.a.a.getValue(), iVar, adFormatType, bVar2, null);
                b bVar3 = b.this;
                d dVar = bVar3.b;
                String str = this.e;
                i iVar2 = bVar3.m;
                this.a = qVar;
                this.b = 1;
                objG = dVar.g(str, iVar2, qVar, this);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
                k0Var = qVar;
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k0Var = (k0) this.a;
                kotlin.b.b(obj);
                objG = ((Result) obj).getValue();
            }
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objG);
            if (thM809exceptionOrNullimpl != null) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "NativeAdImpl", "Failed to load native ad.", thM809exceptionOrNullimpl, false, 8, null);
                return Unit.a;
            }
            c cVar = (c) objG;
            b bVar4 = b.this;
            m mVar = cVar.c;
            z zVar = cVar.a;
            k kVar = (k) mVar.d.get(2);
            boolean z = (kVar != null ? kVar.b : null) != null;
            boolean z2 = mVar.b(1) != null;
            if (z && !w.j(zVar)) {
                bVar4.getClass();
                try {
                    int i3 = ComposeView.j;
                } catch (ClassNotFoundException | NoClassDefFoundError unused) {
                    MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                    MolocoLogger.error$default(molocoLogger, "NativeAdImpl", "Compose dependency not available for native video ad", null, false, 12, null);
                    com.moloco.sdk.acm.recorder.b bVar5 = bVar4.f1673i;
                    com.moloco.sdk.acm.d dVar2 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.NativeAdComposeViewNotAvailable.c());
                    String strC = com.moloco.sdk.internal.client_metrics_data.d.AdType.c();
                    String lowerCase = bVar4.k.name().toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    dVar2.a(strC, lowerCase);
                    ((com.moloco.sdk.acm.recorder.c) bVar5).a(dVar2);
                    if (!z2) {
                        ((q) k0Var).a(f0.b(bVar4.a, MolocoAdError.ErrorType.AD_LOAD_FAILED, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f.NATIVE_AD_COMPOSE_VIEW_NOT_AVAILABLE_ERROR, kotlin.collections.b.d()), zVar.d.d);
                        return Unit.a;
                    }
                    MolocoLogger.warn$default(molocoLogger, "NativeAdImpl", "Compose not available, native video ad will fall back to image view", null, false, 12, null);
                }
            }
            String str2 = bVar4.a;
            com.moloco.sdk.internal.publisher.nativead.a aVar = bVar4.c;
            bVar4.n = new f(str2, cVar.a, cVar.b, bVar4.d, bVar4.e, bVar4.k, bVar4.g, bVar4.f, bVar4.f1673i);
            aVar.f1671i = mVar;
            aVar.g = new a(bVar4);
            aVar.f1670h = w.j(zVar);
            ((q) k0Var).c(MolocoAdKt.createAdInfo(bVar4.a, Boxing.boxFloat(zVar.b), zVar.e), zVar.d.d);
            return Unit.a;
        }
    }

    public b(String str, d dVar, a aVar, p pVar, com.moloco.sdk.internal.services.events.a aVar2, p0 p0Var, com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f fVar, e62 e62Var, com.moloco.sdk.acm.recorder.b bVar) {
        str.getClass();
        bVar.getClass();
        this.a = str;
        this.b = dVar;
        this.c = aVar;
        this.d = pVar;
        this.e = aVar2;
        this.f = p0Var;
        this.g = fVar;
        this.f1672h = e62Var;
        this.f1673i = bVar;
        this.k = AdFormatType.NATIVE;
        pa2 pa2Var = ow2.a;
        this.l = abc.b(b46.a);
        this.m = ((com.moloco.sdk.acm.recorder.c) bVar).c(com.moloco.sdk.internal.client_metrics_data.e.LoadAd.c());
    }

    @Override // com.moloco.sdk.internal.publisher.e0
    public final void a(long j, long j2) {
        this.f1672h.a(j, j2);
    }

    @Override // com.moloco.sdk.publisher.Destroyable
    public final void destroy() {
        abc.m(this.l, null);
        a aVar = this.c;
        ViewParent viewParent = aVar.l;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p pVar = viewParent != null ? (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p) viewParent : null;
        if (pVar != null) {
            pVar.destroy();
        }
        aVar.l = null;
        this.j = null;
    }

    @Override // com.moloco.sdk.publisher.NativeAd
    public final NativeAd.Assets getAssets() {
        return this.c;
    }

    @Override // com.moloco.sdk.publisher.NativeAd
    public final NativeAd.InteractionListener getInteractionListener() {
        return this.j;
    }

    @Override // com.moloco.sdk.publisher.NativeAd
    public final void handleGeneralAdClick() {
        NativeAd.InteractionListener interactionListener = this.j;
        if (interactionListener != null) {
            interactionListener.onGeneralClickHandled();
        }
        f fVar = this.n;
        if (fVar != null) {
            r rVar = ((g) fVar.c).b;
            if (rVar != null) {
                e eVar = (e) fVar.f;
                List<String> list = rVar.b;
                LinkedHashSet linkedHashSet = (LinkedHashSet) eVar.d;
                list.getClass();
                for (String str : list) {
                    if (!linkedHashSet.contains(str)) {
                        ((com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f) eVar.c).a(str);
                        linkedHashSet.add(str);
                    }
                }
                ((p0) fVar.d).a(rVar.a);
            }
            ((com.moloco.sdk.internal.publisher.b) fVar.e).onAdClicked(MolocoAdKt.createAdInfo$default((String) fVar.a, null, null, 6, null));
        }
    }

    @Override // com.moloco.sdk.publisher.NativeAd
    public final void handleImpression() {
        NativeAd.InteractionListener interactionListener = this.j;
        if (interactionListener != null) {
            interactionListener.onImpressionHandled();
        }
        f fVar = this.n;
        if (fVar != null) {
            e eVar = (e) fVar.f;
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f fVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f) eVar.c;
            List list = (List) eVar.a;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    fVar2.a((String) it.next());
                }
            }
            eVar.a = null;
            List<com.moloco.sdk.internal.publisher.nativead.model.f> list2 = (List) eVar.b;
            if (list2 != null) {
                for (com.moloco.sdk.internal.publisher.nativead.model.f fVar3 : list2) {
                    String str = fVar3.c;
                    if (str != null && fVar3.a == 1 && fVar3.b == 1) {
                        fVar2.a(str);
                    }
                }
            }
            eVar.b = null;
            ((com.moloco.sdk.internal.publisher.b) fVar.e).e(MolocoAdKt.createAdInfo$default((String) fVar.a, null, null, 6, null), null);
        }
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public final boolean isLoaded() {
        return this.c.f1671i != null;
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public final synchronized void load(String str, AdLoad.Listener listener) {
        str.getClass();
        yt9 yt9Var = this.o;
        if (yt9Var != null && yt9Var.isActive()) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "NativeAdImpl", "load() called while another load operation is in progress. Ignoring this call.", null, false, 12, null);
        } else if (isLoaded()) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "NativeAdImpl", "load() called but ad is already loaded. Ignoring this call.", null, false, 12, null);
        } else {
            this.o = ki1.C(this.l, null, null, new C0324b(listener, str, null), 3);
        }
    }

    @Override // com.moloco.sdk.publisher.NativeAd
    public final void setInteractionListener(NativeAd.InteractionListener interactionListener) {
        this.j = interactionListener;
    }
}
