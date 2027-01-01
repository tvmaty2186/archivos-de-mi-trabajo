package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.s;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.discover.f;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ev2 extends QuickMultiTypeViewHolder2 {
    public final ds5 a;
    public final c b;
    public final uf4 c;
    public tp8 d;

    public ev2(ds5 ds5Var, c cVar) {
        super(ds5Var, 4, R.layout.view_item_hall_watch_history_group_layout);
        this.a = ds5Var;
        this.b = cVar;
        this.c = new uf4();
    }

    public static final void a(ev2 ev2Var, Context context, int i2, HallBookBean hallBookBean, ho2 ho2Var) {
        c cVar = ev2Var.b;
        int i3 = cVar.n;
        String strS = cVar.s();
        int i4 = ho2Var != null ? ho2Var.k : -1;
        int iA = ho2Var != null ? ho2Var.a() : -1;
        String strK = ji1.k(ho2Var != null ? ho2Var.j + 1 : -1, iA, i2 + 1, String.valueOf(i3));
        com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
        boolean z = true;
        String book_id = hallBookBean.getBook_id();
        String t_book_id = hallBookBean.getT_book_id();
        if (hallBookBean.getBook_type() != 2) {
            z = false;
        }
        boolean z2 = z;
        BookMarkInfo book_mark = hallBookBean.getBook_mark();
        int i5 = i4;
        com.newleaf.app.android.victor.report.kissreport.c.j(cVar2, "discover", book_id, null, null, iA, 0, t_book_id, null, strK, z2, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, hallBookBean.getReport(), null, null, i5, i3, strS, 12428);
        a.f(context, hallBookBean.getBook_id(), hallBookBean.getBook_type(), "", null, "discover", false, iA, strK, hallBookBean.getStart_play(), null, null, hallBookBean.getReport(), false, i5, i3, strS, null, null, null, null, false, false, 535017816);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, tg4 tg4Var) {
        holder.getClass();
        tg4Var.getClass();
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = ((z9b) holder.getDataBinding()).q;
        recyclerViewAtViewPager2.getClass();
        c(recyclerViewAtViewPager2, tg4Var);
        q adapter = ((z9b) holder.getDataBinding()).q.getAdapter();
        ho2 ho2Var = adapter instanceof ho2 ? (ho2) adapter : null;
        if (ho2Var != null) {
            ho2Var.b(tg4Var);
        }
    }

    public final void c(RecyclerViewAtViewPager2 recyclerViewAtViewPager2, tg4 tg4Var) {
        q adapter = recyclerViewAtViewPager2.getAdapter();
        ho2 ho2Var = adapter instanceof ho2 ? (ho2) adapter : null;
        if (ho2Var != null) {
            ArrayList arrayList = new ArrayList();
            HallBookShelf hallBookShelf = tg4Var.b;
            ArrayList<HallBookBean> books = hallBookShelf != null ? hallBookShelf.getBooks() : null;
            if (books != null && !books.isEmpty()) {
                arrayList.addAll(books);
                arrayList.add(this.c);
            }
            if (!hya.r0(ho2Var, arrayList) || arrayList.isEmpty()) {
                return;
            }
            recyclerViewAtViewPager2.scrollToPosition(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        tg4 tg4Var = (tg4) obj;
        holder.getClass();
        tg4Var.getClass();
        list.getClass();
        try {
            if (list.isEmpty()) {
                super.onBindViewHolder(holder, tg4Var, list);
                return;
            }
            RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = ((z9b) holder.getDataBinding()).q;
            recyclerViewAtViewPager2.getClass();
            c(recyclerViewAtViewPager2, tg4Var);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        View view = ((z9b) holderOnCreateViewHolder.getDataBinding()).d;
        view.getClass();
        u8b.t(view);
        z9b z9bVar = (z9b) holderOnCreateViewHolder.getDataBinding();
        ds5 ds5Var = this.a;
        try {
            RecyclerView recyclerView = z9bVar.q;
            recyclerView.getClass();
            recyclerView.clearOnScrollListeners();
            recyclerView.setOnFlingListener(null);
            recyclerView.setItemAnimator(null);
            recyclerView.setNestedScrollingEnabled(false);
            recyclerView.setHasFixedSize(true);
            Object tag = recyclerView.getTag(R.id.key_tag_decoration);
            if (tag != null && (tag instanceof s)) {
                recyclerView.removeItemDecoration((s) tag);
            }
            f fVar = new f(this, ds5Var);
            jq2 jq2Var = new jq2(ds5Var, R.layout.item_hall_watch_history_view_all_layout, 3);
            ho2 ho2Var = new ho2();
            ho2Var.register(HallBookBean.class, (ItemViewDelegate) fVar);
            ho2Var.register(uf4.class, (ItemViewDelegate) jq2Var);
            tp8 tp8VarN = this.d;
            if (tp8VarN == null) {
                tp8VarN = hya.N(ho2Var, new Pair(HallBookBean.class, 8), new Pair(uf4.class, 2));
                this.d = tp8VarN;
            }
            recyclerView.setRecycledViewPool(tp8VarN);
            boolean z = z69.c;
            RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = z9bVar.q;
            if (z) {
                recyclerViewAtViewPager2.getClass();
                goa.r(recyclerViewAtViewPager2, Integer.valueOf(ji1.x() ? 0 : goa.e(16.0f)), null, Integer.valueOf(ji1.x() ? goa.e(16.0f) : 0), null, 10);
                lb0.Y(recyclerView, new ql9(0, 0, z69.a(8.0f), 0, 0, z69.a(16.0f), null, 91));
                new pw9(ji1.x() ? 8388613 : 8388611).attachToRecyclerView(recyclerView);
            } else {
                recyclerViewAtViewPager2.getClass();
                goa.r(recyclerViewAtViewPager2, null, null, null, null, 15);
                lb0.Y(recyclerView, new ql9(z69.a(4.0f), 0, z69.a(4.0f), 0, z69.a(16.0f), z69.a(16.0f), null, 74));
                new cv2().attachToRecyclerView(recyclerView);
            }
            recyclerView.setAdapter(ho2Var);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            bh7.O(recyclerView).g = new l52(z9bVar, 10);
            return holderOnCreateViewHolder;
        } catch (Exception e) {
            e.printStackTrace();
            return holderOnCreateViewHolder;
        }
    }
}
