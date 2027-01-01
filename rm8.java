package defpackage;

import org.joda.time.DateTimeFieldType;
import org.joda.time.Instant;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public interface rm8 extends Comparable {
    int get(DateTimeFieldType dateTimeFieldType);

    r61 getChronology();

    long getMillis();

    boolean isBefore(rm8 rm8Var);

    Instant toInstant();
}
