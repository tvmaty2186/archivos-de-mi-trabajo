package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class nz8 {
    public static final aa4 a;

    static {
        oj5 oj5Var = new oj5();
        e60 e60Var = e60.a;
        oj5Var.a(nz8.class, e60Var);
        oj5Var.a(o90.class, e60Var);
        a = new aa4(oj5Var, 19);
    }

    public static o90 a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new o90(string, string2, string3, string4, j);
    }

    public final k80 b() {
        j80 j80Var = new j80();
        o90 o90Var = (o90) this;
        String str = o90Var.e;
        if (str == null) {
            j2b.o("Null variantId");
            return null;
        }
        String str2 = o90Var.b;
        if (str2 == null) {
            j2b.o("Null rolloutId");
            return null;
        }
        j80Var.a = new l80(str2, str);
        j80Var.b(o90Var.c);
        j80Var.c = o90Var.d;
        j80Var.c(o90Var.f);
        return j80Var.a();
    }
}
