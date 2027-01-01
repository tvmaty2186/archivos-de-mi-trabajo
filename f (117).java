package com.newleaf.app.android.victor.login.email.v2;

import defpackage.e59;
import defpackage.mr6;
import defpackage.x39;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f extends com.newleaf.app.android.victor.base.mvvm.a {
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f2130h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2131i;
    public final String j;
    public final String k;
    public final String l;
    public final mr6 m;
    public boolean n;

    public f(@NotNull e59 e59Var) {
        e59Var.getClass();
        String str = (String) e59Var.a("email");
        this.g = str == null ? "" : str;
        String str2 = (String) e59Var.a("emailCode");
        this.f2130h = str2 == null ? "" : str2;
        String str3 = (String) e59Var.a("fromPage");
        this.f2131i = str3 == null ? "" : str3;
        String str4 = (String) e59Var.a("scene");
        this.j = str4 == null ? "" : str4;
        String str5 = (String) e59Var.a("userScene");
        this.k = str5 == null ? "" : str5;
        String str6 = (String) e59Var.a("pageName");
        this.l = str6 != null ? str6 : "";
        this.m = new mr6();
    }

    public final j j(String str) {
        str.getClass();
        return new j(new g(new h(new x39(new EmailPasswordSettingViewModel$emailLogin$1(this, str, null)), new EmailPasswordSettingViewModel$emailLogin$2(this, null)), new EmailPasswordSettingViewModel$emailLogin$3(this, null)), new EmailPasswordSettingViewModel$emailLogin$4(this, null));
    }
}
