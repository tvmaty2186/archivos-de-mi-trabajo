package com.newleaf.app.android.victor.manager;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.Build;
import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.bean.CanStatisticsWatchTask;
import com.newleaf.app.android.victor.bean.EarnRewardFloatSwitch;
import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import com.newleaf.app.android.victor.bean.WatchTaskConfig;
import com.newleaf.app.android.victor.bean.WatchTaskRewardsConfig;
import com.newleaf.app.android.victor.bean.WatchVideoTask;
import com.newleaf.app.android.victor.view.floatview.Test3WatchTaskFloatChildView;
import defpackage.ab6;
import defpackage.bt1;
import defpackage.ct1;
import defpackage.dv9;
import defpackage.ehb;
import defpackage.fr5;
import defpackage.g58;
import defpackage.gb6;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import defpackage.m96;
import defpackage.os6;
import defpackage.yz0;
import defpackage.zy5;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class q {
    public static volatile boolean b;
    public static long c;
    public static volatile List d;
    public static volatile long f;
    public static volatile long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static gb6 f2149h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static fr5 f2150i;
    public static final Lazy a = kotlin.a.b(new ehb(13));
    public static String e = "";
    public static final LinkedHashMap j = new LinkedHashMap();

    public static final void a(long j2) {
        List<WatchVideoTask> list = d;
        if (list != null) {
            for (WatchVideoTask watchVideoTask : list) {
                if (watchVideoTask.getCanStatistics()) {
                    WatchTaskConfig watchVideo = watchVideoTask.getWatchVideo();
                    String taskId = watchVideo != null ? watchVideo.getTaskId() : null;
                    zy5 zy5Var = zy5.a;
                    StringBuilder sbN = dv9.n(watchVideoTask.getCondition(), "updateReportFailTaskSeconds(),condition==>", ", taskId==>", taskId, ", millisSeconds==>");
                    sbN.append(j2);
                    zy5Var.f("WatchPlayTaskManager", sbN.toString());
                    if (taskId != null && taskId.length() != 0) {
                        LinkedHashMap linkedHashMap = j;
                        Long l = (Long) linkedHashMap.get(taskId);
                        linkedHashMap.put(taskId, Long.valueOf((l != null ? l.longValue() : 0L) + j2));
                    }
                }
            }
        }
    }

    public static void b() {
        bt1 bt1Var;
        d = null;
        if (f2150i != null) {
            ab6 ab6Var = ct1.a;
            if (ab6Var.B().containsKey(1000)) {
                bt1Var = (bt1) js1.g(1000, ab6Var.B());
            } else {
                bt1Var = new bt1(1000);
                ab6Var.B().put(1000, bt1Var);
            }
            fr5 fr5Var = f2150i;
            fr5Var.getClass();
            bt1Var.d(fr5Var);
            f2150i = null;
        }
    }

    public static boolean c() {
        List<WatchTaskRewardsConfig> list;
        WatchTaskConfig watchTaskConfigD = d();
        if (watchTaskConfigD == null || (list = watchTaskConfigD.getList()) == null) {
            return false;
        }
        for (WatchTaskRewardsConfig watchTaskRewardsConfig : list) {
            if (((long) watchTaskRewardsConfig.getRewardSeconds()) * 1000 > watchTaskConfigD.getStatisticsMillisecond() && (((long) watchTaskRewardsConfig.getRewardSeconds()) * 1000) - watchTaskConfigD.getStatisticsMillisecond() <= 1000) {
                if (System.currentTimeMillis() - c <= 3000) {
                    return false;
                }
                c = System.currentTimeMillis();
                return true;
            }
        }
        return false;
    }

    public static WatchTaskConfig d() {
        WatchVideoTask watchVideoTaskE = e();
        if (watchVideoTaskE != null) {
            return watchVideoTaskE.getWatchVideo();
        }
        return null;
    }

    public static WatchVideoTask e() {
        List list = d;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (((WatchVideoTask) obj2).getPendant() != null) {
                obj = obj2;
                break;
            }
        }
        return (WatchVideoTask) obj;
    }

    public static WatchTaskConfig f() {
        WatchVideoTask watchVideoTask;
        Object next;
        List list = d;
        if (list != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((WatchVideoTask) next).getCondition() != 19);
            watchVideoTask = (WatchVideoTask) next;
        } else {
            watchVideoTask = null;
        }
        if (watchVideoTask != null) {
            return watchVideoTask.getWatchVideo();
        }
        return null;
    }

    public static boolean g() {
        List list = d;
        if (list == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((WatchVideoTask) it.next()).getCanStatistics()) {
                return true;
            }
        }
        return false;
    }

    public static boolean h() {
        WatchTaskConfig watchTaskConfigD = d();
        if ((watchTaskConfigD != null ? watchTaskConfigD.getFinished() : 1) != 1) {
            WatchTaskConfig watchTaskConfigD2 = d();
            long statisticsMillisecond = (watchTaskConfigD2 != null ? watchTaskConfigD2.getStatisticsMillisecond() : 0L) / 1000;
            WatchTaskConfig watchTaskConfigD3 = d();
            if (statisticsMillisecond < (watchTaskConfigD3 != null ? watchTaskConfigD3.getTotalSeconds() : 0)) {
                return false;
            }
        }
        return true;
    }

    public static List i() {
        return d;
    }

    public static boolean j() {
        WatchVideoTask watchVideoTaskE;
        if (e() != null && ((watchVideoTaskE = e()) == null || watchVideoTaskE.getCanStatistics())) {
            WatchTaskConfig watchTaskConfigD = d();
            if ((watchTaskConfigD != null ? watchTaskConfigD.getFinished() : 1) != 1) {
                return false;
            }
        }
        return true;
    }

    public static long k() {
        WatchTaskConfig watchTaskConfigD = d();
        long statisticsMillisecond = (watchTaskConfigD != null ? watchTaskConfigD.getStatisticsMillisecond() : 0L) % 30000;
        long j2 = statisticsMillisecond + (30000 & (((statisticsMillisecond ^ 30000) & ((-statisticsMillisecond) | statisticsMillisecond)) >> 63));
        zy5 zy5Var = zy5.a;
        return j2;
    }

    public static void l() {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, "api/video/sys/getUserCfg", new WatchPlayTaskManager$getWatchTaskConfig$1(null), new WatchPlayTaskManager$getWatchTaskConfig$2(null));
    }

    public static boolean m() {
        List<WatchTaskRewardsConfig> list;
        WatchTaskConfig watchTaskConfigD = d();
        if (watchTaskConfigD == null || (list = watchTaskConfigD.getList()) == null) {
            return false;
        }
        for (WatchTaskRewardsConfig watchTaskRewardsConfig : list) {
            if (watchTaskRewardsConfig.getStatus() == 2 || (watchTaskRewardsConfig.getStatus() == 1 && watchTaskRewardsConfig.getRewardSeconds() <= watchTaskConfigD.getStatisticsMillisecond() / 1000)) {
                return true;
            }
        }
        return false;
    }

    public static void n(List list) {
        List<WatchVideoTask> list2 = d;
        if (list2 != null) {
            for (WatchVideoTask watchVideoTask : list2) {
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        WatchVideoTask watchVideoTask2 = (WatchVideoTask) it.next();
                        if (watchVideoTask.getCondition() == watchVideoTask2.getCondition()) {
                            watchVideoTask.setWatchVideo(watchVideoTask2.getWatchVideo());
                            WatchTaskConfig watchVideo = watchVideoTask.getWatchVideo();
                            if (watchVideo != null) {
                                WatchTaskConfig watchVideo2 = watchVideoTask.getWatchVideo();
                                watchVideo.setStatisticsMillisecond(((long) (watchVideo2 != null ? watchVideo2.getPlaySeconds() : 0)) * 1000);
                            }
                        }
                    }
                }
            }
        }
    }

    public static void o(String str, String str2) {
        long j2 = f - g;
        List<WatchVideoTask> list = d;
        long j3 = 0;
        if (list != null) {
            long jLongValue = 0;
            for (WatchVideoTask watchVideoTask : list) {
                if (watchVideoTask.getCanStatistics()) {
                    WatchTaskConfig watchVideo = watchVideoTask.getWatchVideo();
                    String taskId = watchVideo != null ? watchVideo.getTaskId() : null;
                    zy5.a.f("WatchPlayTaskManager", jl5.f(watchVideoTask.getCondition(), "getReportFailTaskSeconds(), condition==>", ", taskId==>", taskId));
                    if (taskId != null && taskId.length() != 0) {
                        LinkedHashMap linkedHashMap = j;
                        Long l = (Long) linkedHashMap.get(taskId);
                        if (l != null) {
                            linkedHashMap.put(taskId, 0L);
                            if (l.longValue() > jLongValue) {
                                jLongValue = l.longValue();
                            }
                        }
                    }
                }
            }
            j3 = jLongValue;
        }
        long j4 = j2 + j3;
        int iC = m96.c(j4 / 1000.0f);
        zy5 zy5Var = zy5.a;
        long j5 = f;
        long j6 = g;
        StringBuilder sbR = ij6.r(j2, "recordToServer, offsetTime=", ", failSeconds==>");
        yz0.r(sbR, j3, " second=", iC);
        ij6.y(sbR, j5, ", acc==>", ", playtime==>");
        sbR.append(j6);
        zy5Var.f("StatisticsTask", sbR.toString());
        if (iC > 0) {
            g += j2;
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.c(null, "api/video/user/reportPlaybackDuration", new WatchPlayTaskManager$recordToServer$1("StatisticsTask", j4, null), new WatchPlayTaskManager$recordToServer$2(iC, str, str2, "StatisticsTask", j4, null));
        }
    }

    public static boolean p(ValueAnimator valueAnimator) {
        try {
            Field declaredField = ValueAnimator.class.getDeclaredField("mDurationScale");
            declaredField.setAccessible(true);
            declaredField.setFloat(valueAnimator, 1.0f);
            return true;
        } catch (Exception e2) {
            zy5.a.e("WatchPlayTaskManager", "resetAnimatorScale exception==>" + e2);
            try {
                Field declaredField2 = ValueAnimator.class.getDeclaredField("sDurationScale");
                declaredField2.setAccessible(true);
                declaredField2.setFloat(null, 1.0f);
            } catch (Exception e3) {
                zy5.a.e("WatchPlayTaskManager", "again resetAnimatorScale exception==>" + e3);
                if (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled()) {
                    return false;
                }
            }
            return true;
        }
    }

    public static void q(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                WatchVideoTask watchVideoTask = (WatchVideoTask) it.next();
                zy5 zy5Var = zy5.a;
                watchVideoTask.getCondition();
                Objects.toString(watchVideoTask.getPendant());
                EarnRewardFloatSwitch pendant = watchVideoTask.getPendant();
                if (pendant != null) {
                    k kVar = k.k;
                    boolean z = pendant.getHall() == 1;
                    kVar.getClass();
                    com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
                    g58 g58Var = com.newleaf.app.android.victor.util.g.b;
                    if (g58Var == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    g58Var.g("video_float_switch", z);
                    UserSysConfigInfo userSysConfigInfoT = kVar.t();
                    if (userSysConfigInfoT != null) {
                        userSysConfigInfoT.setWatchVideoFloatSwitchHall(z);
                    }
                    boolean z2 = pendant.getForyou() == 1;
                    g58 g58Var2 = com.newleaf.app.android.victor.util.g.b;
                    if (g58Var2 == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    g58Var2.g("video_float_switch_foryou", z2);
                    UserSysConfigInfo userSysConfigInfoT2 = kVar.t();
                    if (userSysConfigInfoT2 != null) {
                        userSysConfigInfoT2.setWatchVideoFloatSwitchForyou(z2);
                    }
                    boolean z3 = pendant.getMylist() == 1;
                    UserSysConfigInfo userSysConfigInfoT3 = kVar.t();
                    if (userSysConfigInfoT3 != null) {
                        userSysConfigInfoT3.setWatchVideoFloatSwitchMylist(z3);
                    }
                    boolean z4 = pendant.getPlay() == 1;
                    UserSysConfigInfo userSysConfigInfoT4 = kVar.t();
                    if (userSysConfigInfoT4 != null) {
                        userSysConfigInfoT4.setWatchVideoFloatSwitchVideoPlayer(z4);
                    }
                }
                WatchTaskConfig watchVideo = watchVideoTask.getWatchVideo();
                if (watchVideo != null) {
                    WatchTaskConfig watchVideo2 = watchVideoTask.getWatchVideo();
                    watchVideo.setStatisticsMillisecond(((long) (watchVideo2 != null ? watchVideo2.getPlaySeconds() : 0)) * 1000);
                }
                List<WatchVideoTask> list2 = d;
                if (list2 != null) {
                    for (WatchVideoTask watchVideoTask2 : list2) {
                        if (watchVideoTask.getCondition() == watchVideoTask2.getCondition()) {
                            zy5 zy5Var2 = zy5.a;
                            watchVideoTask2.getCanStatistics();
                            watchVideoTask2.getCondition();
                            watchVideoTask.setCanStatistics(watchVideoTask2.getCanStatistics());
                        }
                    }
                }
            }
        }
        d = list;
    }

    public static void r() {
        bt1 bt1Var;
        bt1 bt1Var2;
        WatchVideoTask watchVideoTask;
        WatchTaskConfig watchVideo;
        gb6 gb6Var;
        try {
            if (d == null) {
                gb6 gb6Var2 = f2149h;
                if (gb6Var2 != null) {
                    Test3WatchTaskFloatChildView test3WatchTaskFloatChildView = (Test3WatchTaskFloatChildView) gb6Var2.a;
                    test3WatchTaskFloatChildView.setVisible(false);
                    test3WatchTaskFloatChildView.f2415h = true;
                    return;
                }
                return;
            }
            WatchTaskConfig watchTaskConfigD = d();
            if (watchTaskConfigD != null) {
                if (watchTaskConfigD.getFinished() != 1 && !Intrinsics.b(e, watchTaskConfigD.getTaskId()) && (gb6Var = f2149h) != null) {
                    ((Test3WatchTaskFloatChildView) gb6Var.a).p();
                }
                String taskId = watchTaskConfigD.getTaskId();
                if (taskId == null) {
                    taskId = "";
                }
                e = taskId;
            }
            List list = d;
            if (list == null || (watchVideoTask = (WatchVideoTask) CollectionsKt.R(0, list)) == null || (watchVideo = watchVideoTask.getWatchVideo()) == null || watchVideo.getCountDown() > 0) {
                if (f2150i != null) {
                    ab6 ab6Var = ct1.a;
                    if (ab6Var.B().containsKey(1000)) {
                        Object obj = ab6Var.B().get(1000);
                        obj.getClass();
                        bt1Var2 = (bt1) obj;
                    } else {
                        bt1Var2 = new bt1(1000);
                        ab6Var.B().put(1000, bt1Var2);
                    }
                    fr5 fr5Var = f2150i;
                    fr5Var.getClass();
                    bt1Var2.d(fr5Var);
                    f2150i = null;
                }
                f2150i = new fr5(16);
                ab6 ab6Var2 = ct1.a;
                if (ab6Var2.B().containsKey(1000)) {
                    Object obj2 = ab6Var2.B().get(1000);
                    obj2.getClass();
                    bt1Var = (bt1) obj2;
                } else {
                    bt1Var = new bt1(1000);
                    ab6Var2.B().put(1000, bt1Var);
                }
                Activity activityD = os6.a.d();
                activityD.getClass();
                fr5 fr5Var2 = f2150i;
                fr5Var2.getClass();
                bt1Var.b((AppCompatActivity) activityD, 0L, fr5Var2);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void s(List list) {
        list.getClass();
        List<WatchVideoTask> list2 = d;
        if (list2 != null) {
            for (WatchVideoTask watchVideoTask : list2) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    CanStatisticsWatchTask canStatisticsWatchTask = (CanStatisticsWatchTask) it.next();
                    if (watchVideoTask.getCondition() == canStatisticsWatchTask.getCondition()) {
                        watchVideoTask.setCanStatistics(canStatisticsWatchTask.getCheck() == 1);
                    }
                }
            }
        }
        List<WatchVideoTask> list3 = d;
        if (list3 != null) {
            for (WatchVideoTask watchVideoTask2 : list3) {
                int condition = watchVideoTask2.getCondition();
                StringBuilder sb = new StringBuilder("condition==>");
                sb.append(condition);
                sb.append(",");
                boolean canStatistics = watchVideoTask2.getCanStatistics();
                StringBuilder sb2 = new StringBuilder("canStatistics==>");
                sb2.append(canStatistics);
                sb2.append(",");
                WatchTaskConfig watchVideo = watchVideoTask2.getWatchVideo();
                Integer numValueOf = null;
                Integer numValueOf2 = watchVideo != null ? Integer.valueOf(watchVideo.getPlaySeconds()) : null;
                StringBuilder sb3 = new StringBuilder("playSeconds==>");
                sb3.append(numValueOf2);
                sb3.append(",");
                WatchTaskConfig watchVideo2 = watchVideoTask2.getWatchVideo();
                Integer numValueOf3 = watchVideo2 != null ? Integer.valueOf(watchVideo2.getTotalSeconds()) : null;
                StringBuilder sb4 = new StringBuilder("totalSeconds==>");
                sb4.append(numValueOf3);
                sb4.append(",");
                WatchTaskConfig watchVideo3 = watchVideoTask2.getWatchVideo();
                Long lValueOf = watchVideo3 != null ? Long.valueOf(watchVideo3.getStatisticsMillisecond()) : null;
                StringBuilder sb5 = new StringBuilder("statisticsMillisecond==>");
                sb5.append(lValueOf);
                sb5.append(",");
                WatchTaskConfig watchVideo4 = watchVideoTask2.getWatchVideo();
                if (watchVideo4 != null) {
                    numValueOf = Integer.valueOf(watchVideo4.getFinished());
                }
                StringBuilder sb6 = new StringBuilder("finished==>");
                sb6.append(numValueOf);
                sb6.append("\n");
                zy5 zy5Var = zy5.a;
            }
        }
    }

    public static void t() {
        List<WatchVideoTask> list = d;
        if (list != null) {
            for (WatchVideoTask watchVideoTask : list) {
                if (watchVideoTask.getCondition() == 19 || watchVideoTask.getCondition() == 42 || watchVideoTask.getCondition() == 43) {
                    watchVideoTask.setCanStatistics(true);
                } else {
                    watchVideoTask.setCanStatistics(false);
                }
            }
        }
    }
}
