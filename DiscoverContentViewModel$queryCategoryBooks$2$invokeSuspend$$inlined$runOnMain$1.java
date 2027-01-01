package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.QueryBooksByTagResponse;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.gx8;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverContentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverContentViewModel$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverContentViewModel$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, c cVar, BaseResp baseResp) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$resp$inlined = baseResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverContentViewModel$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$1 discoverContentViewModel$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$1 = new DiscoverContentViewModel$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$resp$inlined);
        discoverContentViewModel$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverContentViewModel$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverContentViewModel$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ErrException {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        c cVar = this.this$0;
        int i2 = c.Z;
        cVar.w = false;
        if (!this.$resp$inlined.isResponceOk()) {
            gx8.f(4, "-5", "data is empty");
            return null;
        }
        c cVar2 = this.this$0;
        QueryBooksByTagResponse queryBooksByTagResponse = (QueryBooksByTagResponse) this.$resp$inlined.data;
        cVar2.K = queryBooksByTagResponse != null ? queryBooksByTagResponse.getLastBookId() : null;
        c cVar3 = this.this$0;
        QueryBooksByTagResponse queryBooksByTagResponse2 = (QueryBooksByTagResponse) this.$resp$inlined.data;
        cVar3.l = queryBooksByTagResponse2 != null ? queryBooksByTagResponse2.getShowSessionId() : null;
        c cVar4 = this.this$0;
        cVar4.y++;
        T t = this.$resp$inlined.data;
        t.getClass();
        ArrayList arrayListN = cVar4.n((QueryBooksByTagResponse) t, false, false);
        if (arrayListN == null || !(!arrayListN.isEmpty())) {
            this.this$0.F.setValue(Boxing.boxInt(5));
        } else {
            Boxing.boxBoolean(this.this$0.f2035i.addAll(arrayListN));
        }
        int iIsFinished = ((QueryBooksByTagResponse) this.$resp$inlined.data).isFinished();
        c cVar5 = this.this$0;
        if (iIsFinished == 1) {
            ObservableArrayList observableArrayList = cVar5.f2035i;
            com.newleaf.app.android.victor.hall.discover.viewmodel.c.l(CollectionsKt.W(observableArrayList), observableArrayList);
            this.this$0.r.setValue(Boxing.boxBoolean(false));
        } else {
            cVar5.r.setValue(Boxing.boxBoolean(true));
        }
        return Unit.a;
    }
}
