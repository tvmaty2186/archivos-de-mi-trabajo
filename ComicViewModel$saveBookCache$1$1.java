package com.crazymaple.reelshort.comic.read.activity;

import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.newleaf.app.android.victor.database.ComicBookRepository;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.comic.read.activity.ComicViewModel$saveBookCache$1$1", f = "ComicViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ComicViewModel$saveBookCache$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BookChapterEntity $chapterEntity;
    final /* synthetic */ int $index;
    final /* synthetic */ int $offset;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComicViewModel$saveBookCache$1$1(BookChapterEntity bookChapterEntity, c cVar, int i2, int i3, Continuation<? super ComicViewModel$saveBookCache$1$1> continuation) {
        super(2, continuation);
        this.$chapterEntity = bookChapterEntity;
        this.this$0 = cVar;
        this.$index = i2;
        this.$offset = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComicViewModel$saveBookCache$1$1(this.$chapterEntity, this.this$0, this.$index, this.$offset, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ComicViewModel$saveBookCache$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (this.$chapterEntity.getStatus() == 2 || this.$chapterEntity.getStatus() == 3) {
            ComicBookRepository.INSTANCE.deleteByBookId(this.$chapterEntity.getBook_id());
            return Unit.a;
        }
        if (!this.$chapterEntity.isReadEnable()) {
            return Unit.a;
        }
        c cVar = this.this$0;
        cVar.F = this.$chapterEntity;
        cVar.G = cVar.U();
        ComicBookRepository comicBookRepository = ComicBookRepository.INSTANCE;
        String book_id = this.$chapterEntity.getBook_id();
        String book_title = this.$chapterEntity.getBook_title();
        String str = book_title == null ? "" : book_title;
        String chapter_id = this.$chapterEntity.getChapter_id();
        String volume_id = this.$chapterEntity.getVolume_id();
        String str2 = volume_id == null ? "" : volume_id;
        String book_pic = this.$chapterEntity.getBook_pic();
        comicBookRepository.saveBook(book_id, str, book_pic == null ? "" : book_pic, str2, chapter_id, this.$index, this.$offset, this.$chapterEntity.toGzipData());
        return Unit.a;
    }
}
