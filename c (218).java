package com.newleaf.app.android.victor.manager;

import android.util.SizeF;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.ComebackPackagePop;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SceneConfig;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.dialog.bean.ComebackInfo;
import com.newleaf.app.android.victor.dialog.bean.SusConfig;
import com.newleaf.app.android.victor.dialog.web.ComebackWebDialog;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.hall.discover.floating.ComebackFloatingView;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import defpackage.ds5;
import defpackage.ie1;
import defpackage.ke1;
import defpackage.le1;
import defpackage.mr6;
import defpackage.nk2;
import defpackage.oe1;
import defpackage.ota;
import defpackage.rv;
import defpackage.s2b;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.yt9;
import defpackage.z69;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import kotlin.Lazy;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c implements LifecycleEventObserver {
    public static final c a = new c();
    public static final HashMap b = new HashMap();
    public static int c;
    public static Timer d;
    public static b e;
    public static ComebackTimeDiscountManager$showComebackFloatView$1$1$1 f;
    public static yt9 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final mr6 f2142h;

    static {
        new HashMap();
        f2142h = new mr6();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x007d  */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d2, code lost:
    
        r7 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(int r7) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.manager.c.a(int):boolean");
    }

    public static void b(xw5 xw5Var) {
        if (xw5Var != null) {
            try {
                xw5Var.dismiss();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static int c(int i2) {
        List<SceneConfig> sceneList;
        UserInfo userInfoB = xxa.a.B();
        Object obj = null;
        ComebackPackagePop comebackPagePop = userInfoB != null ? userInfoB.getComebackPagePop() : null;
        if (comebackPagePop == null || (sceneList = comebackPagePop.getSceneList()) == null) {
            return Integer.MAX_VALUE;
        }
        for (Object obj2 : sceneList) {
            if (((SceneConfig) obj2).getType() == i2) {
                obj = obj2;
                break;
            }
        }
        SceneConfig sceneConfig = (SceneConfig) obj;
        if (sceneConfig != null) {
            return sceneConfig.getPopupOrder();
        }
        return Integer.MAX_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, android.app.Dialog, xw5] */
    public static void d(AppCompatActivity appCompatActivity, int i2, ReportBean reportBean, EpisodeEntity episodeEntity, ota otaVar, com.newleaf.app.android.victor.player.view.i iVar) {
        l lVar = xxa.a;
        if (!lVar.S()) {
            iVar.invoke(null, Boolean.FALSE);
            return;
        }
        UserInfo userInfoB = lVar.B();
        if ((userInfoB != null ? userInfoB.getComebackPagePop() : null) == null) {
            iVar.invoke(null, Boolean.FALSE);
            return;
        }
        Lazy lazy = s2b.a;
        if (s2b.e(i2) < c(i2)) {
            iVar.invoke(null, Boolean.FALSE);
            return;
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ?? xw5Var = new xw5(appCompatActivity);
        int i3 = 0;
        xw5Var.setCancelable(false);
        xw5Var.setCanceledOnTouchOutside(false);
        xw5Var.show();
        ref$ObjectRef.element = xw5Var;
        try {
            yt9 yt9Var = g;
            rv.S("ComebackTimeDiscountManager", "--requestComebackPopupData  isRequesting requestComebackInfoJob=" + (yt9Var != null ? Boolean.valueOf(yt9Var.isActive()) : null) + " --");
            yt9 yt9Var2 = g;
            if (yt9Var2 != null) {
                yt9Var2.h(null);
            }
            Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
            g = com.newleaf.app.android.victor.util.c.c(null, "api/video/store/getComebackPop", new ComebackTimeDiscountManager$requestComebackPopupData$1(ref$ObjectRef, iVar, null), new ComebackTimeDiscountManager$requestComebackPopupData$2(true, appCompatActivity, i2, ref$ObjectRef, iVar, episodeEntity, reportBean, otaVar, null));
            appCompatActivity.getLifecycle().a(new oe1(ref$ObjectRef, appCompatActivity, i3));
        } catch (Exception unused) {
            b((xw5) ref$ObjectRef.element);
            iVar.invoke(null, Boolean.FALSE);
        }
    }

    public static void e(int i2) {
        l lVar = xxa.a;
        if (lVar.S()) {
            Lazy lazy = s2b.a;
            try {
                s2b.k().h(s2b.e(i2) + 1, "comeback_strategy_scene_count_" + i2 + "_" + lVar.A());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static void i(Fragment fragment, ReportBean reportBean, ConstraintLayout constraintLayout) {
        mr6 mr6Var;
        ComebackInfo comebackInfo;
        reportBean.getClass();
        constraintLayout.getClass();
        try {
            FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
            if (fragmentActivityRequireActivity != null) {
                ie1 ie1Var = ie1.b;
                ComebackWebDialog comebackWebDialog = ie1Var.a;
                int i2 = 0;
                if ((comebackWebDialog != null ? comebackWebDialog.c : false) || (mr6Var = f2142h) == null || (comebackInfo = (ComebackInfo) mr6Var.getValue()) == null) {
                    return;
                }
                ie1Var.a(fragmentActivityRequireActivity, fragment, comebackInfo, null, 1, reportBean, new ke1(fragment, i2, comebackInfo, constraintLayout), new le1(fragmentActivityRequireActivity, fragment, comebackInfo, constraintLayout, 0), null);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [android.view.View, com.newleaf.app.android.victor.hall.discover.floating.ComebackFloatingView, com.newleaf.app.android.victor.manager.ComebackTimeDiscountManager$showComebackFloatView$1$1$1] */
    public static void j(Fragment fragment, ComebackInfo comebackInfo, ConstraintLayout constraintLayout) {
        SusConfig sus_config;
        SusConfig sus_config2;
        fragment.getClass();
        constraintLayout.getClass();
        try {
            final FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
            if (fragmentActivityRequireActivity == null || (sus_config = comebackInfo.getSus_config()) == null) {
                return;
            }
            ComebackTimeDiscountManager$showComebackFloatView$1$1$1 comebackTimeDiscountManager$showComebackFloatView$1$1$1 = f;
            if (comebackTimeDiscountManager$showComebackFloatView$1$1$1 == null || constraintLayout.indexOfChild(comebackTimeDiscountManager$showComebackFloatView$1$1$1) == -1) {
                mr6 mr6Var = f2142h;
                if (mr6Var.getValue() != null) {
                    c cVar = a;
                    Lazy lazy = s2b.a;
                    int iD = s2b.d();
                    ComebackInfo comebackInfo2 = (ComebackInfo) mr6Var.getValue();
                    if (iD < ((comebackInfo2 == null || (sus_config2 = comebackInfo2.getSus_config()) == null) ? 0 : sus_config2.getMax_close_count())) {
                        if (comebackInfo.getCount_down() > 0) {
                            long j = 0;
                            long count_down = ((long) comebackInfo.getCount_down()) - (comebackInfo.getResponseTime() > 0 ? (System.currentTimeMillis() - comebackInfo.getResponseTime()) / 1000 : 0L);
                            if (count_down >= 0) {
                                j = count_down;
                            }
                            cVar.k((int) j);
                        }
                        ?? r1 = new ComebackFloatingView() { // from class: com.newleaf.app.android.victor.manager.ComebackTimeDiscountManager$showComebackFloatView$1$1$1
                            {
                                super(this.F, null, 6, 0);
                            }

                            @Override // com.newleaf.app.android.victor.hall.discover.floating.BaseWebFloatingView, com.newleaf.app.android.victor.view.floatview.BaseFloatView
                            public final void f() {
                                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
                                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = e(45.0f) + this.F.getResources().getDimensionPixelSize(xxa.a.Y() ? R.dimen.main_bottom_navigation_floating_occupied_height : R.dimen.main_bottom_navigation_height);
                                layoutParams.setMarginEnd(e(8.0f));
                                layoutParams.v = 0;
                                layoutParams.l = 0;
                                setLayoutParams(layoutParams);
                            }
                        };
                        SizeF sizeF = new SizeF(sus_config.getShow_close() == 1 ? 8.0f : 0.0f, sus_config.getShow_close() == 1 ? 20.0f : 0.0f);
                        ViewGroup.LayoutParams layoutParams = r1.getLayoutParams();
                        layoutParams.width = z69.a(sus_config.getFloat_width() + sizeF.getWidth());
                        layoutParams.height = z69.a(sus_config.getFloat_height() + sizeF.getHeight());
                        r1.setLayoutParams(layoutParams);
                        r1.setDataInfo(comebackInfo);
                        f = r1;
                        constraintLayout.addView(f, constraintLayout.getChildCount());
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void f() {
        try {
            Timer timer = d;
            if (timer != null) {
                timer.cancel();
            }
            d = null;
            b bVar = e;
            if (bVar != null) {
                bVar.cancel();
            }
            e = null;
            c = 0;
            HashMap map = b;
            Iterator it = map.entrySet().iterator();
            if (it.hasNext()) {
                if (((Map.Entry) it.next()).getValue() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
            map.clear();
            f2142h.postValue(null);
            f = null;
            rv.S("ComebackTimeDiscountManager", "--release  Observer size=" + map.size() + " --");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void g() {
        try {
            ComebackWebDialog comebackWebDialog = ie1.b.a;
            if ((comebackWebDialog != null ? comebackWebDialog.c : false) && comebackWebDialog != null) {
                comebackWebDialog.dismissAllowingStateLoss();
            }
            HashMap map = nk2.a;
            TabType tabType = TabType.HOME;
            if (!nk2.a(tabType).e) {
                nk2.a(tabType).s();
            }
            ComebackTimeDiscountManager$showComebackFloatView$1$1$1 comebackTimeDiscountManager$showComebackFloatView$1$1$1 = f;
            if ((comebackTimeDiscountManager$showComebackFloatView$1$1$1 != null ? comebackTimeDiscountManager$showComebackFloatView$1$1$1.getParent() : null) != null) {
                ComebackTimeDiscountManager$showComebackFloatView$1$1$1 comebackTimeDiscountManager$showComebackFloatView$1$1$2 = f;
                ViewParent parent = comebackTimeDiscountManager$showComebackFloatView$1$1$2 != null ? comebackTimeDiscountManager$showComebackFloatView$1$1$2.getParent() : null;
                parent.getClass();
                ((ViewGroup) parent).removeView(f);
                f = null;
            }
            f();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void h(ds5 ds5Var) {
        ds5Var.getClass();
        try {
            Iterator it = b.entrySet().iterator();
            if (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                if (((Map.Entry) next).getValue() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            rv.S("ComebackTimeDiscountManager", "--removeObserver  Exception " + e2 + " --");
        }
    }

    public final void k(int i2) {
        c = i2;
        if (i2 > 0) {
            try {
                if (d == null) {
                    rv.S("ComebackTimeDiscountManager", "--init comeback timerTask--");
                    d = new Timer();
                    b bVar = new b(0);
                    e = bVar;
                    Timer timer = d;
                    if (timer != null) {
                        timer.schedule(bVar, 1000L, 1000L);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        rv.S("ComebackTimeDiscountManager", "--updateCountDownValue = " + c + " --");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        ds5Var.getClass();
        lifecycle$Event.getClass();
        try {
            if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                h(ds5Var);
                rv.S("ComebackTimeDiscountManager", "--ON_DESTROY  Observer size=" + b.size() + " --");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
