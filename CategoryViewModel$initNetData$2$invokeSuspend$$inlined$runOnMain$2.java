package com.newleaf.app.android.victor.hall.category;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.bean.QueryBooksByTagResponse;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.category.CategoryViewModel$initNetData$2$invokeSuspend$$inlined$runOnMain$2", f = "CategoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class CategoryViewModel$initNetData$2$invokeSuspend$$inlined$runOnMain$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ List $groupList$inlined;
    final /* synthetic */ List $items$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryViewModel$initNetData$2$invokeSuspend$$inlined$runOnMain$2(Continuation continuation, b bVar, List list, List list2, BaseResp baseResp) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$groupList$inlined = list;
        this.$items$inlined = list2;
        this.$resp$inlined = baseResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CategoryViewModel$initNetData$2$invokeSuspend$$inlined$runOnMain$2 categoryViewModel$initNetData$2$invokeSuspend$$inlined$runOnMain$2 = new CategoryViewModel$initNetData$2$invokeSuspend$$inlined$runOnMain$2(continuation, this.this$0, this.$groupList$inlined, this.$items$inlined, this.$resp$inlined);
        categoryViewModel$initNetData$2$invokeSuspend$$inlined$runOnMain$2.L$0 = obj;
        return categoryViewModel$initNetData$2$invokeSuspend$$inlined$runOnMain$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CategoryViewModel$initNetData$2$invokeSuspend$$inlined$runOnMain$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        this.this$0.k.setValue(this.$groupList$inlined);
        this.this$0.g.setValue(UIStatus.STATE_HIDE_LOADING);
        this.this$0.q.clear();
        this.this$0.q.addAll(this.$items$inlined);
        int iIsFinished = ((QueryBooksByTagResponse) this.$resp$inlined.data).isFinished();
        b bVar = this.this$0;
        if (iIsFinished == 1) {
            bVar.f1999h.setValue(UIStatus.STATE_CLOSE_LOADMORE);
        } else {
            bVar.f1999h.setValue(UIStatus.STATE_ENABLE_LOADMORE);
        }
        return Unit.a;
    }
}
