package com.newleaf.app.android.victor.manager;

import defpackage.jv2;
import defpackage.jx5;
import defpackage.r94;
import java.io.File;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class h {
    public static final Lazy a = kotlin.a.b(new jx5(4));

    public static void a(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new LottieResourceManager$checkAndDownLoadLottieResource$1(str, null));
    }

    public static File b(String str) {
        jv2 jv2Var;
        try {
            if (str.length() <= 0 || (jv2Var = (jv2) a.getValue()) == null) {
                return null;
            }
            return jv2Var.a(new r94(str));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void c(String str) {
        str.getClass();
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, new LottieResourceManager$unZip$1(null), new LottieResourceManager$unZip$2(str, null));
    }
}
