package com.newleaf.app.android.victor.library.viewmodel;

import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import defpackage.b46;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ws1;
import defpackage.yg4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.HistoryNewViewModel$resetSelectDeleteItem$1", f = "HistoryNewViewModel.kt", i = {0}, l = {275}, m = "invokeSuspend", n = {"$i$f$runOnMain"}, nl = {278}, s = {"I$0"}, v = 2)
final class HistoryNewViewModel$resetSelectDeleteItem$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $action;
    int I$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryNewViewModel$resetSelectDeleteItem$1(a aVar, Function0<Unit> function0, Continuation<? super HistoryNewViewModel$resetSelectDeleteItem$1> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$action = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HistoryNewViewModel$resetSelectDeleteItem$1(this.this$0, this.$action, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((HistoryNewViewModel$resetSelectDeleteItem$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            ObservableArrayList observableArrayList = this.this$0.g;
            int size = observableArrayList.size();
            int i3 = 0;
            while (i3 < size) {
                T t = observableArrayList.get(i3);
                i3++;
                if (t instanceof LibraryBookBean) {
                    ((LibraryBookBean) t).setCheck(false);
                }
            }
            Function0<Unit> function0 = this.$action;
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            HistoryNewViewModel$resetSelectDeleteItem$1$invokeSuspend$$inlined$runOnMain$1 historyNewViewModel$resetSelectDeleteItem$1$invokeSuspend$$inlined$runOnMain$1 = new HistoryNewViewModel$resetSelectDeleteItem$1$invokeSuspend$$inlined$runOnMain$1(null, function0);
            this.I$0 = 0;
            this.label = 1;
            if (ki1.S(yg4Var, historyNewViewModel$resetSelectDeleteItem$1$invokeSuspend$$inlined$runOnMain$1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}
