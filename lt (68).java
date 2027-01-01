package com.bytedance.sdk.component.ycx;

import defpackage.j2b;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
class lt {
    private final com.bytedance.sdk.component.ycx.ycx fby;
    private final ea ul;
    private final ul ycx;
    private final Map<String, zb> zb = new HashMap();
    private final wie<String, pmi> sya = new wie<>();
    private final Map<String, sya.zb> dj = new HashMap();
    private final List<xkz> lud = new ArrayList();
    private final Set<sya> lt = new HashSet();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class ycx {
        boolean ycx;
        String zb;

        private ycx(boolean z, String str) {
            this.ycx = z;
            this.zb = str;
        }
    }

    public lt(jw jwVar, com.bytedance.sdk.component.ycx.ycx ycxVar) {
        this.fby = ycxVar;
        this.ycx = jwVar.dj;
        this.ul = jwVar.fby;
    }

    public ycx ycx(xkz xkzVar, lud ludVar) throws Exception {
        zb zbVar = this.zb.get(xkzVar.dj);
        if (zbVar != null) {
            try {
                if (zbVar instanceof dj) {
                    xkzVar.toString();
                    return ycx(xkzVar, (dj) zbVar, ludVar);
                }
            } catch (IllegalStateException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VqjtZ", "eO8hmSu9Z8OMT8U=", "U+8jkQ+5Q9SjS9tRphC2KQ==", 60);
                xkzVar.toString();
                this.lud.add(xkzVar);
                return new ycx(false, uh.ycx());
            }
        }
        pmi pmiVarYcx = this.sya.ycx(xkzVar.dj);
        if (pmiVarYcx != null) {
            xkzVar.toString();
            return ycx(xkzVar, pmiVarYcx, ludVar);
        }
        sya.zb zbVar2 = this.dj.get(xkzVar.dj);
        if (zbVar2 == null) {
            xkzVar.toString();
            return null;
        }
        sya syaVarYcx = zbVar2.ycx();
        syaVarYcx.ycx(xkzVar.dj);
        xkzVar.toString();
        return ycx(xkzVar, syaVarYcx, ludVar);
    }

    public void ycx(String str, dj<?, ?> djVar) {
        djVar.ycx(str);
        this.zb.put(str, djVar);
    }

    public void ycx(Set<String> set, pmi<?, ?> pmiVar) {
        pmiVar.ycx(set);
        this.sya.ycx(set, pmiVar);
        Objects.toString(set);
    }

    public void ycx(String str, sya.zb zbVar) {
        this.dj.put(str, zbVar);
    }

    public void ycx() {
        Iterator<sya> it = this.lt.iterator();
        while (it.hasNext()) {
            it.next().lud();
        }
        this.lt.clear();
        this.zb.clear();
        this.dj.clear();
        this.sya.ycx();
    }

    private ycx ycx(xkz xkzVar, dj djVar, lud ludVar) throws Exception {
        Object objYcx = djVar.ycx(xkzVar.dj, ycx(xkzVar.lud, (zb) djVar), ludVar);
        return new ycx(true, uh.ycx(this.ycx.ycx(objYcx), djVar.zb()));
    }

    private ycx ycx(final xkz xkzVar, final sya syaVar, lud ludVar) throws Exception {
        this.lt.add(syaVar);
        syaVar.ycx(ycx(xkzVar.lud, syaVar), ludVar, new sya.ycx() { // from class: com.bytedance.sdk.component.ycx.lt.1
            @Override // com.bytedance.sdk.component.ycx.sya.ycx
            public void ycx(Object obj) {
                if (lt.this.fby == null) {
                    return;
                }
                lt.this.fby.zb(uh.ycx(lt.this.ycx.ycx(obj), syaVar.zb()), xkzVar);
                lt.this.lt.remove(syaVar);
            }

            @Override // com.bytedance.sdk.component.ycx.sya.ycx
            public void ycx(Throwable th) {
                if (lt.this.fby == null) {
                    return;
                }
                lt.this.fby.zb(uh.ycx(th), xkzVar);
                lt.this.lt.remove(syaVar);
            }
        });
        return new ycx(false, uh.ycx());
    }

    private Object ycx(String str, zb zbVar) throws JSONException {
        return this.ycx.ycx(str, ycx(zbVar)[0]);
    }

    private static Type[] ycx(Object obj) {
        Type genericSuperclass = obj.getClass().getGenericSuperclass();
        if (genericSuperclass != null) {
            return ((ParameterizedType) genericSuperclass).getActualTypeArguments();
        }
        j2b.h("Method is not parameterized?!");
        return null;
    }
}
