package com.newleaf.app.android.victor.manager;

import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import defpackage.ws1;
import defpackage.xw5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$requestVipLimitTimePopupData$2", f = "VipLimitTimeDiscountManager.kt", i = {1, 1}, l = {716, 1184}, m = "invokeSuspend", n = {"resp", "$i$f$runOnMain"}, nl = {721, 1187}, s = {"L$0", "I$0"}, v = 2)
final class VipLimitTimeDiscountManager$requestVipLimitTimePopupData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $configId;
    final /* synthetic */ AppCompatActivity $context;
    final /* synthetic */ EpisodeEntity $entity;
    final /* synthetic */ boolean $isDirectShow;
    final /* synthetic */ xw5 $loadingDialog;
    final /* synthetic */ Function2<VipSkuDetail, Boolean, Unit> $nextAction;
    final /* synthetic */ Function2<VipSkuDetail, String, Unit> $paySuccessAction;
    final /* synthetic */ String $recallParam;
    final /* synthetic */ ReportBean $reportBean;
    final /* synthetic */ VipLimitTimeDiscountManager$DialogShowScene $scene;
    final /* synthetic */ int $triggerFrequency;
    int I$0;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VipLimitTimeDiscountManager$requestVipLimitTimePopupData$2(VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene, ReportBean reportBean, String str, boolean z, int i2, String str2, xw5 xw5Var, AppCompatActivity appCompatActivity, Function2<? super VipSkuDetail, ? super Boolean, Unit> function2, EpisodeEntity episodeEntity, Function2<? super VipSkuDetail, ? super String, Unit> function3, Continuation<? super VipLimitTimeDiscountManager$requestVipLimitTimePopupData$2> continuation) {
        super(2, continuation);
        this.$scene = vipLimitTimeDiscountManager$DialogShowScene;
        this.$reportBean = reportBean;
        this.$recallParam = str;
        this.$isDirectShow = z;
        this.$triggerFrequency = i2;
        this.$configId = str2;
        this.$loadingDialog = xw5Var;
        this.$context = appCompatActivity;
        this.$nextAction = function2;
        this.$entity = episodeEntity;
        this.$paySuccessAction = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VipLimitTimeDiscountManager$requestVipLimitTimePopupData$2(this.$scene, this.$reportBean, this.$recallParam, this.$isDirectShow, this.$triggerFrequency, this.$configId, this.$loadingDialog, this.$context, this.$nextAction, this.$entity, this.$paySuccessAction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VipLimitTimeDiscountManager$requestVipLimitTimePopupData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a1, code lost:
    
        if (defpackage.ki1.S(r9, r9, r22) == r6) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            r22 = this;
            r5 = r22
            java.lang.Object r6 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r7 = 0
            r8 = 2
            r1 = 1
            if (r0 == 0) goto L26
            if (r0 == r1) goto L20
            if (r0 != r8) goto L1a
            java.lang.Object r0 = r5.L$0
            com.newleaf.app.android.victor.base.BaseResp r0 = (com.newleaf.app.android.victor.base.BaseResp) r0
            kotlin.b.b(r23)
            goto La4
        L1a:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r0)
            return r7
        L20:
            kotlin.b.b(r23)
            r0 = r23
            goto L4e
        L26:
            kotlin.b.b(r23)
            n3b r0 = defpackage.qp.c()
            com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene r2 = r5.$scene
            int r2 = r2.getValue()
            com.newleaf.app.android.victor.bean.ReportBean r3 = r5.$reportBean
            java.lang.String r3 = r3.getBookId()
            com.newleaf.app.android.victor.bean.ReportBean r4 = r5.$reportBean
            java.lang.String r4 = r4.getChapterId()
            r9 = r2
            r2 = r3
            r3 = r4
            java.lang.String r4 = r5.$recallParam
            r5.label = r1
            r1 = r9
            java.lang.Object r0 = r0.e2(r1, r2, r3, r4, r5)
            if (r0 != r6) goto L4e
            goto La3
        L4e:
            r11 = r0
            com.newleaf.app.android.victor.base.BaseResp r11 = (com.newleaf.app.android.victor.base.BaseResp) r11
            boolean r0 = r11.isResponceOk()
            if (r0 == 0) goto La7
            T r0 = r11.data
            com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountPopup r0 = (com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountPopup) r0
            com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountInfo r0 = r0.getPopupInfo()
            if (r0 == 0) goto La7
            boolean r12 = r5.$isDirectShow
            int r13 = r5.$triggerFrequency
            java.lang.String r14 = r5.$configId
            xw5 r15 = r5.$loadingDialog
            androidx.appcompat.app.AppCompatActivity r0 = r5.$context
            kotlin.jvm.functions.Function2<com.newleaf.app.android.victor.bean.VipSkuDetail, java.lang.Boolean, kotlin.Unit> r1 = r5.$nextAction
            com.newleaf.app.android.victor.player.bean.EpisodeEntity r2 = r5.$entity
            com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene r3 = r5.$scene
            com.newleaf.app.android.victor.bean.ReportBean r4 = r5.$reportBean
            kotlin.jvm.functions.Function2<com.newleaf.app.android.victor.bean.VipSkuDetail, java.lang.String, kotlin.Unit> r7 = r5.$paySuccessAction
            pa2 r9 = defpackage.ow2.a
            yg4 r9 = defpackage.b46.a
            r10 = r9
            com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$requestVipLimitTimePopupData$2$invokeSuspend$$inlined$runOnMain$1 r9 = new com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$requestVipLimitTimePopupData$2$invokeSuspend$$inlined$runOnMain$1
            r16 = r10
            r10 = 0
            r17 = r16
            r16 = r0
            r0 = r17
            r17 = r1
            r18 = r2
            r19 = r3
            r20 = r4
            r21 = r7
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r5.L$0 = r1
            r1 = 0
            r5.I$0 = r1
            r5.label = r8
            java.lang.Object r0 = defpackage.ki1.S(r0, r9, r5)
            if (r0 != r6) goto La4
        La3:
            return r6
        La4:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        La7:
            java.lang.String r0 = "VipLimitTimeDiscountManager"
            java.lang.String r1 = "--requestVipLimitTimePopupData  response is empty --"
            defpackage.rv.C(r0, r1)
            java.lang.String r0 = r11.msg
            defpackage.my5.h(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$requestVipLimitTimePopupData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
