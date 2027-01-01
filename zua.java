package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.player.newunlock.VipListViewStyle3;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zua extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ Function0 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zua(ds5 ds5Var, Function0 function0, String str, String str2, Function1 function1, String str3) {
        super(ds5Var, 0, R.layout.item_layout_vip_list_v4);
        this.a = function0;
        this.b = str;
        this.c = str2;
        this.d = function1;
        this.e = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, StoreVipOption storeVipOption) {
        String str;
        Object next;
        holder.getClass();
        storeVipOption.getClass();
        AppCompatTextView appCompatTextView = ((sa5) holder.getDataBinding()).q;
        String str2 = this.b;
        c6b.g(appCompatTextView, str2);
        AppCompatTextView appCompatTextView2 = ((sa5) holder.getDataBinding()).r;
        String str3 = this.c;
        c6b.g(appCompatTextView2, str3);
        ViewGroup.LayoutParams layoutParams = ((sa5) holder.getDataBinding()).s.getLayoutParams();
        layoutParams.getClass();
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).topMargin = ((str2 == null || str2.length() == 0) && ((str = this.e) == null || str.length() == 0) && (str3 == null || str3.length() == 0)) ? 0 : goa.e(12.0f);
        VipListViewStyle3 vipListViewStyle3 = ((sa5) holder.getDataBinding()).s;
        List<VipSkuDetail> vipList = storeVipOption.getVipList();
        ObservableArrayList observableArrayList = vipListViewStyle3.a;
        vipList.getClass();
        vipListViewStyle3.b = this.d;
        List<VipSkuDetail> list = vipList;
        vipListViewStyle3.setVisibility(list.isEmpty() ? 8 : 0);
        if (vipList.isEmpty()) {
            observableArrayList.clear();
        } else {
            Iterator<T> it = vipList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((VipSkuDetail) next).isLimitDiscount());
            VipSkuDetail vipSkuDetail = (VipSkuDetail) next;
            if (vipSkuDetail != null) {
                long count_down = ((long) vipSkuDetail.getCount_down()) - (vipSkuDetail.getCountDownUpdateTime() > 0 ? (System.currentTimeMillis() - vipSkuDetail.getCountDownUpdateTime()) / 1000 : 0L);
                p.a.A((int) (count_down >= 0 ? count_down : 0L));
            }
            observableArrayList.setNewData(new ArrayList(list));
        }
        super.onBindViewHolder(holder, storeVipOption);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ((sa5) holderOnCreateViewHolder.getDataBinding()).s.addOnScrollListener(new yua(this.a));
        return holderOnCreateViewHolder;
    }
}
