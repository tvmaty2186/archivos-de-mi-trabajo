package com.google.android.gms.internal.ads;

import defpackage.dv9;
import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhjz {
    private zzhkb zza;
    private String zzb;
    private zzhka zzc;
    private zzhhq zzd;

    public /* synthetic */ zzhjz(byte[] bArr) {
    }

    public final zzhjz zza(zzhkb zzhkbVar) {
        this.zza = zzhkbVar;
        return this;
    }

    public final zzhjz zzb(String str) {
        this.zzb = str;
        return this;
    }

    public final zzhjz zzc(zzhka zzhkaVar) {
        this.zzc = zzhkaVar;
        return this;
    }

    public final zzhjz zzd(zzhhq zzhhqVar) {
        this.zzd = zzhhqVar;
        return this;
    }

    public final zzhkc zze() throws GeneralSecurityException {
        if (this.zza == null) {
            this.zza = zzhkb.zzb;
        }
        if (this.zzb == null) {
            j2b.m("kekUri must be set");
            return null;
        }
        zzhka zzhkaVar = this.zzc;
        if (zzhkaVar == null) {
            j2b.m("dekParsingStrategy must be set");
            return null;
        }
        zzhhq zzhhqVar = this.zzd;
        if (zzhhqVar == null) {
            j2b.m("dekParametersForNewKeys must be set");
            return null;
        }
        if (zzhhqVar.zza()) {
            j2b.m("dekParametersForNewKeys must not have ID Requirements");
            return null;
        }
        if ((zzhkaVar == zzhka.zza && (zzhhqVar instanceof zzhit)) || ((zzhkaVar == zzhka.zzc && (zzhhqVar instanceof zzhji)) || ((zzhkaVar == zzhka.zzb && (zzhhqVar instanceof zzhle)) || ((zzhkaVar == zzhka.zzd && (zzhhqVar instanceof zzhic)) || ((zzhkaVar == zzhka.zze && (zzhhqVar instanceof zzhik)) || (zzhkaVar == zzhka.zzf && (zzhhqVar instanceof zzhjc))))))) {
            return new zzhkc(this.zza, this.zzb, this.zzc, this.zzd, null);
        }
        String string = this.zzc.toString();
        String strValueOf = String.valueOf(this.zzd);
        StringBuilder sb = new StringBuilder(strValueOf.length() + string.length() + 67 + 1);
        dv9.x(sb, "Cannot use parsing strategy ", string, " when new keys are picked according to ", strValueOf);
        sb.append(".");
        throw new GeneralSecurityException(sb.toString());
    }

    private zzhjz() {
        throw null;
    }
}
