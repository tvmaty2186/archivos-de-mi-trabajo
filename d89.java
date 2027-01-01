package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.search.SearchActivity;
import com.newleaf.app.android.victor.search.f;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d89 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ SearchActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d89(SearchActivity searchActivity) {
        super(searchActivity, 0, R.layout.item_search_series);
        this.a = searchActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, i89 i89Var) {
        holder.getClass();
        i89Var.getClass();
        yd5 yd5Var = (yd5) holder.getDataBinding();
        int i2 = SearchActivity.J;
        View view = yd5Var.d;
        TextView textView = yd5Var.s;
        ImageView imageView = yd5Var.q;
        RecyclerView recyclerView = yd5Var.r;
        view.getClass();
        int paddingLeft = view.getPaddingLeft();
        SearchActivity searchActivity = this.a;
        int iL = searchActivity.L(i89Var);
        int paddingRight = view.getPaddingRight();
        if (view.getPaddingLeft() != paddingLeft || view.getPaddingTop() != iL || view.getPaddingRight() != paddingRight || view.getPaddingBottom() != 0) {
            view.setPadding(paddingLeft, iL, paddingRight, 0);
        }
        TextView textView2 = yd5Var.t;
        textView2.getClass();
        String str = i89Var.c;
        List list = i89Var.e;
        int i3 = i89Var.d;
        int i4 = 8;
        textView2.setVisibility((str == null || str.length() == 0) ? 8 : 0);
        searchActivity.P(textView2, str);
        boolean z = i3 > (list == null ? EmptyList.INSTANCE : list).size();
        goa.n(new p60(z, searchActivity, i89Var), textView2);
        imageView.getClass();
        imageView.setVisibility((str == null || str.length() == 0 || !z) ? 8 : 0);
        imageView.setScaleX(ji1.x() ? -1.0f : 1.0f);
        goa.n(new qv7(21, searchActivity, i89Var), imageView);
        textView.getClass();
        textView.setVisibility(i3 > 0 ? 0 : 8);
        textView.setText(searchActivity.getString(R.string.d_series, mq5.R(i3)));
        recyclerView.getClass();
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            i4 = 0;
        }
        recyclerView.setVisibility(i4);
        if (recyclerView.getLayoutManager() == null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(searchActivity, 0, false));
            lb0.Y(recyclerView, new ql9(0, 0, goa.e(5.0f), 0, goa.e(16.0f), goa.e(16.0f), null, 75));
        }
        recyclerView.setItemAnimator(null);
        recyclerView.setHasFixedSize(true);
        q adapter = recyclerView.getAdapter();
        z79 z79Var = adapter instanceof z79 ? (z79) adapter : null;
        if (z79Var == null) {
            z79 z79Var2 = new z79(new ObservableArrayList());
            z79Var2.register(BookDetailSeriesItem.class, (ItemViewDelegate) new f(searchActivity));
            recyclerView.setAdapter(z79Var2);
            z79Var = z79Var2;
        }
        z79Var.f4705i = i89Var.a;
        List<Object> items = z79Var.getItems();
        ObservableArrayList observableArrayList = items instanceof ObservableArrayList ? (ObservableArrayList) items : null;
        if (observableArrayList != null) {
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            observableArrayList.setNewData(list);
        }
    }
}
