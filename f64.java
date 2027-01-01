package defpackage;

import org.joda.time.DateTimeZone;
import org.joda.time.Instant;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class f64 {
    public final DateTimeZone a;
    public final Instant b;
    public final int c;

    public f64(DateTimeZone dateTimeZone, Instant instant, int i2) {
        this.a = dateTimeZone;
        this.b = instant;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof f64)) {
            return false;
        }
        f64 f64Var = (f64) obj;
        Instant instant = f64Var.b;
        Instant instant2 = this.b;
        if (instant2 == null) {
            if (instant != null) {
                return false;
            }
        } else if (!instant2.equals(instant)) {
            return false;
        }
        if (this.c != f64Var.c) {
            return false;
        }
        DateTimeZone dateTimeZone = f64Var.a;
        DateTimeZone dateTimeZone2 = this.a;
        if (dateTimeZone2 == null) {
            if (dateTimeZone != null) {
                return false;
            }
        } else if (!dateTimeZone2.equals(dateTimeZone)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Instant instant = this.b;
        int iHashCode = ((((instant == null ? 0 : instant.hashCode()) + 31) * 31) + this.c) * 31;
        DateTimeZone dateTimeZone = this.a;
        return iHashCode + (dateTimeZone != null ? dateTimeZone.hashCode() : 0);
    }
}
