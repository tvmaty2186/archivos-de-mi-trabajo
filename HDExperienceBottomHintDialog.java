package com.newleaf.app.android.victor.player.dialog;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment;
import com.newleaf.app.android.victor.view.HDExperienceToWatchTopHintView;
import defpackage.goa;
import defpackage.jx1;
import defpackage.lk2;
import defpackage.lw3;
import defpackage.nd4;
import defpackage.u8b;
import defpackage.x57;
import defpackage.z69;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/player/dialog/HDExperienceBottomHintDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMDialogFragment;", "Llk2;", "Lx57;", "<init>", "()V", "kl4", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HDExperienceBottomHintDialog extends BaseVMDialogFragment<lk2, x57> {
    public Function0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Long f2183h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2184i;
    public Integer j;
    public boolean k;
    public Function0 l;
    public Function1 m;
    public final lw3 n = new lw3(this, 7);

    public final void F() {
        Window window;
        Window window2;
        ViewGroup.LayoutParams layoutParams = ((lk2) o()).q.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            if (this.k) {
                layoutParams2.width = goa.e(360.0f);
                layoutParams2.height = -2;
                layoutParams2.leftMargin = goa.e(30.0f);
                layoutParams2.rightMargin = 0;
                layoutParams2.bottomMargin = goa.e(26.0f);
                layoutParams2.gravity = 8388691;
                Dialog dialog = getDialog();
                if (dialog != null && (window2 = dialog.getWindow()) != null) {
                    u8b.j(window2, true);
                }
            } else {
                layoutParams2.bottomMargin = z69.c ? goa.e(8.0f) + goa.e(56.0f) + z69.e() : goa.e(10.0f) + goa.e(56.0f) + z69.e() + goa.e(15.0f);
                layoutParams2.width = -1;
                layoutParams2.height = -2;
                layoutParams2.leftMargin = goa.e(15.0f);
                layoutParams2.rightMargin = goa.e(15.0f);
                layoutParams2.gravity = 81;
                Dialog dialog2 = getDialog();
                if (dialog2 != null && (window = dialog2.getWindow()) != null) {
                    u8b.x(window);
                }
            }
            ((lk2) o()).q.setLayoutParams(layoutParams2);
            ((lk2) o()).q.requestLayout();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int k() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int m() {
        return 81;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int n() {
        return -2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.TransparentDialogTheme);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
        if (mainHandler != null) {
            mainHandler.removeCallbacks(this.n);
        }
        super.onDestroyView();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        Window window;
        Window window2;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.addFlags(Integer.MIN_VALUE);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.x = 0;
            attributes.gravity = 81;
            attributes.height = -2;
            attributes.windowAnimations = R.style.DialogAnimation2;
            Dialog dialog2 = getDialog();
            if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
                window2.setAttributes(attributes);
            }
            window.setFlags(32, 32);
        }
        F();
        Long l = this.f2183h;
        if (l != null) {
            long jLongValue = l.longValue();
            AppConfig appConfig = AppConfig.INSTANCE;
            Handler mainHandler = appConfig.getMainHandler();
            lw3 lw3Var = this.n;
            if (mainHandler != null) {
                mainHandler.removeCallbacks(lw3Var);
            }
            Handler mainHandler2 = appConfig.getMainHandler();
            if (mainHandler2 != null) {
                mainHandler2.postDelayed(lw3Var, jLongValue);
            }
        }
        Function0 function0 = this.g;
        if (function0 != null) {
            function0.invoke();
        }
        this.g = null;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int q() {
        return R.layout.dialog_hd_experience_to_watch_bottom_hint;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int s() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int t() {
        return -1;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void v() {
        if (this.f2183h == null) {
            Integer num = this.j;
            long j = (num != null && num.intValue() == 5) ? 5500L : 3300L;
            AppConfig appConfig = AppConfig.INSTANCE;
            Handler mainHandler = appConfig.getMainHandler();
            lw3 lw3Var = this.n;
            if (mainHandler != null) {
                mainHandler.removeCallbacks(lw3Var);
            }
            Handler mainHandler2 = appConfig.getMainHandler();
            if (mainHandler2 != null) {
                mainHandler2.postDelayed(lw3Var, j);
            }
        }
        HDExperienceToWatchTopHintView hDExperienceToWatchTopHintView = ((lk2) o()).q;
        String str = this.f2184i;
        if (str == null) {
            str = "";
        }
        hDExperienceToWatchTopHintView.a(str, this.j, new jx1(this, 23), new nd4(this, 0));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final Class w() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final boolean x() {
        return false;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void C() {
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void u() {
    }
}
