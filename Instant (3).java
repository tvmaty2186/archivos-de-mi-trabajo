package org.joda.time;

import defpackage.fq4;
import defpackage.j32;
import defpackage.pm8;
import defpackage.r22;
import defpackage.r61;
import defpackage.x72;
import defpackage.y0;
import defpackage.yk7;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.convert.FromString;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class Instant extends y0 implements Serializable {
    public static final Instant EPOCH = new Instant(0);
    private static final long serialVersionUID = 3299096530934209741L;
    private final long iMillis;

    public Instant(Object obj) {
        this.iMillis = x72.d().e(obj).j(obj, ISOChronology.getInstanceUTC());
    }

    public static Instant now() {
        return new Instant();
    }

    public static Instant ofEpochMilli(long j) {
        return new Instant(j);
    }

    public static Instant ofEpochSecond(long j) {
        return new Instant(yk7.W(1000, j));
    }

    public static Instant parse(String str, r22 r22Var) {
        return r22Var.a(str).toInstant();
    }

    @Override // defpackage.rm8
    public r61 getChronology() {
        return ISOChronology.getInstanceUTC();
    }

    @Override // defpackage.rm8
    public long getMillis() {
        return this.iMillis;
    }

    public Instant minus(long j) {
        return withDurationAdded(j, -1);
    }

    public Instant plus(long j) {
        return withDurationAdded(j, 1);
    }

    @Override // defpackage.y0, defpackage.om8
    public DateTime toDateTime() {
        return new DateTime(getMillis(), ISOChronology.getInstance());
    }

    @Override // defpackage.y0
    @Deprecated
    public DateTime toDateTimeISO() {
        return toDateTime();
    }

    @Override // defpackage.y0
    public MutableDateTime toMutableDateTime() {
        return new MutableDateTime(getMillis(), ISOChronology.getInstance());
    }

    @Override // defpackage.y0
    @Deprecated
    public MutableDateTime toMutableDateTimeISO() {
        return toMutableDateTime();
    }

    public Instant withDurationAdded(long j, int i2) {
        return (j == 0 || i2 == 0) ? this : withMillis(getChronology().add(getMillis(), j, i2));
    }

    public Instant withMillis(long j) {
        return j == this.iMillis ? this : new Instant(j);
    }

    public Instant minus(pm8 pm8Var) {
        return withDurationAdded(pm8Var, -1);
    }

    public Instant plus(pm8 pm8Var) {
        return withDurationAdded(pm8Var, 1);
    }

    @FromString
    public static Instant parse(String str) {
        return parse(str, fq4.e0);
    }

    @Override // defpackage.y0, defpackage.rm8
    public Instant toInstant() {
        return this;
    }

    public Instant(long j) {
        this.iMillis = j;
    }

    public Instant() {
        AtomicReference atomicReference = j32.a;
        this.iMillis = System.currentTimeMillis();
    }

    public Instant withDurationAdded(pm8 pm8Var, int i2) {
        return (pm8Var == null || i2 == 0) ? this : withDurationAdded(pm8Var.getMillis(), i2);
    }
}
