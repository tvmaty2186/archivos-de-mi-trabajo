package com.vungle.ads.internal.model;

import com.vungle.ads.AdConfig;
import com.vungle.ads.TpatError;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.c81;
import defpackage.dd1;
import defpackage.gd1;
import defpackage.ih4;
import defpackage.j18;
import defpackage.kl1;
import defpackage.ly;
import defpackage.px8;
import defpackage.rj5;
import defpackage.uy9;
import defpackage.v06;
import defpackage.wq8;
import defpackage.y02;
import defpackage.zg0;
import defpackage.zq1;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i0 {

    @NotNull
    public static final p Companion = new p();
    public final List a;
    public final w2 b;
    public Long c;
    public ConcurrentHashMap d;
    public Map e;
    public boolean f;
    public AdConfig g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.vungle.ads.internal.util.s f2524h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2525i;
    public final LinkedHashMap j;

    public /* synthetic */ i0(int i2, List list, w2 w2Var, Long l, ConcurrentHashMap concurrentHashMap, Map map, boolean z, String str) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = w2Var;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = l;
        }
        if ((i2 & 8) == 0) {
            this.d = new ConcurrentHashMap();
        } else {
            this.d = concurrentHashMap;
        }
        if ((i2 & 16) == 0) {
            this.e = new HashMap();
        } else {
            this.e = map;
        }
        if ((i2 & 32) == 0) {
            this.f = false;
        } else {
            this.f = z;
        }
        this.g = null;
        this.f2524h = null;
        if ((i2 & 64) == 0) {
            this.f2525i = null;
        } else {
            this.f2525i = str;
        }
        this.j = new LinkedHashMap();
    }

    public final boolean A() {
        return Intrinsics.b(G(), "native");
    }

    public final boolean B() {
        Boolean bool;
        i iVarK = k();
        return ((iVarK == null || (bool = iVarK.C) == null) ? false : bool.booleanValue()) && !A();
    }

    public final boolean C() {
        z zVar;
        c0 c0Var;
        Boolean bool;
        i iVarK = k();
        if (iVarK == null || (zVar = iVarK.s) == null || (c0Var = zVar.a) == null || (bool = c0Var.a) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final String D() {
        s sVarI = i();
        if (sVarI != null) {
            return sVarI.a;
        }
        return null;
    }

    public final void E() {
        this.c = Long.valueOf(System.currentTimeMillis());
    }

    public final void F() {
        this.f = true;
    }

    public final String G() {
        i iVarK = k();
        if (iVarK != null) {
            return iVarK.t;
        }
        return null;
    }

    public final boolean H() {
        i iVarK = k();
        return (iVarK != null ? Intrinsics.b(iVarK.l(), Boolean.TRUE) : false) && !A();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    public final ArrayList a(File file) {
        Pair pair;
        v vVarJ;
        Map mapA;
        Pair pair2;
        i iVarK;
        String strM;
        Object objH;
        File parentFile;
        file.getClass();
        ArrayList arrayList = new ArrayList();
        if (A() || (iVarK = k()) == null || (strM = iVarK.m()) == null) {
            pair = null;
        } else {
            String str = com.vungle.ads.internal.util.n.a(strM) ? strM : null;
            if (str == null) {
                pair = null;
            } else {
                try {
                    px8 px8Var = Result.Companion;
                    String path = new URI(str).getPath();
                    path.getClass();
                    List listD0 = StringsKt.d0(StringsKt.y0(path, '/'), new char[]{'/'}, 6);
                    objH = Result.m806constructorimpl(listD0.size() >= 2 ? CollectionsKt.U(CollectionsKt.m0(listD0), "_", null, null, null, 62) : "index.html");
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                if (Result.m812isFailureimpl(objH)) {
                    objH = null;
                }
                String str2 = (String) objH;
                if (str2 == null || (parentFile = file.getParentFile()) == null) {
                    pair = null;
                } else {
                    pair = new Pair(str, new File(parentFile, str2));
                }
            }
        }
        if (pair != null) {
            String str3 = (String) pair.component1();
            File file2 = (File) pair.component2();
            this.f2525i = file2.getAbsolutePath();
            if (!file2.exists()) {
                boolean z = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("AdPayload", "No cacheable index file found, creating new one: " + file2);
                String absolutePath = file2.getAbsolutePath();
                absolutePath.getClass();
                arrayList.add(new b(str3, absolutePath));
            }
        }
        i iVarK2 = k();
        if (iVarK2 != null && (vVarJ = iVarK2.j()) != null && (mapA = vVarJ.a()) != null) {
            for (Map.Entry entry : mapA.entrySet()) {
                String str4 = (String) entry.getKey();
                o oVar = (o) entry.getValue();
                String strC = oVar.c();
                if (strC != null && com.vungle.ads.internal.util.n.a(strC)) {
                    String absolutePath2 = new File(file, com.vungle.ads.internal.util.n.a(strC, oVar.b())).getAbsolutePath();
                    Integer numA = oVar.a();
                    if (A() || !b()) {
                        pair2 = new Pair(Boolean.TRUE, null);
                    } else if (B()) {
                        pair2 = new Pair(Boolean.TRUE, Integer.valueOf(Math.max(0, numA != null ? numA.intValue() : 0)));
                    } else {
                        pair2 = new Pair(Boolean.FALSE, null);
                    }
                    boolean zBooleanValue = ((Boolean) pair2.component1()).booleanValue();
                    Integer num = (Integer) pair2.component2();
                    absolutePath2.getClass();
                    b bVar = new b(str4, strC, absolutePath2, zBooleanValue, num);
                    String strB = oVar.b();
                    if (strB != null) {
                        bVar.a(strB);
                    }
                    arrayList.add(bVar);
                    if (zBooleanValue && num != null) {
                        this.j.put(strC, bVar);
                    }
                }
            }
        }
        if (arrayList.size() > 1) {
            gd1.r(arrayList, new h0());
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final List b(String str, String str2, String str3) {
        Map mapK;
        Map mapK2;
        str.getClass();
        i iVarK = k();
        if (iVarK != null && (mapK2 = iVarK.k()) != null && !mapK2.containsKey(str)) {
            new TpatError(Sdk.SDKError.Reason.INVALID_TPAT_KEY, com.iab.omid.library.vungle.d.a("Arbitrary tpat key: ", str)).setLogEntry$vungle_ads_release(this.f2524h).logErrorNoReturnValue$vungle_ads_release();
            return null;
        }
        i iVarK2 = k();
        List list = (iVarK2 == null || (mapK = iVarK2.k()) == null) ? null : (List) mapK.get(str);
        if (list == null || list.isEmpty()) {
            new TpatError(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR, com.iab.omid.library.vungle.d.a("Empty tpat key: ", str)).setLogEntry$vungle_ads_release(this.f2524h).logErrorNoReturnValue$vungle_ads_release();
            return null;
        }
        switch (str) {
            case "checkpoint.0":
                ArrayList arrayList = new ArrayList(dd1.o(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(a(a(a((String) it.next(), "{{{remote_play}}}", String.valueOf(!this.f)), "{{{carrier}}}", str2), "{{{vol}}}", str3));
                }
                return arrayList;
            case "video.length":
                ArrayList arrayList2 = new ArrayList(dd1.o(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(a((String) it2.next(), "{{{vlen}}}", str2));
                }
                return arrayList2;
            case "ad.loadDuration":
                ArrayList arrayList3 = new ArrayList(dd1.o(list, 10));
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(a((String) it3.next(), "{{{time_dl}}}", str2));
                }
                return arrayList3;
            case "ad.close":
                ArrayList arrayList4 = new ArrayList(dd1.o(list, 10));
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(a(a((String) it4.next(), "{{{dur}}}", str2), "{{{vol}}}", str3));
                }
                return arrayList4;
            case "deeplink.click":
                ArrayList arrayList5 = new ArrayList(dd1.o(list, 10));
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    arrayList5.add(a((String) it5.next(), "{{{is_success}}}", str2));
                }
                return arrayList5;
            default:
                if (str.equals("checkpoint.0")) {
                    ArrayList arrayList6 = new ArrayList(dd1.o(list, 10));
                    Iterator it6 = list.iterator();
                    while (it6.hasNext()) {
                        arrayList6.add(a(a(a((String) it6.next(), "{{{remote_play}}}", String.valueOf(!this.f)), "{{{carrier}}}", str2), "{{{vol}}}", str3));
                    }
                    return arrayList6;
                }
                return list;
        }
    }

    public final i c() {
        return k();
    }

    public final int d() {
        f fVar;
        Integer num;
        i iVarK = k();
        if (iVarK == null || (fVar = iVarK.z) == null || (num = fVar.a) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final String e() {
        i iVarK = k();
        if (iVarK != null) {
            return iVarK.w;
        }
        return null;
    }

    public final w2 f() {
        return this.b;
    }

    public final kotlinx.serialization.json.c g() {
        LinkedHashMap linkedHashMapS = s();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMapS.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            kotlinx.serialization.json.d dVarC = rj5.c(str2);
            dVarC.getClass();
        }
        return new kotlinx.serialization.json.c(linkedHashMap);
    }

    public final String h() {
        i iVarK = k();
        if (iVarK != null) {
            return iVarK.a;
        }
        return null;
    }

    public final s i() {
        List list = this.a;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (s) list.get(0);
    }

    public final AdConfig j() {
        return this.g;
    }

    public final i k() {
        s sVarI = i();
        if (sVarI != null) {
            return sVarI.b;
        }
        return null;
    }

    public final String l() {
        i iVarK = k();
        if (iVarK != null) {
            return iVarK.c;
        }
        return null;
    }

    public final l m() {
        s sVarI = i();
        if (sVarI != null) {
            return sVarI.c;
        }
        return null;
    }

    public final String n() {
        String str;
        i iVarK = k();
        return (iVarK == null || (str = iVarK.v) == null) ? "unknown" : str;
    }

    public final String o() {
        v vVar;
        Map map;
        i iVarK = k();
        if (iVarK == null || (vVar = iVarK.u) == null || (map = vVar.a) == null) {
            return null;
        }
        return (String) map.get("OBSERVED_EXPERIMENTS");
    }

    public final String p() {
        return this.f2525i;
    }

    public final com.vungle.ads.internal.util.s q() {
        return this.f2524h;
    }

    public final List r() {
        l lVar;
        s sVarI = i();
        if (sVarI == null || (lVar = sVarI.c) == null) {
            return null;
        }
        return lVar.c;
    }

    public final LinkedHashMap s() {
        v vVar;
        Map map;
        v vVar2;
        Map map2;
        i iVarK = k();
        if ((iVarK != null ? iVarK.u : null) == null) {
            zg0.p("Advertisement does not have MRAID Arguments!");
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        i iVarK2 = k();
        if (iVarK2 != null && (vVar2 = iVarK2.u) != null && (map2 = vVar2.a) != null) {
            linkedHashMap.putAll(map2);
        }
        i iVarK3 = k();
        if (iVarK3 != null && (vVar = iVarK3.u) != null && (map = vVar.b) != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = ((o) entry.getValue()).a;
                if (str != null) {
                    linkedHashMap.put(entry.getKey(), str);
                }
            }
        }
        if (!this.d.isEmpty()) {
            linkedHashMap.putAll(this.d);
        }
        if (!this.e.isEmpty()) {
            linkedHashMap.putAll(this.e);
        }
        return linkedHashMap;
    }

    public final String t() {
        i iVarK = k();
        if (iVarK != null) {
            return iVarK.f2523i;
        }
        return null;
    }

    public final String u() {
        i iVarK = k();
        if (iVarK != null) {
            return iVarK.o;
        }
        return null;
    }

    public final f0 v() {
        i iVarK = k();
        if (iVarK != null) {
            return iVarK.A;
        }
        return null;
    }

    public final List w() {
        l lVar;
        s sVarI = i();
        if (sVarI == null || (lVar = sVarI.c) == null) {
            return null;
        }
        return lVar.b;
    }

    public final boolean x() {
        i iVarK = k();
        if (iVarK == null) {
            return false;
        }
        Long l = this.c;
        if (iVarK.e != null && l != null) {
            long jCurrentTimeMillis = (System.currentTimeMillis() - l.longValue()) / 1000;
            Integer num = iVarK.e;
            if (jCurrentTimeMillis > (num != null ? Long.valueOf(num.intValue()) : null).longValue()) {
                return true;
            }
        } else if (iVarK.d != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() / 1000;
            Integer num2 = iVarK.d;
            if (jCurrentTimeMillis2 > (num2 != null ? Long.valueOf(num2.intValue()) : null).longValue()) {
                return true;
            }
        }
        return false;
    }

    public final boolean y() {
        v vVarJ;
        Map mapB;
        String str;
        i iVarK = k();
        return (iVarK == null || (vVarJ = iVarK.j()) == null || (mapB = vVarJ.b()) == null || (str = (String) mapB.get("AD_PODDING")) == null || !str.equalsIgnoreCase("true")) ? false : true;
    }

    public final boolean z() {
        Boolean bool;
        i iVarK = k();
        if (iVarK == null || (bool = iVarK.g) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean b(String str) {
        v vVarJ;
        Map mapA;
        str.getClass();
        if (!A()) {
            i iVarK = k();
            if (Intrinsics.b(iVarK != null ? iVarK.m() : null, str)) {
                return true;
            }
        }
        i iVarK2 = k();
        if (iVarK2 == null || (vVarJ = iVarK2.j()) == null || (mapA = vVarJ.a()) == null) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapA.entrySet()) {
            if (Intrinsics.b(((o) entry.getValue()).c(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return !linkedHashMap.isEmpty();
    }

    public final boolean b() {
        Boolean bool;
        i iVarK = k();
        if (iVarK == null || (bool = iVarK.f2522h) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public final int a() {
        f fVar;
        Integer num;
        i iVarK = k();
        if (iVarK == null || (fVar = iVarK.z) == null || (num = fVar.b) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final void a(AdConfig adConfig) {
        this.g = adConfig;
    }

    public final void a(com.vungle.ads.internal.util.s sVar) {
        this.f2524h = sVar;
    }

    public final b a(String str) {
        str.getClass();
        return (b) this.j.get(str);
    }

    public static final void a(i0 i0Var, kl1 kl1Var, j18 j18Var) {
        i0Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || i0Var.a != null) {
            kl1Var.h(j18Var, 0, new ly(q.a, 0), i0Var.a);
        }
        if (kl1Var.z(j18Var) || i0Var.b != null) {
            kl1Var.h(j18Var, 1, v1.a, i0Var.b);
        }
        if (kl1Var.z(j18Var) || i0Var.c != null) {
            kl1Var.h(j18Var, 2, v06.a, i0Var.c);
        }
        if (kl1Var.z(j18Var) || !Intrinsics.b(i0Var.d, new ConcurrentHashMap())) {
            c81 c81VarA = wq8.a(ConcurrentHashMap.class);
            uy9 uy9Var = uy9.a;
            kl1Var.e(j18Var, 3, new zq1(c81VarA, new KSerializer[]{uy9Var, uy9Var}), i0Var.d);
        }
        if (kl1Var.z(j18Var) || !Intrinsics.b(i0Var.e, new HashMap())) {
            uy9 uy9Var2 = uy9.a;
            kl1Var.e(j18Var, 4, new ih4(uy9Var2, uy9Var2, 1), i0Var.e);
        }
        if (kl1Var.z(j18Var) || i0Var.f) {
            kl1Var.n(j18Var, 5, i0Var.f);
        }
        if (!kl1Var.z(j18Var) && i0Var.f2525i == null) {
            return;
        }
        kl1Var.h(j18Var, 6, uy9.a, i0Var.f2525i);
    }

    public static /* synthetic */ List a(i0 i0Var, String str, String str2, int i2) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        return i0Var.b(str, str2, null);
    }

    public final void a(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        if (str.length() > 0) {
            this.e.put("INCENTIVIZED_TITLE_TEXT", str);
        }
        if (str2.length() > 0) {
            this.e.put("INCENTIVIZED_BODY_TEXT", str2);
        }
        if (str3.length() > 0) {
            this.e.put("INCENTIVIZED_CONTINUE_TEXT", str3);
        }
        if (str4.length() > 0) {
            this.e.put("INCENTIVIZED_CLOSE_TEXT", str4);
        }
    }

    public final int a(Boolean bool) {
        Integer numG;
        int iIntValue;
        Integer numH;
        if (Intrinsics.b(bool, Boolean.TRUE)) {
            i iVarK = k();
            if (iVarK == null || (numH = iVarK.h()) == null) {
                return 0;
            }
            iIntValue = numH.intValue();
        } else {
            i iVarK2 = k();
            if (iVarK2 == null || (numG = iVarK2.g()) == null) {
                return 0;
            }
            iIntValue = numG.intValue();
        }
        return iIntValue * 1000;
    }

    public static String a(String str, String str2, String str3) {
        if (str3 == null) {
            str3 = "";
        }
        String strQuote = Pattern.quote(str2);
        strQuote.getClass();
        return new Regex(strQuote).replace(str, new g0(str3));
    }

    public final synchronized void a(File file, String str) {
        str.getClass();
        file.getClass();
        if (file.exists()) {
            ConcurrentHashMap concurrentHashMap = this.d;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("file://");
            sbA.append(file.getAbsolutePath());
            concurrentHashMap.put(str, sbA.toString());
        }
    }
}
