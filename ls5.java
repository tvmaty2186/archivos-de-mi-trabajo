package defpackage;

import java.util.Locale;
import org.joda.time.chrono.LimitChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ls5 extends r42 {
    public final f33 c;
    public final f33 d;
    public final f33 e;
    public final /* synthetic */ LimitChronology f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls5(LimitChronology limitChronology, q22 q22Var, f33 f33Var, f33 f33Var2, f33 f33Var3) {
        super(q22Var, q22Var.getType());
        this.f = limitChronology;
        this.c = f33Var;
        this.d = f33Var2;
        this.e = f33Var3;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long add(long j, int i2) {
        LimitChronology limitChronology = this.f;
        limitChronology.checkLimits(j, null);
        long jAdd = this.b.add(j, i2);
        limitChronology.checkLimits(jAdd, "resulting");
        return jAdd;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long addWrapField(long j, int i2) {
        LimitChronology limitChronology = this.f;
        limitChronology.checkLimits(j, null);
        long jAddWrapField = this.b.addWrapField(j, i2);
        limitChronology.checkLimits(jAddWrapField, "resulting");
        return jAddWrapField;
    }

    @Override // defpackage.q22
    public final int get(long j) {
        this.f.checkLimits(j, null);
        return this.b.get(j);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final String getAsShortText(long j, Locale locale) {
        this.f.checkLimits(j, null);
        return this.b.getAsShortText(j, locale);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final String getAsText(long j, Locale locale) {
        this.f.checkLimits(j, null);
        return this.b.getAsText(j, locale);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getDifference(long j, long j2) {
        LimitChronology limitChronology = this.f;
        limitChronology.checkLimits(j, "minuend");
        limitChronology.checkLimits(j2, "subtrahend");
        return this.b.getDifference(j, j2);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long getDifferenceAsLong(long j, long j2) {
        LimitChronology limitChronology = this.f;
        limitChronology.checkLimits(j, "minuend");
        limitChronology.checkLimits(j2, "subtrahend");
        return this.b.getDifferenceAsLong(j, j2);
    }

    @Override // defpackage.r42, defpackage.q22
    public final f33 getDurationField() {
        return this.c;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getLeapAmount(long j) {
        this.f.checkLimits(j, null);
        return this.b.getLeapAmount(j);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final f33 getLeapDurationField() {
        return this.e;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMaximumShortTextLength(Locale locale) {
        return this.b.getMaximumShortTextLength(locale);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMaximumTextLength(Locale locale) {
        return this.b.getMaximumTextLength(locale);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMaximumValue(long j) {
        this.f.checkLimits(j, null);
        return this.b.getMaximumValue(j);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMinimumValue(long j) {
        this.f.checkLimits(j, null);
        return this.b.getMinimumValue(j);
    }

    @Override // defpackage.r42, defpackage.q22
    public final f33 getRangeDurationField() {
        return this.d;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final boolean isLeap(long j) {
        this.f.checkLimits(j, null);
        return this.b.isLeap(j);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long remainder(long j) {
        LimitChronology limitChronology = this.f;
        limitChronology.checkLimits(j, null);
        long jRemainder = this.b.remainder(j);
        limitChronology.checkLimits(jRemainder, "resulting");
        return jRemainder;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long roundCeiling(long j) {
        LimitChronology limitChronology = this.f;
        limitChronology.checkLimits(j, null);
        long jRoundCeiling = this.b.roundCeiling(j);
        limitChronology.checkLimits(jRoundCeiling, "resulting");
        return jRoundCeiling;
    }

    @Override // defpackage.q22
    public final long roundFloor(long j) {
        LimitChronology limitChronology = this.f;
        limitChronology.checkLimits(j, null);
        long jRoundFloor = this.b.roundFloor(j);
        limitChronology.checkLimits(jRoundFloor, "resulting");
        return jRoundFloor;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long roundHalfCeiling(long j) {
        LimitChronology limitChronology = this.f;
        limitChronology.checkLimits(j, null);
        long jRoundHalfCeiling = this.b.roundHalfCeiling(j);
        limitChronology.checkLimits(jRoundHalfCeiling, "resulting");
        return jRoundHalfCeiling;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long roundHalfEven(long j) {
        LimitChronology limitChronology = this.f;
        limitChronology.checkLimits(j, null);
        long jRoundHalfEven = this.b.roundHalfEven(j);
        limitChronology.checkLimits(jRoundHalfEven, "resulting");
        return jRoundHalfEven;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long roundHalfFloor(long j) {
        LimitChronology limitChronology = this.f;
        limitChronology.checkLimits(j, null);
        long jRoundHalfFloor = this.b.roundHalfFloor(j);
        limitChronology.checkLimits(jRoundHalfFloor, "resulting");
        return jRoundHalfFloor;
    }

    @Override // defpackage.q22
    public final long set(long j, int i2) {
        LimitChronology limitChronology = this.f;
        limitChronology.checkLimits(j, null);
        long j2 = this.b.set(j, i2);
        limitChronology.checkLimits(j2, "resulting");
        return j2;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long add(long j, long j2) {
        LimitChronology limitChronology = this.f;
        limitChronology.checkLimits(j, null);
        long jAdd = this.b.add(j, j2);
        limitChronology.checkLimits(jAdd, "resulting");
        return jAdd;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long set(long j, String str, Locale locale) {
        LimitChronology limitChronology = this.f;
        limitChronology.checkLimits(j, null);
        long j2 = this.b.set(j, str, locale);
        limitChronology.checkLimits(j2, "resulting");
        return j2;
    }
}
