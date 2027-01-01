package io.bidmachine.rendering.model;

import defpackage.ib0;
import defpackage.yc3;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a {
    public final int a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final ArrayList g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ib0 f3267h;

    public a(int i2) {
        this.a = i2;
    }

    public final void a(yc3 yc3Var) {
        Object objInvoke;
        String str = yc3Var.b;
        if ((str == null || StringsKt.V(str)) && yc3Var.c.isEmpty()) {
            return;
        }
        String str2 = yc3Var.d;
        HashMap map = this.e;
        Map enumMap = (Map) map.get(str2);
        if (enumMap == null) {
            enumMap = new EnumMap(EventType.class);
            map.put(str2, enumMap);
        }
        EventType eventType = yc3Var.a;
        AdPhaseParams$Builder$a adPhaseParams$Builder$a = AdPhaseParams$Builder$a.a;
        adPhaseParams$Builder$a.getClass();
        Object obj = enumMap.get(eventType);
        Object obj2 = yc3Var;
        if (obj != null) {
            objInvoke = adPhaseParams$Builder$a.invoke(obj, yc3Var);
        }
        if (obj2 == null) {
            obj2 = objInvoke;
            enumMap.remove(eventType);
        } else {
            obj2 = objInvoke;
            enumMap.put(eventType, obj2);
        }
    }
}
