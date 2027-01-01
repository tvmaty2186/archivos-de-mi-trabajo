package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.player.newunlock.VipListViewV3;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class vgb extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ VipListViewV3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vgb(VipListViewV3 vipListViewV3, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_vip_subscribe_more_button_layout);
        this.a = vipListViewV3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, ugb ugbVar) {
        String string;
        holder.getClass();
        ugbVar.getClass();
        super.onBindViewHolder(holder, ugbVar);
        ImageView imageView = ((ig5) holder.getDataBinding()).q;
        boolean z = ugbVar.a;
        imageView.setRotation(z ? 0.0f : 180.0f);
        AppCompatTextView appCompatTextView = ((ig5) holder.getDataBinding()).r;
        View view = holder.itemView;
        VipListViewV3 vipListViewV3 = this.a;
        if (z) {
            string = pq1.getString(view.getContext(), Intrinsics.b(vipListViewV3.getPageName(), "novel_reader") ? R.string.novel_vip_more_plans : R.string.more_vip_plans);
        } else {
            string = pq1.getString(view.getContext(), R.string.show_less);
        }
        appCompatTextView.setText(string);
        goa.n(new vr9(15, vipListViewV3, ugbVar), ((ig5) holder.getDataBinding()).d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        Function0 function0 = this.a.d;
        if (function0 != null) {
            function0.invoke();
        }
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ((ig5) holderOnCreateViewHolder.getDataBinding()).d.setTag(R.id.key_is_more, 1);
        return holderOnCreateViewHolder;
    }
}
