package com.crazymaple.reelshort.comic.bookdetails.viewmodel;

import com.crazymaple.reelshort.common.bean.BookDetailEntity;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import defpackage.dd0;
import defpackage.op0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends dd0 {
    public BookDetailEntity W;
    public String Y;
    public boolean a0;
    public final String U = "ComicBookDetailViewModel";
    public final ObservableArrayList V = new ObservableArrayList();
    public String X = "";
    public String Z = "cover";

    public static void E(a aVar) {
        if (aVar.a0) {
            return;
        }
        aVar.a0 = true;
        aVar.b.postValue(1);
        aVar.h("api/ms/comic/reading/detail", new op0(aVar, 10), new ComicBookDetailViewModel$getBookDetail$2(aVar, null));
    }

    @Override // defpackage.dd0
    public final String C() {
        String str = this.f808h;
        return str == null ? "" : str;
    }

    @Override // defpackage.dd0
    public final String D() {
        String str = this.Y;
        return str == null ? "" : str;
    }

    public final String F() {
        BookInfoEntity bookInfo;
        String t_book_id;
        BookDetailEntity bookDetailEntity = this.W;
        return (bookDetailEntity == null || (bookInfo = bookDetailEntity.getBookInfo()) == null || (t_book_id = bookInfo.getT_book_id()) == null) ? "" : t_book_id;
    }
}
