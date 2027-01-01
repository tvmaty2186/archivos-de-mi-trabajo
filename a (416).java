package com.newleaf.app.android.victor.deeplink;

import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final b a;
    public String b;

    public a(b bVar) {
        bVar.getClass();
        this.a = bVar;
        this.b = "";
    }

    public static void a(a aVar, String str, int i2, String str2, String str3, long j, int i3, int i4) {
        if ((i4 & 4) != 0) {
            str2 = "";
        }
        if ((i4 & 8) != 0) {
            str3 = "";
        }
        if ((i4 & 16) != 0) {
            j = -1;
        }
        if ((i4 & 32) != 0) {
            i3 = -1;
        }
        aVar.getClass();
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new CustomDeepLinkHandler$webToAppLinkReport$1(str, i2, str2, str3, j, i3, null));
    }

    public static void b(a aVar, String str) {
        Integer num = 2;
        String str2 = aVar.b;
        aVar.getClass();
        int iIntValue = num.intValue();
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new CustomDeepLinkHandler$webToAppLinkReport$1(str, iIntValue, str2, "", -1L, -1, null));
    }
}
