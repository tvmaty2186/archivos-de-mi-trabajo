package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallReadHistoryBookInfo;
import defpackage.j2b;
import defpackage.jg8;
import defpackage.m55;
import defpackage.rv;
import defpackage.tg4;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$getWatchHistory$2$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverContentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverContentViewModel$getWatchHistory$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResp $ret$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverContentViewModel$getWatchHistory$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, c cVar, BaseResp baseResp) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$ret$inlined = baseResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverContentViewModel$getWatchHistory$2$invokeSuspend$$inlined$runOnMain$1 discoverContentViewModel$getWatchHistory$2$invokeSuspend$$inlined$runOnMain$1 = new DiscoverContentViewModel$getWatchHistory$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$ret$inlined);
        discoverContentViewModel$getWatchHistory$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverContentViewModel$getWatchHistory$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverContentViewModel$getWatchHistory$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        Object obj2;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        this.this$0.N = false;
        if (!this.$ret$inlined.isResponceOk()) {
            throw new Exception("getWatchHistory error");
        }
        ArrayList<HallBookBean> books = ((HallReadHistoryBookInfo) this.$ret$inlined.data).getBooks();
        ObservableArrayList observableArrayList = this.this$0.f2035i;
        int size = observableArrayList.size();
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj2 = null;
                break;
            }
            obj2 = observableArrayList.get(i2);
            i2++;
        } while (!(obj2 instanceof tg4));
        tg4 tg4Var = obj2 instanceof tg4 ? (tg4) obj2 : null;
        if (books == null || !(!books.isEmpty())) {
            if (tg4Var != null) {
                c cVar = this.this$0;
                cVar.O = tg4Var;
                cVar.I(tg4Var);
            }
            rv.S(this.this$0.B, "getWatchHistory  books is empty");
        } else if (tg4Var != null) {
            tg4Var.b.setBooks(books);
            int iIndexOf = this.this$0.f2035i.indexOf(tg4Var);
            if (iIndexOf != -1) {
                this.this$0.M.postValue(Boxing.boxInt(iIndexOf));
            }
            rv.S(this.this$0.B, "getWatchHistory  update history books");
        } else {
            tg4 tg4Var2 = this.this$0.O;
            if (tg4Var2 != null) {
                tg4Var2.b.setBooks(books);
                this.this$0.f2035i.add(jg8.d(tg4Var2.c, 0, this.this$0.f2035i.size()), tg4Var2);
                this.this$0.L.postValue(Boxing.boxBoolean(true));
                rv.S(this.this$0.B, "getWatchHistory  insert history books");
            }
        }
        return Unit.a;
    }
}
