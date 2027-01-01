package com.google.ads.interactivemedia.v3.internal;

import defpackage.zg0;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzql extends AbstractMap implements Serializable, zzpy {
    transient Object[] zza;
    transient Object[] zzb;
    transient int zzc;
    transient int zzd;
    private transient int[] zze;
    private transient int[] zzf;
    private transient int[] zzg;
    private transient int[] zzh;
    private transient int zzi;
    private transient int zzj;
    private transient int[] zzk;
    private transient int[] zzl;
    private transient Set zzm;
    private transient Set zzn;
    private transient Set zzo;
    private transient zzpy zzp;

    private zzql(int i2) {
        int iZzc = zzqm.zzc(2, 1.0d);
        this.zzc = 0;
        this.zza = new Object[2];
        this.zzb = new Object[2];
        this.zze = zzo(iZzc);
        this.zzf = zzo(iZzc);
        this.zzg = zzo(2);
        this.zzh = zzo(2);
        this.zzi = -2;
        this.zzj = -2;
        this.zzk = zzo(2);
        this.zzl = zzo(2);
    }

    public static zzql zzb(int i2) {
        return new zzql(2);
    }

    private static int[] zzo(int i2) {
        int[] iArr = new int[i2];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private static int[] zzp(int[] iArr, int i2) {
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, i2);
        Arrays.fill(iArrCopyOf, length, i2, -1);
        return iArrCopyOf;
    }

    private final void zzq(int i2) {
        int length = this.zzg.length;
        if (length < i2) {
            int iZza = zzqo.zza(length, i2);
            this.zza = Arrays.copyOf(this.zza, iZza);
            this.zzb = Arrays.copyOf(this.zzb, iZza);
            this.zzg = zzp(this.zzg, iZza);
            this.zzh = zzp(this.zzh, iZza);
            this.zzk = zzp(this.zzk, iZza);
            this.zzl = zzp(this.zzl, iZza);
        }
        if (this.zze.length < i2) {
            int iZzc = zzqm.zzc(i2, 1.0d);
            this.zze = zzo(iZzc);
            this.zzf = zzo(iZzc);
            for (int i3 = 0; i3 < this.zzc; i3++) {
                int iZzr = zzr(zzqm.zzb(this.zza[i3]));
                int[] iArr = this.zzg;
                int[] iArr2 = this.zze;
                iArr[i3] = iArr2[iZzr];
                iArr2[iZzr] = i3;
                int iZzr2 = zzr(zzqm.zzb(this.zzb[i3]));
                int[] iArr3 = this.zzh;
                int[] iArr4 = this.zzf;
                iArr3[i3] = iArr4[iZzr2];
                iArr4[iZzr2] = i3;
            }
        }
    }

    private final int zzr(int i2) {
        return (this.zze.length - 1) & i2;
    }

    private final void zzs(int i2, int i3) {
        if (i2 == -2) {
            this.zzi = i3;
        } else {
            this.zzl[i2] = i3;
        }
        if (i3 == -2) {
            this.zzj = i2;
        } else {
            this.zzk[i3] = i2;
        }
    }

    private final void zzt(int i2, int i3) {
        zzpn.zza(i2 != -1);
        int iZzr = zzr(i3);
        int[] iArr = this.zzg;
        int[] iArr2 = this.zze;
        iArr[i2] = iArr2[iZzr];
        iArr2[iZzr] = i2;
    }

    private final void zzu(int i2, int i3) {
        zzpn.zza(i2 != -1);
        int iZzr = zzr(i3);
        int[] iArr = this.zzh;
        int[] iArr2 = this.zzf;
        iArr[i2] = iArr2[iZzr];
        iArr2[iZzr] = i2;
    }

    private final void zzv(int i2, int i3) {
        zzpn.zza(i2 != -1);
        int iZzr = zzr(i3);
        int[] iArr = this.zze;
        int i4 = iArr[iZzr];
        int[] iArr2 = this.zzg;
        if (i4 == i2) {
            iArr[iZzr] = iArr2[i2];
            iArr2[i2] = -1;
            return;
        }
        int i5 = iArr2[i4];
        while (true) {
            int i6 = i4;
            i4 = i5;
            if (i4 == -1) {
                zg0.o("Expected to find entry with key ".concat(String.valueOf(this.zza[i2])));
                return;
            }
            int[] iArr3 = this.zzg;
            if (i4 == i2) {
                iArr3[i6] = iArr3[i2];
                iArr3[i2] = -1;
                return;
            }
            i5 = iArr3[i4];
        }
    }

    private final void zzw(int i2, int i3) {
        zzpn.zza(i2 != -1);
        int iZzr = zzr(i3);
        int[] iArr = this.zzf;
        int i4 = iArr[iZzr];
        int[] iArr2 = this.zzh;
        if (i4 == i2) {
            iArr[iZzr] = iArr2[i2];
            iArr2[i2] = -1;
            return;
        }
        int i5 = iArr2[i4];
        while (true) {
            int i6 = i4;
            i4 = i5;
            if (i4 == -1) {
                zg0.o("Expected to find entry with value ".concat(String.valueOf(this.zzb[i2])));
                return;
            }
            int[] iArr3 = this.zzh;
            if (i4 == i2) {
                iArr3[i6] = iArr3[i2];
                iArr3[i2] = -1;
                return;
            }
            i5 = iArr3[i4];
        }
    }

    private final void zzx(int i2, Object obj, boolean z) {
        zzpn.zza(i2 != -1);
        int iZzb = zzqm.zzb(obj);
        if (zzd(obj, iZzb) != -1) {
            zg0.p("Value already present in map: ".concat(String.valueOf(obj)));
            return;
        }
        zzw(i2, zzqm.zzb(this.zzb[i2]));
        this.zzb[i2] = obj;
        zzu(i2, iZzb);
    }

    private final void zzy(int i2, Object obj, boolean z) {
        zzpn.zza(i2 != -1);
        int iZzc = zzc(obj, zzqm.zzb(obj));
        int i3 = this.zzj;
        if (iZzc != -1) {
            zg0.p("Key already present in map: ".concat(String.valueOf(obj)));
            return;
        }
        if (i3 == i2) {
            i3 = this.zzk[i2];
        } else if (i3 == this.zzc) {
            i3 = iZzc;
        }
        if (i2 == -2) {
            iZzc = this.zzl[-2];
        } else if (this.zzc != -2) {
            iZzc = -2;
        }
        zzs(this.zzk[i2], this.zzl[i2]);
        zzv(i2, zzqm.zzb(this.zza[i2]));
        this.zza[i2] = obj;
        zzt(i2, zzqm.zzb(obj));
        zzs(i3, i2);
        zzs(i2, iZzc);
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    private final void zzz(int i2, int i3, int i4) {
        int i5;
        int[] iArr;
        int i6;
        int[] iArr2;
        zzpn.zza(i2 != -1);
        zzv(i2, i3);
        zzw(i2, i4);
        zzs(this.zzk[i2], this.zzl[i2]);
        int i7 = this.zzc - 1;
        if (i7 != i2) {
            int i8 = this.zzk[i7];
            int i9 = this.zzl[i7];
            zzs(i8, i2);
            zzs(i2, i9);
            Object[] objArr = this.zza;
            Object obj = objArr[i7];
            Object[] objArr2 = this.zzb;
            Object obj2 = objArr2[i7];
            objArr[i2] = obj;
            objArr2[i2] = obj2;
            int iZzr = zzr(zzqm.zzb(obj));
            int[] iArr3 = this.zze;
            int i10 = iArr3[iZzr];
            if (i10 == i7) {
                iArr3[iZzr] = i2;
            } else {
                int i11 = this.zzg[i10];
                while (true) {
                    i5 = i10;
                    i10 = i11;
                    iArr = this.zzg;
                    if (i10 == i7) {
                        break;
                    } else {
                        i11 = iArr[i10];
                    }
                }
                iArr[i5] = i2;
            }
            int[] iArr4 = this.zzg;
            iArr4[i2] = iArr4[i7];
            iArr4[i7] = -1;
            int iZzr2 = zzr(zzqm.zzb(obj2));
            int[] iArr5 = this.zzf;
            int i12 = iArr5[iZzr2];
            if (i12 == i7) {
                iArr5[iZzr2] = i2;
            } else {
                int i13 = this.zzh[i12];
                while (true) {
                    i6 = i12;
                    i12 = i13;
                    iArr2 = this.zzh;
                    if (i12 == i7) {
                        break;
                    } else {
                        i13 = iArr2[i12];
                    }
                }
                iArr2[i6] = i2;
            }
            int[] iArr6 = this.zzh;
            iArr6[i2] = iArr6[i7];
            iArr6[i7] = -1;
        }
        Object[] objArr3 = this.zza;
        int i14 = this.zzc - 1;
        objArr3[i14] = null;
        this.zzb[i14] = null;
        this.zzc = i14;
        this.zzd++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Arrays.fill(this.zza, 0, this.zzc, (Object) null);
        Arrays.fill(this.zzb, 0, this.zzc, (Object) null);
        Arrays.fill(this.zze, -1);
        Arrays.fill(this.zzf, -1);
        Arrays.fill(this.zzg, 0, this.zzc, -1);
        Arrays.fill(this.zzh, 0, this.zzc, -1);
        Arrays.fill(this.zzk, 0, this.zzc, -1);
        Arrays.fill(this.zzl, 0, this.zzc, -1);
        this.zzc = 0;
        this.zzi = -2;
        this.zzj = -2;
        this.zzd++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return zzc(obj, zzqm.zzb(obj)) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        return zzd(obj, zzqm.zzb(obj)) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.zzo;
        if (set != null) {
            return set;
        }
        zzqe zzqeVar = new zzqe(this);
        this.zzo = zzqeVar;
        return zzqeVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        int iZzc = zzc(obj, zzqm.zzb(obj));
        if (iZzc == -1) {
            return null;
        }
        return this.zzb[iZzc];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.zzm;
        if (set != null) {
            return set;
        }
        zzqh zzqhVar = new zzqh(this);
        this.zzm = zzqhVar;
        return zzqhVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        return zzf(obj, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        int iZzb = zzqm.zzb(obj);
        int iZzc = zzc(obj, iZzb);
        if (iZzc == -1) {
            return null;
        }
        Object obj2 = this.zzb[iZzc];
        zzh(iZzc, iZzb);
        return obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.zzc;
    }

    @Override // java.util.AbstractMap, java.util.Map, com.google.ads.interactivemedia.v3.internal.zzpy
    /* JADX INFO: renamed from: zza */
    public final Set values() {
        Set set = this.zzn;
        if (set != null) {
            return set;
        }
        zzqi zzqiVar = new zzqi(this);
        this.zzn = zzqiVar;
        return zzqiVar;
    }

    public final int zzc(Object obj, int i2) {
        return zze(obj, i2, this.zze, this.zzg, this.zza);
    }

    public final int zzd(Object obj, int i2) {
        return zze(obj, i2, this.zzf, this.zzh, this.zzb);
    }

    public final int zze(Object obj, int i2, int[] iArr, int[] iArr2, Object[] objArr) {
        int i3 = iArr[zzr(i2)];
        while (i3 != -1) {
            if (Objects.equals(objArr[i3], obj)) {
                return i3;
            }
            i3 = iArr2[i3];
        }
        return -1;
    }

    public final Object zzf(Object obj, Object obj2, boolean z) {
        int iZzb = zzqm.zzb(obj);
        int iZzc = zzc(obj, iZzb);
        if (iZzc != -1) {
            Object obj3 = this.zzb[iZzc];
            if (Objects.equals(obj3, obj2)) {
                return obj2;
            }
            zzx(iZzc, obj2, false);
            return obj3;
        }
        int iZzb2 = zzqm.zzb(obj2);
        zzpn.zzd(zzd(obj2, iZzb2) == -1, "Value already present: %s", obj2);
        zzq(this.zzc + 1);
        Object[] objArr = this.zza;
        int i2 = this.zzc;
        objArr[i2] = obj;
        this.zzb[i2] = obj2;
        zzt(i2, iZzb);
        zzu(this.zzc, iZzb2);
        zzs(this.zzj, this.zzc);
        zzs(this.zzc, -2);
        this.zzc++;
        this.zzd++;
        return null;
    }

    public final Object zzg(Object obj, Object obj2, boolean z) {
        int iZzb = zzqm.zzb(obj);
        int iZzd = zzd(obj, iZzb);
        if (iZzd != -1) {
            Object obj3 = this.zza[iZzd];
            if (Objects.equals(obj3, obj2)) {
                return obj2;
            }
            zzy(iZzd, obj2, false);
            return obj3;
        }
        int i2 = this.zzj;
        int iZzb2 = zzqm.zzb(obj2);
        zzpn.zzd(zzc(obj2, iZzb2) == -1, "Key already present: %s", obj2);
        zzq(this.zzc + 1);
        Object[] objArr = this.zza;
        int i3 = this.zzc;
        objArr[i3] = obj2;
        this.zzb[i3] = obj;
        zzt(i3, iZzb2);
        zzu(this.zzc, iZzb);
        int i4 = i2 == -2 ? this.zzi : this.zzl[i2];
        zzs(i2, this.zzc);
        zzs(this.zzc, i4);
        this.zzc++;
        this.zzd++;
        return null;
    }

    public final void zzh(int i2, int i3) {
        zzz(i2, i3, zzqm.zzb(this.zzb[i2]));
    }

    public final void zzi(int i2, int i3) {
        zzz(i2, zzqm.zzb(this.zza[i2]), i3);
    }

    public final zzpy zzj() {
        zzpy zzpyVar = this.zzp;
        if (zzpyVar != null) {
            return zzpyVar;
        }
        zzqf zzqfVar = new zzqf(this);
        this.zzp = zzqfVar;
        return zzqfVar;
    }

    public final /* synthetic */ void zzk(int i2, Object obj, boolean z) {
        zzx(i2, obj, false);
    }

    public final /* synthetic */ void zzl(int i2, Object obj, boolean z) {
        zzy(i2, obj, false);
    }

    public final /* synthetic */ int zzm() {
        return this.zzi;
    }

    public final /* synthetic */ int[] zzn() {
        return this.zzl;
    }
}
