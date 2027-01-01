package com.newleaf.app.android.victor.dialog.control;

import androidx.activity.ComponentActivity;
import com.newleaf.app.android.victor.util.c;
import defpackage.enb;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static void a(ComponentActivity componentActivity, String str, String str2, String str3, String str4, Integer num, String str5, Function0 function0, enb enbVar, Function0 function1, int i2) {
        String str6 = (i2 & 8) != 0 ? "" : str3;
        String str7 = (i2 & 16) != 0 ? "" : str4;
        Integer num2 = (i2 & 32) != 0 ? 0 : num;
        Function0 function2 = (i2 & 128) != 0 ? null : function0;
        enb enbVar2 = (i2 & 256) != 0 ? null : enbVar;
        Function0 function3 = (i2 & 512) != 0 ? null : function1;
        componentActivity.getClass();
        if (componentActivity.isFinishing() || componentActivity.isDestroyed()) {
            if (enbVar2 != null) {
                enbVar2.invoke();
            }
        } else {
            Lazy lazy = c.a;
            String str8 = str7;
            c.c(null, "/api/video/user/deviceSubscribedUser", new PurchaseOwnShowControl$showPurchaseOwned$1(componentActivity, str, str2, str6, str7, num2, function3, enbVar2, null), new PurchaseOwnShowControl$showPurchaseOwned$2(str5, componentActivity, str, str2, function2, enbVar2, str6, str8, num2, function3, null));
        }
    }
}
