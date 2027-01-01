package com.google.android.gms.internal.ads;

import defpackage.zg0;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zziei extends zziee {
    private final Object zza;

    public zziei(Boolean bool) {
        Objects.requireNonNull(bool);
        this.zza = bool;
    }

    private static int zzl(double d) {
        long j;
        long j2 = (long) d;
        if (d == j2) {
            j = (j2 >>> 32) ^ j2;
        } else {
            long jDoubleToLongBits = Double.doubleToLongBits(d);
            j = jDoubleToLongBits ^ (jDoubleToLongBits >>> 32);
        }
        return (int) j;
    }

    private static boolean zzm(zziei zzieiVar) {
        Object obj = zzieiVar.zza;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zziei.class != obj.getClass()) {
            return false;
        }
        zziei zzieiVar = (zziei) obj;
        Object obj2 = this.zza;
        if (obj2 == null) {
            return zzieiVar.zza == null;
        }
        if (zzm(this) && zzm(zzieiVar)) {
            if ((obj2 instanceof BigInteger) || (zzieiVar.zza instanceof BigInteger)) {
                return zzk().equals(zzieiVar.zzk());
            }
            return zzh().longValue() == zzieiVar.zzh().longValue();
        }
        if (obj2 instanceof Number) {
            Object obj3 = zzieiVar.zza;
            if (obj3 instanceof Number) {
                if ((obj2 instanceof BigDecimal) && (obj3 instanceof BigDecimal)) {
                    return zzj().compareTo(zzieiVar.zzj()) == 0;
                }
                double dZzi = zzi();
                double dZzi2 = zzieiVar.zzi();
                if (dZzi != dZzi2) {
                    return Double.isNaN(dZzi) && Double.isNaN(dZzi2);
                }
                return true;
            }
        }
        return obj2.equals(zzieiVar.zza);
    }

    public final int hashCode() {
        Object obj = this.zza;
        if (obj == null) {
            return 31;
        }
        if (zzm(this)) {
            return zzl(zzh().doubleValue());
        }
        return obj instanceof Number ? zzl(zzh().doubleValue()) : obj.hashCode();
    }

    public final boolean zza() {
        return this.zza instanceof Boolean;
    }

    public final boolean zzb() {
        Object obj = this.zza;
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(zzd());
    }

    public final boolean zzc() {
        return this.zza instanceof Number;
    }

    @Override // com.google.android.gms.internal.ads.zziee
    public final String zzd() {
        Object obj = this.zza;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Number) {
            return zzh().toString();
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).toString();
        }
        zg0.o("Unexpected value type: ".concat(String.valueOf(obj.getClass())));
        return null;
    }

    public final Number zzh() {
        Object obj = this.zza;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new zziem((String) obj);
        }
        zg0.v("Primitive is neither a number nor a string");
        return null;
    }

    public final double zzi() {
        return this.zza instanceof Number ? zzh().doubleValue() : Double.parseDouble(zzd());
    }

    public final BigDecimal zzj() {
        Object obj = this.zza;
        return obj instanceof BigDecimal ? (BigDecimal) obj : zzieu.zza(zzd());
    }

    public final BigInteger zzk() {
        Object obj = this.zza;
        if (obj instanceof BigInteger) {
            return (BigInteger) obj;
        }
        return zzm(this) ? BigInteger.valueOf(zzh().longValue()) : zzieu.zzb(zzd());
    }

    public zziei(Number number) {
        Objects.requireNonNull(number);
        this.zza = number;
    }

    public zziei(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }
}
