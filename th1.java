package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.bean.CommonCouponsBean;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.view.RoundImageView;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class th1 extends xe0 {
    public final CommonCouponsBean l;
    public final int m;
    public final String n;
    public final Lazy o;
    public Function0 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th1(Context context, CommonCouponsBean commonCouponsBean, int i2, String str) {
        super(context);
        context.getClass();
        this.l = commonCouponsBean;
        this.m = i2;
        this.n = str;
        this.o = a.b(new a5(this, 10));
    }

    @Override // defpackage.qk2
    public final String b() {
        return jl5.h("book_id_", this.l.getBookId());
    }

    @Override // defpackage.td0
    public final void h() {
        u();
    }

    @Override // defpackage.xe0, defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        nj2 nj2Var = (nj2) this.o.getValue();
        Set set = x94.a;
        LottieAnimationView lottieAnimationView = nj2Var.t;
        TextView textView = nj2Var.w;
        TextView textView2 = nj2Var.v;
        TextView textView3 = nj2Var.x;
        TextView textView4 = nj2Var.u;
        lottieAnimationView.getClass();
        x94.d("common_coupons_dialog_fireworks.json", lottieAnimationView, null);
        CommonCouponsBean commonCouponsBean = this.l;
        int earnCoupons = commonCouponsBean.getEarnCoupons();
        Locale locale = Locale.ENGLISH;
        String string = getContext().getString(R.string.text_earned_num_coupon);
        string.getClass();
        final int i2 = 1;
        String str = String.format(locale, string, Arrays.copyOf(new Object[]{Integer.valueOf(earnCoupons)}, 1));
        final int i3 = 0;
        int iT = StringsKt.T(str, String.valueOf(earnCoupons), 0, false, 6);
        int iA = v10.a(earnCoupons, iT);
        if (iT != -1) {
            String string2 = getContext().getString(R.string.text_earned_num_coupon);
            string2.getClass();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(String.format(locale, string2, Arrays.copyOf(new Object[]{Integer.valueOf(earnCoupons)}, 1)));
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(z69.a(32.0f)), iT, iA, 33);
            textView3.setText(spannableStringBuilder);
        } else {
            textView3.setText(str);
        }
        String bookPic = commonCouponsBean.getBookPic();
        RoundImageView roundImageView = nj2Var.s;
        roundImageView.getClass();
        x94.m(bookPic, roundImageView, z69.a(6.0f), Integer.valueOf(R.drawable.icon_poster_default), null, null, null, new Pair(Integer.valueOf(z69.a(149.0f)), Integer.valueOf(z69.a(198.0f))), false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(149.0f)), null, null, 6, null), 7792);
        if (t()) {
            String strI0 = mq5.i0(commonCouponsBean.getOnlineAt(), "yyyy/MMM/d");
            String string3 = getContext().getString(R.string.subscribe_obtain_coupon_use_desc);
            string3.getClass();
            textView2.setText(String.format(locale, string3, Arrays.copyOf(new Object[]{String.valueOf(commonCouponsBean.getEarnCoupons()), strI0}, 2)));
            textView4.setText(getContext().getString(R.string.text_claim_coupon_tomorrow));
            String string4 = getContext().getString(R.string.subscribe_obtain_coupon_use_time);
            string4.getClass();
            textView.setText(String.format(locale, string4, Arrays.copyOf(new Object[]{strI0}, 1)));
        } else {
            if (commonCouponsBean.getCouponExpDays() > 1) {
                String string5 = getContext().getString(R.string.coupon_desc_s);
                string5.getClass();
                textView2.setText(String.format(locale, string5, Arrays.copyOf(new Object[]{Integer.valueOf(commonCouponsBean.getCouponExpDays())}, 1)));
            } else {
                String string6 = getContext().getString(R.string.coupon_desc);
                string6.getClass();
                textView2.setText(String.format(locale, string6, Arrays.copyOf(new Object[]{Integer.valueOf(commonCouponsBean.getCouponExpDays())}, 1)));
            }
            textView4.setText(getContext().getString(R.string.watch_now));
            if (commonCouponsBean.getCouponExpDays() > 1) {
                String string7 = getContext().getString(R.string.coupon_desc_s);
                string7.getClass();
                textView.setText(String.format(locale, string7, Arrays.copyOf(new Object[]{Integer.valueOf(commonCouponsBean.getCouponExpDays())}, 1)));
            } else {
                String string8 = getContext().getString(R.string.coupon_desc);
                string8.getClass();
                textView.setText(String.format(locale, string8, Arrays.copyOf(new Object[]{Integer.valueOf(commonCouponsBean.getCouponExpDays())}, 1)));
            }
        }
        goa.n(new Function0(this) { // from class: sh1
            public final /* synthetic */ th1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                th1 th1Var = this.b;
                switch (i4) {
                    case 0:
                        CommonCouponsBean commonCouponsBean2 = th1Var.l;
                        if (th1Var.t()) {
                            lt8.a.r0("claim_it_tomorrow", commonCouponsBean2.getBookId(), "movie_ticket", (int) (commonCouponsBean2.getCouponsValidCountdown() / 86400), commonCouponsBean2.getEarnCoupons(), th1Var.r(), th1Var.s(), "reserve", th1Var.n);
                        } else {
                            lt8.a.r0("watch_now", commonCouponsBean2.getBookId(), "movie_ticket", commonCouponsBean2.getCouponExpDays(), commonCouponsBean2.getEarnCoupons(), "discover", "discover", "daily_coupons_popup", "1");
                            Context context = th1Var.getContext();
                            context.getClass();
                            com.newleaf.app.android.victor.common.a.f(context, commonCouponsBean2.getBookId(), commonCouponsBean2.getBookType(), null, null, th1Var.r(), false, 97003, ji1.j(1, 97003, 1), commonCouponsBean2.getStart_play(), null, null, null, false, 0, 0, null, null, null, null, null, false, false, 536869212);
                        }
                        th1Var.dismiss();
                        Function0 function0 = th1Var.p;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        break;
                    default:
                        th1Var.dismiss();
                        CommonCouponsBean commonCouponsBean3 = th1Var.l;
                        Function0 function1 = th1Var.p;
                        if (function1 != null) {
                            function1.invoke();
                        }
                        if (th1Var.t()) {
                            lt8.a.r0("close", commonCouponsBean3.getBookId(), "movie_ticket", (int) (commonCouponsBean3.getCouponsValidCountdown() / 86400), commonCouponsBean3.getEarnCoupons(), th1Var.r(), th1Var.s(), "reserve", th1Var.n);
                        } else {
                            lt8.a.r0("close", commonCouponsBean3.getBookId(), "movie_ticket", commonCouponsBean3.getCouponExpDays(), commonCouponsBean3.getEarnCoupons(), "discover", "discover", "daily_coupons_popup", "1");
                        }
                        break;
                }
                return Unit.a;
            }
        }, textView4);
        goa.n(new Function0(this) { // from class: sh1
            public final /* synthetic */ th1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                th1 th1Var = this.b;
                switch (i4) {
                    case 0:
                        CommonCouponsBean commonCouponsBean2 = th1Var.l;
                        if (th1Var.t()) {
                            lt8.a.r0("claim_it_tomorrow", commonCouponsBean2.getBookId(), "movie_ticket", (int) (commonCouponsBean2.getCouponsValidCountdown() / 86400), commonCouponsBean2.getEarnCoupons(), th1Var.r(), th1Var.s(), "reserve", th1Var.n);
                        } else {
                            lt8.a.r0("watch_now", commonCouponsBean2.getBookId(), "movie_ticket", commonCouponsBean2.getCouponExpDays(), commonCouponsBean2.getEarnCoupons(), "discover", "discover", "daily_coupons_popup", "1");
                            Context context = th1Var.getContext();
                            context.getClass();
                            com.newleaf.app.android.victor.common.a.f(context, commonCouponsBean2.getBookId(), commonCouponsBean2.getBookType(), null, null, th1Var.r(), false, 97003, ji1.j(1, 97003, 1), commonCouponsBean2.getStart_play(), null, null, null, false, 0, 0, null, null, null, null, null, false, false, 536869212);
                        }
                        th1Var.dismiss();
                        Function0 function0 = th1Var.p;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        break;
                    default:
                        th1Var.dismiss();
                        CommonCouponsBean commonCouponsBean3 = th1Var.l;
                        Function0 function1 = th1Var.p;
                        if (function1 != null) {
                            function1.invoke();
                        }
                        if (th1Var.t()) {
                            lt8.a.r0("close", commonCouponsBean3.getBookId(), "movie_ticket", (int) (commonCouponsBean3.getCouponsValidCountdown() / 86400), commonCouponsBean3.getEarnCoupons(), th1Var.r(), th1Var.s(), "reserve", th1Var.n);
                        } else {
                            lt8.a.r0("close", commonCouponsBean3.getBookId(), "movie_ticket", commonCouponsBean3.getCouponExpDays(), commonCouponsBean3.getEarnCoupons(), "discover", "discover", "daily_coupons_popup", "1");
                        }
                        break;
                }
                return Unit.a;
            }
        }, nj2Var.r);
        u();
    }

    @Override // defpackage.xe0
    public final void q() {
        LottieAnimationView lottieAnimationView = ((nj2) this.o.getValue()).t;
        lottieAnimationView.d();
        lottieAnimationView.setImageDrawable(null);
    }

    public final String r() {
        switch (this.m) {
            case 1:
            case 3:
            case 4:
                return "discover";
            case 2:
            case 5:
                return "player";
            case 6:
                return "for_you";
            case 7:
                return "my_vip";
            case 8:
                return "sub_cancel";
            case 9:
                return "store";
            case 10:
                return "earn_rewards";
            default:
                return "";
        }
    }

    public final String s() {
        switch (this.m) {
            case 1:
                return "banner";
            case 2:
                return "player";
            case 3:
            case 7:
            case 8:
            case 9:
            case 10:
                return "story_detail";
            case 4:
                return "trailer_shelf";
            case 5:
                return "player_exit";
            case 6:
                return "for_you";
            default:
                return "";
        }
    }

    @Override // defpackage.xe0, defpackage.td0, android.app.Dialog
    public final void show() {
        try {
            super.show();
            boolean zT = t();
            CommonCouponsBean commonCouponsBean = this.l;
            if (zT) {
                lt8.a.r0(TTEDPEventConstants.EDP_EVENT_NAME_PAGE_SHOW, commonCouponsBean.getBookId(), "movie_ticket", (int) (commonCouponsBean.getCouponsValidCountdown() / 86400), commonCouponsBean.getEarnCoupons(), r(), s(), "reserve", this.n);
            } else {
                lt8.a.r0(TTEDPEventConstants.EDP_EVENT_NAME_PAGE_SHOW, commonCouponsBean.getBookId(), "movie_ticket", commonCouponsBean.getCouponExpDays(), commonCouponsBean.getEarnCoupons(), "discover", "discover", "daily_coupons_popup", "1");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean t() {
        return this.l.getOnlineAt() > 0;
    }

    public final void u() {
        Lazy lazy = this.o;
        try {
            l(((nj2) lazy.getValue()).r, ((nj2) lazy.getValue()).q, o(300, i(300)), 8);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
