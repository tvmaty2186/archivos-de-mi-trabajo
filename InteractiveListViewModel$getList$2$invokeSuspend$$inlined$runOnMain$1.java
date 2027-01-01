package com.newleaf.app.android.victor.profile.myprops.interactivelist;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.profile.myprops.InteractiveListResp;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.mr6;
import defpackage.o57;
import defpackage.od8;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.myprops.interactivelist.InteractiveListViewModel$getList$2$invokeSuspend$$inlined$runOnMain$1", f = "InteractiveListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class InteractiveListViewModel$getList$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractiveListViewModel$getList$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, boolean z, a aVar) {
        super(2, continuation);
        this.$resp$inlined = baseResp;
        this.$isRefresh$inlined = z;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InteractiveListViewModel$getList$2$invokeSuspend$$inlined$runOnMain$1 interactiveListViewModel$getList$2$invokeSuspend$$inlined$runOnMain$1 = new InteractiveListViewModel$getList$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$resp$inlined, this.$isRefresh$inlined, this.this$0);
        interactiveListViewModel$getList$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return interactiveListViewModel$getList$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((InteractiveListViewModel$getList$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0098  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        if (this.$resp$inlined.isResponceOk()) {
            InteractiveListResp interactiveListResp = (InteractiveListResp) this.$resp$inlined.data;
            if (this.$isRefresh$inlined) {
                ExecutorService executorService = od8.a;
                od8.d(PvPage.PropsInteractiveList, 0, 6);
                a aVar = this.this$0;
                ArrayList<HallBookBean> data = interactiveListResp.getData();
                mr6 mr6Var = aVar.f2270h;
                ObservableArrayList observableArrayList = aVar.g;
                if (data == null || !(!data.isEmpty())) {
                    mr6Var.setValue(UIStatus.STATE_EMPTY_DATA);
                } else {
                    aVar.k++;
                    observableArrayList.setNewData(data);
                    if (data.size() % aVar.l != 0) {
                        observableArrayList.add(new o57(ji1.o(R.string.no_more_hint), 2));
                        aVar.j.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                    }
                    mr6Var.setValue(UIStatus.STATE_HIDE_LOADING);
                }
            } else {
                a aVar2 = this.this$0;
                ArrayList<HallBookBean> data2 = interactiveListResp.getData();
                if (data2 != null) {
                    aVar2.getClass();
                    if (data2.isEmpty()) {
                        aVar2.g.add(new o57(ji1.o(R.string.no_more_hint), 2));
                        aVar2.j.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                    } else {
                        aVar2.k++;
                        aVar2.g.addAll(data2);
                        if (data2.size() % aVar2.l != 0) {
                            aVar2.g.add(new o57(ji1.o(R.string.no_more_hint), 2));
                            aVar2.j.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                        }
                    }
                } else {
                    aVar2.g.add(new o57(ji1.o(R.string.no_more_hint), 2));
                    aVar2.j.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                }
                aVar2.f2271i.setValue(UIStatus.STATE_LOAD_MORE_FINISH);
            }
        }
        return Unit.a;
    }
}
