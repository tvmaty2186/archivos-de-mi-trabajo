package defpackage;

import com.facebook.n0;
import com.facebook.t0;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v implements n0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;

    public /* synthetic */ v(List list, int i2) {
        this.a = i2;
        this.b = list;
    }

    @Override // com.facebook.n0
    public final void a(t0 t0Var) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        int i2 = this.a;
        List list = this.b;
        switch (i2) {
            case 0:
                if (!st1.a.contains(w.class)) {
                    try {
                        t0Var.getClass();
                        try {
                            if (t0Var.c == null && (jSONObject = t0Var.d) != null && jSONObject.getBoolean("success")) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    d12.r(((rz4) it.next()).a);
                                }
                                break;
                            }
                        } catch (JSONException unused) {
                            return;
                        }
                    } catch (Throwable th) {
                        st1.a(w.class, th);
                        return;
                    }
                }
                break;
            default:
                t0Var.getClass();
                try {
                    if (t0Var.c == null && (jSONObject2 = t0Var.d) != null && jSONObject2.getBoolean("success")) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            d12.r(((rz4) it2.next()).a);
                        }
                        break;
                    }
                } catch (JSONException unused2) {
                    return;
                }
                break;
        }
    }
}
