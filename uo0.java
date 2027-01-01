package defpackage;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.profile.wallet.BonusValidityRecordActivity;
import com.newleaf.app.android.victor.view.RewardCoinsCountDownText;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class uo0 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ BonusValidityRecordActivity a;
    public final /* synthetic */ ObservableListMultiTypeAdapter b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uo0(BonusValidityRecordActivity bonusValidityRecordActivity, ObservableListMultiTypeAdapter observableListMultiTypeAdapter) {
        super(bonusValidityRecordActivity, 4, R.layout.item_bonus_validity_record_layout);
        this.a = bonusValidityRecordActivity;
        this.b = observableListMultiTypeAdapter;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, Account.WillExpireBonusInfo willExpireBonusInfo) {
        Object obj;
        Object obj2;
        bt1 bt1Var;
        bt1 bt1Var2;
        holder.getClass();
        willExpireBonusInfo.getClass();
        super.onBindViewHolder(holder, willExpireBonusInfo);
        int position = getPosition(holder);
        w7b dataBinding = holder.getDataBinding();
        dataBinding.getClass();
        q65 q65Var = (q65) dataBinding;
        RewardCoinsCountDownText rewardCoinsCountDownText = q65Var.t;
        View view = q65Var.v;
        ConstraintLayout constraintLayout = q65Var.q;
        int i2 = BonusValidityRecordActivity.H;
        BonusValidityRecordActivity bonusValidityRecordActivity = this.a;
        ObservableArrayList observableArrayList = ((vo0) bonusValidityRecordActivity.D()).g;
        int size = observableArrayList.size();
        int i3 = 0;
        do {
            obj = null;
            if (i3 >= size) {
                obj2 = null;
                break;
            } else {
                obj2 = observableArrayList.get(i3);
                i3++;
            }
        } while (!(obj2 instanceof ed8));
        if ((obj2 != null ? ((vo0) bonusValidityRecordActivity.D()).g.size() - 1 : ((vo0) bonusValidityRecordActivity.D()).g.size()) > 2) {
            ObservableArrayList observableArrayList2 = ((vo0) bonusValidityRecordActivity.D()).g;
            int size2 = observableArrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = observableArrayList2.get(i4);
                i4++;
                if (obj3 instanceof ed8) {
                    obj = obj3;
                    break;
                }
            }
            if (position == (obj != null ? 1 : 0)) {
                view.getClass();
                view.setVisibility(8);
                constraintLayout.setBackgroundResource(R.drawable.bg_141414_top_corner4);
            } else if (position == this.b.getItemCount() - 2) {
                view.getClass();
                view.setVisibility(0);
                constraintLayout.setBackgroundResource(R.drawable.bg_141414_bottom_corner4);
            } else {
                view.getClass();
                view.setVisibility(0);
                constraintLayout.setBackgroundResource(R.color.backgrounds_background_2);
            }
        } else {
            view.getClass();
            view.setVisibility(8);
            constraintLayout.setBackgroundResource(R.drawable.bg_141414_corner_4);
        }
        q65Var.s.setText(String.valueOf(willExpireBonusInfo.getNum()));
        if (willExpireBonusInfo.getCount_down() > 0) {
            rewardCoinsCountDownText.setTextColor(pq1.getColor(bonusValidityRecordActivity, R.color.texticon_yellow_normal));
            long count_down = willExpireBonusInfo.getCount_down();
            rewardCoinsCountDownText.setText(rewardCoinsCountDownText.h(count_down));
            if (rewardCoinsCountDownText.f2379h != null) {
                ab6 ab6Var = ct1.a;
                if (ab6Var.B().containsKey(1000)) {
                    Object obj4 = ab6Var.B().get(1000);
                    obj4.getClass();
                    bt1Var2 = (bt1) obj4;
                } else {
                    bt1Var2 = new bt1(1000);
                    ab6Var.B().put(1000, bt1Var2);
                }
                k17 k17Var = rewardCoinsCountDownText.f2379h;
                k17Var.getClass();
                bt1Var2.d(k17Var);
            }
            rewardCoinsCountDownText.f2380i = count_down;
            rewardCoinsCountDownText.f2379h = new k17(rewardCoinsCountDownText, 7);
            ab6 ab6Var2 = ct1.a;
            if (ab6Var2.B().containsKey(1000)) {
                Object obj5 = ab6Var2.B().get(1000);
                obj5.getClass();
                bt1Var = (bt1) obj5;
            } else {
                bt1Var = new bt1(1000);
                ab6Var2.B().put(1000, bt1Var);
            }
            k17 k17Var2 = rewardCoinsCountDownText.f2379h;
            k17Var2.getClass();
            bt1Var.b(bonusValidityRecordActivity, 0L, k17Var2);
        } else {
            rewardCoinsCountDownText.setTextColor(pq1.getColor(bonusValidityRecordActivity, R.color.texticon_primary));
            rewardCoinsCountDownText.setText(mq5.f0(willExpireBonusInfo.getExpire_time() * 1000));
        }
        q65Var.r.setImageResource(xxa.a.n0() ? R.drawable.icon_bonus_16 : R.drawable.icon_coins_16);
    }
}
