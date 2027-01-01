package com.newleaf.app.android.victor.manager;

import android.text.TextUtils;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.crazymaple.common.base.AppConfig;
import com.facebook.AccessToken;
import com.google.android.gms.common.Scopes;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.ComebackPackagePop;
import com.newleaf.app.android.victor.bean.HeartBeatBean;
import com.newleaf.app.android.victor.bean.NegativeFeedBackInfo;
import com.newleaf.app.android.victor.bean.NegativeFeedBackPanelInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.UserTestGroupInfo;
import com.newleaf.app.android.victor.bean.VipLimitTimePopupConfig;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.config.ExtrasKt;
import com.newleaf.app.android.victor.util.SBUtil;
import defpackage.ap3;
import defpackage.c33;
import defpackage.d33;
import defpackage.dd1;
import defpackage.g58;
import defpackage.gx;
import defpackage.ji1;
import defpackage.k5c;
import defpackage.mb1;
import defpackage.oz;
import defpackage.qc4;
import defpackage.r32;
import defpackage.rv;
import defpackage.t76;
import defpackage.tr;
import defpackage.vj9;
import defpackage.x78;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static final /* synthetic */ int o = 0;
    public UserInfo a;
    public volatile String b;
    public long c;
    public Boolean d;
    public String e;
    public long f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2145h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f2146i;
    public int j;
    public volatile boolean k;
    public String l;
    public String m;
    public boolean n;

    public static void G0(l lVar, boolean z, x78 x78Var, int i2) {
        String strDecryptStr;
        HashMap map;
        if ((i2 & 2) != 0) {
            z = true;
        }
        if ((i2 & 4) != 0) {
            x78Var = null;
        }
        lVar.getClass();
        g58 g58Var = com.newleaf.app.android.victor.util.g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        String strE = g58Var.e("login_request_data");
        if (strE.length() == 0) {
            map = null;
        } else {
            try {
                strDecryptStr = SBUtil.decryptStr(strE, SBUtil.PRIVATE_KEY_OLD_VERSION);
            } catch (Exception e) {
                e.printStackTrace();
                strDecryptStr = "";
            }
            map = (HashMap) qc4.a.fromJson(strDecryptStr, new vj9().getType());
        }
        HashMap mapM = map != null ? map : null;
        if (mapM == null) {
            mapM = M();
        }
        mapM.put("login_mode", String.valueOf(1));
        mapM.put("time_zone", ji1.q());
        com.newleaf.app.android.victor.util.b.a.g(mapM, z, x78Var);
    }

    public static void L(l lVar, Function1 function1) {
        lVar.getClass();
        HashMap mapM = M();
        mapM.put("login_mode", String.valueOf(2));
        mapM.put("time_zone", ji1.q());
        com.newleaf.app.android.victor.util.b.a.g(mapM, true, function1);
    }

    public static HashMap M() {
        HashMap mapM = k5c.m("uname", "", "sid", MBridgeConstans.ENDCARD_URL_TYPE_PL);
        mapM.put(Scopes.OPEN_ID, gx.g());
        mapM.put("dev_model", gx.h());
        mapM.put("pic", "");
        mapM.put("email", "");
        mapM.put("network_operator", r32.u());
        return mapM;
    }

    public static boolean e0() {
        return r32.f() != 0;
    }

    public static boolean l0() {
        List<NegativeFeedBackPanelInfo> arrayList;
        NegativeFeedBackInfo bookFeedbackInfo = k.k.r().getBookFeedbackInfo();
        if (bookFeedbackInfo == null || (arrayList = bookFeedbackInfo.getList()) == null) {
            arrayList = new ArrayList<>();
        }
        return !arrayList.isEmpty();
    }

    public static Integer u0(Integer num) {
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return num;
        }
        return null;
    }

    public static void v0(int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        LiveEventBus.get(EventBusConfigKt.EVENT_AD_FREE_STATUS_CHANGED, Boolean.TYPE).post(Boolean.valueOf(i3 == 1));
    }

    public final String A() {
        return String.valueOf(z());
    }

    public final void A0(UserInfoDetail userInfoDetail) {
        if (userInfoDetail != null) {
            int iE = e();
            Account account = userInfoDetail.getAccount();
            if (account != null) {
                Integer numU0 = u0(Integer.valueOf(account.getAd_free_status()));
                account.setAd_free_status(numU0 != null ? numU0.intValue() : iE);
            }
            UserInfo userInfoB = B();
            if (userInfoB != null) {
                userInfoB.setUser_info(userInfoDetail);
            }
            Account account2 = userInfoDetail.getAccount();
            v0(iE, account2 != null ? account2.getAd_free_status() : 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    public final UserInfo B() {
        String strDecryptStr;
        UserInfo userInfo;
        if (this.a == null) {
            com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
            if (com.newleaf.app.android.victor.util.g.T()) {
                g58 g58Var = com.newleaf.app.android.victor.util.g.b;
                if (g58Var == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                String strE = g58Var.e("user_info");
                if (strE.length() == 0) {
                    userInfo = null;
                } else {
                    try {
                        strDecryptStr = SBUtil.decryptStr(strE, SBUtil.PRIVATE_KEY_OLD_VERSION);
                    } catch (Exception e) {
                        e.printStackTrace();
                        strDecryptStr = "";
                    }
                    try {
                        userInfo = (UserInfo) qc4.a.fromJson(strDecryptStr, UserInfo.class);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        FirebaseCrashlytics firebaseCrashlyticsC = ap3.c();
                        if (firebaseCrashlyticsC != null) {
                            firebaseCrashlyticsC.log("getUserInfoInThread:" + strDecryptStr);
                        }
                        FirebaseCrashlytics firebaseCrashlyticsC2 = ap3.c();
                        if (firebaseCrashlyticsC2 != null) {
                            firebaseCrashlyticsC2.recordException(e2);
                        }
                        userInfo = null;
                    }
                }
                if (userInfo == null) {
                    userInfo = null;
                }
            } else {
                userInfo = null;
            }
            this.d = null;
            this.f2146i = null;
            this.l = null;
            this.m = null;
            this.a = userInfo;
        }
        return this.a;
    }

    public final void B0(Integer num) {
        UserInfoDetail user_info;
        Account account;
        int ad_free_status;
        Integer numU0 = u0(num);
        if (numU0 != null) {
            int iIntValue = numU0.intValue();
            UserInfo userInfoB = B();
            if (userInfoB == null || (user_info = userInfoB.getUser_info()) == null || (account = user_info.getAccount()) == null || (ad_free_status = account.getAd_free_status()) == iIntValue) {
                return;
            }
            account.setAd_free_status(iIntValue);
            LiveEventBus.get(EventBusConfigKt.UPDATE_USER_ACCOUNT).post("");
            v0(ad_free_status, iIntValue);
        }
    }

    public final String C() {
        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
        if (com.newleaf.app.android.victor.util.g.R()) {
            this.k = true;
        }
        return this.k ? "1" : MBridgeConstans.ENDCARD_URL_TYPE_PL;
    }

    public final String D() {
        UserInfoDetail user_info;
        String uname;
        UserInfo userInfoB = B();
        return (userInfoB == null || (user_info = userInfoB.getUser_info()) == null || (uname = user_info.getUname()) == null) ? "" : uname;
    }

    public final void D0(String str, List list) {
        UserInfo userInfoB;
        str.getClass();
        if (list == null || !str.equals(A()) || (userInfoB = B()) == null) {
            return;
        }
        Set setQ = oz.Q(new String[]{"serialBookABTest", "drama_playlist_415", "create_playlist"});
        Iterable test_group = userInfoB.getTest_group();
        if (test_group == null) {
            test_group = EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (CollectionsKt.H(setQ, ((UserTestGroupInfo) obj).getName())) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            if (hashSet.add(((UserTestGroupInfo) obj2).getName())) {
                arrayList2.add(obj2);
            }
        }
        Iterable iterable = test_group;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : iterable) {
            if (CollectionsKt.H(setQ, ((UserTestGroupInfo) obj3).getName())) {
                arrayList3.add(obj3);
            }
        }
        int iB = t76.b(dd1.o(arrayList3, 10));
        if (iB < 16) {
            iB = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
        int size2 = arrayList3.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj4 = arrayList3.get(i4);
            i4++;
            UserTestGroupInfo userTestGroupInfo = (UserTestGroupInfo) obj4;
            Pair pair = new Pair(userTestGroupInfo.getName(), new Pair(userTestGroupInfo.getGroup(), userTestGroupInfo.getId()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        int iB2 = t76.b(dd1.o(arrayList2, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iB2 >= 16 ? iB2 : 16);
        int size3 = arrayList2.size();
        while (i2 < size3) {
            Object obj5 = arrayList2.get(i2);
            i2++;
            UserTestGroupInfo userTestGroupInfo2 = (UserTestGroupInfo) obj5;
            Pair pair2 = new Pair(userTestGroupInfo2.getName(), new Pair(userTestGroupInfo2.getGroup(), userTestGroupInfo2.getId()));
            linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
        }
        if (linkedHashMap.equals(linkedHashMap2)) {
            return;
        }
        boolean zA0 = a0();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj6 : iterable) {
            if (!CollectionsKt.H(setQ, ((UserTestGroupInfo) obj6).getName())) {
                arrayList4.add(obj6);
            }
        }
        userInfoB.setTest_group(new ArrayList<>(CollectionsKt.b0(arrayList2, arrayList4)));
        if (zA0 != a0()) {
            LiveEventBus.get(EventBusConfigKt.EVENT_MY_LIST_VERSION_CHANGED).post(Boolean.valueOf(a0()));
        }
    }

    public final String E() {
        UserInfoDetail user_info;
        UserInfo userInfoB = B();
        if (userInfoB == null || (user_info = userInfoB.getUser_info()) == null) {
            return null;
        }
        return user_info.getPic();
    }

    public final void E0(Account account, boolean z) {
        UserInfoDetail user_info;
        UserInfoDetail user_info2;
        UserInfoDetail user_info3;
        UserInfo userInfoB = B();
        if ((userInfoB != null ? userInfoB.getUser_info() : null) == null || account == null) {
            return;
        }
        int iE = e();
        Integer numU0 = u0(Integer.valueOf(account.getAd_free_status()));
        account.setAd_free_status(numU0 != null ? numU0.intValue() : iE);
        UserInfo userInfoB2 = B();
        if (userInfoB2 != null && (user_info3 = userInfoB2.getUser_info()) != null) {
            user_info3.setAccount(account);
        }
        UserInfo userInfoB3 = B();
        if (userInfoB3 != null && (user_info2 = userInfoB3.getUser_info()) != null) {
            user_info2.setCoins(account.getCoins());
        }
        UserInfo userInfoB4 = B();
        if (userInfoB4 != null && (user_info = userInfoB4.getUser_info()) != null) {
            user_info.setBonus(account.getBonus());
        }
        if (z) {
            com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
            com.newleaf.app.android.victor.util.g.g0(B());
        }
        LiveEventBus.get(EventBusConfigKt.UPDATE_USER_ACCOUNT).post("");
        v0(iE, account.getAd_free_status());
    }

    public final int F() {
        UserInfoDetail user_info;
        Account account;
        UserInfo userInfoB = B();
        if (userInfoB == null || (user_info = userInfoB.getUser_info()) == null || (account = user_info.getAccount()) == null) {
            return 0;
        }
        return account.getVipCategory();
    }

    public final void F0(HeartBeatBean heartBeatBean) {
        UserInfoDetail user_info;
        UserInfoDetail user_info2;
        heartBeatBean.getClass();
        y0(heartBeatBean.getCoins());
        x0(heartBeatBean.getBonus());
        UserInfo userInfoB = B();
        if (userInfoB != null && (user_info2 = userInfoB.getUser_info()) != null) {
            user_info2.setAds_free_status(heartBeatBean.getAds_free_status());
        }
        UserInfo userInfoB2 = B();
        if (userInfoB2 == null || (user_info = userInfoB2.getUser_info()) == null) {
            return;
        }
        user_info.setAd_mode(heartBeatBean.getAd_mode());
    }

    public final VipLimitTimePopupConfig G() {
        UserInfo userInfoB = B();
        if (userInfoB != null) {
            return userInfoB.getVipLimitTimePopup();
        }
        return null;
    }

    public final int H() {
        UserInfoDetail user_info;
        Account account;
        UserInfo userInfoB = B();
        if (userInfoB == null || (user_info = userInfoB.getUser_info()) == null || (account = user_info.getAccount()) == null) {
            return 0;
        }
        return account.getVipPoints();
    }

    public final int I() {
        UserInfoDetail user_info;
        Account account;
        UserInfo userInfoB = B();
        if (userInfoB == null || (user_info = userInfoB.getUser_info()) == null || (account = user_info.getAccount()) == null) {
            return 0;
        }
        return account.getVip_status();
    }

    public final int J() {
        UserInfoDetail user_info;
        Account account;
        UserInfo userInfoB = B();
        if (userInfoB == null || (user_info = userInfoB.getUser_info()) == null || (account = user_info.getAccount()) == null) {
            return 0;
        }
        return account.getVip_type();
    }

    public final boolean K() {
        UserTestGroupInfo userTestGroupInfo;
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo2;
        UserInfo userInfoB = B();
        if (userInfoB == null || (test_group = userInfoB.getTest_group()) == null) {
            userTestGroupInfo = null;
        } else {
            int size = test_group.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    userTestGroupInfo2 = null;
                    break;
                }
                userTestGroupInfo2 = test_group.get(i2);
                i2++;
            } while (!"GpDirectLandingPage".equals(userTestGroupInfo2.getName()));
            userTestGroupInfo = userTestGroupInfo2;
        }
        return Intrinsics.b(userTestGroupInfo != null ? userTestGroupInfo.getGroup() : null, "landingPage");
    }

    public final int N() {
        String group;
        ArrayList<UserTestGroupInfo> test_group;
        try {
            UserInfo userInfoB = B();
            UserTestGroupInfo userTestGroupInfo = null;
            if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
                int size = test_group.size();
                int i2 = 0;
                while (i2 < size) {
                    UserTestGroupInfo userTestGroupInfo2 = test_group.get(i2);
                    i2++;
                    if ("HallBannerTitleArtPicDisplay".equals(userTestGroupInfo2.getName())) {
                        userTestGroupInfo = userTestGroupInfo2;
                        break;
                    }
                }
                userTestGroupInfo = userTestGroupInfo;
            }
            if (userTestGroupInfo != null && (group = userTestGroupInfo.getGroup()) != null) {
                return Integer.parseInt(group);
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    public final boolean O() {
        UserInfo userInfoB = B();
        if (userInfoB != null) {
            return userInfoB.getHallBackPressOpt();
        }
        return false;
    }

    public final boolean P() {
        UserInfo userInfoB = B();
        return userInfoB != null && userInfoB.getIs_48h_user() == 1;
    }

    public final boolean Q() {
        UserInfoDetail user_info;
        UserInfo userInfoB = B();
        return (userInfoB == null || (user_info = userInfoB.getUser_info()) == null || user_info.getSid() == 0) ? false : true;
    }

    public final boolean R() {
        UserTestGroupInfo userTestGroupInfo;
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo2;
        UserInfo userInfoB = B();
        if (userInfoB == null || (test_group = userInfoB.getTest_group()) == null) {
            userTestGroupInfo = null;
        } else {
            int size = test_group.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    userTestGroupInfo2 = null;
                    break;
                }
                userTestGroupInfo2 = test_group.get(i2);
                i2++;
            } while (!"display_tag_1".equals(userTestGroupInfo2.getName()));
            userTestGroupInfo = userTestGroupInfo2;
        }
        return Intrinsics.b(userTestGroupInfo != null ? userTestGroupInfo.getGroup() : null, "dynamic_distribution");
    }

    public final boolean S() {
        ComebackPackagePop comebackPagePop;
        UserInfo userInfoB = B();
        return ((userInfoB == null || (comebackPagePop = userInfoB.getComebackPagePop()) == null) ? 0 : comebackPagePop.getUserType()) == 1;
    }

    public final boolean T() {
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo;
        UserInfo userInfoB = B();
        String group = null;
        if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
            int size = test_group.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    userTestGroupInfo = null;
                    break;
                }
                userTestGroupInfo = test_group.get(i2);
                i2++;
            } while (!"comingsoon_ai_timecopy".equals(userTestGroupInfo.getName()));
            UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
            if (userTestGroupInfo2 != null) {
                group = userTestGroupInfo2.getGroup();
            }
        }
        return Intrinsics.b(group, "C") || Intrinsics.b(group, "D");
    }

    public final boolean U() {
        ArrayList<UserTestGroupInfo> test_group;
        if (TextUtils.isEmpty(this.e)) {
            UserInfo userInfoB = B();
            if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
                int size = test_group.size();
                int i2 = 0;
                while (i2 < size) {
                    UserTestGroupInfo userTestGroupInfo = test_group.get(i2);
                    i2++;
                    UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
                    if (Intrinsics.b(userTestGroupInfo2.getName(), "Cms_Player")) {
                        if (Intrinsics.b(userTestGroupInfo2.getGroup(), "local")) {
                            this.e = AppConfig.INSTANCE.getCMS_SDK();
                            return true;
                        }
                        this.e = AppConfig.INSTANCE.getALIBABA_SDK();
                        return false;
                    }
                }
            }
            this.e = AppConfig.INSTANCE.getALIBABA_SDK();
        }
        return Intrinsics.b(AppConfig.INSTANCE.getCMS_SDK(), this.e);
    }

    public final boolean V() {
        UserTestGroupInfo userTestGroupInfo;
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo2;
        UserInfo userInfoB = B();
        if (userInfoB == null || (test_group = userInfoB.getTest_group()) == null) {
            userTestGroupInfo = null;
        } else {
            int size = test_group.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    userTestGroupInfo2 = null;
                    break;
                }
                userTestGroupInfo2 = test_group.get(i2);
                i2++;
            } while (!"rs_hall_ui".equals(userTestGroupInfo2.getName()));
            userTestGroupInfo = userTestGroupInfo2;
        }
        return Intrinsics.b(userTestGroupInfo != null ? userTestGroupInfo.getGroup() : null, "new");
    }

    public final boolean W() {
        UserInfoDetail user_info;
        UserInfo userInfoB = B();
        return (userInfoB == null || (user_info = userInfoB.getUser_info()) == null || user_info.getUid() <= 0) ? false : true;
    }

    public final boolean X() {
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo;
        UserInfo userInfoB = B();
        String group = null;
        if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
            int size = test_group.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    userTestGroupInfo = null;
                    break;
                }
                userTestGroupInfo = test_group.get(i2);
                i2++;
            } while (!"ai_tag_test".equals(userTestGroupInfo.getName()));
            UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
            if (userTestGroupInfo2 != null) {
                group = userTestGroupInfo2.getGroup();
            }
        }
        return Intrinsics.b(group, "2") || Intrinsics.b(group, "4");
    }

    public final boolean Y() {
        UserTestGroupInfo userTestGroupInfo;
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo2;
        UserInfo userInfoB = B();
        if (userInfoB == null || (test_group = userInfoB.getTest_group()) == null) {
            userTestGroupInfo = null;
        } else {
            int size = test_group.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    userTestGroupInfo2 = null;
                    break;
                }
                userTestGroupInfo2 = test_group.get(i2);
                i2++;
            } while (!TextUtils.equals(userTestGroupInfo2.getName(), "bottom_tab_adaptation"));
            userTestGroupInfo = userTestGroupInfo2;
        }
        return TextUtils.equals(userTestGroupInfo != null ? userTestGroupInfo.getGroup() : null, "new");
    }

    public final boolean Z() {
        UserTestGroupInfo userTestGroupInfo;
        String group;
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo2;
        UserInfo userInfoB = B();
        if (userInfoB == null || (test_group = userInfoB.getTest_group()) == null) {
            userTestGroupInfo = null;
        } else {
            int size = test_group.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    userTestGroupInfo2 = null;
                    break;
                }
                userTestGroupInfo2 = test_group.get(i2);
                i2++;
            } while (!TextUtils.equals(userTestGroupInfo2.getName(), "HallV4AbTest"));
            userTestGroupInfo = userTestGroupInfo2;
        }
        if ((userTestGroupInfo != null ? userTestGroupInfo.getGroup() : null) == null || (group = userTestGroupInfo.getGroup()) == null) {
            return true;
        }
        return StringsKt.M(group, "newHall", false);
    }

    public final boolean a() {
        ArrayList<UserTestGroupInfo> test_group;
        UserInfo userInfoB = B();
        if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
            int size = test_group.size();
            int i2 = 0;
            while (i2 < size) {
                UserTestGroupInfo userTestGroupInfo = test_group.get(i2);
                i2++;
                UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
                if (Intrinsics.b(userTestGroupInfo2.getName(), "DelayInitAdSdk")) {
                    return Intrinsics.b(userTestGroupInfo2.getGroup(), "1");
                }
            }
        }
        return false;
    }

    public final boolean a0() {
        ArrayList<UserTestGroupInfo> test_group;
        String group;
        Integer intOrNull;
        ArrayList<UserTestGroupInfo> test_group2;
        String group2;
        UserInfo userInfoB = B();
        if (userInfoB != null && (test_group2 = userInfoB.getTest_group()) != null && !test_group2.isEmpty()) {
            int size = test_group2.size();
            int i2 = 0;
            while (i2 < size) {
                UserTestGroupInfo userTestGroupInfo = test_group2.get(i2);
                i2++;
                UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
                if (Intrinsics.b(userTestGroupInfo2.getName(), "drama_playlist_415") && (group2 = userTestGroupInfo2.getGroup()) != null && group2.length() != 0) {
                    return true;
                }
            }
        }
        UserInfo userInfoB2 = B();
        if (userInfoB2 != null && (test_group = userInfoB2.getTest_group()) != null && !test_group.isEmpty()) {
            int size2 = test_group.size();
            int i3 = 0;
            while (i3 < size2) {
                UserTestGroupInfo userTestGroupInfo3 = test_group.get(i3);
                i3++;
                UserTestGroupInfo userTestGroupInfo4 = userTestGroupInfo3;
                if (Intrinsics.b(userTestGroupInfo4.getName(), "serialBookABTest") && (group = userTestGroupInfo4.getGroup()) != null && (intOrNull = StringsKt.toIntOrNull(group)) != null && intOrNull.intValue() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b() {
        UserInfo userInfoB = B();
        if (userInfoB != null) {
            return userInfoB.getAllow_shot();
        }
        return false;
    }

    public final boolean b0() {
        String group;
        ArrayList<UserTestGroupInfo> test_group;
        Boolean bool = this.f2146i;
        if (bool != null) {
            return bool.equals(Boolean.TRUE);
        }
        UserInfo userInfoB = B();
        UserTestGroupInfo userTestGroupInfo = null;
        if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
            int size = test_group.size();
            int i2 = 0;
            while (i2 < size) {
                UserTestGroupInfo userTestGroupInfo2 = test_group.get(i2);
                i2++;
                if ("vipCheckInUiStyle".equals(userTestGroupInfo2.getName())) {
                    userTestGroupInfo = userTestGroupInfo2;
                    break;
                }
            }
            userTestGroupInfo = userTestGroupInfo;
        }
        Boolean boolValueOf = (userTestGroupInfo == null || (group = userTestGroupInfo.getGroup()) == null) ? Boolean.FALSE : Boolean.valueOf(kotlin.text.d.y(group, "new_", false));
        this.f2146i = boolValueOf;
        return boolValueOf.equals(Boolean.TRUE);
    }

    public final boolean c() {
        boolean zEquals;
        Boolean appThirdPaySwitch;
        UserTestGroupInfo userTestGroupInfo;
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo2;
        try {
            UserInfo userInfoB = B();
            if (userInfoB == null || (test_group = userInfoB.getTest_group()) == null) {
                userTestGroupInfo = null;
            } else {
                int size = test_group.size();
                int i2 = 0;
                do {
                    if (i2 >= size) {
                        userTestGroupInfo2 = null;
                        break;
                    }
                    userTestGroupInfo2 = test_group.get(i2);
                    i2++;
                } while (!"googleThirdPay".equals(userTestGroupInfo2.getName()));
                userTestGroupInfo = userTestGroupInfo2;
            }
            zEquals = TextUtils.equals(userTestGroupInfo != null ? userTestGroupInfo.getGroup() : null, "open");
        } catch (Exception unused) {
            zEquals = false;
        }
        if (!zEquals) {
            UserInfo userInfoB2 = B();
            if (!((userInfoB2 == null || (appThirdPaySwitch = userInfoB2.getAppThirdPaySwitch()) == null) ? false : appThirdPaySwitch.booleanValue())) {
                return false;
            }
        }
        return true;
    }

    public final boolean c0() {
        return oz.Q(new String[]{"1", ExtrasKt.KISS_TYPE_COMIC_STR}).contains(q());
    }

    public final String d() {
        UserInfoDetail user_info;
        UserInfo userInfoB = B();
        if (userInfoB == null || (user_info = userInfoB.getUser_info()) == null) {
            return "";
        }
        if (user_info.getSid() == 4 || user_info.getOriginalLoginSid() == 4) {
            return "email";
        }
        if (user_info.getSid() == 2) {
            return "fb";
        }
        if (user_info.getSid() == 3) {
            return "gp";
        }
        if (user_info.getSid() == 5) {
            return "tk";
        }
        return user_info.getSid() == 7 ? "phone" : "vistor";
    }

    public final boolean d0() {
        ArrayList<UserTestGroupInfo> test_group;
        Boolean bool = this.d;
        if (bool != null) {
            bool.getClass();
            return bool.booleanValue();
        }
        UserInfo userInfoB = B();
        if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
            int size = test_group.size();
            int i2 = 0;
            while (i2 < size) {
                UserTestGroupInfo userTestGroupInfo = test_group.get(i2);
                i2++;
                UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
                if (Intrinsics.b(userTestGroupInfo2.getName(), "CdnDispatch")) {
                    Boolean boolValueOf = Boolean.valueOf(Intrinsics.b(userTestGroupInfo2.getGroup(), "open"));
                    this.d = boolValueOf;
                    return boolValueOf.booleanValue();
                }
            }
        }
        this.d = Boolean.FALSE;
        return false;
    }

    public final int e() {
        UserInfoDetail user_info;
        Account account;
        UserInfo userInfoB = B();
        if (userInfoB == null || (user_info = userInfoB.getUser_info()) == null || (account = user_info.getAccount()) == null) {
            return 0;
        }
        return account.getAd_free_status();
    }

    public final Object f(SuspendLambda suspendLambda) {
        String strI = i();
        if (strI != null) {
            return strI;
        }
        c33 c33Var = d33.b;
        return kotlinx.coroutines.c.l(rv.q0(3000L, DurationUnit.MILLISECONDS), new UserManager$getAdidWithRequest$3(this, null), suspendLambda);
    }

    public final boolean f0() {
        UserTestGroupInfo userTestGroupInfo;
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo2;
        UserInfo userInfoB = B();
        if (userInfoB == null || (test_group = userInfoB.getTest_group()) == null) {
            userTestGroupInfo = null;
        } else {
            int size = test_group.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    userTestGroupInfo2 = null;
                    break;
                }
                userTestGroupInfo2 = test_group.get(i2);
                i2++;
            } while (!"payment_compliance".equals(userTestGroupInfo2.getName()));
            userTestGroupInfo = userTestGroupInfo2;
        }
        return Intrinsics.b(userTestGroupInfo != null ? userTestGroupInfo.getGroup() : null, "open");
    }

    public final int g() {
        UserInfoDetail user_info;
        UserInfo userInfoB = B();
        if (userInfoB == null || (user_info = userInfoB.getUser_info()) == null) {
            return 0;
        }
        return user_info.getBonus();
    }

    public final boolean g0() {
        UserInfoDetail user_info;
        UserInfo userInfoB = B();
        return (userInfoB == null || (user_info = userInfoB.getUser_info()) == null || user_info.getIs_pay() != 1) ? false : true;
    }

    public final int h() {
        UserInfo userInfoB = B();
        if (userInfoB != null) {
            return userInfoB.getBonus_exchange();
        }
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    public final boolean h0() {
        UserTestGroupInfo userTestGroupInfo;
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo2;
        String group;
        UserInfo userInfoB = B();
        if (userInfoB == null || (test_group = userInfoB.getTest_group()) == null) {
            userTestGroupInfo = null;
        } else {
            int size = test_group.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    userTestGroupInfo2 = null;
                    break;
                }
                userTestGroupInfo2 = test_group.get(i2);
                i2++;
            } while (!Intrinsics.b(userTestGroupInfo2.getName(), "43_playlist"));
            userTestGroupInfo = userTestGroupInfo2;
            if (userTestGroupInfo == null || (group = userTestGroupInfo.getGroup()) == null || StringsKt.V(group)) {
                userTestGroupInfo = null;
            }
        }
        return Intrinsics.b(userTestGroupInfo != null ? userTestGroupInfo.getGroup() : null, "B");
    }

    public final String i() {
        String str = this.b;
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        try {
            com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
            g58 g58Var = com.newleaf.app.android.victor.util.g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            String strE = g58Var.e("adid_str");
            if (strE.length() <= 0) {
                strE = null;
            }
            if (strE != null) {
                z0(strE);
                return strE;
            }
            return null;
        } catch (Exception unused) {
        }
    }

    public final boolean i0() {
        String group;
        Integer intOrNull;
        ArrayList<UserTestGroupInfo> test_group;
        UserInfo userInfoB = B();
        UserTestGroupInfo userTestGroupInfo = null;
        if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
            int size = test_group.size();
            int i2 = 0;
            while (i2 < size) {
                UserTestGroupInfo userTestGroupInfo2 = test_group.get(i2);
                i2++;
                if ("serialBookABTest".equals(userTestGroupInfo2.getName())) {
                    userTestGroupInfo = userTestGroupInfo2;
                    break;
                }
            }
            userTestGroupInfo = userTestGroupInfo;
        }
        return ((userTestGroupInfo == null || (group = userTestGroupInfo.getGroup()) == null || (intOrNull = StringsKt.toIntOrNull(group)) == null) ? 0 : intOrNull.intValue()) > 0;
    }

    public final int j() {
        UserInfoDetail user_info;
        UserInfo userInfoB = B();
        if (userInfoB == null || (user_info = userInfoB.getUser_info()) == null) {
            return 0;
        }
        return user_info.getCoins();
    }

    public final boolean j0() {
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo;
        UserInfo userInfoB = B();
        String group = null;
        if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
            int size = test_group.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    userTestGroupInfo = null;
                    break;
                }
                userTestGroupInfo = test_group.get(i2);
                i2++;
            } while (!"create_playlist".equals(userTestGroupInfo.getName()));
            UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
            if (userTestGroupInfo2 != null) {
                group = userTestGroupInfo2.getGroup();
            }
        }
        return Intrinsics.b(group, "1");
    }

    public final int k() {
        UserInfo userInfoB = B();
        if (userInfoB != null) {
            return userInfoB.getCoins_exchange();
        }
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    public final boolean k0() {
        String group;
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo;
        UserInfo userInfoB = B();
        if (userInfoB == null || (test_group = userInfoB.getTest_group()) == null) {
            group = "";
        } else {
            int size = test_group.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    userTestGroupInfo = null;
                    break;
                }
                userTestGroupInfo = test_group.get(i2);
                i2++;
            } while (!"GetAssetInfoFromSameDevice".equals(userTestGroupInfo.getName()));
            UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
            if (userTestGroupInfo2 == null || (group = userTestGroupInfo2.getGroup()) == null) {
                group = "";
            }
        }
        return group.equals("open");
    }

    public final long l() {
        return this.f;
    }

    public final boolean m() {
        return I() == 1 && F() == 2 && e() == 1;
    }

    public final boolean m0() {
        if (this.j <= -1) {
            UserInfo userInfoB = B();
            this.j = userInfoB != null ? userInfoB.getReadCountScoreSwitch() : 0;
        }
        return this.j == 1;
    }

    public final int n() {
        UserInfoDetail user_info;
        Account account;
        UserInfo userInfoB = B();
        if (userInfoB == null || (user_info = userInfoB.getUser_info()) == null || (account = user_info.getAccount()) == null) {
            return 0;
        }
        return account.getTotal_option_cards();
    }

    public final boolean n0() {
        UserInfo userInfoB = B();
        if (userInfoB != null) {
            return userInfoB.getCoins_bonus_split_switch();
        }
        return false;
    }

    public final String o() {
        UserTestGroupInfo userTestGroupInfo;
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo2;
        UserInfo userInfoB = B();
        if (userInfoB == null || (test_group = userInfoB.getTest_group()) == null) {
            userTestGroupInfo = null;
        } else {
            int size = test_group.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    userTestGroupInfo2 = null;
                    break;
                }
                userTestGroupInfo2 = test_group.get(i2);
                i2++;
            } while (!TextUtils.equals(userTestGroupInfo2.getName(), "landingPage"));
            userTestGroupInfo = userTestGroupInfo2;
        }
        if (userTestGroupInfo != null) {
            return userTestGroupInfo.getGroup();
        }
        return null;
    }

    public final boolean o0() {
        UserInfo userInfoB = B();
        return (userInfoB != null ? userInfoB.getIs_forbid() : 0) == 1;
    }

    public final int p() {
        UserInfoDetail user_info;
        Account account;
        UserInfo userInfoB = B();
        if (userInfoB == null || (user_info = userInfoB.getUser_info()) == null || (account = user_info.getAccount()) == null) {
            return 0;
        }
        return account.getOtpVip();
    }

    public final boolean p0() {
        UserInfoDetail user_info;
        Account account;
        UserInfo userInfoB = B();
        return (userInfoB == null || (user_info = userInfoB.getUser_info()) == null || (account = user_info.getAccount()) == null || account.getVip_status() != 1) ? false : true;
    }

    public final String q() {
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo;
        String str = this.m;
        if (str != null) {
            return str;
        }
        UserInfo userInfoB = B();
        String group = null;
        if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
            int size = test_group.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    userTestGroupInfo = null;
                    break;
                }
                userTestGroupInfo = test_group.get(i2);
                i2++;
            } while (!"dev39_player_clarity_auto".equals(userTestGroupInfo.getName()));
            UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
            if (userTestGroupInfo2 != null) {
                group = userTestGroupInfo2.getGroup();
            }
        }
        this.m = group;
        if (group == null) {
            this.m = "-1";
        }
        String str2 = this.m;
        return str2 == null ? "-1" : str2;
    }

    public final String q0() {
        UserInfoDetail user_info;
        UserInfo userInfoB = B();
        if (userInfoB == null || (user_info = userInfoB.getUser_info()) == null) {
            return null;
        }
        return user_info.getLoginEmail();
    }

    public final String r() {
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo;
        String str = this.l;
        if (str != null) {
            return str;
        }
        UserInfo userInfoB = B();
        String group = null;
        if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
            int size = test_group.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    userTestGroupInfo = null;
                    break;
                }
                userTestGroupInfo = test_group.get(i2);
                i2++;
            } while (!"dev39_player_clarity_global".equals(userTestGroupInfo.getName()));
            UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
            if (userTestGroupInfo2 != null) {
                group = userTestGroupInfo2.getGroup();
            }
        }
        this.l = group;
        if (group == null) {
            this.l = "-1";
        }
        String str2 = this.l;
        return str2 == null ? "-1" : str2;
    }

    public final boolean r0() {
        String strS0 = s0();
        return strS0.equals("ForYou") || strS0.equals("foryou_guidebar");
    }

    public final int s() {
        String group;
        ArrayList<UserTestGroupInfo> test_group;
        UserInfo userInfoB = B();
        UserTestGroupInfo userTestGroupInfo = null;
        if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
            int size = test_group.size();
            int i2 = 0;
            while (i2 < size) {
                UserTestGroupInfo userTestGroupInfo2 = test_group.get(i2);
                i2++;
                if ("VotePlayInfo".equals(userTestGroupInfo2.getName())) {
                    userTestGroupInfo = userTestGroupInfo2;
                    break;
                }
            }
            userTestGroupInfo = userTestGroupInfo;
        }
        if (userTestGroupInfo == null || (group = userTestGroupInfo.getGroup()) == null) {
            group = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
        Integer intOrNull = StringsKt.toIntOrNull(group);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    public final String s0() {
        ArrayList<UserTestGroupInfo> test_group;
        UserInfo userInfoB = B();
        if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
            int size = test_group.size();
            int i2 = 0;
            while (i2 < size) {
                UserTestGroupInfo userTestGroupInfo = test_group.get(i2);
                i2++;
                UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
                if (Intrinsics.b(userTestGroupInfo2.getName(), "HomePage")) {
                    String group = userTestGroupInfo2.getGroup();
                    return group == null ? "Home" : group;
                }
            }
        }
        return "Home";
    }

    public final String t() {
        String group;
        ArrayList<UserTestGroupInfo> test_group;
        UserInfo userInfoB = B();
        UserTestGroupInfo userTestGroupInfo = null;
        if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
            int size = test_group.size();
            int i2 = 0;
            while (i2 < size) {
                UserTestGroupInfo userTestGroupInfo2 = test_group.get(i2);
                i2++;
                if (TextUtils.equals(userTestGroupInfo2.getName(), "finishRecommend")) {
                    userTestGroupInfo = userTestGroupInfo2;
                    break;
                }
            }
            userTestGroupInfo = userTestGroupInfo;
        }
        return (userTestGroupInfo == null || (group = userTestGroupInfo.getGroup()) == null) ? "old" : group;
    }

    public final boolean t0() {
        UserTestGroupInfo userTestGroupInfo;
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo2;
        UserInfo userInfoB = B();
        if (userInfoB == null || (test_group = userInfoB.getTest_group()) == null) {
            userTestGroupInfo = null;
        } else {
            int size = test_group.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    userTestGroupInfo2 = null;
                    break;
                }
                userTestGroupInfo2 = test_group.get(i2);
                i2++;
            } while (!"PushRedPoint".equals(userTestGroupInfo2.getName()));
            userTestGroupInfo = userTestGroupInfo2;
        }
        return "no_push_no_point".equals(userTestGroupInfo != null ? userTestGroupInfo.getGroup() : null);
    }

    public final String u() {
        int iJ = J();
        int iP = p();
        if (iJ > 0 && iP == 1) {
            return "app_and_carrier";
        }
        if (iJ == 0 && iP == 1) {
            return "carrier";
        }
        return (iJ <= 0 || iP == 1) ? "" : MBridgeConstans.DYNAMIC_VIEW_WX_APP;
    }

    public final String v() {
        String session;
        UserInfo userInfoB = B();
        return (userInfoB == null || (session = userInfoB.getSession()) == null) ? "" : session;
    }

    public final int w() {
        UserInfoDetail user_info;
        UserInfo userInfoB = B();
        if (userInfoB == null || (user_info = userInfoB.getUser_info()) == null) {
            return 0;
        }
        return user_info.getSid();
    }

    public final boolean w0(UserInfo userInfo) {
        ArrayList<UserTestGroupInfo> test_group;
        UserInfoDetail user_info;
        UserInfoDetail user_info2;
        int i2 = 0;
        this.k = false;
        this.f2145h = true;
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        if (userInfo != null) {
            UserInfoDetail user_info3 = userInfo.getUser_info();
            if (user_info3 != null && user_info3.getUid() > 0) {
                UserInfo userInfoB = B();
                ref$BooleanRef.element = (userInfoB == null || (user_info2 = userInfoB.getUser_info()) == null || user_info2.getUid() == user_info3.getUid()) ? false : true;
            }
            UserTestGroupInfo userTestGroupInfo = null;
            this.d = null;
            this.f2146i = null;
            this.l = null;
            this.m = null;
            this.a = userInfo;
            UserInfoDetail user_info4 = userInfo.getUser_info();
            long uid = user_info4 != null ? user_info4.getUid() : 0L;
            this.c = uid;
            Long lValueOf = Long.valueOf(uid);
            if (uid <= 0) {
                lValueOf = null;
            }
            mb1.c(lValueOf != null ? String.valueOf(lValueOf.longValue()) : null);
            UserInfo userInfoB2 = B();
            if (userInfoB2 != null && (user_info = userInfoB2.getUser_info()) != null && user_info.getUid() > 0) {
                String strValueOf = String.valueOf(user_info.getUid());
                String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.APP_USER_ID);
                if (TextUtils.isEmpty(string) || !TextUtils.equals(string, strValueOf)) {
                    AppsFlyerLib.getInstance().setCustomerUserId(strValueOf);
                    com.newleaf.app.android.victor.report.kissreport.a.b();
                }
            }
            UserInfo userInfoB3 = B();
            if (userInfoB3 != null && (test_group = userInfoB3.getTest_group()) != null) {
                int size = test_group.size();
                while (i2 < size) {
                    UserTestGroupInfo userTestGroupInfo2 = test_group.get(i2);
                    i2++;
                    if (Intrinsics.b(userTestGroupInfo2.getName(), "Cms_Player")) {
                        userTestGroupInfo = userTestGroupInfo2;
                        break;
                    }
                }
                userTestGroupInfo = userTestGroupInfo;
            }
            String alibaba_sdk = (userTestGroupInfo == null || !Intrinsics.b(userTestGroupInfo.getGroup(), "local")) ? AppConfig.INSTANCE.getALIBABA_SDK() : AppConfig.INSTANCE.getCMS_SDK();
            this.e = alibaba_sdk;
            if (U()) {
                AppConfig appConfig = AppConfig.INSTANCE;
                appConfig.setPlayerEngine(appConfig.getCMS_SDK());
                appConfig.setPlayerEngineVersion(appConfig.getVolcanoPlayerEngineVersion());
            } else {
                AppConfig appConfig2 = AppConfig.INSTANCE;
                appConfig2.setPlayerEngine(appConfig2.getALIBABA_SDK_MULTI());
                appConfig2.setPlayerEngineVersion(appConfig2.getAliPlayerEngineVersion());
            }
            if (ref$BooleanRef.element) {
                this.j = -1;
                LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).post(B());
                k.k.u(Integer.valueOf(userInfo.getUac_privilege()));
            } else {
                k.k.b(Integer.valueOf(userInfo.getUac_privilege()), "userLogin");
            }
            com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
            com.newleaf.app.android.victor.util.g.g0(this.a);
        }
        return ref$BooleanRef.element;
    }

    public final int x() {
        UserInfoDetail user_info;
        Account account;
        UserInfo userInfoB = B();
        if (userInfoB == null || (user_info = userInfoB.getUser_info()) == null || (account = user_info.getAccount()) == null) {
            return 0;
        }
        return account.getSub_type();
    }

    public final void x0(int i2) {
        UserInfoDetail user_info;
        UserInfo userInfoB = B();
        if (userInfoB == null || (user_info = userInfoB.getUser_info()) == null) {
            return;
        }
        user_info.setBonus(i2);
    }

    public final int y() {
        return g() + j();
    }

    public final void y0(int i2) {
        UserInfoDetail user_info;
        UserInfo userInfoB = B();
        if (userInfoB == null || (user_info = userInfoB.getUser_info()) == null) {
            return;
        }
        user_info.setCoins(i2);
    }

    public final long z() {
        UserInfoDetail user_info;
        long j = this.c;
        Long lValueOf = Long.valueOf(j);
        Long lValueOf2 = null;
        if (j <= 0) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
        g58 g58Var = com.newleaf.app.android.victor.util.g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        Long lD = g58Var.d(0L, AccessToken.USER_ID_KEY);
        if (lD.longValue() <= 0) {
            lD = null;
        }
        if (lD != null) {
            return lD.longValue();
        }
        UserInfo userInfoB = B();
        if (userInfoB != null && (user_info = userInfoB.getUser_info()) != null) {
            lValueOf2 = Long.valueOf(user_info.getUid());
        }
        if (lValueOf2 != null) {
            return lValueOf2.longValue();
        }
        return 0L;
    }

    public final void z0(String str) {
        this.b = str;
        if (str == null) {
            str = "";
        }
        mb1.b(new tr(null, null, null, 55, str, null, null));
    }
}
