package io.adjoe.core.net;

import defpackage.dv9;
import defpackage.y02;
import io.adjoe.logger.LogTag;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class y1 implements Comparable {
    public final long a;
    public final String b;
    public final int c;
    public final String d;
    public final String e;

    public y1(String str, long j, int i2, String str2, String str3) {
        this.b = str;
        this.a = j;
        this.c = i2;
        this.d = str2;
        this.e = str3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        y1 y1Var = (y1) obj;
        long j = this.a;
        long j2 = y1Var.a;
        if (j != j2) {
            LogTag logTag = io.adjoe.sdk.internal.o.a;
            if (j < j2) {
                return -1;
            }
            return j == j2 ? 0 : 1;
        }
        int iA = f1.a(this.c);
        int iA2 = f1.a(y1Var.c);
        if (iA != iA2) {
            LogTag logTag2 = io.adjoe.sdk.internal.o.a;
            if (iA < iA2) {
                return -1;
            }
            return iA == iA2 ? 0 : 1;
        }
        if (!this.b.equals(y1Var.b)) {
            return this.b.compareTo(y1Var.b);
        }
        String str = this.e;
        String str2 = y1Var.e;
        LogTag logTag3 = io.adjoe.sdk.internal.o.a;
        if (str != null && str2 != null) {
            return str.compareTo(str2);
        }
        if (str == null && str2 == null) {
            return 0;
        }
        return str == null ? -1 : 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && y1.class == obj.getClass()) {
            y1 y1Var = (y1) obj;
            if (this.a == y1Var.a && this.b.equals(y1Var.b) && this.c == y1Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        return f1.a(this.c) + y02.d(((int) (j ^ (j >>> 32))) * 31, 31, this.b);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("AppHistoryEvent{packageName='");
        sb.append(this.b);
        sb.append("', eventType=");
        int i2 = this.c;
        if (i2 == 1) {
            str = "IGNORE";
        } else if (i2 == 2) {
            str = "APP_TO_BACKGROUND_ANY";
        } else if (i2 == 3) {
            str = "APP_TO_BACKGROUND_MATCH_PACKAGE";
        } else if (i2 != 4) {
            str = i2 != 5 ? "null" : "APP_TO_FOREGROUND_NO_CLOSE";
        } else {
            str = "APP_TO_FOREGROUND";
        }
        sb.append(str);
        sb.append(", eventTimestampMillis=");
        sb.append(io.adjoe.sdk.internal.o.a(this.a));
        sb.append(", activityName=");
        sb.append(this.e);
        sb.append(", eventName='");
        return dv9.l(sb, this.d, "'}");
    }
}
