package com.newleaf.app.android.victor.library.viewmodel;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.library.bean.DelHistoryResp;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import defpackage.ij4;
import defpackage.j2b;
import defpackage.m55;
import defpackage.nd4;
import defpackage.ws1;
import defpackage.yt9;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.HistoryViewModel$deleteHistory$2$invokeSuspend$$inlined$runOnMain$1", f = "HistoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class HistoryViewModel$deleteHistory$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isDeleteAll$inlined;
    final /* synthetic */ BaseResp $ret$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ij4 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryViewModel$deleteHistory$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, boolean z, ij4 ij4Var, BaseResp baseResp) {
        super(2, continuation);
        this.$isDeleteAll$inlined = z;
        this.this$0 = ij4Var;
        this.$ret$inlined = baseResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HistoryViewModel$deleteHistory$2$invokeSuspend$$inlined$runOnMain$1 historyViewModel$deleteHistory$2$invokeSuspend$$inlined$runOnMain$1 = new HistoryViewModel$deleteHistory$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$isDeleteAll$inlined, this.this$0, this.$ret$inlined);
        historyViewModel$deleteHistory$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return historyViewModel$deleteHistory$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((HistoryViewModel$deleteHistory$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        boolean z = this.$isDeleteAll$inlined;
        ij4 ij4Var = this.this$0;
        if (z) {
            ij4Var.g.clear();
            LiveEventBus.get(EventBusConfigKt.EVENT_IS_CAN_EDIT).post(Boxing.boxBoolean(false));
        } else {
            ij4Var.g.removeAll(CollectionsKt.t0(ij4Var.f3024i));
            this.this$0.g.notifyChanged();
        }
        this.this$0.f3024i.clear();
        ObservableArrayList observableArrayList = this.this$0.g;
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
            ij4 ij4Var2 = this.this$0;
            ij4Var2.l = "";
            yt9 yt9Var = ij4Var2.n;
            if (yt9Var != null) {
                yt9Var.h(null);
            }
            ij4Var2.n = ij4Var2.h("api/video/book/myHistory", new nd4(ij4Var2, 3), new HistoryViewModel$getData$2(ij4Var2, true, null));
        }
        this.this$0.k.setValue(Boxing.boxInt(12));
        LiveEventBus.get(EventBusConfigKt.EVENT_DELETE_HISTORY_SUCCESS).post(Boxing.boxBoolean(((DelHistoryResp) this.$ret$inlined.data).getHistoryCount() == 0));
        return Unit.a;
    }
}
