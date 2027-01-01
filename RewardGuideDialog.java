package com.newleaf.app.android.victor.dialog;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment;
import com.newleaf.app.android.victor.dialog.RewardGuideDialog;
import com.newleaf.app.android.victor.hall.TabType;
import defpackage.ab6;
import defpackage.bt1;
import defpackage.ct1;
import defpackage.dt;
import defpackage.gf7;
import defpackage.goa;
import defpackage.im2;
import defpackage.ji1;
import defpackage.js1;
import defpackage.lt8;
import defpackage.n26;
import defpackage.nk2;
import defpackage.os6;
import defpackage.oy8;
import defpackage.pq1;
import defpackage.qk2;
import defpackage.qy8;
import defpackage.r32;
import defpackage.rz7;
import defpackage.sy8;
import defpackage.v10;
import defpackage.x57;
import defpackage.xxa;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/RewardGuideDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMDialogFragment;", "Lim2;", "Lx57;", "Lqk2;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RewardGuideDialog extends BaseVMDialogFragment<im2, x57> implements qk2 {
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f1952h;
    public Function1 o;
    public Function0 p;
    public Function0 q;
    public ValueAnimator s;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f1953i = "";
    public String j = "";
    public final Rect k = new Rect();
    public final Rect l = new Rect();
    public final Rect m = new Rect();
    public CharSequence n = "";
    public String r = "";
    public TabType t = TabType.HOME;

    public static final void F(RewardGuideDialog rewardGuideDialog) {
        TextView textView;
        if (xxa.a.Y() && (textView = (TextView) ((im2) rewardGuideDialog.o()).d.findViewById(R.id.tv_reward_tab_highlight)) != null) {
            CharSequence text = textView.getText();
            text.getClass();
            if (text.length() == 0) {
                return;
            }
            textView.setTextColor(pq1.getColor(rewardGuideDialog.requireContext(), R.color.rs_texticon_default_emphasis));
            textView.setVisibility(0);
        }
    }

    public static final void H(RewardGuideDialog rewardGuideDialog) {
        if (xxa.a.Y()) {
            ((im2) rewardGuideDialog.o()).u.setAnimation("reward_guide_2_v2.json");
        } else {
            ((im2) rewardGuideDialog.o()).u.l(new FileInputStream(rewardGuideDialog.j), rewardGuideDialog.j);
        }
        ((im2) rewardGuideDialog.o()).u.i();
    }

    public static final void I(RewardGuideDialog rewardGuideDialog) {
        bt1 bt1Var;
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        ((im2) rewardGuideDialog.o()).r.getLocationOnScreen(iArr);
        ((im2) rewardGuideDialog.o()).q.getLocationOnScreen(iArr2);
        ((im2) rewardGuideDialog.o()).r.setPivotX((((im2) rewardGuideDialog.o()).q.getWidth() / 2.0f) + (iArr2[0] - iArr[0]));
        ((im2) rewardGuideDialog.o()).r.setPivotY((((im2) rewardGuideDialog.o()).q.getHeight() / 2.0f) + (iArr2[1] - iArr[1]));
        FrameLayout frameLayout = ((im2) rewardGuideDialog.o()).r;
        frameLayout.getClass();
        frameLayout.setVisibility(0);
        if (!r32.z().booleanValue()) {
            ValueAnimator valueAnimator = rewardGuideDialog.s;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.4f, 1.1f, 1.0f);
            valueAnimatorOfFloat.setDuration(266L);
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new dt(4, rewardGuideDialog, valueAnimatorOfFloat));
            valueAnimatorOfFloat.start();
            rewardGuideDialog.s = valueAnimatorOfFloat;
        }
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = 5;
        String strO = ji1.o(R.string.vip_reward_guide_ok);
        strO.getClass();
        ((im2) rewardGuideDialog.o()).v.setText(String.format(strO, Arrays.copyOf(new Object[]{Integer.valueOf(ref$IntRef.element)}, 1)));
        ab6 ab6Var = ct1.a;
        if (ab6Var.B().containsKey(1000)) {
            bt1Var = (bt1) js1.g(1000, ab6Var.B());
        } else {
            bt1Var = new bt1(1000);
            ab6Var.B().put(1000, bt1Var);
        }
        bt1Var.b(rewardGuideDialog, 0L, new sy8(ref$IntRef, rewardGuideDialog, strO));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    /* JADX INFO: renamed from: B */
    public final boolean getD() {
        return false;
    }

    public final void J(String str) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "main_scene");
        linkedHashMapN.put("_page_name", this.r);
        lt8.a.I("m_custom_event", "vip_check_in_tips_stat", linkedHashMapN);
    }

    public final Rect K(Rect rect) {
        if (!xxa.a.Y()) {
            return new Rect(rect);
        }
        int[] iArr = new int[2];
        ((im2) o()).d.getLocationOnScreen(iArr);
        Rect rect2 = new Rect(rect);
        rect2.offset(-iArr[0], -iArr[1]);
        return rect2;
    }

    @Override // defpackage.qk2
    public final /* bridge */ /* synthetic */ String b() {
        return null;
    }

    @Override // defpackage.qk2
    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getF1956h() {
        return this.g;
    }

    @Override // defpackage.qk2
    public final void e(TabType tabType) {
        tabType.getClass();
        try {
            this.t = tabType;
            this.g = System.currentTimeMillis();
            Activity activityE = os6.a.e();
            activityE.getClass();
            w supportFragmentManager = ((FragmentActivity) activityE).getSupportFragmentManager();
            supportFragmentManager.getClass();
            D(supportFragmentManager);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.qk2
    /* JADX INFO: renamed from: getCloseTime, reason: from getter */
    public final long getF1957i() {
        return this.f1952h;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int k() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int m() {
        return 49;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int n() {
        if (xxa.a.Y()) {
            return -1;
        }
        return this.k.bottom;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        try {
            Function0 function0 = this.p;
            if (function0 != null) {
                function0.invoke();
            }
            dismissAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f1952h = System.currentTimeMillis();
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            if (valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
        }
        this.s = null;
        ((im2) o()).t.j();
        ((im2) o()).u.j();
        ((im2) o()).t.d();
        ((im2) o()).u.d();
        RewardGuideView rewardGuideView = ((im2) o()).s;
        ValueAnimator valueAnimator2 = rewardGuideView.g;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
            if (valueAnimator2.isRunning()) {
                valueAnimator2.cancel();
            }
        }
        rewardGuideView.g = null;
        ValueAnimator valueAnimator3 = rewardGuideView.f1954h;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
            if (valueAnimator3.isRunning()) {
                valueAnimator3.cancel();
            }
        }
        rewardGuideView.f1954h = null;
        rewardGuideView.iconBitmap = null;
        HashMap map = nk2.a;
        nk2.a(this.t).o();
        nk2.a(this.t).s();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        Window window;
        WindowManager.LayoutParams attributes;
        Window window2;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.x = 0;
        attributes.y = 0;
        attributes.gravity = 49;
        attributes.height = n();
        Dialog dialog2 = getDialog();
        if (dialog2 == null || (window2 = dialog2.getWindow()) == null) {
            return;
        }
        window2.setAttributes(attributes);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int q() {
        return R.layout.dialog_reward_guide;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int s() {
        return R.style.TransparentDialogTheme;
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
        if (this.k.isEmpty()) {
            dismissAllowingStateLoss();
            return;
        }
        if (xxa.a.Y()) {
            ((im2) o()).x.setBackgroundResource(R.drawable.bg_rs_fills_indigo_default_corner12);
            ((im2) o()).y.setTextAppearance(R.style.rs_body_semibold);
            ((im2) o()).y.setTextColor(pq1.getColor(requireContext(), R.color.rs_texticon_default_primary));
            ((im2) o()).v.setTextAppearance(R.style.rs_footnote_medium);
            ((im2) o()).v.setTextColor(pq1.getColor(requireContext(), R.color.rs_texticon_inverse_default));
            ((im2) o()).v.setBackgroundResource(R.drawable.bg_rs_fills_default_fill_emphasis_corner12);
            View view = ((im2) o()).q;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = goa.e(18.0f);
            layoutParams.height = goa.e(10.0f);
            view.setLayoutParams(layoutParams);
            view.setBackgroundResource(R.drawable.ic_rs_fills_indigo_default_reward_guide_arrow);
            view.setRotation(180.0f);
        } else {
            ((im2) o()).x.setBackgroundResource(R.drawable.bg_popup_purple_r8);
            ((im2) o()).y.setTextAppearance(R.style.body_bold);
            ((im2) o()).y.setTextColor(pq1.getColor(requireContext(), R.color.texticon_primary));
            ((im2) o()).v.setTextAppearance(R.style.footnote_medium);
            ((im2) o()).v.setTextColor(pq1.getColor(requireContext(), R.color.texticon_black_normal));
            ((im2) o()).v.setBackgroundResource(R.drawable.bg_button_white_fixed_normal_r4);
            View view2 = ((im2) o()).q;
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            layoutParams2.width = goa.e(18.0f);
            layoutParams2.height = goa.e(18.0f);
            view2.setLayoutParams(layoutParams2);
            view2.setBackgroundColor(pq1.getColor(requireContext(), R.color.popup_purple));
            view2.setRotation(45.0f);
        }
        this.r = lt8.a.a;
        J("show");
        Dialog dialog = getDialog();
        final int i2 = 0;
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        goa.n(new oy8(this, 0), ((im2) o()).v);
        final int i3 = 1;
        goa.n(new oy8(this, 1), ((im2) o()).u);
        ((im2) o()).s.setGetRedPointAction(new rz7(this, 16));
        ((im2) o()).t.setFailureListener(new n26(this) { // from class: py8
            public final /* synthetic */ RewardGuideDialog b;

            {
                this.b = this;
            }

            @Override // defpackage.n26
            public final void onResult(Object obj) {
                int i4 = i2;
                RewardGuideDialog rewardGuideDialog = this.b;
                Throwable th = (Throwable) obj;
                switch (i4) {
                    case 0:
                        rv.C("RewardGuideDialog", "lottieView " + th);
                        rewardGuideDialog.dismissAllowingStateLoss();
                        break;
                    default:
                        rv.C("RewardGuideDialog", "lottieView2 " + th);
                        rewardGuideDialog.dismissAllowingStateLoss();
                        break;
                }
            }
        });
        ((im2) o()).u.setFailureListener(new n26(this) { // from class: py8
            public final /* synthetic */ RewardGuideDialog b;

            {
                this.b = this;
            }

            @Override // defpackage.n26
            public final void onResult(Object obj) {
                int i4 = i3;
                RewardGuideDialog rewardGuideDialog = this.b;
                Throwable th = (Throwable) obj;
                switch (i4) {
                    case 0:
                        rv.C("RewardGuideDialog", "lottieView " + th);
                        rewardGuideDialog.dismissAllowingStateLoss();
                        break;
                    default:
                        rv.C("RewardGuideDialog", "lottieView2 " + th);
                        rewardGuideDialog.dismissAllowingStateLoss();
                        break;
                }
            }
        });
        ViewGroup.LayoutParams layoutParams3 = ((im2) o()).t.getLayoutParams();
        FrameLayout.LayoutParams layoutParams4 = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            layoutParams4.height = goa.e(667.0f);
            layoutParams4.width = goa.e(375.0f);
            ((im2) o()).t.setLayoutParams(layoutParams4);
        }
        View view3 = ((im2) o()).d;
        view3.getClass();
        gf7.a(view3, new qy8(view3, this, i2));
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
