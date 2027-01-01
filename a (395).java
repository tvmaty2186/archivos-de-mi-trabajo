package com.newleaf.app.android.victor.hall.foryou.adapterMul;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.b;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.AiContentTag;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.KoreanRating;
import com.newleaf.app.android.victor.view.KoLevelTagView;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.b5b;
import defpackage.bw4;
import defpackage.ds5;
import defpackage.dv9;
import defpackage.g4b;
import defpackage.je0;
import defpackage.ki1;
import defpackage.lm4;
import defpackage.pr9;
import defpackage.ql9;
import defpackage.qpa;
import defpackage.rf5;
import defpackage.rv;
import defpackage.u8b;
import defpackage.wi;
import defpackage.x4b;
import defpackage.xxa;
import defpackage.yt9;
import defpackage.z69;
import kotlin.Lazy;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a extends je0 {
    public final rf5 m;
    public final ds5 n;
    public x4b o;
    public int p;
    public Function2 q;
    public b5b r;
    public boolean s;
    public final Lazy t;
    public yt9 u;
    public yt9 v;
    public ObjectAnimator w;
    public View x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, rf5 rf5Var, View view, ds5 ds5Var) {
        super(context, rf5Var, view);
        context.getClass();
        view.getClass();
        ds5Var.getClass();
        this.m = rf5Var;
        this.n = ds5Var;
        this.p = R.layout.merge_layout_player_control_foryou_group2;
        this.q = new lm4(16);
        this.t = kotlin.a.b(new pr9(this, 14));
    }

    public static void s(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = -1;
        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = 0;
        layoutParams2.setMarginStart(0);
        layoutParams2.f198i = -1;
        layoutParams2.j = R.id.space;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = z69.a(44.0f);
        view.setLayoutParams(layoutParams2);
        view.getLayoutParams();
    }

    public final void o() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        yt9 yt9Var = this.u;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.u = null;
        yt9 yt9Var2 = this.v;
        if (yt9Var2 != null) {
            yt9Var2.h(null);
        }
        this.v = null;
        ObjectAnimator objectAnimator = this.w;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.w = null;
        View view = this.x;
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        rf5 rf5Var = this.m;
        KoLevelTagView koLevelTagView = rf5Var.z;
        koLevelTagView.getClass();
        s(koLevelTagView);
        KoLevelTagView koLevelTagView2 = rf5Var.z;
        koLevelTagView2.getClass();
        koLevelTagView2.setVisibility(8);
        View view2 = this.x;
        if (view2 != null) {
            s(view2);
            view2.setVisibility(8);
        }
    }

    public final void p() {
        RecyclerView recyclerView = q().n;
        if (recyclerView == null) {
            return;
        }
        int i2 = z69.c ? (int) (z69.i() * 0.64f) : z69.a(272.0f);
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        if (layoutParams.width != i2) {
            layoutParams.width = i2;
            recyclerView.setLayoutParams(layoutParams);
        }
        b5b b5bVar = this.r;
        if (b5bVar == null) {
            b5bVar = new b5b(new qpa(this, 3));
            this.r = b5bVar;
        }
        recyclerView.setItemAnimator(null);
        recyclerView.setNestedScrollingEnabled(false);
        if (recyclerView.getLayoutManager() == null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        }
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new ql9(0, 0, z69.a(4.0f), 0, 0, 0, null, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE));
        }
        if (recyclerView.getAdapter() != b5bVar) {
            recyclerView.setAdapter(b5bVar);
        }
    }

    public final x4b q() {
        x4b x4bVar = this.o;
        if (x4bVar != null) {
            return x4bVar;
        }
        Intrinsics.h("detailViews");
        throw null;
    }

    public final void r() {
        try {
            o();
            rv.S("PlayForYou", "VideoMListAdapter2 reset");
        } catch (Exception e) {
            e.printStackTrace();
            rv.S("PlayForYou", "VideoMListAdapter2 reset Exception=" + e);
        }
    }

    public final void t(HallBookBean hallBookBean) {
        AiContentTag aiTag;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        try {
            if (!xxa.a.X() && (aiTag = hallBookBean.getAiTag()) != null) {
                if (aiTag.getEnabled()) {
                    View view = this.x;
                    rf5 rf5Var = this.m;
                    if (view == null) {
                        ViewStub viewStub = (ViewStub) rf5Var.B.a;
                        this.x = viewStub != null ? viewStub.inflate() : null;
                    }
                    View view2 = this.x;
                    if (view2 != null && (viewPropertyAnimatorAnimate = view2.animate()) != null) {
                        viewPropertyAnimatorAnimate.cancel();
                    }
                    View view3 = this.x;
                    if (view3 != null) {
                        view3.setAlpha(1.0f);
                    }
                    View view4 = this.x;
                    if (view4 != null) {
                        view4.getLayoutParams();
                    }
                    boolean z = hallBookBean.getScreen_mode() != 1;
                    View view5 = this.x;
                    if (z) {
                        if (view5 != null) {
                            view5.setVisibility(4);
                        }
                        View view6 = this.x;
                        if (view6 != null) {
                            view6.getLayoutParams();
                        }
                        View view7 = this.x;
                        if (view7 != null) {
                            Float fValueOf = Float.valueOf(hallBookBean.getAspectRatio());
                            view7.getLayoutParams();
                            rf5Var.u.post(new bw4(this, 29, view7, fValueOf));
                        }
                    } else {
                        if (view5 != null) {
                            s(view5);
                        }
                        View view8 = this.x;
                        if (view8 != null) {
                            view8.setVisibility(0);
                        }
                        View view9 = this.x;
                        if (view9 != null) {
                            view9.getLayoutParams();
                        }
                    }
                    ObjectAnimator objectAnimator = this.w;
                    if (objectAnimator != null) {
                        objectAnimator.cancel();
                    }
                    yt9 yt9Var = this.v;
                    if (yt9Var != null) {
                        yt9Var.h(null);
                    }
                    int displayDuration = hallBookBean.getAiTag().getDisplayDuration();
                    if (displayDuration < 3) {
                        displayDuration = 3;
                    }
                    this.v = ki1.C(b.a(this.n), null, null, new VideoMListAdapter2$ForYouHolder$showAiLevelTag$7(displayDuration, this, null), 3);
                    return;
                }
            }
            yt9 yt9Var2 = this.v;
            if (yt9Var2 != null) {
                yt9Var2.h(null);
            }
            this.v = null;
            ObjectAnimator objectAnimator2 = this.w;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
            this.w = null;
            View view10 = this.x;
            if (view10 != null) {
                s(view10);
            }
            View view11 = this.x;
            if (view11 != null) {
                view11.setVisibility(8);
            }
            View view12 = this.x;
            if (view12 != null) {
                view12.getLayoutParams();
            }
        } catch (Exception e) {
            rv.S("PlayForYou", "VideoMListAdapter2 showAiLevelTag Exception=" + e);
        }
    }

    public final void u(HallBookBean hallBookBean) {
        o();
        dv9.v("VideoMListAdapter2 showLevelTag bookId=", hallBookBean != null ? hallBookBean.getBook_id() : null, "PlayForYou");
        if (hallBookBean != null) {
            if (hallBookBean.getKoreanRating() == null) {
                if (hallBookBean.getAiTag() != null) {
                    t(hallBookBean);
                    return;
                }
                return;
            }
            KoreanRating koreanRating = hallBookBean.getKoreanRating();
            rf5 rf5Var = this.m;
            if (koreanRating == null) {
                KoLevelTagView koLevelTagView = rf5Var.z;
                koLevelTagView.getClass();
                koLevelTagView.setVisibility(8);
                return;
            }
            rv.S("PlayForYou", "forYou showContentLevelTag");
            KoLevelTagView koLevelTagView2 = rf5Var.z;
            koLevelTagView2.getClass();
            koLevelTagView2.r(koreanRating, false);
            if (hallBookBean.getScreen_mode() != 1) {
                koLevelTagView2.setVisibility(4);
                Float fValueOf = Float.valueOf(hallBookBean.getAspectRatio());
                koLevelTagView2.getLayoutParams();
                rf5Var.u.post(new bw4(this, 29, koLevelTagView2, fValueOf));
            } else {
                koLevelTagView2.getClass();
                s(koLevelTagView2);
                koLevelTagView2.setVisibility(0);
            }
            yt9 yt9Var = this.u;
            if (yt9Var != null) {
                yt9Var.h(null);
            }
            this.u = ki1.C(b.a(this.n), null, null, new VideoMListAdapter2$ForYouHolder$showContentLevelTag$1$1(koreanRating, this, hallBookBean, null), 3);
        }
    }

    public final boolean v(View view, Float f) {
        int iHeight;
        Rect rectB;
        float fFloatValue;
        view.getLayoutParams();
        View view2 = this.itemView;
        Rect rect = null;
        ViewGroup viewGroup = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
        if (viewGroup != null) {
            wi wiVar = this.e;
            if (wiVar != null) {
                TextureView textureViewA = wiVar.a();
                float f2 = 0.0f;
                if (Intrinsics.a(0.0f, f)) {
                    int iL = wiVar.l();
                    int iK = wiVar.k();
                    if (iL > 0 && iK > 0) {
                        f2 = iL / iK;
                    }
                    fFloatValue = f2;
                } else {
                    fFloatValue = f.floatValue();
                }
                rectB = g4b.b(viewGroup, textureViewA, fFloatValue, wiVar.f3751i);
            } else {
                rectB = null;
            }
            if (rectB != null) {
                ConstraintLayout constraintLayout = this.m.u;
                constraintLayout.getClass();
                rect = new Rect(rectB.left - constraintLayout.getLeft(), rectB.top - constraintLayout.getTop(), rectB.right - constraintLayout.getLeft(), rectB.bottom - constraintLayout.getTop());
            }
        }
        if (rect == null) {
            return false;
        }
        Context context = this.itemView.getContext();
        context.getClass();
        if (!u8b.o(context) ? (iHeight = (int) (rect.height() * 0.03f)) < 0 : (iHeight = (int) (rect.height() * 0.12f)) < 0) {
            iHeight = 0;
        }
        g4b.a(view, new Rect(rect.left, rect.top + iHeight, rect.right, rect.bottom), 0);
        view.getLayoutParams();
        return true;
    }
}
