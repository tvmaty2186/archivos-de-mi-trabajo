package com.google.android.gms.internal.ads;

import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.k5c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgcb extends zzgch {
    private final String zzb;
    private final int zzc;
    private final int zzd;

    public /* synthetic */ zzgcb(String str, boolean z, int i2, zzgbz zzgbzVar, int i3, byte[] bArr) {
        this.zzb = str;
        this.zzc = i2;
        this.zzd = i3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzgch) {
            zzgch zzgchVar = (zzgch) obj;
            if (this.zzb.equals(zzgchVar.zza())) {
                zzgchVar.zzb();
                int i2 = this.zzc;
                int iZzd = zzgchVar.zzd();
                if (i2 == 0) {
                    throw null;
                }
                if (i2 == iZzd) {
                    zzgchVar.zzc();
                    int i3 = this.zzd;
                    int iZze = zzgchVar.zze();
                    if (i3 == 0) {
                        throw null;
                    }
                    if (iZze == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zzb.hashCode() ^ 1000003;
        int i2 = this.zzc;
        if (i2 == 0) {
            throw null;
        }
        int i3 = (((iHashCode * 1000003) ^ 1237) * 1000003) ^ i2;
        if (this.zzd != 0) {
            return (i3 * (-721379959)) ^ 1;
        }
        throw null;
    }

    public final String toString() {
        String str;
        int i2 = this.zzc;
        if (i2 == 1) {
            str = "ALL_CHECKS";
        } else if (i2 == 2) {
            str = "SKIP_COMPLIANCE_CHECK";
        } else if (i2 != 3) {
            str = i2 != 4 ? "null" : "NO_CHECKS";
        } else {
            str = "SKIP_SECURITY_CHECK";
        }
        String str2 = this.zzd == 1 ? "READ_AND_WRITE" : "null";
        String str3 = this.zzb;
        StringBuilder sb = new StringBuilder(str2.length() + js1.d(k5c.d(73, str3), 52, str) + 1);
        dv9.x(sb, "FileComplianceOptions{fileOwner=", str3, ", hasDifferentDmaOwner=false, fileChecks=", str);
        return ij6.q(sb, ", multipleProductIdGroupsResolver=null, filePurpose=", str2, "}");
    }

    @Override // com.google.android.gms.internal.ads.zzgch
    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgch
    public final boolean zzb() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgch
    public final zzgbz zzc() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzgch
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgch
    public final int zze() {
        return this.zzd;
    }
}
