package com.newleaf.app.android.victor.hall.discover.dialog;

import android.content.Context;
import androidx.fragment.app.w;
import defpackage.qr5;
import defpackage.xw5;
import defpackage.y4;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b {
    public static void a(Context context, w wVar, qr5 qr5Var, String str, String str2, int i2, String str3, String str4, String str5, Function0 function0, int i3) {
        String str6 = (i3 & 128) != 0 ? "" : str4;
        String str7 = (i3 & 256) != 0 ? "main_scene" : str5;
        Function0 function1 = (i3 & 512) != 0 ? null : function0;
        context.getClass();
        wVar.getClass();
        qr5Var.getClass();
        str2.getClass();
        xw5 xw5Var = new xw5(context);
        xw5Var.show();
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        xw5Var.setOnDismissListener(new y4(com.newleaf.app.android.victor.util.c.c(null, "api/video/book/getBookDetail", new BookDetailDialog$Companion$show$job$1(xw5Var, context, null), new BookDetailDialog$Companion$show$job$2(str2, qr5Var, context, xw5Var, function1, wVar, str, i2, str3, str6, str7, null)), 3));
    }
}
