package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzacs {
    private static final Comparator zza = zzacr.zza;
    private static final Comparator zzb = zzacq.zza;
    private int zzf;
    private int zzg;
    private int zzh;
    private final zzacp[] zzd = new zzacp[5];
    private final ArrayList zzc = new ArrayList();
    private int zze = -1;

    public zzacs(int i2) {
    }

    public final void zza() {
        this.zzc.clear();
        this.zze = -1;
        this.zzf = 0;
        this.zzg = 0;
    }

    public final void zzb(int i2, float f) {
        zzacp zzacpVar;
        if (this.zze != 1) {
            Collections.sort(this.zzc, zza);
            this.zze = 1;
        }
        int i3 = this.zzh;
        if (i3 > 0) {
            zzacp[] zzacpVarArr = this.zzd;
            int i4 = i3 - 1;
            this.zzh = i4;
            zzacpVar = zzacpVarArr[i4];
        } else {
            zzacpVar = new zzacp(null);
        }
        int i5 = this.zzf;
        this.zzf = i5 + 1;
        zzacpVar.zza = i5;
        zzacpVar.zzb = i2;
        zzacpVar.zzc = f;
        ArrayList arrayList = this.zzc;
        arrayList.add(zzacpVar);
        this.zzg += i2;
        while (true) {
            int i6 = this.zzg;
            if (i6 <= 2000) {
                return;
            }
            int i7 = i6 - 2000;
            zzacp zzacpVar2 = (zzacp) arrayList.get(0);
            int i8 = zzacpVar2.zzb;
            if (i8 <= i7) {
                this.zzg -= i8;
                arrayList.remove(0);
                int i9 = this.zzh;
                if (i9 < 5) {
                    zzacp[] zzacpVarArr2 = this.zzd;
                    this.zzh = i9 + 1;
                    zzacpVarArr2[i9] = zzacpVar2;
                }
            } else {
                zzacpVar2.zzb = i8 - i7;
                this.zzg -= i7;
            }
        }
    }

    public final float zzc(float f) {
        int i2 = 0;
        if (this.zze != 0) {
            Collections.sort(this.zzc, zzb);
            this.zze = 0;
        }
        float f2 = this.zzg;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.zzc;
            if (i2 >= arrayList.size()) {
                if (arrayList.isEmpty()) {
                    return Float.NaN;
                }
                return ((zzacp) arrayList.get(arrayList.size() - 1)).zzc;
            }
            float f3 = 0.5f * f2;
            zzacp zzacpVar = (zzacp) arrayList.get(i2);
            i3 += zzacpVar.zzb;
            if (i3 >= f3) {
                return zzacpVar.zzc;
            }
            i2++;
        }
    }
}
