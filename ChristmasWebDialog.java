package com.newleaf.app.android.victor.dialog.web;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.lifecycle.b;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment;
import com.newleaf.app.android.victor.dialog.bean.PopData;
import com.newleaf.app.android.victor.dialog.bean.PopLogic;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import defpackage.ai;
import defpackage.c94;
import defpackage.ds5;
import defpackage.goa;
import defpackage.jj2;
import defpackage.ki1;
import defpackage.nk2;
import defpackage.os6;
import defpackage.q61;
import defpackage.qc4;
import defpackage.qk2;
import defpackage.u8b;
import defpackage.x57;
import defpackage.xw5;
import defpackage.yt9;
import defpackage.zy5;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/web/ChristmasWebDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMDialogFragment;", "Ljj2;", "Lx57;", "Lqk2;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ChristmasWebDialog extends BaseVMDialogFragment<jj2, x57> implements qk2 {
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f1976h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PopData f1977i;
    public PopLogic j;
    public WebFragment2 l;
    public yt9 m;
    public TabType k = TabType.HOME;
    public final ai n = new ai(this, Looper.getMainLooper(), 4);

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0203  */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0232, code lost:
    
        if (defpackage.lb0.d0(r3, r4, r5, r6, r7, r8) == r2) goto L93;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object F(final com.newleaf.app.android.victor.dialog.web.ChristmasWebDialog r39, kotlin.coroutines.jvm.internal.ContinuationImpl r40) {
        /*
            Method dump skipped, instruction units count: 574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.dialog.web.ChristmasWebDialog.F(com.newleaf.app.android.victor.dialog.web.ChristmasWebDialog, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void D(w wVar) {
        throw null;
    }

    public final void H() {
        try {
            if (isAdded()) {
                dismissAllowingStateLoss();
            }
        } catch (Exception e) {
            e.printStackTrace();
            zy5 zy5Var = zy5.a;
            zy5.a.e("reelshort", "saveDismissAllowingStateLoss exception==>e");
        }
    }

    @Override // defpackage.qk2
    public final String b() {
        return "";
    }

    @Override // defpackage.qk2
    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getG() {
        return this.g;
    }

    @Override // defpackage.qk2
    public final void e(TabType tabType) {
        w supportFragmentManager;
        tabType.getClass();
        try {
            this.k = tabType;
            this.g = System.currentTimeMillis();
            Activity activity = os6.a.c;
            w wVar = null;
            FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
            if (fragmentActivity != null) {
                if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
                    fragmentActivity = null;
                }
                if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && !supportFragmentManager.N()) {
                    wVar = supportFragmentManager;
                }
            }
            if (wVar != null) {
                super.D(wVar);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.qk2
    /* JADX INFO: renamed from: getCloseTime, reason: from getter */
    public final long getF1976h() {
        return this.f1976h;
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
        Window window;
        configuration.getClass();
        if (y()) {
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.setLayout(-1, n());
                window.setGravity(17);
                FragmentActivity activity = getActivity();
                if (activity == null || !u8b.m(activity)) {
                    u8b.x(window);
                } else {
                    u8b.j(window, true);
                }
            }
            View view = ((jj2) o()).d;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.getClass();
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = -1;
            layoutParams2.height = -1;
            layoutParams2.gravity = 17;
            view.setLayoutParams(layoutParams);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        yt9 yt9Var = this.m;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.m = null;
        this.n.removeCallbacksAndMessages(null);
        this.l = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        yt9 yt9Var = this.m;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.m = null;
        this.n.removeCallbacksAndMessages(null);
        super.onDismiss(dialogInterface);
        this.f1976h = System.currentTimeMillis();
        HashMap map = nk2.a;
        nk2.a(this.k).o();
        nk2.a(this.k).s();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.addFlags(256);
        window.addFlags(512);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int q() {
        return R.layout.dialog_christmas_web_layout;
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
        Object data;
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("dialog_data") : null;
        PopData popData = serializable instanceof PopData ? (PopData) serializable : null;
        this.f1977i = popData;
        if (popData != null && (data = popData.getData()) != null) {
            this.j = (PopLogic) qc4.a.fromJson(c94.H(data), PopLogic.class);
        }
        yt9 yt9Var = this.m;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        ai aiVar = this.n;
        aiVar.removeCallbacksAndMessages(null);
        aiVar.sendEmptyMessageDelayed(91, 500L);
        aiVar.sendEmptyMessageDelayed(93, 10000L);
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        this.m = ki1.C(b.a(viewLifecycleOwner), null, null, new ChristmasWebDialog$initData$3(this, null), 3);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void v() {
        Window window;
        WindowManager.LayoutParams attributes;
        Window window2;
        Window window3;
        WindowManager.LayoutParams attributes2;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        new xw5(contextRequireContext);
        Dialog dialog = getDialog();
        if (dialog != null && (window3 = dialog.getWindow()) != null && (attributes2 = window3.getAttributes()) != null) {
            attributes2.dimAmount = 0.0f;
        }
        Dialog dialog2 = getDialog();
        int i2 = 0;
        if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window = dialog3.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            attributes.width = -1;
            attributes.height = -1;
        }
        goa.n(new q61(this, i2), ((jj2) o()).r);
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
