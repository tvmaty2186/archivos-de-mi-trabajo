package com.facebook;

import android.graphics.BlendMode;
import android.view.View;
import android.view.autofill.AutofillManager;
import com.facebook.internal.FeatureManager$Feature;
import com.facebook.internal.g1;
import defpackage.cc3;
import defpackage.fa0;
import defpackage.fc0;
import defpackage.fq8;
import defpackage.h36;
import defpackage.hb9;
import defpackage.ho0;
import defpackage.kd4;
import defpackage.ktb;
import defpackage.nd3;
import defpackage.nw9;
import defpackage.ox8;
import defpackage.qi7;
import defpackage.st1;
import defpackage.sv;
import defpackage.tv;
import defpackage.ud7;
import defpackage.wl6;
import defpackage.wy4;
import defpackage.xa4;
import defpackage.xj6;
import defpackage.yg4;
import java.util.HashSet;
import java.util.Set;
import kotlin.Lazy;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g0 implements com.facebook.internal.r, ud7 {
    public final /* synthetic */ int a;

    public /* synthetic */ g0(int i2) {
        this.a = i2;
    }

    public static /* bridge */ /* synthetic */ BlendMode a(Object obj) {
        return (BlendMode) obj;
    }

    public static /* bridge */ /* synthetic */ AutofillManager b(Object obj) {
        return (AutofillManager) obj;
    }

    public static /* bridge */ /* synthetic */ Class d() {
        return AutofillManager.class;
    }

    public static /* synthetic */ void e() {
        throw new IllegalStateException();
    }

    public static /* synthetic */ void f(String str) {
        throw new FacebookException(str);
    }

    public static /* synthetic */ void g(String str, Object obj, Object obj2) {
        throw new IllegalStateException(str + obj + obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.internal.r
    public void c(boolean z) {
        HashSet hashSet;
        HashSet hashSetF;
        Object[] objArr = 0;
        switch (this.a) {
            case 2:
                j0 j0Var = j0.a;
                if (z && y0.c()) {
                    com.facebook.internal.w.a(new kd4(15), FeatureManager$Feature.CrashReport);
                    com.facebook.internal.w.a(new kd4(16), FeatureManager$Feature.ErrorReport);
                    com.facebook.internal.w.a(new kd4(17), FeatureManager$Feature.AnrReport);
                    break;
                }
                break;
            case 3:
                j0 j0Var2 = j0.a;
                if (z && !st1.a.contains(com.facebook.appevents.m.class)) {
                    try {
                        com.facebook.internal.c0.e.add(new com.facebook.appevents.l());
                        com.facebook.internal.c0.d();
                    } catch (Throwable th) {
                        st1.a(com.facebook.appevents.m.class, th);
                        return;
                    }
                    break;
                }
                break;
            case 4:
                if (!z) {
                    j0 j0Var3 = j0.a;
                } else {
                    j0.m = true;
                }
                break;
            case 5:
                if (!z) {
                    j0 j0Var4 = j0.a;
                } else {
                    j0.n = true;
                }
                break;
            case 6:
                if (!z) {
                    j0 j0Var5 = j0.a;
                } else {
                    j0.o = true;
                }
                break;
            case 7:
                if (z) {
                    xj6 xj6Var = xj6.b;
                    try {
                        if (!st1.a.contains(xj6.class)) {
                            try {
                                j0.d().execute(new defpackage.s(20));
                            } catch (Exception unused) {
                                j0 j0Var6 = j0.a;
                            }
                            break;
                        }
                    } catch (Throwable th2) {
                        st1.a(xj6.class, th2);
                        return;
                    }
                }
                break;
            case 8:
                if (z) {
                    fc0 fc0Var = fc0.a;
                    Set set = st1.a;
                    if (!set.contains(fc0.class)) {
                        try {
                            if (!fc0.b) {
                                fc0 fc0Var2 = fc0.a;
                                if (!set.contains(fc0Var2)) {
                                    try {
                                        com.facebook.internal.a0 a0VarK = com.facebook.internal.c0.k(j0.b(), false);
                                        if (a0VarK != null) {
                                            JSONArray jSONArray = a0VarK.v;
                                            HashSet hashSet2 = null;
                                            if (!set.contains(fc0Var2)) {
                                                try {
                                                    try {
                                                        hashSet = g1.f(jSONArray);
                                                        if (hashSet == null) {
                                                            hashSet = new HashSet();
                                                        }
                                                    } catch (Exception unused2) {
                                                        hashSet = new HashSet();
                                                    }
                                                    hashSet2 = hashSet;
                                                } catch (Throwable th3) {
                                                    st1.a(fc0Var2, th3);
                                                }
                                            }
                                            fc0.c = hashSet2;
                                            break;
                                        }
                                    } catch (Throwable th4) {
                                        st1.a(fc0Var2, th4);
                                    }
                                }
                                fc0.b = !fc0.c.isEmpty();
                            }
                        } catch (Throwable th5) {
                            st1.a(fc0.class, th5);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 9:
                if (z) {
                    com.facebook.appevents.iap.i iVar = com.facebook.appevents.iap.i.a;
                    if (!st1.a.contains(com.facebook.appevents.iap.i.class)) {
                        try {
                            if (fa0.g()) {
                                com.facebook.appevents.iap.i.e.set(true);
                                com.facebook.appevents.iap.i.d();
                            } else {
                                com.facebook.appevents.iap.g.g();
                            }
                        } catch (Throwable th6) {
                            st1.a(com.facebook.appevents.iap.i.class, th6);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 10:
                if (z) {
                    nw9 nw9Var = nw9.a;
                    Set set2 = st1.a;
                    if (!set2.contains(nw9.class)) {
                        try {
                            if (!nw9.b) {
                                nw9 nw9Var2 = nw9.a;
                                if (!set2.contains(nw9Var2)) {
                                    try {
                                        com.facebook.internal.a0 a0VarK2 = com.facebook.internal.c0.k(j0.b(), false);
                                        if (a0VarK2 != null) {
                                            nw9Var2.a(a0VarK2.u);
                                            break;
                                        }
                                    } catch (Throwable th7) {
                                        st1.a(nw9Var2, th7);
                                    }
                                }
                                nw9.b = (nw9.c.isEmpty() && nw9.d.isEmpty()) ? false : true;
                            }
                        } catch (Throwable th8) {
                            st1.a(nw9.class, th8);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 11:
                if (z) {
                    com.facebook.appevents.integrity.a aVar = com.facebook.appevents.integrity.a.a;
                    if (!st1.a.contains(com.facebook.appevents.integrity.a.class)) {
                        try {
                            com.facebook.appevents.integrity.a.b = true;
                            com.facebook.appevents.integrity.a.a.a();
                        } catch (Throwable th9) {
                            st1.a(com.facebook.appevents.integrity.a.class, th9);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 12:
                if (z) {
                    Set set3 = st1.a;
                    if (!set3.contains(h36.class)) {
                        try {
                            h36 h36Var = h36.b;
                            if (!set3.contains(h36Var)) {
                                try {
                                    com.facebook.internal.a0 a0VarK3 = com.facebook.internal.c0.k(j0.b(), false);
                                    if (a0VarK3 != null) {
                                        h36.d = a0VarK3.q;
                                        break;
                                    }
                                } catch (Throwable th10) {
                                    st1.a(h36Var, th10);
                                }
                            }
                            if (h36.d != null) {
                                h36.c = true;
                            }
                        } catch (Throwable th11) {
                            st1.a(h36.class, th11);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 13:
                if (z) {
                    ho0 ho0Var = ho0.a;
                    Set set4 = st1.a;
                    if (!set4.contains(ho0.class)) {
                        try {
                            ho0 ho0Var2 = ho0.a;
                            if (!set4.contains(ho0Var2)) {
                                try {
                                    com.facebook.internal.a0 a0VarK4 = com.facebook.internal.c0.k(j0.b(), false);
                                    if (a0VarK4 != null && (hashSetF = g1.f(a0VarK4.r)) != null) {
                                        ho0.c = hashSetF;
                                    }
                                } catch (Throwable th12) {
                                    st1.a(ho0Var2, th12);
                                }
                            }
                            HashSet hashSet3 = ho0.c;
                            if (hashSet3 != null && !hashSet3.isEmpty()) {
                                ho0.b = true;
                            }
                        } catch (Throwable th13) {
                            st1.a(ho0.class, th13);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 14:
                if (z) {
                    fq8 fq8Var = fq8.a;
                    if (!st1.a.contains(fq8.class)) {
                        try {
                            fq8.a.a();
                            if (!fq8.c.isEmpty()) {
                                fq8.b = true;
                            }
                        } catch (Throwable th14) {
                            st1.a(fq8.class, th14);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 15:
                if (z) {
                    hb9 hb9Var = hb9.a;
                    if (!st1.a.contains(hb9.class)) {
                        try {
                            hb9.a.a();
                            if (hb9.c.isEmpty() && hb9.d.isEmpty()) {
                                hb9.b = false;
                            } else {
                                hb9.b = true;
                            }
                        } catch (Throwable th15) {
                            st1.a(hb9.class, th15);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 16:
                if (z) {
                    boolean z2 = tv.a;
                    try {
                        q0 q0Var = new q0(null, j0.b().concat("/cloudbridge_settings"), null, HttpMethod.GET, new sv(objArr == true ? 1 : 0));
                        g gVar = com.facebook.internal.t0.d;
                        g.p(LoggingBehavior.APP_EVENTS, "tv", " \n\nCreating Graph Request: \n=============\n%s\n\n ", q0Var);
                        q0Var.d();
                    } catch (JSONException e) {
                        g gVar2 = com.facebook.internal.t0.d;
                        g.p(LoggingBehavior.APP_EVENTS, "tv", " \n\nGraph Request Exception: \n=============\n%s\n\n ", nd3.b(e));
                        return;
                    }
                }
                break;
            case 17:
                if (z) {
                    com.facebook.appevents.gps.ara.a aVar2 = com.facebook.appevents.gps.ara.a.a;
                    if (!st1.a.contains(com.facebook.appevents.gps.ara.a.class)) {
                        try {
                            com.facebook.appevents.gps.ara.a.c = true;
                            com.facebook.appevents.gps.ara.a.d = new xa4(j0.a());
                            com.facebook.appevents.gps.ara.a.e = "https://www." + j0.r + "/privacy_sandbox/mobile/register/trigger";
                        } catch (Throwable th16) {
                            st1.a(com.facebook.appevents.gps.ara.a.class, th16);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 18:
                if (z) {
                    qi7.a();
                }
                break;
            case 19:
                if (z) {
                    Lazy lazy = com.facebook.appevents.gps.topics.a.a;
                    if (!st1.a.contains(com.facebook.appevents.gps.topics.a.class)) {
                        try {
                            com.facebook.appevents.gps.topics.a.b.set(true);
                        } catch (Throwable th17) {
                            st1.a(com.facebook.appevents.gps.topics.a.class, th17);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 20:
                if (z) {
                    ox8 ox8Var = ox8.a;
                    if (!st1.a.contains(ox8.class)) {
                        try {
                            ox8.b = true;
                            ox8.a.b();
                        } catch (Throwable th18) {
                            st1.a(ox8.class, th18);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 21:
                if (z) {
                    wl6 wl6Var = wl6.a;
                    if (!st1.a.contains(wl6.class)) {
                        try {
                            try {
                                j0.d().execute(new defpackage.s(21));
                            } catch (Exception unused3) {
                                return;
                            }
                        } catch (Throwable th19) {
                            st1.a(wl6.class, th19);
                            return;
                        }
                        break;
                    }
                }
                break;
            default:
                if (z) {
                    cc3 cc3Var = cc3.a;
                    if (!st1.a.contains(cc3.class)) {
                        try {
                            cc3.b = true;
                            cc3.a.a();
                        } catch (Throwable th20) {
                            st1.a(cc3.class, th20);
                        }
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        yg4 yg4Var = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.n.o;
        view.getClass();
        wy4 wy4VarF = ktbVar.a.f(128);
        wy4VarF.getClass();
        view.setPadding(wy4VarF.a, wy4VarF.b, wy4VarF.c, wy4VarF.d);
        return ktbVar;
    }
}
