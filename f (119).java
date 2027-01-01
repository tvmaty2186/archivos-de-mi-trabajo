package com.newleaf.app.android.victor.dialog;

import android.app.Application;
import android.text.TextUtils;
import defpackage.j72;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f {
    public static void a(Application application, String str, List list, j72 j72Var) {
        application.getClass();
        if (TextUtils.isEmpty(str) || list.isEmpty()) {
            j72Var.onError("图片或 JSON 地址为空");
        } else {
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.a(new NegativeFeedBackTipsManager$prepareResources$2(list, application, str, j72Var, null));
        }
    }
}
