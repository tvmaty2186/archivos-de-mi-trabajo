package io.adjoe.core.net;

import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ChangedPackages;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Build;
import defpackage.l8c;
import defpackage.qub;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class j6 {
    public static final LogTag c = f7.a;
    public Map a;
    public Map b;

    public j6() {
        Map map = Collections.EMPTY_MAP;
        this.a = map;
        this.b = map;
    }

    public static HashMap a(Context context) {
        UsageStatsManager usageStatsManager;
        long j;
        Map map;
        List<String> packageNames;
        Map mapD;
        if (io.adjoe.sdk.internal.o.t(context) && (usageStatsManager = (UsageStatsManager) context.getSystemService("usagestats")) != null) {
            HashMap map2 = new HashMap();
            long jCurrentTimeMillis = System.currentTimeMillis();
            PackageManager packageManager = context.getPackageManager();
            int i2 = 7;
            int i3 = 0;
            boolean z = true;
            while (i3 < 730 && z) {
                int i4 = i3 + i2;
                Map<String, UsageStats> mapQueryAndAggregateUsageStats = usageStatsManager.queryAndAggregateUsageStats(jCurrentTimeMillis - (((long) i4) * 86400000), jCurrentTimeMillis - (((long) i3) * 86400000));
                for (Map.Entry<String, UsageStats> entry : mapQueryAndAggregateUsageStats.entrySet()) {
                    String key = entry.getKey();
                    if (!gf.a(packageManager, key, a())) {
                        if (map2.containsKey(key)) {
                            Long l = (Long) map2.get(key);
                            if (l == null) {
                                l = 0L;
                            }
                            map2.put(key, Long.valueOf(entry.getValue().getTotalTimeInForeground() + l.longValue()));
                        } else {
                            map2.put(key, Long.valueOf(entry.getValue().getTotalTimeInForeground()));
                        }
                    }
                }
                i2 *= 2;
                i3 = i4;
                z = !mapQueryAndAggregateUsageStats.isEmpty();
            }
            j = 0;
            map = map2;
        } else {
            map = Collections.EMPTY_MAP;
            j = 0;
        }
        HashMap map3 = new HashMap();
        for (Map.Entry entry2 : map.entrySet()) {
            h0 h0Var = new h0();
            h0Var.a = (String) entry2.getKey();
            h0Var.c = 2;
            Long l2 = (Long) entry2.getValue();
            h0Var.d = l2 != null ? l2.longValue() : j;
            map3.put((String) entry2.getKey(), h0Var);
        }
        PackageManager packageManager2 = context.getPackageManager();
        for (PackageInfo packageInfo : packageManager2.getInstalledPackages(0)) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            boolean zA = a();
            List list = gf.a;
            if (applicationInfo != null) {
                if ((applicationInfo.flags & 1) == 0) {
                    if (zA) {
                        String str = applicationInfo.packageName;
                        str.getClass();
                        Iterator it = gf.a.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (kotlin.text.d.y(str, (String) it.next(), false)) {
                                }
                            }
                        }
                    }
                }
            }
            h0 h0Var2 = (h0) map3.get(packageInfo.packageName);
            if (h0Var2 == null) {
                h0Var2 = new h0();
            }
            String str2 = packageInfo.packageName;
            h0Var2.a = str2;
            h0Var2.b = packageInfo.firstInstallTime;
            ApplicationInfo applicationInfo2 = packageInfo.applicationInfo;
            List list2 = gf.a;
            if (applicationInfo2 != null && (applicationInfo2.flags & 1) != 0) {
                h0Var2.c |= 4;
            }
            h0Var2.c |= 1;
            map3.put(str2, h0Var2);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                ChangedPackages changedPackages = context.getPackageManager().getChangedPackages(0);
                if (changedPackages == null) {
                    JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("PackageManager#getChangedPackages returned null");
                    logWarn.withTag(c);
                    logWarn.log();
                    packageNames = Collections.EMPTY_LIST;
                } else {
                    packageNames = changedPackages.getPackageNames();
                }
            } catch (Exception e) {
                qub.r(((JoeLogger) e7.a.getValue()).error("Exception Raised While Retrieving Changed Packages"), new LogTag[]{c}, e);
                packageNames = Collections.EMPTY_LIST;
            }
            for (String str3 : packageNames) {
                if (!map3.containsKey(str3) && (!a() || !gf.a(packageManager2, str3, a()))) {
                    h0 h0Var3 = new h0();
                    h0Var3.a = str3;
                    h0Var3.c = 10;
                    h0Var3.d = 1L;
                    map3.put(str3, h0Var3);
                }
            }
            try {
                Cursor cursorQuery = ((sd) fe.b.a(context).a.getValue()).getReadableDatabase().query("AppList", null, "flags = 10", null, null, null, null);
                try {
                    mapD = fe.b(cursorQuery);
                    l8c.b(cursorQuery, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(cursorQuery, th);
                        throw th2;
                    }
                }
            } catch (Exception e2) {
                JoeLogger.Log logWarn2 = ((JoeLogger) e7.a.getValue()).warn("Database operation failed");
                logWarn2.withTag(fe.c);
                logWarn2.withError(e2);
                logWarn2.log();
                mapD = kotlin.collections.b.d();
            }
            for (Map.Entry entry3 : mapD.entrySet()) {
                if (!map3.containsKey(entry3.getKey()) && (!a() || !gf.a(packageManager2, (String) entry3.getKey(), a()))) {
                    map3.put((String) entry3.getKey(), (h0) entry3.getValue());
                }
            }
        }
        return map3;
    }

    public final String b(Context context) {
        if (this.a.isEmpty() && this.b.isEmpty()) {
            return "";
        }
        Map mapD = fe.b.a(context).d();
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (h0 h0Var : this.a.values()) {
            String str = h0Var.a;
            String strA = io.adjoe.sdk.internal.o.a(h0Var.b);
            int i3 = h0Var.c;
            long j = h0Var.d;
            if (!Cif.a(str, strA) && Cif.b(str)) {
                boolean z = mapD.get(str) == null && h0Var.b == 0 && (h0Var.c & 2) != 0 && h0Var.d == 0;
                if (!a() || !z) {
                    if (i2 != 0) {
                        sb.append('|');
                    }
                    sb.append(str);
                    sb.append('^');
                    sb.append(i3);
                    sb.append('^');
                    sb.append(strA);
                    sb.append('^');
                    g7 g7Var = (g7) mapD.get(str);
                    if (g7Var == null) {
                        sb.append('^');
                    } else {
                        String str2 = g7Var.f;
                        if (str2 != null) {
                            sb.append(str2);
                        }
                        sb.append('^');
                        String str3 = g7Var.g;
                        if (str3 != null) {
                            sb.append(str3);
                        }
                    }
                    sb.append('^');
                    sb.append(j / 1000);
                    i2++;
                }
            }
        }
        return sb.toString();
    }

    public final void a(Context context, boolean z) {
        Map mapD;
        h0 h0Var;
        this.a = a(context);
        if (z) {
            return;
        }
        try {
            Cursor cursorQuery = ((sd) fe.b.a(context).a.getValue()).getReadableDatabase().query("AppList", null, null, null, null, null, null);
            try {
                mapD = fe.b(cursorQuery);
                l8c.b(cursorQuery, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(cursorQuery, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Database operation failed");
            logWarn.withTag(fe.c);
            logWarn.withError(e);
            logWarn.log();
            mapD = kotlin.collections.b.d();
        }
        for (Map.Entry entry : new HashMap(this.a).entrySet()) {
            if (mapD.containsKey(entry.getKey()) && (h0Var = (h0) mapD.get(entry.getKey())) != null) {
                int i2 = h0Var.c;
                if ((i2 & 8) != 0 || (((i2 & 2) != 0 && h0Var.d > 0) || (((h0) entry.getValue()).c & 1) != 0)) {
                    mapD.remove(entry.getKey());
                }
            }
        }
        Iterator it = mapD.keySet().iterator();
        while (it.hasNext()) {
            this.a.remove((String) it.next());
        }
        this.b = mapD;
    }

    public static boolean a() {
        return ((u5) z3.U.getValue()).b;
    }
}
