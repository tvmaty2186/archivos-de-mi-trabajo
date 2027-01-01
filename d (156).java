package com.newleaf.app.android.victor.common;

import defpackage.l67;
import defpackage.xt6;
import java.util.ArrayList;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d {
    public static boolean a;
    public static volatile boolean b;
    public static l67 c;
    public static ArrayList d;
    public static long e;
    public static long f;
    public static final Lazy g = kotlin.a.b(new xt6(25));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy f1926h = kotlin.a.b(new xt6(26));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Lazy f1927i = kotlin.a.b(new xt6(27));

    public static void a(Integer num) {
        if (b) {
            return;
        }
        b = true;
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, "api/video/sys/getNotice", new NoticeManage$getNotice$2(null), new NoticeManage$getNotice$3(num, null));
    }
}
