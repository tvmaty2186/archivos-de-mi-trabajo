package com.newleaf.app.android.victor.library.viewmodel;

import com.newleaf.app.android.victor.database.CacheBookEntity;
import com.newleaf.app.android.victor.database.CacheBookRepository;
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "", "Lcom/newleaf/app/android/victor/database/CacheBookEntity;", "<anonymous>", "(Lws1;)Ljava/util/List;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$fillHistoryStartPlayPositionByItem$4$recordList$1", f = "NewMyListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class NewMyListViewModel$fillHistoryStartPlayPositionByItem$4$recordList$1 extends SuspendLambda implements Function2<ws1, Continuation<? super List<? extends CacheBookEntity>>, Object> {
    final /* synthetic */ String $bookId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMyListViewModel$fillHistoryStartPlayPositionByItem$4$recordList$1(String str, Continuation<? super NewMyListViewModel$fillHistoryStartPlayPositionByItem$4$recordList$1> continuation) {
        super(2, continuation);
        this.$bookId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewMyListViewModel$fillHistoryStartPlayPositionByItem$4$recordList$1(this.$bookId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super List<? extends CacheBookEntity>> continuation) {
        return ((NewMyListViewModel$fillHistoryStartPlayPositionByItem$4$recordList$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            kotlin.b.b(obj);
            return CacheBookRepository.INSTANCE.getInstance().queryByBookId(this.$bookId);
        }
        j2b.h("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
