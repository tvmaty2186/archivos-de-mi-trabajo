package com.newleaf.app.android.victor.login;

import android.accounts.Account;
import android.content.Intent;
import android.net.Uri;
import com.facebook.AccessToken;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.g;
import defpackage.e06;
import defpackage.gx;
import defpackage.ji1;
import defpackage.jx5;
import defpackage.lt8;
import defpackage.mr6;
import defpackage.ofa;
import defpackage.os6;
import defpackage.r32;
import defpackage.xxa;
import defpackage.yt9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a extends com.newleaf.app.android.victor.base.mvvm.a {
    public final String g = "LoginViewModel";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2126h = new mr6();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2127i = new mr6();
    public String j = "";
    public String k = "";
    public String l = "main_scene";
    public final String m = AppConstants.TIKTOK_SECRET;
    public final String n = AppConstants.TIKTOK_KEY;
    public final String o = AppConstants.TIKTOK_REDIRECT_URI;
    public final Lazy p = kotlin.a.b(new jx5(2));
    public final Lazy q = kotlin.a.b(new jx5(3));
    public final ObservableArrayList r = new ObservableArrayList();
    public boolean s;
    public yt9 t;
    public yt9 u;
    public boolean v;

    public static HashMap j(int i2, String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        map.put("uname", str);
        map.put("sid", String.valueOf(i2));
        if (str2 == null) {
            str2 = "";
        }
        map.put(Scopes.OPEN_ID, str2);
        map.put("dev_model", gx.h());
        if (str3 == null) {
            str3 = "";
        }
        map.put("pic", str3);
        if (str4 == null) {
            str4 = "";
        }
        map.put("email", str4);
        map.put("network_operator", r32.u());
        map.put("login_mode", "2");
        map.put("time_zone", ji1.q());
        return map;
    }

    public static void l(String str, String str2) {
        c.r(lt8.a, str, str2, "binding", null, null, 120);
    }

    public static String n(int i2) {
        if (i2 == 2) {
            g gVar = g.a;
            if (g.N()) {
                String string = os6.a.d().getString(R.string.continue_with_facebook);
                string.getClass();
                return string;
            }
            String string2 = os6.a.d().getString(R.string.sign_in_with_facebook);
            string2.getClass();
            return string2;
        }
        if (i2 == 3) {
            g gVar2 = g.a;
            if (g.O()) {
                String string3 = os6.a.d().getString(R.string.continue_with_google);
                string3.getClass();
                return string3;
            }
            String string4 = os6.a.d().getString(R.string.sign_in_with_google);
            string4.getClass();
            return string4;
        }
        if (i2 == 4) {
            g gVar3 = g.a;
            if (g.M()) {
                String string5 = os6.a.d().getString(R.string.continue_with_email);
                string5.getClass();
                return string5;
            }
            String string6 = os6.a.d().getString(R.string.sign_in_with_mailbox);
            string6.getClass();
            return string6;
        }
        if (i2 != 5) {
            if (i2 != 7) {
                return "";
            }
            g gVar4 = g.a;
            String strO = g.P() ? ji1.o(R.string.continue_with_phone) : ji1.o(R.string.sign_in_with_phone);
            strO.getClass();
            return strO;
        }
        g gVar5 = g.a;
        if (g.Q()) {
            String string7 = os6.a.d().getString(R.string.continue_with_tiktok);
            string7.getClass();
            return string7;
        }
        String string8 = os6.a.d().getString(R.string.sign_in_with_tiktok);
        string8.getClass();
        return string8;
    }

    public static int o(int i2) {
        if (i2 == 2) {
            return R.drawable.icon_facebook_white;
        }
        if (i2 == 3) {
            return R.drawable.icon_google;
        }
        if (i2 == 4) {
            return R.drawable.icon_mailbox;
        }
        if (i2 == 5) {
            return R.drawable.icon_tiktok_new;
        }
        if (i2 != 7) {
            return R.drawable.icon_facebook_white;
        }
        g gVar = g.a;
        return g.P() ? R.drawable.icon_black_phone : R.drawable.icon_white_phone;
    }

    public static void r(a aVar, String str) {
        String strO = ji1.o(R.string.login_fail);
        aVar.f2126h.postValue(UIStatus.STATE_HIDE_LOADING);
        if (strO != null) {
            aVar.f2127i.postValue(strO);
        }
        c.r(lt8.a, "-1", str, "binding", null, null, 120);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.a, defpackage.xab
    public final void d() {
        try {
            yt9 yt9Var = this.t;
            if (yt9Var != null) {
                yt9Var.h(null);
            }
            yt9 yt9Var2 = this.u;
            if (yt9Var2 != null) {
                yt9Var2.h(null);
            }
            this.t = null;
            this.u = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void k(HashMap map) {
        UserInfo userInfoB = xxa.a.B();
        int i2 = 0;
        if (!(userInfoB != null ? userInfoB.getThirdLoginPopupSwitch() : false) || !this.v) {
            q(map);
        } else {
            this.f2126h.postValue(UIStatus.STATE_SHOW_LOADING);
            h("api/video/user/thirdLoginPopup", new e06(this, i2), new LoginViewModel$checkNeedLogin$2(map, this, null));
        }
    }

    public final void m(AccessToken accessToken) {
        this.f2126h.setValue(UIStatus.STATE_SHOW_LOADING);
        yt9 yt9Var = this.t;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.t = h(null, new e06(this, 2), new LoginViewModel$facebookAccount$2(this, accessToken, null));
    }

    public final void p(Intent intent) {
        if (intent != null) {
            try {
                Task taskU = ofa.u(intent);
                if (!taskU.isSuccessful()) {
                    Exception exception = taskU.getException();
                    r(this, "old google api login fail : " + (exception != null ? exception.getMessage() : null));
                    return;
                }
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) taskU.getResult(ApiException.class);
                if (googleSignInAccount == null) {
                    r(this, "old google api login fail : account is null");
                    return;
                }
                String displayName = googleSignInAccount.getDisplayName();
                String id = googleSignInAccount.getId();
                Uri photoUrl = googleSignInAccount.getPhotoUrl();
                k(j(3, displayName, id, photoUrl != null ? photoUrl.toString() : null, googleSignInAccount.getEmail()));
            } catch (Exception e) {
                e.printStackTrace();
                r(this, "old google api login fail : " + e.getMessage());
            }
        }
    }

    public final void q(HashMap map) {
        map.getClass();
        this.f2126h.postValue(UIStatus.STATE_SHOW_LOADING);
        yt9 yt9Var = this.u;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.u = h("api/video/user/userLogin", new e06(this, 1), new LoginViewModel$login$2(map, this, null));
    }

    public final void s(LoginNewActivity loginNewActivity) {
        try {
            this.f2126h.setValue(UIStatus.STATE_SHOW_LOADING);
            GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.DEFAULT_SIGN_IN;
            new HashSet();
            new HashMap();
            Preconditions.checkNotNull(googleSignInOptions);
            HashSet hashSet = new HashSet(googleSignInOptions.zah);
            boolean z = googleSignInOptions.zak;
            boolean z2 = googleSignInOptions.zal;
            boolean z3 = googleSignInOptions.zaj;
            String str = googleSignInOptions.zam;
            Account account = googleSignInOptions.zai;
            String str2 = googleSignInOptions.zan;
            Map mapZam = GoogleSignInOptions.zam(googleSignInOptions.zao);
            String str3 = googleSignInOptions.zap;
            hashSet.add(GoogleSignInOptions.zab);
            if (hashSet.contains(GoogleSignInOptions.zae)) {
                Scope scope = GoogleSignInOptions.zad;
                if (hashSet.contains(scope)) {
                    hashSet.remove(scope);
                }
            }
            if (z3 && (account == null || !hashSet.isEmpty())) {
                hashSet.add(GoogleSignInOptions.zac);
            }
            loginNewActivity.startActivityForResult(ofa.n(loginNewActivity, new GoogleSignInOptions(new ArrayList(hashSet), account, z3, z, z2, str, str2, mapZam, str3)).a(), 1);
            lt8.a.d("start", "gp", this.l, "singin", this.k);
        } catch (Exception e) {
            e.printStackTrace();
            r(this, "old google api login fail : " + e.getMessage());
        }
    }
}
