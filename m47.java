package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m47 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ NewPlayerPanelView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m47(ds5 ds5Var, NewPlayerPanelView newPlayerPanelView) {
        super(ds5Var, 0, R.layout.item_transition_free_expand);
        this.a = newPlayerPanelView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, j47 j47Var) {
        holder.getClass();
        j47Var.getClass();
        View view = ((ye5) holder.getDataBinding()).d;
        Context context = view.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        u8b.a(view, Integer.valueOf((activity == null || !u8b.m(activity)) ? -1 : goa.e(311.0f)), -2);
        goa.n(new e47(this.a, 7), view);
    }
}
