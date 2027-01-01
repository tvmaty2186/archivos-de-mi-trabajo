package com.newleaf.app.android.victor.hall.discover;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookSeries;
import com.newleaf.app.android.victor.hall.bean.NegativeFeedBackBookInfo;
import com.newleaf.app.android.victor.hall.discover.a;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.view.BookMarkView;
import defpackage.ds5;
import defpackage.gc1;
import defpackage.gf4;
import defpackage.goa;
import defpackage.ji1;
import defpackage.ke0;
import defpackage.kf4;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.os6;
import defpackage.wd0;
import defpackage.ye4;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends QuickMultiTypeViewHolder {
    public final com.newleaf.app.android.victor.hall.discover.viewmodel.c a;
    public final boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ds5 ds5Var, int i2, com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar, boolean z) {
        super(ds5Var, 4, i2);
        cVar.getClass();
        this.a = cVar;
        this.b = z;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x011e A[PHI: r0
      0x011e: PHI (r0v18 java.lang.String) = (r0v17 java.lang.String), (r0v20 java.lang.String) binds: [B:60:0x0126, B:56:0x011b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x0122  */
    /* JADX WARN: Code duplicated, block: B:61:0x0128  */
    public final void a(ke0 ke0Var, QuickMultiTypeViewHolder.Holder holder, boolean z) {
        String str;
        String str2;
        HallBookBean hallBookBean;
        int i2;
        int i3;
        String str3;
        int i4;
        w supportFragmentManager;
        w wVar;
        String seriesId;
        String str4;
        w wVarH;
        com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar = this.a;
        int i5 = cVar.n;
        String strS = cVar.s();
        int i6 = ke0Var.d + 1;
        int i7 = ke0Var.c;
        String strK = ji1.k(i6, i7, ke0Var.a + 1, String.valueOf(i5));
        HallBookBean hallBookBean2 = ke0Var.b;
        boolean z2 = hallBookBean2.getItem_type() == 5;
        if (ke0Var instanceof com.newleaf.app.android.victor.hall.discover.viewmodel.e) {
            String gif_pic = hallBookBean2.getGif_pic();
            if (gif_pic == null) {
                gif_pic = "";
            }
            String strA = ((com.newleaf.app.android.victor.hall.discover.viewmodel.e) ke0Var).a();
            if (strA == null) {
                strA = "";
            }
            str = gif_pic;
            str2 = strA;
        } else {
            str = "";
            str2 = str;
        }
        if (z2) {
            hallBookBean = hallBookBean2;
            i2 = 1;
            i3 = i7;
            str3 = strS;
            i4 = i5;
        } else {
            com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
            String book_id = hallBookBean2.getBook_id();
            int i8 = ke0Var.c;
            String t_book_id = hallBookBean2.getT_book_id();
            i4 = i5;
            boolean z3 = hallBookBean2.getBook_type() == 2;
            BookMarkInfo book_mark = hallBookBean2.getBook_mark();
            hallBookBean = hallBookBean2;
            str3 = strS;
            i3 = i7;
            i2 = 1;
            com.newleaf.app.android.victor.report.kissreport.c.j(cVar2, "discover", book_id, null, null, i8, 0, t_book_id, null, strK, z3, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, hallBookBean2.getReport(), str, str2, ke0Var.l, i4, str3, 140);
        }
        if (z) {
            if (z2) {
                return;
            }
            NegativeFeedBackBookInfo negativeFeedBackBookInfo = new NegativeFeedBackBookInfo(hallBookBean.getBook_id(), hallBookBean.getBook_type(), hallBookBean.getBookGenre(), hallBookBean.getBookSource(), hallBookBean.getBook_title(), hallBookBean.getBook_pic(), "discover", "main_scene", ke0Var.c, i4, str3, null, 0, 6144, null);
            com.newleaf.app.android.victor.report.kissreport.c.E(lt8.a, "entry_click", "discover", null, hallBookBean.getBook_id(), null, 0, i4, str3, ke0Var.c, 564);
            ds5 mLifecycleOwner = getMLifecycleOwner();
            if (mLifecycleOwner == null || (supportFragmentManager = goa.h(mLifecycleOwner)) == null) {
                Context context = holder.itemView.getContext();
                context.getClass();
                FragmentActivity fragmentActivityC = goa.c(context);
                supportFragmentManager = fragmentActivityC != null ? fragmentActivityC.getSupportFragmentManager() : null;
            }
            gc1.m(supportFragmentManager, negativeFeedBackBookInfo, new wd0(this, 0, holder, ke0Var), null);
            return;
        }
        if (!z2) {
            if (hallBookBean.is_preview() == i2 && !hallBookBean.getHave_trailer()) {
                LiveEventBus.get(EventBusConfigKt.EVENT_HALL_SHOW_BOOK_DETAIL).post(new ye4(hallBookBean.getBook_id(), i3, strK, hallBookBean.getReport()));
                return;
            }
            Activity activityD = os6.a.d();
            if (activityD != null) {
                com.newleaf.app.android.victor.common.a.f(activityD, hallBookBean.getBook_id(), hallBookBean.getBook_type(), null, null, "discover", false, ke0Var.c, strK, hallBookBean.getStart_play(), null, null, hallBookBean.getReport(), false, ke0Var.l, i4, str3, null, null, null, null, false, true, 266582364);
                return;
            }
            return;
        }
        ds5 mLifecycleOwner2 = getMLifecycleOwner();
        if (mLifecycleOwner2 == null || (wVarH = goa.h(mLifecycleOwner2)) == null) {
            Context context2 = holder.itemView.getContext();
            context2.getClass();
            FragmentActivity fragmentActivityC2 = goa.c(context2);
            w supportFragmentManager2 = fragmentActivityC2 != null ? fragmentActivityC2.getSupportFragmentManager() : null;
            if (supportFragmentManager2 == null) {
                return;
            } else {
                wVar = supportFragmentManager2;
            }
        } else {
            wVar = wVarH;
        }
        ds5 mLifecycleOwner3 = getMLifecycleOwner();
        if (mLifecycleOwner3 == null) {
            Context context3 = holder.itemView.getContext();
            context3.getClass();
            mLifecycleOwner3 = goa.c(context3);
            if (mLifecycleOwner3 == null) {
                return;
            }
        }
        ds5 ds5Var = mLifecycleOwner3;
        Context context4 = holder.itemView.getContext();
        context4.getClass();
        int i9 = ke0Var.c;
        int i10 = ke0Var.d;
        String strS2 = cVar.s();
        HallBookSeries series = hallBookBean.getSeries();
        if (series == null || (seriesId = series.getId()) == null) {
            seriesId = hallBookBean.getSeriesId();
            if (seriesId == null) {
                str4 = "";
            } else {
                str4 = seriesId;
            }
        } else {
            if (seriesId.length() <= 0) {
                seriesId = null;
            }
            if (seriesId == null) {
                seriesId = hallBookBean.getSeriesId();
                if (seriesId == null) {
                    str4 = "";
                } else {
                    str4 = seriesId;
                }
            } else {
                str4 = seriesId;
            }
        }
        com.newleaf.app.android.victor.hall.series.a.a(context4, wVar, ds5Var, i9, i10, i4, strS2, str4);
    }

    public final void b(final QuickMultiTypeViewHolder.Holder holder, final ke0 ke0Var) {
        holder.getClass();
        ke0Var.getClass();
        super.onBindViewHolder(holder, ke0Var);
        final int i2 = 0;
        final int i3 = 1;
        goa.o(holder.itemView, new Function0(this) { // from class: vd0
            public final /* synthetic */ a b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ke0 ke0Var2;
                int i4 = i2;
                ke0 ke0Var3 = ke0Var;
                QuickMultiTypeViewHolder.Holder holder2 = holder;
                a aVar = this.b;
                switch (i4) {
                    case 0:
                        if (!ji1.t()) {
                            Object objR = CollectionsKt.R(aVar.getPosition(holder2), aVar.getAdapter().getItems());
                            ke0Var2 = objR instanceof ke0 ? (ke0) objR : null;
                            if (ke0Var2 != null) {
                                ke0Var3 = ke0Var2;
                            }
                            aVar.a(ke0Var3, holder2, false);
                        }
                        break;
                    default:
                        if (!ji1.t()) {
                            Object objR2 = CollectionsKt.R(aVar.getPosition(holder2), aVar.getAdapter().getItems());
                            ke0Var2 = objR2 instanceof ke0 ? (ke0) objR2 : null;
                            if (ke0Var2 != null) {
                                ke0Var3 = ke0Var2;
                            }
                            boolean Z = xxa.a.Z();
                            boolean zL0 = l.l0();
                            if (Z && zL0 && aVar.b) {
                                aVar.a(ke0Var3, holder2, true);
                            } else {
                                aVar.a(ke0Var3, holder2, false);
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        }, new Function0(this) { // from class: vd0
            public final /* synthetic */ a b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ke0 ke0Var2;
                int i4 = i3;
                ke0 ke0Var3 = ke0Var;
                QuickMultiTypeViewHolder.Holder holder2 = holder;
                a aVar = this.b;
                switch (i4) {
                    case 0:
                        if (!ji1.t()) {
                            Object objR = CollectionsKt.R(aVar.getPosition(holder2), aVar.getAdapter().getItems());
                            ke0Var2 = objR instanceof ke0 ? (ke0) objR : null;
                            if (ke0Var2 != null) {
                                ke0Var3 = ke0Var2;
                            }
                            aVar.a(ke0Var3, holder2, false);
                        }
                        break;
                    default:
                        if (!ji1.t()) {
                            Object objR2 = CollectionsKt.R(aVar.getPosition(holder2), aVar.getAdapter().getItems());
                            ke0Var2 = objR2 instanceof ke0 ? (ke0) objR2 : null;
                            if (ke0Var2 != null) {
                                ke0Var3 = ke0Var2;
                            }
                            boolean Z = xxa.a.Z();
                            boolean zL0 = l.l0();
                            if (Z && zL0 && aVar.b) {
                                aVar.a(ke0Var3, holder2, true);
                            } else {
                                aVar.a(ke0Var3, holder2, false);
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        });
        com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar = this.a;
        int i4 = cVar.n;
        String strS = cVar.s();
        if ((ke0Var instanceof com.newleaf.app.android.victor.hall.discover.viewmodel.e) || (ke0Var instanceof gf4)) {
            return;
        }
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new BaseDiscoverGridItemViewHolder$onBindViewHolder$3(ke0Var, i4, strS, this, null));
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0151  */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    /* JADX INFO: renamed from: c */
    public void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, ke0 ke0Var, List list) {
        TextView textView;
        String book_title;
        BookMarkView bookMarkView;
        TextView textView2;
        holder.getClass();
        ke0Var.getClass();
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof kf4) {
                arrayList.add(obj);
            }
        }
        kf4 kf4Var = (kf4) CollectionsKt.firstOrNull(arrayList);
        if (kf4Var == null) {
            super.onBindViewHolder(holder, ke0Var, list);
            return;
        }
        if (kf4Var.a(HallItemChange.FULL) || kf4Var.a(HallItemChange.IMAGE) || kf4Var.a(HallItemChange.RANK) || kf4Var.a(HallItemChange.PROGRESS) || kf4Var.a(HallItemChange.TRAILER) || kf4Var.a(HallItemChange.FREE) || kf4Var.a(HallItemChange.TAG)) {
            super.onBindViewHolder(holder, ke0Var, list);
            return;
        }
        HallBookBean hallBookBean = ke0Var.b;
        String name = null;
        String str = "";
        if (hallBookBean.getItem_type() != 5) {
            if (kf4Var.a(HallItemChange.BOOK_MARK) && (bookMarkView = (BookMarkView) holder.itemView.findViewById(R.id.bookMarkView)) != null) {
                bookMarkView.h(hallBookBean.getBook_mark());
            }
            if (kf4Var.a(HallItemChange.TITLE)) {
                TextView textView3 = (TextView) holder.itemView.findViewById(R.id.tv_book_name);
                if (textView3 != null) {
                    if (hallBookBean.getItem_type() == 5) {
                        HallBookSeries series = hallBookBean.getSeries();
                        book_title = series != null ? series.getName() : null;
                        if (book_title == null) {
                            book_title = "";
                        }
                    } else {
                        book_title = hallBookBean.getBook_title();
                        if (book_title == null) {
                            book_title = "";
                        }
                    }
                    textView3.setText(book_title);
                }
                TextView textView4 = (TextView) holder.itemView.findViewById(R.id.tv_title);
                if (textView4 != null) {
                    String title = hallBookBean.getTitle();
                    if (title != null && title.length() != 0) {
                        name = title;
                    }
                    if (name == null) {
                        String book_title2 = hallBookBean.getBook_title();
                        name = book_title2 != null ? book_title2 : "";
                    }
                    textView4.setText(name);
                }
            }
            if (!kf4Var.a(HallItemChange.PLAY_COUNT) || (textView = (TextView) holder.itemView.findViewById(R.id.tv_play_count)) == null) {
                return;
            }
            lb0.a0(textView, hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
            return;
        }
        if (kf4Var.a(HallItemChange.TITLE) && (textView2 = (TextView) holder.itemView.findViewById(R.id.tv_book_name)) != null) {
            if (hallBookBean.getItem_type() == 5) {
                HallBookSeries series2 = hallBookBean.getSeries();
                name = series2 != null ? series2.getName() : null;
                if (name != null) {
                    str = name;
                }
            } else {
                String book_title3 = hallBookBean.getBook_title();
                if (book_title3 != null) {
                    str = book_title3;
                }
            }
            textView2.setText(str);
        }
        BookMarkView bookMarkView2 = (BookMarkView) holder.itemView.findViewById(R.id.bookMarkView);
        if (bookMarkView2 != null) {
            bookMarkView2.setVisibility(8);
        }
        View viewFindViewById = holder.itemView.findViewById(R.id.cl_play_count_view);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        View viewFindViewById2 = holder.itemView.findViewById(R.id.play_count_background);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        TextView textView5 = (TextView) holder.itemView.findViewById(R.id.tv_other);
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        TextView textView6 = (TextView) holder.itemView.findViewById(R.id.tv_play_count);
        if (textView6 != null) {
            textView6.setVisibility(8);
        }
        View viewFindViewById3 = holder.itemView.findViewById(R.id.cl_continue_watch);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(8);
        }
    }
}
