package com.newleaf.app.android.victor.hall.category;

import com.newleaf.app.android.victor.base.UIStatus;
import defpackage.j2b;
import defpackage.lf4;
import defpackage.m21;
import defpackage.m55;
import defpackage.o57;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.category.CategoryViewModel$refreshData$requestBlock$1$invokeSuspend$$inlined$runOnMain$1", f = "CategoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class CategoryViewModel$refreshData$requestBlock$1$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ m21 $pageData$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryViewModel$refreshData$requestBlock$1$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, m21 m21Var, b bVar) {
        super(2, continuation);
        this.$pageData$inlined = m21Var;
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CategoryViewModel$refreshData$requestBlock$1$invokeSuspend$$inlined$runOnMain$1 categoryViewModel$refreshData$requestBlock$1$invokeSuspend$$inlined$runOnMain$1 = new CategoryViewModel$refreshData$requestBlock$1$invokeSuspend$$inlined$runOnMain$1(continuation, this.$pageData$inlined, this.this$0);
        categoryViewModel$refreshData$requestBlock$1$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return categoryViewModel$refreshData$requestBlock$1$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CategoryViewModel$refreshData$requestBlock$1$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        Object objW = CollectionsKt.W(this.$pageData$inlined.c);
        if ((objW instanceof o57) || (objW instanceof lf4)) {
            this.this$0.f1999h.setValue(UIStatus.STATE_CLOSE_LOADMORE);
        } else {
            this.this$0.f1999h.setValue(UIStatus.STATE_ENABLE_LOADMORE);
        }
        this.this$0.q.clear();
        this.this$0.q.addAll(this.$pageData$inlined.c);
        return Unit.a;
    }
}
