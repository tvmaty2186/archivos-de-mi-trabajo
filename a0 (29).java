package com.facebook.login;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 {
    public static LoginClient.Result a(LoginClient.Request request, String str) {
        return new LoginClient.Result(request, LoginClient.Result.Code.CANCEL, null, str, null);
    }

    public static LoginClient.Result b(LoginClient.Request request, String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            arrayList.add(str);
        }
        if (str2 != null) {
            arrayList.add(str2);
        }
        return new LoginClient.Result(request, LoginClient.Result.Code.ERROR, null, TextUtils.join(": ", arrayList), str3);
    }

    public static /* synthetic */ LoginClient.Result c(a0 a0Var, LoginClient.Request request, String str, String str2) {
        a0Var.getClass();
        return b(request, str, str2, null);
    }
}
