package com.google.android.gms.internal.measurement;

import defpackage.jl5;
import defpackage.x7c;
import defpackage.zg0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
class zzjf extends zzjg {
    protected final byte[] zzb;

    public zzjf(byte[] bArr) {
        super();
        bArr.getClass();
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zziy) || zzb() != ((zziy) obj).zzb()) {
            return false;
        }
        if (zzb() == 0) {
            return true;
        }
        if (!(obj instanceof zzjf)) {
            return obj.equals(this);
        }
        zzjf zzjfVar = (zzjf) obj;
        int iZza = zza();
        int iZza2 = zzjfVar.zza();
        if (iZza == 0 || iZza2 == 0 || iZza == iZza2) {
            return zza(zzjfVar, 0, zzb());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    public final boolean zza(zziy zziyVar, int i2, int i3) {
        if (i3 > zziyVar.zzb()) {
            x7c.r(i3, zzb());
            return false;
        }
        if (i3 > zziyVar.zzb()) {
            zg0.p(jl5.e(i3, zziyVar.zzb(), "Ran off end of other: 0, ", ", "));
            return false;
        }
        if (!(zziyVar instanceof zzjf)) {
            return zziyVar.zza(0, i3).equals(zza(0, i3));
        }
        zzjf zzjfVar = (zzjf) zziyVar;
        byte[] bArr = this.zzb;
        byte[] bArr2 = zzjfVar.zzb;
        int iZzc = zzc() + i3;
        int iZzc2 = zzc();
        int iZzc3 = zzjfVar.zzc();
        while (iZzc2 < iZzc) {
            if (bArr[iZzc2] != bArr2[iZzc3]) {
                return false;
            }
            iZzc2++;
            iZzc3++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public final int zzb(int i2, int i3, int i4) {
        return zzkj.zza(i2, this.zzb, zzc(), i4);
    }

    public int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public byte zzb(int i2) {
        return this.zzb[i2];
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public int zzb() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public final zziy zza(int i2, int i3) {
        int iZza = zziy.zza(0, i3, zzb());
        if (iZza == 0) {
            return zziy.zza;
        }
        return new zzjc(this.zzb, zzc(), iZza);
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public final void zza(zziv zzivVar) throws IOException {
        zzivVar.zza(this.zzb, zzc(), zzb());
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public byte zza(int i2) {
        return this.zzb[i2];
    }
}
