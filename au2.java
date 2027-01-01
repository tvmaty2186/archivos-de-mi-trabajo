package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.discover.viewmodel.a;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.hall.discover.viewmodel.d;
import com.newleaf.app.android.victor.hall.discover.viewmodel.e;
import com.newleaf.app.android.victor.hall.discover.viewmodel.f;
import com.newleaf.app.android.victor.hall.discover.viewmodel.g;
import com.newleaf.app.android.victor.hall.discover.viewmodel.h;
import com.newleaf.app.android.victor.hall.discover.viewmodel.i;
import com.newleaf.app.android.victor.hall.discover.viewmodel.j;
import java.util.ArrayList;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class au2 extends QuickMultiTypeViewHolderNoBinding {
    public final c a;
    public final w b;
    public final boolean c;
    public tp8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au2(ds5 ds5Var, c cVar, w wVar, boolean z) {
        super(ds5Var, R.layout.view_common_hall_shelf_layout);
        wVar.getClass();
        this.a = cVar;
        this.b = wVar;
        this.c = z;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, ig4 ig4Var) {
        ArrayList<HallBookBean> books;
        baseRecyclerViewRootViewHolder.getClass();
        ig4Var.getClass();
        HallBookShelf hallBookShelf = ig4Var.b;
        TextView textView = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_shelf_name);
        RecyclerView recyclerView = (RecyclerView) baseRecyclerViewRootViewHolder.view(R.id.rlv_list);
        String bookshelf_name = hallBookShelf != null ? hallBookShelf.getBookshelf_name() : null;
        if (bookshelf_name == null || bookshelf_name.length() == 0) {
            textView.setVisibility(8);
            goa.u(0, recyclerView);
        } else {
            String bookshelf_name2 = hallBookShelf != null ? hallBookShelf.getBookshelf_name() : null;
            if (bookshelf_name2 == null) {
                bookshelf_name2 = "";
            }
            textView.setText(bookshelf_name2);
            textView.setVisibility(0);
            goa.u(z69.a(8.0f), recyclerView);
        }
        ArrayList arrayList = new ArrayList();
        if (hallBookShelf != null && (books = hallBookShelf.getBooks()) != null) {
            int size = books.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                HallBookBean hallBookBean = books.get(i3);
                int i4 = i3 + 1;
                int i5 = i2 + 1;
                if (i2 < 0) {
                    cd1.n();
                    throw null;
                }
                HallBookBean hallBookBean2 = hallBookBean;
                a aVar = ip2.a;
                int bs_id = hallBookShelf.getBs_id();
                int i6 = ig4Var.c;
                String strValueOf = String.valueOf(this.a.n);
                String bookshelf_name3 = hallBookShelf.getBookshelf_name();
                if (bookshelf_name3 == null) {
                    bookshelf_name3 = "";
                }
                arrayList.add(a.u(i2, hallBookBean2, bs_id, i6, strValueOf, bookshelf_name3, hallBookShelf.getUi_style(), hallBookShelf.getRule_style(), hallBookShelf.getBatchId(), hallBookShelf.getDisplay_play_num(), hallBookShelf.getDisplay_episode_num(), 0));
                i3 = i4;
                i2 = i5;
            }
        }
        q adapter = recyclerView.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            hya.r0(observableListMultiTypeAdapter, arrayList);
        }
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null || marginLayoutParams.leftMargin == 0) {
            return;
        }
        marginLayoutParams.leftMargin = 0;
        recyclerView.setLayoutParams(marginLayoutParams);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final BaseRecyclerViewRootViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        View view = baseRecyclerViewRootViewHolderOnCreateViewHolder.itemView;
        view.getClass();
        u8b.t(view);
        RecyclerView recyclerView = (RecyclerView) baseRecyclerViewRootViewHolderOnCreateViewHolder.view(R.id.rlv_list);
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(hf4.g());
        recyclerView.setItemAnimator(null);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(staggeredGridLayoutManager);
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        ds5 mLifecycleOwner = getMLifecycleOwner();
        c cVar = this.a;
        observableListMultiTypeAdapter.register(bg4.class, (ItemViewDelegate) new qs2(mLifecycleOwner, cVar));
        w wVar = this.b;
        boolean z = this.c;
        if (z) {
            observableListMultiTypeAdapter.register(e.class, (ItemViewDelegate) new us2(getMLifecycleOwner(), cVar));
            observableListMultiTypeAdapter.register(d.class, (ItemViewDelegate) new com.newleaf.app.android.victor.hall.discover.d(getMLifecycleOwner(), cVar));
            observableListMultiTypeAdapter.register(hg4.class, (ItemViewDelegate) new mt2(getMLifecycleOwner(), cVar));
            observableListMultiTypeAdapter.register(gg4.class, (ItemViewDelegate) new jt2(1, getMLifecycleOwner(), cVar));
            observableListMultiTypeAdapter.register(g.class, (ItemViewDelegate) new or2(1, getMLifecycleOwner(), cVar));
            observableListMultiTypeAdapter.register(h.class, (ItemViewDelegate) new ft2(getMLifecycleOwner(), cVar));
            observableListMultiTypeAdapter.register(f.class, (ItemViewDelegate) new zs2(getMLifecycleOwner(), cVar));
            observableListMultiTypeAdapter.register(jg4.class, (ItemViewDelegate) new ut2(getMLifecycleOwner(), wVar));
        } else {
            observableListMultiTypeAdapter.register(e.class, (ItemViewDelegate) new ws2(getMLifecycleOwner(), cVar));
            observableListMultiTypeAdapter.register(d.class, (ItemViewDelegate) new zt2(getMLifecycleOwner(), cVar));
            observableListMultiTypeAdapter.register(hg4.class, (ItemViewDelegate) new pt2(getMLifecycleOwner(), cVar));
            observableListMultiTypeAdapter.register(gg4.class, (ItemViewDelegate) new jt2(0, getMLifecycleOwner(), cVar));
            observableListMultiTypeAdapter.register(g.class, (ItemViewDelegate) new or2(2, getMLifecycleOwner(), cVar));
            observableListMultiTypeAdapter.register(h.class, (ItemViewDelegate) new it2(getMLifecycleOwner(), cVar));
            observableListMultiTypeAdapter.register(f.class, (ItemViewDelegate) new ct2(getMLifecycleOwner(), cVar));
            observableListMultiTypeAdapter.register(jg4.class, (ItemViewDelegate) new vt2(getMLifecycleOwner(), wVar));
        }
        observableListMultiTypeAdapter.register(j.class, (ItemViewDelegate) new tt2(getMLifecycleOwner(), cVar));
        observableListMultiTypeAdapter.register(i.class, (ItemViewDelegate) new qt2(getMLifecycleOwner(), cVar));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        tp8 tp8VarN = this.d;
        if (tp8VarN == null) {
            tp8VarN = hya.N(observableListMultiTypeAdapter, new Pair(e.class, 8), new Pair(d.class, 4), new Pair(hg4.class, 4), new Pair(gg4.class, 8), new Pair(g.class, 8), new Pair(h.class, 8), new Pair(f.class, 8), new Pair(j.class, 8), new Pair(i.class, 8), new Pair(jg4.class, 2));
            this.d = tp8VarN;
        }
        recyclerView.setRecycledViewPool(tp8VarN);
        recyclerView.addItemDecoration(new dg4(staggeredGridLayoutManager, z));
        return baseRecyclerViewRootViewHolderOnCreateViewHolder;
    }
}
