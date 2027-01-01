package com.mbridge.msdk.config.component.pipeline;

import android.text.TextUtils;
import com.mbridge.msdk.config.component.base.b;
import com.mbridge.msdk.config.component.base.c;
import com.mbridge.msdk.config.component.common.express.d;
import com.mbridge.msdk.foundation.tools.q0;
import defpackage.mv;
import defpackage.qub;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class a implements c {
    private com.mbridge.msdk.config.dynamic.binddata.wrapper.a d;
    private final String a = "PipMg";
    private final ConcurrentHashMap<String, Object> c = new ConcurrentHashMap<>();
    private final String b = com.mbridge.msdk.config.component.pipeline.util.a.a();
    private d e = new d();

    public a(com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar) {
        this.d = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private com.mbridge.msdk.config.component.base.a a(String str, Map<?, ?> map, com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar) {
        Map map2;
        try {
            if (!TextUtils.isEmpty(str) && map != null && !map.isEmpty() && (map2 = (Map) aVar.b((Object) com.mbridge.msdk.config.component.common.util.c.c("sdk_context"))) != null && !map2.isEmpty()) {
                synchronized (map2) {
                    Map map3 = (Map) map2.get(com.mbridge.msdk.config.component.common.util.c.c("component_cache"));
                    if (map3 != null && !map3.isEmpty()) {
                        List list = (List) map3.get(str);
                        if (list != null && !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    return null;
                                }
                                com.mbridge.msdk.config.component.base.a aVar2 = (com.mbridge.msdk.config.component.base.a) it.next();
                                if ((aVar2 instanceof com.mbridge.msdk.config.component.base.d) && ((com.mbridge.msdk.config.component.base.d) aVar2).a(map)) {
                                    return aVar2;
                                }
                            }
                        }
                        return null;
                    }
                    return null;
                }
            }
            return null;
        } catch (Throwable th) {
            q0.b("PipMg", th.getMessage(), th);
        }
    }

    private b b(b bVar, boolean z, int i2) {
        List<Map<String, Object>> listA = a(bVar, this.c);
        if (listA.isEmpty()) {
            return null;
        }
        com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVarD = d(bVar);
        for (Map<String, Object> map : listA) {
            Object obj = map.get(com.mbridge.msdk.config.component.common.util.c.c("11"));
            Object obj2 = map.get(com.mbridge.msdk.config.component.common.util.c.c("12"));
            boolean zEquals = false;
            if (obj != null) {
                String strValueOf = String.valueOf(obj);
                if (!TextUtils.isEmpty(strValueOf)) {
                    Object objA = this.e.a(strValueOf, aVarD);
                    if (objA instanceof Integer) {
                        if (((Integer) objA).intValue() == 1) {
                            zEquals = true;
                        }
                    } else if (objA instanceof String) {
                        zEquals = String.valueOf(objA).equals("1");
                    }
                }
            }
            if (zEquals && obj2 != null && (obj2 instanceof List)) {
                List list = (List) obj2;
                if (list.isEmpty()) {
                    continue;
                } else {
                    for (Object obj3 : list) {
                        if (obj3 instanceof Map) {
                            Map<?, ?> mapA = this.a((Map<?, ?>) obj3, aVarD);
                            long jA = com.mbridge.msdk.config.component.pipeline.util.a.a(String.valueOf(mapA.get(com.mbridge.msdk.config.component.common.util.c.c("14"))));
                            if (z) {
                                if (jA > 0) {
                                    q0.b("PipMg", "delay_time is not supported in sync pipeline, execute immediately");
                                }
                                for (b bVar2 : this.b(mapA, aVarD)) {
                                    if (bVar2 != null) {
                                        if (this.e(bVar2)) {
                                            return bVar2;
                                        }
                                        b bVarA = this.a(bVar2, true, i2 + 1);
                                        if (bVarA != null) {
                                            return bVarA;
                                        }
                                    }
                                }
                            } else if (jA > 0) {
                                com.mbridge.msdk.config.component.asy.a.a(jA, new mv(this, mapA, aVarD, i2, 7));
                            } else {
                                a aVar = this;
                                aVar.a(aVar.b(mapA, aVarD), i2);
                                this = aVar;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    private com.mbridge.msdk.config.dynamic.binddata.wrapper.a d(b bVar) {
        com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar = new com.mbridge.msdk.config.dynamic.binddata.wrapper.a();
        aVar.a(com.mbridge.msdk.config.component.common.util.c.c("50"), bVar.b().containsKey(com.mbridge.msdk.config.component.common.util.c.c("50")) ? bVar.b().get(com.mbridge.msdk.config.component.common.util.c.c("50")) : bVar.b());
        aVar.a(com.mbridge.msdk.config.component.common.util.c.c("51"), bVar.b().containsKey(com.mbridge.msdk.config.component.common.util.c.c("51")) ? bVar.b().get(com.mbridge.msdk.config.component.common.util.c.c("51")) : new com.mbridge.msdk.config.dynamic.binddata.wrapper.a());
        aVar.a("g0", this.d);
        aVar.a(com.mbridge.msdk.config.component.common.util.c.c("52"), bVar.b().containsKey(com.mbridge.msdk.config.component.common.util.c.c("52")) ? bVar.b().get(com.mbridge.msdk.config.component.common.util.c.c("52")) : new HashMap());
        aVar.a(com.mbridge.msdk.config.component.common.util.c.c("sdk_context"), bVar.b().containsKey(com.mbridge.msdk.config.component.common.util.c.c("sdk_context")) ? bVar.b().get(com.mbridge.msdk.config.component.common.util.c.c("sdk_context")) : new HashMap());
        return aVar;
    }

    private boolean e(b bVar) {
        return "910002".equals(bVar.c());
    }

    private List<String> f(b bVar) {
        Object obj;
        Map<String, Object> mapB = bVar.b();
        if (mapB != null) {
            obj = mapB.get(com.mbridge.msdk.config.component.common.util.c.c("27"));
            if (obj == null) {
                Object obj2 = mapB.get(com.mbridge.msdk.config.component.common.util.c.c("50"));
                if (obj2 instanceof Map) {
                    obj = ((Map) obj2).get(com.mbridge.msdk.config.component.common.util.c.c("27"));
                }
            }
        } else {
            obj = null;
        }
        if (obj == null) {
            return Collections.singletonList(bVar.c());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            return TextUtils.isEmpty(str) ? Collections.EMPTY_LIST : Collections.singletonList(str);
        }
        if (!(obj instanceof List)) {
            q0.b("PipMg", "Invalid next execution ids: " + obj);
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : (List) obj) {
            if (obj3 instanceof String) {
                String str2 = (String) obj3;
                if (!TextUtils.isEmpty(str2)) {
                    arrayList.add(str2);
                }
            }
            q0.b("PipMg", "Invalid next execution id: " + obj3);
        }
        return arrayList;
    }

    public b c(b bVar) {
        return a(bVar, true, 0);
    }

    public void a(Map<String, Object> map) {
        if (map != null && !map.isEmpty()) {
            this.c.putAll(map);
        } else {
            q0.b("PipMg", "Pipeline can not be null");
        }
    }

    @Override // com.mbridge.msdk.config.component.base.c
    public void a(b bVar) {
        b(bVar);
    }

    private b a(b bVar, boolean z, int i2) {
        if (i2 >= 32) {
            q0.b("PipMg", "Dispatch depth overflow, possible cycle in pipeline config");
            return null;
        }
        try {
            if (TextUtils.isEmpty(bVar.c())) {
                return null;
            }
            if (z && e(bVar)) {
                return bVar;
            }
            if (TextUtils.isEmpty(bVar.a())) {
                return null;
            }
            return b(bVar, z, i2);
        } catch (Throwable th) {
            q0.b("PipMg", th.getMessage(), th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Map map, com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar, int i2) {
        a(b(map, aVar), i2);
    }

    private void a(List<b> list, int i2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (b bVar : list) {
            if (bVar != null) {
                a(bVar, false, i2 + 1);
            }
        }
    }

    private List<Map<String, Object>> a(b bVar, Map<String, Object> map) {
        List<String> listF = f(bVar);
        if (listF.isEmpty()) {
            q0.b("PipMg", "No components registered for next execution ids in event: " + bVar.c());
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : listF) {
            Object obj = map.get(str);
            if (obj instanceof List) {
                arrayList.addAll((List) obj);
            } else {
                qub.v("No components registered for key: ", str, "PipMg");
            }
        }
        return arrayList;
    }

    private Map<?, ?> a(Map<?, ?> map, com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar) {
        Map<String, Object> mapA = (map == null || map.isEmpty()) ? null : com.mbridge.msdk.config.component.common.util.c.a((Map<String, Object>) map, aVar);
        return mapA == null ? new LinkedHashMap() : mapA;
    }

    private void a(String str, com.mbridge.msdk.config.component.base.a aVar, com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar2) {
        Map map;
        try {
            if ((aVar instanceof com.mbridge.msdk.config.component.base.d) && (map = (Map) aVar2.b((Object) com.mbridge.msdk.config.component.common.util.c.c("sdk_context"))) != null && !map.isEmpty()) {
                synchronized (map) {
                    try {
                        Map concurrentHashMap = (Map) map.get(com.mbridge.msdk.config.component.common.util.c.c("component_cache"));
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                            map.put(com.mbridge.msdk.config.component.common.util.c.c("component_cache"), concurrentHashMap);
                        }
                        List copyOnWriteArrayList = (List) concurrentHashMap.get(str);
                        if (copyOnWriteArrayList == null) {
                            copyOnWriteArrayList = new CopyOnWriteArrayList();
                            concurrentHashMap.put(str, copyOnWriteArrayList);
                        }
                        copyOnWriteArrayList.add(aVar);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            q0.b("PipMg", th2.getMessage(), th2);
        }
    }

    public void b(b bVar) {
        a(bVar, false, 0);
    }

    private List<b> b(Map<?, ?> map, com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar) {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    String strValueOf = String.valueOf(map.get(com.mbridge.msdk.config.component.common.util.c.c("15")));
                    if (!TextUtils.isEmpty(strValueOf) && !strValueOf.equalsIgnoreCase("null")) {
                        String strConcat = this.b.concat(".").concat(strValueOf.toLowerCase()).concat(".").concat(strValueOf).concat("Cpt");
                        com.mbridge.msdk.config.component.base.a aVarA = a(strConcat, map, aVar);
                        if (aVarA == null) {
                            aVarA = (com.mbridge.msdk.config.component.base.a) Class.forName(strConcat).getDeclaredConstructor(null).newInstance(null);
                            a(strConcat, aVarA, aVar);
                        }
                        aVarA.a(this);
                        aVarA.a(map, aVar);
                        List<b> listD = aVarA.d();
                        return listD != null ? listD : Collections.EMPTY_LIST;
                    }
                    return Collections.EMPTY_LIST;
                }
            } catch (Throwable th) {
                q0.b("PipMg", th.getMessage(), th);
            }
        }
        return Collections.EMPTY_LIST;
    }
}
