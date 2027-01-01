package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class mt2 extends QuickMultiTypeViewHolder2 {
    public final c a;
    public final Lazy b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mt2(ds5 ds5Var, c cVar) {
        super(ds5Var, 0, R.layout.item_discover_staggered_grid_tag_v2_layout);
        cVar.getClass();
        this.a = cVar;
        this.b = a.b(new b52(29));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, hg4 hg4Var) {
        holder.getClass();
        hg4Var.getClass();
        o85 o85Var = (o85) holder.getDataBinding();
        AppCompatTextView appCompatTextView = o85Var.r;
        String title = hg4Var.b.getTitle();
        if (title == null) {
            title = "";
        }
        appCompatTextView.setText(title);
        List listA = hg4Var.a();
        List list = listA;
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new lt2((TagBean) it.next(), hg4Var.c, hg4Var.d, hg4Var.a));
        }
        q adapter = o85Var.q.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            hya.r0(observableListMultiTypeAdapter, arrayList);
        }
        Lazy lazy = ss2.a;
        ((ThreadPoolExecutor) ss2.a.getValue()).execute(new u11(listA, hg4Var, this.a.n, 7));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        RecyclerView recyclerView = ((o85) holderOnCreateViewHolder.getDataBinding()).q;
        recyclerView.setItemAnimator(null);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(viewGroup.getContext()));
        recyclerView.setRecycledViewPool((tp8) this.b.getValue());
        lb0.Y(recyclerView, new ql9(0, goa.e(8.0f), 0, 0, 0, 0, cd1.e(0), 61));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter.register(lt2.class, (ItemViewDelegate) new kt2(this, getMLifecycleOwner()));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        return holderOnCreateViewHolder;
    }
}
