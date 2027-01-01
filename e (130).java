package com.newleaf.app.android.victor.common;

import android.os.Bundle;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.bean.PopData;
import com.newleaf.app.android.victor.dialog.bean.PopScene;
import com.newleaf.app.android.victor.dialog.bean.PopType;
import com.newleaf.app.android.victor.dialog.web.CheckInWebDialog;
import com.newleaf.app.android.victor.dialog.web.ChristmasWebDialog;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import defpackage.nk2;
import defpackage.ob1;
import defpackage.s2b;
import defpackage.vd;
import defpackage.yt9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e {
    public static yt9 a;
    public static ArrayList b;
    public static final ArrayList c = new ArrayList();
    public static volatile boolean d;
    public static EpisodeEntity e;

    public static final void a(List list) {
        Object next;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            PopData popData = (PopData) next;
            if (popData.getType() == PopType.WEB_CHECK_IN.getType() && popData.getCondition() == PopScene.DISCOVER.getCondition()) {
                break;
            }
        }
        PopData popData2 = (PopData) next;
        if (popData2 != null) {
            LiveEventBus.get(EventBusConfigKt.EVENT_DISCOVER_WEB_CHECK_IN, PopData.class).post(popData2);
        } else {
            HashMap map = nk2.a;
            nk2.a(TabType.HOME).d();
        }
    }

    public static ArrayList b() {
        ArrayList arrayList = b;
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((PopData) obj).getCondition() == PopScene.DISCOVER.getCondition()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = b;
        if (arrayList3 != null) {
            ArrayList arrayList4 = new ArrayList(arrayList3);
            arrayList4.removeAll(arrayList2);
            b = arrayList4;
        }
        return o(PopScene.DISCOVER, arrayList2);
    }

    public static ArrayList c() {
        ArrayList arrayList = b;
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((PopData) obj).getCondition() == PopScene.FOR_YOU.getCondition()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = b;
        if (arrayList3 != null) {
            ArrayList arrayList4 = new ArrayList(arrayList3);
            arrayList4.removeAll(arrayList2);
            b = arrayList4;
        }
        return o(PopScene.FOR_YOU, arrayList2);
    }

    public static ArrayList d() {
        ArrayList arrayList = b;
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((PopData) obj).getCondition() == PopScene.H5_ACTIVITY.getCondition()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = b;
        if (arrayList3 != null) {
            ArrayList arrayList4 = new ArrayList(arrayList3);
            arrayList4.removeAll(arrayList2);
            b = arrayList4;
        }
        return o(PopScene.H5_ACTIVITY, arrayList2);
    }

    public static ArrayList e() {
        ArrayList arrayList = b;
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((PopData) obj).getCondition() == PopScene.MY_LIST.getCondition()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = b;
        if (arrayList3 != null) {
            ArrayList arrayList4 = new ArrayList(arrayList3);
            arrayList4.removeAll(arrayList2);
            b = arrayList4;
        }
        return o(PopScene.MY_LIST, arrayList2);
    }

    public static String f(int i2) {
        if (i2 == PopScene.DISCOVER.getCondition() || i2 == PopScene.OUT_PLAYER_IN_DISCOVER.getCondition()) {
            return "discover";
        }
        if (i2 == PopScene.FOR_YOU.getCondition()) {
            return "for_you";
        }
        if (i2 == PopScene.MY_LIST.getCondition()) {
            return "library_main";
        }
        if (i2 == PopScene.REWARDS_TASK.getCondition() || i2 == PopScene.REWARDS_VIP.getCondition()) {
            return "earn_rewards";
        }
        if (i2 == PopScene.PROFILE.getCondition()) {
            return "profile_main";
        }
        if (i2 == PopScene.STORE.getCondition()) {
            return "store";
        }
        if (i2 == PopScene.H5_ACTIVITY.getCondition()) {
            return "h5_page";
        }
        return i2 == PopScene.PAYWALL.getCondition() ? "player" : "";
    }

    public static ArrayList g() {
        ArrayList arrayList = b;
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((PopData) obj).getCondition() == PopScene.PAYWALL.getCondition()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = b;
        if (arrayList3 != null) {
            ArrayList arrayList4 = new ArrayList(arrayList3);
            arrayList4.removeAll(arrayList2);
            b = arrayList4;
        }
        return o(PopScene.PAYWALL, arrayList2);
    }

    public static void h() {
        yt9 yt9Var = a;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        a = com.newleaf.app.android.victor.util.c.c(null, "/api/video/sys/getCommonPopupApi", new PopConfigManager$getPopConfig$1(null), new PopConfigManager$getPopConfig$2(null));
    }

    public static ArrayList i() {
        ArrayList arrayList = b;
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((PopData) obj).getCondition() == PopScene.PROFILE.getCondition()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = b;
        if (arrayList3 != null) {
            ArrayList arrayList4 = new ArrayList(arrayList3);
            arrayList4.removeAll(arrayList2);
            b = arrayList4;
        }
        return o(PopScene.PROFILE, arrayList2);
    }

    public static ArrayList j() {
        ArrayList arrayList = b;
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((PopData) obj).getCondition() == PopScene.REWARDS_TASK.getCondition()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = b;
        if (arrayList3 != null) {
            ArrayList arrayList4 = new ArrayList(arrayList3);
            arrayList4.removeAll(arrayList2);
            b = arrayList4;
        }
        return o(PopScene.REWARDS_TASK, arrayList2);
    }

    public static ArrayList k() {
        ArrayList arrayList = b;
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((PopData) obj).getCondition() == PopScene.REWARDS_VIP.getCondition()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = b;
        if (arrayList3 != null) {
            ArrayList arrayList4 = new ArrayList(arrayList3);
            arrayList4.removeAll(arrayList2);
            b = arrayList4;
        }
        return o(PopScene.REWARDS_VIP, arrayList2);
    }

    public static String l(int i2) {
        if (i2 == PopScene.DISCOVER.getCondition() || i2 == PopScene.OUT_PLAYER_IN_DISCOVER.getCondition() || i2 == PopScene.MY_LIST.getCondition() || i2 == PopScene.REWARDS_TASK.getCondition() || i2 == PopScene.REWARDS_VIP.getCondition() || i2 == PopScene.PROFILE.getCondition() || i2 == PopScene.STORE.getCondition() || i2 == PopScene.H5_ACTIVITY.getCondition()) {
            return "main_scene";
        }
        if (i2 == PopScene.FOR_YOU.getCondition()) {
            return "main_play_scene";
        }
        return i2 == PopScene.PAYWALL.getCondition() ? "chap_play_scene" : "";
    }

    public static ArrayList m() {
        ArrayList arrayList = b;
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((PopData) obj).getCondition() == PopScene.STORE.getCondition()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = b;
        if (arrayList3 != null) {
            ArrayList arrayList4 = new ArrayList(arrayList3);
            arrayList4.removeAll(arrayList2);
            b = arrayList4;
        }
        return o(PopScene.STORE, arrayList2);
    }

    public static void n(int i2, int i3) {
        c.removeIf(new ob1(1, new vd(i2, 2)));
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, "/api/video/sys/popupCallback", new PopConfigManager$popShowCallback$2(null), new PopConfigManager$popShowCallback$3(i2, i3, null));
    }

    public static ArrayList o(PopScene popScene, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            PopData popData = (PopData) obj;
            int type = popData.getType();
            int type2 = PopType.WEB_CHECK_IN.getType();
            ArrayList arrayList3 = c;
            if (type == type2) {
                if (popScene != PopScene.DISCOVER) {
                    CheckInWebDialog checkInWebDialog = new CheckInWebDialog();
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("dialog_data", popData);
                    checkInWebDialog.setArguments(bundle);
                    arrayList3.add(popData);
                    arrayList2.add(checkInWebDialog);
                }
            } else if (type == PopType.WEB_CHRISTMAS.getType()) {
                if (popScene == PopScene.PAYWALL) {
                    Lazy lazy = s2b.a;
                    try {
                        String strC = s2b.c();
                        if (strC.length() == 0 || !StringsKt.M(strC, SubSlotAdStatusManager.SPLIT_S, false) || StringsKt__StringsKt.split$default(strC, new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null).size() < 3) {
                            EpisodeEntity episodeEntity = e;
                            if ((episodeEntity != null ? episodeEntity.getScreen_mode() : 1) == 1) {
                                ChristmasWebDialog christmasWebDialog = new ChristmasWebDialog();
                                Bundle bundle2 = new Bundle();
                                bundle2.putSerializable("dialog_data", popData);
                                christmasWebDialog.setArguments(bundle2);
                                arrayList3.add(popData);
                                arrayList2.add(christmasWebDialog);
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                } else {
                    ChristmasWebDialog christmasWebDialog2 = new ChristmasWebDialog();
                    Bundle bundle3 = new Bundle();
                    bundle3.putSerializable("dialog_data", popData);
                    christmasWebDialog2.setArguments(bundle3);
                    arrayList3.add(popData);
                    arrayList2.add(christmasWebDialog2);
                }
            } else if (type == PopType.COMEBACK_WEB_CHECK_IN.getType()) {
                CheckInWebDialog checkInWebDialog2 = new CheckInWebDialog();
                Bundle bundle4 = new Bundle();
                bundle4.putSerializable("dialog_data", popData);
                checkInWebDialog2.setArguments(bundle4);
                arrayList3.add(popData);
                arrayList2.add(checkInWebDialog2);
            }
        }
        return arrayList2;
    }
}
