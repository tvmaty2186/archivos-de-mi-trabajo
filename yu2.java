package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.s;
import androidx.recyclerview.widget.v;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.base.multitype.SupperMultiViewBinder;
import com.newleaf.app.android.victor.database.NoticeSubscribeEntity;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.notice.a;
import com.newleaf.app.android.victor.view.bannertextview.TextBannerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yu2 extends SupperMultiViewBinder {
    public final ds5 a;
    public final int b;
    public final c c;
    public final boolean d;
    public final boolean e;
    public tp8 f;
    public tp8 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public tp8 f4659h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public tp8 f4660i;
    public final LinkedHashSet j;
    public boolean k;
    public final HashMap l;
    public final xu2 m;

    public yu2(ds5 ds5Var, int i2, c cVar, boolean z) {
        super(ds5Var);
        this.a = ds5Var;
        this.b = i2;
        this.c = cVar;
        this.d = true;
        this.e = z;
        this.j = new LinkedHashSet();
        this.l = new HashMap();
        this.m = new xu2(this, 0);
        ds5Var.getLifecycle().a(new ge0(this, 1));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    public static int c(HallBookBean hallBookBean) {
        boolean z;
        Lazy lazy = a.d;
        a aVarS = ofa.s();
        String book_id = hallBookBean.getBook_id();
        if (book_id == null) {
            book_id = "";
        }
        NoticeSubscribeEntity noticeSubscribeEntityC = aVarS.c(book_id);
        Lazy lazy2 = bia.b;
        bia biaVarU = bh7.u();
        if (noticeSubscribeEntityC != null) {
            z = noticeSubscribeEntityC.getRemindStatus() == 1;
        }
        int couponStatus = noticeSubscribeEntityC != null ? noticeSubscribeEntityC.getCouponStatus() : 0;
        biaVarU.getClass();
        return bia.d(couponStatus, z);
    }

    public static void e(RecyclerView recyclerView) {
        goa.m(goa.e(16.0f), recyclerView);
        recyclerView.clearOnScrollListeners();
        recyclerView.setOnFlingListener(null);
        recyclerView.setItemAnimator(null);
        recyclerView.setNestedScrollingEnabled(false);
        Object tag = recyclerView.getTag(R.id.key_tag_decoration);
        if (tag == null || !(tag instanceof s)) {
            return;
        }
        recyclerView.removeItemDecoration((s) tag);
    }

    public final Drawable a(int i2, Context context) {
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.l;
        Drawable.ConstantState constantState = (Drawable.ConstantState) map.get(numValueOf);
        if (constantState == null) {
            Drawable drawableP = jx6.p(context, i2);
            if (drawableP == null || (constantState = drawableP.getConstantState()) == null) {
                return null;
            }
            map.put(Integer.valueOf(i2), constantState);
        }
        return constantState.newDrawable(context.getResources());
    }

    public final void b(RecyclerView recyclerView) {
        LinkedHashSet linkedHashSet = this.j;
        linkedHashSet.remove(recyclerView);
        if (linkedHashSet.isEmpty() && this.k) {
            Lazy lazy = bia.b;
            bh7.u().e(this.m);
            this.k = false;
        }
    }

    public final void d(pu2 pu2Var) {
        RecyclerView recyclerView = pu2Var.g;
        e(recyclerView);
        int iA = z69.a(144.0f);
        c cVar = this.c;
        ho2 ho2Var = new ho2(cVar);
        ds5 ds5Var = this.a;
        ho2Var.register(xf4.class, (ItemViewDelegate) new wu2(ds5Var, iA));
        ho2Var.register(HallBookBean.class, (ItemViewDelegate) new qu2(iA, ds5Var, cVar));
        r2b r2bVar = new r2b(8388611);
        int iA2 = z69.a(8.0f);
        int i2 = ji1.x() ? iA2 : 0;
        if (ji1.x()) {
            iA2 = 0;
        }
        rl9 rl9Var = new rl9(i2, 0, iA2, 0);
        recyclerView.setTag(R.id.key_tag_decoration, rl9Var);
        recyclerView.addItemDecoration(rl9Var);
        tp8 tp8VarN = this.f;
        if (tp8VarN == null) {
            tp8VarN = hya.N(ho2Var, new Pair(xf4.class, 2), new Pair(HallBookBean.class, 8));
            this.f = tp8VarN;
        }
        recyclerView.setRecycledViewPool(tp8VarN);
        recyclerView.setAdapter(ho2Var);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setHasFixedSize(true);
        pu2Var.c.setTag(R.id.key_tag_over_scroll, bh7.O(recyclerView));
        r2bVar.attachToRecyclerView(recyclerView);
    }

    public final void f(o95 o95Var, int i2) {
        TextBannerView textBannerView = o95Var.w;
        FrameLayout frameLayout = o95Var.r;
        Context context = textBannerView.getContext();
        switch (i2) {
            case 1:
                frameLayout.setSelected(false);
                textBannerView.a(cd1.k(context.getString(R.string.remind_me)), cd1.k(a(R.drawable.icon_notification, context)));
                break;
            case 2:
            case 3:
            case 4:
                frameLayout.setSelected(false);
                textBannerView.a(cd1.k(context.getString(R.string.remind_me), context.getString(R.string.subscribe_get_conpons)), cd1.k(a(R.drawable.icon_notification, context), a(R.drawable.icon_tailer_subscribe_coupon, context)));
                break;
            case 5:
                frameLayout.setSelected(true);
                textBannerView.a(cd1.k(context.getString(R.string.notice_reserved)), cd1.k(a(R.drawable.icon_already_reminder, context)));
                break;
            case 6:
                frameLayout.setSelected(true);
                textBannerView.a(cd1.k(context.getString(R.string.coupon_get_tomorrow)), cd1.k(a(R.drawable.icon_tailer_subscribe_coupon, context)));
                break;
            case 7:
                frameLayout.setSelected(true);
                textBannerView.a(cd1.k(context.getString(R.string.done_text)), cd1.k(a(R.drawable.icon_tailer_subscribe_coupon, context)));
                break;
            case 8:
                frameLayout.setSelected(true);
                textBannerView.a(cd1.k(context.getString(R.string.subscribe_get_conpons)), cd1.k(a(R.drawable.icon_tailer_subscribe_coupon, context)));
                break;
        }
    }

    public final void g(RecyclerView recyclerView, int i2, int i3) {
        c0 c0VarFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i2);
        if (c0VarFindViewHolderForAdapterPosition instanceof QuickMultiTypeViewHolder.Holder) {
            QuickMultiTypeViewHolder.Holder holder = (QuickMultiTypeViewHolder.Holder) c0VarFindViewHolderForAdapterPosition;
            if (holder.getDataBinding() instanceof o95) {
                w7b dataBinding = holder.getDataBinding();
                dataBinding.getClass();
                f((o95) dataBinding, i3);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj) {
        List books;
        int i2;
        int iE;
        int size;
        ArrayList<HallBookBean> books2;
        HallBookShelf hallBookShelf;
        ArrayList<HallBookBean> books3;
        Object[] objArr;
        pu2 pu2Var = (pu2) c0Var;
        pu2Var.getClass();
        RecyclerView recyclerView = pu2Var.g;
        FrameLayout frameLayout = pu2Var.f;
        TextView textView = pu2Var.d;
        int i3 = 1;
        int i4 = 0;
        if ((obj instanceof mg4) && (books3 = (hallBookShelf = ((le0) obj).b).getBooks()) != null) {
            Iterator<HallBookBean> it = books3.iterator();
            it.getClass();
            while (true) {
                if (!it.hasNext()) {
                    objArr = false;
                    break;
                }
                HallBookBean next = it.next();
                next.getClass();
                if (next.getGet_coupon_status() != 0) {
                    objArr = true;
                    break;
                }
            }
            TextView textView2 = pu2Var.e;
            if (objArr == true) {
                textView2.setVisibility(0);
                Locale locale = Locale.ENGLISH;
                String string = textView2.getContext().getString(R.string.trailer_claim_coupons_every_day);
                string.getClass();
                textView2.setText(String.format(locale, string, Arrays.copyOf(new Object[]{Integer.valueOf(hallBookShelf.getGet_free_coupon_days_before())}, 1)));
            } else {
                textView2.setVisibility(8);
            }
        }
        if (obj instanceof le0) {
            int i5 = this.c.n;
            le0 le0Var = (le0) obj;
            HallBookShelf hallBookShelf2 = le0Var.b;
            if (hallBookShelf2.getOpenSeeAll() == 1) {
                String strF = dv9.f(hallBookShelf2.getBs_id(), "#view_all");
                HashMap map = c.A;
                if (!map.containsKey(strF)) {
                    com.newleaf.app.android.victor.report.kissreport.c.q1(lt8.a, null, null, "view_all", null, null, 0, hallBookShelf2.getBs_id(), 187);
                    map.put(strF, "");
                }
                ArrayList<HallBookBean> books4 = hallBookShelf2.getBooks();
                if ((books4 != null ? books4.size() : 0) > 0) {
                    goa.s(frameLayout);
                } else {
                    goa.i(frameLayout);
                }
                goa.n(new qb(pu2Var, le0Var, i5, this, 3), frameLayout);
                Object tag = pu2Var.itemView.getTag(R.id.key_tag_over_scroll);
                uk4 uk4Var = tag instanceof uk4 ? (uk4) tag : null;
                if (uk4Var != null) {
                    uk4Var.g = new z32(le0Var, i5, this, i3);
                }
            } else {
                Object tag2 = pu2Var.itemView.getTag(R.id.key_tag_over_scroll);
                uk4 uk4Var2 = tag2 instanceof uk4 ? (uk4) tag2 : null;
                if (uk4Var2 != null) {
                    uk4Var2.b();
                }
                goa.i(frameLayout);
            }
            String bookshelf_name = hallBookShelf2.getBookshelf_name();
            if (bookshelf_name == null || bookshelf_name.length() == 0 || (books2 = hallBookShelf2.getBooks()) == null || books2.isEmpty()) {
                textView.setText("");
                textView.setVisibility(8);
                goa.u(0, recyclerView);
            } else {
                String bookshelf_name2 = hallBookShelf2.getBookshelf_name();
                textView.setText(bookshelf_name2 != null ? bookshelf_name2 : "");
                textView.setVisibility(0);
                goa.u(z69.a(8.0f), recyclerView);
            }
            q adapter = recyclerView.getAdapter();
            ho2 ho2Var = adapter instanceof ho2 ? (ho2) adapter : null;
            if (ho2Var == null) {
                return;
            }
            c cVar = ho2Var.l;
            int ui_style = hallBookShelf2.getUi_style();
            if (ui_style == 1 || ui_style == 2) {
                if (hallBookShelf2.getOpenSeeAll() == 1) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList<HallBookBean> books5 = hallBookShelf2.getBooks();
                    if (books5 != null) {
                        arrayList.addAll(books5);
                    }
                    ArrayList<HallBookBean> books6 = hallBookShelf2.getBooks();
                    if (books6 != null && (!books6.isEmpty())) {
                        arrayList.add(new xf4(hallBookShelf2, le0Var.c, cVar != null ? Integer.valueOf(cVar.n) : null, cVar != null ? cVar.l : null, this.d));
                    }
                    books = arrayList;
                } else {
                    books = hallBookShelf2.getBooks();
                    if (books == null) {
                        books = EmptyList.INSTANCE;
                    }
                }
            } else if (ui_style != 9) {
                books = hallBookShelf2.getBooks();
                if (books == null) {
                    books = EmptyList.INSTANCE;
                }
            } else {
                v layoutManager = recyclerView.getLayoutManager();
                GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
                if (gridLayoutManager == null) {
                    i3 = 0;
                } else {
                    int iE2 = hf4.e();
                    if (gridLayoutManager.b != iE2) {
                        gridLayoutManager.I(iE2);
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    Pair pairA = hf4.a();
                    Object tag3 = recyclerView.getTag(R.id.key_tag_hall_new_grid_item_size);
                    if (tag3 == null) {
                        recyclerView.setTag(R.id.key_tag_hall_new_grid_item_size, pairA);
                    } else if (!tag3.equals(pairA)) {
                        recyclerView.setTag(R.id.key_tag_hall_new_grid_item_size, pairA);
                    }
                    i3 = i2;
                }
                books = hallBookShelf2.getBooks();
                boolean z = le0Var.e;
                if (books == null || books.isEmpty()) {
                    books = EmptyList.INSTANCE;
                } else if (!z && books.size() > (iE = hf4.e()) && (size = books.size() % iE) != 0) {
                    books = CollectionsKt.q0(books.subList(0, books.size() - size));
                }
                i4 = i3;
            }
            ho2Var.b(le0Var);
            int ui_style2 = hallBookShelf2.getUi_style();
            if (ui_style2 == 2 || ui_style2 == 6) {
                hya.s0(ho2Var, books);
            } else {
                hya.r0(ho2Var, books);
            }
            if (i4 != 0) {
                ho2Var.notifyDataSetChanged();
                recyclerView.requestLayout();
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final c0 onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        ConcurrentHashMap concurrentHashMap = z58.a;
        View viewB = z58.b(R.layout.view_common_hall_shelf_layout, viewGroup, layoutInflater.getContext());
        if (viewB == null) {
            viewB = layoutInflater.inflate(R.layout.view_common_hall_shelf_layout, viewGroup, false);
        }
        viewB.getClass();
        pu2 pu2Var = new pu2(viewB);
        u8b.t(viewB);
        int i2 = this.b;
        if (i2 == 1) {
            d(pu2Var);
            return pu2Var;
        }
        c cVar = this.c;
        ds5 ds5Var = this.a;
        RecyclerView recyclerView = pu2Var.g;
        if (i2 == 2) {
            e(recyclerView);
            int iA = z69.a(144.0f);
            ho2 ho2Var = new ho2(cVar);
            ho2Var.register(xf4.class, (ItemViewDelegate) new wu2(ds5Var, iA));
            ho2Var.register(HallBookBean.class, (ItemViewDelegate) new tu2(iA, ds5Var, cVar));
            r2b r2bVar = new r2b(8388611);
            int iA2 = z69.a(8.0f);
            int i3 = ji1.x() ? iA2 : 0;
            if (ji1.x()) {
                iA2 = 0;
            }
            rl9 rl9Var = new rl9(i3, 0, iA2, 0);
            recyclerView.setTag(R.id.key_tag_decoration, rl9Var);
            recyclerView.addItemDecoration(rl9Var);
            tp8 tp8VarN = this.g;
            if (tp8VarN == null) {
                tp8VarN = hya.N(ho2Var, new Pair(xf4.class, 2), new Pair(HallBookBean.class, 8));
                this.g = tp8VarN;
            }
            recyclerView.setRecycledViewPool(tp8VarN);
            recyclerView.setAdapter(ho2Var);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            recyclerView.setHasFixedSize(true);
            pu2Var.c.setTag(R.id.key_tag_over_scroll, bh7.O(recyclerView));
            r2bVar.attachToRecyclerView(recyclerView);
            return pu2Var;
        }
        if (i2 == 4) {
            e(recyclerView);
            ho2 ho2Var2 = new ho2();
            ho2Var2.register(HallBookBean.class, (ItemViewDelegate) new ru2(ds5Var, R.layout.item_hall_grid_type_small_layout, cVar, true));
            int iA3 = z69.a(105.0f);
            int iA4 = z69.a(12.0f);
            int iA5 = z69.a(18.0f);
            int i4 = z69.i() / (iA3 + iA4);
            int i5 = ji1.x() ? iA4 : 0;
            if (ji1.x()) {
                iA4 = 0;
            }
            rl9 rl9Var2 = new rl9(i5, 0, iA4, iA5);
            recyclerView.setTag(R.id.key_tag_decoration, rl9Var2);
            recyclerView.addItemDecoration(rl9Var2);
            tp8 tp8VarN2 = this.f4659h;
            if (tp8VarN2 == null) {
                tp8VarN2 = hya.N(ho2Var2, new Pair(HallBookBean.class, 10));
                this.f4659h = tp8VarN2;
            }
            recyclerView.setRecycledViewPool(tp8VarN2);
            recyclerView.setAdapter(ho2Var2);
            recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), i4, 0));
            return pu2Var;
        }
        if (i2 == 5) {
            e(recyclerView);
            ho2 ho2Var3 = new ho2();
            ho2Var3.register(HallBookBean.class, (ItemViewDelegate) new vu2(this, ds5Var, cVar));
            sb4 sb4Var = new sb4(ji1.x() ? 8388613 : 8388611);
            rl9 rl9Var3 = new rl9(ji1.x() ? z69.a(15.0f) : 0, 0, ji1.x() ? 0 : z69.a(15.0f), 0);
            recyclerView.setTag(R.id.key_tag_decoration, rl9Var3);
            recyclerView.addItemDecoration(rl9Var3);
            recyclerView.setAdapter(ho2Var3);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            recyclerView.setHasFixedSize(true);
            bh7.O(recyclerView);
            sb4Var.attachToRecyclerView(recyclerView);
            return pu2Var;
        }
        if (i2 != 9) {
            d(pu2Var);
            return pu2Var;
        }
        e(recyclerView);
        goa.m(0, recyclerView);
        recyclerView.setPadding(0, 0, 0, 0);
        boolean z = this.e;
        int i6 = z ? R.layout.item_hall_grid_type_layout_v2 : R.layout.item_hall_grid_type_layout_new;
        ho2 ho2Var4 = new ho2();
        ho2Var4.register(HallBookBean.class, (ItemViewDelegate) new su2(i6, ho2Var4, this, this.a, this.c));
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), hf4.e(), 0));
        nl9 nl9Var = z ? new nl9(goa.e(4.0f), goa.e(8.0f), goa.e(4.0f), 0) : new nl9(goa.e(5.0f), goa.e(16.0f), goa.e(12.0f), 0);
        recyclerView.setTag(R.id.key_tag_decoration, nl9Var);
        recyclerView.addItemDecoration(nl9Var);
        tp8 tp8VarN3 = this.f4660i;
        if (tp8VarN3 == null) {
            tp8VarN3 = hya.N(ho2Var4, new Pair(HallBookBean.class, 12));
            this.f4660i = tp8VarN3;
        }
        recyclerView.setRecycledViewPool(tp8VarN3);
        recyclerView.setAdapter(ho2Var4);
        return pu2Var;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onViewAttachedToWindow(c0 c0Var) {
        pu2 pu2Var = (pu2) c0Var;
        pu2Var.getClass();
        super.onViewAttachedToWindow(pu2Var);
        if (this.b == 5) {
            RecyclerView recyclerView = pu2Var.g;
            this.j.add(recyclerView);
            if (!this.k) {
                Lazy lazy = bia.b;
                bh7.u().a(this.m);
                this.k = true;
            }
            recyclerView.post(new ld2(3, this, recyclerView));
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onViewDetachedFromWindow(c0 c0Var) {
        pu2 pu2Var = (pu2) c0Var;
        pu2Var.getClass();
        if (this.b == 5) {
            b(pu2Var.g);
        }
        super.onViewDetachedFromWindow(pu2Var);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onViewRecycled(c0 c0Var) {
        pu2 pu2Var = (pu2) c0Var;
        pu2Var.getClass();
        if (this.b == 5) {
            b(pu2Var.g);
        }
        super.onViewRecycled(pu2Var);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        pu2 pu2Var = (pu2) c0Var;
        pu2Var.getClass();
        list.getClass();
        try {
            super.onBindViewHolder(pu2Var, obj, list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
