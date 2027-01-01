package org.joda.time.base;

import defpackage.h2;
import defpackage.j32;
import defpackage.nl7;
import defpackage.r22;
import defpackage.r61;
import defpackage.x72;
import java.io.Serializable;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.format.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class BasePartial extends h2 implements Serializable {
    private static final long serialVersionUID = 2353678632973660L;
    private final r61 iChronology;
    private final int[] iValues;

    public BasePartial(Object obj, r61 r61Var) {
        nl7 nl7VarF = x72.d().f(obj);
        r61 r61VarB = nl7VarF.b(obj, r61Var);
        AtomicReference atomicReference = j32.a;
        r61VarB = r61VarB == null ? ISOChronology.getInstance() : r61VarB;
        this.iChronology = r61VarB.withUTC();
        this.iValues = nl7VarF.d(this, obj, r61VarB);
    }

    @Override // defpackage.xm8
    public r61 getChronology() {
        return this.iChronology;
    }

    @Override // defpackage.xm8
    public int getValue(int i2) {
        return this.iValues[i2];
    }

    @Override // defpackage.h2
    public int[] getValues() {
        return (int[]) this.iValues.clone();
    }

    public void setValue(int i2, int i3) {
        int[] iArr = getField(i2).set(this, i2, this.iValues, i3);
        int[] iArr2 = this.iValues;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
    }

    public void setValues(int[] iArr) {
        getChronology().validate(this, iArr);
        int[] iArr2 = this.iValues;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
    }

    @Override // defpackage.xm8
    public abstract /* synthetic */ int size();

    public String toString(String str, Locale locale) throws IllegalArgumentException {
        return str == null ? toString() : a.a(str).i(locale).e(this);
    }

    public String toString(String str) {
        if (str == null) {
            return toString();
        }
        return a.a(str).e(this);
    }

    public BasePartial(long j, r61 r61Var) {
        AtomicReference atomicReference = j32.a;
        r61Var = r61Var == null ? ISOChronology.getInstance() : r61Var;
        this.iChronology = r61Var.withUTC();
        this.iValues = r61Var.get(this, j);
    }

    public BasePartial(Object obj, r61 r61Var, r22 r22Var) {
        nl7 nl7VarF = x72.d().f(obj);
        r61 r61VarB = nl7VarF.b(obj, r61Var);
        AtomicReference atomicReference = j32.a;
        r61VarB = r61VarB == null ? ISOChronology.getInstance() : r61VarB;
        this.iChronology = r61VarB.withUTC();
        this.iValues = nl7VarF.g(this, obj, r61VarB, r22Var);
    }

    public BasePartial(BasePartial basePartial, r61 r61Var) {
        this.iChronology = r61Var.withUTC();
        this.iValues = basePartial.iValues;
    }

    public BasePartial(BasePartial basePartial, int[] iArr) {
        this.iChronology = basePartial.iChronology;
        this.iValues = iArr;
    }

    public BasePartial(int[] iArr, r61 r61Var) {
        AtomicReference atomicReference = j32.a;
        r61Var = r61Var == null ? ISOChronology.getInstance() : r61Var;
        this.iChronology = r61Var.withUTC();
        r61Var.validate(this, iArr);
        this.iValues = iArr;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BasePartial() {
        this(System.currentTimeMillis(), (r61) null);
        AtomicReference atomicReference = j32.a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BasePartial(r61 r61Var) {
        this(System.currentTimeMillis(), r61Var);
        AtomicReference atomicReference = j32.a;
    }

    public BasePartial(long j) {
        this(j, (r61) null);
    }
}
