package com.vungle.ads.internal.model;

import defpackage.ih4;
import defpackage.ly;
import defpackage.mq5;
import defpackage.ok5;
import defpackage.py9;
import defpackage.rj5;
import defpackage.uy9;
import defpackage.zx4;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class w extends ok5 {
    public static final w a = new w();

    /* JADX WARN: Illegal instructions before constructor call */
    public w() {
        mq5.U(py9.a);
        uy9 uy9Var = uy9.a;
        super(new ih4(uy9Var, new ly(uy9Var, 0), 1));
    }

    @Override // defpackage.ok5
    public final kotlinx.serialization.json.b transformDeserialize(kotlinx.serialization.json.b bVar) {
        bVar.getClass();
        zx4 zx4Var = rj5.a;
        kotlinx.serialization.json.c cVar = bVar instanceof kotlinx.serialization.json.c ? (kotlinx.serialization.json.c) bVar : null;
        if (cVar == null) {
            rj5.d("JsonObject", bVar);
            throw null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : cVar.a.entrySet()) {
            if (!Intrinsics.b((String) entry.getKey(), "moat")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return new kotlinx.serialization.json.c(linkedHashMap);
    }
}
