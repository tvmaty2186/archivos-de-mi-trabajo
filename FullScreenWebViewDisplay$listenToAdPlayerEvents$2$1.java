package com.unity3d.ads.adplayer;

import defpackage.ir3;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.wr6;
import defpackage.ws1;
import defpackage.xz0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir3;", "Lcom/unity3d/ads/adplayer/DisplayMessage;", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1", f = "FullScreenWebViewDisplay.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
    final /* synthetic */ xz0 $continuation;
    int label;
    final /* synthetic */ FullScreenWebViewDisplay this$0;

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1", f = "FullScreenWebViewDisplay.kt", i = {0, 1}, l = {140, 156}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ xz0 $continuation;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ FullScreenWebViewDisplay this$0;

        /* JADX INFO: renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1$1", f = "FullScreenWebViewDisplay.kt", i = {}, l = {144}, m = "invokeSuspend", n = {}, s = {})
        public static final class C04051 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ FullScreenWebViewDisplay this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04051(FullScreenWebViewDisplay fullScreenWebViewDisplay, Continuation<? super C04051> continuation) {
                super(2, continuation);
                this.this$0 = fullScreenWebViewDisplay;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C04051(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((C04051) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    b.b(obj);
                    wr6 displayMessages = AndroidFullscreenWebViewAdPlayer.INSTANCE.getDisplayMessages();
                    DisplayMessage.DisplayError displayError = new DisplayMessage.DisplayError(this.this$0.opportunityId, "Error loading webView");
                    this.label = 1;
                    if (displayMessages.emit(displayError, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    b.b(obj);
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FullScreenWebViewDisplay fullScreenWebViewDisplay, xz0 xz0Var, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = fullScreenWebViewDisplay;
            this.$continuation = xz0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$continuation, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0065  */
        /* JADX WARN: Code duplicated, block: B:32:0x00aa  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
        
            if (r7 == r0) goto L31;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L18
                java.lang.Object r0 = r6.L$0
                ws1 r0 = (defpackage.ws1) r0
                kotlin.b.b(r7)
                goto Lab
            L18:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r6)
                return r4
            L1e:
                java.lang.Object r1 = r6.L$0
                ws1 r1 = (defpackage.ws1) r1
                kotlin.b.b(r7)
                goto L5d
            L26:
                kotlin.b.b(r7)
                java.lang.Object r7 = r6.L$0
                r1 = r7
                ws1 r1 = (defpackage.ws1) r1
                com.unity3d.ads.adplayer.FullScreenWebViewDisplay r7 = r6.this$0
                com.unity3d.ads.core.data.model.AdObject r7 = com.unity3d.ads.adplayer.FullScreenWebViewDisplay.access$getAdObject(r7)
                if (r7 == 0) goto L3b
                com.unity3d.ads.core.data.model.AdObject$WebViewLessLoadingRequiredData r7 = r7.getWebViewLessLoadingRequiredData()
                goto L3c
            L3b:
                r7 = r4
            L3c:
                if (r7 == 0) goto L8e
                com.unity3d.ads.adplayer.FullScreenWebViewDisplay r7 = r6.this$0
                com.unity3d.ads.core.data.model.AdObject r7 = com.unity3d.ads.adplayer.FullScreenWebViewDisplay.access$getAdObject(r7)
                if (r7 == 0) goto L60
                com.unity3d.ads.adplayer.AdPlayer r7 = r7.getAdPlayer()
                if (r7 == 0) goto L60
                gr3 r7 = r7.getOnLoadEvent()
                if (r7 == 0) goto L60
                r6.L$0 = r1
                r6.label = r3
                java.lang.Object r7 = kotlinx.coroutines.flow.e.t(r7, r6)
                if (r7 != r0) goto L5d
                goto La9
            L5d:
                com.unity3d.ads.adplayer.model.LoadEvent r7 = (com.unity3d.ads.adplayer.model.LoadEvent) r7
                goto L61
            L60:
                r7 = r4
            L61:
                boolean r7 = r7 instanceof com.unity3d.ads.adplayer.model.LoadEvent.Error
                if (r7 == 0) goto L8e
                com.unity3d.ads.adplayer.FullScreenWebViewDisplay r7 = r6.this$0
                r3 = 0
                r7.setResult(r3)
                com.unity3d.ads.adplayer.FullScreenWebViewDisplay r7 = r6.this$0
                com.unity3d.services.core.domain.ISDKDispatchers r7 = com.unity3d.ads.adplayer.FullScreenWebViewDisplay.access$getDispatchers(r7)
                ns1 r7 = r7.getDefault()
                uq1 r7 = defpackage.abc.b(r7)
                com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1$1 r3 = new com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1$1
                com.unity3d.ads.adplayer.FullScreenWebViewDisplay r5 = r6.this$0
                r3.<init>(r5, r4)
                r5 = 3
                defpackage.ki1.C(r7, r4, r4, r3, r5)
                com.unity3d.ads.adplayer.FullScreenWebViewDisplay r7 = r6.this$0
                com.unity3d.ads.adplayer.FullScreenWebViewDisplay.access$finishBySdk(r7)
                xz0 r7 = r6.$continuation
                r7.a(r4)
            L8e:
                com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$Companion r7 = com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer.INSTANCE
                wr6 r7 = r7.getDisplayMessages()
                com.unity3d.ads.adplayer.DisplayMessage$WebViewInstanceRequest r3 = new com.unity3d.ads.adplayer.DisplayMessage$WebViewInstanceRequest
                com.unity3d.ads.adplayer.FullScreenWebViewDisplay r4 = r6.this$0
                java.lang.String r4 = com.unity3d.ads.adplayer.FullScreenWebViewDisplay.access$getOpportunityId$p(r4)
                r3.<init>(r4)
                r6.L$0 = r1
                r6.label = r2
                java.lang.Object r7 = r7.emit(r3, r6)
                if (r7 != r0) goto Laa
            La9:
                return r0
            Laa:
                r0 = r1
            Lab:
                defpackage.abc.x(r0)
                xz0 r6 = r6.$continuation
                px8 r7 = kotlin.Result.Companion
                kotlin.Unit r7 = kotlin.Unit.a
                java.lang.Object r0 = kotlin.Result.m806constructorimpl(r7)
                r6.resumeWith(r0)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1(FullScreenWebViewDisplay fullScreenWebViewDisplay, xz0 xz0Var, Continuation<? super FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1> continuation) {
        super(2, continuation);
        this.this$0 = fullScreenWebViewDisplay;
        this.$continuation = xz0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1(this.this$0, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
        return ((FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1) create(ir3Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        ki1.C(androidx.lifecycle.b.a(this.this$0), this.this$0.getDispatchers().getDefault(), null, new AnonymousClass1(this.this$0, this.$continuation, null), 2);
        return Unit.a;
    }
}
