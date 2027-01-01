package com.newleaf.app.android.victor.login.email;

import defpackage.e59;
import defpackage.hya;
import defpackage.ki1;
import defpackage.mr6;
import defpackage.x39;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e extends com.newleaf.app.android.victor.base.mvvm.a {
    public final mr6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2129i;
    public final String j;
    public final String k;
    public final String l;
    public final mr6 m;

    public e(@NotNull e59 e59Var) {
        e59Var.getClass();
        this.g = new mr6();
        this.f2128h = "";
        String str = (String) e59Var.a("userScene");
        this.f2129i = str == null ? "" : str;
        String str2 = (String) e59Var.a("sceneName");
        this.j = str2 == null ? "main_scene" : str2;
        String str3 = (String) e59Var.a("email");
        this.k = str3 == null ? "" : str3;
        String str4 = (String) e59Var.a("pageName");
        this.l = str4 != null ? str4 : "";
        this.m = new mr6();
    }

    public final void j(String str, String str2) {
        str.getClass();
        str2.getClass();
        ki1.C(hya.L(this), null, null, new EmailLoginViewModel$emailLogin$1(this, str, str2, null), 3);
    }

    public final j k(String str) {
        str.getClass();
        return new j(new g(new h(new x39(new EmailLoginViewModel$sendCode$1(str, null)), new EmailLoginViewModel$sendCode$2(this, null)), new EmailLoginViewModel$sendCode$3(this, null)), new EmailLoginViewModel$sendCode$4(this, null));
    }
}
