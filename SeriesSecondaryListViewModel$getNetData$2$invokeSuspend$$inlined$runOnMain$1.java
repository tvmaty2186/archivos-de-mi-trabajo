package com.newleaf.app.android.victor.hall.serieslist;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.QueryBooksByTagResponse;
import defpackage.j2b;
import defpackage.m55;
import defpackage.mr6;
import defpackage.o57;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1", f = "SeriesSecondaryListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class SeriesSecondaryListViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh$inlined;
    final /* synthetic */ int $page$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesSecondaryListViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, b bVar, boolean z, int i2, BaseResp baseResp) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$isRefresh$inlined = z;
        this.$page$inlined = i2;
        this.$resp$inlined = baseResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SeriesSecondaryListViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 seriesSecondaryListViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 = new SeriesSecondaryListViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$isRefresh$inlined, this.$page$inlined, this.$resp$inlined);
        seriesSecondaryListViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return seriesSecondaryListViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SeriesSecondaryListViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        b bVar = this.this$0;
        boolean z = this.$isRefresh$inlined;
        int i2 = this.$page$inlined;
        T t = this.$resp$inlined.data;
        t.getClass();
        QueryBooksByTagResponse queryBooksByTagResponse = (QueryBooksByTagResponse) t;
        mr6 mr6Var = bVar.f2076i;
        ObservableArrayList observableArrayList = bVar.g;
        String showSessionId = queryBooksByTagResponse.getShowSessionId();
        if (showSessionId == null || showSessionId.length() == 0) {
            showSessionId = null;
        }
        if (showSessionId != null) {
            bVar.n = showSessionId;
        }
        String lastBookId = queryBooksByTagResponse.getLastBookId();
        if (lastBookId == null) {
            lastBookId = "";
        }
        bVar.o = lastBookId;
        List<HallBookBean> books = queryBooksByTagResponse.getBooks();
        if (books == null) {
            books = EmptyList.INSTANCE;
        }
        if (z) {
            bVar.m = 1;
            observableArrayList.setNewData(books);
        } else {
            bVar.m = i2;
            observableArrayList.addAll(books);
        }
        bVar.f2075h.setValue((observableArrayList.isEmpty() && z) ? UIStatus.STATE_EMPTY_DATA : UIStatus.STATE_HIDE_LOADING);
        if (queryBooksByTagResponse.isFinished() == 1) {
            if (!observableArrayList.isEmpty() && !(CollectionsKt.W(observableArrayList) instanceof o57)) {
                observableArrayList.add(new o57(null, 3));
            }
            bVar.j = false;
            mr6Var.setValue(UIStatus.STATE_CLOSE_LOADMORE);
        } else {
            bVar.j = true;
            mr6Var.setValue(UIStatus.STATE_ENABLE_LOADMORE);
        }
        this.this$0.p = false;
        return Unit.a;
    }
}
