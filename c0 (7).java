package io.adjoe.core.net;

import defpackage.v10;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c0 extends i1 implements Comparable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final LogTag f3043i = f7.a;
    public String a;
    public long b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3044h;

    public c0(String str, String str2, long j) {
        this.a = str;
        this.f3044h = str2;
        this.b = j;
        this.c = 0L;
    }

    public final boolean a() {
        if (this.a.isEmpty()) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("isValidInterval: Filtered Interval without package name");
            logWarn.withData("entry", toString());
            logWarn.withTag(f3043i);
            logWarn.log();
            return false;
        }
        if (Math.abs(this.c - this.b) < 1000) {
            JoeLogger.Log logWarn2 = ((JoeLogger) e7.a.getValue()).warn("isValidInterval: Filtered Empty Interval");
            logWarn2.withData("entry", toString());
            logWarn2.withTag(f3043i);
            logWarn2.log();
            return false;
        }
        long j = this.b;
        LogTag logTag = io.adjoe.sdk.internal.o.a;
        if (j > System.currentTimeMillis() || this.c > System.currentTimeMillis()) {
            return false;
        }
        long j2 = this.b;
        if (j2 > 0 && j2 < this.c) {
            return true;
        }
        JoeLogger.Log logWarn3 = ((JoeLogger) e7.a.getValue()).warn("isValidInterval: Filtered Invalid Interval");
        logWarn3.withData("entry", this);
        logWarn3.withTag(f3043i);
        logWarn3.log();
        return false;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        c0 c0Var = (c0) obj;
        if (c0Var == null) {
            return 1;
        }
        long j = this.b;
        long j2 = c0Var.b;
        LogTag logTag = io.adjoe.sdk.internal.o.a;
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c0.class != obj.getClass()) {
            return false;
        }
        c0 c0Var = (c0) obj;
        if (this.b != c0Var.b) {
            return false;
        }
        return io.adjoe.sdk.internal.o.a(this.a, c0Var.a);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j = this.b;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        try {
            return "AppActivityLogEntry{packageName='" + this.a + "', activityName=" + this.f3044h + ", start=" + io.adjoe.sdk.internal.o.a(this.b) + ", stop=" + io.adjoe.sdk.internal.o.a(this.c) + ", isPartnerApp=" + this.d + ", isSending=" + this.e + '}';
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Exception in AppActivityLogEntry#toString");
            logWarn.withTag(f3043i);
            logWarn.withError(e);
            logWarn.log();
            StringBuilder sb = new StringBuilder("AppActivityLogEntry{packageName='");
            sb.append(this.a);
            sb.append("', activityName=");
            sb.append(this.f3044h);
            sb.append(", start=");
            sb.append(this.b);
            sb.append(", stop=");
            sb.append(this.c);
            sb.append(", isPartnerApp=");
            sb.append(this.d);
            sb.append(", isSending=");
            return v10.k(sb, this.e, '}');
        }
    }

    public c0(String str, long j, long j2) {
        this.a = str;
        this.b = j;
        this.c = j2;
    }

    public c0() {
    }
}
