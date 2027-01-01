package com.newleaf.app.android.victor.dialog;

import android.app.Dialog;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.CountDownTimer;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment;
import defpackage.gf7;
import defpackage.goa;
import defpackage.i7a;
import defpackage.jr0;
import defpackage.pr9;
import defpackage.s5;
import defpackage.um2;
import defpackage.x57;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/TargetGuideDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMDialogFragment;", "Lum2;", "Lx57;", "<init>", "()V", "Placement", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TargetGuideDialog extends BaseVMDialogFragment<um2, x57> {
    public Rect g;
    public Integer k;
    public Integer m;
    public Function0 o;
    public CountDownTimer p;
    public boolean q;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f1961h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1962i = 3;
    public Placement j = Placement.AUTO;
    public int l = goa.e(14.0f);
    public final int n = goa.e(4.0f);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/TargetGuideDialog$Placement;", "", "<init>", "(Ljava/lang/String;I)V", "AUTO", "ABOVE", "BELOW", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Placement {
        AUTO,
        ABOVE,
        BELOW;

        private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    /* JADX INFO: renamed from: B */
    public final boolean getD() {
        return false;
    }

    public final void F(int i2) {
        ((um2) o()).u.setText(getString(R.string.vip_reward_guide_ok, Integer.valueOf(i2)));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int k() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int m() {
        return 17;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int n() {
        WindowManager windowManager;
        Display defaultDisplay;
        FragmentActivity activity = getActivity();
        if (activity == null || (windowManager = activity.getWindowManager()) == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return -1;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        CountDownTimer countDownTimer = this.p;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.p = null;
        if (!this.q) {
            this.q = true;
        }
        this.o = null;
        super.onDestroyView();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.clearFlags(2);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int q() {
        return R.layout.dialog_target_guide;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int s() {
        return R.style.commonDialog;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int t() {
        return -1;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void u() {
        this.d = false;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void v() {
        Dialog dialog = getDialog();
        boolean z = false;
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Integer num = this.k;
        if (num != null) {
            if (num.intValue() <= 0) {
                num = null;
            }
            if (num != null) {
                int iIntValue = num.intValue();
                LinearLayout linearLayout = ((um2) o()).s;
                ViewGroup.LayoutParams layoutParams = ((um2) o()).s.getLayoutParams();
                layoutParams.width = iIntValue;
                linearLayout.setLayoutParams(layoutParams);
                int paddingLeft = (iIntValue - ((um2) o()).s.getPaddingLeft()) - ((um2) o()).s.getPaddingRight();
                if (paddingLeft < 0) {
                    paddingLeft = 0;
                }
                ((um2) o()).v.setMaxWidth(paddingLeft);
                ((um2) o()).u.setMaxWidth(paddingLeft);
            }
        }
        Integer num2 = this.m;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            ViewGroup.LayoutParams layoutParams2 = ((um2) o()).u.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams != null) {
                if (iIntValue2 < 0) {
                    iIntValue2 = 0;
                }
                marginLayoutParams.topMargin = iIntValue2;
                ((um2) o()).u.setLayoutParams(marginLayoutParams);
            }
        }
        ((um2) o()).v.setText(this.f1961h);
        int i2 = this.f1962i;
        if (i2 < 1) {
            i2 = 1;
        }
        F(i2);
        AppCompatTextView appCompatTextView = ((um2) o()).u;
        appCompatTextView.getClass();
        jr0.L(new pr9(this, 3), appCompatTextView);
        View view = ((um2) o()).d;
        view.getClass();
        jr0.L(new i7a(2), view);
        View view2 = ((um2) o()).d;
        view2.getClass();
        gf7.a(view2, new s5(view2, 29, this, z));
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
}
