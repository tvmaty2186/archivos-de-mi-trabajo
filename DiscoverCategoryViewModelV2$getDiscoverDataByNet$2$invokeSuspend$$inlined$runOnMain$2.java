package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xo2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverCategoryViewModelV2$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$2", f = "DiscoverCategoryViewModelV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverCategoryViewModelV2$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $enableLoadMore$inlined;
    final /* synthetic */ List $newList$inlined;
    final /* synthetic */ HallBookShelf $shelfInfo$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverCategoryViewModelV2$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$2(Continuation continuation, b bVar, HallBookShelf hallBookShelf, boolean z, List list) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$shelfInfo$inlined = hallBookShelf;
        this.$enableLoadMore$inlined = z;
        this.$newList$inlined = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverCategoryViewModelV2$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$2 discoverCategoryViewModelV2$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$2 = new DiscoverCategoryViewModelV2$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$2(continuation, this.this$0, this.$shelfInfo$inlined, this.$enableLoadMore$inlined, this.$newList$inlined);
        discoverCategoryViewModelV2$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$2.L$0 = obj;
        return discoverCategoryViewModelV2$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverCategoryViewModelV2$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ws1 ws1Var = (ws1) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        ki1.C(ws1Var, null, null, new DiscoverCategoryViewModelV2$getDiscoverDataByNet$2$2$1(this.this$0, null), 3);
        this.this$0.b.setValue(Boxing.boxInt(2));
        this.this$0.L = this.$shelfInfo$inlined.getLastBookId();
        this.this$0.v = this.$shelfInfo$inlined.getUi_style();
        b bVar = this.this$0;
        bVar.B.setValue(Boxing.boxInt(bVar.v));
        b bVar2 = this.this$0;
        boolean z = this.$enableLoadMore$inlined;
        bVar2.P = z;
        bVar2.r.setValue(Boxing.boxBoolean(z));
        this.this$0.f2035i.setNewData(this.$newList$inlined);
        this.this$0.C.setValue(Boxing.boxBoolean(true));
        b bVar3 = this.this$0;
        bVar3.I = false;
        xo2 xo2VarY = bVar3.y();
        List list = this.$newList$inlined;
        ArrayList<HallBookBean> books = this.$shelfInfo$inlined.getBooks();
        bVar3.I(xo2VarY, list, books != null ? books.size() : 0);
        return Unit.a;
    }
}
