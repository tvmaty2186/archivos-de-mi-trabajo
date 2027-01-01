package com.applovin.impl;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import com.tiktok.util.UrlConst;
import defpackage.do3;
import defpackage.jl5;
import defpackage.qub;
import defpackage.yz0;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xml.sax.SAXException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class c4 {
    private final com.applovin.impl.sdk.l a;
    private final com.applovin.impl.sdk.p b;
    private final com.applovin.impl.sdk.ad.a c;
    private final String d;
    private String e;
    private byte[] f;
    private List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List f526h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List f527i;
    private List j;
    private final Object k = new Object();
    private volatile boolean l;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface a {
        void a(int i2);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class b {
        final String a;
        final String b;
        final String c;
        final boolean d;

        public b(String str, String str2, String str3, boolean z) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = z;
        }
    }

    public c4(com.applovin.impl.sdk.ad.a aVar, String str, com.applovin.impl.sdk.l lVar) {
        this.c = aVar;
        this.d = str;
        this.a = lVar;
        this.b = lVar.Q();
    }

    private String a(String str, a aVar) {
        com.applovin.impl.sdk.n nVarI = this.a.I();
        byte[] bArrA = nVarI.a(this.d, this.c.V(), str, j2.a((AppLovinAdImpl) this.c));
        if (bArrA == null) {
            if (com.applovin.impl.sdk.p.a()) {
                this.b.b("MpdManager", "Failed to download MPD: " + this.d);
            }
            aVar.a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES);
            return null;
        }
        if (com.applovin.impl.sdk.p.a()) {
            this.b.a("MpdManager", "Successfully downloaded MPD");
        }
        Charset charset = StandardCharsets.UTF_8;
        String str2 = new String(bArrA, charset);
        if (TextUtils.isEmpty(str2)) {
            if (com.applovin.impl.sdk.p.a()) {
                this.b.b("MpdManager", "Failed to read MPD data: " + this.d);
            }
            aVar.a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES);
            return null;
        }
        this.f = str2.replace(UrlConst.HTTPS, "sdk://").getBytes(charset);
        String strA = u7.a(Uri.parse(this.d), this.c.getCachePrefix(), this.a);
        String strH = jl5.h("sdk://", strA);
        com.applovin.impl.sdk.ad.a aVar2 = this.c;
        aVar2.d(StringUtils.replace(aVar2.h1(), this.d, strH));
        this.e = strH;
        if (((Boolean) this.a.a(c5.e1)).booleanValue()) {
            File fileA = nVarI.a(strA, com.applovin.impl.sdk.l.p());
            if (fileA != null) {
                nVarI.a((InputStream) new ByteArrayInputStream(bArrA), fileA, true);
                return str2;
            }
            if (com.applovin.impl.sdk.p.a()) {
                this.b.b("MpdManager", "Failed to create cached file for MPD: " + this.d);
            }
        }
        return str2;
    }

    private void b(String str, a aVar) {
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("url", this.d);
        CollectionUtils.putStringIfValid("details", str, mapHashMap);
        mapHashMap.putAll(j2.a((AppLovinAdImpl) this.c));
        this.a.g().d(h2.W, mapHashMap);
        aVar.a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES);
    }

    public void c(String str, a aVar) {
        a aVar2 = aVar;
        if (com.applovin.impl.sdk.p.a()) {
            qub.x(new StringBuilder("Parsing MPD manifest: "), this.d, this.b, "MpdManager");
        }
        String strA = a(str, aVar);
        if (strA == null) {
            return;
        }
        try {
            u8 u8VarB = v8.a(strA, this.a).b("Period");
            if (u8VarB == null) {
                b("missing_period", aVar2);
                return;
            }
            List<u8> listA = u8VarB.a("AdaptationSet");
            if (CollectionUtils.isEmpty(listA)) {
                b("missing_adaptation_set", aVar2);
                return;
            }
            int iM1 = this.c.m1();
            for (u8 u8Var : listA) {
                u8 u8VarB2 = u8Var.b("Representation");
                if (u8VarB2 == null) {
                    b("missing_representation", aVar2);
                    return;
                }
                u8 u8VarC = u8VarB2.c("SegmentList");
                if (u8VarC == null) {
                    b("missing_segment_list", aVar2);
                    return;
                }
                List listA2 = a(u8VarC);
                if (CollectionUtils.isEmpty(listA2)) {
                    b("empty_segment_list", aVar2);
                    return;
                }
                u8 u8VarC2 = u8VarB2.c("BaseURL");
                String strD = u8VarC2 != null ? u8VarC2.d() : null;
                if (TextUtils.isEmpty(strD)) {
                    b("missing_base_url", aVar2);
                    return;
                }
                int size = ((listA2.size() * iM1) + 99) / 100;
                String str2 = (String) u8Var.a().get("contentType");
                String str3 = (String) u8VarB2.a().get("mimeType");
                boolean z = "video".equals(str2) || (str3 != null && str3.startsWith("video"));
                if (com.applovin.impl.sdk.p.a()) {
                    com.applovin.impl.sdk.p pVar = this.b;
                    StringBuilder sb = new StringBuilder("Creating ");
                    sb.append(listA2.size());
                    sb.append(" ");
                    yz0.l(size, z ? "video" : "audio", " segment download operations (", " required, ", sb);
                    sb.append(listA2.size() - size);
                    sb.append(" optional), baseUrl = ");
                    sb.append(strD);
                    pVar.a("MpdManager", sb.toString());
                }
                String str4 = strD;
                boolean z2 = z;
                a(str4, listA2.subList(0, size), z2, true, str, aVar2);
                aVar2 = aVar;
                a(str4, listA2.subList(size, listA2.size()), z2, false, str, aVar2);
            }
        } catch (SAXException e) {
            this.a.E().a("MpdManager", "parseManifest", e);
            aVar2.a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES);
        }
    }

    public String e() {
        return this.e;
    }

    public boolean f() {
        String strA = u7.a(Uri.parse(this.d), this.c.getCachePrefix(), this.a);
        this.e = jl5.h("sdk://", strA);
        com.applovin.impl.sdk.n nVarI = this.a.I();
        File fileA = nVarI.a(strA, com.applovin.impl.sdk.l.p());
        if (fileA == null) {
            return false;
        }
        String strF = nVarI.f(fileA);
        if (TextUtils.isEmpty(strF)) {
            return false;
        }
        this.f = strF.replace(UrlConst.HTTPS, "sdk://").getBytes(StandardCharsets.UTF_8);
        return true;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class c {
        final c4 a;
        final b b;
        final a c;
        volatile boolean d = false;

        public c(c4 c4Var, b bVar, a aVar) {
            this.a = c4Var;
            this.b = bVar;
            this.c = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            if (this.d || this.a.l) {
                return;
            }
            com.applovin.impl.sdk.l lVar = this.a.a;
            com.applovin.impl.sdk.ad.a aVar = this.a.c;
            com.applovin.impl.sdk.n nVarI = lVar.I();
            File fileA = nVarI.a(u7.a(Uri.parse(this.b.a), aVar.getCachePrefix(), lVar), com.applovin.impl.sdk.l.p());
            if (fileA == null) {
                this.a.a("create_cached_file_for_segment");
                if (this.b.d) {
                    this.a.l = true;
                    this.c.a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES);
                    return;
                }
                return;
            }
            Map mapA = j2.a((AppLovinAdImpl) aVar);
            int iA = nVarI.a(this.b.a, aVar);
            b bVar = this.b;
            if (nVarI.a(fileA, bVar.a, bVar.b, aVar.V(), iA, this.b.c, mapA)) {
                return;
            }
            com.applovin.impl.sdk.p unused = this.a.b;
            if (com.applovin.impl.sdk.p.a()) {
                com.applovin.impl.sdk.p pVar = this.a.b;
                StringBuilder sb = new StringBuilder("Failed to cache ");
                sb.append(this.b.d ? "required" : "optional");
                sb.append(" segment: ");
                sb.append(this.b.a);
                sb.append(" range: ");
                sb.append(this.b.b);
                pVar.b("MpdManager", sb.toString());
            }
            if (this.b.d) {
                this.a.l = true;
                this.c.a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            this.d = true;
        }
    }

    public byte[] d() {
        return this.f;
    }

    public void b() {
        if (com.applovin.impl.sdk.p.a()) {
            this.b.a("MpdManager", "Caching required MPD segments...");
        }
        a(this.g, this.f526h);
        if (com.applovin.impl.sdk.p.a()) {
            this.b.a("MpdManager", "Finished caching required MPD segments");
        }
    }

    public void a() {
        ArrayList arrayList;
        ArrayList arrayList2;
        synchronized (this.k) {
            try {
                arrayList = !CollectionUtils.isEmpty(this.f527i) ? new ArrayList(this.f527i) : null;
                arrayList2 = CollectionUtils.isEmpty(this.j) ? null : new ArrayList(this.j);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (com.applovin.impl.sdk.p.a()) {
            this.b.a("MpdManager", "Caching optional MPD segments...");
        }
        a(arrayList, arrayList2);
        if (com.applovin.impl.sdk.p.a()) {
            this.b.a("MpdManager", "Finished caching optional MPD segments");
        }
    }

    public byte[] a(String str, String str2) {
        Context contextP = com.applovin.impl.sdk.l.p();
        com.applovin.impl.sdk.n nVarI = this.a.I();
        String strA = u7.a(Uri.parse(str), this.c.getCachePrefix(), this.a);
        File fileA = nVarI.a(strA, contextP);
        if (fileA == null) {
            if (com.applovin.impl.sdk.p.a()) {
                this.b.b("MpdManager", "Failed to get cached file for segment: " + str);
            }
            return null;
        }
        if (com.applovin.impl.sdk.p.a()) {
            this.b.a("MpdManager", do3.j("Serving segment: ", str, " range: ", str2));
        }
        if (nVarI.a(fileA, str, str2, this.c.V(), nVarI.a(str, this.c), (String) null, j2.a((AppLovinAdImpl) this.c))) {
            return nVarI.d(nVarI.a(strA, str2), contextP);
        }
        return null;
    }

    private List a(u8 u8Var) {
        ArrayList arrayList = new ArrayList();
        u8 u8VarC = u8Var.c("Initialization");
        if (u8VarC != null) {
            String str = (String) u8VarC.a().get("range");
            if (StringUtils.isValidString(str)) {
                arrayList.add(str);
            }
        }
        Iterator it = u8Var.a("SegmentURL").iterator();
        while (it.hasNext()) {
            String str2 = (String) ((u8) it.next()).a().get("mediaRange");
            if (StringUtils.isValidString(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    private void a(String str, List list, boolean z, boolean z2, String str2, a aVar) {
        if (TextUtils.isEmpty(str) || CollectionUtils.isEmpty(list)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new c(this, new b(str, (String) it.next(), str2, z2), aVar));
        }
        if (z) {
            if (z2) {
                this.g = arrayList;
                return;
            }
            synchronized (this.k) {
                this.f527i = arrayList;
            }
            return;
        }
        if (z2) {
            this.f526h = arrayList;
            return;
        }
        synchronized (this.k) {
            this.j = arrayList;
        }
    }

    private void a(List list, List list2) {
        int size = list != null ? list.size() : 0;
        int size2 = list2 != null ? list2.size() : 0;
        int iMax = Math.max(size, size2);
        for (int i2 = 0; i2 < iMax && !this.l; i2++) {
            if (i2 < size) {
                ((c) list.get(i2)).b();
            }
            if (i2 < size2) {
                ((c) list2.get(i2)).b();
            }
        }
    }

    private void a(List list) {
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((c) it.next()).a();
        }
        list.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("url", this.d);
        mapHashMap.putAll(j2.a((AppLovinAdImpl) this.c));
        this.a.E().a(h2.b1, str, mapHashMap);
    }

    public void c() {
        if (com.applovin.impl.sdk.p.a()) {
            this.b.a("MpdManager", "Cancelling MPD segment caching...");
        }
        this.l = true;
        synchronized (this.k) {
            a(this.f527i);
            a(this.j);
        }
    }
}
