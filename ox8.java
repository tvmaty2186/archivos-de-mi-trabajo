package defpackage;

import com.facebook.internal.a0;
import com.facebook.internal.c0;
import com.facebook.internal.g1;
import com.facebook.j0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ox8 {
    public static boolean b;
    public static final ox8 a = new ox8();
    public static final ArrayList c = new ArrayList();
    public static final CopyOnWriteArraySet d = new CopyOnWriteArraySet();

    public final String a(String str, String str2) {
        if (!st1.a.contains(this)) {
            try {
                ArrayList arrayList = new ArrayList(c);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    nx8 nx8Var = (nx8) obj;
                    if (nx8Var != null && Intrinsics.b(str, nx8Var.a)) {
                        for (String str3 : nx8Var.b.keySet()) {
                            if (Intrinsics.b(str2, str3)) {
                                return (String) nx8Var.b.get(str3);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                st1.a(this, th);
            }
        }
        return null;
    }

    public final void b() {
        String str;
        CopyOnWriteArraySet copyOnWriteArraySet = d;
        ArrayList arrayList = c;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            a0 a0VarK = c0.k(j0.b(), false);
            if (a0VarK != null && (str = a0VarK.o) != null && str.length() != 0) {
                JSONObject jSONObject = new JSONObject(str);
                arrayList.clear();
                copyOnWriteArraySet.clear();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    if (jSONObject2 != null) {
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("restrictive_param");
                        next.getClass();
                        HashMap map = new HashMap();
                        nx8 nx8Var = new nx8();
                        nx8Var.a = next;
                        nx8Var.b = map;
                        if (jSONObjectOptJSONObject != null) {
                            nx8Var.b = g1.i(jSONObjectOptJSONObject);
                            arrayList.add(nx8Var);
                        }
                        if (jSONObject2.has("process_event_name")) {
                            copyOnWriteArraySet.add(next);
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
