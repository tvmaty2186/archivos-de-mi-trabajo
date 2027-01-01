package io.bidmachine.analytics.internal.t;

import defpackage.abc;
import defpackage.ae3;
import defpackage.dd1;
import defpackage.j2b;
import defpackage.t76;
import io.bidmachine.analytics.ReaderConfig;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d {
    private final e a;
    private final b.a b;
    private Map c;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a implements b.a {
        private final e a;

        public a(e eVar) {
            this.a = eVar;
        }

        @Override // io.bidmachine.analytics.internal.t.b.a
        public b a() {
            return new b(this.a, new f(), abc.b(new ae3(Executors.newSingleThreadExecutor())));
        }
    }

    public /* synthetic */ d(e eVar, b.a aVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, (i2 & 2) != 0 ? new a(eVar) : aVar);
    }

    public final void a(io.bidmachine.analytics.internal.r.a.C0450a c0450a) {
        List<ReaderConfig.Rule> listC = c0450a.c();
        ArrayList arrayList = new ArrayList();
        for (ReaderConfig.Rule rule : listC) {
            ReaderConfig.Rule.GeneralRule generalRule = rule instanceof ReaderConfig.Rule.GeneralRule ? (ReaderConfig.Rule.GeneralRule) rule : null;
            if (generalRule != null) {
                arrayList.add(generalRule);
            }
        }
        ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            arrayList2.add(((ReaderConfig.Rule.GeneralRule) obj).getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_WX_PATH java.lang.String());
        }
        int iB = t76.b(dd1.o(arrayList2, 10));
        if (iB < 16) {
            iB = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            linkedHashMap.put(obj2, this.b.a());
        }
        this.c = new LinkedHashMap(linkedHashMap);
    }

    public final void b() {
        Map map = this.c;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                ((b) entry.getValue()).a((String) entry.getKey());
            }
        }
    }

    public d(e eVar, b.a aVar) {
        this.a = eVar;
        this.b = aVar;
    }

    public final void a() {
        Map map = this.c;
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                ((b) ((Map.Entry) it.next()).getValue()).a();
            }
        }
    }

    public final String a(ReaderConfig.Rule rule) throws FileNotFoundException {
        if (rule instanceof ReaderConfig.Rule.GeneralRule) {
            String strB = this.a.b(((ReaderConfig.Rule.GeneralRule) rule).getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_WX_PATH java.lang.String());
            if (strB != null) {
                return strB;
            }
            throw new FileNotFoundException();
        }
        j2b.h("Check failed.");
        return null;
    }
}
