package com.newleaf.app.android.victor.appchannel;

import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import defpackage.b65;
import defpackage.w7b;
import defpackage.xxa;
import defpackage.z69;
import java.util.Arrays;
import java.util.Locale;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a extends QuickMultiTypeViewHolder {
    public final /* synthetic */ AppChannelActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppChannelActivity appChannelActivity) {
        super(appChannelActivity, 4, R.layout.item_app_task_daily_claim_view);
        this.a = appChannelActivity;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, AppInfoBean.TaskDetailBean.RewardBean rewardBean) {
        holder.getClass();
        rewardBean.getClass();
        super.onBindViewHolder(holder, rewardBean);
        w7b dataBinding = holder.getDataBinding();
        dataBinding.getClass();
        b65 b65Var = (b65) dataBinding;
        ImageView imageView = b65Var.s;
        ImageView imageView2 = b65Var.r;
        ConstraintLayout constraintLayout = b65Var.q;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        layoutParams.width = ((z69.i() - z69.a(66.0f)) - (z69.a(5.0f) * 6)) / 7;
        constraintLayout.setLayoutParams(layoutParams);
        b65Var.t.setText(Marker.ANY_NON_NULL_MARKER + rewardBean.getReward_num());
        TextView textView = b65Var.u;
        Locale locale = Locale.ENGLISH;
        AppChannelActivity appChannelActivity = this.a;
        String string = appChannelActivity.getString(R.string.day_number);
        string.getClass();
        textView.setText(String.format(locale, string, Arrays.copyOf(new Object[]{Integer.valueOf(getPosition(holder) + 1)}, 1)));
        int position = getPosition(holder);
        if (position == 2 || position == 6) {
            imageView2.setImageResource(R.drawable.selector_sign_in_gift_icon);
        } else if (xxa.a.n0()) {
            imageView2.setImageResource(R.drawable.icon_bonus_16);
        } else {
            imageView2.setImageResource(R.drawable.selector_rewards_bonus10_icon);
        }
        int status = rewardBean.getStatus();
        if (status == 0) {
            if (appChannelActivity.J == getPosition(holder) + 1) {
                constraintLayout.setSelected(true);
                constraintLayout.setEnabled(true);
            } else {
                constraintLayout.setSelected(false);
                constraintLayout.setEnabled(true);
            }
            imageView2.setEnabled(true);
            imageView.getClass();
            imageView.setVisibility(8);
            return;
        }
        if (status == 1) {
            constraintLayout.setSelected(true);
            constraintLayout.setEnabled(true);
            imageView2.setEnabled(true);
            imageView.getClass();
            imageView.setVisibility(8);
            return;
        }
        if (status != 2) {
            return;
        }
        constraintLayout.setSelected(false);
        constraintLayout.setEnabled(false);
        imageView2.setEnabled(false);
        imageView.getClass();
        imageView.setVisibility(0);
    }
}
