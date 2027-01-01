package com.newleaf.app.android.victor.interackPlayer.viewmodel;

import com.newleaf.app.android.victor.database.HistoryBookEntity;
import com.newleaf.app.android.victor.database.HistoryRepository;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import defpackage.j2b;
import defpackage.m55;
import defpackage.qy9;
import defpackage.ws1;
import defpackage.xxa;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$recordHistoricalProgress$1$1$1", f = "InteractViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class InteractViewModel$recordHistoricalProgress$1$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ InteractEntity $it;
    final /* synthetic */ InteractPlayletEntity $playEntity;
    final /* synthetic */ int $position;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractViewModel$recordHistoricalProgress$1$1$1(InteractEntity interactEntity, int i2, InteractPlayletEntity interactPlayletEntity, Continuation<? super InteractViewModel$recordHistoricalProgress$1$1$1> continuation) {
        super(2, continuation);
        this.$it = interactEntity;
        this.$position = i2;
        this.$playEntity = interactPlayletEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InteractViewModel$recordHistoricalProgress$1$1$1(this.$it, this.$position, this.$playEntity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((InteractViewModel$recordHistoricalProgress$1$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        HistoryRepository.Companion companion = HistoryRepository.INSTANCE;
        HistoryRepository companion2 = companion.getInstance();
        InteractEntity interactEntity = this.$it;
        int i2 = this.$position + 1;
        String book_title = this.$playEntity.getBook_title();
        String book_pic = this.$playEntity.getBook_pic();
        int chapter_count = this.$playEntity.getChapter_count();
        int iIs_collect = this.$playEntity.is_collect();
        interactEntity.getClass();
        book_title.getClass();
        book_pic.getClass();
        HistoryBookEntity historyBookEntity = new HistoryBookEntity();
        HistoryRepository companion3 = companion.getInstance();
        String book_id = interactEntity.getBook_id();
        Lazy lazy = qy9.a;
        if (book_id == null) {
            book_id = "";
        }
        historyBookEntity.setKey(companion3.getKey(book_id));
        historyBookEntity.setTBookId(interactEntity.getBook_id());
        historyBookEntity.setBookId(interactEntity.getBook_id());
        historyBookEntity.setBookType(2);
        historyBookEntity.setUserId(String.valueOf(xxa.a.z()));
        historyBookEntity.setBookTitle(book_title);
        historyBookEntity.setBookPic(book_pic);
        historyBookEntity.setReadProgress(i2);
        historyBookEntity.setLastRead(System.currentTimeMillis() / 1000);
        historyBookEntity.setChapterIndex(String.valueOf(interactEntity.getSerial_number()));
        historyBookEntity.setChapterCount(chapter_count);
        historyBookEntity.setIsCollect(iIs_collect == 1);
        companion2.record(historyBookEntity);
        return Unit.a;
    }
}
