package com.google.android.gms.internal.pal;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzmj extends zzoz {
    final /* synthetic */ zzmk zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzmj(zzmk zzmkVar, Class cls) {
        super(cls);
        this.zza = zzmkVar;
    }

    @Override // com.google.android.gms.internal.pal.zzoz
    public final /* bridge */ /* synthetic */ zzaef zza(zzaef zzaefVar) throws GeneralSecurityException {
        zzwo zzwoVarZzc = zzwp.zzc();
        zzwoVarZzc.zza((zzws) zzaefVar);
        zzwoVarZzc.zzb(0);
        return (zzwp) zzwoVarZzc.zzan();
    }

    @Override // com.google.android.gms.internal.pal.zzoz
    public final /* synthetic */ zzaef zzb(zzaby zzabyVar) throws zzadi {
        return zzws.zze(zzabyVar, zzacm.zza());
    }

    @Override // com.google.android.gms.internal.pal.zzoz
    public final /* bridge */ /* synthetic */ void zzd(zzaef zzaefVar) throws GeneralSecurityException {
        zzws zzwsVar = (zzws) zzaefVar;
        if (zzwsVar.zzf().isEmpty() || !zzwsVar.zzg()) {
            j2b.m("invalid key format: missing KEK URI or DEK template");
        }
    }
}
