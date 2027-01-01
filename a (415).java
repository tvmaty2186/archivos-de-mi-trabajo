package com.newleaf.app.android.victor.lottery;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.b;
import com.newleaf.app.android.victor.bean.LotteryChapterProgress;
import com.newleaf.app.android.victor.bean.LotteryPopupConfig;
import com.newleaf.app.android.victor.bean.LotteryPopupFrequency;
import com.newleaf.app.android.victor.bean.LotteryTriggerBook;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.dialog.web.LotteryWebDialog;
import com.newleaf.app.android.victor.player.bean.CatalogBean;
import com.newleaf.app.android.victor.util.c;
import defpackage.cd1;
import defpackage.cy7;
import defpackage.e16;
import defpackage.h36;
import defpackage.h63;
import defpackage.jg8;
import defpackage.ki1;
import defpackage.l25;
import defpackage.m81;
import defpackage.xxa;
import defpackage.yt9;
import defpackage.z76;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static final a a = new a();
    public static volatile boolean b;
    public static volatile boolean c;
    public static volatile boolean d;
    public static volatile boolean e;
    public static volatile LotteryPopupConfig f;
    public static volatile String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile long f2138h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile boolean f2139i;
    public static yt9 j;
    public static LotteryWebDialog k;

    public static Integer a(CopyOnWriteArrayList copyOnWriteArrayList, Integer num) {
        int i2;
        if (num != null) {
            if (num.intValue() <= 0) {
                num = null;
            }
            if (num != null) {
                int iIntValue = num.intValue();
                if (copyOnWriteArrayList != null) {
                    if (copyOnWriteArrayList.isEmpty()) {
                        i2 = 0;
                    } else {
                        Iterator it = copyOnWriteArrayList.iterator();
                        i2 = 0;
                        while (it.hasNext()) {
                            if (((CatalogBean) it.next()).is_lock() == 1 && (i2 = i2 + 1) < 0) {
                                cd1.m();
                                throw null;
                            }
                        }
                    }
                    return Integer.valueOf(jg8.d((int) ((((long) i2) * 100) / ((long) iIntValue)), 0, 100));
                }
            }
        }
        return null;
    }

    public static boolean b(LotteryPopupConfig lotteryPopupConfig, String str, Integer num) {
        List<Integer> book_sources;
        lotteryPopupConfig.getClass();
        List<LotteryTriggerBook> trigger_books = lotteryPopupConfig.getTrigger_books();
        if (trigger_books == null) {
            return false;
        }
        List<LotteryTriggerBook> list = trigger_books;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (LotteryTriggerBook lotteryTriggerBook : list) {
            Integer select_type = lotteryTriggerBook.getSelect_type();
            if (select_type != null && select_type.intValue() == 1) {
                if (num != null && (book_sources = lotteryTriggerBook.getBook_sources()) != null && book_sources.contains(num)) {
                    return true;
                }
            } else if (select_type != null && select_type.intValue() == 2) {
                List<String> book_ids = lotteryTriggerBook.getBook_ids();
                if (book_ids != null && book_ids.contains(str)) {
                    return true;
                }
            } else if (select_type != null && select_type.intValue() == 3) {
                return true;
            }
        }
        return false;
    }

    public static boolean c(LotteryPopupConfig lotteryPopupConfig, Integer num) {
        LotteryChapterProgress chapter_progress;
        LotteryPopupFrequency frequency = lotteryPopupConfig.getFrequency();
        if (frequency == null || (chapter_progress = frequency.getChapter_progress()) == null || num == null) {
            return false;
        }
        int iIntValue = num.intValue();
        Integer percent = chapter_progress.getPercent();
        if (percent == null) {
            return false;
        }
        int iIntValue2 = percent.intValue();
        Integer op = chapter_progress.getOp();
        if (op != null && op.intValue() == 1) {
            if (iIntValue <= iIntValue2) {
                return false;
            }
        } else if (op != null && op.intValue() == 2) {
            if (iIntValue >= iIntValue2) {
                return false;
            }
        } else if (op == null || op.intValue() != 3 || iIntValue != iIntValue2) {
            return false;
        }
        return true;
    }

    public static void f(AppCompatActivity appCompatActivity, String str, String str2, String str3, int i2, String str4, String str5, Integer num, Integer num2, Function0 function0, Function1 function1) {
        int popupBundleSwitch;
        str4.getClass();
        Integer num3 = com.newleaf.app.android.victor.marketing.a.d;
        if (num3 == null || !Intrinsics.b(com.newleaf.app.android.victor.marketing.a.c, xxa.a.A())) {
            UserInfo userInfoB = xxa.a.B();
            popupBundleSwitch = userInfoB != null ? userInfoB.getPopupBundleSwitch() : 0;
        } else {
            popupBundleSwitch = num3.intValue();
        }
        if (popupBundleSwitch == 1) {
            function1.invoke(Boolean.FALSE);
        } else {
            h(appCompatActivity, 2, str, str2, str3, i2, str4, str5, num, num2, function0, function1);
        }
    }

    public static void g(AppCompatActivity appCompatActivity, LotteryPopupConfig lotteryPopupConfig, int i2, cy7 cy7Var, l25 l25Var, z76 z76Var, h63 h63Var) {
        lotteryPopupConfig.getClass();
        e16 e16Var = e16.a;
        e16.i();
        if (e16.f != null) {
            z76Var.invoke();
            return;
        }
        String config_id = lotteryPopupConfig.getConfig_id();
        if (config_id == null) {
            config_id = "";
        }
        yt9 yt9VarC = ki1.C(b.a(appCompatActivity), null, CoroutineStart.LAZY, new LotteryPopupManager$showBundlePopup$showJob$1(appCompatActivity, lotteryPopupConfig, i2, cy7Var, l25Var, z76Var, h63Var, config_id, null), 1);
        j = yt9VarC;
        yt9VarC.r(new m81(yt9VarC, 3));
        yt9VarC.start();
    }

    public static void h(AppCompatActivity appCompatActivity, int i2, String str, String str2, String str3, int i3, String str4, String str5, Integer num, Integer num2, Function0 function0, Function1 function1) {
        List<Integer> trigger_timings;
        String activity_url;
        LotteryPopupConfig lotteryPopupConfig = Intrinsics.b(g, xxa.a.A()) ? f : null;
        if (lotteryPopupConfig == null || (trigger_timings = lotteryPopupConfig.getTrigger_timings()) == null || !trigger_timings.contains(Integer.valueOf(i2))) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        String config_id = lotteryPopupConfig.getConfig_id();
        if (config_id == null) {
            config_id = "";
        }
        String str6 = config_id;
        if (str6.length() == 0 || (activity_url = lotteryPopupConfig.getActivity_url()) == null || activity_url.length() == 0) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        if (!b(lotteryPopupConfig, str, num)) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        if (c(lotteryPopupConfig, num2)) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        if (!h36.g.g(str6, lotteryPopupConfig.getFrequency())) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        yt9 yt9VarC = ki1.C(b.a(appCompatActivity), null, CoroutineStart.LAZY, new LotteryPopupManager$showPlayerPopup$showJob$1(appCompatActivity, lotteryPopupConfig, i2, str, str2, str3, i3, str4, str5, function1, str6, function0, null), 1);
        j = yt9VarC;
        yt9VarC.r(new m81(yt9VarC, 2));
        yt9VarC.start();
    }

    public final synchronized void d(boolean z) {
        if (!c && !b) {
            b = true;
            long j2 = f2138h;
            String strA = xxa.a.A();
            Lazy lazy = c.a;
            c.c(null, "api/video/lottery-incentive/popup-config", new LotteryPopupManager$requestPopupConfig$3(j2, strA, z, null), new LotteryPopupManager$requestPopupConfig$4(j2, strA, z, null));
        }
    }

    public final void e() {
        boolean z;
        synchronized (this) {
            f2138h++;
            z = !f2139i;
            f = null;
            g = null;
            b = false;
            c = false;
            d = false;
            e = false;
            Unit unit = Unit.a;
        }
        d(z);
    }
}
