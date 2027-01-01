package com.newleaf.app.android.victor.rewards.bindemail;

import defpackage.cm0;
import defpackage.hb;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.u44;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lir3;", "Lcom/newleaf/app/android/victor/base/BaseResp;", "", "", "it", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.rewards.bindemail.BindEmailCodeViewModel$sendEmailCode$4", f = "BindEmailCodeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class BindEmailCodeViewModel$sendEmailCode$4 extends SuspendLambda implements u44 {
    final /* synthetic */ String $email;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ cm0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindEmailCodeViewModel$sendEmailCode$4(cm0 cm0Var, String str, Continuation<? super BindEmailCodeViewModel$sendEmailCode$4> continuation) {
        super(3, continuation);
        this.this$0 = cm0Var;
        this.$email = str;
    }

    @Override // defpackage.u44
    public final Object invoke(ir3 ir3Var, Throwable th, Continuation<? super Unit> continuation) {
        BindEmailCodeViewModel$sendEmailCode$4 bindEmailCodeViewModel$sendEmailCode$4 = new BindEmailCodeViewModel$sendEmailCode$4(this.this$0, this.$email, continuation);
        bindEmailCodeViewModel$sendEmailCode$4.L$0 = th;
        return bindEmailCodeViewModel$sendEmailCode$4.invokeSuspend(Unit.a);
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
        cm0 cm0Var = this.this$0;
        hb hbVar = new hb(8, cm0Var, this.$email);
        cm0Var.getClass();
        com.newleaf.app.android.victor.base.mvvm.a.e(th, "api/video/earn-reward/daily-task/email_task/sendMail", hbVar);
        return Unit.a;
    }
}
