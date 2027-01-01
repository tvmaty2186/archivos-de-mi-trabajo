package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.NoticeDetail;
import com.newleaf.app.android.victor.view.RoundImageView;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function1;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yi1 extends xe0 {
    public final NoticeDetail l;
    public final Lazy m;
    public final Lazy n;
    public final Handler o;
    public final vi1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi1(FragmentActivity fragmentActivity, NoticeDetail noticeDetail) {
        super(fragmentActivity);
        fragmentActivity.getClass();
        this.l = noticeDetail;
        this.m = a.b(new a5(this, 12));
        this.n = a.b(new vi1(this, 0));
        this.o = new Handler(Looper.getMainLooper());
        this.p = new vi1(this, 1);
    }

    public static void r(String str, String str2) {
        lt8.a.I("m_custom_event", "billboard_click", v10.n("_action", str2, "billboard_info", str));
    }

    @Override // defpackage.qk2
    public final String b() {
        return jl5.h("notice_id_", this.l.get_id());
    }

    @Override // defpackage.td0, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        this.o.removeCallbacks(new oc(9, this.p));
        super.dismiss();
    }

    @Override // defpackage.td0
    public final void h() {
        n(s().s, s().v, 0);
    }

    @Override // defpackage.xe0, defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TextView textView = s().D;
        NoticeDetail noticeDetail = this.l;
        textView.setText(noticeDetail.getTitle());
        s().A.setText(noticeDetail.getContent());
        final int i2 = 0;
        if (noticeDetail.getBonus() > 0) {
            if (xxa.a.n0()) {
                s().t.setBackgroundResource(R.drawable.icon_compensation_bonus_v2);
                TextView textView2 = s().x;
                textView2.getClass();
                goa.u(z69.a(92.0f), textView2);
                ScrollView scrollView = s().w;
                scrollView.getClass();
                goa.u(z69.a(146.0f), scrollView);
            } else {
                s().t.setBackgroundResource(R.drawable.icon_compensation_bonus);
                TextView textView3 = s().x;
                textView3.getClass();
                goa.u(z69.a(127.0f), textView3);
                ScrollView scrollView2 = s().w;
                scrollView2.getClass();
                goa.u(z69.a(171.0f), scrollView2);
            }
            ImageView imageView = s().t;
            imageView.getClass();
            imageView.setVisibility(0);
            TextView textView4 = s().x;
            textView4.getClass();
            textView4.setVisibility(0);
            ConstraintLayout constraintLayout = s().q;
            constraintLayout.getClass();
            constraintLayout.setVisibility(8);
            TextView textView5 = s().x;
            textView5.getClass();
            w34.k(textView5, new Function1(this) { // from class: wi1
                public final /* synthetic */ yi1 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i3 = i2;
                    yi1 yi1Var = this.b;
                    v23 v23Var = (v23) obj;
                    v23Var.getClass();
                    switch (i3) {
                        case 0:
                            v23Var.a(dv9.h(Marker.ANY_NON_NULL_MARKER, yi1Var.l.getBonus()), new yo0(22));
                            boolean zN0 = xxa.a.n0();
                            Context context = yi1Var.d;
                            if (zN0) {
                                v23Var.a(" " + context.getString(R.string.bonus_v2), null);
                            } else {
                                v23Var.a(" " + context.getString(R.string.coins), null);
                            }
                            break;
                        default:
                            NoticeDetail noticeDetail2 = yi1Var.l;
                            v23Var.a(dv9.h(Marker.ANY_NON_NULL_MARKER, noticeDetail2.getWatch_coupon_num()), new yo0(21));
                            int watch_coupon_num = noticeDetail2.getWatch_coupon_num();
                            Context context2 = yi1Var.d;
                            if (watch_coupon_num > 1) {
                                v23Var.a(" " + context2.getString(R.string.coupons), null);
                            } else {
                                v23Var.a(" " + context2.getString(R.string.coupon), null);
                            }
                            break;
                    }
                    return Unit.a;
                }
            });
        } else if (noticeDetail.getWatch_coupon_num() > 0) {
            final int i3 = 1;
            if (noticeDetail.getWatchCouponRange() == 3) {
                TextView textView6 = s().x;
                textView6.getClass();
                goa.u(z69.a(127.0f), textView6);
                ScrollView scrollView3 = s().w;
                scrollView3.getClass();
                goa.u(z69.a(171.0f), scrollView3);
                ImageView imageView2 = s().t;
                imageView2.getClass();
                imageView2.setVisibility(0);
                TextView textView7 = s().x;
                textView7.getClass();
                textView7.setVisibility(0);
                ConstraintLayout constraintLayout2 = s().q;
                constraintLayout2.getClass();
                constraintLayout2.setVisibility(8);
                TextView textView8 = s().x;
                textView8.getClass();
                w34.k(textView8, new Function1(this) { // from class: wi1
                    public final /* synthetic */ yi1 b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i4 = i3;
                        yi1 yi1Var = this.b;
                        v23 v23Var = (v23) obj;
                        v23Var.getClass();
                        switch (i4) {
                            case 0:
                                v23Var.a(dv9.h(Marker.ANY_NON_NULL_MARKER, yi1Var.l.getBonus()), new yo0(22));
                                boolean zN0 = xxa.a.n0();
                                Context context = yi1Var.d;
                                if (zN0) {
                                    v23Var.a(" " + context.getString(R.string.bonus_v2), null);
                                } else {
                                    v23Var.a(" " + context.getString(R.string.coins), null);
                                }
                                break;
                            default:
                                NoticeDetail noticeDetail2 = yi1Var.l;
                                v23Var.a(dv9.h(Marker.ANY_NON_NULL_MARKER, noticeDetail2.getWatch_coupon_num()), new yo0(21));
                                int watch_coupon_num = noticeDetail2.getWatch_coupon_num();
                                Context context2 = yi1Var.d;
                                if (watch_coupon_num > 1) {
                                    v23Var.a(" " + context2.getString(R.string.coupons), null);
                                } else {
                                    v23Var.a(" " + context2.getString(R.string.coupon), null);
                                }
                                break;
                        }
                        return Unit.a;
                    }
                });
                s().t.setBackgroundResource(R.drawable.icon_compensation_coupon);
            } else {
                ImageView imageView3 = s().t;
                imageView3.getClass();
                imageView3.setVisibility(8);
                TextView textView9 = s().x;
                textView9.getClass();
                textView9.setVisibility(8);
                ConstraintLayout constraintLayout3 = s().q;
                constraintLayout3.getClass();
                constraintLayout3.setVisibility(0);
                Set set = x94.a;
                String watchCouponPic = noticeDetail.getWatchCouponPic();
                RoundImageView roundImageView = s().u;
                roundImageView.getClass();
                x94.g(watchCouponPic, roundImageView, Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(z69.a(75.0f)), Integer.valueOf(z69.a(100.0f))), false, false, false, null, 8088);
                s().y.setText(noticeDetail.getWatchCouponTitle());
                TextView textView10 = s().C;
                Locale locale = Locale.ENGLISH;
                String string = getContext().getString(R.string.expires_time);
                string.getClass();
                textView10.setText(String.format(locale, string, Arrays.copyOf(new Object[]{Integer.valueOf(noticeDetail.getWatchCouponExpireDay())}, 1)));
                TextView textView11 = s().B;
                int watch_coupon_num = noticeDetail.getWatch_coupon_num();
                Context context = this.d;
                textView11.setText(watch_coupon_num > 1 ? dv9.f(noticeDetail.getWatch_coupon_num(), context.getString(R.string.coupons)) : dv9.f(noticeDetail.getWatch_coupon_num(), context.getString(R.string.coupon)));
            }
        }
        goa.n(new vi1(this, 2), s().s);
        s().z.setText(noticeDetail.getOk_button_text());
        goa.n(new com.newleaf.app.android.victor.dialog.a(this, i2), s().z);
        n(s().s, s().v, 0);
        pj2 pj2VarS = s();
        if (pj2VarS != null) {
            pj2VarS.w.post(new u81(pj2VarS, 6));
        }
    }

    public final pj2 s() {
        return (pj2) this.m.getValue();
    }

    @Override // defpackage.xe0, defpackage.td0, android.app.Dialog
    public final void show() {
        super.show();
        NoticeDetail noticeDetail = this.l;
        r(c94.H(noticeDetail), "show");
        if (noticeDetail.getBonus() > 0 || noticeDetail.getWatch_coupon_num() <= 0) {
            return;
        }
        lt8.a.r0(TTEDPEventConstants.EDP_EVENT_NAME_PAGE_SHOW, noticeDetail.getWatch_coupon_book_id(), noticeDetail.getWatchCouponRange() == 3 ? "universal_movie_ticket" : "movie_ticket", noticeDetail.getWatchCouponExpireDay(), noticeDetail.getWatch_coupon_num(), "discover", "discover", "compensate_popup", "1");
    }
}
