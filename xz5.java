package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.login.LoginNewActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xz5 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ LoginNewActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz5(LoginNewActivity loginNewActivity) {
        super(loginNewActivity, 4, R.layout.item_common_login_channel_layout);
        this.a = loginNewActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, pz5 pz5Var) {
        holder.getClass();
        pz5Var.getClass();
        super.onBindViewHolder(holder, pz5Var);
        l75 l75Var = (l75) holder.getDataBinding();
        holder.getLayoutPosition();
        if (pz5Var.k == 5) {
            l75Var.r.setImageResource(R.drawable.icon_tiktok_new);
        } else {
            l75Var.r.setImageResource(pz5Var.l);
        }
        l75Var.r.setContentDescription(pz5Var.m);
        goa.n(new r55(11, this.a, pz5Var), l75Var.q);
    }
}
