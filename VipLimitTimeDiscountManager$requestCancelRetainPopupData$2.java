package com.newleaf.app.android.victor.manager;

import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.bean.CancelRetainPopupConfig;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import defpackage.ws1;
import defpackage.xw5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$requestCancelRetainPopupData$2", f = "VipLimitTimeDiscountManager.kt", i = {1, 1}, l = {1056, 1184}, m = "invokeSuspend", n = {"resp", "$i$f$runOnMain"}, nl = {1057, 1187}, s = {"L$0", "I$0"}, v = 2)
final class VipLimitTimeDiscountManager$requestCancelRetainPopupData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ CancelRetainPopupConfig $config;
    final /* synthetic */ AppCompatActivity $context;
    final /* synthetic */ EnterStoreBookData $entity;
    final /* synthetic */ boolean $isDirectShow;
    final /* synthetic */ Ref$ObjectRef<xw5> $loadingDialog;
    final /* synthetic */ Function0<Unit> $nextAction;
    final /* synthetic */ Function2<VipSkuDetail, String, Unit> $paySuccessAction;
    final /* synthetic */ ReportBean $reportBean;
    int I$0;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VipLimitTimeDiscountManager$requestCancelRetainPopupData$2(ReportBean reportBean, Ref$ObjectRef<xw5> ref$ObjectRef, AppCompatActivity appCompatActivity, boolean z, CancelRetainPopupConfig cancelRetainPopupConfig, Function0<Unit> function0, EnterStoreBookData enterStoreBookData, Function2<? super VipSkuDetail, ? super String, Unit> function2, Continuation<? super VipLimitTimeDiscountManager$requestCancelRetainPopupData$2> continuation) {
        super(2, continuation);
        this.$reportBean = reportBean;
        this.$loadingDialog = ref$ObjectRef;
        this.$context = appCompatActivity;
        this.$isDirectShow = z;
        this.$config = cancelRetainPopupConfig;
        this.$nextAction = function0;
        this.$entity = enterStoreBookData;
        this.$paySuccessAction = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VipLimitTimeDiscountManager$requestCancelRetainPopupData$2(this.$reportBean, this.$loadingDialog, this.$context, this.$isDirectShow, this.$config, this.$nextAction, this.$entity, this.$paySuccessAction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VipLimitTimeDiscountManager$requestCancelRetainPopupData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0086, code lost:
    
        if (defpackage.ki1.S(r2, r5, r16) == r1) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L26
            if (r2 == r5) goto L20
            if (r2 != r4) goto L1a
            java.lang.Object r0 = r0.L$0
            com.newleaf.app.android.victor.base.BaseResp r0 = (com.newleaf.app.android.victor.base.BaseResp) r0
            kotlin.b.b(r17)
            goto L89
        L1a:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r0)
            return r3
        L20:
            kotlin.b.b(r17)
            r2 = r17
            goto L42
        L26:
            kotlin.b.b(r17)
            n3b r2 = defpackage.qp.c()
            com.newleaf.app.android.victor.bean.ReportBean r6 = r0.$reportBean
            java.lang.String r6 = r6.getBookId()
            com.newleaf.app.android.victor.bean.ReportBean r7 = r0.$reportBean
            java.lang.String r7 = r7.getChapterId()
            r0.label = r5
            java.lang.Object r2 = r2.P0(r6, r7, r0)
            if (r2 != r1) goto L42
            goto L88
        L42:
            r9 = r2
            com.newleaf.app.android.victor.base.BaseResp r9 = (com.newleaf.app.android.victor.base.BaseResp) r9
            boolean r2 = r9.isResponceOk()
            if (r2 == 0) goto L8c
            T r2 = r9.data
            com.newleaf.app.android.victor.bean.CancelRetainPopupResp r2 = (com.newleaf.app.android.victor.bean.CancelRetainPopupResp) r2
            com.newleaf.app.android.victor.bean.VipDialogBean r2 = r2.getRetainPop()
            if (r2 == 0) goto L5a
            com.newleaf.app.android.victor.bean.VipSkuDetail r2 = r2.getProduct()
            goto L5b
        L5a:
            r2 = r3
        L5b:
            if (r2 == 0) goto L8c
            kotlin.jvm.internal.Ref$ObjectRef<xw5> r7 = r0.$loadingDialog
            androidx.appcompat.app.AppCompatActivity r8 = r0.$context
            boolean r10 = r0.$isDirectShow
            com.newleaf.app.android.victor.bean.CancelRetainPopupConfig r11 = r0.$config
            kotlin.jvm.functions.Function0<kotlin.Unit> r12 = r0.$nextAction
            com.newleaf.app.android.victor.bean.ReportBean r13 = r0.$reportBean
            com.newleaf.app.android.victor.profile.store.EnterStoreBookData r14 = r0.$entity
            kotlin.jvm.functions.Function2<com.newleaf.app.android.victor.bean.VipSkuDetail, java.lang.String, kotlin.Unit> r15 = r0.$paySuccessAction
            pa2 r2 = defpackage.ow2.a
            yg4 r2 = defpackage.b46.a
            com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$requestCancelRetainPopupData$2$invokeSuspend$$inlined$runOnMain$1 r5 = new com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$requestCancelRetainPopupData$2$invokeSuspend$$inlined$runOnMain$1
            r6 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r3
            r3 = 0
            r0.I$0 = r3
            r0.label = r4
            java.lang.Object r0 = defpackage.ki1.S(r2, r5, r0)
            if (r0 != r1) goto L89
        L88:
            return r1
        L89:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        L8c:
            java.lang.String r0 = "VipLimitTimeDiscountManager"
            java.lang.String r1 = "--requestCancelRetainPopupData  response is empty --"
            defpackage.rv.C(r0, r1)
            java.lang.String r0 = "response is empty"
            defpackage.my5.h(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$requestCancelRetainPopupData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
