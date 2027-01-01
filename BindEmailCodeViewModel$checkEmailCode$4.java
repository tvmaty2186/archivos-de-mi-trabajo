package com.newleaf.app.android.victor.rewards.bindemail;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.cm0;
import defpackage.hya;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.m55;
import defpackage.rea;
import defpackage.u44;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lir3;", "Lcom/newleaf/app/android/victor/base/BaseResp;", "Lcom/newleaf/app/android/victor/rewards/bean/EmailVerifyCodeResp;", "", "it", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.rewards.bindemail.BindEmailCodeViewModel$checkEmailCode$4", f = "BindEmailCodeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class BindEmailCodeViewModel$checkEmailCode$4 extends SuspendLambda implements u44 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ cm0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindEmailCodeViewModel$checkEmailCode$4(cm0 cm0Var, Continuation<? super BindEmailCodeViewModel$checkEmailCode$4> continuation) {
        super(3, continuation);
        this.this$0 = cm0Var;
    }

    @Override // defpackage.u44
    public final Object invoke(ir3 ir3Var, Throwable th, Continuation<? super Unit> continuation) {
        BindEmailCodeViewModel$checkEmailCode$4 bindEmailCodeViewModel$checkEmailCode$4 = new BindEmailCodeViewModel$checkEmailCode$4(this.this$0, continuation);
        bindEmailCodeViewModel$checkEmailCode$4.L$0 = th;
        return bindEmailCodeViewModel$checkEmailCode$4.invokeSuspend(Unit.a);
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
        final cm0 cm0Var = this.this$0;
        Function1 function1 = new Function1() { // from class: com.newleaf.app.android.victor.rewards.bindemail.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                ErrException errException = (ErrException) obj2;
                cm0 cm0Var2 = cm0Var;
                cm0Var2.j(0, "verify_page_verify_complete", cm0Var2.f458h, errException.getCode());
                String code = errException.getCode();
                int iHashCode = code.hashCode();
                if (iHashCode != 1445) {
                    if (iHashCode != 1448) {
                        rea.g(R.string.net_request_failed_toast);
                    } else {
                        rea.g(R.string.net_request_failed_toast);
                    }
                } else if (!code.equals("-2")) {
                    String message = errException.getMessage();
                    if (message != null) {
                        rea.j(message);
                    }
                } else if (ji1.v()) {
                    rea.g(R.string.net_request_timeout_toast);
                } else {
                    String message2 = errException.getMessage();
                    if (message2 != null) {
                        rea.j(message2);
                    }
                }
                ki1.C(hya.L(cm0Var2), null, null, new BindEmailCodeViewModel$checkEmailCode$4$1$3(cm0Var2, errException, null), 3);
                return Unit.a;
            }
        };
        cm0Var.getClass();
        com.newleaf.app.android.victor.base.mvvm.a.e(th, "api/video/earn-reward/daily-task/email_task/emailVerifyCode", function1);
        return Unit.a;
    }
}
