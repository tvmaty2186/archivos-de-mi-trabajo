package com.newleaf.app.android.victor.login.email.v2;

import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.bxb;
import defpackage.hya;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.k63;
import defpackage.ki1;
import defpackage.m55;
import defpackage.u44;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lir3;", "Lcom/newleaf/app/android/victor/base/BaseResp;", "", "", "it", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.EmailCodeViewModel$checkEmailCode$4", f = "EmailCodeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class EmailCodeViewModel$checkEmailCode$4 extends SuspendLambda implements u44 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ k63 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailCodeViewModel$checkEmailCode$4(k63 k63Var, Continuation<? super EmailCodeViewModel$checkEmailCode$4> continuation) {
        super(3, continuation);
        this.this$0 = k63Var;
    }

    @Override // defpackage.u44
    public final Object invoke(ir3 ir3Var, Throwable th, Continuation<? super Unit> continuation) {
        EmailCodeViewModel$checkEmailCode$4 emailCodeViewModel$checkEmailCode$4 = new EmailCodeViewModel$checkEmailCode$4(this.this$0, continuation);
        emailCodeViewModel$checkEmailCode$4.L$0 = th;
        return emailCodeViewModel$checkEmailCode$4.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th = (Throwable) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        this.this$0.j("verify_fail");
        final k63 k63Var = this.this$0;
        Function1 function1 = new Function1() { // from class: com.newleaf.app.android.victor.login.email.v2.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                ErrException errException = (ErrException) obj2;
                bxb.E(errException);
                k63 k63Var2 = k63Var;
                ki1.C(hya.L(k63Var2), null, null, new EmailCodeViewModel$checkEmailCode$4$1$1(k63Var2, errException, null), 3);
                return Unit.a;
            }
        };
        k63Var.getClass();
        com.newleaf.app.android.victor.base.mvvm.a.e(th, "api/video/user/checkEmailCode", function1);
        return Unit.a;
    }
}
