package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.applovin.sdk.AppLovinEventTypes;
import com.appsflyer.AdRevenueScheme;
import com.google.android.datatransport.cct.internal.ClientInfo$ClientType;
import com.google.android.datatransport.cct.internal.ComplianceData$ProductIdOrigin;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo$MobileSubtype;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo$NetworkType;
import com.google.android.datatransport.cct.internal.QosTier;
import com.google.android.datatransport.runtime.backends.BackendResponse$Status;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class lwa {
    public final Context a;
    public final wj6 b;
    public final m29 c;
    public final jw d;
    public final Executor e;
    public final m29 f;
    public final ra1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ra1 f3602h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m29 f3603i;

    public lwa(Context context, wj6 wj6Var, m29 m29Var, jw jwVar, Executor executor, m29 m29Var2, ra1 ra1Var, ra1 ra1Var2, m29 m29Var3) {
        this.a = context;
        this.b = wj6Var;
        this.c = m29Var;
        this.d = jwVar;
        this.e = executor;
        this.f = m29Var2;
        this.g = ra1Var;
        this.f3602h = ra1Var2;
        this.f3603i = m29Var3;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x0388 A[Catch: IOException -> 0x038f, TryCatch #1 {IOException -> 0x038f, blocks: (B:74:0x036d, B:76:0x0388, B:86:0x039e, B:87:0x03a3, B:88:0x03a8), top: B:115:0x036d }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0391  */
    /* JADX WARN: Code duplicated, block: B:88:0x03a8 A[Catch: IOException -> 0x038f, TRY_LEAVE, TryCatch #1 {IOException -> 0x038f, blocks: (B:74:0x036d, B:76:0x0388, B:86:0x039e, B:87:0x03a3, B:88:0x03a8), top: B:115:0x036d }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(y90 y90Var, int i2) {
        int i3;
        byte[] bArr;
        long j;
        Iterable iterable;
        v60 v60VarA;
        n21 n21VarF;
        int i4;
        long j2;
        Iterable iterable2;
        String str;
        g90 g90VarJ;
        final lwa lwaVar = this;
        final y90 y90Var2 = y90Var;
        byte[] bArr2 = y90Var2.b;
        bka bkaVarA = lwaVar.b.a(y90Var2.a);
        v60.e(0L);
        long jMax = 0;
        while (true) {
            final int i5 = 0;
            z3a z3aVar = new z3a(lwaVar) { // from class: kwa
                public final /* synthetic */ lwa b;

                {
                    this.b = lwaVar;
                }

                @Override // defpackage.z3a
                public final Object execute() {
                    Boolean bool;
                    int i6 = i5;
                    y90 y90Var3 = y90Var2;
                    lwa lwaVar2 = this.b;
                    switch (i6) {
                        case 0:
                            m29 m29Var = lwaVar2.c;
                            SQLiteDatabase sQLiteDatabaseD = m29Var.d();
                            sQLiteDatabaseD.beginTransaction();
                            try {
                                Long lH = m29.h(sQLiteDatabaseD, y90Var3);
                                if (lH == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = m29Var.d().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lH.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseD.setTransactionSuccessful();
                                sQLiteDatabaseD.endTransaction();
                                return bool;
                            } catch (Throwable th2) {
                                sQLiteDatabaseD.endTransaction();
                                throw th2;
                            }
                        default:
                            m29 m29Var2 = lwaVar2.c;
                            m29Var2.getClass();
                            return (Iterable) m29Var2.i(new hf6(9, m29Var2, y90Var3));
                    }
                }
            };
            m29 m29Var = lwaVar.f;
            if (!((Boolean) m29Var.n(z3aVar)).booleanValue()) {
                m29Var.n(new cu1(lwaVar, jMax, y90Var2));
                return;
            }
            final int i6 = 1;
            Iterable iterable3 = (Iterable) m29Var.n(new z3a(lwaVar) { // from class: kwa
                public final /* synthetic */ lwa b;

                {
                    this.b = lwaVar;
                }

                @Override // defpackage.z3a
                public final Object execute() {
                    Boolean bool;
                    int i7 = i6;
                    y90 y90Var3 = y90Var2;
                    lwa lwaVar2 = this.b;
                    switch (i7) {
                        case 0:
                            m29 m29Var2 = lwaVar2.c;
                            SQLiteDatabase sQLiteDatabaseD = m29Var2.d();
                            sQLiteDatabaseD.beginTransaction();
                            try {
                                Long lH = m29.h(sQLiteDatabaseD, y90Var3);
                                if (lH == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = m29Var2.d().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lH.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseD.setTransactionSuccessful();
                                sQLiteDatabaseD.endTransaction();
                                return bool;
                            } catch (Throwable th2) {
                                sQLiteDatabaseD.endTransaction();
                                throw th2;
                            }
                        default:
                            m29 m29Var3 = lwaVar2.c;
                            m29Var3.getClass();
                            return (Iterable) m29Var3.i(new hf6(9, m29Var3, y90Var3));
                    }
                }
            });
            if (!iterable3.iterator().hasNext()) {
                return;
            }
            if (bkaVarA == null) {
                r32.g(y90Var2, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                v60VarA = v60.a();
                bArr = bArr2;
                j = jMax;
                i3 = 1;
                iterable = iterable3;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable3.iterator();
                while (it.hasNext()) {
                    arrayList.add(((l90) it.next()).c);
                }
                String str2 = "proto";
                if (bArr2 != null) {
                    m29 m29Var2 = lwaVar.f3603i;
                    Objects.requireNonNull(m29Var2);
                    z91 z91Var = (z91) m29Var.n(new jwa(m29Var2, i5));
                    v80 v80Var = new v80();
                    v80Var.f = new HashMap();
                    v80Var.d = Long.valueOf(lwaVar.g.getTime());
                    v80Var.e = Long.valueOf(lwaVar.f3602h.getTime());
                    v80Var.a = "GDT_CLIENT_METRICS";
                    v80Var.c = new q83(new y83("proto"), z91Var.a());
                    arrayList.add(((o21) bkaVarA).a(v80Var.b()));
                }
                pz pzVarA = u60.a();
                pzVarA.g0(arrayList);
                pzVarA.h0(bArr2);
                u60 u60VarO = pzVarA.O();
                o21 o21Var = (o21) bkaVarA;
                HashMap map = new HashMap();
                for (w80 w80Var : u60VarO.b()) {
                    int i7 = i6;
                    String str3 = w80Var.a;
                    if (map.containsKey(str3)) {
                        ((List) map.get(str3)).add(w80Var);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(w80Var);
                        map.put(str3, arrayList2);
                    }
                    i6 = i7;
                }
                i3 = i6;
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    u60 u60Var = u60VarO;
                    w80 w80Var2 = (w80) ((List) entry.getValue()).get(0);
                    kfa kfaVarA = qy5.a();
                    kfaVarA.y(QosTier.DEFAULT);
                    byte[] bArr3 = bArr2;
                    kfaVarA.z(o21Var.f.getTime());
                    kfaVarA.A(o21Var.e.getTime());
                    j8c j8cVarA = w91.a();
                    j8cVarA.F(ClientInfo$ClientType.ANDROID_FIREBASE);
                    s60 s60VarA = tk.a();
                    s60VarA.o(Integer.valueOf(w80Var2.b("sdk-version")));
                    s60VarA.l(w80Var2.a("model"));
                    s60VarA.h(w80Var2.a("hardware"));
                    s60VarA.f(w80Var2.a("device"));
                    s60VarA.n(w80Var2.a(AppLovinEventTypes.USER_VIEWED_PRODUCT));
                    s60VarA.m(w80Var2.a("os-uild"));
                    s60VarA.j(w80Var2.a("manufacturer"));
                    s60VarA.g(w80Var2.a("fingerprint"));
                    s60VarA.e(w80Var2.a(AdRevenueScheme.COUNTRY));
                    s60VarA.i(w80Var2.a("locale"));
                    s60VarA.k(w80Var2.a("mcc_mnc"));
                    s60VarA.d(w80Var2.a("application_build"));
                    j8cVarA.D(s60VarA.a());
                    kfaVarA.w(j8cVarA.j());
                    try {
                        kfaVarA.B(Integer.parseInt((String) entry.getKey()));
                    } catch (NumberFormatException unused) {
                        kfaVarA.C((String) entry.getKey());
                    }
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it2 = ((List) entry.getValue()).iterator();
                    while (it2.hasNext()) {
                        w80 w80Var3 = (w80) it2.next();
                        q83 q83Var = w80Var3.c;
                        y83 y83Var = q83Var.a;
                        byte[] bArr4 = q83Var.b;
                        Iterator it3 = it2;
                        if (y83Var.equals(new y83(str2))) {
                            g90VarJ = ny5.k(bArr4);
                            j2 = jMax;
                        } else {
                            j2 = jMax;
                            if (y83Var.equals(new y83("json"))) {
                                g90VarJ = ny5.j(new String(bArr4, Charset.forName(C.UTF8_NAME)));
                            } else {
                                iterable2 = iterable3;
                                str = str2;
                                if (Log.isLoggable(r32.w("CctTransportBackend"), 5)) {
                                    new StringBuilder("Received event of unsupported encoding ").append(y83Var);
                                }
                            }
                            it2 = it3;
                            jMax = j2;
                            iterable3 = iterable2;
                            str2 = str;
                        }
                        byte[] bArr5 = w80Var3.j;
                        byte[] bArr6 = w80Var3.f4468i;
                        Integer num = w80Var3.g;
                        iterable2 = iterable3;
                        str = str2;
                        g90VarJ.f(w80Var3.d);
                        g90VarJ.g(w80Var3.e);
                        String str4 = (String) w80Var3.f.get("tz-offset");
                        g90VarJ.j(str4 == null ? 0L : Long.valueOf(str4).longValue());
                        pz pzVarA2 = iz6.a();
                        pzVarA2.k0(NetworkConnectionInfo$NetworkType.forNumber(w80Var3.b("net-type")));
                        pzVarA2.j0(NetworkConnectionInfo$MobileSubtype.forNumber(w80Var3.b("mobile-subtype")));
                        g90VarJ.i(pzVarA2.R());
                        Integer num2 = w80Var3.b;
                        if (num2 != null) {
                            g90VarJ.e(num2);
                        }
                        if (num != null) {
                            pz pzVarA3 = yj1.a();
                            wt9 wt9VarA = zh3.a();
                            oz6 oz6VarA = yh3.a();
                            oz6VarA.J(num);
                            wt9VarA.T(oz6VarA.A());
                            pzVarA3.m0(wt9VarA.M());
                            pzVarA3.n0(ComplianceData$ProductIdOrigin.EVENT_OVERRIDE);
                            g90VarJ.d(pzVarA3.P());
                        }
                        if (bArr6 != null || bArr5 != null) {
                            j8c j8cVarA2 = sg3.a();
                            if (bArr6 != null) {
                                j8cVarA2.E(bArr6);
                            }
                            if (bArr5 != null) {
                                j8cVarA2.H(bArr5);
                            }
                            g90VarJ.h(j8cVarA2.k());
                        }
                        arrayList4.add(g90VarJ.b());
                        it2 = it3;
                        jMax = j2;
                        iterable3 = iterable2;
                        str2 = str;
                    }
                    kfaVarA.x(arrayList4);
                    arrayList3.add(kfaVarA.a());
                    u60VarO = u60Var;
                    bArr2 = bArr3;
                }
                u60 u60Var2 = u60VarO;
                bArr = bArr2;
                j = jMax;
                iterable = iterable3;
                w60 w60Var = new w60(arrayList3);
                URL urlB = o21Var.d;
                String str5 = null;
                if (u60Var2.c() != null) {
                    try {
                        lw0 lw0VarA = lw0.a(u60Var2.c());
                        String str6 = lw0VarA.b;
                        str5 = str6 != null ? str6 : null;
                        String str7 = lw0VarA.a;
                        if (str7 != null) {
                            urlB = o21.b(str7);
                        }
                        try {
                            n21VarF = r34.F(new mna(urlB, w60Var, str5), new zc(o21Var, 19), new zg0(19));
                            i4 = n21VarF.a;
                            if (i4 == 200) {
                                v60VarA = v60.e(n21VarF.b);
                            } else if (i4 < 500 || i4 == 404) {
                                v60VarA = v60.f();
                            } else {
                                v60VarA = i4 == 400 ? v60.d() : v60.a();
                            }
                        } catch (IOException e) {
                            r32.i(e, "CctTransportBackend", "Could not make request to the backend");
                            v60VarA = v60.f();
                        }
                    } catch (IllegalArgumentException unused2) {
                        v60VarA = v60.a();
                    }
                } else {
                    n21VarF = r34.F(new mna(urlB, w60Var, str5), new zc(o21Var, 19), new zg0(19));
                    i4 = n21VarF.a;
                    if (i4 == 200) {
                        v60VarA = v60.e(n21VarF.b);
                    } else if (i4 < 500) {
                        v60VarA = v60.f();
                    } else {
                        v60VarA = v60.f();
                    }
                }
            }
            if (v60VarA.c() == BackendResponse$Status.TRANSIENT_ERROR) {
                m29Var.n(new ad2(this, iterable, y90Var, j));
                this.d.s(y90Var, i2 + 1, i3);
                return;
            }
            lwaVar = this;
            y90Var2 = y90Var;
            jMax = j;
            Iterable iterable4 = iterable;
            m29Var.n(new hf6(14, lwaVar, iterable4));
            if (v60VarA.c() == BackendResponse$Status.OK) {
                jMax = Math.max(jMax, v60VarA.b());
                if (bArr != null) {
                    m29Var.n(new da8(lwaVar, 28));
                }
            } else if (v60VarA.c() == BackendResponse$Status.INVALID_PAYLOAD) {
                HashMap map2 = new HashMap();
                Iterator it4 = iterable4.iterator();
                while (it4.hasNext()) {
                    String str8 = ((l90) it4.next()).c.a;
                    if (map2.containsKey(str8)) {
                        map2.put(str8, Integer.valueOf(((Integer) map2.get(str8)).intValue() + 1));
                    } else {
                        map2.put(str8, 1);
                    }
                }
                m29Var.n(new hf6(15, lwaVar, map2));
            }
            bArr2 = bArr;
        }
    }
}
