package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.player.newunlock.VipListViewV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class sgb extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ VipListViewV2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sgb(VipListViewV2 vipListViewV2, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_vip_subscribe_more_button_layout);
        this.a = vipListViewV2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, ngb ngbVar) {
        String string;
        holder.getClass();
        ngbVar.getClass();
        super.onBindViewHolder(holder, ngbVar);
        ImageView imageView = ((ig5) holder.getDataBinding()).q;
        boolean z = ngbVar.a;
        imageView.setRotation(z ? 0.0f : 180.0f);
        AppCompatTextView appCompatTextView = ((ig5) holder.getDataBinding()).r;
        View view = holder.itemView;
        VipListViewV2 vipListViewV2 = this.a;
        if (z) {
            string = pq1.getString(view.getContext(), Intrinsics.b(vipListViewV2.getPageName(), "novel_reader") ? R.string.novel_vip_more_plans : R.string.more_vip_plans);
        } else {
            string = pq1.getString(view.getContext(), R.string.collapse);
        }
        appCompatTextView.setText(string);
        goa.n(new vr9(14, vipListViewV2, ngbVar), ((ig5) holder.getDataBinding()).d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ((ig5) holderOnCreateViewHolder.getDataBinding()).d.setTag(R.id.key_is_more, 1);
        return holderOnCreateViewHolder;
    }
}
