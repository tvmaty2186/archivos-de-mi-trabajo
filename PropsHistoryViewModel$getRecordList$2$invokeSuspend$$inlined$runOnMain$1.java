package com.newleaf.app.android.victor.profile.myprops.history;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.profile.myprops.UsePropsDetail;
import com.newleaf.app.android.victor.profile.myprops.UsePropsHistoryResp;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.ji1;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.myprops.history.PropsHistoryViewModel$getRecordList$2$invokeSuspend$$inlined$runOnMain$1", f = "PropsHistoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class PropsHistoryViewModel$getRecordList$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PropsHistoryViewModel$getRecordList$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, boolean z, a aVar) {
        super(2, continuation);
        this.$resp$inlined = baseResp;
        this.$isRefresh$inlined = z;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PropsHistoryViewModel$getRecordList$2$invokeSuspend$$inlined$runOnMain$1 propsHistoryViewModel$getRecordList$2$invokeSuspend$$inlined$runOnMain$1 = new PropsHistoryViewModel$getRecordList$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$resp$inlined, this.$isRefresh$inlined, this.this$0);
        propsHistoryViewModel$getRecordList$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return propsHistoryViewModel$getRecordList$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PropsHistoryViewModel$getRecordList$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0092  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ErrException {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        if (!this.$resp$inlined.isResponceOk()) {
            throw new ErrException("-5", dv9.h("error code: ", this.$resp$inlined.code), null, 4, null);
        }
        boolean z = this.$isRefresh$inlined;
        a aVar = this.this$0;
        BaseResp baseResp = this.$resp$inlined;
        if (z) {
            ArrayList<UsePropsDetail> data = ((UsePropsHistoryResp) baseResp.data).getData();
            mr6 mr6Var = aVar.f2268h;
            ObservableArrayList observableArrayList = aVar.g;
            if (data == null || data.isEmpty()) {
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
            ArrayList<UsePropsDetail> data2 = ((UsePropsHistoryResp) baseResp.data).getData();
            if (data2 != null) {
                aVar.getClass();
                if (data2.isEmpty()) {
                    aVar.g.add(new o57(ji1.o(R.string.no_more_hint), 2));
                    aVar.j.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                } else {
                    aVar.k++;
                    aVar.g.addAll(data2);
                    if (data2.size() % aVar.l != 0) {
                        aVar.g.add(new o57(ji1.o(R.string.no_more_hint), 2));
                        aVar.j.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                    }
                }
            } else {
                aVar.g.add(new o57(ji1.o(R.string.no_more_hint), 2));
                aVar.j.setValue(UIStatus.STATE_CLOSE_LOADMORE);
            }
            aVar.f2269i.setValue(UIStatus.STATE_LOAD_MORE_FINISH);
        }
        return Unit.a;
    }
}
