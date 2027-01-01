package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.PlayCompletedFeedBack;
import com.newleaf.app.android.victor.hall.bean.PlayCompletedFeedbackCouponsBean;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.util.g;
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
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class vj1 extends td0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4388h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PlayCompletedFeedbackCouponsBean.CouponInfo f4389i;
    public final PlayCompletedFeedBack.CompleteBook j;
    public final Lazy k;
    public Pair l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj1(Context context, boolean z, PlayCompletedFeedbackCouponsBean.CouponInfo couponInfo, PlayCompletedFeedBack.CompleteBook completeBook) {
        super(context, R.style.commonDialog);
        context.getClass();
        couponInfo.getClass();
        completeBook.getClass();
        this.f4388h = z;
        this.f4389i = couponInfo;
        this.j = completeBook;
        this.k = a.b(new a5(this, 15));
    }

    @Override // defpackage.td0
    public final void h() {
        try {
            s();
            rj2 rj2VarP = p();
            if (rj2VarP != null) {
                rj2VarP.d.post(new im0(13, rj2VarP, this));
            }
            r();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        String str;
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        super.onCreate(bundle);
        rj2 rj2VarP = p();
        ImageView imageView = rj2VarP.s;
        TextView textView = rj2VarP.y;
        TextView textView2 = rj2VarP.A;
        TextView textView3 = rj2VarP.z;
        TextView textView4 = rj2VarP.x;
        final int i2 = 0;
        goa.n(new Function0(this) { // from class: uj1
            public final /* synthetic */ vj1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                vj1 vj1Var = this.b;
                switch (i3) {
                    case 0:
                        vj1Var.dismiss();
                        lt8.a.V("close", vj1Var.j.getBookId(), vj1Var.f4389i.getBookId(), vj1Var.f4388h ? "like" : "dislike");
                        vj1Var.q("close");
                        return Unit.a;
                    case 1:
                        vj1Var.t();
                        vj1Var.dismiss();
                        lt8.a.V("coupons", vj1Var.j.getBookId(), vj1Var.f4389i.getBookId(), vj1Var.f4388h ? "like" : "dislike");
                        return Unit.a;
                    case 2:
                        vj1Var.t();
                        vj1Var.dismiss();
                        lt8.a.V("watch_now", vj1Var.j.getBookId(), vj1Var.f4389i.getBookId(), vj1Var.f4388h ? "like" : "dislike");
                        vj1Var.q("watch_now");
                        return Unit.a;
                    default:
                        boolean z = vj1Var.f4388h;
                        PlayCompletedFeedbackCouponsBean.CouponInfo couponInfo = vj1Var.f4389i;
                        PlayCompletedFeedBack.CompleteBook completeBook = vj1Var.j;
                        if (z) {
                            try {
                                vj1Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://play.google.com/store/apps/details?id=" + vj1Var.getContext().getPackageName())));
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            g58 g58Var = g.b;
                            if (g58Var == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            l lVar = xxa.a;
                            int iIntValue = g58Var.b(0, "user_payment_total_count_" + lVar.A()).intValue() + 1;
                            g58 g58Var2 = g.b;
                            if (g58Var2 == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            g58Var2.h(iIntValue, "user_payment_total_count_" + lVar.A());
                            lt8.a.V("rate", completeBook.getBookId(), couponInfo.getBookId(), z ? "like" : "dislike");
                            break;
                        } else {
                            String strJ = iw6.J("Rate Us", "1", "17", completeBook.getBookTitle(), "ticketForm");
                            if (strJ != null) {
                                vj1Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strJ)));
                            }
                            lt8.a.V("feedback", completeBook.getBookId(), couponInfo.getBookId(), z ? "like" : "dislike");
                        }
                        return Unit.a;
                }
            }
        }, imageView);
        TextView textView5 = rj2VarP.w;
        textView5.getClass();
        boolean z = this.f4388h;
        textView5.setText(z ? getContext().getString(R.string.text_enjoyed_feedback_content) : getContext().getString(R.string.text_dislike_feedback_content));
        textView2.setText(z ? getContext().getString(R.string.rate_us) : getContext().getString(R.string.text_more_feedback));
        PlayCompletedFeedbackCouponsBean.CouponInfo couponInfo = this.f4389i;
        textView.setText(couponInfo.getBookTitle());
        couponInfo.getBookTitle();
        if (couponInfo.isPreview() == 1) {
            Locale locale = Locale.ENGLISH;
            String string = getContext().getString(R.string.coupon_valid_from_time);
            string.getClass();
            textView4.setText(String.format(locale, string, Arrays.copyOf(new Object[]{mq5.h0(couponInfo.getOnlineAt() * 1000)}, 1)));
        } else {
            Locale locale2 = Locale.ENGLISH;
            String string2 = getContext().getString(R.string.expires_time);
            string2.getClass();
            textView4.setText(String.format(locale2, string2, Arrays.copyOf(new Object[]{mq5.h0(couponInfo.getCouponExpireTime() * 1000)}, 1)));
        }
        textView4.getClass();
        CharSequence text = textView4.getText();
        if (text != null) {
            text.toString();
        }
        try {
            int i3 = Integer.parseInt(couponInfo.getCouponNum());
            if (i3 > 1) {
                str = i3 + " " + getContext().getString(R.string.coupons);
            } else {
                str = i3 + " " + getContext().getString(R.string.coupon);
            }
            textView3.setText(str);
            CharSequence text2 = textView3.getText();
            if (text2 != null) {
                text2.toString();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        r();
        Set set = x94.a;
        String bookPic = this.j.getBookPic();
        ImageView imageView2 = rj2VarP.u;
        imageView2.getClass();
        x94.m(bookPic, imageView2, z69.a(10.0f), numValueOf, null, null, null, this.l, false, false, false, null, 15984);
        String bookPic2 = couponInfo.getBookPic();
        RoundImageView roundImageView = rj2VarP.t;
        roundImageView.getClass();
        x94.m(bookPic2, roundImageView, z69.a(6.0f), numValueOf, null, null, null, new Pair(Integer.valueOf(z69.a(75.0f)), Integer.valueOf(z69.a(100.0f))), false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(75.0f)), null, null, 6, null), 7792);
        final int i4 = 1;
        goa.n(new Function0(this) { // from class: uj1
            public final /* synthetic */ vj1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                vj1 vj1Var = this.b;
                switch (i5) {
                    case 0:
                        vj1Var.dismiss();
                        lt8.a.V("close", vj1Var.j.getBookId(), vj1Var.f4389i.getBookId(), vj1Var.f4388h ? "like" : "dislike");
                        vj1Var.q("close");
                        return Unit.a;
                    case 1:
                        vj1Var.t();
                        vj1Var.dismiss();
                        lt8.a.V("coupons", vj1Var.j.getBookId(), vj1Var.f4389i.getBookId(), vj1Var.f4388h ? "like" : "dislike");
                        return Unit.a;
                    case 2:
                        vj1Var.t();
                        vj1Var.dismiss();
                        lt8.a.V("watch_now", vj1Var.j.getBookId(), vj1Var.f4389i.getBookId(), vj1Var.f4388h ? "like" : "dislike");
                        vj1Var.q("watch_now");
                        return Unit.a;
                    default:
                        boolean z2 = vj1Var.f4388h;
                        PlayCompletedFeedbackCouponsBean.CouponInfo couponInfo2 = vj1Var.f4389i;
                        PlayCompletedFeedBack.CompleteBook completeBook = vj1Var.j;
                        if (z2) {
                            try {
                                vj1Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://play.google.com/store/apps/details?id=" + vj1Var.getContext().getPackageName())));
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                            g58 g58Var = g.b;
                            if (g58Var == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            l lVar = xxa.a;
                            int iIntValue = g58Var.b(0, "user_payment_total_count_" + lVar.A()).intValue() + 1;
                            g58 g58Var2 = g.b;
                            if (g58Var2 == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            g58Var2.h(iIntValue, "user_payment_total_count_" + lVar.A());
                            lt8.a.V("rate", completeBook.getBookId(), couponInfo2.getBookId(), z2 ? "like" : "dislike");
                            break;
                        } else {
                            String strJ = iw6.J("Rate Us", "1", "17", completeBook.getBookTitle(), "ticketForm");
                            if (strJ != null) {
                                vj1Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strJ)));
                            }
                            lt8.a.V("feedback", completeBook.getBookId(), couponInfo2.getBookId(), z2 ? "like" : "dislike");
                        }
                        return Unit.a;
                }
            }
        }, rj2VarP.q);
        final int i5 = 2;
        goa.n(new Function0(this) { // from class: uj1
            public final /* synthetic */ vj1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                vj1 vj1Var = this.b;
                switch (i6) {
                    case 0:
                        vj1Var.dismiss();
                        lt8.a.V("close", vj1Var.j.getBookId(), vj1Var.f4389i.getBookId(), vj1Var.f4388h ? "like" : "dislike");
                        vj1Var.q("close");
                        return Unit.a;
                    case 1:
                        vj1Var.t();
                        vj1Var.dismiss();
                        lt8.a.V("coupons", vj1Var.j.getBookId(), vj1Var.f4389i.getBookId(), vj1Var.f4388h ? "like" : "dislike");
                        return Unit.a;
                    case 2:
                        vj1Var.t();
                        vj1Var.dismiss();
                        lt8.a.V("watch_now", vj1Var.j.getBookId(), vj1Var.f4389i.getBookId(), vj1Var.f4388h ? "like" : "dislike");
                        vj1Var.q("watch_now");
                        return Unit.a;
                    default:
                        boolean z2 = vj1Var.f4388h;
                        PlayCompletedFeedbackCouponsBean.CouponInfo couponInfo2 = vj1Var.f4389i;
                        PlayCompletedFeedBack.CompleteBook completeBook = vj1Var.j;
                        if (z2) {
                            try {
                                vj1Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://play.google.com/store/apps/details?id=" + vj1Var.getContext().getPackageName())));
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                            g58 g58Var = g.b;
                            if (g58Var == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            l lVar = xxa.a;
                            int iIntValue = g58Var.b(0, "user_payment_total_count_" + lVar.A()).intValue() + 1;
                            g58 g58Var2 = g.b;
                            if (g58Var2 == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            g58Var2.h(iIntValue, "user_payment_total_count_" + lVar.A());
                            lt8.a.V("rate", completeBook.getBookId(), couponInfo2.getBookId(), z2 ? "like" : "dislike");
                            break;
                        } else {
                            String strJ = iw6.J("Rate Us", "1", "17", completeBook.getBookTitle(), "ticketForm");
                            if (strJ != null) {
                                vj1Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strJ)));
                            }
                            lt8.a.V("feedback", completeBook.getBookId(), couponInfo2.getBookId(), z2 ? "like" : "dislike");
                        }
                        return Unit.a;
                }
            }
        }, rj2VarP.B);
        final int i6 = 3;
        goa.n(new Function0(this) { // from class: uj1
            public final /* synthetic */ vj1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                vj1 vj1Var = this.b;
                switch (i7) {
                    case 0:
                        vj1Var.dismiss();
                        lt8.a.V("close", vj1Var.j.getBookId(), vj1Var.f4389i.getBookId(), vj1Var.f4388h ? "like" : "dislike");
                        vj1Var.q("close");
                        return Unit.a;
                    case 1:
                        vj1Var.t();
                        vj1Var.dismiss();
                        lt8.a.V("coupons", vj1Var.j.getBookId(), vj1Var.f4389i.getBookId(), vj1Var.f4388h ? "like" : "dislike");
                        return Unit.a;
                    case 2:
                        vj1Var.t();
                        vj1Var.dismiss();
                        lt8.a.V("watch_now", vj1Var.j.getBookId(), vj1Var.f4389i.getBookId(), vj1Var.f4388h ? "like" : "dislike");
                        vj1Var.q("watch_now");
                        return Unit.a;
                    default:
                        boolean z2 = vj1Var.f4388h;
                        PlayCompletedFeedbackCouponsBean.CouponInfo couponInfo2 = vj1Var.f4389i;
                        PlayCompletedFeedBack.CompleteBook completeBook = vj1Var.j;
                        if (z2) {
                            try {
                                vj1Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://play.google.com/store/apps/details?id=" + vj1Var.getContext().getPackageName())));
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                            g58 g58Var = g.b;
                            if (g58Var == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            l lVar = xxa.a;
                            int iIntValue = g58Var.b(0, "user_payment_total_count_" + lVar.A()).intValue() + 1;
                            g58 g58Var2 = g.b;
                            if (g58Var2 == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            g58Var2.h(iIntValue, "user_payment_total_count_" + lVar.A());
                            lt8.a.V("rate", completeBook.getBookId(), couponInfo2.getBookId(), z2 ? "like" : "dislike");
                            break;
                        } else {
                            String strJ = iw6.J("Rate Us", "1", "17", completeBook.getBookTitle(), "ticketForm");
                            if (strJ != null) {
                                vj1Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strJ)));
                            }
                            lt8.a.V("feedback", completeBook.getBookId(), couponInfo2.getBookId(), z2 ? "like" : "dislike");
                        }
                        return Unit.a;
                }
            }
        }, textView2);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.width = -2;
                attributes.height = -2;
            }
            window.setGravity(81);
        }
        p();
        s();
        rj2 rj2VarP2 = p();
        if (rj2VarP2 != null) {
            rj2VarP2.d.post(new im0(13, rj2VarP2, this));
        }
    }

    public final rj2 p() {
        return (rj2) this.k.getValue();
    }

    public final void q(String str) {
        PlayCompletedFeedbackCouponsBean.CouponInfo couponInfo = this.f4389i;
        lt8.a.r0(str, couponInfo.getBookId(), "movie_ticket", (int) (couponInfo.isPreview() == 1 ? couponInfo.getValidCountdownTime() / 86400 : couponInfo.getDisValidCountdownTime() / 86400), Integer.parseInt(couponInfo.getCouponNum()), "discover", "discover", "finish_play_feedback", "1");
    }

    public final void r() {
        Activity activityD = os6.a.d();
        if (activityD == null || !u8b.n(activityD)) {
            View view = p().C;
            view.getClass();
            goa.i(view);
        } else {
            View view2 = p().C;
            view2.getClass();
            goa.s(view2);
        }
    }

    public final void s() {
        int iA;
        int iA2;
        WindowManager.LayoutParams attributes;
        try {
            rj2 rj2VarP = p();
            ImageView imageView = rj2VarP.u;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            ps6 ps6Var = os6.a;
            if (z69.m(ps6Var.d())) {
                iA = z69.a(375.0f);
                iA2 = z69.a(500.0f);
                layoutParams.width = iA;
                layoutParams.height = iA2;
            } else {
                Activity activityD = ps6Var.d();
                activityD.getClass();
                if (u8b.n(activityD)) {
                    iA = z69.a(375.0f);
                    iA2 = z69.a(500.0f);
                    layoutParams.width = iA;
                    layoutParams.height = iA2;
                } else {
                    iA = z69.i();
                    iA2 = (iA * 500) / 375;
                    layoutParams.width = iA;
                    layoutParams.height = iA2;
                }
            }
            this.l = new Pair(Integer.valueOf(iA), Integer.valueOf(iA2));
            imageView.setLayoutParams(layoutParams);
            Window window = getWindow();
            if (window == null || (attributes = window.getAttributes()) == null) {
                return;
            }
            attributes.width = rj2VarP.u.getLayoutParams().width;
            window.setAttributes(attributes);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.td0, android.app.Dialog
    public final void show() {
        super.show();
        lt8.a.V("show", this.j.getBookId(), this.f4389i.getBookId(), this.f4388h ? "like" : "dislike");
        q(TTEDPEventConstants.EDP_EVENT_NAME_PAGE_SHOW);
    }

    public final void t() {
        PlayCompletedFeedbackCouponsBean.CouponInfo couponInfo = this.f4389i;
        if (couponInfo.isPreview() == 1 && !couponInfo.getHaveTrailer()) {
            rea.j(getContext().getString(R.string.trailer_not_video_play_tips));
            return;
        }
        Context context = getContext();
        context.getClass();
        com.newleaf.app.android.victor.common.a.f(context, couponInfo.getBookId(), couponInfo.getBookType(), null, null, "my_coupons", false, 97002, ji1.j(1, 97002, 1), null, null, null, null, false, 0, 0, null, null, null, null, null, false, false, 536870236);
    }
}
