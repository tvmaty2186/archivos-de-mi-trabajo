package com.newleaf.app.android.victor.login.email.v2;

import defpackage.ir3;
import defpackage.k63;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lir3;", "Lcom/newleaf/app/android/victor/base/BaseResp;", "", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.EmailCodeViewModel$sendEmailCode$1", f = "EmailCodeViewModel.kt", i = {0, 1, 1}, l = {78, 80}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "resp"}, nl = {79, 82}, s = {"L$0", "L$0", "L$1"}, v = 2)
final class EmailCodeViewModel$sendEmailCode$1 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $email;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ k63 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailCodeViewModel$sendEmailCode$1(String str, k63 k63Var, Continuation<? super EmailCodeViewModel$sendEmailCode$1> continuation) {
        super(2, continuation);
        this.$email = str;
        this.this$0 = k63Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EmailCodeViewModel$sendEmailCode$1 emailCodeViewModel$sendEmailCode$1 = new EmailCodeViewModel$sendEmailCode$1(this.$email, this.this$0, continuation);
        emailCodeViewModel$sendEmailCode$1.L$0 = obj;
        return emailCodeViewModel$sendEmailCode$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
        return ((EmailCodeViewModel$sendEmailCode$1) create(ir3Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x005d  */
    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
    
        if (r0.emit(r8, r7) == r1) goto L32;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            r7 = this;
            java.lang.Object r0 = r7.L$0
            ir3 r0 = (defpackage.ir3) r0
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r7.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L26
            if (r2 == r4) goto L22
            if (r2 != r3) goto L1b
            java.lang.Object r7 = r7.L$1
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            kotlin.b.b(r8)
            goto L88
        L1b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            r7 = 0
            return r7
        L22:
            kotlin.b.b(r8)
            goto L6b
        L26:
            kotlin.b.b(r8)
            n3b r8 = defpackage.qp.c()
            java.lang.String r2 = r7.$email
            k63 r5 = r7.this$0
            java.lang.String r5 = r5.f3459i
            int r6 = r5.hashCode()
            switch(r6) {
                case -1656774449: goto L55;
                case -1609748556: goto L4c;
                case -469743720: goto L46;
                case -236274152: goto L3b;
                default: goto L3a;
            }
        L3a:
            goto L5d
        L3b:
            java.lang.String r6 = "from_forget_password"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L44
            goto L5d
        L44:
            r5 = 3
            goto L60
        L46:
            java.lang.String r6 = "from_register"
            r5.equals(r6)
            goto L5d
        L4c:
            java.lang.String r6 = "from_change_bind_email"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L5f
            goto L5d
        L55:
            java.lang.String r6 = "from_bind_email"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L5f
        L5d:
            r5 = r4
            goto L60
        L5f:
            r5 = r3
        L60:
            r7.L$0 = r0
            r7.label = r4
            java.lang.Object r8 = r8.e1(r2, r5, r7)
            if (r8 != r1) goto L6b
            goto L87
        L6b:
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            boolean r2 = r8.isResponceOk()
            if (r2 == 0) goto L8b
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r7.L$0 = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$1 = r2
            r7.label = r3
            java.lang.Object r7 = r0.emit(r8, r7)
            if (r7 != r1) goto L88
        L87:
            return r1
        L88:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L8b:
            com.newleaf.app.android.victor.net.exception.ErrException r0 = new com.newleaf.app.android.victor.net.exception.ErrException
            int r7 = r8.code
            java.lang.String r1 = java.lang.String.valueOf(r7)
            java.lang.String r2 = r8.msg
            r4 = 4
            r5 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.login.email.v2.EmailCodeViewModel$sendEmailCode$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
