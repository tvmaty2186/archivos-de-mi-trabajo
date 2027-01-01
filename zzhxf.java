package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhxf {
    private zzhxi zza = null;
    private zzhxg zzb = null;
    private zzhxh zzc = null;
    private zzhxj zzd = zzhxj.zzd;

    private zzhxf() {
    }

    public final zzhxf zza(zzhxi zzhxiVar) {
        this.zza = zzhxiVar;
        return this;
    }

    public final zzhxf zzb(zzhxg zzhxgVar) {
        this.zzb = zzhxgVar;
        return this;
    }

    public final zzhxf zzc(zzhxh zzhxhVar) {
        this.zzc = zzhxhVar;
        return this;
    }

    public final zzhxf zzd(zzhxj zzhxjVar) {
        this.zzd = zzhxjVar;
        return this;
    }

    public final zzhxk zze() throws GeneralSecurityException {
        zzhxi zzhxiVar = this.zza;
        if (zzhxiVar == null) {
            j2b.m("signature encoding is not set");
            return null;
        }
        zzhxg zzhxgVar = this.zzb;
        if (zzhxgVar == null) {
            j2b.m("EC curve type is not set");
            return null;
        }
        zzhxh zzhxhVar = this.zzc;
        if (zzhxhVar == null) {
            j2b.m("hash type is not set");
            return null;
        }
        zzhxj zzhxjVar = this.zzd;
        if (zzhxjVar == null) {
            j2b.m("variant is not set");
            return null;
        }
        if (zzhxgVar == zzhxg.zza && zzhxhVar != zzhxh.zza) {
            j2b.m("NIST_P256 requires SHA256");
            return null;
        }
        if (zzhxgVar == zzhxg.zzb && zzhxhVar != zzhxh.zzb && zzhxhVar != zzhxh.zzc) {
            j2b.m("NIST_P384 requires SHA384 or SHA512");
            return null;
        }
        if (zzhxgVar != zzhxg.zzc || zzhxhVar == zzhxh.zzc) {
            return new zzhxk(zzhxiVar, zzhxgVar, zzhxhVar, zzhxjVar, null);
        }
        j2b.m("NIST_P521 requires SHA512");
        return null;
    }

    public /* synthetic */ zzhxf(byte[] bArr) {
    }
}
