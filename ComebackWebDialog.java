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
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.PurchaseFailReportInfo;
import com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment;
import com.newleaf.app.android.victor.bean.ComebackPackagePop;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SceneConfig;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.StoreSkuInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.dialog.bean.ComebackInfo;
import com.newleaf.app.android.victor.dialog.control.a;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.manager.c;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ai;
import defpackage.ds5;
import defpackage.gf8;
import defpackage.goa;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.na4;
import defpackage.nc8;
import defpackage.oc2;
import defpackage.os6;
import defpackage.pe1;
import defpackage.qk2;
import defpackage.qn4;
import defpackage.rea;
import defpackage.s2b;
import defpackage.sc8;
import defpackage.u8b;
import defpackage.v10;
import defpackage.x57;
import defpackage.xa;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.y0a;
import defpackage.yt9;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007B\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/web/ComebackWebDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMDialogFragment;", "Ly0a;", "Lx57;", "", "Lnc8;", "Lqk2;", "Lqn4;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ComebackWebDialog extends BaseVMDialogFragment<y0a, x57> implements nc8, qk2, qn4 {
    public xw5 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1978h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ComebackInfo f1979i;
    public ReportBean j;
    public long k;
    public long l;
    public boolean n;
    public boolean o;
    public boolean p;
    public SkuDetail r;
    public WebFragment2 s;
    public Function2 t;
    public Function2 u;
    public Function0 v;
    public yt9 w;
    public String m = "";
    public int q = 1;
    public final ai x = new ai(this, Looper.getMainLooper(), 5);

    /* JADX WARN: Code duplicated, block: B:49:0x0163  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0099, code lost:
    
        if (r1 == r2) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0199, code lost:
    
        if (defpackage.lb0.d0(r1, r4, r5, r6, r7, r8) == r2) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object F(final com.newleaf.app.android.victor.dialog.web.ComebackWebDialog r38, kotlin.coroutines.jvm.internal.ContinuationImpl r39) {
        /*
            Method dump skipped, instruction units count: 421
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.dialog.web.ComebackWebDialog.F(com.newleaf.app.android.victor.dialog.web.ComebackWebDialog, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void C() {
        LiveEventBus.get(CommonWebViewConfigKt.WEBVIEW_PAGE_LOAD_STATUS).observe(this, new xa(this, 6));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void D(w wVar) {
        List<SceneConfig> sceneList;
        wVar.getClass();
        super.D(wVar);
        this.o = false;
        this.p = false;
        Lazy lazy = s2b.a;
        int triggerFrequency = 1;
        try {
            s2b.k().g("comeback_gift_has_trigger_" + xxa.a.A(), true);
        } catch (Exception e) {
            e.printStackTrace();
        }
        c cVar = c.a;
        int i2 = this.q;
        if (i2 != 1) {
            Lazy lazy2 = s2b.a;
            s2b.s(i2, 1);
            return;
        }
        Lazy lazy3 = s2b.a;
        UserInfo userInfoB = xxa.a.B();
        Object obj = null;
        ComebackPackagePop comebackPagePop = userInfoB != null ? userInfoB.getComebackPagePop() : null;
        if (comebackPagePop != null && (sceneList = comebackPagePop.getSceneList()) != null) {
            for (Object obj2 : sceneList) {
                if (((SceneConfig) obj2).getType() == 1) {
                    obj = obj2;
                    break;
                }
            }
            SceneConfig sceneConfig = (SceneConfig) obj;
            if (sceneConfig != null) {
                triggerFrequency = sceneConfig.getTriggerFrequency();
            }
        }
        s2b.s(i2, triggerFrequency);
    }

    public final void H(String str, String str2) {
        ReportBean reportBean = this.j;
        String sceneName = reportBean != null ? reportBean.getSceneName() : null;
        ReportBean reportBean2 = this.j;
        LinkedHashMap linkedHashMapN = v10.n("_scene_name", sceneName, "_page_name", reportBean2 != null ? reportBean2.getPageName() : null);
        linkedHashMapN.put("_action", str);
        linkedHashMapN.put("_channel_sku", str2);
        lt8.a.I("m_custom_event", "return_gift_pack_popup_stat", linkedHashMapN);
    }

    @Override // defpackage.nc8
    public final void N(int i2, String str, Integer num, WebPayConfig webPayConfig) {
        this.o = false;
        int i3 = 4;
        if (i2 == 4) {
            xw5 xw5Var = this.g;
            if (xw5Var != null) {
                xw5Var.dismiss();
            }
            rea.g(R.string.v_subscribe_restore_none);
            return;
        }
        if (i2 == 108) {
            p.f = true;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                ReportBean reportBean = this.j;
                String sceneName = reportBean != null ? reportBean.getSceneName() : null;
                ReportBean reportBean2 = this.j;
                a.a(activity, sceneName, reportBean2 != null ? reportBean2.getPageName() : null, null, null, null, str, new pe1(this, i3), null, new pe1(this, 5), Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED_VALUE);
                return;
            }
            return;
        }
        if (i2 == 102) {
            p.f = true;
            xw5 xw5Var2 = this.g;
            if (xw5Var2 != null) {
                xw5Var2.dismiss();
            }
            rea.g(R.string.pay_cancel);
            return;
        }
        if (i2 == 103) {
            xw5 xw5Var3 = this.g;
            if (xw5Var3 != null) {
                xw5Var3.dismiss();
            }
            na4.a.c = null;
            rea.g(R.string.google_pay_not_available);
            return;
        }
        if (i2 == 105) {
            p.f = true;
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                ReportBean reportBean3 = this.j;
                String sceneName2 = reportBean3 != null ? reportBean3.getSceneName() : null;
                ReportBean reportBean4 = this.j;
                new sc8(activity2, sceneName2, reportBean4 != null ? reportBean4.getPageName() : null, (String) null, (String) null, (Integer) null, new pe1(this, 3), 120).show();
                return;
            }
            return;
        }
        if (i2 == 106) {
            p.f = true;
            xw5 xw5Var4 = this.g;
            if (xw5Var4 != null) {
                xw5Var4.dismiss();
                return;
            }
            return;
        }
        p.f = true;
        xw5 xw5Var5 = this.g;
        if (xw5Var5 != null) {
            xw5Var5.dismiss();
        }
        PurchaseFailReportInfo purchaseFailReportInfo = new PurchaseFailReportInfo();
        ReportBean reportBean5 = this.j;
        purchaseFailReportInfo.setSceneName(reportBean5 != null ? reportBean5.getSceneName() : null);
        ReportBean reportBean6 = this.j;
        purchaseFailReportInfo.setPageName(reportBean6 != null ? reportBean6.getPageName() : null);
        SkuDetail skuDetail = this.r;
        purchaseFailReportInfo.setSkuPayType((skuDetail == null || skuDetail.getType() != 0) ? 13 : 11);
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            new oc2(activity3, purchaseFailReportInfo, webPayConfig, num, this).s();
        }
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
            this.p = z;
            dismissAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.qk2
    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getF1985i() {
        return this.k;
    }

    @Override // defpackage.qk2
    public final void e(TabType tabType) {
        tabType.getClass();
        try {
            this.k = System.currentTimeMillis();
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
        return this.l;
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
        yt9 yt9Var = this.w;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.w = null;
        this.x.removeCallbacksAndMessages(null);
        this.s = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        List<VipSkuDetail> vip_list;
        List<SkuDetail> iap_list;
        dialogInterface.getClass();
        yt9 yt9Var = this.w;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.w = null;
        this.x.removeCallbacksAndMessages(null);
        super.onDismiss(dialogInterface);
        Function0 function0 = this.v;
        if (function0 != null) {
            this.v = null;
            function0.invoke();
        }
        if (!this.o && !this.p) {
            ArrayList arrayList = new ArrayList();
            ComebackInfo comebackInfo = this.f1979i;
            if (comebackInfo != null && (iap_list = comebackInfo.getIap_list()) != null) {
                Iterator<T> it = iap_list.iterator();
                while (it.hasNext()) {
                    arrayList.add((SkuDetail) it.next());
                }
            }
            ComebackInfo comebackInfo2 = this.f1979i;
            if (comebackInfo2 != null && (vip_list = comebackInfo2.getVip_list()) != null) {
                Iterator<T> it2 = vip_list.iterator();
                while (it2.hasNext()) {
                    arrayList.add((VipSkuDetail) it2.next());
                }
            }
            Function2 function2 = this.u;
            if (function2 != null) {
                function2.invoke(arrayList, Boolean.TRUE);
            }
        }
        this.l = System.currentTimeMillis();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int q() {
        return R.layout.subscribe_web_custom_layout;
    }

    @Override // defpackage.nc8
    public final void r(int i2, int i3, int i4, int i5, boolean z, Object obj, boolean z2, boolean z3) {
        List<SkuDetail> ads_free_list;
        UserInfoDetail user_info;
        UserInfo userInfoB = xxa.a.B();
        if (userInfoB != null && (user_info = userInfoB.getUser_info()) != null) {
            user_info.set_pay(1);
        }
        StoreSkuInfo storeSkuInfo = gf8.f2860i.a;
        if (storeSkuInfo != null && (ads_free_list = storeSkuInfo.getAds_free_list()) != null) {
            ads_free_list.clear();
        }
        this.o = true;
        xw5 xw5Var = this.g;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        Function2 function2 = this.t;
        if (function2 != null) {
            SkuDetail skuDetail = this.r;
            ReportBean reportBean = this.j;
            function2.invoke(skuDetail, reportBean != null ? reportBean.getTraceId() : null);
        }
        if (!isAdded() || getActivity() == null) {
            return;
        }
        SkuDetail skuDetail2 = this.r;
        if (skuDetail2 != null && skuDetail2.needShowToast()) {
            com.newleaf.app.android.victor.common.a.h(i2, requireActivity(), i3);
        }
        dismissAllowingStateLoss();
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
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("comeback_info") : null;
        this.f1979i = serializable instanceof ComebackInfo ? (ComebackInfo) serializable : null;
        Bundle arguments2 = getArguments();
        Serializable serializable2 = arguments2 != null ? arguments2.getSerializable("report_bean") : null;
        this.j = serializable2 instanceof ReportBean ? (ReportBean) serializable2 : null;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            arguments3.getSerializable("entity");
        }
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            arguments4.getBoolean("is_record_show_count", true);
        }
        Bundle arguments5 = getArguments();
        this.q = arguments5 != null ? arguments5.getInt("trigger_scene") : 1;
        yt9 yt9Var = this.w;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        ai aiVar = this.x;
        aiVar.removeCallbacksAndMessages(null);
        aiVar.sendEmptyMessageDelayed(91, 500L);
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        this.w = ki1.C(b.a(viewLifecycleOwner), null, null, new ComebackWebDialog$initData$2(this, null), 3);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void v() {
        long responseTime;
        Window window;
        WindowManager.LayoutParams attributes;
        Window window2;
        Window window3;
        WindowManager.LayoutParams attributes2;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        this.g = new xw5(contextRequireContext);
        Dialog dialog = getDialog();
        if (dialog != null && (window3 = dialog.getWindow()) != null && (attributes2 = window3.getAttributes()) != null) {
            attributes2.dimAmount = 0.8f;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window = dialog3.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            attributes.width = -1;
            attributes.height = -1;
        }
        goa.n(new pe1(this, 2), ((y0a) o()).r);
        this.m = ji1.r();
        ComebackInfo comebackInfo = this.f1979i;
        int count_down = comebackInfo != null ? comebackInfo.getCount_down() : 0;
        if (count_down > 0) {
            ComebackInfo comebackInfo2 = this.f1979i;
            comebackInfo2.getClass();
            if (comebackInfo2.getResponseTime() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ComebackInfo comebackInfo3 = this.f1979i;
                comebackInfo3.getClass();
                responseTime = (jCurrentTimeMillis - comebackInfo3.getResponseTime()) / 1000;
            } else {
                responseTime = 0;
            }
            long j = ((long) count_down) - responseTime;
            c.a.k((int) (j >= 0 ? j : 0L));
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final Class w() {
        return x57.class;
    }

    @Override // defpackage.nc8
    public final void G(WebPayConfig webPayConfig) {
    }
}
