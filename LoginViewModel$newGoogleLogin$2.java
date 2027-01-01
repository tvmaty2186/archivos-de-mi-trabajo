package com.newleaf.app.android.victor.login;

import android.app.Activity;
import android.os.Bundle;
import com.facebook.AuthenticationTokenClaims;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.json.gson.GsonFactory;
import defpackage.dv9;
import defpackage.dz6;
import defpackage.i84;
import defpackage.j2b;
import defpackage.jw1;
import defpackage.kp;
import defpackage.m55;
import defpackage.v10;
import defpackage.w74;
import defpackage.ws1;
import defpackage.x3;
import defpackage.x74;
import defpackage.zx1;
import defpackage.zy5;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.LoginViewModel$newGoogleLogin$2", f = "LoginViewModel.kt", i = {0, 0, 0}, l = {205}, m = "invokeSuspend", n = {"googleSignInOption", "request", "manager"}, nl = {206}, s = {"L$0", "L$1", "L$2"}, v = 2)
final class LoginViewModel$newGoogleLogin$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel$newGoogleLogin$2(a aVar, Activity activity, Continuation<? super LoginViewModel$newGoogleLogin$2> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginViewModel$newGoogleLogin$2(this.this$0, this.$activity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((LoginViewModel$newGoogleLogin$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        String string;
        String string2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            String str = (String) this.this$0.q.getValue();
            str.getClass();
            i84 i84Var = new i84(str);
            ArrayList arrayList = new ArrayList();
            arrayList.add(i84Var);
            w74 w74Var = new w74(CollectionsKt.q0(arrayList));
            Activity activity = this.$activity;
            activity.getClass();
            jw1 jw1Var = new jw1(activity);
            Activity activity2 = this.$activity;
            this.L$0 = SpillingKt.nullOutSpilledVariable(i84Var);
            this.L$1 = SpillingKt.nullOutSpilledVariable(w74Var);
            this.L$2 = SpillingKt.nullOutSpilledVariable(jw1Var);
            this.label = 1;
            obj = jw1Var.b(activity2, w74Var, this);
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
        x74 x74Var = (x74) obj;
        x3 x3Var = x74Var != null ? x74Var.a : null;
        if (x3Var instanceof zx1) {
            zx1 zx1Var = (zx1) x3Var;
            if (((String) zx1Var.a).equals("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL")) {
                GoogleIdToken googleIdTokenVerify = new GoogleIdTokenVerifier.Builder(new dz6(), GsonFactory.getDefaultInstance()).setAudience((Collection<String>) kotlin.collections.a.b((String) this.this$0.q.getValue())).m442build().verify(kp.a((Bundle) zx1Var.b).c);
                GoogleIdToken.Payload payload = googleIdTokenVerify != null ? googleIdTokenVerify.getPayload() : null;
                if (payload == null) {
                    throw new Exception("googleAccount Invalid ID token");
                }
                String subject = payload.getSubject();
                Object obj2 = payload.get("name");
                if (obj2 == null || (string = obj2.toString()) == null) {
                    string = "";
                }
                Object obj3 = payload.get(AuthenticationTokenClaims.JSON_KEY_PICTURE);
                if (obj3 == null || (string2 = obj3.toString()) == null) {
                    string2 = "";
                }
                String email = payload.getEmail();
                String str2 = email != null ? email : "";
                zy5.a.f(this.this$0.g, v10.j(dv9.o("--new toGoogleLogin result\nuserId=", subject, "\nuserName=", string, "\nphotoUrl="), string2, "\nemail=", str2, " --"));
                a aVar = this.this$0;
                aVar.getClass();
                aVar.k(a.j(3, string, subject, string2, str2));
                return Unit.a;
            }
        }
        throw new Exception("googleAccount getCredential is no match");
    }
}
