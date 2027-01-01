package com.newleaf.app.android.victor.search;

import com.newleaf.app.android.victor.database.SearchHistoryEntity;
import com.newleaf.app.android.victor.database.SearchHistoryRepository;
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
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "", "Lcom/newleaf/app/android/victor/database/SearchHistoryEntity;", "<anonymous>", "(Lws1;)Ljava/util/List;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.search.SearchViewModel$getSearchHistory$1$searchHistoryList$1", f = "SearchViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class SearchViewModel$getSearchHistory$1$searchHistoryList$1 extends SuspendLambda implements Function2<ws1, Continuation<? super List<? extends SearchHistoryEntity>>, Object> {
    int label;

    public SearchViewModel$getSearchHistory$1$searchHistoryList$1(Continuation<? super SearchViewModel$getSearchHistory$1$searchHistoryList$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchViewModel$getSearchHistory$1$searchHistoryList$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super List<? extends SearchHistoryEntity>> continuation) {
        return ((SearchViewModel$getSearchHistory$1$searchHistoryList$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            kotlin.b.b(obj);
            return SearchHistoryRepository.INSTANCE.getInstance().getHistoryList();
        }
        j2b.h("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
