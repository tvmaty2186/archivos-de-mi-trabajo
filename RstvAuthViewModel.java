package com.newleaf.app.android.victor.login.rstvauth;

import com.facebook.login.CustomTabLoginMethodHandler;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.manager.l;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.hya;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.mr6;
import defpackage.oz;
import defpackage.u19;
import defpackage.v19;
import defpackage.xxa;
import defpackage.yt9;
import defpackage.yz0;
import java.net.URI;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class RstvAuthViewModel extends com.newleaf.app.android.victor.base.mvvm.a {
    public u19 j;
    public String k;
    public boolean l;
    public v19 m;
    public RstvPanelProfile n;
    public yt9 o;
    public String p;
    public boolean r;
    public boolean s;
    public boolean t;
    public final mr6 g = new mr6(new c(Phase.LOADING, null, false, null, false, 62));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2136h = new mr6();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f2137i = new b();
    public int q = 2;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/newleaf/app/android/victor/login/rstvauth/RstvAuthViewModel$Phase;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING", "READY", "SENDING", "ERROR", "PROFILE_ERROR", "RETURNING", "INVALID", "FINISHED", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Phase {
        LOADING,
        READY,
        SENDING,
        ERROR,
        PROFILE_ERROR,
        RETURNING,
        INVALID,
        FINISHED;

        private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    public final c j(Phase phase) {
        v19 v19Var = this.m;
        return v19Var == null ? new c(phase, null, false, null, false, 62) : new c(phase, Long.valueOf(v19Var.a), v19Var.c, this.n, false, 40);
    }

    public final void k() {
        v19 v19Var;
        u19 u19Var;
        mr6 mr6Var = this.g;
        c cVar = (c) mr6Var.getValue();
        if ((cVar != null ? cVar.a : null) != Phase.READY || (v19Var = this.m) == null || (u19Var = this.j) == null) {
            return;
        }
        if (!u19Var.c) {
            u19Var = null;
        }
        if (u19Var == null) {
            return;
        }
        mr6Var.setValue(j(Phase.SENDING));
        this.o = ki1.C(hya.L(this), null, null, new RstvAuthViewModel$authorize$1(this, v19Var, u19Var, null), 3);
    }

    public final void l() {
        q(null, "cancel", null);
        r(1, null);
        yt9 yt9Var = this.o;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.p = null;
        this.q = 2;
        u19 u19Var = this.j;
        mr6 mr6Var = this.g;
        if (u19Var == null) {
            mr6Var.setValue(new c(Phase.FINISHED, null, false, null, false, 62));
            return;
        }
        this.p = null;
        this.q = 1;
        mr6Var.setValue(j(Phase.RETURNING));
    }

    public final void m() {
        this.p = null;
        this.q = 2;
        this.k = null;
        this.j = null;
        this.m = null;
        this.g.setValue(new c(Phase.FINISHED, null, false, null, false, 62));
    }

    public final void n(boolean z) {
        v19 v19Var = this.m;
        this.n = null;
        this.m = null;
        this.g.setValue(new c(Phase.LOADING, null, false, null, z, 30));
        this.o = ki1.C(hya.L(this), null, null, new RstvAuthViewModel$loadAccount$1(this, z, v19Var, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:90:0x018d  */
    public final void o(String str) {
        u19 u19Var;
        String str2;
        String str3;
        String host;
        if (this.l && Intrinsics.b(this.k, str)) {
            return;
        }
        this.l = true;
        this.k = str;
        yt9 yt9Var = this.o;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.p = null;
        this.q = 2;
        this.s = false;
        this.t = false;
        this.f2136h.setValue(null);
        this.m = null;
        this.n = null;
        this.r = false;
        if (str == null || str.length() > 4096) {
            u19Var = null;
            break;
        }
        try {
            URI uri = new URI(str);
            if (!Intrinsics.b(uri.getScheme(), "cmsvictor") || !Intrinsics.b(uri.getHost(), CustomTabLoginMethodHandler.OAUTH_DIALOG) || !Intrinsics.b(uri.getRawPath(), "/rstv/authorize") || uri.getRawUserInfo() != null || uri.getPort() != -1 || uri.getRawFragment() != null) {
                u19Var = null;
                break;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String rawQuery = uri.getRawQuery();
            if (rawQuery != null) {
                Iterator it = StringsKt.d0(rawQuery, new char[]{'&'}, 6).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        String str4 = (String) linkedHashMap.get(Keys.WebAuth.QUERY_REDIRECT_URI);
                        if (str4 != null && str4.equals("rsllctvauth://rs-auth/callback") && (str2 = (String) linkedHashMap.get("state")) != null && !StringsKt.V(str2) && str2.length() <= 512) {
                            int i2 = 0;
                            while (true) {
                                if (i2 >= str2.length()) {
                                    String str5 = (String) linkedHashMap.get(Keys.WebAuth.QUERY_CODE_CHALLENGE);
                                    if (str5 == null) {
                                        str5 = "";
                                    }
                                    String str6 = str5;
                                    boolean z = Intrinsics.b(linkedHashMap.get("code_challenge_method"), "S256") && new Regex("[A-Za-z0-9_-]{43}").matches(str6);
                                    String str7 = (String) linkedHashMap.get("app_icon_url");
                                    if (str7 == null || StringsKt.V(str7) || str7.length() > 2048) {
                                        str3 = null;
                                    } else {
                                        try {
                                            URI uri2 = new URI(str7);
                                            if (kotlin.text.d.q(uri2.getScheme(), "https", true) && (host = uri2.getHost()) != null && !StringsKt.V(host) && uri2.getRawUserInfo() == null && uri2.getRawFragment() == null) {
                                                str3 = str7;
                                            } else {
                                                str3 = null;
                                            }
                                        } catch (Exception unused) {
                                        }
                                    }
                                    u19Var = new u19(str2, str6, str4, str3, z);
                                    break;
                                }
                                if (!Character.isISOControl(str2.charAt(i2))) {
                                    i2++;
                                }
                            }
                        }
                    } else {
                        List listD0 = StringsKt.d0((String) it.next(), new char[]{'='}, 2);
                        if (listD0.size() == 2) {
                            String strDecode = URLDecoder.decode((String) listD0.get(0), C.UTF8_NAME);
                            String strDecode2 = URLDecoder.decode((String) listD0.get(1), C.UTF8_NAME);
                            strDecode.getClass();
                            strDecode2.getClass();
                            if (linkedHashMap.put(strDecode, strDecode2) != null) {
                            }
                        }
                    }
                    u19Var = null;
                    break;
                }
            }
            u19Var = null;
            break;
        } catch (Exception unused2) {
        }
        this.j = u19Var;
        mr6 mr6Var = this.g;
        if (u19Var == null) {
            mr6Var.setValue(new c(Phase.INVALID, null, false, null, false, 54));
        } else {
            if (u19Var.c) {
                n(false);
                return;
            }
            this.p = null;
            this.q = 2;
            mr6Var.setValue(j(Phase.RETURNING));
        }
    }

    public final void p() {
        c cVar;
        if (this.m == null) {
            Set setQ = oz.Q(new Phase[]{Phase.LOADING, Phase.ERROR});
            mr6 mr6Var = this.g;
            c cVar2 = (c) mr6Var.getValue();
            if (CollectionsKt.H(setQ, cVar2 != null ? cVar2.a : null)) {
                yt9 yt9Var = this.o;
                if ((yt9Var == null || !yt9Var.isActive() || (cVar = (c) mr6Var.getValue()) == null || !cVar.f) && !this.r) {
                    this.f2137i.getClass();
                    if (b.b()) {
                        yt9 yt9Var2 = this.o;
                        if (yt9Var2 != null) {
                            yt9Var2.h(null);
                        }
                        n(false);
                    }
                }
            }
        }
    }

    public final void q(Integer num, String str, String str2) {
        UserInfo userInfoB;
        UserInfoDetail user_info;
        Account account;
        l lVar = xxa.a;
        int sub_type = -1;
        if (!this.r && lVar.f2145h && lVar.z() > 0 && !StringsKt.V(lVar.v()) && !lVar.o0() && (userInfoB = lVar.B()) != null && (user_info = userInfoB.getUser_info()) != null && (account = user_info.getAccount()) != null) {
            sub_type = account.getSub_type();
        }
        LinkedHashMap linkedHashMapO = jl5.o("_action", str);
        if (str2 == null) {
            str2 = "";
        }
        yz0.t(linkedHashMapO, BidResponsed.KEY_TOKEN, str2, sub_type, "sub_type");
        if (str.equals("get_result") && num != null) {
            linkedHashMapO.put("result", num);
        }
        lt8.a.I("m_custom_event", "signin_rstv_popup_click", linkedHashMapO);
    }

    public final void r(int i2, String str) {
        int i3;
        if (this.t) {
            return;
        }
        if (i2 == 0) {
            i3 = 1;
        } else if (i2 != 1) {
            i3 = 3;
            if (i2 != 3) {
                return;
            }
        } else {
            i3 = 2;
        }
        this.t = true;
        q(Integer.valueOf(i3), "get_result", str);
    }
}
