package com.newleaf.app.android.victor.common.vote.v2;

import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.ejb;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rea;
import defpackage.xw5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.VoteCloseDialog$onCreate$1$1$1$1$1", f = "VoteCloseDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class VoteCloseDialog$onCreate$1$1$1$1$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ejb this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoteCloseDialog$onCreate$1$1$1$1$1(ejb ejbVar, Continuation<? super VoteCloseDialog$onCreate$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = ejbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VoteCloseDialog$onCreate$1$1$1$1$1 voteCloseDialog$onCreate$1$1$1$1$1 = new VoteCloseDialog$onCreate$1$1$1$1$1(this.this$0, continuation);
        voteCloseDialog$onCreate$1$1$1$1$1.L$0 = obj;
        return voteCloseDialog$onCreate$1$1$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((VoteCloseDialog$onCreate$1$1$1$1$1) create(errException, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ErrException errException = (ErrException) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        ejb ejbVar = this.this$0;
        int i2 = ejb.l;
        ((xw5) ejbVar.j.getValue()).dismiss();
        rea.j(errException.getMessage());
        return Unit.a;
    }
}
