package defpackage;

import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class bh2 {
    public String a;
    public String b;
    public String c;
    public int d;
    public int e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f349h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ah2 f350i;
    public boolean j;
    public JSONObject k;
    public at3 l;

    public final void a(HashMap map) {
        try {
            JSONObject jSONObject = new JSONObject();
            for (String str : map.keySet()) {
                jSONObject.put(str, map.get(str));
            }
            this.k = jSONObject;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
