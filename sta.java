package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.widgetView.IaaIapOutDisplayRecyclerView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class sta extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ ds5 a;
    public final /* synthetic */ xt6 b;
    public final /* synthetic */ r55 c;
    public final /* synthetic */ c47 d;
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sta(ds5 ds5Var, xt6 xt6Var, r55 r55Var, c47 c47Var, int i2) {
        super(ds5Var, 0, R.layout.item_layout_unlock_view_balance_and_sku);
        this.a = ds5Var;
        this.b = xt6Var;
        this.c = r55Var;
        this.d = c47Var;
        this.e = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(QuickMultiTypeViewHolder2.Holder holder) {
        na5 na5Var = (na5) holder.getDataBinding();
        l lVar = xxa.a;
        if (!lVar.n0()) {
            na5Var.v.setText(String.valueOf(lVar.y()));
        } else {
            na5Var.v.setText(String.valueOf(lVar.j()));
            na5Var.u.setText(String.valueOf(lVar.g()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(zb0 zb0Var, QuickMultiTypeViewHolder2.Holder holder) {
        holder.getClass();
        zb0Var.getClass();
        List<? extends Object> list = zb0Var.a;
        super.onBindViewHolder(holder, zb0Var);
        na5 na5Var = (na5) holder.getDataBinding();
        ConstraintLayout constraintLayout = na5Var.q;
        TextView textView = na5Var.u;
        Context context = constraintLayout.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || !u8b.m(activity)) {
            constraintLayout.getClass();
            u8b.a(constraintLayout, -1, Integer.valueOf(goa.e(32.0f)));
        } else {
            int size = ((list.size() - 1) * goa.e(4.0f)) + (list.size() * goa.e(167.5f));
            constraintLayout.getClass();
            int iE = goa.e(320.0f);
            if (size < iE) {
                size = iE;
            }
            u8b.a(constraintLayout, Integer.valueOf(size), Integer.valueOf(goa.e(32.0f)));
        }
        boolean zN0 = xxa.a.n0();
        ImageView imageView = na5Var.r;
        if (zN0) {
            imageView.getClass();
            imageView.setVisibility(0);
            textView.getClass();
            textView.setVisibility(0);
        } else {
            imageView.getClass();
            imageView.setVisibility(8);
            textView.getClass();
            textView.setVisibility(8);
        }
        na5Var.x.setText(String.valueOf(this.e));
        b(holder);
        q adapter = ((na5) holder.getDataBinding()).t.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.setItems(list);
            observableListMultiTypeAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        zb0 zb0Var = (zb0) obj;
        holder.getClass();
        zb0Var.getClass();
        list.getClass();
        if (list.isEmpty()) {
            super.onBindViewHolder(holder, zb0Var, list);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.b(it.next(), 0)) {
                b(holder);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ((na5) holderOnCreateViewHolder.getDataBinding()).t.setItemAnimator(null);
        ((na5) holderOnCreateViewHolder.getDataBinding()).t.d();
        ((na5) holderOnCreateViewHolder.getDataBinding()).t.addOnScrollListener(new rta());
        IaaIapOutDisplayRecyclerView iaaIapOutDisplayRecyclerView = ((na5) holderOnCreateViewHolder.getDataBinding()).t;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        boolean zN0 = xxa.a.n0();
        ds5 ds5Var = this.a;
        r55 r55Var = this.c;
        c47 c47Var = this.d;
        observableListMultiTypeAdapter.register(SkuDetail.class, (ItemViewDelegate) (zN0 ? new yta(ds5Var, r55Var, c47Var) : new xta(ds5Var, r55Var, c47Var)));
        iaaIapOutDisplayRecyclerView.setAdapter(observableListMultiTypeAdapter);
        return holderOnCreateViewHolder;
    }
}
