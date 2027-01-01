package com.newleaf.app.android.victor.dialog;

import android.os.Bundle;
import com.newleaf.app.android.victor.player.bean.PlayerRecommendResp;
import com.newleaf.app.android.victor.player.bean.RecommendBean;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRecommendV3Dialog;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xe3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.TestDialogActivity$showDialog$30", f = "TestDialogActivity.kt", i = {1}, l = {1858, 1860}, m = "invokeSuspend", n = {"recommendResp"}, nl = {1857, 1880}, s = {"L$0"}, v = 2)
final class TestDialogActivity$showDialog$30 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ TestDialogActivity this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.dialog.TestDialogActivity$showDialog$30$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.dialog.TestDialogActivity$showDialog$30$1", f = "TestDialogActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ PlayerRecommendResp $recommendResp;
        int label;
        final /* synthetic */ TestDialogActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TestDialogActivity testDialogActivity, PlayerRecommendResp playerRecommendResp, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = testDialogActivity;
            this.$recommendResp = playerRecommendResp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$recommendResp, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            ExitRecommendV3Dialog exitRecommendV3Dialog = new ExitRecommendV3Dialog();
            PlayerRecommendResp playerRecommendResp = this.$recommendResp;
            TestDialogActivity testDialogActivity = this.this$0;
            Bundle bundle = new Bundle();
            bundle.putSerializable("extra_param_recommend_bean", ((RecommendBean) playerRecommendResp.data).getExitRecommend());
            bundle.putString("play_trace_id", "test_trace_id");
            int i2 = TestDialogActivity.O;
            testDialogActivity.getClass();
            bundle.putSerializable("extra_param_current_entity", TestDialogActivity.J());
            exitRecommendV3Dialog.setArguments(bundle);
            exitRecommendV3Dialog.j = new xe3(exitRecommendV3Dialog, 4);
            exitRecommendV3Dialog.show(this.this$0.getSupportFragmentManager(), "ExitRecommendV3Dialog");
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestDialogActivity$showDialog$30(TestDialogActivity testDialogActivity, Continuation<? super TestDialogActivity$showDialog$30> continuation) {
        super(2, continuation);
        this.this$0 = testDialogActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TestDialogActivity$showDialog$30(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((TestDialogActivity$showDialog$30) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0062, code lost:
    
        if (defpackage.ki1.S(r13, r1, r12) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r13 = r13.L$0
            com.newleaf.app.android.victor.player.bean.PlayerRecommendResp r13 = (com.newleaf.app.android.victor.player.bean.PlayerRecommendResp) r13
            kotlin.b.b(r14)
            goto L6a
        L17:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r13)
            return r2
        L1d:
            kotlin.b.b(r14)
            r12 = r13
            goto L43
        L22:
            kotlin.b.b(r14)
            java.lang.Class<n3b> r14 = defpackage.n3b.class
            java.lang.Object r14 = defpackage.ji1.n(r14)
            r14.getClass()
            r5 = r14
            n3b r5 = (defpackage.n3b) r5
            r13.label = r4
            r9 = 1
            java.lang.String r6 = "6979ee3e72140eedc809613c"
            r7 = 0
            java.lang.String r8 = ""
            r10 = 0
            r11 = 0
            r12 = r13
            java.lang.Object r14 = r5.M0(r6, r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto L43
            goto L64
        L43:
            com.newleaf.app.android.victor.player.bean.PlayerRecommendResp r14 = (com.newleaf.app.android.victor.player.bean.PlayerRecommendResp) r14
            boolean r13 = r14.isResponceOk()
            if (r13 == 0) goto L65
            pa2 r13 = defpackage.ow2.a
            yg4 r13 = defpackage.b46.a
            com.newleaf.app.android.victor.dialog.TestDialogActivity$showDialog$30$1 r1 = new com.newleaf.app.android.victor.dialog.TestDialogActivity$showDialog$30$1
            com.newleaf.app.android.victor.dialog.TestDialogActivity r4 = r12.this$0
            r1.<init>(r4, r14, r2)
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)
            r12.L$0 = r14
            r12.label = r3
            java.lang.Object r13 = defpackage.ki1.S(r13, r1, r12)
            if (r13 != r0) goto L6a
        L64:
            return r0
        L65:
            java.lang.String r13 = "获取推荐数据失败"
            defpackage.rea.j(r13)
        L6a:
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.dialog.TestDialogActivity$showDialog$30.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
