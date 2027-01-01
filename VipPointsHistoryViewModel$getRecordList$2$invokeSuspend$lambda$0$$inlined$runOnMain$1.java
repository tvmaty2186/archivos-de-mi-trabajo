package com.newleaf.app.android.victor.profile.points;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.profile.record.RecordDetail;
import com.newleaf.app.android.victor.profile.record.VipPointsHistory;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.points.VipPointsHistoryViewModel$getRecordList$2$invokeSuspend$lambda$0$$inlined$runOnMain$1", f = "VipPointsHistoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class VipPointsHistoryViewModel$getRecordList$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipPointsHistoryViewModel$getRecordList$2$invokeSuspend$lambda$0$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, boolean z, a aVar) {
        super(2, continuation);
        this.$resp$inlined = baseResp;
        this.$isRefresh$inlined = z;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VipPointsHistoryViewModel$getRecordList$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 vipPointsHistoryViewModel$getRecordList$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 = new VipPointsHistoryViewModel$getRecordList$2$invokeSuspend$lambda$0$$inlined$runOnMain$1(continuation, this.$resp$inlined, this.$isRefresh$inlined, this.this$0);
        vipPointsHistoryViewModel$getRecordList$2$invokeSuspend$lambda$0$$inlined$runOnMain$1.L$0 = obj;
        return vipPointsHistoryViewModel$getRecordList$2$invokeSuspend$lambda$0$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VipPointsHistoryViewModel$getRecordList$2$invokeSuspend$lambda$0$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008b  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        VipPointsHistory vipPointsHistory;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        if (this.$resp$inlined.isResponceOk() && (vipPointsHistory = (VipPointsHistory) this.$resp$inlined.data) != null) {
            boolean z = this.$isRefresh$inlined;
            a aVar = this.this$0;
            if (z) {
                ArrayList<RecordDetail> list = vipPointsHistory.getList();
                mr6 mr6Var = aVar.f2274h;
                ObservableArrayList observableArrayList = aVar.g;
                if (list == null || list.isEmpty()) {
                    mr6Var.setValue(UIStatus.STATE_EMPTY_DATA);
                } else {
                    aVar.k++;
                    observableArrayList.setNewData(list);
                    if (list.size() % 15 != 0) {
                        observableArrayList.add(new o57(ji1.o(R.string.no_more_hint), 2));
                        aVar.j.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                    }
                    mr6Var.setValue(UIStatus.STATE_HIDE_LOADING);
                }
            } else {
                ArrayList<RecordDetail> list2 = vipPointsHistory.getList();
                ObservableArrayList observableArrayList2 = aVar.g;
                if (list2 == null || list2.isEmpty()) {
                    observableArrayList2.add(new o57(ji1.o(R.string.no_more_hint), 2));
                    aVar.j.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                } else {
                    aVar.k++;
                    observableArrayList2.addAll(list2);
                    if (list2.size() % 15 != 0) {
                        observableArrayList2.add(new o57(ji1.o(R.string.no_more_hint), 2));
                        aVar.j.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                    }
                }
                aVar.f2275i.setValue(UIStatus.STATE_LOAD_MORE_FINISH);
            }
        }
        return Unit.a;
    }
}
