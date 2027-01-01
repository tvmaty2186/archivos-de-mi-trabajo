package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;
import com.newleaf.app.android.victor.view.VipContainerView;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bva extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f383h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f384i;
    public final /* synthetic */ Function1 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bva(ds5 ds5Var, String str, boolean z, Function0 function0, String str2, String str3, String str4, String str5, int i2, String str6, Function1 function1) {
        super(ds5Var, 0, R.layout.item_layout_vip_list);
        this.a = str;
        this.b = z;
        this.c = function0;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.f383h = i2;
        this.f384i = str6;
        this.j = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, StoreVipOption storeVipOption) {
        List<VipSkuDetail> vipList;
        List<VipSkuDetail> adVipList;
        holder.getClass();
        storeVipOption.getClass();
        c6b.g(((pa5) holder.getDataBinding()).q, this.d);
        c6b.g(((pa5) holder.getDataBinding()).r, this.e);
        boolean zIsEmpty = storeVipOption.getVipList().isEmpty();
        Function1 function1 = this.j;
        String str = this.a;
        if (zIsEmpty || (adVipList = storeVipOption.getAdVipList()) == null || !(!adVipList.isEmpty())) {
            VipContainerView vipContainerView = ((pa5) holder.getDataBinding()).s;
            vipContainerView.getClass();
            vipContainerView.setVisibility(8);
            vipList = storeVipOption.getVipList();
        } else {
            VipContainerView vipContainerView2 = ((pa5) holder.getDataBinding()).s;
            vipContainerView2.getClass();
            vipContainerView2.setVisibility(0);
            ((pa5) holder.getDataBinding()).s.setDefaultSelectStatus(storeVipOption.getDefaultTab());
            ((pa5) holder.getDataBinding()).s.s(StoreVipOption.getVipListByTitle$default(storeVipOption, null, 1, null));
            ((pa5) holder.getDataBinding()).s.setTabSelectAction(new ce9(holder, storeVipOption, str, this.b, function1, this.c));
            vipList = StoreVipOption.getVipListByType$default(storeVipOption, null, 1, null);
        }
        List<VipSkuDetail> list = vipList;
        TextView textView = ((pa5) holder.getDataBinding()).q;
        textView.getClass();
        if (textView.getVisibility() == 8) {
            ViewGroup.LayoutParams layoutParams = ((pa5) holder.getDataBinding()).s.getLayoutParams();
            layoutParams.getClass();
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).topMargin = 0;
            VipContainerView vipContainerView3 = ((pa5) holder.getDataBinding()).s;
            vipContainerView3.getClass();
            if (vipContainerView3.getVisibility() == 8) {
                ViewGroup.LayoutParams layoutParams2 = ((pa5) holder.getDataBinding()).t.getLayoutParams();
                layoutParams2.getClass();
                ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
                ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = 0;
                layoutParams3.x = 0;
            }
        }
        ((pa5) holder.getDataBinding()).t.h(list, this.f, str, this.g, this.f383h, this.f384i, this.b, function1);
        super.onBindViewHolder(holder, storeVipOption);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        if (this.a.equals("novel_reader") && !this.b) {
            ((pa5) holderOnCreateViewHolder.getDataBinding()).t.addOnScrollListener(new ava(this.c));
        }
        return holderOnCreateViewHolder;
    }
}
