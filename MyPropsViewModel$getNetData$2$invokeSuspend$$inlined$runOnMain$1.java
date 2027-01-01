package com.newleaf.app.android.victor.profile.myprops.props;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.profile.myprops.MyPropsListResp;
import com.newleaf.app.android.victor.profile.myprops.PropsDetail;
import defpackage.cd1;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.lt8;
import defpackage.m55;
import defpackage.mr6;
import defpackage.o57;
import defpackage.ws1;
import java.util.ArrayList;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.myprops.props.MyPropsViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1", f = "MyPropsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class MyPropsViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyPropsViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, a aVar, boolean z) {
        super(2, continuation);
        this.$resp$inlined = baseResp;
        this.this$0 = aVar;
        this.$isRefresh$inlined = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MyPropsViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 myPropsViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 = new MyPropsViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$resp$inlined, this.this$0, this.$isRefresh$inlined);
        myPropsViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return myPropsViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MyPropsViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e0  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        MyPropsListResp myPropsListResp = (MyPropsListResp) this.$resp$inlined.data;
        a aVar = this.this$0;
        ArrayList<PropsDetail> list = myPropsListResp.getList();
        aVar.getClass();
        if (list != null && (!list.isEmpty())) {
            int size = aVar.g.size();
            int size2 = list.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size2) {
                PropsDetail propsDetail = list.get(i3);
                i3++;
                int i4 = i2 + 1;
                if (i2 < 0) {
                    cd1.n();
                    throw null;
                }
                PropsDetail propsDetail2 = propsDetail;
                int type = propsDetail2.getType();
                if (type != 1) {
                    str = type != 3 ? "" : "story_vote";
                } else {
                    str = "interactive_card";
                }
                lt8.a.u0(i2 + size + 1, propsDetail2.getNum(), propsDetail2.getExpireTime(), "show", str);
                i2 = i4;
            }
        }
        boolean z = this.$isRefresh$inlined;
        a aVar2 = this.this$0;
        if (z) {
            ArrayList<PropsDetail> list2 = myPropsListResp.getList();
            mr6 mr6Var = aVar2.j;
            ObservableArrayList observableArrayList = aVar2.g;
            if (list2 == null || !(!list2.isEmpty())) {
                mr6Var.setValue(UIStatus.STATE_EMPTY_DATA);
            } else {
                aVar2.k++;
                observableArrayList.setNewData(list2);
                if (list2.size() % aVar2.l != 0) {
                    observableArrayList.add(new o57(ji1.o(R.string.no_more_hint), 2));
                    aVar2.f2273i.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                }
                mr6Var.setValue(UIStatus.STATE_HIDE_LOADING);
            }
        } else {
            ArrayList<PropsDetail> list3 = myPropsListResp.getList();
            if (list3 != null) {
                aVar2.getClass();
                if (list3.isEmpty()) {
                    aVar2.g.add(new o57(ji1.o(R.string.no_more_hint), 2));
                    aVar2.f2273i.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                } else {
                    aVar2.k++;
                    aVar2.g.addAll(list3);
                    if (list3.size() % aVar2.l != 0) {
                        aVar2.g.add(new o57(ji1.o(R.string.no_more_hint), 2));
                        aVar2.f2273i.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                    }
                }
            } else {
                aVar2.g.add(new o57(ji1.o(R.string.no_more_hint), 2));
                aVar2.f2273i.setValue(UIStatus.STATE_CLOSE_LOADMORE);
            }
            aVar2.f2272h.setValue(UIStatus.STATE_LOAD_MORE_FINISH);
        }
        return Unit.a;
    }
}
