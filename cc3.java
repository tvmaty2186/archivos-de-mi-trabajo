package defpackage;

import com.facebook.appevents.AppEvent;
import com.facebook.internal.a0;
import com.facebook.internal.c0;
import com.facebook.internal.g1;
import com.facebook.j0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class cc3 {
    public static boolean b;
    public static final cc3 a = new cc3();
    public static final ArrayList c = new ArrayList();
    public static final HashSet d = new HashSet();

    public static final void b(ArrayList arrayList) {
        if (st1.a.contains(cc3.class)) {
            return;
        }
        try {
            arrayList.getClass();
            if (b) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (d.contains(((AppEvent) it.next()).getName())) {
                        it.remove();
                    }
                }
            }
        } catch (Throwable th) {
            st1.a(cc3.class, th);
        }
    }

    public final synchronized void a() {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            a0 a0VarK = c0.k(j0.b(), false);
            if (a0VarK == null) {
                return;
            }
            String str = a0VarK.o;
            if (str != null && str.length() > 0) {
                JSONObject jSONObject = new JSONObject(str);
                c.clear();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    if (jSONObject2 != null) {
                        if (jSONObject2.optBoolean("is_deprecated_event")) {
                            HashSet hashSet = d;
                            next.getClass();
                            hashSet.add(next);
                        } else {
                            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("deprecated_param");
                            next.getClass();
                            ArrayList arrayList = new ArrayList();
                            bc3 bc3Var = new bc3();
                            bc3Var.a = next;
                            bc3Var.b = arrayList;
                            if (jSONArrayOptJSONArray != null) {
                                bc3Var.b = g1.g(jSONArrayOptJSONArray);
                            }
                            c.add(bc3Var);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }
}
