package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallTodayUpdateInfo;
import defpackage.j2b;
import defpackage.jg8;
import defpackage.kg4;
import defpackage.m55;
import defpackage.ws1;
import java.util.ArrayList;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$getTodayUpdateBookshelf$2$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverContentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverContentViewModel$getTodayUpdateBookshelf$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ kg4 $displayedModel$inlined;
    final /* synthetic */ BaseResp $ret$inlined;
    final /* synthetic */ kg4 $shelfModel$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverContentViewModel$getTodayUpdateBookshelf$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, c cVar, BaseResp baseResp, kg4 kg4Var, kg4 kg4Var2) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$ret$inlined = baseResp;
        this.$displayedModel$inlined = kg4Var;
        this.$shelfModel$inlined = kg4Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverContentViewModel$getTodayUpdateBookshelf$2$invokeSuspend$$inlined$runOnMain$1 discoverContentViewModel$getTodayUpdateBookshelf$2$invokeSuspend$$inlined$runOnMain$1 = new DiscoverContentViewModel$getTodayUpdateBookshelf$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$ret$inlined, this.$displayedModel$inlined, this.$shelfModel$inlined);
        discoverContentViewModel$getTodayUpdateBookshelf$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverContentViewModel$getTodayUpdateBookshelf$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverContentViewModel$getTodayUpdateBookshelf$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        this.this$0.P = false;
        if (!this.$ret$inlined.isResponceOk()) {
            throw new Exception("getTodayUpdateBookshelf error");
        }
        ArrayList<HallBookBean> books = ((HallTodayUpdateInfo) this.$ret$inlined.data).getBooks();
        if (books == null || !(!books.isEmpty())) {
            kg4 kg4Var = this.$displayedModel$inlined;
            if (kg4Var != null) {
                c cVar = this.this$0;
                cVar.Q = kg4Var;
                if (cVar.f2035i.remove(kg4Var)) {
                    this.this$0.L.postValue(Boxing.boxBoolean(true));
                }
            }
        } else {
            kg4 kg4Var2 = this.$displayedModel$inlined;
            if (kg4Var2 != null) {
                kg4Var2.b.setBooks(books);
                int iIndexOf = this.this$0.f2035i.indexOf(this.$displayedModel$inlined);
                if (iIndexOf != -1) {
                    this.this$0.M.postValue(Boxing.boxInt(iIndexOf));
                }
            } else {
                this.$shelfModel$inlined.b.setBooks(books);
                this.this$0.f2035i.add(jg8.d(this.$shelfModel$inlined.c, 0, this.this$0.f2035i.size()), this.$shelfModel$inlined);
                this.this$0.L.postValue(Boxing.boxBoolean(true));
            }
        }
        return Unit.a;
    }
}
