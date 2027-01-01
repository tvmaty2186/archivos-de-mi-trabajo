package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.manager.l;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fua extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ ds5 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Function0 f;
    public final /* synthetic */ Function1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f2802h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f2803i;
    public final /* synthetic */ String j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fua(ds5 ds5Var, boolean z, Function0 function0, Function0 function1, int i2, Function0 function2, Function1 function3, String str, String str2, String str3) {
        super(ds5Var, 0, R.layout.item_layout_balance_and_sku);
        this.a = ds5Var;
        this.b = z;
        this.c = function0;
        this.d = function1;
        this.e = i2;
        this.f = function2;
        this.g = function3;
        this.f2802h = str;
        this.f2803i = str2;
        this.j = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(zb0 zb0Var, QuickMultiTypeViewHolder2.Holder holder) {
        holder.getClass();
        zb0Var.getClass();
        super.onBindViewHolder(holder, zb0Var);
        String str = this.f2802h;
        if (str == null || str.length() == 0) {
            AppCompatTextView appCompatTextView = ((y95) holder.getDataBinding()).v;
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(8);
        } else {
            ((y95) holder.getDataBinding()).v.setText(str);
            AppCompatTextView appCompatTextView2 = ((y95) holder.getDataBinding()).v;
            appCompatTextView2.getClass();
            appCompatTextView2.setVisibility(0);
        }
        if (xxa.a.n0()) {
            AppCompatTextView appCompatTextView3 = ((y95) holder.getDataBinding()).t;
            appCompatTextView3.getClass();
            appCompatTextView3.setVisibility(8);
            ImageView imageView = ((y95) holder.getDataBinding()).r;
            imageView.getClass();
            imageView.setVisibility(8);
            ((y95) holder.getDataBinding()).u.setMaxLines(2);
            ((y95) holder.getDataBinding()).u.setText(ji1.o(R.string.insufficient_balance_recharge_unlock));
            d dVar = new d();
            dVar.f(((y95) holder.getDataBinding()).q);
            dVar.e(R.id.tv_view_all, 3);
            dVar.b(((y95) holder.getDataBinding()).q);
            b(holder);
        } else {
            ((y95) holder.getDataBinding()).u.setMaxLines(1);
            ((y95) holder.getDataBinding()).u.setText(ji1.o(R.string.balance_text_));
            b(holder);
        }
        q adapter = ((y95) holder.getDataBinding()).s.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.setItems(zb0Var.a);
            observableListMultiTypeAdapter.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(QuickMultiTypeViewHolder2.Holder holder) {
        String str = this.f2803i;
        if (str.length() == 0) {
            ConstraintLayout constraintLayout = ((y95) holder.getDataBinding()).q;
            constraintLayout.getClass();
            constraintLayout.setVisibility(8);
        } else {
            ((y95) holder.getDataBinding()).u.setText(str);
        }
        String str2 = this.j;
        if (!StringsKt.M(str2, "-F_P-", false)) {
            AppCompatTextView appCompatTextView = ((y95) holder.getDataBinding()).t;
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(8);
            ImageView imageView = ((y95) holder.getDataBinding()).r;
            imageView.getClass();
            imageView.setVisibility(8);
            return;
        }
        AppCompatTextView appCompatTextView2 = ((y95) holder.getDataBinding()).t;
        appCompatTextView2.getClass();
        appCompatTextView2.setVisibility(0);
        ImageView imageView2 = ((y95) holder.getDataBinding()).r;
        imageView2.getClass();
        imageView2.setVisibility(0);
        AppCompatTextView appCompatTextView3 = ((y95) holder.getDataBinding()).t;
        l lVar = xxa.a;
        appCompatTextView3.setText(kotlin.text.d.u(str2, "-F_P-", String.valueOf(lVar.g() + lVar.j()), false));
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
        ((y95) holderOnCreateViewHolder.getDataBinding()).s.setItemAnimator(null);
        boolean z = this.b;
        if (z) {
            ((y95) holderOnCreateViewHolder.getDataBinding()).s.setLayoutManager(new GridLayoutManager(viewGroup.getContext(), 2));
            ((y95) holderOnCreateViewHolder.getDataBinding()).s.addItemDecoration(new nl9(goa.e(8.0f), goa.e(16.0f), goa.e(8.0f), 0));
        } else {
            ((y95) holderOnCreateViewHolder.getDataBinding()).s.setLayoutManager(new LinearLayoutManager(viewGroup.getContext(), 0, false));
            ((y95) holderOnCreateViewHolder.getDataBinding()).s.addItemDecoration(new rl9(goa.e(4.0f), 0, goa.e(4.0f), 0));
            ((y95) holderOnCreateViewHolder.getDataBinding()).s.setPadding(goa.e(12.0f), 0, goa.e(12.0f), 0);
        }
        goa.n(this.c, ((y95) holderOnCreateViewHolder.getDataBinding()).v);
        ((y95) holderOnCreateViewHolder.getDataBinding()).s.addOnScrollListener(new eua(this.d));
        RecyclerView recyclerView = ((y95) holderOnCreateViewHolder.getDataBinding()).s;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        int i2 = this.e;
        ds5 ds5Var = this.a;
        Function0 function0 = this.f;
        Function1 function1 = this.g;
        if (i2 == 1) {
            observableListMultiTypeAdapter.register(SkuDetail.class, (ItemViewDelegate) (xxa.a.n0() ? new oua(ds5Var, function0, function1) : new nua(ds5Var, function0, function1)));
        } else if (i2 != 2) {
            observableListMultiTypeAdapter.register(SkuDetail.class, (ItemViewDelegate) (xxa.a.n0() ? new mua(ds5Var, function0, function1) : new lua(ds5Var, function0, function1)));
        } else {
            ds5Var.getClass();
            observableListMultiTypeAdapter.register(SkuDetail.class, (ItemViewDelegate) new pua(ds5Var, z, false, function0, function1));
        }
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        return holderOnCreateViewHolder;
    }
}
