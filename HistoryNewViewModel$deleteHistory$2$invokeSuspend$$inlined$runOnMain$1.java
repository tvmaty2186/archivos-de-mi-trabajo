package com.newleaf.app.android.victor.library.viewmodel;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.library.bean.DelHistoryResp;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.HistoryNewViewModel$deleteHistory$2$invokeSuspend$$inlined$runOnMain$1", f = "HistoryNewViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class HistoryNewViewModel$deleteHistory$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isDeleteAll$inlined;
    final /* synthetic */ BaseResp $ret$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryNewViewModel$deleteHistory$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, a aVar, BaseResp baseResp, boolean z) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$ret$inlined = baseResp;
        this.$isDeleteAll$inlined = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HistoryNewViewModel$deleteHistory$2$invokeSuspend$$inlined$runOnMain$1 historyNewViewModel$deleteHistory$2$invokeSuspend$$inlined$runOnMain$1 = new HistoryNewViewModel$deleteHistory$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$ret$inlined, this.$isDeleteAll$inlined);
        historyNewViewModel$deleteHistory$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return historyNewViewModel$deleteHistory$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((HistoryNewViewModel$deleteHistory$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        this.this$0.n = ((DelHistoryResp) this.$ret$inlined.data).getHistoryCount();
        boolean z = this.$isDeleteAll$inlined;
        a aVar = this.this$0;
        if (z) {
            aVar.g.clear();
            LiveEventBus.get(EventBusConfigKt.EVENT_IS_CAN_EDIT).post(Boxing.boxBoolean(false));
        } else {
            aVar.g.removeAll(CollectionsKt.t0(aVar.f2117i));
            this.this$0.g.notifyChanged();
        }
        this.this$0.f2117i.clear();
        a aVar2 = this.this$0;
        aVar2.o = false;
        ObservableArrayList observableArrayList = aVar2.g;
        ArrayList arrayList = new ArrayList();
        int size = observableArrayList.size();
        int i2 = 0;
        while (i2 < size) {
            T t = observableArrayList.get(i2);
            i2++;
            if (t instanceof LibraryBookBean) {
                arrayList.add(t);
            }
        }
        if (arrayList.isEmpty()) {
            this.this$0.b.setValue(Boxing.boxInt(1));
            a.m(this.this$0, false, 1);
        }
        this.this$0.m.setValue(Boxing.boxInt(12));
        LiveEventBus.get(EventBusConfigKt.EVENT_DELETE_HISTORY_SUCCESS).post(Boxing.boxBoolean(((DelHistoryResp) this.$ret$inlined.data).getHistoryCount() == 0));
        return Unit.a;
    }
}
