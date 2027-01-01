package defpackage;

import com.facebook.internal.a0;
import com.facebook.internal.c0;
import com.facebook.internal.g1;
import com.facebook.j0;
import com.tapjoy.TJKeyValueStorageKt;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class fq8 {
    public static boolean b;
    public static final fq8 a = new fq8();
    public static HashMap c = new HashMap();

    public final void a() {
        HashSet hashSetF;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            a0 a0VarK = c0.k(j0.b(), false);
            if (a0VarK == null) {
                return;
            }
            try {
                c = new HashMap();
                JSONArray jSONArray = a0VarK.s;
                if (jSONArray == null || jSONArray.length() == 0) {
                    return;
                }
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    boolean zHas = jSONObject.has(TJKeyValueStorageKt.KEY);
                    boolean zHas2 = jSONObject.has("value");
                    if (zHas && zHas2) {
                        String string = jSONObject.getString(TJKeyValueStorageKt.KEY);
                        JSONArray jSONArray2 = jSONObject.getJSONArray("value");
                        if (string != null && (hashSetF = g1.f(jSONArray2)) != null) {
                            c.put(string, hashSetF);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }
}
