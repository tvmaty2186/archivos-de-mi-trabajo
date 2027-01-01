package com.newleaf.app.android.victor.hall.discover;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookSeries;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.NegativeFeedBackBookInfo;
import com.newleaf.app.android.victor.hall.discover.b;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.view.BookCoverView;
import com.newleaf.app.android.victor.view.BookMarkView;
import defpackage.ds5;
import defpackage.gc1;
import defpackage.goa;
import defpackage.ho2;
import defpackage.ji1;
import defpackage.kf4;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.os6;
import defpackage.vu2;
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
public abstract class b extends QuickMultiTypeViewHolder {
    public final com.newleaf.app.android.victor.hall.discover.viewmodel.c a;
    public final boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ds5 ds5Var, int i2, com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar, boolean z) {
        super(ds5Var, 4, i2);
        ds5Var.getClass();
        cVar.getClass();
        this.a = cVar;
        this.b = z;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0125  */
    /* JADX WARN: Code duplicated, block: B:56:0x012b  */
    public final void a(QuickMultiTypeViewHolder.Holder holder, HallBookBean hallBookBean, int i2, boolean z) {
        int i3;
        int i4;
        String str;
        w supportFragmentManager;
        w wVar;
        String seriesId;
        w wVarH;
        holder.getClass();
        hallBookBean.getClass();
        if (getAdapter() instanceof ho2) {
            int position = getPosition(holder);
            MultiTypeAdapter adapter = getAdapter();
            adapter.getClass();
            ho2 ho2Var = (ho2) adapter;
            com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar = this.a;
            int i5 = cVar.n;
            String strK = ji1.k(ho2Var.j + 1, ho2Var.a(), position + 1, String.valueOf(i5));
            boolean z2 = hallBookBean.getItem_type() == 5;
            if (z2) {
                i3 = 1;
                i4 = i5;
                str = strK;
            } else {
                com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                String book_id = hallBookBean.getBook_id();
                int iA = ho2Var.a();
                String t_book_id = hallBookBean.getT_book_id();
                boolean z3 = hallBookBean.getBook_type() == 2;
                BookMarkInfo book_mark = hallBookBean.getBook_mark();
                Integer numValueOf = book_mark != null ? Integer.valueOf(book_mark.getType()) : null;
                String report = hallBookBean.getReport();
                Integer numQ = cVar.q();
                str = strK;
                i3 = 1;
                com.newleaf.app.android.victor.report.kissreport.c.j(cVar2, "discover", book_id, null, null, iA, 0, t_book_id, null, str, z3, numValueOf, report, null, "", numQ != null ? numQ.intValue() : 0, i5, cVar.s(), 4236);
                i4 = i5;
            }
            if (z) {
                if (z2) {
                    return;
                }
                int i6 = i4;
                com.newleaf.app.android.victor.report.kissreport.c.E(lt8.a, "entry_click", "discover", null, hallBookBean.getBook_id(), null, 0, i6, cVar.s(), ho2Var.a(), 564);
                NegativeFeedBackBookInfo negativeFeedBackBookInfo = new NegativeFeedBackBookInfo(hallBookBean.getBook_id(), hallBookBean.getBook_type(), hallBookBean.getBookGenre(), hallBookBean.getBookSource(), hallBookBean.getBook_title(), hallBookBean.getBook_pic(), "discover", "main_scene", ho2Var.a(), i6, cVar.s(), null, 0, 6144, null);
                ds5 mLifecycleOwner = getMLifecycleOwner();
                if (mLifecycleOwner == null || (supportFragmentManager = goa.h(mLifecycleOwner)) == null) {
                    Context context = holder.itemView.getContext();
                    context.getClass();
                    FragmentActivity fragmentActivityC = goa.c(context);
                    supportFragmentManager = fragmentActivityC != null ? fragmentActivityC.getSupportFragmentManager() : null;
                }
                gc1.m(supportFragmentManager, negativeFeedBackBookInfo, new wd0(this, holder, hallBookBean, i2), null);
                return;
            }
            if (!z2) {
                if (this instanceof vu2) {
                    LiveEventBus.get(EventBusConfigKt.EVENT_HALL_SHOW_BOOK_DETAIL).post(new ye4(hallBookBean.getBook_id(), ho2Var.a(), str, hallBookBean.getReport()));
                    return;
                }
                if (hallBookBean.is_preview() == i3 && !hallBookBean.getHave_trailer()) {
                    LiveEventBus.get(EventBusConfigKt.EVENT_HALL_SHOW_BOOK_DETAIL).post(new ye4(hallBookBean.getBook_id(), ho2Var.a(), str, hallBookBean.getReport()));
                    return;
                }
                Activity activityD = os6.a.d();
                if (activityD != null) {
                    String book_id2 = hallBookBean.getBook_id();
                    int book_type = hallBookBean.getBook_type();
                    int iA2 = ho2Var.a();
                    String str2 = str;
                    StartPlay start_play = hallBookBean.getStart_play();
                    String report2 = hallBookBean.getReport();
                    Integer numQ2 = cVar.q();
                    com.newleaf.app.android.victor.common.a.f(activityD, book_id2, book_type, null, null, "discover", false, iA2, str2, start_play, null, null, report2, false, numQ2 != null ? numQ2.intValue() : 0, i4, cVar.s(), null, null, null, null, false, true, 266582364);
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
            int iA3 = ho2Var.a();
            int i7 = ho2Var.j;
            int i8 = cVar.n;
            String strS = cVar.s();
            HallBookSeries series = hallBookBean.getSeries();
            if (series == null || (seriesId = series.getId()) == null) {
                seriesId = hallBookBean.getSeriesId();
                if (seriesId == null) {
                    seriesId = "";
                }
            } else {
                if (seriesId.length() <= 0) {
                    seriesId = null;
                }
                if (seriesId == null) {
                    seriesId = hallBookBean.getSeriesId();
                    if (seriesId == null) {
                        seriesId = "";
                    }
                }
            }
            com.newleaf.app.android.victor.hall.series.a.a(context4, wVar, ds5Var, iA3, i7, i8, strS, seriesId);
        }
    }

    /* JADX INFO: renamed from: b */
    public void onBindViewHolder(final QuickMultiTypeViewHolder.Holder holder, final HallBookBean hallBookBean) {
        holder.getClass();
        hallBookBean.getClass();
        super.onBindViewHolder(holder, hallBookBean);
        int position = getPosition(holder);
        final int i2 = 0;
        final int i3 = 1;
        goa.o(holder.itemView, new Function0(this) { // from class: yh1
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                HallBookBean hallBookBean2;
                int i4 = i2;
                HallBookBean hallBookBean3 = hallBookBean;
                QuickMultiTypeViewHolder.Holder holder2 = holder;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        if (!ji1.t()) {
                            MultiTypeAdapter adapter = bVar.getAdapter();
                            adapter.getClass();
                            int iA = ((ho2) adapter).a();
                            holder2.getClass();
                            Object objR = CollectionsKt.R(bVar.getPosition(holder2), bVar.getAdapter().getItems());
                            hallBookBean2 = objR instanceof HallBookBean ? (HallBookBean) objR : null;
                            if (hallBookBean2 != null) {
                                hallBookBean3 = hallBookBean2;
                            }
                            bVar.a(holder2, hallBookBean3, iA, false);
                        }
                        break;
                    default:
                        if (!ji1.t()) {
                            holder2.getClass();
                            Object objR2 = CollectionsKt.R(bVar.getPosition(holder2), bVar.getAdapter().getItems());
                            hallBookBean2 = objR2 instanceof HallBookBean ? (HallBookBean) objR2 : null;
                            if (hallBookBean2 != null) {
                                hallBookBean3 = hallBookBean2;
                            }
                            boolean Z = xxa.a.Z();
                            boolean zL0 = l.l0();
                            MultiTypeAdapter adapter2 = bVar.getAdapter();
                            adapter2.getClass();
                            int iA2 = ((ho2) adapter2).a();
                            if (Z && zL0 && bVar.b) {
                                bVar.a(holder2, hallBookBean3, iA2, true);
                            } else {
                                bVar.a(holder2, hallBookBean3, iA2, false);
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        }, new Function0(this) { // from class: yh1
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                HallBookBean hallBookBean2;
                int i4 = i3;
                HallBookBean hallBookBean3 = hallBookBean;
                QuickMultiTypeViewHolder.Holder holder2 = holder;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        if (!ji1.t()) {
                            MultiTypeAdapter adapter = bVar.getAdapter();
                            adapter.getClass();
                            int iA = ((ho2) adapter).a();
                            holder2.getClass();
                            Object objR = CollectionsKt.R(bVar.getPosition(holder2), bVar.getAdapter().getItems());
                            hallBookBean2 = objR instanceof HallBookBean ? (HallBookBean) objR : null;
                            if (hallBookBean2 != null) {
                                hallBookBean3 = hallBookBean2;
                            }
                            bVar.a(holder2, hallBookBean3, iA, false);
                        }
                        break;
                    default:
                        if (!ji1.t()) {
                            holder2.getClass();
                            Object objR2 = CollectionsKt.R(bVar.getPosition(holder2), bVar.getAdapter().getItems());
                            hallBookBean2 = objR2 instanceof HallBookBean ? (HallBookBean) objR2 : null;
                            if (hallBookBean2 != null) {
                                hallBookBean3 = hallBookBean2;
                            }
                            boolean Z = xxa.a.Z();
                            boolean zL0 = l.l0();
                            MultiTypeAdapter adapter2 = bVar.getAdapter();
                            adapter2.getClass();
                            int iA2 = ((ho2) adapter2).a();
                            if (Z && zL0 && bVar.b) {
                                bVar.a(holder2, hallBookBean3, iA2, true);
                            } else {
                                bVar.a(holder2, hallBookBean3, iA2, false);
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        });
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new CommonHallBookViewHolder$onBindViewHolder$3(this, hallBookBean, position, null));
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0149 A[PHI: r2
      0x0149: PHI (r2v4 java.lang.String) = (r2v3 java.lang.String), (r2v7 java.lang.String) binds: [B:84:0x014f, B:80:0x0146] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v29, types: [android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r13v13, types: [android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.newleaf.app.android.victor.view.BookCoverView] */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, HallBookBean hallBookBean, List list) {
        HallBookShelf hallBookShelf;
        ?? r13;
        String book_title;
        BookMarkView bookMarkView;
        ?? r10;
        holder.getClass();
        hallBookBean.getClass();
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof kf4) {
                arrayList.add(obj);
            }
        }
        kf4 kf4Var = (kf4) CollectionsKt.firstOrNull(arrayList);
        if (kf4Var == null) {
            super.onBindViewHolder(holder, hallBookBean, list);
            return;
        }
        if (kf4Var.a(HallItemChange.FULL) || kf4Var.a(HallItemChange.IMAGE) || kf4Var.a(HallItemChange.RANK) || kf4Var.a(HallItemChange.PROGRESS) || kf4Var.a(HallItemChange.TRAILER) || kf4Var.a(HallItemChange.FREE) || kf4Var.a(HallItemChange.TAG)) {
            super.onBindViewHolder(holder, hallBookBean, list);
            return;
        }
        ?? r1 = "";
        if (hallBookBean.getItem_type() == 5) {
            if (kf4Var.a(HallItemChange.TITLE) && (r10 = (TextView) holder.itemView.findViewById(R.id.tv_book_name)) != 0) {
                if (hallBookBean.getItem_type() == 5) {
                    HallBookSeries series = hallBookBean.getSeries();
                    Object name = series != null ? series.getName() : null;
                    if (name != null) {
                        r1 = name;
                    }
                } else {
                    String book_title2 = hallBookBean.getBook_title();
                    if (book_title2 != null) {
                        r1 = book_title2;
                    }
                }
                r10.setText(r1);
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
            TextView textView = (TextView) holder.itemView.findViewById(R.id.tv_other);
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = (TextView) holder.itemView.findViewById(R.id.tv_play_count);
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            View viewFindViewById3 = holder.itemView.findViewById(R.id.cl_continue_watch);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(8);
                return;
            }
            return;
        }
        if (kf4Var.a(HallItemChange.BOOK_MARK) && (bookMarkView = (BookMarkView) holder.itemView.findViewById(R.id.bookMarkView)) != null) {
            bookMarkView.h(hallBookBean.getBook_mark());
        }
        if (kf4Var.a(HallItemChange.TITLE) && (r13 = (TextView) holder.itemView.findViewById(R.id.tv_book_name)) != 0) {
            if (hallBookBean.getItem_type() == 5) {
                HallBookSeries series2 = hallBookBean.getSeries();
                book_title = series2 != null ? series2.getName() : null;
                if (book_title != null) {
                    r1 = book_title;
                }
            } else {
                book_title = hallBookBean.getBook_title();
                if (book_title != null) {
                    r1 = book_title;
                }
            }
            r13.setText(r1);
        }
        if (kf4Var.a(HallItemChange.PLAY_COUNT)) {
            if (getLayoutId() != R.layout.item_hall_base_book_v2_layout) {
                TextView textView3 = (TextView) holder.itemView.findViewById(R.id.tv_play_count);
                if (textView3 != null) {
                    lb0.a0(textView3, hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
                    return;
                }
                return;
            }
            MultiTypeAdapter adapter = getAdapter();
            ho2 ho2Var = adapter instanceof ho2 ? (ho2) adapter : null;
            if (ho2Var == null || (hallBookShelf = ho2Var.f2944i) == null || !hallBookShelf.getDisplay_play_num()) {
                return;
            }
            Object obj2 = holder.itemView;
            ?? r4 = obj2 instanceof BookCoverView ? (BookCoverView) obj2 : null;
            if (r4 != 0) {
                r4.w(hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
            }
        }
    }
}
