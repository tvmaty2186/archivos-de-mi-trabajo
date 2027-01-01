package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class g98 {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof g98);
    }

    public final int hashCode() {
        return Integer.hashCode(1) + qub.a(Boolean.hashCode(true) * 31, 31, true);
    }

    public final String toString() {
        return "ProfilingConfig(enabled=true, enableAnrTrigger=true, anrRateLimitHours=1)";
    }
}
