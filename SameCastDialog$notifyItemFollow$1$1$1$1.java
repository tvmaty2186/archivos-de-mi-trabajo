package com.newleaf.app.android.victor.hall.discover.dialog;

import androidx.recyclerview.widget.q;
import defpackage.j2b;
import defpackage.m55;
import defpackage.sl2;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.dialog.SameCastDialog$notifyItemFollow$1$1$1$1", f = "SameCastDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class SameCastDialog$notifyItemFollow$1$1$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $index;
    int label;
    final /* synthetic */ SameCastDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SameCastDialog$notifyItemFollow$1$1$1$1(SameCastDialog sameCastDialog, int i2, Continuation<? super SameCastDialog$notifyItemFollow$1$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = sameCastDialog;
        this.$index = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SameCastDialog$notifyItemFollow$1$1$1$1(this.this$0, this.$index, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SameCastDialog$notifyItemFollow$1$1$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        q adapter = ((sl2) this.this$0.o()).s.getAdapter();
        if (adapter != null) {
            adapter.notifyItemChanged(this.$index);
        }
        return Unit.a;
    }
}
