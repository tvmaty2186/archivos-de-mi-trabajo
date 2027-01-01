package com.google.ads.interactivemedia.v3.internal;

import defpackage.dac;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzagj {
    private static final ThreadLocal zza = new dac(zzagi.zza);
    private int zzb = 17;

    public static Set zza() {
        return (Set) zza.get();
    }

    public static int zzb(Object obj, String... strArr) {
        Objects.requireNonNull(obj, "object");
        zzagj zzagjVar = new zzagj();
        Class<?> superclass = obj.getClass();
        zze(obj, superclass, zzagjVar, false, strArr);
        while (superclass.getSuperclass() != null) {
            superclass = superclass.getSuperclass();
            zze(obj, superclass, zzagjVar, false, strArr);
        }
        return zzagjVar.zzb;
    }

    private static void zze(Object obj, Class cls, zzagj zzagjVar, boolean z, String[] strArr) {
        Set setZza = zza();
        if (setZza == null || !setZza.contains(new zzagl(obj))) {
            try {
                zza().add(new zzagl(obj));
                Field[] declaredFields = cls.getDeclaredFields();
                Comparator comparatorComparing = Comparator.comparing(zzagh.zza);
                if (declaredFields != null) {
                    Arrays.sort(declaredFields, comparatorComparing);
                }
                AccessibleObject.setAccessible(declaredFields, true);
                for (Field field : declaredFields) {
                    if (!zzagb.zza(strArr, field.getName()) && !field.getName().contains("$") && !Modifier.isTransient(field.getModifiers()) && !Modifier.isStatic(field.getModifiers()) && !field.isAnnotationPresent(zzagk.class)) {
                        zzagjVar.zzd(zzagm.zza(field, obj));
                    }
                }
            } finally {
                zzf(obj);
            }
        }
    }

    private static void zzf(Object obj) {
        Set setZza = zza();
        setZza.remove(new zzagl(obj));
        if (setZza.isEmpty()) {
            zza.remove();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzagj) && this.zzb == ((zzagj) obj).zzb;
    }

    public final int hashCode() {
        return this.zzb;
    }

    public final zzagj zzc(long j) {
        this.zzb = (this.zzb * 37) + ((int) (j ^ (j >> 32)));
        return this;
    }

    public final zzagj zzd(Object obj) {
        if (obj == null) {
            this.zzb *= 37;
            return this;
        }
        if (!zzagc.zza(obj)) {
            this.zzb = obj.hashCode() + (this.zzb * 37);
            return this;
        }
        int i2 = 0;
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length = jArr.length;
            while (i2 < length) {
                zzc(jArr[i2]);
                i2++;
            }
        } else if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length2 = iArr.length;
            while (i2 < length2) {
                this.zzb = (this.zzb * 37) + iArr[i2];
                i2++;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length3 = sArr.length;
            while (i2 < length3) {
                this.zzb = (this.zzb * 37) + sArr[i2];
                i2++;
            }
        } else if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            int length4 = cArr.length;
            while (i2 < length4) {
                this.zzb = (this.zzb * 37) + cArr[i2];
                i2++;
            }
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length5 = bArr.length;
            while (i2 < length5) {
                this.zzb = (this.zzb * 37) + bArr[i2];
                i2++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length6 = dArr.length;
            while (i2 < length6) {
                zzc(Double.doubleToLongBits(dArr[i2]));
                i2++;
            }
        } else if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            int length7 = fArr.length;
            while (i2 < length7) {
                this.zzb = Float.floatToIntBits(fArr[i2]) + (this.zzb * 37);
                i2++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length8 = zArr.length;
            while (i2 < length8) {
                this.zzb = (this.zzb * 37) + (!zArr[i2] ? 1 : 0);
                i2++;
            }
        } else {
            Object[] objArr = (Object[]) obj;
            int length9 = objArr.length;
            while (i2 < length9) {
                zzd(objArr[i2]);
                i2++;
            }
        }
        return this;
    }
}
