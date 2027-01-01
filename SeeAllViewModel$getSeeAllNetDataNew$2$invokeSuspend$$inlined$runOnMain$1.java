package com.newleaf.app.android.victor.hall.seeall;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.StaggeredPageList;
import defpackage.j2b;
import defpackage.m55;
import defpackage.o57;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.seeall.SeeAllViewModel$getSeeAllNetDataNew$2$invokeSuspend$$inlined$runOnMain$1", f = "SeeAllViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class SeeAllViewModel$getSeeAllNetDataNew$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh$inlined;
    final /* synthetic */ BaseResp $ret$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeeAllViewModel$getSeeAllNetDataNew$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, a aVar, boolean z) {
        super(2, continuation);
        this.$ret$inlined = baseResp;
        this.this$0 = aVar;
        this.$isRefresh$inlined = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SeeAllViewModel$getSeeAllNetDataNew$2$invokeSuspend$$inlined$runOnMain$1 seeAllViewModel$getSeeAllNetDataNew$2$invokeSuspend$$inlined$runOnMain$1 = new SeeAllViewModel$getSeeAllNetDataNew$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$ret$inlined, this.this$0, this.$isRefresh$inlined);
        seeAllViewModel$getSeeAllNetDataNew$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return seeAllViewModel$getSeeAllNetDataNew$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SeeAllViewModel$getSeeAllNetDataNew$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<HallBookBean> lists;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        StaggeredPageList staggeredPageList = (StaggeredPageList) this.$ret$inlined.data;
        this.this$0.q = staggeredPageList != null ? staggeredPageList.getLastBookId() : null;
        this.this$0.p = staggeredPageList != null ? staggeredPageList.getShowSessionId() : null;
        this.this$0.r = staggeredPageList != null ? staggeredPageList.getBatchId() : 0;
        boolean z = this.$isRefresh$inlined;
        a aVar = this.this$0;
        if (z) {
            aVar.s = 1;
        } else {
            int i2 = aVar.s;
            aVar.s = i2 + 1;
            Boxing.boxInt(i2);
        }
        if (staggeredPageList != null && (lists = staggeredPageList.getLists()) != null && (!lists.isEmpty())) {
            boolean z2 = this.$isRefresh$inlined;
            a aVar2 = this.this$0;
            if (z2) {
                aVar2.f2065i.setNewData(staggeredPageList.getLists());
            } else {
                Boxing.boxBoolean(aVar2.f2065i.addAll(staggeredPageList.getLists()));
            }
            if (this.this$0.f2065i.isEmpty() && this.$isRefresh$inlined) {
                this.this$0.g.setValue(UIStatus.STATE_EMPTY_DATA);
            } else {
                this.this$0.g.setValue(UIStatus.STATE_HIDE_LOADING);
            }
        }
        if (staggeredPageList == null || staggeredPageList.isFinished() != 1) {
            this.this$0.f2064h.setValue(UIStatus.STATE_ENABLE_LOADMORE);
        } else {
            Object objV = CollectionsKt.V(this.this$0.f2065i);
            if (!this.this$0.f2065i.isEmpty() && !(objV instanceof o57)) {
                this.this$0.f2065i.add(new o57(null, 3));
            }
            this.this$0.f2064h.setValue(UIStatus.STATE_CLOSE_LOADMORE);
        }
        this.this$0.t = false;
        return Unit.a;
    }
}
