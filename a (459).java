package com.newleaf.app.android.victor.report.kissreport;

import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static void a(String str, double d) {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new AppsflyerReportUtils$adImpressionReport$1(d, str, null));
    }

    public static void b() {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new AppsflyerReportUtils$loginReport$1(null));
    }

    public static void c() {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new AppsflyerReportUtils$nextDayLoginReport$1(null));
    }

    public static void d(String str, String str2, double d) {
        try {
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.a(new AppsflyerReportUtils$payCompleteReport$1$1(d, str, str2, null));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
