package org.joda.time.tz;

import defpackage.tx0;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class CachedDateTimeZone extends DateTimeZone {
    private static final int cInfoCacheMask;
    private static final long serialVersionUID = 5472298452022250685L;
    private final transient tx0[] iInfoCache;
    private final DateTimeZone iZone;

    static {
        Integer integer;
        int i2;
        try {
            integer = Integer.getInteger("org.joda.time.tz.CachedDateTimeZone.size");
        } catch (SecurityException unused) {
            integer = null;
        }
        if (integer == null) {
            i2 = 512;
        } else {
            int i3 = 0;
            for (int iIntValue = integer.intValue() - 1; iIntValue > 0; iIntValue >>= 1) {
                i3++;
            }
            i2 = 1 << i3;
        }
        cInfoCacheMask = i2 - 1;
    }

    private CachedDateTimeZone(DateTimeZone dateTimeZone) {
        super(dateTimeZone.getID());
        this.iInfoCache = new tx0[cInfoCacheMask + 1];
        this.iZone = dateTimeZone;
    }

    private tx0 createInfo(long j) {
        long j2 = j & (-4294967296L);
        tx0 tx0Var = new tx0(this.iZone, j2);
        long j3 = 4294967295L | j2;
        tx0 tx0Var2 = tx0Var;
        while (true) {
            long jNextTransition = this.iZone.nextTransition(j2);
            if (jNextTransition == j2 || jNextTransition > j3) {
                break;
            }
            tx0 tx0Var3 = new tx0(this.iZone, jNextTransition);
            tx0Var2.c = tx0Var3;
            tx0Var2 = tx0Var3;
            j2 = jNextTransition;
        }
        return tx0Var;
    }

    public static CachedDateTimeZone forZone(DateTimeZone dateTimeZone) {
        return dateTimeZone instanceof CachedDateTimeZone ? (CachedDateTimeZone) dateTimeZone : new CachedDateTimeZone(dateTimeZone);
    }

    private tx0 getInfo(long j) {
        int i2 = (int) (j >> 32);
        tx0[] tx0VarArr = this.iInfoCache;
        int i3 = cInfoCacheMask & i2;
        tx0 tx0Var = tx0VarArr[i3];
        if (tx0Var != null && ((int) (tx0Var.a >> 32)) == i2) {
            return tx0Var;
        }
        tx0 tx0VarCreateInfo = createInfo(j);
        tx0VarArr[i3] = tx0VarCreateInfo;
        return tx0VarCreateInfo;
    }

    @Override // org.joda.time.DateTimeZone
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CachedDateTimeZone) {
            return this.iZone.equals(((CachedDateTimeZone) obj).iZone);
        }
        return false;
    }

    @Override // org.joda.time.DateTimeZone
    public String getNameKey(long j) {
        return getInfo(j).a(j);
    }

    @Override // org.joda.time.DateTimeZone
    public int getOffset(long j) {
        return getInfo(j).b(j);
    }

    @Override // org.joda.time.DateTimeZone
    public int getStandardOffset(long j) {
        return getInfo(j).c(j);
    }

    public DateTimeZone getUncachedZone() {
        return this.iZone;
    }

    @Override // org.joda.time.DateTimeZone
    public int hashCode() {
        return this.iZone.hashCode();
    }

    @Override // org.joda.time.DateTimeZone
    public boolean isFixed() {
        return this.iZone.isFixed();
    }

    @Override // org.joda.time.DateTimeZone
    public long nextTransition(long j) {
        return this.iZone.nextTransition(j);
    }

    @Override // org.joda.time.DateTimeZone
    public long previousTransition(long j) {
        return this.iZone.previousTransition(j);
    }
}
