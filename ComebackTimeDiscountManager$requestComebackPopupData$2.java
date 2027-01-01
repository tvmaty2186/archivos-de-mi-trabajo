package com.newleaf.app.android.victor.manager;

import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import defpackage.ws1;
import defpackage.xw5;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.ComebackTimeDiscountManager$requestComebackPopupData$2", f = "ComebackTimeDiscountManager.kt", i = {1, 1}, l = {490, EventTypeExtended.EVENT_TYPE_EXTENDED_FULLSCREEN_VALUE}, m = "invokeSuspend", n = {"resp", "$i$f$runOnMain"}, nl = {491, EventTypeExtended.EVENT_TYPE_EXTENDED_ACCEPT_INVITATION_VALUE}, s = {"L$0", "I$0"}, v = 2)
final class ComebackTimeDiscountManager$requestComebackPopupData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $context;
    final /* synthetic */ EpisodeEntity $entity;
    final /* synthetic */ boolean $isDirectShow;
    final /* synthetic */ Ref$ObjectRef<xw5> $loadingDialog;
    final /* synthetic */ Function2<List<? extends SkuDetail>, Boolean, Unit> $nextAction;
    final /* synthetic */ Function2<SkuDetail, String, Unit> $paySuccessAction;
    final /* synthetic */ ReportBean $reportBean;
    final /* synthetic */ int $scene;
    int I$0;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ComebackTimeDiscountManager$requestComebackPopupData$2(boolean z, AppCompatActivity appCompatActivity, int i2, Ref$ObjectRef<xw5> ref$ObjectRef, Function2<? super List<? extends SkuDetail>, ? super Boolean, Unit> function2, EpisodeEntity episodeEntity, ReportBean reportBean, Function2<? super SkuDetail, ? super String, Unit> function3, Continuation<? super ComebackTimeDiscountManager$requestComebackPopupData$2> continuation) {
        super(2, continuation);
        this.$isDirectShow = z;
        this.$context = appCompatActivity;
        this.$scene = i2;
        this.$loadingDialog = ref$ObjectRef;
        this.$nextAction = function2;
        this.$entity = episodeEntity;
        this.$reportBean = reportBean;
        this.$paySuccessAction = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComebackTimeDiscountManager$requestComebackPopupData$2(this.$isDirectShow, this.$context, this.$scene, this.$loadingDialog, this.$nextAction, this.$entity, this.$reportBean, this.$paySuccessAction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ComebackTimeDiscountManager$requestComebackPopupData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x008a, code lost:
    
        if (defpackage.ki1.S(r3, r6, r17) == r1) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L27
            if (r2 == r6) goto L21
            if (r2 != r5) goto L1b
            java.lang.Object r0 = r0.L$0
            com.newleaf.app.android.victor.base.BaseResp r0 = (com.newleaf.app.android.victor.base.BaseResp) r0
            kotlin.b.b(r18)
            goto L8d
        L1b:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r0)
            return r3
        L21:
            kotlin.b.b(r18)
            r2 = r18
            goto L4b
        L27:
            kotlin.b.b(r18)
            n3b r2 = defpackage.qp.c()
            com.newleaf.app.android.victor.manager.l r7 = defpackage.xxa.a
            com.newleaf.app.android.victor.bean.UserInfo r7 = r7.B()
            if (r7 == 0) goto L41
            com.newleaf.app.android.victor.bean.ComebackPackagePop r7 = r7.getComebackPagePop()
            if (r7 == 0) goto L41
            int r7 = r7.getUserType()
            goto L42
        L41:
            r7 = r4
        L42:
            r0.label = r6
            java.lang.Object r2 = r2.m(r7, r0)
            if (r2 != r1) goto L4b
            goto L8c
        L4b:
            r8 = r2
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            boolean r2 = r8.isResponceOk()
            if (r2 == 0) goto L90
            T r2 = r8.data
            if (r2 == 0) goto L90
            com.newleaf.app.android.victor.dialog.bean.ComebackInfo r2 = (com.newleaf.app.android.victor.dialog.bean.ComebackInfo) r2
            int r2 = r2.getCount_down()
            if (r2 <= 0) goto L90
            boolean r9 = r0.$isDirectShow
            androidx.appcompat.app.AppCompatActivity r10 = r0.$context
            int r11 = r0.$scene
            kotlin.jvm.internal.Ref$ObjectRef<xw5> r12 = r0.$loadingDialog
            kotlin.jvm.functions.Function2<java.util.List<? extends com.newleaf.app.android.victor.bean.SkuDetail>, java.lang.Boolean, kotlin.Unit> r13 = r0.$nextAction
            com.newleaf.app.android.victor.player.bean.EpisodeEntity r14 = r0.$entity
            com.newleaf.app.android.victor.bean.ReportBean r15 = r0.$reportBean
            kotlin.jvm.functions.Function2<com.newleaf.app.android.victor.bean.SkuDetail, java.lang.String, kotlin.Unit> r2 = r0.$paySuccessAction
            pa2 r3 = defpackage.ow2.a
            yg4 r3 = defpackage.b46.a
            com.newleaf.app.android.victor.manager.ComebackTimeDiscountManager$requestComebackPopupData$2$invokeSuspend$$inlined$runOnMain$1 r6 = new com.newleaf.app.android.victor.manager.ComebackTimeDiscountManager$requestComebackPopupData$2$invokeSuspend$$inlined$runOnMain$1
            r7 = 0
            r16 = r2
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r2
            r0.I$0 = r4
            r0.label = r5
            java.lang.Object r0 = defpackage.ki1.S(r3, r6, r0)
            if (r0 != r1) goto L8d
        L8c:
            return r1
        L8d:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        L90:
            java.lang.String r0 = "ComebackTimeDiscountManager"
            java.lang.String r1 = "--requestComebackPopupData  response is empty --"
            defpackage.rv.C(r0, r1)
            java.lang.String r0 = r8.msg
            defpackage.my5.h(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.manager.ComebackTimeDiscountManager$requestComebackPopupData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
