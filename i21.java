package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewBinder;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.category.CategoryFilterViewV2;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i21 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ CategoryFilterViewV2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i21(Context context, CategoryFilterViewV2 categoryFilterViewV2, AppCompatActivity appCompatActivity) {
        super(appCompatActivity, 0, R.layout.item_category_group_v2_view);
        this.a = context;
        this.b = categoryFilterViewV2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, b21 b21Var) {
        holder.getClass();
        b21Var.getClass();
        super.onBindViewHolder(holder, b21Var);
        q adapter = ((d75) holder.getDataBinding()).q.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        List<Object> items = observableListMultiTypeAdapter != null ? observableListMultiTypeAdapter.getItems() : null;
        ObservableArrayList observableArrayList = items instanceof ObservableArrayList ? (ObservableArrayList) items : null;
        if (observableArrayList != null) {
            Collection collection = b21Var.c;
            if (collection == null) {
                collection = EmptyList.INSTANCE;
            }
            observableArrayList.setNewData(collection);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ((d75) holderOnCreateViewHolder.getDataBinding()).q.setItemAnimator(null);
        ((d75) holderOnCreateViewHolder.getDataBinding()).q.addItemDecoration(new ql9(uo5.b(8), 0, 0, 0, uo5.b(16), uo5.b(16), null, 78));
        ((d75) holderOnCreateViewHolder.getDataBinding()).q.setLayoutManager(new LinearLayoutManager(this.a, 0, false));
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = ((d75) holderOnCreateViewHolder.getDataBinding()).q;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(new ObservableArrayList());
        observableListMultiTypeAdapter.register((KClass) wq8.a(z11.class), (ItemViewBinder) this.b.getItemViewHolder());
        recyclerViewAtViewPager2.setAdapter(observableListMultiTypeAdapter);
        return holderOnCreateViewHolder;
    }
}
