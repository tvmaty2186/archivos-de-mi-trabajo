package com.newleaf.app.android.victor.login.phone.viewmodel;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.login.phone.bean.PhoneLoginState;
import defpackage.hya;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.js1;
import defpackage.ki1;
import defpackage.m55;
import defpackage.n3b;
import defpackage.qp;
import defpackage.rea;
import defpackage.ws1;
import defpackage.yt9;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.login.phone.viewmodel.BasePhoneLoginViewModel$getSmsCode$2", f = "BasePhoneLoginViewModel.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, nl = {158}, s = {}, v = 2)
final class BasePhoneLoginViewModel$getSmsCode$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $countryCode;
    final /* synthetic */ String $phone;
    final /* synthetic */ String $subPage;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePhoneLoginViewModel$getSmsCode$2(String str, String str2, a aVar, String str3, Continuation<? super BasePhoneLoginViewModel$getSmsCode$2> continuation) {
        super(2, continuation);
        this.$countryCode = str;
        this.$phone = str2;
        this.this$0 = aVar;
        this.$subPage = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BasePhoneLoginViewModel$getSmsCode$2(this.$countryCode, this.$phone, this.this$0, this.$subPage, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BasePhoneLoginViewModel$getSmsCode$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0099  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strO;
        int i2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            n3b n3bVarC = qp.c();
            String strI = js1.i(this.$countryCode, "@", this.$phone);
            int iJ = this.this$0.j();
            this.label = 1;
            obj = n3bVarC.h1(strI, iJ, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        BaseResp baseResp = (BaseResp) obj;
        if (baseResp == null || !baseResp.isSuccess()) {
            this.this$0.l.postValue(UIStatus.STATE_HIDE_LOADING);
            if (baseResp == null || (i2 = baseResp.code) != 20012) {
                if (baseResp == null || (strO = baseResp.msg) == null) {
                    strO = ji1.o(R.string.no_network_check_network);
                } else {
                    if (strO.length() <= 0) {
                        strO = null;
                    }
                    if (strO == null) {
                        strO = ji1.o(R.string.no_network_check_network);
                    }
                }
                rea.j(strO);
            } else {
                this.this$0.f2135i.postValue(Boxing.boxInt(i2));
            }
            a.n("fail", this.this$0.n, this.$subPage, this.$phone, String.valueOf(baseResp != null ? Boxing.boxInt(baseResp.code) : null), baseResp != null ? baseResp.msg : null);
        } else {
            this.this$0.l.postValue(UIStatus.STATE_HIDE_LOADING);
            this.this$0.k.postValue(PhoneLoginState.CODE_SEND_FINISH);
            a aVar = this.this$0;
            yt9 yt9Var = aVar.g;
            if (yt9Var != null) {
                yt9Var.h(null);
            }
            aVar.g = ki1.C(hya.L(aVar), null, null, new BasePhoneLoginViewModel$startSmsCodeCountDown$1(aVar, null), 3);
        }
        return Unit.a;
    }
}
