package com.newleaf.app.android.victor.ad;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.manager.l;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.oc7;
import defpackage.ws1;
import defpackage.xw5;
import defpackage.xxa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.OfferWallManager$requestTapjoyChange$3", f = "OfferWallManager.kt", i = {1}, l = {384, 386}, m = "invokeSuspend", n = {"ret"}, nl = {385, TTAdConstant.DOWNLOAD_APP_INFO_CODE}, s = {"L$0"}, v = 2)
final class OfferWallManager$requestTapjoyChange$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ i $listenerData;
    Object L$0;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.ad.OfferWallManager$requestTapjoyChange$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.ad.OfferWallManager$requestTapjoyChange$3$1", f = "OfferWallManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ i $listenerData;
        final /* synthetic */ BaseResp<TapjoyBonusInfo> $ret;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(i iVar, BaseResp<TapjoyBonusInfo> baseResp, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$listenerData = iVar;
            this.$ret = baseResp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$listenerData, this.$ret, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            xw5 xw5Var = this.$listenerData.f;
            if (xw5Var != null) {
                xw5Var.dismiss();
            }
            l lVar = xxa.a;
            lVar.y0(this.$ret.data.getCoins());
            lVar.x0(this.$ret.data.getBonus());
            if (this.$ret.data.getAddBonus() > 0) {
                i iVar = this.$listenerData;
                LiveEventBus.get("event_bus_offer_wall_success", oc7.class).post(new oc7(iVar.c.b, this.$ret.data.getAddBonus()));
                lt8.a.O("main_scene", "earn_rewards", "", "", Boxing.boxInt(0), "vc_02", Boxing.boxInt(this.$ret.data.getAddBonus()), Boxing.boxInt(lVar.g()), "tapjoy_task_get", "", (13312 & 1024) != 0 ? null : null, (13312 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : null, (13312 & 4096) != 0 ? "" : null, (13312 & 8192) != 0 ? "" : null, (13312 & 16384) != 0 ? "" : null);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferWallManager$requestTapjoyChange$3(i iVar, Continuation<? super OfferWallManager$requestTapjoyChange$3> continuation) {
        super(2, continuation);
        this.$listenerData = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OfferWallManager$requestTapjoyChange$3(this.$listenerData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((OfferWallManager$requestTapjoyChange$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
    
        if (defpackage.ki1.S(r1, r4, r6) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            r6 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r6 = r6.L$0
            com.newleaf.app.android.victor.base.BaseResp r6 = (com.newleaf.app.android.victor.base.BaseResp) r6
            kotlin.b.b(r7)
            goto L58
        L17:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r2
        L1d:
            kotlin.b.b(r7)
            goto L36
        L21:
            kotlin.b.b(r7)
            java.lang.Class<n3b> r7 = defpackage.n3b.class
            java.lang.Object r7 = defpackage.ji1.n(r7)
            n3b r7 = (defpackage.n3b) r7
            r6.label = r4
            r1 = 0
            java.lang.Object r7 = r7.N1(r1, r6)
            if (r7 != r0) goto L36
            goto L57
        L36:
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            boolean r1 = r7.isResponceOk()
            if (r1 == 0) goto L5b
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.ad.OfferWallManager$requestTapjoyChange$3$1 r4 = new com.newleaf.app.android.victor.ad.OfferWallManager$requestTapjoyChange$3$1
            com.newleaf.app.android.victor.ad.i r5 = r6.$listenerData
            r4.<init>(r5, r7, r2)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r6 = defpackage.ki1.S(r1, r4, r6)
            if (r6 != r0) goto L58
        L57:
            return r0
        L58:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L5b:
            java.lang.String r6 = "-6"
            r7 = 6
            defpackage.gx8.f(r7, r6, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.ad.OfferWallManager$requestTapjoyChange$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
