package com.moloco.sdk.internal.services.bidtoken.providers;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.publisher.privacy.MolocoPrivacy;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0;
import defpackage.dd1;
import defpackage.t76;
import defpackage.wq8;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class l implements j {
    public final List a;

    public l(List list) {
        list.getClass();
        this.a = list;
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public final void a() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((j) it.next()).a();
        }
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public final boolean b() {
        List<j> list = this.a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (j jVar : list) {
            boolean zB = jVar.b();
            if (zB) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "ClientBidTokenSignalProviderImpl", "[CBT] Signal provider " + jVar.c() + " needs refresh", null, false, 12, null);
            }
            if (zB) {
                return true;
            }
        }
        return false;
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public final String c() {
        return "ClientBidTokenSignalProviderImpl";
    }

    public final Object d() {
        List list = this.a;
        int iB = t76.b(dd1.o(list, 10));
        if (iB < 16) {
            iB = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
        for (Object obj : list) {
            linkedHashMap.put(wq8.a(((j) obj).getClass()), obj);
        }
        Object obj2 = linkedHashMap.get(wq8.a(v.class));
        obj2.getClass();
        boolean z = ((v) obj2).a;
        Object obj3 = linkedHashMap.get(wq8.a(u.class));
        obj3.getClass();
        MolocoPrivacy.PrivacySettings privacySettings = ((u) obj3).b;
        Object obj4 = linkedHashMap.get(wq8.a(r.class));
        obj4.getClass();
        q qVar = ((r) obj4).b;
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.debugBuildLog$default(molocoLogger, "MemorySignalProvider", "[CBT] lm: " + qVar.a + ", t: " + qVar.b + ", tm: " + qVar.c, false, 4, null);
        Object obj5 = linkedHashMap.get(wq8.a(e.class));
        obj5.getClass();
        d dVar = ((e) obj5).b;
        StringBuilder sb = new StringBuilder("[CBT] ADI providing ");
        sb.append(dVar.a);
        MolocoLogger.debugBuildLog$default(molocoLogger, "ADISignalProvider", sb.toString(), false, 4, null);
        Object obj6 = linkedHashMap.get(wq8.a(t.class));
        obj6.getClass();
        s sVar = ((t) obj6).b;
        Object obj7 = linkedHashMap.get(wq8.a(i.class));
        obj7.getClass();
        h hVar = ((i) obj7).b;
        Object obj8 = linkedHashMap.get(wq8.a(c.class));
        obj8.getClass();
        c0 c0VarD = ((c) obj8).d();
        Object obj9 = linkedHashMap.get(wq8.a(n.class));
        obj9.getClass();
        m mVar = ((n) obj9).c;
        Object obj10 = linkedHashMap.get(wq8.a(g.class));
        obj10.getClass();
        f fVar = ((g) obj10).b;
        Object obj11 = linkedHashMap.get(wq8.a(b.class));
        obj11.getClass();
        a aVar = ((b) obj11).b;
        Object obj12 = linkedHashMap.get(wq8.a(p.class));
        obj12.getClass();
        o oVar = ((p) obj12).b;
        Object obj13 = linkedHashMap.get(wq8.a(x.class));
        obj13.getClass();
        w wVar = ((x) obj13).d;
        MolocoLogger.debugBuildLog$default(molocoLogger, "TCSignalProvider", "[CBT] TCS providing: " + wVar.a, false, 4, null);
        return new k(z, privacySettings, qVar, dVar, sVar, hVar, c0VarD, mVar, fVar, aVar, oVar, wVar);
    }
}
