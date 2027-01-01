package com.newleaf.app.android.victor.login.email.v2;

import defpackage.b73;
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
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lir3;", "Lcom/newleaf/app/android/victor/base/BaseResp;", "", "", "it", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingViewModel$resetEmailPassword$4", f = "EmailPasswordSettingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class EmailPasswordSettingViewModel$resetEmailPassword$4 extends SuspendLambda implements u44 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailPasswordSettingViewModel$resetEmailPassword$4(f fVar, Continuation<? super EmailPasswordSettingViewModel$resetEmailPassword$4> continuation) {
        super(3, continuation);
        this.this$0 = fVar;
    }

    @Override // defpackage.u44
    public final Object invoke(ir3 ir3Var, Throwable th, Continuation<? super Unit> continuation) {
        EmailPasswordSettingViewModel$resetEmailPassword$4 emailPasswordSettingViewModel$resetEmailPassword$4 = new EmailPasswordSettingViewModel$resetEmailPassword$4(this.this$0, continuation);
        emailPasswordSettingViewModel$resetEmailPassword$4.L$0 = th;
        return emailPasswordSettingViewModel$resetEmailPassword$4.invokeSuspend(Unit.a);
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
        f fVar = this.this$0;
        b73 b73Var = new b73(0);
        fVar.getClass();
        com.newleaf.app.android.victor.base.mvvm.a.e(th, "api/video/user/changeEmailPassword", b73Var);
        return Unit.a;
    }
}
