package com.crazymaple.reelshort.comic.bookdetails.viewmodel;

import android.util.LruCache;
import com.crazymaple.reelshort.common.bean.BookCatalog;
import com.crazymaple.reelshort.common.bean.BookDetailEntity;
import com.crazymaple.reelshort.common.bean.BookDetailTotalChapterModel;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.d11;
import defpackage.dd1;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.ws1;
import defpackage.yz0;
import defpackage.ze1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.comic.bookdetails.viewmodel.ComicBookDetailViewModel$getBookDetail$2$invokeSuspend$$inlined$runOnMain$1", f = "ComicBookDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class ComicBookDetailViewModel$getBookDetail$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComicBookDetailViewModel$getBookDetail$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, a aVar, BaseResp baseResp) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$resp$inlined = baseResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ComicBookDetailViewModel$getBookDetail$2$invokeSuspend$$inlined$runOnMain$1 comicBookDetailViewModel$getBookDetail$2$invokeSuspend$$inlined$runOnMain$1 = new ComicBookDetailViewModel$getBookDetail$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$resp$inlined);
        comicBookDetailViewModel$getBookDetail$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return comicBookDetailViewModel$getBookDetail$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ComicBookDetailViewModel$getBookDetail$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BookInfoEntity bookInfo;
        List<TagBean> tag_list;
        List<BookCatalog> chapterList;
        BookInfoEntity bookInfo2;
        List chapterList2;
        BookInfoEntity bookInfo3;
        BookInfoEntity bookInfo4;
        BookInfoEntity bookInfo5;
        m55.getCOROUTINE_SUSPENDED();
        ArrayList arrayList = null;
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        a aVar = this.this$0;
        int chapter_count = 0;
        aVar.a0 = false;
        aVar.b.postValue(Boxing.boxInt(-1));
        BookDetailEntity bookDetailEntity = (BookDetailEntity) this.$resp$inlined.data;
        if (bookDetailEntity == null || (bookInfo5 = bookDetailEntity.getBookInfo()) == null || bookInfo5.getStatus() != 2) {
            ArrayList arrayList2 = new ArrayList();
            a aVar2 = this.this$0;
            BookDetailEntity bookDetailEntity2 = (BookDetailEntity) this.$resp$inlined.data;
            aVar2.W = bookDetailEntity2;
            if (((bookDetailEntity2 == null || (bookInfo4 = bookDetailEntity2.getBookInfo()) == null) ? 0 : bookInfo4.getMenuVersion()) != 0) {
                LruCache lruCache = d11.a;
                com.crazymaple.reelshort.common.catalogmanager.a aVarD = d11.d(this.this$0.g);
                BookDetailEntity bookDetailEntity3 = this.this$0.W;
                int menuVersion = (bookDetailEntity3 == null || (bookInfo3 = bookDetailEntity3.getBookInfo()) == null) ? 0 : bookInfo3.getMenuVersion();
                try {
                    BookInfoEntity bookInfoEntity = (BookInfoEntity) aVarD.b;
                    if (bookInfoEntity != null && bookInfoEntity.getMenuVersion() != menuVersion) {
                        aVarD.d.clear();
                    }
                } catch (Exception e) {
                    yz0.n(e, "ComicCatalogManagerImpl  checkVersionAndChange error ", aVarD.c);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            BookDetailEntity bookDetailEntity4 = this.this$0.W;
            if (bookDetailEntity4 != null && (chapterList = bookDetailEntity4.getChapterList()) != null && (!chapterList.isEmpty())) {
                BookDetailEntity bookDetailEntity5 = this.this$0.W;
                arrayList3.addAll((bookDetailEntity5 == null || (chapterList2 = bookDetailEntity5.getChapterList()) == null) ? EmptyList.INSTANCE : chapterList2);
                BookDetailEntity bookDetailEntity6 = this.this$0.W;
                if (bookDetailEntity6 != null && (bookInfo2 = bookDetailEntity6.getBookInfo()) != null) {
                    chapter_count = bookInfo2.getChapter_count();
                }
                if (chapter_count > 5) {
                    arrayList3.add(new BookDetailTotalChapterModel(chapter_count));
                }
            }
            BookDetailEntity bookDetailEntity7 = this.this$0.W;
            BookInfoEntity bookInfo6 = bookDetailEntity7 != null ? bookDetailEntity7.getBookInfo() : null;
            bookInfo6.getClass();
            BookDetailEntity bookDetailEntity8 = this.this$0.W;
            arrayList2.add(new ze1(bookInfo6, arrayList3, bookDetailEntity8 != null ? bookDetailEntity8.getAuthorsInfo() : null));
            BookDetailEntity bookDetailEntity9 = (BookDetailEntity) this.$resp$inlined.data;
            if (bookDetailEntity9 != null && (bookInfo = bookDetailEntity9.getBookInfo()) != null && (tag_list = bookInfo.getTag_list()) != null) {
                List<TagBean> list = tag_list;
                arrayList = new ArrayList(dd1.o(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    String tagId = ((TagBean) it.next()).getTagId();
                    if (tagId == null) {
                        tagId = "";
                    }
                    arrayList.add(tagId);
                }
            }
            ArrayList arrayList4 = arrayList;
            c cVar = lt8.a;
            a aVar3 = this.this$0;
            String str = aVar3.g;
            String str2 = aVar3.f808h;
            String str3 = str2 == null ? "" : str2;
            Integer numBoxInt = Boxing.boxInt(aVar3.f809i);
            a aVar4 = this.this$0;
            c.N(cVar, str, str3, numBoxInt, aVar4.X, aVar4.Z, arrayList4);
            this.this$0.V.setNewData(arrayList2);
        } else {
            this.this$0.j().postValue(Boxing.boxInt(2));
        }
        return Unit.a;
    }
}
