package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.hall.seeall.SeeAllActivity;
import com.newleaf.app.android.victor.view.BookCoverView;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fo2 extends QuickMultiTypeViewHolderNoBinding {
    public final /* synthetic */ int a;
    public final ds5 b;
    public final c c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo2(int i2, ds5 ds5Var, c cVar) {
        super(ds5Var, R.layout.view_item_hall_base_group_v2_layout);
        this.a = i2;
        switch (i2) {
            case 2:
                super(ds5Var, R.layout.view_item_hall_today_update_group_v2_layout);
                this.b = ds5Var;
                this.c = cVar;
                break;
            case 3:
                super(ds5Var, R.layout.view_item_hall_today_update_group_layout);
                this.b = ds5Var;
                this.c = cVar;
                break;
            default:
                this.b = ds5Var;
                this.c = cVar;
                break;
        }
    }

    public void a(RecyclerView recyclerView, kg4 kg4Var) {
        q adapter = recyclerView.getAdapter();
        bu2 bu2Var = adapter instanceof bu2 ? (bu2) adapter : null;
        if (bu2Var == null) {
            return;
        }
        HallBookShelf hallBookShelf = kg4Var.b;
        boolean showWatchProgress = hallBookShelf.getShowWatchProgress();
        Boolean bool = bu2Var.m;
        boolean z = (bool == null || bool.booleanValue() == showWatchProgress) ? false : true;
        bu2Var.m = Boolean.valueOf(showWatchProgress);
        bu2Var.b(kg4Var);
        List books = hallBookShelf.getBooks();
        if (books == null) {
            books = EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        List list = books;
        arrayList.addAll(list);
        if (!list.isEmpty() && hallBookShelf.getOpenSeeAll() == 1) {
            HallBookShelf hallBookShelf2 = kg4Var.b;
            int i2 = kg4Var.c;
            c cVar = this.c;
            arrayList.add(new xf4(hallBookShelf2, i2, Integer.valueOf(cVar.n), cVar.l, true));
        }
        if (hya.r0(bu2Var, arrayList) && !arrayList.isEmpty()) {
            recyclerView.scrollToPosition(0);
        }
        if (z && !list.isEmpty()) {
            bu2Var.notifyItemRangeChanged(0, books.size());
        }
        if (hallBookShelf.getOpenSeeAll() == 1 && !list.isEmpty()) {
            String strF = dv9.f(hallBookShelf.getBs_id(), "#view_all");
            HashMap map = c.A;
            if (!map.containsKey(strF)) {
                com.newleaf.app.android.victor.report.kissreport.c.q1(lt8.a, null, null, "view_all", null, null, 0, hallBookShelf.getBs_id(), 187);
                map.put(strF, "");
            }
        }
        Object tag = recyclerView.getTag(R.id.key_tag_over_scroll);
        uk4 uk4Var = tag instanceof uk4 ? (uk4) tag : null;
        if (hallBookShelf.getOpenSeeAll() != 1 || list.isEmpty()) {
            if (uk4Var != null) {
                uk4Var.b();
            }
        } else if (uk4Var != null) {
            uk4Var.g = new cd(kg4Var, 7, books, this);
        }
    }

    public void b(RecyclerView recyclerView, kg4 kg4Var) {
        q adapter = recyclerView.getAdapter();
        eu2 eu2Var = adapter instanceof eu2 ? (eu2) adapter : null;
        if (eu2Var == null) {
            return;
        }
        HallBookShelf hallBookShelf = kg4Var.b;
        boolean showWatchProgress = hallBookShelf.getShowWatchProgress();
        int iA = z69.a(showWatchProgress ? 196.0f : 174.0f);
        if (recyclerView.getLayoutParams().height != iA) {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            layoutParams.height = iA;
            recyclerView.setLayoutParams(layoutParams);
        }
        Boolean bool = eu2Var.m;
        boolean z = (bool == null || bool.booleanValue() == showWatchProgress) ? false : true;
        eu2Var.m = Boolean.valueOf(showWatchProgress);
        eu2Var.b(kg4Var);
        List books = hallBookShelf.getBooks();
        if (books == null) {
            books = EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        List list = books;
        arrayList.addAll(list);
        if (!list.isEmpty() && hallBookShelf.getOpenSeeAll() == 1) {
            HallBookShelf hallBookShelf2 = kg4Var.b;
            int i2 = kg4Var.c;
            c cVar = this.c;
            arrayList.add(new xf4(hallBookShelf2, i2, Integer.valueOf(cVar.n), cVar.l, true));
        }
        if (hya.r0(eu2Var, arrayList) && !arrayList.isEmpty()) {
            recyclerView.scrollToPosition(0);
        }
        if (z && !list.isEmpty()) {
            eu2Var.notifyItemRangeChanged(0, books.size());
        }
        if (hallBookShelf.getOpenSeeAll() == 1 && !list.isEmpty()) {
            String strF = dv9.f(hallBookShelf.getBs_id(), "#view_all");
            HashMap map = c.A;
            if (!map.containsKey(strF)) {
                com.newleaf.app.android.victor.report.kissreport.c.q1(lt8.a, null, null, "view_all", null, null, 0, hallBookShelf.getBs_id(), 187);
                map.put(strF, "");
            }
        }
        Object tag = recyclerView.getTag(R.id.key_tag_over_scroll);
        uk4 uk4Var = tag instanceof uk4 ? (uk4) tag : null;
        if (hallBookShelf.getOpenSeeAll() != 1 || list.isEmpty()) {
            if (uk4Var != null) {
                uk4Var.b();
            }
        } else if (uk4Var != null) {
            uk4Var.g = new cd(kg4Var, 8, books, this);
        }
    }

    public void c(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, kg4 kg4Var) {
        View view = baseRecyclerViewRootViewHolder.view(R.id.fl_see_all);
        Collection books = kg4Var.b.getBooks();
        if (books == null) {
            books = EmptyList.INSTANCE;
        }
        boolean z = kg4Var.b.getOpenSeeAll() == 1 && !books.isEmpty();
        view.setVisibility(z ? 0 : 8);
        if (z) {
            goa.n(new we(kg4Var, 21, view, this), view);
        } else {
            view.setOnClickListener(null);
        }
    }

    public void d(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, kg4 kg4Var) {
        View view = baseRecyclerViewRootViewHolder.view(R.id.fl_see_all);
        Collection books = kg4Var.b.getBooks();
        if (books == null) {
            books = EmptyList.INSTANCE;
        }
        boolean z = kg4Var.b.getOpenSeeAll() == 1 && !books.isEmpty();
        view.setVisibility(z ? 0 : 8);
        if (z) {
            goa.n(new we(kg4Var, 22, view, this), view);
        } else {
            view.setOnClickListener(null);
        }
    }

    public void e(Context context, wd4 wd4Var, List list, int i2) {
        int i3 = SeeAllActivity.M;
        int bs_id = wd4Var.b.getBs_id();
        HallBookShelf hallBookShelf = wd4Var.b;
        String bookshelf_name = hallBookShelf.getBookshelf_name();
        if (bookshelf_name == null) {
            bookshelf_name = "";
        }
        int i4 = wd4Var.c;
        String strU = CollectionsKt.U(list, ",", null, null, new ls1(7), 30);
        c cVar = this.c;
        h36.o(context, bs_id, bookshelf_name, i4, i2, strU, cVar.n, cVar.l, hallBookShelf.getBatchId(), true, 2);
    }

    public void f(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, wd4 wd4Var) {
        fo2 fo2Var;
        ArrayList<HallBookBean> books;
        baseRecyclerViewRootViewHolder.getClass();
        wd4Var.getClass();
        TextView textView = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_shelf_name);
        HallBookShelf hallBookShelf = wd4Var.b;
        String bookshelf_name = hallBookShelf.getBookshelf_name();
        boolean z = (bookshelf_name == null || bookshelf_name.length() == 0 || (books = hallBookShelf.getBooks()) == null || books.isEmpty()) ? false : true;
        String bookshelf_name2 = hallBookShelf.getBookshelf_name();
        if (bookshelf_name2 == null) {
            bookshelf_name2 = "";
        }
        textView.setText(bookshelf_name2);
        textView.setVisibility(z ? 0 : 8);
        View view = baseRecyclerViewRootViewHolder.view(R.id.rv_books);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            j2b.o("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = z69.a(z ? 8.0f : 0.0f);
        view.setLayoutParams(marginLayoutParams);
        View view2 = baseRecyclerViewRootViewHolder.view(R.id.fl_see_all);
        Collection books2 = hallBookShelf.getBooks();
        if (books2 == null) {
            books2 = EmptyList.INSTANCE;
        }
        Collection collection = books2;
        boolean z2 = hallBookShelf.getOpenSeeAll() == 1 && !collection.isEmpty();
        view2.setVisibility(z2 ? 0 : 8);
        if (z2) {
            fo2Var = this;
            goa.n(new pe(fo2Var, view2, wd4Var, collection, 2), view2);
        } else {
            view2.setOnClickListener(null);
            fo2Var = this;
        }
        RecyclerView recyclerView = (RecyclerView) baseRecyclerViewRootViewHolder.view(R.id.rv_books);
        q adapter = recyclerView.getAdapter();
        co2 co2Var = adapter instanceof co2 ? (co2) adapter : null;
        if (co2Var == null) {
            return;
        }
        List books3 = hallBookShelf.getBooks();
        if (books3 == null) {
            books3 = EmptyList.INSTANCE;
        }
        boolean z3 = co2Var.m != hallBookShelf.getDisplay_play_num();
        co2Var.m = hallBookShelf.getDisplay_play_num();
        co2Var.b(wd4Var);
        ArrayList arrayList = new ArrayList();
        List list = books3;
        arrayList.addAll(list);
        if (!list.isEmpty() && hallBookShelf.getOpenSeeAll() == 1) {
            HallBookShelf hallBookShelf2 = wd4Var.b;
            int i2 = wd4Var.c;
            c cVar = fo2Var.c;
            arrayList.add(new xf4(hallBookShelf2, i2, Integer.valueOf(cVar.n), cVar.l, true));
        }
        if (hya.r0(co2Var, arrayList) && !arrayList.isEmpty()) {
            recyclerView.scrollToPosition(0);
        }
        if (z3 && !list.isEmpty()) {
            co2Var.notifyItemRangeChanged(0, books3.size());
        }
        if (hallBookShelf.getOpenSeeAll() == 1 && !books3.isEmpty()) {
            String strF = dv9.f(hallBookShelf.getBs_id(), "#view_all");
            HashMap map = c.A;
            if (!map.containsKey(strF)) {
                com.newleaf.app.android.victor.report.kissreport.c.q1(lt8.a, null, null, "view_all", null, null, 0, hallBookShelf.getBs_id(), 187);
                map.put(strF, "");
            }
        }
        Object tag = recyclerView.getTag(R.id.key_tag_over_scroll);
        uk4 uk4Var = tag instanceof uk4 ? (uk4) tag : null;
        if (hallBookShelf.getOpenSeeAll() != 1 || books3.isEmpty()) {
            if (uk4Var != null) {
                uk4Var.b();
            }
        } else if (uk4Var != null) {
            uk4Var.g = new cd(fo2Var, 6, wd4Var, books3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    public void g(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, ff4 ff4Var) {
        int i2;
        baseRecyclerViewRootViewHolder.getClass();
        ff4Var.getClass();
        super.onBindViewHolder(baseRecyclerViewRootViewHolder, ff4Var);
        HallBookBean hallBookBean = ff4Var.b;
        boolean z = ff4Var.n;
        int i3 = ff4Var.c;
        c cVar = this.c;
        int i4 = cVar.n;
        String strS = cVar.s();
        HallSecondChannelDetail hallSecondChannelDetail = cVar.o;
        if (hallSecondChannelDetail != null && hallSecondChannelDetail.getIsFilterResultPage()) {
            strS = "filter-001";
        }
        String str = strS;
        HallSecondChannelDetail hallSecondChannelDetail2 = cVar.o;
        if (hallSecondChannelDetail2 == null) {
            i2 = i3;
        } else if (!hallSecondChannelDetail2.getIsFilterResultPage()) {
            if (hallSecondChannelDetail2.getTabCategory() == 3) {
                if (ff4Var.m) {
                    if (z) {
                        i2 = 10012;
                    } else {
                        i3 = 10011;
                    }
                } else if (z) {
                    i3 = 10014;
                }
            } else if (z) {
                i3 = 10013;
            }
            i2 = i3;
        } else if (z) {
            i2 = 10012;
        } else {
            i3 = 10010;
            i2 = i3;
        }
        BookCoverView bookCoverView = (BookCoverView) baseRecyclerViewRootViewHolder.view(R.id.book_cover_view);
        BookCoverView.u(bookCoverView, hallBookBean, false, false, 0, 14);
        bookCoverView.w(hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
        int i5 = i2;
        goa.n(new ko2(this, baseRecyclerViewRootViewHolder, ff4Var, i5, i4, str, hallBookBean), baseRecyclerViewRootViewHolder.itemView);
        try {
            ExecutorService executorService = od8.a;
            od8.b(PvPage.Discover, i4, str, this.b, new wb(ff4Var, i5, i4, str), 16);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void h(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, kg4 kg4Var) {
        int i2 = this.a;
        baseRecyclerViewRootViewHolder.getClass();
        kg4Var.getClass();
        switch (i2) {
            case 2:
                TextView textView = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_shelf_name);
                String bookshelf_name = kg4Var.b.getBookshelf_name();
                textView.setText(bookshelf_name != null ? bookshelf_name : "");
                c(baseRecyclerViewRootViewHolder, kg4Var);
                a((RecyclerView) baseRecyclerViewRootViewHolder.view(R.id.rv_books), kg4Var);
                break;
            default:
                TextView textView2 = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_shelf_name);
                String bookshelf_name2 = kg4Var.b.getBookshelf_name();
                textView2.setText(bookshelf_name2 != null ? bookshelf_name2 : "");
                d(baseRecyclerViewRootViewHolder, kg4Var);
                b((RecyclerView) baseRecyclerViewRootViewHolder.view(R.id.rv_books), kg4Var);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public void onBindViewHolder(c0 c0Var, Object obj, List list) {
        switch (this.a) {
            case 2:
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder = (BaseRecyclerViewRootViewHolder) c0Var;
                kg4 kg4Var = (kg4) obj;
                baseRecyclerViewRootViewHolder.getClass();
                kg4Var.getClass();
                list.getClass();
                if (!list.isEmpty()) {
                    c(baseRecyclerViewRootViewHolder, kg4Var);
                    a((RecyclerView) baseRecyclerViewRootViewHolder.view(R.id.rv_books), kg4Var);
                } else {
                    super.onBindViewHolder(baseRecyclerViewRootViewHolder, kg4Var, list);
                }
                break;
            case 3:
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder2 = (BaseRecyclerViewRootViewHolder) c0Var;
                kg4 kg4Var2 = (kg4) obj;
                baseRecyclerViewRootViewHolder2.getClass();
                kg4Var2.getClass();
                list.getClass();
                if (!list.isEmpty()) {
                    d(baseRecyclerViewRootViewHolder2, kg4Var2);
                    b((RecyclerView) baseRecyclerViewRootViewHolder2.view(R.id.rv_books), kg4Var2);
                } else {
                    super.onBindViewHolder(baseRecyclerViewRootViewHolder2, kg4Var2, list);
                }
                break;
            default:
                super.onBindViewHolder(c0Var, obj, list);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public BaseRecyclerViewRootViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i2 = this.a;
        c cVar = this.c;
        ds5 ds5Var = this.b;
        switch (i2) {
            case 0:
                layoutInflater.getClass();
                viewGroup.getClass();
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
                View view = baseRecyclerViewRootViewHolderOnCreateViewHolder.itemView;
                view.getClass();
                u8b.t(view);
                RecyclerView recyclerView = (RecyclerView) baseRecyclerViewRootViewHolderOnCreateViewHolder.view(R.id.rv_books);
                do2 do2Var = new do2(ds5Var, R.layout.item_hall_base_book_v2_layout, cVar, true);
                eo2 eo2Var = new eo2(ds5Var, 4, R.layout.item_hall_base_view_all_v2);
                cVar.getClass();
                co2 co2Var = new co2();
                co2Var.l = cVar;
                co2Var.register(HallBookBean.class, (ItemViewDelegate) do2Var);
                co2Var.register(xf4.class, (ItemViewDelegate) eo2Var);
                recyclerView.setItemAnimator(null);
                recyclerView.setNestedScrollingEnabled(false);
                recyclerView.setHasFixedSize(true);
                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
                recyclerView.addItemDecoration(new ql9(0, 0, z69.a(4.0f), 0, 0, 0, null, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE));
                recyclerView.setAdapter(co2Var);
                new r2b(ji1.x() ? 8388613 : 8388611).attachToRecyclerView(recyclerView);
                recyclerView.setTag(R.id.key_tag_over_scroll, bh7.O(recyclerView));
                return baseRecyclerViewRootViewHolderOnCreateViewHolder;
            case 1:
            default:
                return super.onCreateViewHolder(layoutInflater, viewGroup);
            case 2:
                layoutInflater.getClass();
                viewGroup.getClass();
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolderOnCreateViewHolder2 = super.onCreateViewHolder(layoutInflater, viewGroup);
                View view2 = baseRecyclerViewRootViewHolderOnCreateViewHolder2.itemView;
                view2.getClass();
                u8b.t(view2);
                RecyclerView recyclerView2 = (RecyclerView) baseRecyclerViewRootViewHolderOnCreateViewHolder2.view(R.id.rv_books);
                cu2 cu2Var = new cu2(ds5Var, R.layout.item_hall_today_update_book_v2_layout, cVar, false);
                du2 du2Var = new du2(ds5Var, 4, R.layout.item_hall_today_update_view_all_v2);
                bu2 bu2Var = new bu2();
                bu2Var.l = cVar;
                bu2Var.register(HallBookBean.class, (ItemViewDelegate) cu2Var);
                bu2Var.register(xf4.class, (ItemViewDelegate) du2Var);
                recyclerView2.setItemAnimator(null);
                recyclerView2.setNestedScrollingEnabled(false);
                recyclerView2.setHasFixedSize(true);
                recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext(), 0, false));
                recyclerView2.addItemDecoration(new ql9(0, 0, z69.a(4.0f), 0, 0, 0, null, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE));
                recyclerView2.setAdapter(bu2Var);
                new r2b(ji1.x() ? 8388613 : 8388611).attachToRecyclerView(recyclerView2);
                recyclerView2.setTag(R.id.key_tag_over_scroll, bh7.O(recyclerView2));
                return baseRecyclerViewRootViewHolderOnCreateViewHolder2;
            case 3:
                layoutInflater.getClass();
                viewGroup.getClass();
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolderOnCreateViewHolder3 = super.onCreateViewHolder(layoutInflater, viewGroup);
                View view3 = baseRecyclerViewRootViewHolderOnCreateViewHolder3.itemView;
                view3.getClass();
                u8b.t(view3);
                RecyclerView recyclerView3 = (RecyclerView) baseRecyclerViewRootViewHolderOnCreateViewHolder3.view(R.id.rv_books);
                int iA = z69.a(136.0f);
                fu2 fu2Var = new fu2(iA, ds5Var, cVar);
                gu2 gu2Var = new gu2(ds5Var, iA);
                cVar.getClass();
                eu2 eu2Var = new eu2();
                eu2Var.l = cVar;
                eu2Var.register(HallBookBean.class, (ItemViewDelegate) fu2Var);
                eu2Var.register(xf4.class, (ItemViewDelegate) gu2Var);
                recyclerView3.setItemAnimator(null);
                recyclerView3.setNestedScrollingEnabled(false);
                recyclerView3.setHasFixedSize(true);
                recyclerView3.setLayoutManager(new LinearLayoutManager(recyclerView3.getContext(), 0, false));
                recyclerView3.addItemDecoration(new ql9(0, 0, z69.a(5.0f), 0, z69.a(16.0f), z69.a(16.0f), null, 75));
                recyclerView3.setAdapter(eu2Var);
                new r2b(ji1.x() ? 8388613 : 8388611).attachToRecyclerView(recyclerView3);
                recyclerView3.setTag(R.id.key_tag_over_scroll, bh7.O(recyclerView3));
                return baseRecyclerViewRootViewHolderOnCreateViewHolder3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo2(ds5 ds5Var, b bVar) {
        super(ds5Var, R.layout.item_category_filter_book_v2);
        this.a = 1;
        bVar.getClass();
        this.b = ds5Var;
        this.c = bVar;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        switch (this.a) {
            case 0:
                f((BaseRecyclerViewRootViewHolder) c0Var, (wd4) obj);
                break;
            case 1:
                g((BaseRecyclerViewRootViewHolder) c0Var, (ff4) obj);
                break;
            case 2:
                h((BaseRecyclerViewRootViewHolder) c0Var, (kg4) obj);
                break;
            default:
                h((BaseRecyclerViewRootViewHolder) c0Var, (kg4) obj);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding
    public final /* bridge */ /* synthetic */ void onBindViewHolder(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, Object obj) {
        switch (this.a) {
            case 0:
                f(baseRecyclerViewRootViewHolder, (wd4) obj);
                break;
            case 1:
                g(baseRecyclerViewRootViewHolder, (ff4) obj);
                break;
            case 2:
                h(baseRecyclerViewRootViewHolder, (kg4) obj);
                break;
            default:
                h(baseRecyclerViewRootViewHolder, (kg4) obj);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public /* bridge */ /* synthetic */ c0 onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        switch (this.a) {
            case 0:
                return onCreateViewHolder(layoutInflater, viewGroup);
            case 1:
            default:
                return super.onCreateViewHolder(layoutInflater, viewGroup);
            case 2:
                return onCreateViewHolder(layoutInflater, viewGroup);
            case 3:
                return onCreateViewHolder(layoutInflater, viewGroup);
        }
    }
}
