package com.google.android.gms.internal.ads;

import defpackage.cp;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzije extends AbstractMap {
    private volatile zzijd zzd;
    private boolean zzc = false;
    private Object[] zza = null;
    private int zzb = 0;
    private volatile boolean zze = true;

    private final void zzh(int i2) {
        int length;
        Object[] objArr = this.zza;
        if (objArr == null || (length = objArr.length) == 0) {
            this.zza = new Object[Math.max(16, i2)];
            return;
        }
        if (i2 > length) {
            if (!this.zze) {
                zzd();
                if (i2 <= this.zza.length) {
                    return;
                }
            }
            Object[] objArr2 = this.zza;
            int length2 = objArr2.length;
            int i3 = length2 + (length2 >> 1);
            if (i3 - i2 >= 0) {
                i2 = i3;
            }
            if ((-2147483639) + i2 > 0) {
                i2 = 2147483639;
            }
            this.zza = Arrays.copyOf(objArr2, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0045 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:8:0x000a, B:10:0x000e, B:14:0x0012, B:16:0x0017, B:18:0x0019, B:19:0x0020, B:21:0x0024, B:23:0x002c, B:25:0x0040, B:27:0x004b, B:26:0x0045, B:29:0x0050, B:30:0x0059, B:31:0x005b), top: B:36:0x000a }] */
    /* JADX INFO: renamed from: zzi, reason: merged with bridge method [inline-methods] */
    public final void zzd() {
        int i2;
        if (this.zzc || this.zze) {
            return;
        }
        synchronized (this) {
            try {
                if (this.zze) {
                    return;
                }
                int i3 = this.zzb;
                if (i3 <= 1) {
                    return;
                }
                int i4 = 0;
                Arrays.sort(this.zza, 0, i3);
                int i5 = 0;
                while (true) {
                    i2 = this.zzb;
                    if (i4 >= i2) {
                        break;
                    }
                    Object[] objArr = this.zza;
                    zzijb zzijbVar = (zzijb) objArr[i4];
                    if (i5 > 0) {
                        int i6 = i5 - 1;
                        if (((zzijb) objArr[i6]).zza().equals(zzijbVar.zza())) {
                            this.zza[i6] = zzijbVar;
                        } else {
                            this.zza[i5] = zzijbVar;
                            i5++;
                        }
                    } else {
                        this.zza[i5] = zzijbVar;
                        i5++;
                    }
                    i4++;
                }
                if (i5 < i2) {
                    this.zzb = i5;
                    Object[] objArr2 = this.zza;
                    Arrays.fill(objArr2, i5, objArr2.length, (Object) null);
                }
                this.zze = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final int zzj(zzigq zzigqVar) {
        int i2 = this.zzb - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            int iCompareTo = ((zzijb) this.zza[i4]).zza().compareTo(zzigqVar);
            if (iCompareTo < 0) {
                i3 = i4 + 1;
            } else {
                if (iCompareTo <= 0) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzk, reason: merged with bridge method [inline-methods] */
    public final void zze() {
        if (this.zzc) {
            cp.g();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        zze();
        if (this.zzb != 0) {
            this.zza = null;
            this.zzb = 0;
            this.zze = true;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        zzd();
        return zzj((zzigq) obj) >= 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        zzd();
        if (this.zzd == null) {
            this.zzd = new zzijd(this, null);
        }
        return this.zzd;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzije)) {
            return super.equals(obj);
        }
        zzije zzijeVar = (zzije) obj;
        zzd();
        int i2 = this.zzb;
        zzijeVar.zzd();
        if (i2 != zzijeVar.zzb) {
            return false;
        }
        Object[] objArr = this.zza;
        Object[] objArr2 = zzijeVar.zza;
        for (int i3 = 0; i3 < i2; i3++) {
            if (!objArr[i3].equals(objArr2[i3])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        zzd();
        int iZzj = zzj((zzigq) obj);
        if (iZzj >= 0) {
            return ((zzijb) this.zza[iZzj]).getValue();
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        zzd();
        int i2 = this.zzb;
        int iHashCode = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            iHashCode += this.zza[i3].hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return this.zzb == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        zzc((zzigq) obj, obj2);
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        zze();
        boolean z = map instanceof zzije;
        int i2 = this.zzb;
        if (!z) {
            zzh(map.size() + i2);
            for (Map.Entry entry : map.entrySet()) {
                zzc((zzigq) entry.getKey(), entry.getValue());
            }
            return;
        }
        zzije zzijeVar = (zzije) map;
        zzh(i2 + zzijeVar.zzb);
        int i3 = this.zzb;
        int i4 = zzijeVar.zzb + i3;
        for (int i5 = i3; i5 < i4; i5++) {
            zzijb zzijbVar = (zzijb) zzijeVar.zza[i5 - i3];
            zzc(zzijbVar.zza(), zzijbVar.getValue());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        zze();
        zzd();
        int iZzj = zzj((zzigq) obj);
        if (iZzj < 0) {
            return null;
        }
        Object value = ((zzijb) this.zza[iZzj]).getValue();
        Object[] objArr = this.zza;
        System.arraycopy(objArr, iZzj + 1, objArr, iZzj, (this.zzb - iZzj) - 1);
        Object[] objArr2 = this.zza;
        int i2 = this.zzb - 1;
        this.zzb = i2;
        objArr2[i2] = null;
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        zzd();
        return this.zzb;
    }

    public final void zza() {
        if (this.zzc) {
            return;
        }
        zzd();
        if (this.zza != null) {
            for (int i2 = 0; i2 < this.zzb; i2++) {
                zzijb zzijbVar = (zzijb) this.zza[i2];
                if (zzijbVar.zza().zzd()) {
                    zzijbVar.setValue(Collections.unmodifiableList((List) zzijbVar.getValue()));
                }
            }
        }
        this.zzc = true;
    }

    public final Map.Entry zzb(int i2) {
        zzd();
        if (i2 < this.zzb) {
            return (zzijb) this.zza[i2];
        }
        throw new ArrayIndexOutOfBoundsException(i2);
    }

    public final Object zzc(zzigq zzigqVar, Object obj) {
        zze();
        Objects.requireNonNull(zzigqVar);
        boolean z = this.zze;
        int i2 = this.zzb;
        if (i2 > 0) {
            int iCompareTo = zzigqVar.compareTo(((zzijb) this.zza[i2 - 1]).zza());
            if (iCompareTo < 0) {
                z = false;
            } else if (iCompareTo == 0) {
                ((zzijb) this.zza[this.zzb - 1]).setValue(obj);
                return null;
            }
        }
        zzh(this.zzb + 1);
        Object[] objArr = this.zza;
        int i3 = this.zzb;
        this.zzb = i3 + 1;
        objArr[i3] = new zzijb(this, zzigqVar, obj);
        this.zze = z;
        return null;
    }

    public final /* synthetic */ Object[] zzf() {
        return this.zza;
    }

    public final /* synthetic */ int zzg() {
        return this.zzb;
    }
}
