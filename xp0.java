package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.IAPGiftSkuDetail;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.profile.store.ViewAllHolderBean;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class xp0 extends QuickMultiTypeViewHolder2 {
    public boolean a;
    public final /* synthetic */ ds5 b;
    public final /* synthetic */ rp0 c;
    public final /* synthetic */ qp0 d;
    public final /* synthetic */ rp0 e;
    public final /* synthetic */ pp0 f;
    public final /* synthetic */ boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f4576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ qp0 f4577i;
    public final /* synthetic */ int j;
    public final /* synthetic */ String k;
    public final /* synthetic */ String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp0(ds5 ds5Var, rp0 rp0Var, qp0 qp0Var, rp0 rp0Var2, pp0 pp0Var, boolean z, String str, qp0 qp0Var2, int i2, String str2, String str3) {
        super(ds5Var, 0, R.layout.item_layout_balance_and_sku_v2);
        this.b = ds5Var;
        this.c = rp0Var;
        this.d = qp0Var;
        this.e = rp0Var2;
        this.f = pp0Var;
        this.g = z;
        this.f4576h = str;
        this.f4577i = qp0Var2;
        this.j = i2;
        this.k = str2;
        this.l = str3;
        this.a = true;
    }

    public final ArrayList a(zb0 zb0Var, String str) {
        ArrayList arrayList = new ArrayList();
        int i2 = this.j;
        if (i2 <= 0) {
            for (SkuDetail skuDetail : zb0Var.a) {
                if (skuDetail.getType() == 19 && xxa.a.n) {
                    IAPGiftSkuDetail iAPGiftSkuDetail = (IAPGiftSkuDetail) qc4.a.fromJson(c94.H(skuDetail), IAPGiftSkuDetail.class);
                    iAPGiftSkuDetail.getClass();
                    arrayList.add(iAPGiftSkuDetail);
                } else {
                    arrayList.add(skuDetail);
                }
            }
            if (str != null && str.length() != 0 && xxa.a.n) {
                arrayList.add(new ViewAllHolderBean(str));
                return arrayList;
            }
        } else {
            int size = zb0Var.a.size();
            for (int i3 = 0; i3 < size; i3++) {
                SkuDetail skuDetail2 = (SkuDetail) zb0Var.a.get(i3);
                if (skuDetail2.getType() == 19 && xxa.a.n) {
                    IAPGiftSkuDetail iAPGiftSkuDetail2 = (IAPGiftSkuDetail) qc4.a.fromJson(c94.H(skuDetail2), IAPGiftSkuDetail.class);
                    iAPGiftSkuDetail2.getClass();
                    arrayList.add(iAPGiftSkuDetail2);
                } else {
                    arrayList.add(skuDetail2);
                }
                if (this.a && i3 >= i2 - 1) {
                    break;
                }
            }
            if (str != null && str.length() != 0 && xxa.a.n) {
                arrayList.add(new ViewAllHolderBean(str));
            }
        }
        return arrayList;
    }

    public final ArrayList b(zb0 zb0Var) {
        int i2 = this.j;
        if (i2 <= 0) {
            return CollectionsKt.r0(zb0Var.a);
        }
        ArrayList arrayList = new ArrayList();
        int size = zb0Var.a.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add((SkuDetail) zb0Var.a.get(i3));
            if (this.a && i3 >= i2 - 1) {
                break;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final zb0 zb0Var, final QuickMultiTypeViewHolder2.Holder holder) {
        holder.getClass();
        zb0Var.getClass();
        super.onBindViewHolder(holder, zb0Var);
        boolean z = this.g;
        String str = this.f4576h;
        if (str == null || str.length() == 0 || (z && xxa.a.n)) {
            AppCompatTextView appCompatTextView = ((aa5) holder.getDataBinding()).v;
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(8);
        } else {
            ((aa5) holder.getDataBinding()).v.setText(str);
            AppCompatTextView appCompatTextView2 = ((aa5) holder.getDataBinding()).v;
            appCompatTextView2.getClass();
            appCompatTextView2.setVisibility(0);
        }
        d(holder);
        e(zb0Var, holder);
        View view = ((aa5) holder.getDataBinding()).r.d;
        final boolean z2 = this.g;
        final String str2 = this.f4576h;
        final qp0 qp0Var = this.f4577i;
        goa.n(new Function0() { // from class: vp0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                xp0 xp0Var = this.a;
                xp0Var.a = !xp0Var.a;
                zb0 zb0Var2 = zb0Var;
                QuickMultiTypeViewHolder2.Holder holder2 = holder;
                xp0Var.e(zb0Var2, holder2);
                ViewParent parent = ((aa5) holder2.getDataBinding()).s.getParent();
                ViewParent parent2 = parent != null ? parent.getParent() : null;
                MaxHeightRecyclerView maxHeightRecyclerView = parent2 instanceof MaxHeightRecyclerView ? (MaxHeightRecyclerView) parent2 : null;
                if (maxHeightRecyclerView != null) {
                    maxHeightRecyclerView.setMaxHeight(maxHeightRecyclerView.getMeasuredHeight());
                }
                q adapter = ((aa5) holder2.getDataBinding()).s.getAdapter();
                ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
                if (observableListMultiTypeAdapter != null) {
                    observableListMultiTypeAdapter.setItems(z2 ? xp0Var.a(zb0Var2, str2) : xp0Var.b(zb0Var2));
                    observableListMultiTypeAdapter.notifyDataSetChanged();
                }
                RecyclerView recyclerView = ((aa5) holder2.getDataBinding()).s;
                recyclerView.getClass();
                recyclerView.addOnLayoutChangeListener(new qh(qp0Var, 3));
                return Unit.a;
            }
        }, view);
        q adapter = ((aa5) holder.getDataBinding()).s.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.setItems(z ? a(zb0Var, str) : b(zb0Var));
            observableListMultiTypeAdapter.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(QuickMultiTypeViewHolder2.Holder holder) {
        ((aa5) holder.getDataBinding()).u.setText(this.k);
        String str = this.l;
        if (!StringsKt.M(str, "-F_P-", false)) {
            AppCompatTextView appCompatTextView = ((aa5) holder.getDataBinding()).t;
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(8);
            ImageView imageView = ((aa5) holder.getDataBinding()).q;
            imageView.getClass();
            imageView.setVisibility(8);
            return;
        }
        AppCompatTextView appCompatTextView2 = ((aa5) holder.getDataBinding()).t;
        appCompatTextView2.getClass();
        appCompatTextView2.setVisibility(0);
        ImageView imageView2 = ((aa5) holder.getDataBinding()).q;
        imageView2.getClass();
        imageView2.setVisibility(0);
        AppCompatTextView appCompatTextView3 = ((aa5) holder.getDataBinding()).t;
        l lVar = xxa.a;
        appCompatTextView3.setText(d.u(str, "-F_P-", String.valueOf(lVar.g() + lVar.j()), false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(zb0 zb0Var, QuickMultiTypeViewHolder2.Holder holder) {
        int i2 = this.j;
        if (i2 <= 0 || zb0Var.a.size() <= i2) {
            View view = ((aa5) holder.getDataBinding()).r.d;
            view.getClass();
            goa.i(view);
            return;
        }
        View view2 = ((aa5) holder.getDataBinding()).r.d;
        view2.getClass();
        goa.s(view2);
        ((aa5) holder.getDataBinding()).r.q.setRotation(this.a ? 0.0f : 180.0f);
        AppCompatTextView appCompatTextView = ((aa5) holder.getDataBinding()).r.r;
        boolean z = this.a;
        View view3 = holder.itemView;
        appCompatTextView.setText(z ? pq1.getString(view3.getContext(), R.string.content_more) : pq1.getString(view3.getContext(), R.string.collapse));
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
                d(holder);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ((aa5) holderOnCreateViewHolder.getDataBinding()).s.setItemAnimator(null);
        ((aa5) holderOnCreateViewHolder.getDataBinding()).s.setLayoutManager(new LinearLayoutManager(viewGroup.getContext(), 1, false));
        ((aa5) holderOnCreateViewHolder.getDataBinding()).s.addItemDecoration(new rl9(goa.e(16.0f), 0, goa.e(16.0f), goa.e(8.0f)));
        AppCompatTextView appCompatTextView = ((aa5) holderOnCreateViewHolder.getDataBinding()).v;
        rp0 rp0Var = this.c;
        goa.n(rp0Var, appCompatTextView);
        ((aa5) holderOnCreateViewHolder.getDataBinding()).s.addOnScrollListener(new wp0(this.d));
        RecyclerView recyclerView = ((aa5) holderOnCreateViewHolder.getDataBinding()).s;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        ds5 ds5Var = this.b;
        rp0 rp0Var2 = this.e;
        pp0 pp0Var = this.f;
        observableListMultiTypeAdapter.register(SkuDetail.class, (ItemViewDelegate) new zp0(ds5Var, rp0Var2, pp0Var));
        if (this.g) {
            observableListMultiTypeAdapter.register(IAPGiftSkuDetail.class, (ItemViewDelegate) new yp0(ds5Var, rp0Var2, pp0Var));
            observableListMultiTypeAdapter.register(ViewAllHolderBean.class, (ItemViewDelegate) new aq0(ds5Var, rp0Var));
        }
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        return holderOnCreateViewHolder;
    }
}
