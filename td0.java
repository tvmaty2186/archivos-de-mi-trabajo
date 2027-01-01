package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.util.f;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class td0 extends pk1 {
    public final Context d;
    public final xa e;
    public boolean f;
    public v69 g;

    public td0(Context context, int i2) {
        super(context, i2);
        this.f = false;
        this.g = null;
        this.d = context;
        getWindow().setWindowAnimations(R.style.dialogAnim);
        this.c.a(this, new sd0(this, 0));
        this.e = new xa(this, 2);
    }

    public static void f(td0 td0Var) {
        Activity activity;
        int iE;
        Object obj = td0Var.d;
        if (obj != null && (obj instanceof Activity) && (iE = u8b.e((activity = (Activity) obj))) != activity.getResources().getConfiguration().orientation) {
            activity.getResources().getConfiguration().orientation = iE;
            activity.createConfigurationContext(activity.getResources().getConfiguration());
            activity.getResources().updateConfiguration(activity.getResources().getConfiguration(), activity.getResources().getDisplayMetrics());
        }
        super.show();
        if (td0Var.f || !(obj instanceof ds5)) {
            return;
        }
        f.a.observe((ds5) obj, td0Var.e);
        td0Var.f = true;
    }

    public static void g(ConstraintLayout.LayoutParams layoutParams) {
        layoutParams.f198i = -1;
        layoutParams.j = -1;
        layoutParams.k = -1;
        layoutParams.l = -1;
        layoutParams.t = -1;
        layoutParams.s = -1;
        layoutParams.u = -1;
        layoutParams.v = -1;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
        layoutParams.setMarginStart(0);
        layoutParams.setMarginEnd(0);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        boolean z = this.f;
        Context context = this.d;
        if (z && (context instanceof ds5)) {
            f.a.removeObserver(this.e);
            this.f = false;
        }
        if (context != null && (context instanceof Activity)) {
            Activity activity = (Activity) context;
            if (activity.isDestroyed() || activity.isFinishing()) {
                return;
            }
        }
        super.dismiss();
    }

    public final int i(int i2) {
        Context context = this.d;
        return u8b.n(context instanceof Activity ? (Activity) context : os6.a.d()) ? i2 + Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE : i2;
    }

    public final void j() {
        try {
            Activity ownerActivity = getOwnerActivity();
            if (ownerActivity == null) {
                ownerActivity = os6.a.d();
            }
            z69.p();
            z69.c = z69.m(ownerActivity);
            abc.I(ownerActivity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void k() {
        if (isShowing()) {
            dismiss();
        }
    }

    public final void l(View view, View view2, int i2, int i3) {
        if (view == null || view2 == null) {
            return;
        }
        try {
            if (view.getParent() instanceof ConstraintLayout) {
                Context context = this.d;
                Activity activityD = context instanceof Activity ? (Activity) context : os6.a.d();
                if (activityD != null && view.getId() != -1 && view2.getId() != -1 && (view.getLayoutParams() instanceof ConstraintLayout.LayoutParams) && (view2.getLayoutParams() instanceof ConstraintLayout.LayoutParams)) {
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view2.getLayoutParams();
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) view.getLayoutParams();
                    if (u8b.n(activityD)) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).width = Math.max(0, i2 - z69.a(116.0f));
                        g(layoutParams2);
                        layoutParams2.s = view2.getId();
                        layoutParams2.setMarginStart(z69.a(6.0f));
                        if (i3 > 0) {
                            i3 = z69.a(i3);
                        }
                        layoutParams2.f198i = view2.getId();
                        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = i3;
                    } else {
                        ((ViewGroup.MarginLayoutParams) layoutParams).width = Math.max(0, i2);
                        g(layoutParams2);
                        layoutParams2.j = view2.getId();
                        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = z69.a(22.0f);
                        layoutParams2.t = 0;
                        layoutParams2.v = 0;
                    }
                    view2.setLayoutParams(layoutParams);
                    view.setLayoutParams(layoutParams2);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void m(int i2, int i3, ImageView imageView, ConstraintLayout constraintLayout) {
        l(imageView, constraintLayout, o(i2, i(i3)), 0);
    }

    public final void n(ImageView imageView, ViewGroup viewGroup, int i2) {
        l(imageView, viewGroup, o(0, i(360)), i2);
    }

    public final int o(int i2, int i3) {
        try {
            Window window = getWindow();
            if (window != null) {
                Context context = this.d;
                Activity activityD = context instanceof Activity ? (Activity) context : os6.a.d();
                if (activityD != null) {
                    boolean z = z69.m(activityD) || u8b.n(activityD);
                    int iA = z69.a(360.0f);
                    int i4 = z69.i() - z69.a(60.0f);
                    if (!z) {
                        if (i2 == 0) {
                            i2 = i4;
                        } else if (i2 > 0) {
                            i2 = z69.a(i2);
                        }
                        i3 = i2;
                    } else if (i3 == 0) {
                        i3 = iA;
                    } else if (i3 > 0) {
                        i3 = z69.a(i3);
                    }
                    int i5 = z69.i() - z69.a(32.0f);
                    if (i3 > i5) {
                        i3 = i5;
                    }
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.width = i3;
                    attributes.height = -2;
                    attributes.gravity = 17;
                    window.setAttributes(attributes);
                    return i3;
                }
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override // defpackage.pk1, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(false);
        ro9.c(this);
    }

    @Override // android.app.Dialog
    public void show() {
        Context context = this.d;
        if (context != null && (context instanceof Activity)) {
            Activity activity = (Activity) context;
            if (activity.isDestroyed() || activity.isFinishing()) {
                return;
            }
        }
        if (context == null || !context.isRestricted()) {
            abc.E("dialog_window_show", getClass().getSimpleName(), "show", new z4(this, 21));
        }
    }

    public void h() {
    }
}
