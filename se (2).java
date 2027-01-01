package io.adjoe.core.net;

import java.util.ArrayDeque;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class se implements m6 {
    public final ArrayDeque a;

    public se(Throwable th) {
        th.getClass();
        this.a = new ArrayDeque();
        HashSet hashSet = new HashSet();
        while (th != null && !hashSet.contains(th)) {
            this.a.add(new re(th));
            hashSet.add(th);
            th = th.getCause();
        }
    }

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("values", kg.a(this.a));
        jSONObjectPut.getClass();
        return jSONObjectPut;
    }
}
