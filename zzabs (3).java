package com.google.ads.interactivemedia.v3.internal;

import defpackage.jl5;
import defpackage.v10;
import defpackage.x7c;
import defpackage.zg0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class zzabs extends zzabr {
    protected final byte[] zza;

    public zzabs(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzabt) || zzc() != ((zzabt) obj).zzc()) {
            return false;
        }
        if (zzc() == 0) {
            return true;
        }
        if (!(obj instanceof zzabs)) {
            return obj.equals(this);
        }
        zzabs zzabsVar = (zzabs) obj;
        int iZzr = zzr();
        int iZzr2 = zzabsVar.zzr();
        if (iZzr == 0 || iZzr2 == 0 || iZzr == iZzr2) {
            return zzh(zzabsVar, 0, zzc());
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt
    public byte zza(int i2) {
        return this.zza[i2];
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt
    public byte zzb(int i2) {
        return this.zza[i2];
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt
    public int zzc() {
        return this.zza.length;
    }

    public int zzd() {
        return 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt
    public void zze(byte[] bArr, int i2, int i3, int i4) {
        System.arraycopy(this.zza, i2, bArr, i3, i4);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabr
    public final boolean zzh(zzabt zzabtVar, int i2, int i3) {
        if (i3 > zzabtVar.zzc()) {
            int iZzc = zzc();
            x7c.g(String.valueOf(i3).length() + 18 + String.valueOf(iZzc).length(), i3, iZzc);
            return false;
        }
        int i4 = i2 + i3;
        if (i4 > zzabtVar.zzc()) {
            int iZzc2 = zzabtVar.zzc();
            int length = String.valueOf(i2).length();
            StringBuilder sb = new StringBuilder(length + 24 + String.valueOf(i3).length() + 2 + String.valueOf(iZzc2).length());
            v10.p(i2, i3, "Ran off end of other: ", ", ", sb);
            zg0.p(jl5.j(sb, ", ", iZzc2));
            return false;
        }
        if (!(zzabtVar instanceof zzabs)) {
            return zzabtVar.zzi(i2, i4).equals(zzi(0, i3));
        }
        zzabs zzabsVar = (zzabs) zzabtVar;
        byte[] bArr = this.zza;
        byte[] bArr2 = zzabsVar.zza;
        int iZzd = zzd() + i3;
        int iZzd2 = zzd();
        int iZzd3 = zzabsVar.zzd() + i2;
        while (iZzd2 < iZzd) {
            if (bArr[iZzd2] != bArr2[iZzd3]) {
                return false;
            }
            iZzd2++;
            iZzd3++;
        }
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt
    public final zzabt zzi(int i2, int i3) {
        int iZzt = zzabt.zzt(i2, i3, zzc());
        return iZzt == 0 ? zzabt.zzb : new zzabp(this.zza, zzd() + i2, iZzt);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt
    public final void zzj(zzabm zzabmVar) throws IOException {
        ((zzabx) zzabmVar).zzr(this.zza, zzd(), zzc());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt
    public final int zzk(int i2, int i3, int i4) {
        return zzadb.zzc(i2, this.zza, zzd() + i3, i4);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt
    public final zzabv zzl() {
        return zzabv.zzC(this.zza, zzd(), zzc(), true);
    }
}
