package com.newleaf.app.android.victor.search;

import com.newleaf.app.android.victor.database.SearchHistoryRepository;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)I"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.search.SearchActivity$showDeleteDialog$1$1$1$historySize$1", f = "SearchActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class SearchActivity$showDeleteDialog$1$1$1$historySize$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Integer>, Object> {
    int label;

    public SearchActivity$showDeleteDialog$1$1$1$historySize$1(Continuation<? super SearchActivity$showDeleteDialog$1$1$1$historySize$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchActivity$showDeleteDialog$1$1$1$historySize$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Integer> continuation) {
        return ((SearchActivity$showDeleteDialog$1$1$1$historySize$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            kotlin.b.b(obj);
            return Boxing.boxInt(SearchHistoryRepository.INSTANCE.getInstance().getHistorySize());
        }
        j2b.h("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
