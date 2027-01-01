package org.joda.time.base;

import defpackage.j32;
import defpackage.m0;
import defpackage.mz4;
import defpackage.r61;
import defpackage.x72;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.DateTimeZone;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class BaseDateTime extends m0 implements Serializable {
    private static final long serialVersionUID = -6728882245981L;
    private volatile r61 iChronology;
    private volatile long iMillis;

    public BaseDateTime(int i2, int i3, int i4, int i5, int i6, int i7, int i8, r61 r61Var) {
        this.iChronology = checkChronology(r61Var);
        this.iMillis = checkInstant(this.iChronology.getDateTimeMillis(i2, i3, i4, i5, i6, i7, i8), this.iChronology);
        adjustForMinMax();
    }

    private void adjustForMinMax() {
        if (this.iMillis == Long.MIN_VALUE || this.iMillis == Long.MAX_VALUE) {
            this.iChronology = this.iChronology.withUTC();
        }
    }

    public r61 checkChronology(r61 r61Var) {
        AtomicReference atomicReference = j32.a;
        return r61Var == null ? ISOChronology.getInstance() : r61Var;
    }

    @Override // defpackage.rm8
    public r61 getChronology() {
        return this.iChronology;
    }

    @Override // defpackage.rm8
    public long getMillis() {
        return this.iMillis;
    }

    public void setChronology(r61 r61Var) {
        this.iChronology = checkChronology(r61Var);
    }

    public void setMillis(long j) {
        this.iMillis = checkInstant(j, this.iChronology);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseDateTime() {
        this(System.currentTimeMillis(), ISOChronology.getInstance());
        AtomicReference atomicReference = j32.a;
    }

    public BaseDateTime(long j, r61 r61Var) {
        this.iChronology = checkChronology(r61Var);
        this.iMillis = checkInstant(j, this.iChronology);
        adjustForMinMax();
    }

    public BaseDateTime(Object obj, r61 r61Var) {
        mz4 mz4VarE = x72.d().e(obj);
        this.iChronology = checkChronology(mz4VarE.b(obj, r61Var));
        this.iMillis = checkInstant(mz4VarE.j(obj, r61Var), this.iChronology);
        adjustForMinMax();
    }

    public BaseDateTime(Object obj, DateTimeZone dateTimeZone) {
        mz4 mz4VarE = x72.d().e(obj);
        r61 r61VarCheckChronology = checkChronology(mz4VarE.a(obj, dateTimeZone));
        this.iChronology = r61VarCheckChronology;
        this.iMillis = checkInstant(mz4VarE.j(obj, r61VarCheckChronology), r61VarCheckChronology);
        adjustForMinMax();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseDateTime(DateTimeZone dateTimeZone) {
        this(System.currentTimeMillis(), ISOChronology.getInstance(dateTimeZone));
        AtomicReference atomicReference = j32.a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseDateTime(r61 r61Var) {
        this(System.currentTimeMillis(), r61Var);
        AtomicReference atomicReference = j32.a;
    }

    public BaseDateTime(long j) {
        this(j, ISOChronology.getInstance());
    }

    public BaseDateTime(long j, DateTimeZone dateTimeZone) {
        this(j, ISOChronology.getInstance(dateTimeZone));
    }

    public BaseDateTime(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this(i2, i3, i4, i5, i6, i7, i8, ISOChronology.getInstance());
    }

    public BaseDateTime(int i2, int i3, int i4, int i5, int i6, int i7, int i8, DateTimeZone dateTimeZone) {
        this(i2, i3, i4, i5, i6, i7, i8, ISOChronology.getInstance(dateTimeZone));
    }

    public long checkInstant(long j, r61 r61Var) {
        return j;
    }
}
