package com.newleaf.app.android.victor.profile;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.MsgRedPointBean;
import defpackage.a98;
import defpackage.dq8;
import defpackage.eq8;
import defpackage.gi1;
import defpackage.j2b;
import defpackage.m55;
import defpackage.qp;
import defpackage.ws1;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.ProfileViewModel$updateMsgRedPoint$2", f = "ProfileViewModel.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, nl = {107}, s = {}, v = 2)
final class ProfileViewModel$updateMsgRedPoint$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ dq8 $myListQuery;
    int label;
    final /* synthetic */ a98 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileViewModel$updateMsgRedPoint$2(dq8 dq8Var, a98 a98Var, Continuation<? super ProfileViewModel$updateMsgRedPoint$2> continuation) {
        super(2, continuation);
        this.$myListQuery = dq8Var;
        this.this$0 = a98Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProfileViewModel$updateMsgRedPoint$2(this.$myListQuery, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ProfileViewModel$updateMsgRedPoint$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            gi1 gi1VarB = qp.b();
            gi1VarB.getClass();
            this.label = 1;
            obj = gi1VarB.H(1, 1, "1", this);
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
        if (baseResp.isResponceOk()) {
            eq8 eq8Var = eq8.a;
            dq8 dq8Var = this.$myListQuery;
            T t = baseResp.data;
            t.getClass();
            eq8Var.a(dq8Var, (MsgRedPointBean) t);
            T t2 = baseResp.data;
            a98 a98Var = this.this$0;
            MsgRedPointBean msgRedPointBean = (MsgRedPointBean) t2;
            a98Var.f40h.postValue(Boxing.boxInt(msgRedPointBean.getFeedBackReplyCount()));
            a98Var.f41i.postValue(Boxing.boxBoolean(msgRedPointBean.getMyFollowedActorPoint()));
            a98Var.j.postValue(Boxing.boxInt(msgRedPointBean.getMsgCenterCount()));
            a98Var.l.postValue(Boxing.boxInt(msgRedPointBean.getSystemMsgCount()));
            eq8.g(msgRedPointBean);
        }
        return Unit.a;
    }
}
