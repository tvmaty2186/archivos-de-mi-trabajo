package com.newleaf.app.android.victor.manager;

import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.bean.CancelRetainPopupConfig;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.VipLimitTimePopupConfig;
import com.newleaf.app.android.victor.marketing.bean.PopupBundle;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import defpackage.a86;
import defpackage.cd1;
import defpackage.ds5;
import defpackage.fu0;
import defpackage.hu0;
import defpackage.jgb;
import defpackage.kgb;
import defpackage.l2c;
import defpackage.mk9;
import defpackage.mr6;
import defpackage.oe1;
import defpackage.ofa;
import defpackage.oz;
import defpackage.qw3;
import defpackage.rv;
import defpackage.s2b;
import defpackage.tka;
import defpackage.uka;
import defpackage.wj1;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.ygb;
import defpackage.yt9;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class p implements LifecycleEventObserver {
    public static int c;
    public static Timer d;
    public static b e;
    public static boolean f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static yt9 f2148i;
    public static yt9 j;
    public static final p a = new p();
    public static final HashMap b = new HashMap();
    public static final Lazy g = kotlin.a.b(new tka(28));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy f2147h = kotlin.a.b(new tka(29));
    public static final HashMap k = new HashMap();
    public static final HashMap l = new HashMap();
    public static final mr6 m = new mr6();

    public static void B(String str) {
        str.getClass();
        l lVar = xxa.a;
        VipLimitTimePopupConfig vipLimitTimePopupConfigG = lVar.G();
        if (vipLimitTimePopupConfigG != null) {
            try {
                String configId = vipLimitTimePopupConfigG.getConfigId();
                if (TextUtils.equals(configId, str)) {
                    return;
                }
                vipLimitTimePopupConfigG.setConfigId(str);
                Lazy lazy = s2b.a;
                s2b.I(str);
                String str2 = (String) j().get(Long.valueOf(lVar.z()));
                List listSplit$default = str2 != null ? StringsKt__StringsKt.split$default(str2, new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null) : null;
                String str3 = listSplit$default != null ? (String) CollectionsKt.R(1, listSplit$default) : null;
                if (str3 != null && str3.length() > 0) {
                    v(j(), str, Integer.parseInt(str3));
                }
                rv.S("VipLimitTimeDiscountManager", "--updateVipDiscountNewConfigId  curId=" + configId + "   newId=" + str + "  --");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static final void a(xw5 xw5Var, ds5 ds5Var) {
        if (xw5Var != null) {
            try {
                xw5Var.dismiss();
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        if (ds5Var != null) {
            HashMap map = l;
            xw5 xw5Var2 = (xw5) map.get(ds5Var);
            if (xw5Var2 != null) {
                xw5Var2.dismiss();
            }
            map.remove(ds5Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0065 A[RETURN] */
    public static boolean c(int i2, int i3, String str) {
        if (i2 == 1) {
            Lazy lazy = s2b.a;
            Pair pairM = s2b.m(str);
            long jLongValue = pairM != null ? ((Number) pairM.getFirst()).longValue() : 0L;
            int iIntValue = pairM != null ? ((Number) pairM.getSecond()).intValue() : 0;
            if (!q(jLongValue)) {
                s2b.x(0, str);
                return true;
            }
            if (iIntValue < i3) {
                return true;
            }
            return false;
        }
        if (i2 == 2) {
            Lazy lazy2 = s2b.a;
            Pair pairM2 = s2b.m(str);
            if ((pairM2 != null ? ((Number) pairM2.getSecond()).intValue() : 0) < i3) {
                return true;
            }
            return false;
        }
        if (i2 == 3 && str != null && str.length() > 0 && m(str, j()) < i3) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0069 A[RETURN] */
    public static boolean d(int i2, int i3, String str) {
        if (i2 == 1) {
            Lazy lazy = s2b.a;
            Pair pairO = s2b.o(str);
            long jLongValue = pairO != null ? ((Number) pairO.getFirst()).longValue() : 0L;
            int iIntValue = pairO != null ? ((Number) pairO.getSecond()).intValue() : 0;
            if (!q(jLongValue)) {
                s2b.z(0, str);
                return true;
            }
            if (iIntValue < i3) {
                return true;
            }
            return false;
        }
        if (i2 == 2) {
            Lazy lazy2 = s2b.a;
            Pair pairO2 = s2b.o(str);
            if ((pairO2 != null ? ((Number) pairO2.getSecond()).intValue() : 0) < i3) {
                return true;
            }
            return false;
        }
        if (i2 == 3 && str != null && str.length() > 0 && m(str, (HashMap) g.getValue()) < i3) {
            return true;
        }
        return false;
    }

    public static void e() {
        try {
            if (c > 0 && d == null) {
                rv.S("VipLimitTimeDiscountManager", "--init vip discount timerTask--");
                d = new Timer();
                b bVar = new b(1);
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

    public static void f(EpisodeEntity episodeEntity) {
        if (!com.newleaf.app.android.victor.marketing.a.c()) {
            try {
                VipLimitTimePopupConfig vipLimitTimePopupConfigG = xxa.a.G();
                if (vipLimitTimePopupConfigG == null || episodeEntity == null) {
                    return;
                }
                Lazy lazy = s2b.a;
                Pair pairI = s2b.i();
                if ((pairI == null || !TextUtils.equals((CharSequence) pairI.getFirst(), vipLimitTimePopupConfigG.getConfigId())) && p(vipLimitTimePopupConfigG.getTriggerCondition(), episodeEntity)) {
                    s2b.C(null, vipLimitTimePopupConfigG.getConfigId());
                    rv.S("VipLimitTimeDiscountManager", "--checkFirstCondition  record configId");
                    return;
                }
                return;
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        if (episodeEntity == null) {
            return;
        }
        try {
            PopupBundle popupBundleH = com.newleaf.app.android.victor.marketing.a.h();
            String config_id = popupBundleH != null ? popupBundleH.getConfig_id() : null;
            if (config_id == null) {
                config_id = "";
            }
            if (config_id.length() == 0) {
                return;
            }
            Iterator it = cd1.i(2, 3).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (p(iIntValue, episodeEntity)) {
                    fu0.a.f(iIntValue, config_id);
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public static boolean g(VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene) {
        List<Integer> triggerScene;
        vipLimitTimeDiscountManager$DialogShowScene.getClass();
        try {
            VipLimitTimePopupConfig vipLimitTimePopupConfigG = xxa.a.G();
            if (vipLimitTimePopupConfigG == null || (triggerScene = vipLimitTimePopupConfigG.getTriggerScene()) == null) {
                return false;
            }
            return triggerScene.contains(Integer.valueOf(vipLimitTimeDiscountManager$DialogShowScene.getValue()));
        } catch (Exception unused) {
            return false;
        }
    }

    public static void h(xw5 xw5Var, ds5 ds5Var) {
        if (xw5Var != null) {
            try {
                xw5Var.dismiss();
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        if (ds5Var != null) {
            HashMap map = k;
            xw5 xw5Var2 = (xw5) map.get(ds5Var);
            if (xw5Var2 != null) {
                xw5Var2.dismiss();
            }
            map.remove(ds5Var);
        }
    }

    public static HashMap j() {
        return (HashMap) f2147h.getValue();
    }

    public static VipLimitTimeDiscountManager$DialogShowScene k(VipLimitTimeDiscountManager$DialogShowScene[] vipLimitTimeDiscountManager$DialogShowSceneArr, List list) {
        try {
            if (vipLimitTimeDiscountManager$DialogShowSceneArr.length == 1) {
                return (VipLimitTimeDiscountManager$DialogShowScene) oz.B(0, vipLimitTimeDiscountManager$DialogShowSceneArr);
            }
            if (!(!(vipLimitTimeDiscountManager$DialogShowSceneArr.length == 0)) || list == null || !(!list.isEmpty())) {
                return null;
            }
            ArrayList arrayList = new ArrayList(vipLimitTimeDiscountManager$DialogShowSceneArr.length);
            for (VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene : vipLimitTimeDiscountManager$DialogShowSceneArr) {
                arrayList.add(Integer.valueOf(vipLimitTimeDiscountManager$DialogShowScene.getValue()));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (arrayList.contains(Integer.valueOf(((Number) obj).intValue()))) {
                    arrayList2.add(obj);
                }
            }
            Integer num = (Integer) CollectionsKt.R(0, arrayList2);
            if (num == null) {
                return null;
            }
            switch (num.intValue()) {
                case 1:
                    return VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                case 2:
                    return VipLimitTimeDiscountManager$DialogShowScene.STORE;
                case 3:
                    return VipLimitTimeDiscountManager$DialogShowScene.MEMBER;
                case 4:
                    return VipLimitTimeDiscountManager$DialogShowScene.BEFORE_FIRST_PROCESS_PANEL;
                case 5:
                    return VipLimitTimeDiscountManager$DialogShowScene.BEFORE_UNLOCK_PANEL;
                case 6:
                    return VipLimitTimeDiscountManager$DialogShowScene.BEFORE_CHARGE_PANEL;
                case 7:
                    return VipLimitTimeDiscountManager$DialogShowScene.CLOSE_FIRST_PROCESS_PANEL;
                case 8:
                    return VipLimitTimeDiscountManager$DialogShowScene.CLOSE_UNLOCK_PANEL;
                case 9:
                    return VipLimitTimeDiscountManager$DialogShowScene.CLOSE_CHARGE_PANEL;
                default:
                    return null;
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public static String l(VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene) {
        switch (kgb.$EnumSwitchMapping$0[vipLimitTimeDiscountManager$DialogShowScene.ordinal()]) {
            case 1:
                return PopPosition.DISCOVER.getValue();
            case 2:
                return PopPosition.STORE.getValue();
            case 3:
                return PopPosition.MY_VIP.getValue();
            case 4:
                return PopPosition.FIRST_PANE.getValue();
            case 5:
                return PopPosition.UNLOCK_PANEL.getValue();
            case 6:
                return PopPosition.FAST_PAY.getValue();
            case 7:
                return PopPosition.FIRST_PANEL_CLOSE.getValue();
            case 8:
                return PopPosition.UNLOCK_PANEL_CLOSE.getValue();
            case 9:
                return PopPosition.FAST_PAY_CLOSE.getValue();
            default:
                l2c.g();
                return null;
        }
    }

    public static int m(String str, HashMap map) {
        String str2;
        try {
            String str3 = (String) map.get(Long.valueOf(xxa.a.z()));
            List listSplit$default = str3 != null ? StringsKt__StringsKt.split$default(str3, new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null) : null;
            String str4 = listSplit$default != null ? (String) CollectionsKt.R(0, listSplit$default) : null;
            int i2 = (listSplit$default == null || (str2 = (String) CollectionsKt.R(1, listSplit$default)) == null) ? 0 : Integer.parseInt(str2);
            if (TextUtils.equals(str, str4)) {
                return i2;
            }
            return 0;
        } catch (Exception unused) {
        }
    }

    public static boolean n(VipLimitTimePopupConfig vipLimitTimePopupConfig) {
        try {
            String configId = vipLimitTimePopupConfig.getConfigId();
            if (configId == null || configId.length() <= 0) {
                return false;
            }
            Lazy lazy = s2b.a;
            Pair pairI = s2b.i();
            String str = pairI != null ? (String) pairI.getFirst() : null;
            if (vipLimitTimePopupConfig.getTriggerCondition() != 1 || (str != null && str.length() != 0 && TextUtils.equals(vipLimitTimePopupConfig.getConfigId(), str))) {
                return TextUtils.equals(vipLimitTimePopupConfig.getConfigId(), str);
            }
            s2b.C(null, vipLimitTimePopupConfig.getConfigId());
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean o(VipLimitTimeDiscountManager$DialogShowScene[] vipLimitTimeDiscountManager$DialogShowSceneArr, List list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    if (!(vipLimitTimeDiscountManager$DialogShowSceneArr.length == 0)) {
                        for (VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene : vipLimitTimeDiscountManager$DialogShowSceneArr) {
                            if (list.contains(Integer.valueOf(vipLimitTimeDiscountManager$DialogShowScene.getValue()))) {
                                return true;
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0035 A[RETURN] */
    public static boolean p(int i2, EpisodeEntity episodeEntity) {
        if (i2 != 1) {
            if (i2 == 2) {
                AdvUnlockEntity advUnlock = episodeEntity.getAdvUnlock();
                int adv_limit_times = advUnlock != null ? advUnlock.getAdv_limit_times() : 0;
                AdvUnlockEntity advUnlock2 = episodeEntity.getAdvUnlock();
                int adv_used_times = advUnlock2 != null ? advUnlock2.getAdv_used_times() : 0;
                if (1 > adv_limit_times || adv_limit_times > adv_used_times) {
                    return false;
                }
            } else if (i2 != 3 || episodeEntity.getUnlock_cost() <= xxa.a.y()) {
                return false;
            }
        }
        return true;
    }

    public static boolean q(long j2) {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j2);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(System.currentTimeMillis());
            return calendar2.get(6) == calendar.get(6);
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean r() {
        VipLimitTimePopupConfig vipLimitTimePopupConfigG = xxa.a.G();
        if (vipLimitTimePopupConfigG == null) {
            return false;
        }
        Lazy lazy = s2b.a;
        return TextUtils.equals(vipLimitTimePopupConfigG.getConfigId(), s2b.n());
    }

    public static void s(int i2, wj1 wj1Var, AppCompatActivity appCompatActivity, ReportBean reportBean, EnterStoreBookData enterStoreBookData, Function0 function0, Function0 function1, Function2 function2) {
        int popupBundleSwitch;
        Unit unit;
        reportBean.getClass();
        Integer num = com.newleaf.app.android.victor.marketing.a.d;
        if (num == null || !Intrinsics.b(com.newleaf.app.android.victor.marketing.a.c, xxa.a.A())) {
            UserInfo userInfoB = xxa.a.B();
            popupBundleSwitch = userInfoB != null ? userInfoB.getPopupBundleSwitch() : 0;
        } else {
            popupBundleSwitch = num.intValue();
        }
        if (popupBundleSwitch == 1) {
            ofa.V(i2, wj1Var, appCompatActivity, reportBean, enterStoreBookData, function1, function0, function2);
            return;
        }
        UserInfo userInfo = xxa.a.a;
        CancelRetainPopupConfig retainPopup = userInfo != null ? userInfo.getRetainPopup() : null;
        if (retainPopup != null) {
            try {
                if (retainPopup.getVipType() != i2) {
                    function0.invoke();
                    return;
                }
                Lazy lazy = s2b.a;
                int iF = s2b.F(retainPopup.getConfigId());
                rv.S("VipLimitTimeDiscountManager", "--needShowRetainDialog  triggerFrequency=" + retainPopup.getTriggerFrequency() + "  popupStage=" + retainPopup.getPopupStage() + "  curCount=" + iF + "  --");
                if (iF < retainPopup.getPopupStage()) {
                    function0.invoke();
                    unit = Unit.a;
                } else {
                    int iB = s2b.b(retainPopup.getConfigId());
                    if (iB <= 0) {
                        y(appCompatActivity, retainPopup, reportBean, enterStoreBookData, false, function0, function2);
                        unit = Unit.a;
                    } else if (d(retainPopup.getTriggerFrequency(), iB, retainPopup.getConfigId())) {
                        y(appCompatActivity, retainPopup, reportBean, enterStoreBookData, true, function0, function2);
                        unit = Unit.a;
                    } else {
                        function0.invoke();
                        unit = Unit.a;
                    }
                }
                if (unit != null) {
                    return;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                function0.invoke();
                unit = Unit.a;
            }
        }
        function0.invoke();
        Unit unit2 = Unit.a;
    }

    public static /* synthetic */ void t(AppCompatActivity appCompatActivity, ReportBean reportBean, int i2, EnterStoreBookData enterStoreBookData, Function0 function0, Function2 function2, wj1 wj1Var, ygb ygbVar, int i3) {
        int i4;
        ygb ygbVar2;
        EnterStoreBookData enterStoreBookData2;
        if ((i3 & 8) != 0) {
            enterStoreBookData = null;
        }
        if ((i3 & 64) != 0) {
            wj1Var = null;
        }
        if ((i3 & 128) != 0) {
            i4 = i2;
            enterStoreBookData2 = enterStoreBookData;
            ygbVar2 = null;
        } else {
            i4 = i2;
            ygbVar2 = ygbVar;
            enterStoreBookData2 = enterStoreBookData;
        }
        s(i4, wj1Var, appCompatActivity, reportBean, enterStoreBookData2, function0, ygbVar2, function2);
    }

    /* JADX WARN: Code duplicated, block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040  */
    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    /* JADX WARN: Multi-variable type inference failed */
    public static void u(AppCompatActivity appCompatActivity, VipLimitTimeDiscountManager$DialogShowScene[] vipLimitTimeDiscountManager$DialogShowSceneArr, ReportBean reportBean, EpisodeEntity episodeEntity, String str, Function2 function2, Function2 function3, int i2) {
        UserInfo userInfoB;
        int popupBundleSwitch;
        xw5 xw5Var;
        xw5 xw5Var2;
        xw5 xw5Var3;
        Object obj;
        Unit unit;
        xw5 xw5Var4;
        int iE;
        int iIntValue;
        String strA;
        int i3 = 1;
        boolean z = (i2 & 8) != 0;
        EpisodeEntity episodeEntity2 = (i2 & 16) != 0 ? null : episodeEntity;
        String str2 = (i2 & 32) != 0 ? null : str;
        reportBean.getClass();
        Integer num = com.newleaf.app.android.victor.marketing.a.d;
        if (num != null) {
            String str3 = com.newleaf.app.android.victor.marketing.a.c;
            strA = xxa.a.A();
            if (Intrinsics.b(str3, strA)) {
                popupBundleSwitch = num.intValue();
            } else {
                userInfoB = xxa.a.B();
                if (userInfoB != null) {
                    popupBundleSwitch = userInfoB.getPopupBundleSwitch();
                } else {
                    popupBundleSwitch = 0;
                }
            }
        } else {
            userInfoB = xxa.a.B();
            if (userInfoB != null) {
                popupBundleSwitch = userInfoB.getPopupBundleSwitch();
            } else {
                popupBundleSwitch = 0;
            }
        }
        if (popupBundleSwitch == 1) {
            Integer numA = hu0.a(vipLimitTimeDiscountManager$DialogShowSceneArr);
            if (numA == null) {
                function3.invoke(null, Boolean.FALSE);
                return;
            } else {
                a86.c(new uka(appCompatActivity, numA.intValue(), null, vipLimitTimeDiscountManager$DialogShowSceneArr, false, false, null, null, null, reportBean, episodeEntity2, null, false, null, null, new mk9(function3, i3), function2, null, 324580), new mk9(function3, 2));
                return;
            }
        }
        Function2 function4 = function3;
        AppCompatActivity appCompatActivity2 = appCompatActivity;
        if (str2 == null) {
            l lVar = xxa.a;
            VipLimitTimePopupConfig vipLimitTimePopupConfigG = lVar.G();
            if (vipLimitTimePopupConfigG != null) {
                try {
                    try {
                        if (z) {
                            HashMap map = k;
                            xw5 xw5Var5 = (xw5) map.get(appCompatActivity2);
                            if (xw5Var5 == null) {
                                xw5 xw5Var6 = new xw5(appCompatActivity2);
                                map.put(appCompatActivity2, xw5Var6);
                                xw5Var6.setCancelable(false);
                                xw5Var6.setCanceledOnTouchOutside(false);
                                xw5Var6.show();
                                xw5Var4 = xw5Var6;
                            } else {
                                xw5Var5.show();
                                xw5Var4 = xw5Var5;
                            }
                        } else {
                            try {
                                HashMap map2 = k;
                                xw5 xw5Var7 = (xw5) map2.get(appCompatActivity2);
                                if (xw5Var7 != null) {
                                    xw5Var7.dismiss();
                                }
                                map2.remove(appCompatActivity2);
                                xw5Var4 = null;
                            } catch (Exception e2) {
                                e = e2;
                                xw5Var3 = 0;
                                rv.C("VipLimitTimeDiscountManager", "--recordAndCheckTriggerScene  Exception =" + e + " --");
                                h(xw5Var3, appCompatActivity2);
                                obj = null;
                                function4.invoke(null, Boolean.FALSE);
                                unit = Unit.a;
                                if (unit != null) {
                                    return;
                                }
                                function4.invoke(obj, Boolean.FALSE);
                                Unit unit2 = Unit.a;
                                return;
                            }
                        }
                        VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowSceneK = k(vipLimitTimeDiscountManager$DialogShowSceneArr, vipLimitTimePopupConfigG.getTriggerScene());
                        if (n(vipLimitTimePopupConfigG) && o(vipLimitTimeDiscountManager$DialogShowSceneArr, vipLimitTimePopupConfigG.getTriggerScene())) {
                            try {
                                VipLimitTimePopupConfig vipLimitTimePopupConfigG2 = lVar.G();
                                if (vipLimitTimePopupConfigG2 != null) {
                                    Lazy lazy = s2b.a;
                                    iE = s2b.E(vipLimitTimePopupConfigG2.getConfigId());
                                } else {
                                    iE = 0;
                                }
                            } catch (Exception unused) {
                            }
                            String configId = vipLimitTimePopupConfigG.getConfigId();
                            if (configId == null) {
                                configId = "";
                            }
                            try {
                                Lazy lazy2 = s2b.a;
                                Pair pairI = s2b.i();
                                iIntValue = (!TextUtils.equals(configId, pairI != null ? (String) pairI.getFirst() : null) || pairI == null) ? 0 : ((Number) pairI.getSecond()).intValue();
                            } catch (Exception unused2) {
                            }
                            reportBean.setPopPosition(vipLimitTimeDiscountManager$DialogShowSceneK != null ? l(vipLimitTimeDiscountManager$DialogShowSceneK) : null);
                            EpisodeEntity episodeEntity3 = episodeEntity2;
                            rv.S("VipLimitTimeDiscountManager", "--recordAndCheckTriggerScene  前置条件满足  triggerCondition=" + vipLimitTimePopupConfigG.getTriggerCondition() + "  triggerFrequency=" + vipLimitTimePopupConfigG.getTriggerFrequency() + "  triggerScene=" + vipLimitTimePopupConfigG.getTriggerScene() + "  popupStage=" + vipLimitTimePopupConfigG.getPopupStage() + "  curScene=" + vipLimitTimeDiscountManager$DialogShowSceneK + "  curCount=" + iE + "  limitCount=" + iIntValue + "  popPosition=" + reportBean.getPopPosition() + " --");
                            if (iE < vipLimitTimePopupConfigG.getPopupStage()) {
                                h(xw5Var4, appCompatActivity2);
                                function4.invoke(null, Boolean.FALSE);
                                return;
                            }
                            Lazy lazy3 = s2b.a;
                            s2b.y(vipLimitTimePopupConfigG.getConfigId());
                            try {
                                if (iIntValue <= 0) {
                                    vipLimitTimeDiscountManager$DialogShowSceneK.getClass();
                                    String configId2 = vipLimitTimePopupConfigG.getConfigId();
                                    z(appCompatActivity2, vipLimitTimeDiscountManager$DialogShowSceneK, configId2 == null ? "" : configId2, vipLimitTimePopupConfigG.getTriggerFrequency(), false, reportBean, xw5Var4, episodeEntity3, "", function2, function4);
                                    unit = Unit.a;
                                    function4 = function3;
                                } else if (c(vipLimitTimePopupConfigG.getTriggerFrequency(), iIntValue, vipLimitTimePopupConfigG.getConfigId())) {
                                    vipLimitTimeDiscountManager$DialogShowSceneK.getClass();
                                    String configId3 = vipLimitTimePopupConfigG.getConfigId();
                                    function4 = function3;
                                    z(appCompatActivity, vipLimitTimeDiscountManager$DialogShowSceneK, configId3 == null ? "" : configId3, vipLimitTimePopupConfigG.getTriggerFrequency(), true, reportBean, xw5Var4, episodeEntity3, "", function2, function4);
                                    unit = Unit.a;
                                } else {
                                    function4 = function3;
                                    h(xw5Var4, appCompatActivity);
                                    function4.invoke(null, Boolean.FALSE);
                                    unit = Unit.a;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                appCompatActivity2 = appCompatActivity;
                                function4 = function3;
                                xw5Var3 = xw5Var4;
                                rv.C("VipLimitTimeDiscountManager", "--recordAndCheckTriggerScene  Exception =" + e + " --");
                                h(xw5Var3, appCompatActivity2);
                                obj = null;
                                function4.invoke(null, Boolean.FALSE);
                                unit = Unit.a;
                            }
                        } else {
                            h(xw5Var4, appCompatActivity2);
                            function4.invoke(null, Boolean.FALSE);
                            unit = Unit.a;
                        }
                        obj = null;
                    } catch (Exception e4) {
                        e = e4;
                        xw5Var3 = 0;
                    }
                } catch (Exception e5) {
                    e = e5;
                    xw5Var3 = strA;
                }
                if (unit != null) {
                    return;
                }
            } else {
                obj = null;
            }
            function4.invoke(obj, Boolean.FALSE);
            Unit unit3 = Unit.a;
            return;
        }
        try {
            if (z) {
                HashMap map3 = k;
                xw5Var = (xw5) map3.get(appCompatActivity2);
                try {
                    if (xw5Var == null) {
                        xw5 xw5Var8 = new xw5(appCompatActivity2);
                        map3.put(appCompatActivity2, xw5Var8);
                        xw5Var8.setCancelable(false);
                        xw5Var8.setCanceledOnTouchOutside(false);
                        xw5Var8.show();
                        xw5Var2 = xw5Var8;
                    } else {
                        xw5Var.show();
                        xw5Var2 = xw5Var;
                    }
                } catch (Exception e6) {
                    e = e6;
                    rv.C("VipLimitTimeDiscountManager", "--recordAndCheckTriggerScene  Exception =" + e + " --");
                    h(xw5Var, appCompatActivity2);
                    function4.invoke(null, Boolean.FALSE);
                    Unit unit4 = Unit.a;
                }
            } else {
                HashMap map4 = k;
                xw5 xw5Var9 = (xw5) map4.get(appCompatActivity2);
                if (xw5Var9 != null) {
                    xw5Var9.dismiss();
                }
                map4.remove(appCompatActivity2);
                xw5Var2 = null;
            }
            try {
                z(appCompatActivity2, VipLimitTimeDiscountManager$DialogShowScene.MEMBER, "", 0, false, reportBean, xw5Var2, episodeEntity2, str2, function2, function4);
                Unit unit5 = Unit.a;
            } catch (Exception e7) {
                e = e7;
                xw5Var = xw5Var2;
                rv.C("VipLimitTimeDiscountManager", "--recordAndCheckTriggerScene  Exception =" + e + " --");
                h(xw5Var, appCompatActivity2);
                function4.invoke(null, Boolean.FALSE);
                Unit unit6 = Unit.a;
            }
        } catch (Exception e8) {
            e = e8;
            xw5Var = null;
        }
    }

    public static void v(HashMap map, String str, int i2) {
        if (str != null) {
            try {
                map.put(Long.valueOf(xxa.a.z()), str + SubSlotAdStatusManager.SPLIT_S + i2);
            } catch (Exception e2) {
                e2.printStackTrace();
                Unit unit = Unit.a;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Object, xw5] */
    public static void y(AppCompatActivity appCompatActivity, CancelRetainPopupConfig cancelRetainPopupConfig, ReportBean reportBean, EnterStoreBookData enterStoreBookData, boolean z, Function0 function0, Function2 function2) {
        try {
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            HashMap map = l;
            ?? r1 = map.get(appCompatActivity);
            ref$ObjectRef.element = r1;
            if (r1 == 0) {
                ?? xw5Var = new xw5(appCompatActivity);
                ref$ObjectRef.element = xw5Var;
                map.put(appCompatActivity, xw5Var);
            }
            ((xw5) ref$ObjectRef.element).show();
            yt9 yt9Var = j;
            if (yt9Var != null) {
                yt9Var.h(null);
            }
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            j = com.newleaf.app.android.victor.util.c.c(null, "api/video/store/getRetainInfo", new VipLimitTimeDiscountManager$requestCancelRetainPopupData$1(ref$ObjectRef, appCompatActivity, function0, null), new VipLimitTimeDiscountManager$requestCancelRetainPopupData$2(reportBean, ref$ObjectRef, appCompatActivity, z, cancelRetainPopupConfig, function0, enterStoreBookData, function2, null));
            appCompatActivity.getLifecycle().a(new oe1(ref$ObjectRef, appCompatActivity, 1));
        } catch (Exception e2) {
            e2.printStackTrace();
            function0.invoke();
            rv.C("VipLimitTimeDiscountManager", "--requestCancelRetainPopupData  Exception=" + e2 + " --");
        }
    }

    public static void z(AppCompatActivity appCompatActivity, VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene, String str, int i2, boolean z, ReportBean reportBean, xw5 xw5Var, EpisodeEntity episodeEntity, String str2, Function2 function2, Function2 function3) {
        try {
            yt9 yt9Var = f2148i;
            rv.S("VipLimitTimeDiscountManager", "--requestVipLimitTimePopupData  isRequesting requestVipInfoJob=" + (yt9Var != null ? Boolean.valueOf(yt9Var.isActive()) : null) + " recallParam=" + str2 + " --");
            if ((xw5Var == null || !xw5Var.isShowing()) && xw5Var != null) {
                xw5Var.show();
            }
            yt9 yt9Var2 = f2148i;
            if (yt9Var2 != null) {
                yt9Var2.h(null);
            }
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            f2148i = com.newleaf.app.android.victor.util.c.c(null, "api/video/store/getVipPopupInfo", new VipLimitTimeDiscountManager$requestVipLimitTimePopupData$1(xw5Var, appCompatActivity, function3, null), new VipLimitTimeDiscountManager$requestVipLimitTimePopupData$2(vipLimitTimeDiscountManager$DialogShowScene, reportBean, str2, z, i2, str, xw5Var, appCompatActivity, function3, episodeEntity, function2, null));
            appCompatActivity.getLifecycle().a(new qw3(7, xw5Var, appCompatActivity));
        } catch (Exception unused) {
            h(xw5Var, appCompatActivity);
            function3.invoke(null, Boolean.FALSE);
        }
    }

    public final void A(int i2) {
        c = i2;
        e();
        rv.S("VipLimitTimeDiscountManager", "--updateCountDownValue = " + c + " --");
    }

    public final void b(int i2, ds5 ds5Var, Function1 function1) {
        ds5Var.getClass();
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = b;
        if (((jgb) map.get(numValueOf)) == null) {
            ds5Var.getLifecycle().a(this);
            map.put(Integer.valueOf(i2), new jgb(ds5Var, function1));
            rv.S("VipLimitTimeDiscountManager", "--addObserver  Observer size=" + map.size() + " --");
        } else {
            map.put(Integer.valueOf(i2), new jgb(ds5Var, function1));
            rv.S("VipLimitTimeDiscountManager", "--replaceObserver  Observer size=" + map.size() + " --");
        }
        e();
    }

    public final int i() {
        if (c < 0) {
            c = 0;
        }
        rv.S("VipLimitTimeDiscountManager", "--getCountDownValue = " + c + " --");
        return c;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        ds5Var.getClass();
        lifecycle$Event.getClass();
        try {
            if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                x(ds5Var);
                rv.S("VipLimitTimeDiscountManager", "--ON_DESTROY  Observer size=" + b.size() + " --");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void w() {
        HashMap map = b;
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
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                ((jgb) ((Map.Entry) it.next()).getValue()).a().getLifecycle().c(a);
            }
            map.clear();
            m.postValue(null);
            rv.S("VipLimitTimeDiscountManager", "--release  Observer size=" + map.size() + " --");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void x(ds5 ds5Var) {
        ds5Var.getClass();
        try {
            Iterator it = b.entrySet().iterator();
            while (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                Map.Entry entry = (Map.Entry) next;
                if (Intrinsics.b(((jgb) entry.getValue()).a(), ds5Var)) {
                    ((jgb) entry.getValue()).a().getLifecycle().c(this);
                    it.remove();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            rv.S("VipLimitTimeDiscountManager", "--removeObserver  Exception " + e2 + " --");
        }
    }
}
