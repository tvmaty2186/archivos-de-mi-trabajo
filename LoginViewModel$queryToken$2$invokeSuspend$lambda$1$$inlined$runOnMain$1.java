package com.newleaf.app.android.victor.login;

import com.newleaf.app.android.victor.bean.QueryData;
import com.newleaf.app.android.victor.bean.QueryUserInfoResponse;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.LoginViewModel$queryToken$2$invokeSuspend$lambda$1$$inlined$runOnMain$1", f = "LoginViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class LoginViewModel$queryToken$2$invokeSuspend$lambda$1$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ QueryUserInfoResponse $it$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel$queryToken$2$invokeSuspend$lambda$1$$inlined$runOnMain$1(Continuation continuation, QueryUserInfoResponse queryUserInfoResponse, a aVar) {
        super(2, continuation);
        this.$it$inlined = queryUserInfoResponse;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LoginViewModel$queryToken$2$invokeSuspend$lambda$1$$inlined$runOnMain$1 loginViewModel$queryToken$2$invokeSuspend$lambda$1$$inlined$runOnMain$1 = new LoginViewModel$queryToken$2$invokeSuspend$lambda$1$$inlined$runOnMain$1(continuation, this.$it$inlined, this.this$0);
        loginViewModel$queryToken$2$invokeSuspend$lambda$1$$inlined$runOnMain$1.L$0 = obj;
        return loginViewModel$queryToken$2$invokeSuspend$lambda$1$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((LoginViewModel$queryToken$2$invokeSuspend$lambda$1$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        QueryData data = this.$it$inlined.getData();
        HashMap<String, String> user = data != null ? data.getUser() : null;
        user.getClass();
        String str = user.get("display_name");
        String str2 = user.get("union_id");
        String str3 = user.get("avatar_url");
        a aVar = this.this$0;
        String strValueOf = String.valueOf(str3);
        aVar.getClass();
        aVar.k(a.j(5, str, str2, strValueOf, ""));
        return Unit.a;
    }
}
