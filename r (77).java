package com.vungle.ads.internal.network;

import com.vungle.ads.TpatError;
import com.vungle.ads.internal.model.d3;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.PathProvider;
import defpackage.ad;
import defpackage.ej5;
import defpackage.f94;
import defpackage.fj5;
import defpackage.oc2;
import defpackage.px8;
import defpackage.wq8;
import defpackage.y02;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class r {
    public final VungleApiClient a;
    public final Executor b;
    public final com.vungle.ads.internal.signals.j c;
    public final FilePreferences d;
    public final Object e;

    public r(VungleApiClient vungleApiClient, com.vungle.ads.internal.executor.j jVar, com.vungle.ads.internal.executor.j jVar2, PathProvider pathProvider, com.vungle.ads.internal.signals.j jVar3) {
        vungleApiClient.getClass();
        jVar.getClass();
        jVar2.getClass();
        pathProvider.getClass();
        this.a = vungleApiClient;
        this.b = jVar2;
        this.c = jVar3;
        this.d = FilePreferences.d.a(jVar, pathProvider, "vngFailedTpats");
        this.e = new Object();
    }

    public static final void a(r rVar, q qVar, String str, boolean z) {
        boolean zBooleanValue;
        String str2;
        d3 d3VarA;
        rVar.getClass();
        qVar.getClass();
        str.getClass();
        rVar.getClass();
        Boolean bool = qVar.e;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            String str3 = qVar.f2533i;
            zBooleanValue = Intrinsics.b(str3, "checkpoint.0") || Intrinsics.b(str3, "clickUrl") || Intrinsics.b(str3, "impression") || Intrinsics.b(str3, "load_ad");
        }
        int i2 = 0;
        while (true) {
            str2 = str;
            d3VarA = rVar.a.a(str2, qVar.b(), qVar.a(), qVar.d(), qVar.c());
            if (!zBooleanValue || d3VarA == null || !d3VarA.b() || (i2 = i2 + 1) >= qVar.e()) {
                break;
            } else {
                str = str2;
            }
        }
        if (d3VarA != null) {
            Sdk.SDKError.Reason reason = i2 >= qVar.e() ? Sdk.SDKError.Reason.TPAT_RETRY_FAILED : Sdk.SDKError.Reason.TPAT_ERROR;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("tpat key: ");
            sbA.append(qVar.f2533i);
            sbA.append(", error: ");
            sbA.append(d3VarA.a);
            sbA.append(", errorIsTerminal: ");
            sbA.append(d3VarA.b);
            sbA.append(" url: ");
            sbA.append(str2);
            String string = sbA.toString();
            boolean z2 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.b("TpatSender", string);
            new TpatError(reason, string).setLogEntry$vungle_ads_release(qVar.j).logErrorNoReturnValue$vungle_ads_release();
        }
        if (qVar.f()) {
            if (d3VarA == null || !d3VarA.a()) {
                if (d3VarA != null || z) {
                    synchronized (rVar.e) {
                        try {
                            Map mapA = rVar.a();
                            d dVar = (d) mapA.get(qVar.i());
                            int iA = dVar != null ? dVar.a() : 0;
                            if (d3VarA == null && iA > 0) {
                                mapA.remove(qVar.i());
                                rVar.a(mapA);
                            } else if (d3VarA != null && iA >= qVar.g()) {
                                mapA.remove(qVar.i());
                                rVar.a(mapA);
                                Sdk.SDKError.Reason reason2 = Sdk.SDKError.Reason.TPAT_RETRY_FAILED;
                                String str4 = "tpat key: " + qVar.f2533i + ", error: " + d3VarA.a + ", errorIsTerminal: " + d3VarA.b + " url: " + str2;
                                boolean z3 = com.vungle.ads.internal.util.u.a;
                                com.vungle.ads.internal.util.t.b("TpatSender", str4);
                                new TpatError(reason2, str4).setLogEntry$vungle_ads_release(qVar.j).logErrorNoReturnValue$vungle_ads_release();
                            } else if (d3VarA != null) {
                                d dVar2 = (d) mapA.get(qVar.i());
                                mapA.put(qVar.i(), dVar2 != null ? d.a(dVar2, iA + 1) : new d(qVar.d(), qVar.b(), qVar.a(), 1, qVar.g(), qVar.h()));
                                rVar.a(mapA);
                            }
                            Unit unit = Unit.a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }
    }

    public final void b() {
        for (Map.Entry entry : a().entrySet()) {
            String str = (String) entry.getKey();
            d dVar = (d) entry.getValue();
            p pVar = new p(str);
            pVar.g = true;
            pVar.e = Boolean.FALSE;
            pVar.c = dVar.b;
            pVar.d = dVar.c;
            pVar.f2530h = dVar.e;
            p pVarA = pVar.a(dVar.a);
            pVarA.f2531i = dVar.f;
            a(pVarA.a(), true);
        }
    }

    public final void a(q qVar, boolean z) {
        qVar.getClass();
        String strI = qVar.i();
        strI.getClass();
        com.vungle.ads.internal.signals.j jVar = this.c;
        String strD = jVar != null ? jVar.d() : null;
        if (strD == null) {
            strD = "";
        }
        if (strD.length() > 0) {
            String strQuote = Pattern.quote("{{{session_id}}}");
            strQuote.getClass();
            strI = new Regex(strQuote).replace(strI, strD);
        }
        this.b.execute(new ad(this, qVar, strI, z));
    }

    public final Map a() {
        Object objH;
        String string = this.d.getString("FAILED_TPATS");
        if (string != null) {
            try {
                px8 px8Var = Result.Companion;
                ej5 ej5Var = fj5.d;
                oc2 oc2Var = ej5Var.b;
                KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
                objH = Result.m806constructorimpl((Map) ej5Var.a(string, f94.H(oc2Var, wq8.b(wq8.f(companion.invariant(wq8.c(String.class)), companion.invariant(wq8.c(d.class)))))));
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
            if (thM809exceptionOrNullimpl != null) {
                boolean z = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.b("TpatSender", "Failed to decode stored tpats: " + thM809exceptionOrNullimpl);
            }
            if (Result.m809exceptionOrNullimpl(objH) != null) {
                objH = new LinkedHashMap();
            }
            Map map = (Map) objH;
            if (map != null) {
                return map;
            }
        }
        return new LinkedHashMap();
    }

    public final void a(Map map) {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            FilePreferences filePreferences = this.d;
            ej5 ej5Var = fj5.d;
            oc2 oc2Var = ej5Var.b;
            KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
            filePreferences.a("FAILED_TPATS", ej5Var.b(f94.H(oc2Var, wq8.b(wq8.f(companion.invariant(wq8.c(String.class)), companion.invariant(wq8.c(d.class))))), map)).b();
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m809exceptionOrNullimpl(objH) != null) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.b("TpatSender", "Failed to encode the about to storing tpats: " + map);
        }
    }
}
