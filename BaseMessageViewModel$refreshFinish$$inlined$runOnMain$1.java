package com.newleaf.app.android.victor.profile.message.common;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import defpackage.b0;
import defpackage.j2b;
import defpackage.m55;
import defpackage.o57;
import defpackage.ws1;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.message.common.BaseMessageViewModel$refreshFinish$$inlined$runOnMain$1", f = "BaseMessageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class BaseMessageViewModel$refreshFinish$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ MessageCenterBean $data$inlined;
    final /* synthetic */ List $newList$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMessageViewModel$refreshFinish$$inlined$runOnMain$1(Continuation continuation, List list, a aVar, MessageCenterBean messageCenterBean) {
        super(2, continuation);
        this.$newList$inlined = list;
        this.this$0 = aVar;
        this.$data$inlined = messageCenterBean;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BaseMessageViewModel$refreshFinish$$inlined$runOnMain$1 baseMessageViewModel$refreshFinish$$inlined$runOnMain$1 = new BaseMessageViewModel$refreshFinish$$inlined$runOnMain$1(continuation, this.$newList$inlined, this.this$0, this.$data$inlined);
        baseMessageViewModel$refreshFinish$$inlined$runOnMain$1.L$0 = obj;
        return baseMessageViewModel$refreshFinish$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BaseMessageViewModel$refreshFinish$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        List list = this.$newList$inlined;
        if (list == null || !(!list.isEmpty())) {
            this.this$0.f2264i.setValue(UIStatus.STATE_EMPTY_DATA);
        } else {
            a aVar = this.this$0;
            aVar.n++;
            aVar.f2263h.setNewData(this.$newList$inlined);
            this.this$0.f2264i.setValue(UIStatus.STATE_REFRESH_FINISH);
            List<MessageInfo> list2 = this.$data$inlined.getList();
            if (list2 != null) {
                List<MessageInfo> list3 = list2;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator<T> it = list3.iterator();
                    while (it.hasNext()) {
                        if (((MessageInfo) it.next()).isRead() == 0) {
                            a aVar2 = this.this$0;
                            aVar2.getClass();
                            aVar2.h("/api/ms/remind/message_center/tab_read", new b0(aVar2, 21), new BaseMessageViewModel$markMessageRead$2(aVar2, null));
                            break;
                        }
                    }
                }
            }
        }
        if (this.$data$inlined.m495isFinished()) {
            ObservableArrayList observableArrayList = this.this$0.f2263h;
            observableArrayList.getClass();
            Object objW = CollectionsKt.W(observableArrayList);
            if (objW != null && !(objW instanceof o57)) {
                observableArrayList.add(new o57(null, 3));
            }
            this.this$0.k.setValue(UIStatus.STATE_CLOSE_LOADMORE);
        }
        return Unit.a;
    }
}
