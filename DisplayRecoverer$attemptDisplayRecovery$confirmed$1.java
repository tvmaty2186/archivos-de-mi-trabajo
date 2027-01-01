package com.unity3d.ads.adplayer;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import defpackage.abc;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lcom/unity3d/ads/adplayer/DisplayMessage;", "<anonymous>", "(Lws1;)Lcom/unity3d/ads/adplayer/DisplayMessage;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1", f = "DisplayRecoverer.kt", i = {}, l = {TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173}, m = "invokeSuspend", n = {}, s = {})
public final class DisplayRecoverer$attemptDisplayRecovery$confirmed$1 extends SuspendLambda implements Function2<ws1, Continuation<? super DisplayMessage>, Object> {
    final /* synthetic */ Activity $foregrounded;
    int label;
    final /* synthetic */ DisplayRecoverer this$0;

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lcom/unity3d/ads/adplayer/DisplayMessage;", "<anonymous>", "(Lws1;)Lcom/unity3d/ads/adplayer/DisplayMessage;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1", f = "DisplayRecoverer.kt", i = {0}, l = {180, 185}, m = "invokeSuspend", n = {"displayReady"}, s = {"L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super DisplayMessage>, Object> {
        final /* synthetic */ Activity $foregrounded;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DisplayRecoverer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DisplayRecoverer displayRecoverer, Activity activity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = displayRecoverer;
            this.$foregrounded = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$foregrounded, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super DisplayMessage> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
        
            if (r8 == r0) goto L20;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L13
                kotlin.b.b(r8)
                goto L64
            L13:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r7)
                return r4
            L19:
                java.lang.Object r1 = r7.L$0
                mc2 r1 = (defpackage.mc2) r1
                kotlin.b.b(r8)
                goto L45
            L21:
                kotlin.b.b(r8)
                java.lang.Object r8 = r7.L$0
                ws1 r8 = (defpackage.ws1) r8
                aj1 r1 = new aj1
                r1.<init>()
                com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1 r5 = new com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1
                com.unity3d.ads.adplayer.DisplayRecoverer r6 = r7.this$0
                r5.<init>(r1, r6, r4)
                r6 = 3
                nc2 r8 = defpackage.ki1.g(r8, r4, r4, r5, r6)
                r7.L$0 = r8
                r7.label = r3
                java.lang.Object r1 = r1.m(r7)
                if (r1 != r0) goto L44
                goto L63
            L44:
                r1 = r8
            L45:
                com.unity3d.ads.adplayer.DisplayRecoverer r8 = r7.this$0
                android.app.Activity r3 = r7.$foregrounded
                java.lang.Object r8 = com.unity3d.ads.adplayer.DisplayRecoverer.m501access$launchDisplayIoAF18A(r8, r3)
                boolean r8 = kotlin.Result.m812isFailureimpl(r8)
                if (r8 == 0) goto L59
                kotlinx.coroutines.d r1 = (kotlinx.coroutines.d) r1
                r1.h(r4)
                return r4
            L59:
                r7.L$0 = r4
                r7.label = r2
                java.lang.Object r8 = r1.m(r7)
                if (r8 != r0) goto L64
            L63:
                return r0
            L64:
                com.unity3d.ads.adplayer.DisplayMessage r8 = (com.unity3d.ads.adplayer.DisplayMessage) r8
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayRecoverer$attemptDisplayRecovery$confirmed$1(DisplayRecoverer displayRecoverer, Activity activity, Continuation<? super DisplayRecoverer$attemptDisplayRecovery$confirmed$1> continuation) {
        super(2, continuation);
        this.this$0 = displayRecoverer;
        this.$foregrounded = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DisplayRecoverer$attemptDisplayRecovery$confirmed$1(this.this$0, this.$foregrounded, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super DisplayMessage> continuation) {
        return ((DisplayRecoverer$attemptDisplayRecovery$confirmed$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$foregrounded, null);
        this.label = 1;
        Object objV = abc.v(anonymousClass1, this);
        return objV == coroutine_suspended ? coroutine_suspended : objV;
    }
}
