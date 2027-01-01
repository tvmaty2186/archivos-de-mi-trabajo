package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.q;
import com.cms.ad.sdk.strategy.CoroutineResult;
import com.cms.ad.sdk.strategy.admob.GoogleMobileAdsInitializer;
import com.crazymaple.reelshort.novel.read.activity.c;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.HistoryVotedItem;
import com.newleaf.app.android.victor.common.vote.v2.VoteHistoryFragment;
import com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.seeall.SeeAllActivity;
import com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListFragment;
import com.newleaf.app.android.victor.hall.serieslist.b;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.HistoryNewFragment;
import com.newleaf.app.android.victor.library.fragment.MyListFragment;
import com.newleaf.app.android.victor.library.fragment.NewHistoryViewAllFragment;
import com.newleaf.app.android.victor.library.viewmodel.a;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.player.view.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class lh1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lh1(VictorRoomDao_Impl victorRoomDao_Impl, String str, int i2) {
        this.a = 16;
        this.c = victorRoomDao_Impl;
        this.d = str;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ArrayList arrayList;
        BookMarkInfo book_mark;
        switch (this.a) {
            case 0:
                int i2 = this.b;
                HallBookBean hallBookBean = (HallBookBean) this.c;
                nh1 nh1Var = (nh1) this.d;
                pd8 pd8Var = (pd8) obj;
                pd8Var.a = js1.f(pd8Var, i2, 1);
                pd8Var.b = hallBookBean.getBook_id();
                BookMarkInfo book_mark2 = hallBookBean.getBook_mark();
                pd8Var.c = book_mark2 != null ? Integer.valueOf(book_mark2.getType()) : 0;
                pd8Var.k = nh1Var.a == 109 ? 4 : -1;
                int i3 = nh1Var.e;
                if (i3 == 0) {
                    i3 = 20004;
                }
                pd8Var.d = Integer.valueOf(i3);
                pd8Var.l = hallBookBean.getReport();
                return Unit.a;
            case 1:
                return GoogleMobileAdsInitializer.startInitialization$lambda$4((zi1) this.c, this.b, (Context) this.d, (CoroutineResult) obj);
            case 2:
                int i4 = this.b;
                LibraryBookBean libraryBookBean = (LibraryBookBean) this.c;
                HistoryNewFragment historyNewFragment = (HistoryNewFragment) this.d;
                pd8 pd8Var2 = (pd8) obj;
                pd8Var2.a = js1.f(pd8Var2, i4, 1);
                pd8Var2.b = libraryBookBean.getBook_id();
                pd8Var2.d = Integer.valueOf(((a) historyNewFragment.l()).s);
                BookMarkInfo book_mark3 = libraryBookBean.getBook_mark();
                pd8Var2.c = book_mark3 != null ? Integer.valueOf(book_mark3.getType()) : 0;
                pd8Var2.l = libraryBookBean.getReport();
                return Unit.a;
            case 3:
                int i5 = this.b;
                LibraryBookBean libraryBookBean2 = (LibraryBookBean) this.c;
                MyListFragment myListFragment = (MyListFragment) this.d;
                pd8 pd8Var3 = (pd8) obj;
                pd8Var3.a = js1.f(pd8Var3, i5, 1);
                pd8Var3.b = libraryBookBean2.getBook_id();
                pd8Var3.d = Integer.valueOf(myListFragment.j);
                BookMarkInfo book_mark4 = libraryBookBean2.getBook_mark();
                pd8Var3.c = book_mark4 != null ? Integer.valueOf(book_mark4.getType()) : 0;
                pd8Var3.l = libraryBookBean2.getReport();
                return Unit.a;
            case 4:
                int i6 = this.b;
                LibraryBookBean libraryBookBean3 = (LibraryBookBean) this.c;
                wt6 wt6Var = (wt6) this.d;
                pd8 pd8Var4 = (pd8) obj;
                pd8Var4.a = js1.f(pd8Var4, i6, 1);
                pd8Var4.b = libraryBookBean3.getBook_id();
                pd8Var4.d = Integer.valueOf(wt6Var.c);
                BookMarkInfo book_mark5 = libraryBookBean3.getBook_mark();
                pd8Var4.c = book_mark5 != null ? Integer.valueOf(book_mark5.getType()) : 0;
                pd8Var4.l = libraryBookBean3.getReport();
                return Unit.a;
            case 5:
                int i7 = this.b;
                LibraryBookBean libraryBookBean4 = (LibraryBookBean) this.c;
                au6 au6Var = (au6) this.d;
                pd8 pd8Var5 = (pd8) obj;
                pd8Var5.getClass();
                pd8Var5.a = Integer.valueOf(i7);
                pd8Var5.b = libraryBookBean4.getBook_id();
                pd8Var5.d = Integer.valueOf(au6Var.c);
                BookMarkInfo book_mark6 = libraryBookBean4.getBook_mark();
                pd8Var5.c = book_mark6 != null ? Integer.valueOf(book_mark6.getType()) : 0;
                pd8Var5.l = libraryBookBean4.getReport();
                pd8Var5.m = xxa.a.m0() ? y02.i(libraryBookBean4.getScore(), "1:") : y02.i(libraryBookBean4.getRead_count(), "2:");
                return Unit.a;
            case 6:
                int i8 = this.b;
                LibraryBookBean libraryBookBean5 = (LibraryBookBean) this.c;
                NewHistoryViewAllFragment newHistoryViewAllFragment = (NewHistoryViewAllFragment) this.d;
                pd8 pd8Var6 = (pd8) obj;
                pd8Var6.a = js1.f(pd8Var6, i8, 1);
                pd8Var6.b = libraryBookBean5.getBook_id();
                pd8Var6.d = Integer.valueOf(((a) newHistoryViewAllFragment.l()).s);
                BookMarkInfo book_mark7 = libraryBookBean5.getBook_mark();
                pd8Var6.c = book_mark7 != null ? Integer.valueOf(book_mark7.getType()) : 0;
                pd8Var6.l = libraryBookBean5.getReport();
                return Unit.a;
            case 7:
                int i9 = this.b;
                LibraryBookBean libraryBookBean6 = (LibraryBookBean) this.c;
                m37 m37Var = (m37) this.d;
                pd8 pd8Var7 = (pd8) obj;
                pd8Var7.a = js1.f(pd8Var7, i9, 1);
                pd8Var7.b = libraryBookBean6.getBook_id();
                pd8Var7.d = Integer.valueOf(m37Var.c);
                BookMarkInfo book_mark8 = libraryBookBean6.getBook_mark();
                pd8Var7.c = book_mark8 != null ? Integer.valueOf(book_mark8.getType()) : 0;
                pd8Var7.l = libraryBookBean6.getReport();
                return Unit.a;
            case 8:
                int i10 = this.b;
                c cVar = (c) this.c;
                String str = (String) this.d;
                ((ErrException) obj).getClass();
                if (i10 == cVar.m0 && Intrinsics.b(str, xxa.a.A())) {
                    cVar.b.setValue(11);
                }
                return Unit.a;
            case 9:
                h hVar = (h) this.c;
                int i11 = this.b;
                String str2 = (String) this.d;
                mr6 mr6Var = h.h2;
                ((ErrException) obj).getClass();
                if (!hVar.a0(i11, "loadData_error", str2)) {
                    h.h0(hVar, str2, true, false, i11, 4);
                }
                return Unit.a;
            case 10:
                int i12 = this.b;
                HallBookBean hallBookBean2 = (HallBookBean) this.c;
                w08 w08Var = (w08) this.d;
                pd8 pd8Var8 = (pd8) obj;
                pd8Var8.a = js1.f(pd8Var8, i12, 1);
                pd8Var8.b = hallBookBean2.getBook_id();
                BookMarkInfo book_mark9 = hallBookBean2.getBook_mark();
                pd8Var8.c = book_mark9 != null ? Integer.valueOf(book_mark9.getType()) : 0;
                com.newleaf.app.android.victor.hall.foryou.viewmodel.h hVar2 = w08Var.b;
                pd8Var8.d = Integer.valueOf(hVar2.k);
                pd8Var8.e = 1;
                pd8Var8.f = Integer.valueOf(hVar2.s);
                pd8Var8.k = Integer.valueOf(hVar2.l);
                pd8Var8.m = xxa.a.m0() ? y02.i(hallBookBean2.getScore(), "1:") : y02.i(hallBookBean2.getRead_count(), "2:");
                pd8Var8.l = hallBookBean2.getReport();
                List<TagBean> tag_list = hallBookBean2.getTag_list();
                if (tag_list != null) {
                    List<TagBean> list = tag_list;
                    ArrayList arrayList2 = new ArrayList(dd1.o(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        String tagId = ((TagBean) it.next()).getTagId();
                        if (tagId == null) {
                            tagId = "";
                        }
                        arrayList2.add(tagId);
                    }
                    arrayList = new ArrayList(arrayList2);
                } else {
                    arrayList = new ArrayList();
                }
                pd8Var8.q = arrayList;
                return Unit.a;
            case 11:
                int i13 = this.b;
                BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) this.c;
                z08 z08Var = (z08) this.d;
                pd8 pd8Var9 = (pd8) obj;
                pd8Var9.getClass();
                pd8Var9.a = i13 >= 0 ? Integer.valueOf(i13 + 1) : -1;
                pd8Var9.b = te6.B0(bookDetailSeriesItem);
                pd8Var9.c = 0;
                pd8Var9.d = 50008;
                pd8Var9.e = -1;
                Function0 function0 = z08Var.d;
                pd8Var9.f = function0 != null ? Integer.valueOf(((Number) function0.invoke()).intValue()) : 0;
                pd8Var9.l = te6.C0(bookDetailSeriesItem);
                return Unit.a;
            case 12:
                int i14 = this.b;
                HallBookBean hallBookBean3 = (HallBookBean) this.c;
                so8 so8Var = (so8) this.d;
                pd8 pd8Var10 = (pd8) obj;
                pd8Var10.a = js1.f(pd8Var10, i14, 1);
                pd8Var10.b = hallBookBean3.getBook_id();
                BookMarkInfo book_mark10 = hallBookBean3.getBook_mark();
                pd8Var10.c = book_mark10 != null ? Integer.valueOf(book_mark10.getType()) : 0;
                pd8Var10.k = so8Var.a == 109 ? 4 : -1;
                int i15 = so8Var.d;
                if (i15 == 0) {
                    i15 = 20003;
                }
                pd8Var10.d = Integer.valueOf(i15);
                pd8Var10.l = hallBookBean3.getReport();
                return Unit.a;
            case 13:
                BookDetailSeriesItem bookDetailSeriesItem2 = (BookDetailSeriesItem) this.c;
                int i16 = this.b;
                QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) this.d;
                pd8 pd8Var11 = (pd8) obj;
                int iValueOf = 0;
                pd8Var11.getClass();
                String strB0 = te6.B0(bookDetailSeriesItem2);
                pd8Var11.b = strB0 != null ? strB0 : "";
                pd8Var11.a = Integer.valueOf(i16 + 1);
                pd8Var11.d = 12004;
                q bindingAdapter = holder.getBindingAdapter();
                z79 z79Var = bindingAdapter instanceof z79 ? (z79) bindingAdapter : null;
                pd8Var11.e = z79Var != null ? Integer.valueOf(z79Var.f4705i) : 0;
                HallBookBean book_info = bookDetailSeriesItem2.getBook_info();
                if (book_info != null && (book_mark = book_info.getBook_mark()) != null) {
                    iValueOf = Integer.valueOf(book_mark.getType());
                }
                pd8Var11.c = iValueOf;
                HallBookBean book_info2 = bookDetailSeriesItem2.getBook_info();
                pd8Var11.l = book_info2 != null ? book_info2.getReport() : null;
                HallBookBean book_info3 = bookDetailSeriesItem2.getBook_info();
                long read_count = book_info3 != null ? book_info3.getRead_count() : 0L;
                HallBookBean book_info4 = bookDetailSeriesItem2.getBook_info();
                pd8Var11.m = xxa.a.m0() ? y02.i(book_info4 != null ? book_info4.getScore() : 0L, "1:") : y02.i(read_count, "2:");
                return Unit.a;
            case 14:
                int i17 = this.b;
                HallBookBean hallBookBean4 = (HallBookBean) this.c;
                SeeAllActivity seeAllActivity = (SeeAllActivity) this.d;
                pd8 pd8Var12 = (pd8) obj;
                int i18 = SeeAllActivity.M;
                pd8Var12.a = js1.f(pd8Var12, i17, 1);
                pd8Var12.b = hallBookBean4.getBook_id();
                BookMarkInfo book_mark11 = hallBookBean4.getBook_mark();
                pd8Var12.c = book_mark11 != null ? Integer.valueOf(book_mark11.getType()) : 0;
                pd8Var12.d = Integer.valueOf(((com.newleaf.app.android.victor.hall.seeall.a) seeAllActivity.D()).k);
                pd8Var12.e = Integer.valueOf(((com.newleaf.app.android.victor.hall.seeall.a) seeAllActivity.D()).l + 1);
                pd8Var12.f = Integer.valueOf(((com.newleaf.app.android.victor.hall.seeall.a) seeAllActivity.D()).o);
                pd8Var12.k = Integer.valueOf(((com.newleaf.app.android.victor.hall.seeall.a) seeAllActivity.D()).m);
                pd8Var12.m = xxa.a.m0() ? y02.i(hallBookBean4.getScore(), "1:") : y02.i(hallBookBean4.getRead_count(), "2:");
                pd8Var12.l = hallBookBean4.getReport();
                return Unit.a;
            case 15:
                int i19 = this.b;
                HallBookBean hallBookBean5 = (HallBookBean) this.c;
                SeriesSecondaryListFragment seriesSecondaryListFragment = (SeriesSecondaryListFragment) this.d;
                pd8 pd8Var13 = (pd8) obj;
                pd8Var13.a = js1.f(pd8Var13, i19, 1);
                pd8Var13.b = hallBookBean5.getBook_id();
                BookMarkInfo book_mark12 = hallBookBean5.getBook_mark();
                pd8Var13.c = book_mark12 != null ? Integer.valueOf(book_mark12.getType()) : 0;
                pd8Var13.d = 50016;
                pd8Var13.e = 1;
                pd8Var13.f3874i = seriesSecondaryListFragment.v().f4722h;
                pd8Var13.j = Integer.valueOf(((b) seriesSecondaryListFragment.l()).k);
                pd8Var13.l = hallBookBean5.getReport();
                pd8Var13.m = y02.i(hallBookBean5.getScore(), "1:");
                return Unit.a;
            case 16:
                return ((VictorRoomDao_Impl) this.c).lambda$activatePlayStatisticsTask$37((String) this.d, this.b, (g29) obj);
            default:
                int i20 = this.b;
                HistoryVotedItem historyVotedItem = (HistoryVotedItem) this.c;
                VoteHistoryFragment voteHistoryFragment = (VoteHistoryFragment) this.d;
                pd8 pd8Var14 = (pd8) obj;
                pd8Var14.a = js1.f(pd8Var14, i20, 1);
                pd8Var14.b = historyVotedItem.getBook_id();
                pd8Var14.c = 0;
                Arguments arguments = voteHistoryFragment.v().f1943i;
                pd8Var14.d = Integer.valueOf((arguments == null || !arguments.getIsHall()) ? 95206 : 95205);
                return Unit.a;
        }
    }

    public /* synthetic */ lh1(int i2, Object obj, Object obj2, int i3) {
        this.a = i3;
        this.b = i2;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ lh1(Object obj, int i2, Object obj2, int i3) {
        this.a = i3;
        this.c = obj;
        this.b = i2;
        this.d = obj2;
    }
}
