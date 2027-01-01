package com.newleaf.app.android.victor.player.report;

import com.newleaf.app.android.victor.util.c;
import defpackage.qub;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static void a(String str, String str2, String str3, String str4, int i2, int i3, int i4) {
        str3.getClass();
        str4.getClass();
        Lazy lazy = c.a;
        c.c(null, null, null, new PlayRecommendReportHelp$reportPlayRetainPopup$1(str, str2, str3, str4, i2, i3, i4, null));
    }

    public static void b(String str, String str2, String str3, String str4, int i2, int i3, String str5, String str6, Integer num, String str7, String str8, int i4, int i5) {
        String str9 = (i5 & 128) != 0 ? null : str5;
        String str10 = (i5 & 256) != 0 ? null : str6;
        Integer num2 = (i5 & 512) != 0 ? null : num;
        int i6 = (i5 & 4096) != 0 ? 0 : i4;
        String str11 = (i5 & 8192) != 0 ? "player" : "novel_reader";
        qub.D(str2, str3, str4);
        Lazy lazy = c.a;
        c.c(null, null, null, new PlayRecommendReportHelp$reportRecommendPopup$1(str11, str, str2, str3, str4, i2, 1, i3, str7, str8, i6, str9, str10, num2, null));
    }
}
