package com.newleaf.app.android.victor.dialog;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.CoupRecsInfo;
import com.newleaf.app.android.victor.bean.NoticeDetail;
import com.newleaf.app.android.victor.view.RoundImageView;
import com.opensource.svgaplayer.SVGAImageView;
import defpackage.goa;
import defpackage.jl5;
import defpackage.k67;
import defpackage.lt8;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qc4;
import defpackage.r32;
import defpackage.u82;
import defpackage.u8b;
import defpackage.x94;
import defpackage.xe0;
import defpackage.xr2;
import defpackage.z69;
import defpackage.zk2;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g extends xe0 {
    public static WeakReference q;
    public final NoticeDetail l;
    public final Context m;
    public final Lazy n;
    public boolean o;
    public Pair p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, NoticeDetail noticeDetail) {
        super(context);
        context.getClass();
        noticeDetail.getClass();
        this.l = noticeDetail;
        this.m = context;
        this.n = kotlin.a.b(new xr2(this, 24));
        this.o = true;
    }

    @Override // defpackage.qk2
    public final String b() {
        return jl5.h("notice_id_", this.l.get_id());
    }

    @Override // defpackage.td0
    public final void h() {
        t();
    }

    @Override // defpackage.xe0, defpackage.td0
    public final void k() {
        NoticeDetail noticeDetail = this.l;
        if (noticeDetail.getType() == 4 && noticeDetail.getVer_force() == 1) {
            return;
        }
        dismiss();
    }

    @Override // defpackage.xe0, defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        CoupRecsInfo coupRecs;
        List<CoupRecsInfo.CouponInfo> couponList;
        super.onCreate(bundle);
        zk2 zk2VarS = s();
        int i2 = 0;
        if (zk2VarS != null) {
            goa.n(new k67(this, i2), zk2VarS.s);
        }
        t();
        this.f4558i = new k67(this, 1);
        NoticeDetail noticeDetail = this.l;
        if (noticeDetail.getType() != 2 || noticeDetail.getCoupRecs() == null || (coupRecs = noticeDetail.getCoupRecs()) == null || (couponList = coupRecs.getCouponList()) == null) {
            return;
        }
        for (CoupRecsInfo.CouponInfo couponInfo : couponList) {
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            String book_id = couponInfo.getBook_id();
            String str = book_id == null ? "" : book_id;
            String str2 = couponInfo.getBookRange() == 3 ? "universal_movie_ticket" : "movie_ticket";
            int count = couponInfo.getCount();
            String notice_id = couponInfo.getNotice_id();
            String str3 = notice_id == null ? "" : notice_id;
            String cfgId = couponInfo.getCfgId();
            com.newleaf.app.android.victor.report.kissreport.c.W(cVar, "main_scene", "discover", str, "", 0, str2, 0, count, "free_gift_get", "activity", str3, cfgId == null ? "" : cfgId, couponInfo.getExpiredAt() > 0 ? couponInfo.getStartAt() : couponInfo.getExpiredAt(), null, 0, 24640);
        }
    }

    @Override // defpackage.xe0
    public final void q() {
        WeakReference weakReference = q;
        if ((weakReference != null ? (g) weakReference.get() : null) == this) {
            q = null;
        }
    }

    public final void r(String str) {
        if (!str.equals("close") || this.o) {
            if (str.equals("click")) {
                this.o = false;
            }
            LinkedHashMap linkedHashMapO = jl5.o("_action", str);
            linkedHashMapO.put("billboard_info", qc4.a.toJson(this.l));
            lt8.a.I("m_custom_event", "billboard_click", linkedHashMapO);
        }
    }

    public final zk2 s() {
        return (zk2) this.n.getValue();
    }

    @Override // defpackage.xe0, defpackage.td0, android.app.Dialog
    public final void show() {
        super.show();
        NoticeDetail noticeDetail = this.l;
        if (noticeDetail.getType() == 4 && noticeDetail.getVer_force() == 1) {
            q = new WeakReference(this);
        }
        Integer numValueOf = Integer.valueOf(R.drawable.bg_notice_placeholder);
        if (TextUtils.isEmpty(noticeDetail.getGif()) || r32.z().booleanValue()) {
            Set set = x94.a;
            String pic = noticeDetail.getPic();
            RoundImageView roundImageView = s().s;
            roundImageView.getClass();
            x94.g(pic, roundImageView, numValueOf, numValueOf, null, this.p, false, false, false, null, 8080);
        } else {
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            pa2 pa2Var = ow2.a;
            com.newleaf.app.android.victor.util.c.b(u82.b, null, new NoticeDialog$updateNormalUI$1$1(noticeDetail, this, null), 5);
        }
        if (noticeDetail.getType() == 4 && noticeDetail.getVer_force() == 1) {
            setCancelable(false);
            AppCompatImageView appCompatImageView = s().r;
            appCompatImageView.getClass();
            appCompatImageView.setVisibility(8);
        } else {
            AppCompatImageView appCompatImageView2 = s().r;
            appCompatImageView2.getClass();
            appCompatImageView2.setVisibility(0);
            goa.n(new k67(this, 2), s().r);
        }
        noticeDetail.getCoupRecs();
        r("show");
    }

    public final void t() {
        n(s().r, s().q, 0);
        zk2 zk2VarS = s();
        if (zk2VarS != null) {
            Context context = this.d;
            context.getClass();
            int iE = (z69.m((Activity) context) || u8b.o(context)) ? goa.e(360.0f) : z69.i() - goa.e(60.0f);
            RoundImageView roundImageView = zk2VarS.s;
            ViewGroup.LayoutParams layoutParams = roundImageView.getLayoutParams();
            layoutParams.getClass();
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).width = iE;
            roundImageView.setLayoutParams(layoutParams);
            SVGAImageView sVGAImageView = zk2VarS.t;
            ViewGroup.LayoutParams layoutParams2 = sVGAImageView.getLayoutParams();
            layoutParams2.getClass();
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams2)).width = iE;
            sVGAImageView.setLayoutParams(layoutParams2);
            Set set = x94.a;
            this.p = new Pair(Integer.valueOf(iE), Integer.valueOf((int) ((iE * 375) / 315.0f)));
        }
    }
}
