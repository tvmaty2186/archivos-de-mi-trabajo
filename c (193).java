package com.newleaf.app.android.victor.hall.foryou.manage;

import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.AdvertPopBean;
import com.newleaf.app.android.victor.view.RoundImageView;
import com.newleaf.app.android.victor.view.bannertextview.TextBannerView;
import defpackage.abc;
import defpackage.gdb;
import defpackage.goa;
import defpackage.ki1;
import defpackage.os6;
import defpackage.pa8;
import defpackage.u8b;
import defpackage.uq1;
import defpackage.x94;
import defpackage.yt9;
import defpackage.z02;
import defpackage.z69;
import defpackage.z76;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c {
    public final String a;
    public gdb b;
    public final GradientDrawable c;
    public yt9 d;
    public final uq1 e;
    public ViewGroup f;
    public ValueAnimator g;

    public c(String str) {
        this.a = str;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#33000000"));
        gradientDrawable.setCornerRadius(z69.a(5.0f));
        this.c = gradientDrawable;
        new AtomicBoolean(false);
        this.e = abc.c();
    }

    public final void a() {
        ViewGroup viewGroup;
        yt9 yt9Var = this.d;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.g = null;
        gdb gdbVar = this.b;
        if (gdbVar != null) {
            MotionLayout motionLayout = gdbVar.t;
            motionLayout.getClass();
            motionLayout.setVisibility(8);
            ConstraintLayout constraintLayout = gdbVar.s;
            constraintLayout.getClass();
            constraintLayout.setVisibility(8);
            View view = gdbVar.B;
            int color = Color.parseColor("#33000000");
            GradientDrawable gradientDrawable = this.c;
            gradientDrawable.setColor(color);
            gradientDrawable.setCornerRadius(z69.a(5.0f));
            view.setBackground(gradientDrawable);
            gdbVar.q.clearAnimation();
            gdbVar.r.clearAnimation();
            motionLayout.clearAnimation();
        }
        ViewGroup viewGroup2 = this.f;
        if ((viewGroup2 != null ? viewGroup2.getChildCount() : 0) > 0 && (viewGroup = this.f) != null) {
            viewGroup.removeAllViews();
        }
        this.b = null;
        this.f = null;
    }

    public final void b(FrameLayout frameLayout, AdvertPopBean advertPopBean, int i2, Function1 function1, Function1 function2) {
        int i3;
        TextView textView;
        gdb gdbVar;
        TextBannerView textBannerView;
        TextView textView2;
        ConstraintLayout constraintLayout;
        MotionLayout motionLayout;
        int iIntValue;
        Integer numValueOf = Integer.valueOf(R.drawable.promotion_large_img_default_place);
        frameLayout.getClass();
        advertPopBean.getClass();
        abc.I(os6.a.d());
        this.f = frameLayout;
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        gdb gdbVar2 = (gdb) z02.c(LayoutInflater.from(frameLayout.getContext()), R.layout.view_promotion_layout, frameLayout, true);
        this.b = gdbVar2;
        if (gdbVar2 != null && (motionLayout = gdbVar2.t) != null) {
            if (this.a.equals("for_you")) {
                iIntValue = i2;
            } else {
                Integer numValueOf2 = Integer.valueOf(i2);
                if (i2 <= goa.e(166.0f)) {
                    numValueOf2 = null;
                }
                iIntValue = numValueOf2 != null ? numValueOf2.intValue() : goa.e(166.0f);
            }
            u8b.a(motionLayout, -2, Integer.valueOf(iIntValue));
            goa.m(goa.e(16.0f), motionLayout);
        }
        gdb gdbVar3 = this.b;
        if (gdbVar3 != null && (constraintLayout = gdbVar3.s) != null) {
            goa.m(goa.e(16.0f), constraintLayout);
        }
        gdb gdbVar4 = this.b;
        if (gdbVar4 != null) {
            Set set = x94.a;
            String ad_image = advertPopBean.getAd_image();
            RoundImageView roundImageView = gdbVar4.u;
            roundImageView.getClass();
            x94.m(ad_image, roundImageView, z69.a(5.0f), Integer.valueOf(R.drawable.promotion_img_default_place), null, null, null, new Pair(Integer.valueOf(z69.a(44.0f)), Integer.valueOf(z69.a(44.0f))), false, false, false, null, 16240);
        }
        gdb gdbVar5 = this.b;
        if (gdbVar5 != null && (textView2 = gdbVar5.A) != null) {
            textView2.setText(advertPopBean.getAd_title());
        }
        List<String> ad_contents = advertPopBean.getAd_contents();
        if (ad_contents != null && !ad_contents.isEmpty() && (gdbVar = this.b) != null && (textBannerView = gdbVar.z) != null) {
            textBannerView.setDatas(advertPopBean.getAd_contents());
        }
        gdb gdbVar6 = this.b;
        if (gdbVar6 != null && (textView = gdbVar6.y) != null) {
            textView.setText(advertPopBean.getAd_button());
        }
        gdb gdbVar7 = this.b;
        if (gdbVar7 != null) {
            Set set2 = x94.a;
            String ad_special_image = advertPopBean.getAd_special_image();
            if (ad_special_image == null) {
                ad_special_image = "";
            }
            RoundImageView roundImageView2 = gdbVar7.v;
            roundImageView2.getClass();
            i3 = 1;
            x94.m(ad_special_image, roundImageView2, z69.a(6.0f), numValueOf, numValueOf, null, null, new Pair(Integer.valueOf(z69.a(262.0f)), Integer.valueOf(z69.a(135.0f))), false, false, false, null, 16224);
        } else {
            i3 = 1;
        }
        gdb gdbVar8 = this.b;
        goa.n(new pa8(this, function1, 0), gdbVar8 != null ? gdbVar8.w : null);
        gdb gdbVar9 = this.b;
        goa.n(new pa8(this, function1, i3), gdbVar9 != null ? gdbVar9.x : null);
        gdb gdbVar10 = this.b;
        goa.n(new pa8(function2, this), gdbVar10 != null ? gdbVar10.y : null);
        gdb gdbVar11 = this.b;
        goa.n(new z76(2, function2), gdbVar11 != null ? gdbVar11.s : null);
    }

    public final void c(AdvertPopBean advertPopBean, String str, Function1 function1) {
        advertPopBean.getClass();
        str.getClass();
        yt9 yt9Var = this.d;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.d = ki1.C(this.e, null, null, new PromotionHelper$showPromotion$1(this, advertPopBean, str, function1, null), 3);
    }
}
