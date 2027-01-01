package com.newleaf.app.android.victor.rewards;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.bean.PaymentProcessEmailBindSwitch;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.manager.l;
import defpackage.j2b;
import defpackage.m55;
import defpackage.n3b;
import defpackage.qp;
import defpackage.ws1;
import defpackage.xxa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.rewards.BindEmailViewModel$bindEmail$2", f = "BindEmailViewModel.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, nl = {31}, s = {}, v = 2)
final class BindEmailViewModel$bindEmail$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $email;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindEmailViewModel$bindEmail$2(String str, a aVar, Continuation<? super BindEmailViewModel$bindEmail$2> continuation) {
        super(2, continuation);
        this.$email = str;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BindEmailViewModel$bindEmail$2(this.$email, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BindEmailViewModel$bindEmail$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PaymentProcessEmailBindSwitch paymentProcessEmailBindSwitch;
        PaymentProcessEmailBindSwitch paymentProcessEmailBindSwitch2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            n3b n3bVarC = qp.c();
            n3bVarC.getClass();
            String str = this.$email;
            this.label = 1;
            obj = n3bVarC.T1(str, false, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        BaseResp baseResp = (BaseResp) obj;
        if (baseResp.isSuccess()) {
            l lVar = xxa.a;
            UserInfo userInfoB = lVar.B();
            if (userInfoB != null && (paymentProcessEmailBindSwitch2 = userInfoB.getPaymentProcessEmailBindSwitch()) != null) {
                paymentProcessEmailBindSwitch2.setEnable(false);
            }
            UserInfo userInfoB2 = lVar.B();
            if (userInfoB2 != null && (paymentProcessEmailBindSwitch = userInfoB2.getPaymentProcessEmailBindSwitch()) != null) {
                paymentProcessEmailBindSwitch.setBindEmail(true);
            }
        }
        this.this$0.g.postValue(UIStatus.STATE_HIDE_LOADING);
        this.this$0.f2317h.postValue(baseResp);
        return Unit.a;
    }
}
