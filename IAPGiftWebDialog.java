package com.newleaf.app.android.victor.dialog.web;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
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
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.player.bean.IAPGiftActiveInfo;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import defpackage.ai;
import defpackage.ds5;
import defpackage.goa;
import defpackage.hn4;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.nr;
import defpackage.os6;
import defpackage.qk2;
import defpackage.qn4;
import defpackage.u8b;
import defpackage.x57;
import defpackage.xa;
import defpackage.xw5;
import defpackage.y0a;
import defpackage.yt9;
import defpackage.yz0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005:\u0001\bB\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/web/IAPGiftWebDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMDialogFragment;", "Ly0a;", "Lx57;", "Lqk2;", "Lqn4;", "<init>", "()V", "p57", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class IAPGiftWebDialog extends BaseVMDialogFragment<y0a, x57> implements qk2, qn4 {
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IAPGiftActiveInfo f1982h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f1983i;
    public long j;
    public boolean k;
    public Function1 l;
    public nr m;
    public String p;
    public String q;
    public String r;
    public Integer s;
    public String t;
    public String u;
    public String v;
    public boolean w;
    public WebFragment2 x;
    public yt9 y;
    public String n = "";
    public String o = "";
    public final ai z = new ai(this, Looper.getMainLooper(), 8);

    /* JADX WARN: Code duplicated, block: B:48:0x0177  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0099, code lost:
    
        if (r1 == r2) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01af, code lost:
    
        if (defpackage.lb0.d0(r1, r4, r5, r6, r7, r8) == r2) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object F(final com.newleaf.app.android.victor.dialog.web.IAPGiftWebDialog r38, kotlin.coroutines.jvm.internal.ContinuationImpl r39) {
        /*
            Method dump skipped, instruction units count: 443
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.dialog.web.IAPGiftWebDialog.F(com.newleaf.app.android.victor.dialog.web.IAPGiftWebDialog, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void C() {
        LiveEventBus.get(CommonWebViewConfigKt.WEBVIEW_PAGE_LOAD_STATUS).observe(this, new xa(this, 19));
    }

    @Override // defpackage.qn4
    public final boolean a() {
        return this.c;
    }

    @Override // defpackage.qk2
    public final String b() {
        return "";
    }

    @Override // defpackage.qn4
    public final void c(boolean z) {
        try {
            dismissAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.qk2
    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getF1983i() {
        return this.f1983i;
    }

    @Override // defpackage.qk2
    public final void e(TabType tabType) {
        tabType.getClass();
        try {
            this.f1983i = System.currentTimeMillis();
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
    public final long getJ() {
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
            View view = ((y0a) o()).d;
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
        yt9 yt9Var = this.y;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.y = null;
        this.z.removeCallbacksAndMessages(null);
        this.x = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        yt9 yt9Var = this.y;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.y = null;
        this.z.removeCallbacksAndMessages(null);
        super.onDismiss(dialogInterface);
        nr nrVar = this.m;
        if (nrVar != null) {
            this.m = null;
            nrVar.invoke();
        }
        Function1 function1 = this.l;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(this.w));
        }
        this.j = System.currentTimeMillis();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int q() {
        return R.layout.subscribe_web_custom_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int s() {
        return R.style.commonDialog;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int t() {
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void u() {
        IAPGiftActiveInfo iAPGiftActiveInfo;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle arguments = getArguments();
                if (arguments != null) {
                    iAPGiftActiveInfo = (IAPGiftActiveInfo) arguments.getSerializable("argument_data", IAPGiftActiveInfo.class);
                } else {
                    iAPGiftActiveInfo = null;
                }
            } else {
                Bundle arguments2 = getArguments();
                Serializable serializable = arguments2 != null ? arguments2.getSerializable("argument_data") : null;
                if (serializable instanceof IAPGiftActiveInfo) {
                    iAPGiftActiveInfo = (IAPGiftActiveInfo) serializable;
                } else {
                    iAPGiftActiveInfo = null;
                }
            }
        } catch (Exception e) {
            yz0.n(e, "initData ", "IAPGiftWebDialog");
        }
        this.f1982h = iAPGiftActiveInfo;
        Bundle arguments3 = getArguments();
        String str = "";
        if (arguments3 == null || (string = arguments3.getString("book_id", "")) == null) {
            string = "";
        }
        this.p = string;
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (string2 = arguments4.getString("t_book_id", "")) == null) {
            string2 = "";
        }
        this.q = string2;
        Bundle arguments5 = getArguments();
        if (arguments5 == null || (string3 = arguments5.getString("chapter_id", "")) == null) {
            string3 = "";
        }
        this.r = string3;
        Bundle arguments6 = getArguments();
        this.s = arguments6 != null ? Integer.valueOf(arguments6.getInt("_chap_order_id", 0)) : 0;
        Bundle arguments7 = getArguments();
        if (arguments7 == null || (string4 = arguments7.getString("clip_id", "")) == null) {
            string4 = "";
        }
        this.t = string4;
        Bundle arguments8 = getArguments();
        if (arguments8 == null || (string5 = arguments8.getString("play_trace_id", "")) == null) {
            string5 = "";
        }
        this.u = string5;
        Bundle arguments9 = getArguments();
        if (arguments9 == null || (string6 = arguments9.getString("report_info", "")) == null) {
            string6 = "";
        }
        this.v = string6;
        Bundle arguments10 = getArguments();
        if (arguments10 == null || (string7 = arguments10.getString("_page_name", "")) == null) {
            string7 = "";
        }
        this.n = string7;
        Bundle arguments11 = getArguments();
        if (arguments11 != null && (string8 = arguments11.getString("_scene_name", "")) != null) {
            str = string8;
        }
        this.o = str;
        yt9 yt9Var = this.y;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        ai aiVar = this.z;
        aiVar.removeCallbacksAndMessages(null);
        aiVar.sendEmptyMessageDelayed(91, 500L);
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        this.y = ki1.C(b.a(viewLifecycleOwner), null, null, new IAPGiftWebDialog$initData$2(this, null), 3);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void v() {
        Window window;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        new xw5(contextRequireContext);
        Dialog dialog = getDialog();
        int i2 = 0;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        goa.n(new hn4(this, i2), ((y0a) o()).r);
        ji1.r();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final Class w() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final boolean x() {
        return false;
    }
}
