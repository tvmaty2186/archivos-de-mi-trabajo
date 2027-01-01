package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.v;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qy6 extends xe0 {
    public static final /* synthetic */ int r = 0;
    public final Lazy l;
    public List m;
    public String n;
    public final AtomicInteger o;
    public py6 p;
    public rl9 q;

    public qy6(Context context) {
        super(context);
        this.l = a.b(new xr2(this, 16));
        this.m = EmptyList.INSTANCE;
        this.n = "";
        this.o = new AtomicInteger(0);
    }

    public static void u(qy6 qy6Var, TextView textView, int i2, int i3, float f) {
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        orientation.getClass();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(0);
        gradientDrawable.setCornerRadius(f);
        gradientDrawable.setOrientation(orientation);
        gradientDrawable.setColors(new int[]{i2, i3});
        textView.setBackground(gradientDrawable);
    }

    @Override // defpackage.qk2
    public final String b() {
        return null;
    }

    @Override // defpackage.td0, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.td0
    public final void h() {
        try {
            t();
            uk2 uk2VarR = r();
            if (uk2VarR != null) {
                uk2VarR.d.post(new my6(this, uk2VarR, 0));
            }
            v();
            s();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.xe0, defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        final int i2 = 1;
        if (getWindow() != null) {
            setCanceledOnTouchOutside(true);
        }
        uk2 uk2VarR = r();
        g58 g58Var = g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var.g("show_negative_feedback_tips_dialog", true);
        c.E(lt8.a, "guide_show", "discover", null, null, null, 0, 0, null, 0, 1020);
        ConstraintLayout constraintLayout = uk2VarR.q;
        constraintLayout.getClass();
        final int i3 = 0;
        constraintLayout.setVisibility(0);
        goa.n(new Function0(this) { // from class: ny6
            public final /* synthetic */ qy6 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                qy6 qy6Var = this.b;
                switch (i4) {
                    case 0:
                        qy6Var.dismiss();
                        break;
                    default:
                        qy6Var.dismiss();
                        break;
                }
                return Unit.a;
            }
        }, uk2VarR.r);
        goa.n(new Function0(this) { // from class: ny6
            public final /* synthetic */ qy6 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                qy6 qy6Var = this.b;
                switch (i4) {
                    case 0:
                        qy6Var.dismiss();
                        break;
                    default:
                        qy6Var.dismiss();
                        break;
                }
                return Unit.a;
            }
        }, uk2VarR.u);
        uk2VarR.v.setText(getContext().getString(R.string.negative_feedback_guide));
        ConstraintLayout constraintLayout2 = uk2VarR.q;
        ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
        layoutParams.width = z69.i();
        constraintLayout2.setLayoutParams(layoutParams);
        Context context = this.d;
        context.getClass();
        int i4 = z69.m((Activity) context) ? 4 : 3;
        this.p = new py6(this, this.m, new h63(24, this, uk2VarR));
        MaxHeightRecyclerView maxHeightRecyclerView = uk2VarR.t;
        rl9 rl9Var = new rl9(goa.e(5.0f), 0, goa.e(5.0f), 0);
        this.q = rl9Var;
        maxHeightRecyclerView.addItemDecoration(rl9Var);
        maxHeightRecyclerView.setLayoutManager(new GridLayoutManager(maxHeightRecyclerView.getContext(), i4));
        maxHeightRecyclerView.setHasFixedSize(true);
        maxHeightRecyclerView.setItemAnimator(null);
        maxHeightRecyclerView.setAdapter(this.p);
        t();
        uk2 uk2VarR2 = r();
        if (uk2VarR2 != null) {
            uk2VarR2.d.post(new my6(this, uk2VarR2, i3));
        }
    }

    @Override // defpackage.xe0
    public final void q() {
        HashMap map = nk2.a;
        TabType tabType = TabType.HOME;
        nk2.a(tabType).o();
        nk2.a(tabType).s();
    }

    public final uk2 r() {
        return (uk2) this.l.getValue();
    }

    public final void s() {
        if (this.n.length() != 0 && new File(this.n).exists()) {
            Set set = x94.a;
            String str = this.n;
            LottieAnimationView lottieAnimationView = r().s;
            if (str != null && str.length() != 0) {
                if (lottieAnimationView == null) {
                    rv.C("GlideUtil", "LottieAnimationView is null");
                } else if (new File(str).exists()) {
                    if (lottieAnimationView.isAttachedToWindow()) {
                        lottieAnimationView.j();
                        lottieAnimationView.c(new fe0(1));
                        try {
                            a26.d(new FileInputStream(str), null).b(new s94(new WeakReference(lottieAnimationView), str));
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    } else {
                        zy5.a.h("GlideUtil", "LottieAnimationView is not attached to window");
                    }
                }
            }
            LottieAnimationView lottieAnimationView2 = r().s;
            Context context = this.d;
            context.getClass();
            Activity activity = (Activity) context;
            int i2 = z69.m(activity) ? 4 : 3;
            int iP = p();
            int iE = goa.e(30.0f);
            int iE2 = goa.e(10.0f);
            int i3 = ((iP - iE) - ((i2 - 1) * iE2)) / i2;
            if (z69.m(activity)) {
                lottieAnimationView2.getLayoutParams().width = i3;
                lottieAnimationView2.getLayoutParams().height = i3;
                ViewGroup.LayoutParams layoutParams = lottieAnimationView2.getLayoutParams();
                layoutParams.getClass();
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                layoutParams2.f198i = R.id.rv_images;
                layoutParams2.setMarginStart((i3 / 8) + (iE / 2) + i3 + iE2);
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = i3 / 12;
                lottieAnimationView2.setLayoutParams(layoutParams2);
                return;
            }
            int i4 = (i3 * 16) / 11;
            lottieAnimationView2.getLayoutParams().width = i4;
            lottieAnimationView2.getLayoutParams().height = i4;
            ViewGroup.LayoutParams layoutParams3 = lottieAnimationView2.getLayoutParams();
            layoutParams3.getClass();
            ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
            layoutParams4.t = 0;
            layoutParams4.l = R.id.rv_images;
            layoutParams4.f198i = R.id.rv_images;
            ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = i3 / 10;
            layoutParams4.setMarginStart((iE / 2) + i3);
            lottieAnimationView2.setLayoutParams(layoutParams4);
        }
    }

    @Override // defpackage.xe0, defpackage.td0, android.app.Dialog
    public final void show() {
        try {
            super.show();
            r().d.post(new zo6(this, 7));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void t() {
        int i2;
        WindowManager.LayoutParams attributes;
        try {
            i2 = p();
            Window window = getWindow();
            if (window != null) {
                Window window2 = getWindow();
                if (window2 == null || (attributes = window2.getAttributes()) == null) {
                    attributes = null;
                } else {
                    attributes.width = i2;
                    attributes.height = -2;
                    attributes.gravity = 81;
                }
                window.setAttributes(attributes);
            }
            Window window3 = getWindow();
            if (window3 != null) {
                window3.setLayout(i2, -2);
            }
        } catch (Exception unused) {
            i2 = z69.i();
        }
        uk2 uk2VarR = r();
        if (uk2VarR != null) {
            ConstraintLayout constraintLayout = uk2VarR.q;
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            layoutParams.width = i2;
            constraintLayout.setLayoutParams(layoutParams);
        }
    }

    public final void v() {
        uk2 uk2VarR = r();
        Context context = this.d;
        context.getClass();
        int i2 = z69.m((Activity) context) ? 4 : 3;
        MaxHeightRecyclerView maxHeightRecyclerView = uk2VarR.t;
        MaxHeightRecyclerView maxHeightRecyclerView2 = uk2VarR.t;
        v layoutManager = maxHeightRecyclerView.getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        if (gridLayoutManager != null) {
            gridLayoutManager.I(i2);
        }
        rl9 rl9Var = this.q;
        if (rl9Var != null) {
            maxHeightRecyclerView2.removeItemDecoration(rl9Var);
        }
        rl9 rl9Var2 = new rl9(goa.e(5.0f), 0, goa.e(5.0f), 0);
        this.q = rl9Var2;
        maxHeightRecyclerView2.addItemDecoration(rl9Var2);
        this.o.set(0);
        py6 py6Var = this.p;
        if (py6Var != null) {
            py6Var.notifyItemRangeChanged(0, py6Var != null ? py6Var.f3918i.size() : 0, "config_changed");
        }
    }
}
