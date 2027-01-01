package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.player.newunlock.SkuListViewStyle3;
import com.newleaf.app.android.victor.view.roundview.RoundConstraintLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class dua extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ Function0 a;
    public final /* synthetic */ Function0 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Function1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dua(ds5 ds5Var, Function0 function0, Function0 function1, String str, Function0 function2, Function1 function3) {
        super(ds5Var, 0, R.layout.item_layout_balance_and_sku_style3);
        this.a = function0;
        this.b = function1;
        this.c = str;
        this.d = function2;
        this.e = function3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(zb0 zb0Var, QuickMultiTypeViewHolder2.Holder holder) {
        holder.getClass();
        zb0Var.getClass();
        super.onBindViewHolder(holder, zb0Var);
        String str = this.c;
        if (str == null || str.length() == 0) {
            RoundConstraintLayout roundConstraintLayout = ((z95) holder.getDataBinding()).q;
            roundConstraintLayout.getClass();
            roundConstraintLayout.setVisibility(8);
        } else {
            RoundConstraintLayout roundConstraintLayout2 = ((z95) holder.getDataBinding()).q;
            roundConstraintLayout2.getClass();
            roundConstraintLayout2.setVisibility(0);
            ((z95) holder.getDataBinding()).s.setText(str);
        }
        SkuListViewStyle3 skuListViewStyle3 = ((z95) holder.getDataBinding()).r;
        List list = zb0Var.a;
        skuListViewStyle3.getClass();
        list.getClass();
        skuListViewStyle3.b = this.d;
        skuListViewStyle3.c = this.e;
        List list2 = list;
        skuListViewStyle3.setVisibility(list2.isEmpty() ? 8 : 0);
        boolean zIsEmpty = list.isEmpty();
        ObservableArrayList observableArrayList = skuListViewStyle3.a;
        if (zIsEmpty) {
            observableArrayList.clear();
        } else {
            observableArrayList.setNewData(new ArrayList(list2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        goa.n(this.a, ((z95) holderOnCreateViewHolder.getDataBinding()).q);
        ((z95) holderOnCreateViewHolder.getDataBinding()).r.addOnScrollListener(new cua(this.b));
        return holderOnCreateViewHolder;
    }
}
