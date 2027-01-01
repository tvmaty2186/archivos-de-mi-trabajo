package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class br2 extends QuickMultiTypeViewHolder2 {
    public final c a;

    public br2(ds5 ds5Var, c cVar) {
        super(ds5Var, 0, R.layout.view_item_hall_plant_grass_series_list_layout);
        this.a = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(QuickMultiTypeViewHolder2.Holder holder, cr2 cr2Var) {
        holder.getClass();
        cr2Var.getClass();
        w9b w9bVar = (w9b) holder.getDataBinding();
        TextView textView = w9bVar.t;
        LinearLayout linearLayout = w9bVar.r;
        HallBookShelf hallBookShelf = cr2Var.b;
        String bookshelf_name = hallBookShelf.getBookshelf_name();
        if (bookshelf_name == null) {
            bookshelf_name = "";
        }
        textView.setText(bookshelf_name);
        if (hallBookShelf.getOpenSeeAll() == 1) {
            linearLayout.getClass();
            linearLayout.setVisibility(0);
            goa.n(new gr1(7, cr2Var, w9bVar), linearLayout);
        } else {
            linearLayout.getClass();
            linearLayout.setVisibility(8);
            linearLayout.setOnClickListener(null);
        }
        q adapter = ((w9b) holder.getDataBinding()).s.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter == null) {
            return;
        }
        ((w9b) holder.getDataBinding()).s.setTag(cr2Var);
        hya.r0(observableListMultiTypeAdapter, cr2Var.e());
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        a((QuickMultiTypeViewHolder2.Holder) c0Var, (cr2) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        View view = ((w9b) holderOnCreateViewHolder.getDataBinding()).d;
        view.getClass();
        u8b.t(view);
        ((w9b) holderOnCreateViewHolder.getDataBinding()).q.setScaleX(ji1.x() ? -1.0f : 1.0f);
        RecyclerView recyclerView = ((w9b) holderOnCreateViewHolder.getDataBinding()).s;
        recyclerView.getClass();
        ar2 ar2Var = new ar2(recyclerView, this, getMLifecycleOwner());
        recyclerView.setItemAnimator(null);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter.register(SeriesCombineInfo.class, (ItemViewDelegate) ar2Var);
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        recyclerView.addItemDecoration(new ql9(0, goa.e(8.0f), 0, 0, 0, 0, cd1.e(0), 61));
        return holderOnCreateViewHolder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onViewRecycled(c0 c0Var) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        holder.getClass();
        w9b w9bVar = (w9b) holder.getDataBinding();
        w9bVar.r.setOnClickListener(null);
        w9bVar.s.setTag(null);
        super.onViewRecycled(holder);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    public final /* bridge */ /* synthetic */ void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, Object obj) {
        a(holder, (cr2) obj);
    }
}
