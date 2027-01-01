package com.newleaf.app.android.victor.login;

import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.g;
import com.facebook.q0;
import defpackage.dv9;
import defpackage.gz6;
import defpackage.j2b;
import defpackage.m55;
import defpackage.px8;
import defpackage.ws1;
import defpackage.zy5;
import defpackage.zz0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.LoginViewModel$facebookAccount$2", f = "LoginViewModel.kt", i = {}, l = {268}, m = "invokeSuspend", n = {}, nl = {269}, s = {}, v = 2)
final class LoginViewModel$facebookAccount$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ AccessToken $token;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel$facebookAccount$2(a aVar, AccessToken accessToken, Continuation<? super LoginViewModel$facebookAccount$2> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$token = accessToken;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginViewModel$facebookAccount$2(this.this$0, this.$token, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((LoginViewModel$facebookAccount$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        JSONObject jSONObjectOptJSONObject;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        String strOptString = null;
        if (i2 == 0) {
            b.b(obj);
            a aVar = this.this$0;
            AccessToken accessToken = this.$token;
            this.label = 1;
            aVar.getClass();
            zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            zz0Var.v();
            try {
                String str = q0.j;
                q0 q0VarS = g.s(accessToken, new gz6(zz0Var, 28));
                Bundle bundle = new Bundle();
                bundle.putString("fields", "id,name,picture,email,birthday,gender,link");
                q0VarS.d = bundle;
                q0VarS.c();
            } catch (Exception e) {
                e.printStackTrace();
                px8 px8Var = Result.Companion;
                zz0Var.resumeWith(Result.m806constructorimpl(new Result.Failure(e)));
            }
            obj = zz0Var.s();
            if (obj == m55.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
        }
        JSONObject jSONObject = (JSONObject) obj;
        String strOptString2 = jSONObject.optString("name");
        String strOptString3 = jSONObject.optString("id");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(AuthenticationTokenClaims.JSON_KEY_PICTURE);
        if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("data")) != null) {
            strOptString = jSONObjectOptJSONObject.optString("url");
        }
        String strOptString4 = jSONObject.optString("email");
        zy5 zy5Var = zy5.a;
        String str2 = this.this$0.g;
        StringBuilder sbO = dv9.o("--facebookAccount thread=", Thread.currentThread().getName(), "  userId=", strOptString3, " photoUrl=");
        sbO.append(strOptString);
        sbO.append("--");
        zy5Var.f(str2, sbO.toString());
        a aVar2 = this.this$0;
        String strValueOf = String.valueOf(strOptString);
        aVar2.getClass();
        aVar2.k(a.j(2, strOptString2, strOptString3, strValueOf, strOptString4));
        return Unit.a;
    }
}
