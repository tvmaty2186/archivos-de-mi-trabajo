package com.newleaf.app.android.victor.ad;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.manager.l;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.oc7;
import defpackage.qc;
import defpackage.rv;
import defpackage.ws1;
import defpackage.xw5;
import defpackage.xxa;
import java.util.LinkedHashSet;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.AdJoeOfferWallManager$requestTapjoyChange$3", f = "AdJoeOfferWallManager.kt", i = {1}, l = {768, 775}, m = "invokeSuspend", n = {"ret"}, nl = {769, 798}, s = {"L$0"}, v = 2)
final class AdJoeOfferWallManager$requestTapjoyChange$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ qc $task;
    Object L$0;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.ad.AdJoeOfferWallManager$requestTapjoyChange$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.ad.AdJoeOfferWallManager$requestTapjoyChange$3$1", f = "AdJoeOfferWallManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseResp<TapjoyBonusInfo> $ret;
        final /* synthetic */ qc $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BaseResp<TapjoyBonusInfo> baseResp, qc qcVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$ret = baseResp;
            this.$task = qcVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$ret, this.$task, continuation);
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
            l lVar = xxa.a;
            lVar.y0(this.$ret.data.getCoins());
            lVar.x0(this.$ret.data.getBonus());
            if (this.$ret.data.getAddBonus() > 0) {
                rv.S("AdJoeOfferWallManager", "AdJoe distribute rewards, bonus=" + this.$ret.data.getAddBonus());
                LiveEventBus.get("event_bus_adjoe_offer_wall_success", oc7.class).post(new oc7(this.$task.b, this.$ret.data.getAddBonus()));
                lt8.a.O("", "earn_rewards", null, null, null, "vc_02", Boxing.boxInt(this.$ret.data.getAddBonus()), Boxing.boxInt(lVar.g()), "adjoe_task_get", null, (13312 & 1024) != 0 ? null : null, (13312 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : null, (13312 & 4096) != 0 ? "" : null, (13312 & 8192) != 0 ? "" : null, (13312 & 16384) != 0 ? "" : null);
            }
            LinkedHashSet linkedHashSet = f.a;
            qc qcVar = this.$task;
            f.b(qcVar);
            xw5 xw5Var = qcVar.e;
            if (xw5Var != null) {
                xw5Var.dismiss();
            }
            qcVar.e = null;
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdJoeOfferWallManager$requestTapjoyChange$3(qc qcVar, Continuation<? super AdJoeOfferWallManager$requestTapjoyChange$3> continuation) {
        super(2, continuation);
        this.$task = qcVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdJoeOfferWallManager$requestTapjoyChange$3(this.$task, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AdJoeOfferWallManager$requestTapjoyChange$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0082, code lost:
    
        if (defpackage.ki1.S(r1, r4, r10) == r0) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            r10 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r10 = r10.L$0
            com.newleaf.app.android.victor.base.BaseResp r10 = (com.newleaf.app.android.victor.base.BaseResp) r10
            kotlin.b.b(r11)
            goto L85
        L17:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r10)
            return r2
        L1d:
            kotlin.b.b(r11)
            goto L35
        L21:
            kotlin.b.b(r11)
            java.lang.Class<n3b> r11 = defpackage.n3b.class
            java.lang.Object r11 = defpackage.ji1.n(r11)
            n3b r11 = (defpackage.n3b) r11
            r10.label = r4
            java.lang.Object r11 = r11.N1(r4, r10)
            if (r11 != r0) goto L35
            goto L84
        L35:
            com.newleaf.app.android.victor.base.BaseResp r11 = (com.newleaf.app.android.victor.base.BaseResp) r11
            boolean r1 = r11.isResponceOk()
            java.lang.String r4 = "AdJoeOfferWallManager"
            if (r1 == 0) goto L88
            T r1 = r11.data
            com.newleaf.app.android.victor.ad.TapjoyBonusInfo r1 = (com.newleaf.app.android.victor.ad.TapjoyBonusInfo) r1
            int r1 = r1.getCoins()
            T r5 = r11.data
            com.newleaf.app.android.victor.ad.TapjoyBonusInfo r5 = (com.newleaf.app.android.victor.ad.TapjoyBonusInfo) r5
            int r5 = r5.getBonus()
            T r6 = r11.data
            com.newleaf.app.android.victor.ad.TapjoyBonusInfo r6 = (com.newleaf.app.android.victor.ad.TapjoyBonusInfo) r6
            int r6 = r6.getAddBonus()
            java.lang.String r7 = ", bonus="
            java.lang.String r8 = ", addBonus="
            java.lang.String r9 = "requestTapjoyChange success, coins="
            java.lang.StringBuilder r1 = defpackage.jl5.m(r1, r5, r9, r7, r8)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            defpackage.rv.S(r4, r1)
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.ad.AdJoeOfferWallManager$requestTapjoyChange$3$1 r4 = new com.newleaf.app.android.victor.ad.AdJoeOfferWallManager$requestTapjoyChange$3$1
            qc r5 = r10.$task
            r4.<init>(r11, r5, r2)
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r10.L$0 = r11
            r10.label = r3
            java.lang.Object r10 = defpackage.ki1.S(r1, r4, r10)
            if (r10 != r0) goto L85
        L84:
            return r0
        L85:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        L88:
            int r10 = r11.code
            java.lang.String r11 = r11.msg
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "requestTapjoyChange response not ok, code="
            r0.<init>(r1)
            r0.append(r10)
            java.lang.String r10 = ", msg="
            r0.append(r10)
            r0.append(r11)
            java.lang.String r10 = r0.toString()
            defpackage.rv.C(r4, r10)
            java.lang.String r10 = "-6"
            r11 = 6
            defpackage.gx8.f(r11, r10, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.ad.AdJoeOfferWallManager$requestTapjoyChange$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
