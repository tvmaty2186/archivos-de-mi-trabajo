package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.login.LoginNewActivity;
import com.newleaf.app.android.victor.util.g;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yz5 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ LoginNewActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz5(LoginNewActivity loginNewActivity) {
        super(loginNewActivity, 4, R.layout.item_last_login_channel_layout);
        this.a = loginNewActivity;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x009c  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:24:0x00cd  */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, qz5 qz5Var) {
        holder.getClass();
        qz5Var.getClass();
        super.onBindViewHolder(holder, qz5Var);
        if (holder.getDataBinding() instanceof x95) {
            w7b dataBinding = holder.getDataBinding();
            dataBinding.getClass();
            x95 x95Var = (x95) dataBinding;
            AppCompatTextView appCompatTextView = x95Var.s;
            ImageView imageView = x95Var.q;
            ImageView imageView2 = x95Var.r;
            View view = x95Var.u;
            TextView textView = x95Var.t;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = z69.a(300.0f);
            view.setLayoutParams(layoutParams);
            textView.setBackground(LoginNewActivity.M());
            textView.setPadding(ji1.x() ? z69.a(29.0f) : z69.a(10.0f), z69.a(1.0f), ji1.x() ? z69.a(10.0f) : z69.a(29.0f), 0);
            UserInfo userInfoB = xxa.a.B();
            int welcome_bonus = userInfoB != null ? userInfoB.getWelcome_bonus() : 0;
            LoginNewActivity loginNewActivity = this.a;
            if (welcome_bonus > 0) {
                g gVar = g.a;
                if (g.m() == 0) {
                    textView.setVisibility(0);
                    imageView2.getClass();
                    imageView2.setVisibility(0);
                    textView.setText(loginNewActivity.getString(R.string.get_coins_for_first_login, Integer.valueOf(welcome_bonus)));
                } else {
                    g gVar2 = g.a;
                    if (g.m() != 0) {
                        textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), goa.e(10.0f), textView.getPaddingBottom());
                        textView.setText(loginNewActivity.getString(R.string.last_login));
                        textView.setVisibility(0);
                        imageView2.getClass();
                        imageView2.setVisibility(8);
                    } else {
                        textView.setVisibility(8);
                        imageView2.getClass();
                        imageView2.setVisibility(8);
                    }
                }
            } else {
                g gVar3 = g.a;
                if (g.m() != 0) {
                    textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), goa.e(10.0f), textView.getPaddingBottom());
                    textView.setText(loginNewActivity.getString(R.string.last_login));
                    textView.setVisibility(0);
                    imageView2.getClass();
                    imageView2.setVisibility(8);
                } else {
                    textView.setVisibility(8);
                    imageView2.getClass();
                    imageView2.setVisibility(8);
                }
            }
            int i2 = qz5Var.n;
            String str = qz5Var.m;
            Integer numValueOf = Integer.valueOf(i2);
            if (i2 == 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : R.drawable.bg_3e67b5_corner_4;
            int i3 = qz5Var.o;
            Integer numValueOf2 = i3 != 0 ? Integer.valueOf(i3) : null;
            int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : R.color.white;
            view.setBackgroundResource(iIntValue);
            int i4 = qz5Var.k;
            if (i4 == 4) {
                imageView.setImageResource(R.drawable.icon_email_black);
            } else if (i4 != 5) {
                imageView.setImageResource(qz5Var.l);
            } else {
                imageView.setImageResource(R.drawable.icon_tiktok);
            }
            appCompatTextView.setText(str);
            appCompatTextView.setTextColor(pq1.getColor(loginNewActivity, iIntValue2));
            view.setContentDescription(str);
            goa.n(new r55(12, loginNewActivity, qz5Var), view);
        }
    }
}
