package com.google.ads.interactivemedia.v3.internal;

import defpackage.dac;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzagf {
    private static final ThreadLocal zza = new dac(zzage.zza);
    private boolean zzb = true;
    private final List zzc;
    private String[] zzd;

    public zzagf() {
        ArrayList arrayList = new ArrayList(1);
        this.zzc = arrayList;
        arrayList.add(String.class);
    }

    public static zzago zza(Object obj, Object obj2) {
        return zzagn.zza(new zzagl(obj), new zzagl(obj2));
    }

    public static Set zzb() {
        return (Set) zza.get();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    /* JADX WARN: Code duplicated, block: B:19:0x0036  */
    public static boolean zzc(Object obj, Object obj2, boolean z, Class cls, boolean z2, String... strArr) {
        Class<?> superclass;
        if (obj == obj2) {
            return true;
        }
        zzagf zzagfVar = new zzagf();
        zzagfVar.zzd = strArr;
        if (zzagfVar.zzb && obj != obj2) {
            Class<?> cls2 = obj.getClass();
            Class<?> cls3 = obj2.getClass();
            if (cls2.isInstance(obj2)) {
                if (cls3.isInstance(obj)) {
                    superclass = cls2;
                } else {
                    superclass = cls3;
                }
            } else if (!cls3.isInstance(obj)) {
                zzagfVar.zzb = false;
            } else if (cls2.isInstance(obj2)) {
                superclass = cls3;
            } else {
                superclass = cls2;
            }
            try {
                if (superclass.isArray()) {
                    zzagfVar.zzf(obj, obj2);
                } else {
                    List list = zzagfVar.zzc;
                    if (list.contains(cls2) || list.contains(cls3)) {
                        zzagfVar.zzb = obj.equals(obj2);
                    } else {
                        zzagfVar.zzh(obj, obj2, superclass);
                        while (superclass.getSuperclass() != null) {
                            superclass = superclass.getSuperclass();
                            zzagfVar.zzh(obj, obj2, superclass);
                        }
                    }
                }
            } catch (IllegalArgumentException unused) {
                zzagfVar.zzb = false;
            }
        }
        return zzagfVar.zzb;
    }

    private static void zzg(Object obj, Object obj2) {
        Set setZzb = zzb();
        setZzb.remove(zza(obj, obj2));
        if (setZzb.isEmpty()) {
            zza.remove();
        }
    }

    private final void zzh(Object obj, Object obj2, Class cls) {
        Set setZzb = zzb();
        zzago zzagoVarZza = zza(obj, obj2);
        zzagn zzagnVar = (zzagn) zzagoVarZza;
        zzagn zzagnVarZza = zzagn.zza((zzagl) zzagnVar.zzb, (zzagl) zzagnVar.zza);
        if (setZzb == null || !(setZzb.contains(zzagoVarZza) || setZzb.contains(zzagnVarZza))) {
            try {
                zzb().add(zza(obj, obj2));
                Field[] declaredFields = cls.getDeclaredFields();
                AccessibleObject.setAccessible(declaredFields, true);
                for (int i2 = 0; i2 < declaredFields.length && this.zzb; i2++) {
                    Field field = declaredFields[i2];
                    if (!zzagb.zza(this.zzd, field.getName()) && !field.getName().contains("$") && !Modifier.isTransient(field.getModifiers()) && !Modifier.isStatic(field.getModifiers()) && !field.isAnnotationPresent(zzagg.class)) {
                        zzf(zzagm.zza(field, obj), zzagm.zza(field, obj2));
                    }
                }
                zzg(obj, obj2);
            } catch (Throwable th) {
                zzg(obj, obj2);
                throw th;
            }
        }
    }

    public final zzagf zzd(int i2, int i3) {
        if (this.zzb) {
            this.zzb = i2 == i3;
        }
        return this;
    }

    public final zzagf zze(long j, long j2) {
        if (this.zzb) {
            this.zzb = j == j2;
        }
        return this;
    }

    public final zzagf zzf(Object obj, Object obj2) {
        if (this.zzb && obj != obj2) {
            int i2 = 0;
            if (obj == null || obj2 == null) {
                this.zzb = false;
            } else {
                if (!obj.getClass().isArray()) {
                    this.zzb = obj.equals(obj2);
                    return this;
                }
                if (obj.getClass() != obj2.getClass()) {
                    this.zzb = false;
                    return this;
                }
                if (obj instanceof long[]) {
                    long[] jArr = (long[]) obj;
                    long[] jArr2 = (long[]) obj2;
                    if (this.zzb && jArr != jArr2) {
                        if (jArr.length != jArr2.length) {
                            this.zzb = false;
                            return this;
                        }
                        while (i2 < jArr.length && this.zzb) {
                            zze(jArr[i2], jArr2[i2]);
                            i2++;
                        }
                    }
                } else if (obj instanceof int[]) {
                    int[] iArr = (int[]) obj;
                    int[] iArr2 = (int[]) obj2;
                    if (this.zzb && iArr != iArr2) {
                        if (iArr.length != iArr2.length) {
                            this.zzb = false;
                            return this;
                        }
                        while (i2 < iArr.length && this.zzb) {
                            zzd(iArr[i2], iArr2[i2]);
                            i2++;
                        }
                    }
                } else if (obj instanceof short[]) {
                    short[] sArr = (short[]) obj;
                    short[] sArr2 = (short[]) obj2;
                    if (this.zzb && sArr != sArr2) {
                        if (sArr.length != sArr2.length) {
                            this.zzb = false;
                            return this;
                        }
                        for (int i3 = 0; i3 < sArr.length && this.zzb; i3++) {
                            this.zzb = sArr[i3] == sArr2[i3];
                        }
                    }
                } else if (obj instanceof char[]) {
                    char[] cArr = (char[]) obj;
                    char[] cArr2 = (char[]) obj2;
                    if (this.zzb && cArr != cArr2) {
                        if (cArr.length != cArr2.length) {
                            this.zzb = false;
                            return this;
                        }
                        for (int i4 = 0; i4 < cArr.length && this.zzb; i4++) {
                            this.zzb = cArr[i4] == cArr2[i4];
                        }
                    }
                } else if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    byte[] bArr2 = (byte[]) obj2;
                    if (this.zzb && bArr != bArr2) {
                        if (bArr.length != bArr2.length) {
                            this.zzb = false;
                            return this;
                        }
                        for (int i5 = 0; i5 < bArr.length && this.zzb; i5++) {
                            this.zzb = bArr[i5] == bArr2[i5];
                        }
                    }
                } else if (obj instanceof double[]) {
                    double[] dArr = (double[]) obj;
                    double[] dArr2 = (double[]) obj2;
                    if (this.zzb && dArr != dArr2) {
                        if (dArr.length != dArr2.length) {
                            this.zzb = false;
                            return this;
                        }
                        while (i2 < dArr.length && this.zzb) {
                            zze(Double.doubleToLongBits(dArr[i2]), Double.doubleToLongBits(dArr2[i2]));
                            i2++;
                        }
                    }
                } else if (obj instanceof float[]) {
                    float[] fArr = (float[]) obj;
                    float[] fArr2 = (float[]) obj2;
                    if (this.zzb && fArr != fArr2) {
                        if (fArr.length != fArr2.length) {
                            this.zzb = false;
                            return this;
                        }
                        while (i2 < fArr.length && this.zzb) {
                            zzd(Float.floatToIntBits(fArr[i2]), Float.floatToIntBits(fArr2[i2]));
                            i2++;
                        }
                    }
                } else if (obj instanceof boolean[]) {
                    boolean[] zArr = (boolean[]) obj;
                    boolean[] zArr2 = (boolean[]) obj2;
                    if (this.zzb && zArr != zArr2) {
                        if (zArr.length != zArr2.length) {
                            this.zzb = false;
                            return this;
                        }
                        for (int i6 = 0; i6 < zArr.length && this.zzb; i6++) {
                            this.zzb = zArr[i6] == zArr2[i6];
                        }
                    }
                } else {
                    Object[] objArr = (Object[]) obj;
                    Object[] objArr2 = (Object[]) obj2;
                    if (this.zzb && objArr != objArr2) {
                        if (objArr.length != objArr2.length) {
                            this.zzb = false;
                            return this;
                        }
                        while (i2 < objArr.length && this.zzb) {
                            zzf(objArr[i2], objArr2[i2]);
                            i2++;
                        }
                    }
                }
            }
        }
        return this;
    }
}
