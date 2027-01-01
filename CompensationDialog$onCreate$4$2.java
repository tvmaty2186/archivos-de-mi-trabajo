package com.newleaf.app.android.victor.dialog;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.hall.bean.StatusBean;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.nk2;
import defpackage.oc;
import defpackage.rea;
import defpackage.ws1;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.yi1;
import java.util.HashMap;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.CompensationDialog$onCreate$4$2", f = "CompensationDialog.kt", i = {1}, l = {150, 151}, m = "invokeSuspend", n = {"resp"}, nl = {151, PsExtractor.PRIVATE_STREAM_1}, s = {"L$0"}, v = 2)
final class CompensationDialog$onCreate$4$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ yi1 this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.dialog.CompensationDialog$onCreate$4$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.dialog.CompensationDialog$onCreate$4$2$1", f = "CompensationDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseResp<StatusBean> $resp;
        int label;
        final /* synthetic */ yi1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(yi1 yi1Var, BaseResp<StatusBean> baseResp, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = yi1Var;
            this.$resp = baseResp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$resp, continuation);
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
            ((xw5) this.this$0.n.getValue()).dismiss();
            if (this.$resp.isResponceOk()) {
                if (this.$resp.data.getCoins() > 0) {
                    xxa.a.y0(this.$resp.data.getCoins());
                }
                if (this.$resp.data.getBonus() > 0) {
                    xxa.a.x0(this.$resp.data.getBonus());
                }
                HashMap map = nk2.a;
                boolean zIsEmpty = nk2.a(this.this$0.f4557h).b.isEmpty();
                yi1 yi1Var = this.this$0;
                if (zIsEmpty) {
                    yi1Var.dismiss();
                } else {
                    yi1Var.s().z.setBackgroundResource(R.drawable.bg_33ffffff_corner_4);
                    this.this$0.s().z.setEnabled(false);
                    yi1 yi1Var2 = this.this$0;
                    Boxing.boxBoolean(yi1Var2.o.postDelayed(new oc(10, yi1Var2.p), 2000L));
                }
                rea.g(R.string.successfully);
                if (this.this$0.l.getBonus() > 0) {
                    lt8.a.O("main_scene", "discover", "", "", Boxing.boxInt(0), "vc_02", Boxing.boxInt(this.this$0.l.getBonus()), Boxing.boxInt(this.$resp.data.getBonus()), "compensate_get", "", (13312 & 1024) != 0 ? null : null, (13312 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : null, (13312 & 4096) != 0 ? "" : null, (13312 & 8192) != 0 ? "" : null, (13312 & 16384) != 0 ? "" : null);
                } else if (this.this$0.l.getWatch_coupon_num() > 0) {
                    com.newleaf.app.android.victor.report.kissreport.c.W(lt8.a, "main_scene", "discover", this.this$0.l.getWatch_coupon_book_id(), "", Boxing.boxInt(0), this.this$0.l.getWatchCouponRange() == 3 ? "universal_movie_ticket" : "movie_ticket", this.this$0.l.getWatchCouponExpireDay(), this.this$0.l.getWatch_coupon_num(), "free_gift_get", "compensate_popup", null, null, 0, null, 0, 31744);
                }
            } else {
                rea.g(R.string.network_exception_des);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompensationDialog$onCreate$4$2(yi1 yi1Var, Continuation<? super CompensationDialog$onCreate$4$2> continuation) {
        super(2, continuation);
        this.this$0 = yi1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CompensationDialog$onCreate$4$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CompensationDialog$onCreate$4$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005a, code lost:
    
        if (defpackage.ki1.S(r1, r4, r6) == r0) goto L18;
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
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r6 = r6.L$0
            com.newleaf.app.android.victor.base.BaseResp r6 = (com.newleaf.app.android.victor.base.BaseResp) r6
            kotlin.b.b(r7)
            goto L5d
        L17:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r2
        L1d:
            kotlin.b.b(r7)
            goto L41
        L21:
            kotlin.b.b(r7)
            java.lang.Class<n3b> r7 = defpackage.n3b.class
            java.lang.Object r7 = defpackage.ji1.n(r7)
            n3b r7 = (defpackage.n3b) r7
            yi1 r1 = r6.this$0
            com.newleaf.app.android.victor.bean.NoticeDetail r1 = r1.l
            java.lang.String r1 = r1.get_id()
            if (r1 != 0) goto L38
            java.lang.String r1 = ""
        L38:
            r6.label = r4
            java.lang.Object r7 = r7.T0(r1, r6)
            if (r7 != r0) goto L41
            goto L5c
        L41:
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.dialog.CompensationDialog$onCreate$4$2$1 r4 = new com.newleaf.app.android.victor.dialog.CompensationDialog$onCreate$4$2$1
            yi1 r5 = r6.this$0
            r4.<init>(r5, r7, r2)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r6 = defpackage.ki1.S(r1, r4, r6)
            if (r6 != r0) goto L5d
        L5c:
            return r0
        L5d:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.dialog.CompensationDialog$onCreate$4$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
