package defpackage;

import com.crazymaple.apm.crash.a;
import com.crazymaple.apm.crash.c;
import com.crazymaple.apm.crash.internal.engine.AnrPlugin;
import com.crazymaple.apm.crash.internal.engine.BreadcrumbType;
import com.crazymaple.apm.crash.internal.engine.NdkPlugin;
import com.crazymaple.apm.crash.internal.engine.ndk.NativeBridge;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class yq {
    public final ar a;
    public final iq b;
    public final rt1 c;
    public final zr d;
    public final xn5 e;
    public final NdkPlugin f;
    public final Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4652i;
    public boolean j;
    public os k;
    public volatile boolean l;
    public final xq m;
    public volatile boolean n;
    public volatile qh5 o;
    public AnrPlugin p;
    public c q;
    public a r;
    public final ArrayDeque s;
    public final pt1 t;

    public yq(ar arVar, iq iqVar, rt1 rt1Var, zr zrVar, xn5 xn5Var) {
        xn5Var.getClass();
        this.a = arVar;
        this.b = iqVar;
        this.c = rt1Var;
        this.d = zrVar;
        this.e = xn5Var;
        this.f = new NdkPlugin();
        this.g = new Object();
        this.m = new xq(this, 2);
        this.s = new ArrayDeque(50);
        this.t = new pt1(new wq(this, 1));
    }

    public final void a(String str, Map map, BreadcrumbType breadcrumbType) {
        Object objK;
        str.getClass();
        breadcrumbType.getClass();
        HashMap map2 = new HashMap();
        Iterator it = CollectionsKt.l0(map.entrySet(), 16).iterator();
        while (true) {
            objK = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str2 = (String) entry.getKey();
            Object value = entry.getValue();
            String strK = ez9.K(128, str2);
            if (value == null || (value instanceof Boolean)) {
                objK = (Serializable) value;
            } else if (value instanceof Number) {
                Number number = (Number) value;
                if (Math.abs(number.doubleValue()) <= Double.MAX_VALUE) {
                    objK = number;
                }
            } else if (value instanceof String) {
                objK = ez9.K(512, (String) value);
            }
            map2.put(strK, objK);
        }
        jm jmVar = nw4.a;
        String strA = nw4.a(System.currentTimeMillis());
        String strK2 = ez9.K(256, str);
        synchronized (this.s) {
            try {
                if (this.s.size() == 50) {
                    this.s.removeFirst();
                }
                this.s.addLast(new JSONObject().put("name", strK2).put("type", breadcrumbType.getType()).put("timestamp", strA).put("metaData", new JSONObject(map2)));
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            px8 px8Var = Result.Companion;
            NativeBridge bridge = this.f.getBridge();
            if (bridge != null) {
                bridge.addBreadcrumb(strK2, breadcrumbType.getType(), strA, map2);
                objK = Unit.a;
            }
            Result.m806constructorimpl(objK);
        } catch (Throwable th2) {
            px8 px8Var2 = Result.Companion;
            js1.u(th2);
        }
    }
}
