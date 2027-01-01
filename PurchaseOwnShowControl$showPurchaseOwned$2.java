package com.newleaf.app.android.victor.dialog.control;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.OwnedUserInfo;
import com.newleaf.app.android.victor.dialog.i;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.nr;
import defpackage.qc8;
import defpackage.qr5;
import defpackage.sc8;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.control.PurchaseOwnShowControl$showPurchaseOwned$2", f = "PurchaseOwnShowControl.kt", i = {1}, l = {61, 62}, m = "invokeSuspend", n = {"response"}, nl = {60, 93}, s = {"L$0"}, v = 2)
final class PurchaseOwnShowControl$showPurchaseOwned$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ Function0<Unit> $callback;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ Integer $chapterOrderId;
    final /* synthetic */ ComponentActivity $context;
    final /* synthetic */ String $merchantOrderId;
    final /* synthetic */ String $pageName;
    final /* synthetic */ String $sceneName;
    final /* synthetic */ Function0<Unit> $transferFailAction;
    final /* synthetic */ Function0<Unit> $transferSuccessAction;
    Object L$0;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.dialog.control.PurchaseOwnShowControl$showPurchaseOwned$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.dialog.control.PurchaseOwnShowControl$showPurchaseOwned$2$1", f = "PurchaseOwnShowControl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bookId;
        final /* synthetic */ Function0<Unit> $callback;
        final /* synthetic */ String $chapterId;
        final /* synthetic */ Integer $chapterOrderId;
        final /* synthetic */ ComponentActivity $context;
        final /* synthetic */ String $merchantOrderId;
        final /* synthetic */ String $pageName;
        final /* synthetic */ BaseResp<OwnedUserInfo> $response;
        final /* synthetic */ String $sceneName;
        final /* synthetic */ Function0<Unit> $transferFailAction;
        final /* synthetic */ Function0<Unit> $transferSuccessAction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ComponentActivity componentActivity, BaseResp<OwnedUserInfo> baseResp, String str, String str2, String str3, Function0<Unit> function0, Function0<Unit> function1, String str4, String str5, Integer num, Function0<Unit> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = componentActivity;
            this.$response = baseResp;
            this.$merchantOrderId = str;
            this.$sceneName = str2;
            this.$pageName = str3;
            this.$transferSuccessAction = function0;
            this.$transferFailAction = function1;
            this.$bookId = str4;
            this.$chapterId = str5;
            this.$chapterOrderId = num;
            this.$callback = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$response, this.$merchantOrderId, this.$sceneName, this.$pageName, this.$transferSuccessAction, this.$transferFailAction, this.$bookId, this.$chapterId, this.$chapterOrderId, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            qr5 lifecycle = this.$context.getLifecycle();
            if ((lifecycle != null ? lifecycle.b() : null) == Lifecycle$State.RESUMED) {
                BaseResp<OwnedUserInfo> baseResp = this.$response;
                if (baseResp == null || !baseResp.isResponceOk() || this.$response.data.getUid() <= 0 || (str = this.$merchantOrderId) == null || str.length() <= 0) {
                    sc8 sc8Var = new sc8(this.$context, this.$sceneName, this.$pageName, this.$bookId, this.$chapterId, this.$chapterOrderId, 6, this.$callback);
                    Function0<Unit> function0 = this.$callback;
                    Function0<Unit> function1 = this.$transferFailAction;
                    sc8Var.q = ji1.o(R.string.pay_owned_state_visitors);
                    sc8Var.n = function0;
                    sc8Var.p = new nr(7, function1);
                    sc8Var.show();
                } else {
                    int i2 = i.p;
                    ComponentActivity componentActivity = this.$context;
                    String str2 = this.$sceneName;
                    String str3 = this.$pageName;
                    OwnedUserInfo ownedUserInfo = this.$response.data;
                    String str4 = this.$merchantOrderId;
                    Function0<Unit> function2 = this.$transferSuccessAction;
                    Function0<Unit> function3 = this.$transferFailAction;
                    qc8 qc8Var = new qc8(0, this.$callback);
                    componentActivity.getClass();
                    i iVar = new i(componentActivity, str2, str3, ownedUserInfo, str4, function2, function3);
                    iVar.setOnDismissListener(qc8Var);
                    iVar.show();
                }
            } else {
                Function0<Unit> function4 = this.$transferFailAction;
                if (function4 != null) {
                    function4.invoke();
                }
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchaseOwnShowControl$showPurchaseOwned$2(String str, ComponentActivity componentActivity, String str2, String str3, Function0<Unit> function0, Function0<Unit> function1, String str4, String str5, Integer num, Function0<Unit> function2, Continuation<? super PurchaseOwnShowControl$showPurchaseOwned$2> continuation) {
        super(2, continuation);
        this.$merchantOrderId = str;
        this.$context = componentActivity;
        this.$sceneName = str2;
        this.$pageName = str3;
        this.$transferSuccessAction = function0;
        this.$transferFailAction = function1;
        this.$bookId = str4;
        this.$chapterId = str5;
        this.$chapterOrderId = num;
        this.$callback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PurchaseOwnShowControl$showPurchaseOwned$2(this.$merchantOrderId, this.$context, this.$sceneName, this.$pageName, this.$transferSuccessAction, this.$transferFailAction, this.$bookId, this.$chapterId, this.$chapterOrderId, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PurchaseOwnShowControl$showPurchaseOwned$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0069, code lost:
    
        if (defpackage.ki1.S(r2, r4, r17) == r1) goto L15;
     */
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
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L25
            if (r2 == r4) goto L1f
            if (r2 != r3) goto L18
            java.lang.Object r0 = r0.L$0
            com.newleaf.app.android.victor.base.BaseResp r0 = (com.newleaf.app.android.victor.base.BaseResp) r0
            kotlin.b.b(r18)
            goto L6c
        L18:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r0)
            r0 = 0
            return r0
        L1f:
            kotlin.b.b(r18)
            r2 = r18
            goto L3b
        L25:
            kotlin.b.b(r18)
            java.lang.Class<n3b> r2 = defpackage.n3b.class
            java.lang.Object r2 = defpackage.ji1.n(r2)
            n3b r2 = (defpackage.n3b) r2
            java.lang.String r5 = r0.$merchantOrderId
            r0.label = r4
            java.lang.Object r2 = r2.s(r5, r0)
            if (r2 != r1) goto L3b
            goto L6b
        L3b:
            r6 = r2
            com.newleaf.app.android.victor.base.BaseResp r6 = (com.newleaf.app.android.victor.base.BaseResp) r6
            pa2 r2 = defpackage.ow2.a
            yg4 r2 = defpackage.b46.a
            com.newleaf.app.android.victor.dialog.control.PurchaseOwnShowControl$showPurchaseOwned$2$1 r4 = new com.newleaf.app.android.victor.dialog.control.PurchaseOwnShowControl$showPurchaseOwned$2$1
            androidx.activity.ComponentActivity r5 = r0.$context
            java.lang.String r7 = r0.$merchantOrderId
            java.lang.String r8 = r0.$sceneName
            java.lang.String r9 = r0.$pageName
            kotlin.jvm.functions.Function0<kotlin.Unit> r10 = r0.$transferSuccessAction
            kotlin.jvm.functions.Function0<kotlin.Unit> r11 = r0.$transferFailAction
            java.lang.String r12 = r0.$bookId
            java.lang.String r13 = r0.$chapterId
            java.lang.Integer r14 = r0.$chapterOrderId
            kotlin.jvm.functions.Function0<kotlin.Unit> r15 = r0.$callback
            r16 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r0 = defpackage.ki1.S(r2, r4, r0)
            if (r0 != r1) goto L6c
        L6b:
            return r1
        L6c:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.dialog.control.PurchaseOwnShowControl$showPurchaseOwned$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
