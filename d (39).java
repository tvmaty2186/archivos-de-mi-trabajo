package io.bidmachine.analytics.internal.G;

import io.bidmachine.analytics.internal.p008g.h;
import java.util.Map;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class d {
    public static final c a(io.bidmachine.analytics.internal.p008g.d dVar) {
        byte[] bytes;
        JSONObject jSONObjectA;
        String string;
        byte[] bytes2 = dVar.a().isEmpty() ? new byte[0] : io.bidmachine.analytics.internal.I.g.a(dVar.a()).toString().getBytes(Charsets.UTF_8);
        String strC = dVar.c();
        String strD = dVar.d();
        String strE = dVar.e();
        long jF = dVar.f();
        h hVarB = dVar.b();
        if (hVarB == null || (jSONObjectA = g.a(hVarB)) == null || (string = jSONObjectA.toString()) == null || (bytes = string.getBytes(Charsets.UTF_8)) == null) {
            bytes = new byte[0];
        }
        return new c(strC, strD, strE, jF, bytes2, bytes);
    }

    public static final io.bidmachine.analytics.internal.p008g.d a(c cVar) {
        Map mapA;
        if (cVar.a().length == 0) {
            mapA = kotlin.collections.b.d();
        } else {
            mapA = io.bidmachine.analytics.internal.I.g.a(new JSONObject(new String(cVar.a(), Charsets.UTF_8)));
        }
        return new io.bidmachine.analytics.internal.p008g.d(cVar.c(), cVar.d(), cVar.e(), cVar.f(), mapA, cVar.b().length == 0 ? null : g.a(new JSONObject(new String(cVar.b(), Charsets.UTF_8))));
    }
}
