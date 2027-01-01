package defpackage;

import android.widget.ImageView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.hall.discover.e;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.newleaf.app.android.victor.view.UserAvatarView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class tz7 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ wz7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz7(wz7 wz7Var, ds5 ds5Var) {
        super(ds5Var, 4, R.layout.item_cast);
        this.a = wz7Var;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, Cast cast) {
        holder.getClass();
        cast.getClass();
        if (holder.getDataBinding() instanceof w65) {
            w7b dataBinding = holder.getDataBinding();
            w65 w65Var = dataBinding instanceof w65 ? (w65) dataBinding : null;
            if (w65Var != null) {
                UserAvatarView userAvatarView = w65Var.r;
                userAvatarView.getClass();
                UserAvatarView.a(userAvatarView, cast.getActor_pic(), 0, R.drawable.icon_default_head, 6);
                w65Var.s.setText(cast.getActor_name());
                int i2 = 1;
                wz7.a(w65Var, cast.is_follow() == 1);
                ImageView imageView = w65Var.q;
                imageView.getClass();
                wz7 wz7Var = this.a;
                jr0.L(new e(wz7Var, w65Var, cast, i2), imageView);
                goa.n(new qb(wz7Var, cast, getPosition(holder), w65Var, 9), w65Var.d);
            }
        }
    }
}
