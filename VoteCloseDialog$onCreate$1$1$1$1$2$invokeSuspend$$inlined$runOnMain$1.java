package com.newleaf.app.android.victor.common.vote.v2;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.common.vote.VoteWinsRemindResp;
import defpackage.ejb;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xw5;
import defpackage.zm2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.VoteCloseDialog$onCreate$1$1$1$1$2$invokeSuspend$$inlined$runOnMain$1", f = "VoteCloseDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class VoteCloseDialog$onCreate$1$1$1$1$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResp $resp$inlined;
    final /* synthetic */ zm2 $this_run$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ejb this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoteCloseDialog$onCreate$1$1$1$1$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, ejb ejbVar, BaseResp baseResp, zm2 zm2Var) {
        super(2, continuation);
        this.this$0 = ejbVar;
        this.$resp$inlined = baseResp;
        this.$this_run$inlined = zm2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VoteCloseDialog$onCreate$1$1$1$1$2$invokeSuspend$$inlined$runOnMain$1 voteCloseDialog$onCreate$1$1$1$1$2$invokeSuspend$$inlined$runOnMain$1 = new VoteCloseDialog$onCreate$1$1$1$1$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$resp$inlined, this.$this_run$inlined);
        voteCloseDialog$onCreate$1$1$1$1$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return voteCloseDialog$onCreate$1$1$1$1$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VoteCloseDialog$onCreate$1$1$1$1$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        ejb ejbVar = this.this$0;
        int i2 = ejb.l;
        ((xw5) ejbVar.j.getValue()).dismiss();
        if (this.$resp$inlined.isResponceOk()) {
            String remind_btn_text = ((VoteWinsRemindResp) this.$resp$inlined.data).getRemind_btn_text();
            if (remind_btn_text != null && remind_btn_text.length() != 0) {
                this.$this_run$inlined.s.setText(remind_btn_text);
            }
            this.$this_run$inlined.s.setAlpha(0.3f);
        }
        return Unit.a;
    }
}
