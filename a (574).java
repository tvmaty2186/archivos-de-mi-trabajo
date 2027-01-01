package com.crazymaple.reelshort.novel.bookdetails.viewmodel;

import com.crazymaple.reelshort.common.bean.BookCatalog;
import com.crazymaple.reelshort.common.bean.BookDetailEntity;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import defpackage.ks6;
import defpackage.sf0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends sf0 {
    public BookDetailEntity W;
    public boolean Z;
    public final String U = "NovelBookDetailViewModel";
    public final ObservableArrayList V = new ObservableArrayList();
    public String X = "";
    public String Y = "cover";

    @Override // defpackage.sf0
    public final String C() {
        return F();
    }

    public final void D(boolean z) {
        if (this.Z) {
            return;
        }
        this.Z = true;
        if (z) {
            this.b.postValue(1);
        }
        h("api/ms/novel/reading/detail", new ks6(this, 13), new NovelBookDetailViewModel$getBookDetail$2(this, null));
    }

    public final BookCatalog E() {
        List<BookCatalog> chapterList;
        BookDetailEntity bookDetailEntity = this.W;
        Object obj = null;
        if (bookDetailEntity == null || (chapterList = bookDetailEntity.getChapterList()) == null) {
            return null;
        }
        for (Object obj2 : chapterList) {
            String chapterId = ((BookCatalog) obj2).getChapterId();
            String str = this.f808h;
            if (str == null) {
                str = "";
            }
            if (Intrinsics.b(chapterId, str)) {
                obj = obj2;
                break;
            }
        }
        return (BookCatalog) obj;
    }

    public final String F() {
        BookInfoEntity bookInfo;
        String t_book_id;
        BookDetailEntity bookDetailEntity = this.W;
        return (bookDetailEntity == null || (bookInfo = bookDetailEntity.getBookInfo()) == null || (t_book_id = bookInfo.getT_book_id()) == null) ? "" : t_book_id;
    }
}
