package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ru9 {
    public final String a;
    public final LinkedHashMap b;
    public final long c;

    public ru9(String str, LinkedHashMap linkedHashMap, long j) {
        this.a = str;
        this.b = linkedHashMap;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ru9)) {
            return false;
        }
        ru9 ru9Var = (ru9) obj;
        return this.a.equals(ru9Var.a) && this.b.equals(ru9Var.b) && this.c == ru9Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BufferedStartupEvent(eventName=");
        sb.append(this.a);
        sb.append(", params=");
        sb.append(this.b);
        sb.append(", capturedWallTimeMs=");
        return jl5.g(this.c, ")", sb);
    }
}
