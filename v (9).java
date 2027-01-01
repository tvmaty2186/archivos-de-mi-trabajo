package io.adjoe.protection.core;

import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class v extends x {
    private final boolean c;

    public v(String str, long j) {
        super(str, j);
        this.c = true;
    }

    @Override // io.adjoe.protection.core.x
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appName", this.a);
        jSONObject.put("lastUsedUnix", this.b);
        jSONObject.put("isIterruptiveNotification", this.c);
        return jSONObject;
    }

    @Override // io.adjoe.protection.core.x
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && v.class == obj.getClass() && super.equals(obj) && this.c == ((v) obj).c;
    }

    @Override // io.adjoe.protection.core.x
    public final int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Boolean.valueOf(this.c));
    }
}
