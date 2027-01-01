package defpackage;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class yo {
    public final JSONObject a;
    public final long b;

    public yo(JSONObject jSONObject, long j) {
        this.a = jSONObject;
        this.b = j;
    }

    public final JSONObject a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yo)) {
            return false;
        }
        yo yoVar = (yo) obj;
        return this.a.equals(yoVar.a) && this.b == yoVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Candidate(event=");
        sb.append(this.a);
        sb.append(", signalUptime=");
        return js1.j(sb, this.b, ')');
    }
}
