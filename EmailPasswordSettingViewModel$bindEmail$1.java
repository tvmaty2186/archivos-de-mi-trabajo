package com.newleaf.app.android.victor.login.email.v2;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.ir3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lir3;", "Lcom/newleaf/app/android/victor/base/BaseResp;", "Lcom/newleaf/app/android/victor/login/email/BindEmailResp;", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingViewModel$bindEmail$1", f = "EmailPasswordSettingViewModel.kt", i = {0, 1, 1}, l = {205, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "resp"}, nl = {210, 215}, s = {"L$0", "L$0", "L$1"}, v = 2)
final class EmailPasswordSettingViewModel$bindEmail$1 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $code;
    final /* synthetic */ String $email;
    final /* synthetic */ String $password;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailPasswordSettingViewModel$bindEmail$1(String str, String str2, String str3, Continuation<? super EmailPasswordSettingViewModel$bindEmail$1> continuation) {
        super(2, continuation);
        this.$email = str;
        this.$password = str2;
        this.$code = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EmailPasswordSettingViewModel$bindEmail$1 emailPasswordSettingViewModel$bindEmail$1 = new EmailPasswordSettingViewModel$bindEmail$1(this.$email, this.$password, this.$code, continuation);
        emailPasswordSettingViewModel$bindEmail$1.L$0 = obj;
        return emailPasswordSettingViewModel$bindEmail$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
        return ((EmailPasswordSettingViewModel$bindEmail$1) create(ir3Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x009b, code lost:
    
        if (r2.emit(r10, r9) == r3) goto L34;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            r9 = this;
            java.lang.String r1 = ""
            java.lang.Object r0 = r9.L$0
            r2 = r0
            ir3 r2 = (defpackage.ir3) r2
            java.lang.Object r3 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r4 = 2
            r5 = 1
            if (r0 == 0) goto L29
            if (r0 == r5) goto L25
            if (r0 != r4) goto L1e
            java.lang.Object r9 = r9.L$1
            com.newleaf.app.android.victor.base.BaseResp r9 = (com.newleaf.app.android.victor.base.BaseResp) r9
            kotlin.b.b(r10)
            goto L9e
        L1e:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r9)
            r9 = 0
            return r9
        L25:
            kotlin.b.b(r10)
            goto L6e
        L29:
            kotlin.b.b(r10)
            n3b r10 = defpackage.qp.c()
            java.lang.String r6 = r9.$email
            java.lang.String r0 = r9.$password
            int r7 = com.newleaf.app.android.victor.util.SBUtil.PRIVATE_KEY_VERSION
            r0.getClass()
            java.nio.charset.Charset r8 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Exception -> L5d
            r8.getClass()     // Catch: java.lang.Exception -> L5d
            byte[] r0 = r0.getBytes(r8)     // Catch: java.lang.Exception -> L5d
            r0.getClass()     // Catch: java.lang.Exception -> L5d
            byte[] r0 = defpackage.rv.p(r0)     // Catch: java.lang.Exception -> L5d
            r8 = 0
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r8)     // Catch: java.lang.Exception -> L5d
            java.lang.String r0 = com.newleaf.app.android.victor.util.SBUtil.encryptSrc(r0, r7)     // Catch: java.lang.Exception -> L53
            goto L58
        L53:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Exception -> L5d
            r0 = r1
        L58:
            if (r0 != 0) goto L5b
            goto L61
        L5b:
            r1 = r0
            goto L61
        L5d:
            r0 = move-exception
            r0.printStackTrace()
        L61:
            java.lang.String r0 = r9.$code
            r9.L$0 = r2
            r9.label = r5
            java.lang.Object r10 = r10.C(r6, r1, r0, r9)
            if (r10 != r3) goto L6e
            goto L9d
        L6e:
            com.newleaf.app.android.victor.base.BaseResp r10 = (com.newleaf.app.android.victor.base.BaseResp) r10
            boolean r0 = r10.isResponceOk()
            if (r0 == 0) goto La1
            com.newleaf.app.android.victor.manager.l r0 = defpackage.xxa.a
            com.newleaf.app.android.victor.bean.UserInfo r0 = r0.B()
            if (r0 == 0) goto L89
            com.newleaf.app.android.victor.bean.UserInfoDetail r0 = r0.getUser_info()
            if (r0 == 0) goto L89
            java.lang.String r1 = r9.$email
            r0.setLoginEmail(r1)
        L89:
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r9.L$0 = r0
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r9.L$1 = r0
            r9.label = r4
            java.lang.Object r9 = r2.emit(r10, r9)
            if (r9 != r3) goto L9e
        L9d:
            return r3
        L9e:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        La1:
            com.newleaf.app.android.victor.net.exception.ErrException r0 = new com.newleaf.app.android.victor.net.exception.ErrException
            int r9 = r10.code
            java.lang.String r1 = java.lang.String.valueOf(r9)
            java.lang.String r2 = r10.msg
            r4 = 4
            r5 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingViewModel$bindEmail$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
