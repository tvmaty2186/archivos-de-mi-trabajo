package com.vungle.ads.internal.network;

import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import com.crazymaple.im.config.CmImConfig;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.model.q1;
import com.vungle.ads.internal.model.u1;
import com.vungle.ads.internal.model.w2;
import defpackage.abc;
import defpackage.ey0;
import defpackage.f94;
import defpackage.fj5;
import defpackage.jd7;
import defpackage.l2c;
import defpackage.mq5;
import defpackage.mu8;
import defpackage.ou8;
import defpackage.ru8;
import defpackage.su8;
import defpackage.tu8;
import defpackage.um4;
import defpackage.vm4;
import defpackage.wq8;
import defpackage.zh4;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e0 {
    public static final fj5 c = mq5.a(b0.a);
    public static final Regex d = new Regex("[^\\t\\x20-\\x7E]");
    public final ey0 a;
    public final com.vungle.ads.internal.network.converters.b b;

    public e0(jd7 jd7Var) {
        jd7Var.getClass();
        this.a = jd7Var;
        this.b = new com.vungle.ads.internal.network.converters.b();
    }

    public static mu8 a(e0 e0Var, String str, String str2, String str3, Map map, int i2) {
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        if ((i2 & 8) != 0) {
            map = null;
        }
        e0Var.getClass();
        mu8 mu8Var = new mu8();
        mu8Var.h(str2);
        mu8Var.a("User-Agent", c0.a(str));
        mu8Var.a("Vungle-Version", "7.1.0");
        mu8Var.a("Content-Type", ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
        if (map != null) {
            ArrayList arrayList = new ArrayList(20);
            for (Map.Entry entry : map.entrySet()) {
                String str4 = (String) entry.getKey();
                try {
                    String strA = c0.a((String) entry.getValue());
                    str4.getClass();
                    strA.getClass();
                    abc.p(str4);
                    abc.s(strA, str4);
                    arrayList.add(str4);
                    arrayList.add(StringsKt.x0(strA).toString());
                } catch (IllegalArgumentException unused) {
                    boolean z = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.a("VungleApiImpl", d0.a);
                }
            }
            mu8Var.c = new zh4((String[]) arrayList.toArray(new String[0])).i();
        }
        if (str3 != null) {
            mu8Var.a("X-Vungle-Placement-Ref-Id", c0.a(str3));
        }
        String strC = f0.c();
        if (strC != null) {
            mu8Var.a("X-VUNGLE-APP-VERSION", c0.a(strC));
        }
        String strB = f0.b();
        if (strB != null) {
            mu8Var.a("X-Vungle-App-Id", c0.a(strB));
        }
        return mu8Var;
    }

    public final m b(String str, String str2, tu8 tu8Var) {
        str.getClass();
        str2.getClass();
        tu8Var.getClass();
        um4 um4Var = new um4();
        um4Var.e(null, str2);
        vm4 vm4VarB = um4Var.b().f().b();
        mu8 mu8Var = new mu8();
        mu8Var.a = vm4VarB;
        mu8Var.a("User-Agent", c0.a(str));
        mu8Var.a("Vungle-Version", "7.1.0");
        mu8Var.a("Content-Type", CommonGatewayClient.HEADER_PROTOBUF);
        String strB = f0.b();
        if (strB != null) {
            mu8Var.a("X-Vungle-App-Id", c0.a(strB));
        }
        String strC = f0.c();
        if (strC != null) {
            mu8Var.a("X-VUNGLE-APP-VERSION", c0.a(strC));
        }
        mu8Var.f(tu8Var, "POST");
        return new m(this.a.a(mu8Var.b()), this.b);
    }

    public final m c(String str, String str2, u1 u1Var) {
        str.getClass();
        str2.getClass();
        u1Var.getClass();
        try {
            fj5 fj5Var = c;
            String strB = fj5Var.b(f94.H(fj5Var.b, wq8.c(u1.class)), u1Var);
            mu8 mu8VarA = a(this, str, str2, null, null, 12);
            tu8.Companion.getClass();
            ru8 ru8VarB = su8.b(strB, null);
            mu8VarA.getClass();
            mu8VarA.f(ru8VarB, "POST");
            return new m(this.a.a(mu8VarA.b()), this.b);
        } catch (Exception unused) {
            return null;
        }
    }

    public final m b(String str, String str2, u1 u1Var) {
        str.getClass();
        str2.getClass();
        u1Var.getClass();
        try {
            fj5 fj5Var = c;
            String strB = fj5Var.b(f94.H(fj5Var.b, wq8.c(u1.class)), u1Var);
            mu8 mu8VarA = a(this, str, str2, null, null, 12);
            tu8.Companion.getClass();
            ru8 ru8VarB = su8.b(strB, null);
            mu8VarA.getClass();
            mu8VarA.f(ru8VarB, "POST");
            return new m(this.a.a(mu8VarA.b()), new com.vungle.ads.internal.network.converters.d(wq8.c(w2.class)));
        } catch (Exception unused) {
            return null;
        }
    }

    public final m a(String str, String str2, u1 u1Var) {
        List listA;
        str.getClass();
        str2.getClass();
        u1Var.getClass();
        try {
            fj5 fj5Var = c;
            String strB = fj5Var.b(f94.H(fj5Var.b, wq8.c(u1.class)), u1Var);
            q1 q1VarC = u1Var.c();
            mu8 mu8VarA = a(this, str, str2, (q1VarC == null || (listA = q1VarC.a()) == null) ? null : (String) CollectionsKt.firstOrNull(listA), null, 8);
            tu8.Companion.getClass();
            ru8 ru8VarB = su8.b(strB, null);
            mu8VarA.getClass();
            mu8VarA.f(ru8VarB, "POST");
            return new m(this.a.a(mu8VarA.b()), new com.vungle.ads.internal.network.converters.d(wq8.c(i0.class)));
        } catch (Exception unused) {
            return null;
        }
    }

    public final m a(String str, String str2, g gVar, Map map, tu8 tu8Var) {
        ou8 ou8VarB;
        str.getClass();
        str2.getClass();
        gVar.getClass();
        mu8 mu8VarA = a(this, str, str2, null, map, 4);
        int iOrdinal = gVar.ordinal();
        if (iOrdinal == 0) {
            mu8VarA.d();
            ou8VarB = mu8VarA.b();
        } else {
            if (iOrdinal != 1) {
                l2c.g();
                return null;
            }
            if (tu8Var == null) {
                tu8Var = su8.d(tu8.Companion, new byte[0], null, 0, 6);
            }
            mu8VarA.getClass();
            mu8VarA.f(tu8Var, "POST");
            ou8VarB = mu8VarA.b();
        }
        return new m(this.a.a(ou8VarB), this.b);
    }

    public final m a(tu8 tu8Var) {
        tu8Var.getClass();
        um4 um4Var = new um4();
        um4Var.e(null, "https://events.ads.vungle.com/rtadebugging");
        mu8 mu8VarA = a(this, CmImConfig.ENV_DEBUG, um4Var.b().f().b().f4393i, null, null, 12);
        mu8VarA.getClass();
        mu8VarA.f(tu8Var, "POST");
        return new m(this.a.a(mu8VarA.b()), this.b);
    }

    public final m a(String str, String str2, tu8 tu8Var) {
        str.getClass();
        str2.getClass();
        tu8Var.getClass();
        um4 um4Var = new um4();
        um4Var.e(null, str2);
        vm4 vm4VarB = um4Var.b().f().b();
        mu8 mu8Var = new mu8();
        mu8Var.a = vm4VarB;
        mu8Var.a("User-Agent", c0.a(str));
        mu8Var.a("Vungle-Version", "7.1.0");
        mu8Var.a("Content-Type", CommonGatewayClient.HEADER_PROTOBUF);
        String strB = f0.b();
        if (strB != null) {
            mu8Var.a("X-Vungle-App-Id", c0.a(strB));
        }
        String strC = f0.c();
        if (strC != null) {
            mu8Var.a("X-VUNGLE-APP-VERSION", c0.a(strC));
        }
        mu8Var.f(tu8Var, "POST");
        return new m(this.a.a(mu8Var.b()), this.b);
    }
}
