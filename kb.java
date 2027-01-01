package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.view.ActorOverlapView;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class kb extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ ActorOverlapView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb(ActorOverlapView actorOverlapView, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_message_actor_overlap_layout);
        this.a = actorOverlapView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, String str) {
        holder.getClass();
        str.getClass();
        AppCompatImageView appCompatImageView = ((xa5) holder.getDataBinding()).r;
        Integer numValueOf = Integer.valueOf(R.drawable.icon_default_head);
        ActorOverlapView actorOverlapView = this.a;
        f6c.A(appCompatImageView, str, numValueOf, null, null, new Pair(Integer.valueOf(actorOverlapView.b), Integer.valueOf(actorOverlapView.b)), false, null, 8088);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        FrameLayout frameLayout = ((xa5) holderOnCreateViewHolder.getDataBinding()).q;
        frameLayout.getClass();
        ActorOverlapView actorOverlapView = this.a;
        u8b.a(frameLayout, Integer.valueOf(actorOverlapView.b), Integer.valueOf(actorOverlapView.b));
        FrameLayout frameLayout2 = ((xa5) holderOnCreateViewHolder.getDataBinding()).q;
        frameLayout2.getClass();
        int i2 = actorOverlapView.d;
        frameLayout2.setPadding(i2, i2, i2, i2);
        ((xa5) holderOnCreateViewHolder.getDataBinding()).q.setBackgroundResource(actorOverlapView.e);
        return holderOnCreateViewHolder;
    }
}
