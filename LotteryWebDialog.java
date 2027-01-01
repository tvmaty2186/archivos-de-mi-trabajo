package com.newleaf.app.android.victor.dialog.web;

import android.app.Activity;
import android.app.Dialog;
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
import com.newleaf.app.android.victor.bean.LotteryPopupConfig;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.util.g;
import defpackage.ai;
import defpackage.ds5;
import defpackage.e16;
import defpackage.fj2;
import defpackage.fu0;
import defpackage.g58;
import defpackage.goa;
import defpackage.h36;
import defpackage.hu0;
import defpackage.j16;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.l16;
import defpackage.m16;
import defpackage.nk2;
import defpackage.os6;
import defpackage.qk2;
import defpackage.rv;
import defpackage.u8b;
import defpackage.x57;
import defpackage.xxa;
import defpackage.yt9;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/web/LotteryWebDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMDialogFragment;", "Lfj2;", "Lx57;", "Lqk2;", "<init>", "()V", "v57", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LotteryWebDialog extends BaseVMDialogFragment<fj2, x57> implements qk2 {
    public LotteryPopupConfig g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WebPageParams f1984h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f1985i;
    public long j;
    public boolean m;
    public Function1 n;
    public yt9 o;
    public TabType k = TabType.HOME;
    public boolean l = true;
    public final ai p = new ai(this, Looper.getMainLooper(), 10);

    /* JADX WARN: Code duplicated, block: B:50:0x0191  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01e2, code lost:
    
        if (defpackage.lb0.d0(r5, r6, r9, r7, r7, r8) == r2) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object F(final com.newleaf.app.android.victor.dialog.web.LotteryWebDialog r37, kotlin.coroutines.jvm.internal.ContinuationImpl r38) {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.dialog.web.LotteryWebDialog.F(com.newleaf.app.android.victor.dialog.web.LotteryWebDialog, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final boolean A() {
        return false;
    }

    public final void H() {
        this.p.removeCallbacksAndMessages(null);
        if (isAdded()) {
            dismissAllowingStateLoss();
        }
    }

    public final boolean I() {
        Bundle arguments = getArguments();
        int i2 = arguments != null ? arguments.getInt("argument_lottery_trigger_timing", 1) : 1;
        Set set = hu0.a;
        if (101 > i2 || i2 >= 109) {
            return false;
        }
        e16 e16Var = e16.a;
        e16.i();
        return e16.f != null;
    }

    public final boolean J(w wVar) {
        wVar.getClass();
        if (I() || wVar.N()) {
            return false;
        }
        this.l = false;
        this.k = TabType.PAYWALL;
        try {
            D(wVar);
            return true;
        } catch (Exception e) {
            jl5.t("show player dialog failed: ", e.getMessage(), "LotteryWebDialog");
            return false;
        }
    }

    @Override // defpackage.qk2
    public final String b() {
        LotteryPopupConfig lotteryPopupConfig = this.g;
        if (lotteryPopupConfig != null) {
            return lotteryPopupConfig.getConfig_id();
        }
        return null;
    }

    @Override // defpackage.qk2
    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getG() {
        return this.f1985i;
    }

    @Override // defpackage.qk2
    public final void e(TabType tabType) {
        tabType.getClass();
        try {
            this.k = tabType;
            if (I()) {
                nk2.a(tabType).o();
                Function1 function1 = this.n;
                this.n = null;
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(this.m));
                }
                nk2.a(tabType).s();
                return;
            }
            this.f1985i = System.currentTimeMillis();
            Activity activityE = m16.$EnumSwitchMapping$0[tabType.ordinal()] == 1 ? os6.a.e() : os6.a.d();
            activityE.getClass();
            w supportFragmentManager = ((FragmentActivity) activityE).getSupportFragmentManager();
            supportFragmentManager.getClass();
            D(supportFragmentManager);
        } catch (Exception e) {
            rv.C("LotteryWebDialog", "show failed: " + e.getMessage());
            nk2.a(tabType).o();
            Function1 function2 = this.n;
            this.n = null;
            if (function2 != null) {
                function2.invoke(Boolean.valueOf(this.m));
            }
            nk2.a(tabType).s();
        }
    }

    @Override // defpackage.qk2
    /* JADX INFO: renamed from: getCloseTime, reason: from getter */
    public final long getF1976h() {
        return this.j;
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
            View view = ((fj2) o()).d;
            ViewGroup.LayoutParams layoutParams = ((fj2) o()).d.getLayoutParams();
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
        yt9 yt9Var = this.o;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.o = null;
        this.p.removeCallbacksAndMessages(null);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        yt9 yt9Var = this.o;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.o = null;
        this.p.removeCallbacksAndMessages(null);
        super.onDismiss(dialogInterface);
        this.j = System.currentTimeMillis();
        if (this.l) {
            HashMap map = nk2.a;
            nk2.a(this.k).o();
        }
        Function1 function1 = this.n;
        this.n = null;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(this.m));
        }
        if (this.l) {
            HashMap map2 = nk2.a;
            nk2.a(this.k).s();
        }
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
        return R.layout.dialog_check_in_web_layout;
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
        String config_id;
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("argument_lottery_popup_config") : null;
        this.g = serializable instanceof LotteryPopupConfig ? (LotteryPopupConfig) serializable : null;
        Bundle arguments2 = getArguments();
        int i2 = arguments2 != null ? arguments2.getInt("argument_lottery_trigger_timing", 1) : 1;
        if (i2 != 1 && i2 != 101) {
            this.l = false;
            this.k = TabType.PAYWALL;
        }
        if (I()) {
            H();
            return;
        }
        LotteryPopupConfig lotteryPopupConfig = this.g;
        if (lotteryPopupConfig != null && (config_id = lotteryPopupConfig.getConfig_id()) != null) {
            if (config_id.length() <= 0) {
                config_id = null;
            }
            if (config_id != null) {
                Set set = hu0.a;
                if (101 > i2 || i2 >= 109) {
                    synchronized (h36.g) {
                        try {
                            g gVar = g.a;
                            g58 g58VarF = g.F();
                            String str = "lottery_popup_frequency_" + xxa.a.A();
                            j16 j16VarJ = h36.j(g58VarF, str, config_id);
                            String str2 = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
                            str2.getClass();
                            String string = new JSONObject().put("config_id", config_id).put("date", str2).put("count", (Intrinsics.b(j16VarJ.b, str2) ? j16VarJ.c : 0) + 1).put("last_show_time", System.currentTimeMillis()).toString();
                            string.getClass();
                            g58VarF.j(str, string);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    fu0 fu0Var = fu0.a;
                    synchronized (fu0Var) {
                        if (config_id.length() != 0) {
                            fu0Var.g(config_id);
                            g gVar2 = g.a;
                            g.F().i(System.currentTimeMillis(), "bundle_lottery_last_show_" + xxa.a.A());
                        }
                    }
                }
            }
        }
        Bundle arguments3 = getArguments();
        this.f1984h = arguments3 != null ? (WebPageParams) arguments3.getParcelable("argument_lottery_web_page_params") : null;
        yt9 yt9Var = this.o;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.p.removeCallbacksAndMessages(null);
        this.p.sendEmptyMessageDelayed(91, 500L);
        this.p.sendEmptyMessageDelayed(93, 10000L);
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        this.o = ki1.C(b.a(viewLifecycleOwner), null, null, new LotteryWebDialog$initData$3(this, null), 3);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void v() {
        Window window;
        WindowManager.LayoutParams attributes;
        Window window2;
        Window window3;
        WindowManager.LayoutParams attributes2;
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
        goa.n(new l16(this, i2), ((fj2) o()).r);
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
