package com.newleaf.app.android.victor.hall.series;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.database.NoticeSubscribeEntity;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.library.bean.VoteNextSeasonBean;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import defpackage.cd1;
import defpackage.lf0;
import defpackage.mr6;
import defpackage.o57;
import defpackage.ofa;
import defpackage.pc9;
import defpackage.qc9;
import defpackage.te6;
import defpackage.xxa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c extends com.newleaf.app.android.victor.base.mvvm.a {
    public int k;
    public int l;
    public volatile boolean v;
    public final mr6 g = new mr6();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2070h = new mr6();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2071i = new mr6();
    public final ObservableArrayList j = new ObservableArrayList();
    public int m = -1;
    public String n = "";
    public String o = "";
    public String p = "";
    public String q = "";
    public int r = 10;
    public int s = 1;
    public boolean t = true;
    public int u = 1;

    public static void j(List list, boolean z) {
        String strB0;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) it.next();
            HallBookBean book_info = bookDetailSeriesItem.getBook_info();
            if (book_info != null && (strB0 = te6.B0(bookDetailSeriesItem)) != null && book_info.is_preview() == 1) {
                if (z) {
                    Lazy lazy = com.newleaf.app.android.victor.notice.a.d;
                    NoticeSubscribeEntity noticeSubscribeEntityC = ofa.s().c(strB0);
                    if (noticeSubscribeEntityC != null) {
                        book_info.setSet_remind(noticeSubscribeEntityC.getRemindStatus());
                        book_info.setGet_coupon_status(noticeSubscribeEntityC.getCouponStatus());
                    }
                }
                Lazy lazy2 = com.newleaf.app.android.victor.notice.a.d;
                NoticeSubscribeEntity noticeSubscribeEntityC2 = ofa.s().c(strB0);
                if (noticeSubscribeEntityC2 == null) {
                    noticeSubscribeEntityC2 = new NoticeSubscribeEntity();
                }
                noticeSubscribeEntityC2.setOnlineTimestamp(Long.valueOf(book_info.getOnline_at() * 1000));
                noticeSubscribeEntityC2.setBookName(te6.E0(bookDetailSeriesItem));
                noticeSubscribeEntityC2.setBookId(strB0);
                l lVar = xxa.a;
                noticeSubscribeEntityC2.setKey(lVar.z() + strB0);
                noticeSubscribeEntityC2.setBookTitle(te6.E0(bookDetailSeriesItem));
                noticeSubscribeEntityC2.setUserId(String.valueOf(lVar.z()));
                noticeSubscribeEntityC2.setCouponStatus(book_info.getGet_coupon_status());
                noticeSubscribeEntityC2.setRemindStatus(book_info.getSet_remind());
                noticeSubscribeEntityC2.setCouponsCount(book_info.getToday_received_coupons());
                String book_pic = book_info.getBook_pic();
                if (book_pic == null) {
                    book_pic = "";
                }
                noticeSubscribeEntityC2.setBookPic(book_pic);
                noticeSubscribeEntityC2.setBookType(te6.F0(bookDetailSeriesItem));
                ofa.s().a(noticeSubscribeEntityC2);
            }
        }
    }

    public final void k(boolean z) {
        UIStatus uIStatus;
        if (z) {
            if (this.t) {
                ObservableArrayList observableArrayList = this.j;
                pc9 pc9VarE = qc9.a.e(this.p, this.o);
                if (pc9VarE != null) {
                    ArrayList arrayList = pc9VarE.c;
                    this.p = pc9VarE.a;
                    this.f2071i.setValue(pc9VarE.b);
                    this.u = pc9VarE.d;
                    int i2 = pc9VarE.e;
                    if (i2 > 0) {
                        this.r = i2;
                    }
                    j(arrayList, true);
                    ArrayList arrayList2 = new ArrayList();
                    VoteNextSeasonBean voteNextSeasonBean = pc9VarE.g;
                    if (voteNextSeasonBean != null && this.s == 2) {
                        arrayList2.add(voteNextSeasonBean);
                    }
                    arrayList2.addAll(arrayList);
                    observableArrayList.setNewData(arrayList2);
                    this.g.setValue(observableArrayList.isEmpty() ? UIStatus.STATE_EMPTY_DATA : UIStatus.STATE_HIDE_LOADING);
                    mr6 mr6Var = this.f2070h;
                    if (pc9VarE.f) {
                        ObservableArrayList observableArrayList2 = this.j;
                        if (!observableArrayList2.isEmpty() && !(CollectionsKt.V(observableArrayList2) instanceof o57)) {
                            observableArrayList2.add(new o57(null, 3));
                        }
                        uIStatus = UIStatus.STATE_CLOSE_LOADMORE;
                    } else {
                        uIStatus = UIStatus.STATE_ENABLE_LOADMORE;
                    }
                    mr6Var.setValue(uIStatus);
                    return;
                }
            }
            this.g.setValue(UIStatus.STATE_SHOW_LOADING);
        }
        if (!this.v) {
            this.v = true;
            h("api/video/book/series", new lf0(z, this, 22), new SeriesBookViewModel$getSeriesBookData$2(this, z, null));
        } else {
            if (z) {
                return;
            }
            this.f2070h.setValue(UIStatus.STATE_ENABLE_LOADMORE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(int i2, String str, ArrayList arrayList) {
        ObservableArrayList observableArrayList = this.j;
        int size = observableArrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            T t = observableArrayList.get(i4);
            i4++;
            int i5 = i3 + 1;
            if (i3 < 0) {
                cd1.n();
                throw null;
            }
            if (t instanceof BookDetailSeriesItem) {
                BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) t;
                if (Intrinsics.b(te6.B0(bookDetailSeriesItem), str) && te6.l0(bookDetailSeriesItem)) {
                    HallBookBean book_info = bookDetailSeriesItem.getBook_info();
                    if (book_info != null) {
                        book_info.setSet_remind(i2);
                    }
                    arrayList.add(Integer.valueOf(i3));
                }
            }
            i3 = i5;
        }
    }
}
