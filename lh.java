package defpackage;

import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.AffirmDeleteAccountActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class lh extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ AffirmDeleteAccountActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lh(AffirmDeleteAccountActivity affirmDeleteAccountActivity) {
        super(null, 4, R.layout.item_delete_account_balance);
        this.a = affirmDeleteAccountActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, c5 c5Var) {
        holder.getClass();
        c5Var.getClass();
        TextView textView = ((o75) holder.getDataBinding()).t;
        int i2 = c5Var.a;
        int i3 = c5Var.b;
        textView.setText(String.valueOf(i2));
        TextView textView2 = ((o75) holder.getDataBinding()).u;
        AffirmDeleteAccountActivity affirmDeleteAccountActivity = this.a;
        textView2.setText(i2 > 1 ? affirmDeleteAccountActivity.getString(R.string.coins) : affirmDeleteAccountActivity.getString(R.string.coin));
        ((o75) holder.getDataBinding()).r.setText(String.valueOf(i3));
        if (xxa.a.n0()) {
            ((o75) holder.getDataBinding()).q.setImageResource(R.drawable.icon_bonus_16);
            ((o75) holder.getDataBinding()).s.setText(affirmDeleteAccountActivity.getString(R.string.bonus_v2));
        } else {
            ((o75) holder.getDataBinding()).q.setImageResource(R.drawable.icon_delete_account_coin);
            ((o75) holder.getDataBinding()).s.setText(i3 > 1 ? affirmDeleteAccountActivity.getString(R.string.bonus) : affirmDeleteAccountActivity.getString(R.string.bonus_big));
        }
    }
}
