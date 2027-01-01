package defpackage;

import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountConfirmFragmentV2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class rd2 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ DeleteAccountConfirmFragmentV2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd2(DeleteAccountConfirmFragmentV2 deleteAccountConfirmFragmentV2) {
        super(deleteAccountConfirmFragmentV2, 0, R.layout.item_delete_account_confirm_wallet_v2);
        this.a = deleteAccountConfirmFragmentV2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, vd2 vd2Var) {
        boolean z;
        holder.getClass();
        vd2Var.getClass();
        r75 r75Var = (r75) holder.getDataBinding();
        Account account = vd2Var.a;
        int coins = account != null ? account.getCoins() : 0;
        int bonus = account != null ? account.getBonus() : 0;
        if (account != null) {
            z = account.getVip_status() == 1;
        }
        boolean zN0 = xxa.a.n0();
        AppCompatTextView appCompatTextView = r75Var.v;
        AppCompatTextView appCompatTextView2 = r75Var.u;
        LinearLayout linearLayout = r75Var.q;
        AppCompatTextView appCompatTextView3 = r75Var.s;
        appCompatTextView.setText(String.valueOf(account != null ? account.getVipPoints() : 0));
        AppCompatTextView appCompatTextView4 = r75Var.t;
        if (zN0) {
            appCompatTextView4.setText(String.valueOf(coins));
            appCompatTextView3.setText(String.valueOf(bonus));
            linearLayout.getClass();
            linearLayout.setVisibility(0);
        } else {
            appCompatTextView4.setText(String.valueOf(((long) coins) + ((long) bonus)));
            appCompatTextView3.setText("");
            linearLayout.getClass();
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = r75Var.r;
        linearLayout2.getClass();
        linearLayout2.setVisibility(z ? 0 : 8);
        if (!z || account == null) {
            appCompatTextView2.setText("");
        } else {
            appCompatTextView2.setText(this.a.getString(R.string.exp_s, tv.p(account.getVip_expire())));
        }
    }
}
