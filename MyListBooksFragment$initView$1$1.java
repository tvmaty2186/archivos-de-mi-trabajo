package com.newleaf.app.android.victor.library.fragment;

import android.content.Context;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.discover.dialog.b;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.at6;
import defpackage.ji1;
import defpackage.lt8;
import defpackage.qr5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class MyListBooksFragment$initView$1$1 extends FunctionReferenceImpl implements Function2<LibraryBookBean, Integer, Unit> {
    public MyListBooksFragment$initView$1$1(Object obj) {
        super(2, obj, MyListBooksFragment.class, "openBook", "openBook(Lcom/newleaf/app/android/victor/library/bean/LibraryBookBean;I)V", 0);
    }

    public final void invoke(LibraryBookBean libraryBookBean, int i2) {
        libraryBookBean.getClass();
        MyListBooksFragment myListBooksFragment = (MyListBooksFragment) this.receiver;
        myListBooksFragment.getClass();
        if (StringsKt.V(libraryBookBean.getBook_id()) || i2 == -1 || ji1.t()) {
            return;
        }
        int i3 = myListBooksFragment.v().equals("300") ? 20010 : 20011;
        String strJ = ji1.j(1, i3, i2 + 1);
        c cVar = lt8.a;
        String book_id = libraryBookBean.getBook_id();
        String t_book_id = libraryBookBean.getT_book_id();
        boolean z = libraryBookBean.getBook_type() == 2;
        BookMarkInfo book_mark = libraryBookBean.getBook_mark();
        c.j(cVar, "library_main", book_id, null, null, i3, 0, t_book_id, null, strJ, z, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, libraryBookBean.getReport(), null, null, 0, 0, null, 127148);
        if (libraryBookBean.is_preview() != 1) {
            Context context = myListBooksFragment.getContext();
            if (context != null) {
                com.newleaf.app.android.victor.common.a.f(context, libraryBookBean.getBook_id(), libraryBookBean.getBook_type(), null, null, "library_main", false, i3, strJ, libraryBookBean.getStart_play(), null, null, libraryBookBean.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536852828);
                return;
            }
            return;
        }
        Context contextRequireContext = myListBooksFragment.requireContext();
        contextRequireContext.getClass();
        w childFragmentManager = myListBooksFragment.getChildFragmentManager();
        childFragmentManager.getClass();
        qr5 lifecycle = myListBooksFragment.getLifecycle();
        lifecycle.getClass();
        b.a(contextRequireContext, childFragmentManager, lifecycle, "library_main", libraryBookBean.getBook_id(), i3, strJ, libraryBookBean.getReport(), null, new at6(myListBooksFragment, 2), 256);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((LibraryBookBean) obj, ((Number) obj2).intValue());
        return Unit.a;
    }
}
