package defpackage;

import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.library.bean.CouponBean;
import com.newleaf.app.android.victor.profile.myprops.coupons.MyCouponsFragment;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class js6 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ MyCouponsFragment a;
    public final /* synthetic */ FragmentActivity b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js6(MyCouponsFragment myCouponsFragment, FragmentActivity fragmentActivity) {
        super(myCouponsFragment, 4, R.layout.item_coupon);
        this.a = myCouponsFragment;
        this.b = fragmentActivity;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, CouponBean couponBean) {
        int color;
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        holder.getClass();
        couponBean.getClass();
        super.onBindViewHolder(holder, couponBean);
        boolean z = holder.getDataBinding() instanceof m75;
        FragmentActivity fragmentActivity = this.b;
        MyCouponsFragment myCouponsFragment = this.a;
        if (z) {
            w7b dataBinding = holder.getDataBinding();
            dataBinding.getClass();
            m75 m75Var = (m75) dataBinding;
            RoundImageView roundImageView = m75Var.q;
            TextView textView = m75Var.t;
            TextView textView2 = m75Var.u;
            textView2.setText(couponBean.getBookRange() == 3 ? myCouponsFragment.getString(R.string.universal_coupon) : couponBean.getBook_title());
            w34.m(textView2);
            CharSequence text = textView2.getText();
            if (text != null) {
                text.toString();
            }
            if (couponBean.getBookRange() == 3) {
                Set set = x94.a;
                Integer numValueOf2 = Integer.valueOf(R.drawable.img_universal_coupons);
                roundImageView.getClass();
                x94.l(numValueOf2, roundImageView, z69.a(2.0f), numValueOf, new Pair(88, 114), 3792);
            } else {
                Set set2 = x94.a;
                String book_pic = couponBean.getBook_pic();
                roundImageView.getClass();
                x94.m(book_pic, roundImageView, z69.a(2.0f), numValueOf, null, null, null, new Pair(Integer.valueOf(z69.a(88.0f)), Integer.valueOf(z69.a(114.0f))), false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(88.0f)), null, null, 6, null), 7792);
            }
            if (couponBean.getStartAt() > 0) {
                color = pq1.getColor(fragmentActivity, R.color.texticon_yellow_normal);
            } else {
                color = couponBean.getAboutToExpire() ? pq1.getColor(fragmentActivity, R.color.color_e83a57) : pq1.getColor(fragmentActivity, R.color.texticon_secondary_active);
            }
            textView.setTextColor(color);
            if (couponBean.getOnline_count_down() > 0) {
                Locale locale = Locale.ENGLISH;
                String string = myCouponsFragment.getString(R.string.coupon_valid_from_time);
                string.getClass();
                textView.setText(String.format(locale, string, Arrays.copyOf(new Object[]{mq5.h0(couponBean.getStartAt() * 1000)}, 1)));
            } else if (couponBean.getStartAt() > 0) {
                Locale locale2 = Locale.ENGLISH;
                String string2 = myCouponsFragment.getString(R.string.coupon_valid_from_time);
                string2.getClass();
                textView.setText(String.format(locale2, string2, Arrays.copyOf(new Object[]{mq5.h0(couponBean.getStartAt() * 1000)}, 1)));
            } else {
                Locale locale3 = Locale.ENGLISH;
                String string3 = myCouponsFragment.getString(R.string.expires_time);
                string3.getClass();
                textView.setText(String.format(locale3, string3, Arrays.copyOf(new Object[]{mq5.A(couponBean.getExpiredAt())}, 1)));
            }
        }
        goa.n(new ts2(couponBean, myCouponsFragment, holder, this, fragmentActivity, 4), holder.itemView);
    }
}
