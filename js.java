package defpackage;

import com.crazymaple.apm.SpanResult;
import com.crazymaple.apm.crash.b;
import com.crazymaple.apm.crash.internal.engine.BreadcrumbType;
import com.crazymaple.apm.runtime.internal.a;
import com.tapjoy.TJAdUnitConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class js implements y44 {
    public final /* synthetic */ a a;
    public final /* synthetic */ com.crazymaple.apm.runtime.capability.a b;
    public final /* synthetic */ String c;

    public /* synthetic */ js(a aVar, com.crazymaple.apm.runtime.capability.a aVar2, String str) {
        this.a = aVar;
        this.b = aVar2;
        this.c = str;
    }

    @Override // defpackage.y44
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        b bVar;
        yq yqVar;
        a aVar = this.a;
        com.crazymaple.apm.runtime.capability.a aVar2 = this.b;
        String str = this.c;
        Long l = (Long) obj;
        l.getClass();
        Long l2 = (Long) obj2;
        l2.getClass();
        Long l3 = (Long) obj3;
        l3.getClass();
        SpanResult spanResult = (SpanResult) obj4;
        Map map = (Map) obj5;
        spanResult.getClass();
        map.getClass();
        pq pqVar = aVar.m;
        if ((pqVar != null ? (com.crazymaple.apm.runtime.capability.a) pqVar.b : null) == aVar2) {
            Map mapH = kotlin.collections.b.h(new Pair(TJAdUnitConstants.String.METHOD, str), new Pair("start_elapsed_ms", l), new Pair("end_elapsed_ms", l2), new Pair("duration_ms", l3), new Pair("result", spanResult.name()), new Pair("page", ((com.crazymaple.apm.runtime.internal.b) aVar.k.getValue()).a()));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (!oz.Q(new String[]{TJAdUnitConstants.String.METHOD, "start_elapsed_ms", "end_elapsed_ms", "duration_ms", "result", "page"}).contains((String) entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            LinkedHashMap linkedHashMapK = kotlin.collections.b.k(mapH, linkedHashMap);
            ot1 ot1Var = aVar2.a;
            if (ot1Var.e && !ot1Var.f3844h && ot1Var.b.c.e.c && (bVar = ot1Var.a) != null && (yqVar = bVar.e) != null) {
                yqVar.a("slow_method", linkedHashMapK, BreadcrumbType.MANUAL);
            }
        }
        return Unit.a;
    }
}
