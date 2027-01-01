package com.google.android.gms.internal.play_billing;

import defpackage.j2b;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhf implements zzhl {
    private final zzhb zza;
    private final zzib zzb;
    private final boolean zzc;
    private final zzfi zzd;

    private zzhf(zzib zzibVar, zzfi zzfiVar, zzhb zzhbVar) {
        this.zzb = zzibVar;
        this.zzc = zzhbVar instanceof zzfr;
        this.zzd = zzfiVar;
        this.zza = zzhbVar;
    }

    public static zzhf zzc(zzib zzibVar, zzfi zzfiVar, zzhb zzhbVar) {
        return new zzhf(zzibVar, zzfiVar, zzhbVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
    public final int zza(Object obj) {
        int iZzb = ((zzfu) obj).zzc.zzb();
        return this.zzc ? iZzb + ((zzfr) obj).zzb.zzd() : iZzb;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
    public final int zzb(Object obj) {
        int iHashCode = ((zzfu) obj).zzc.hashCode();
        return this.zzc ? (iHashCode * 53) + ((zzfr) obj).zzb.zza.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
    public final Object zze() {
        zzhb zzhbVar = this.zza;
        return zzhbVar instanceof zzfu ? ((zzfu) zzhbVar).zzs() : zzhbVar.zzw().zzk();
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
    public final void zzf(Object obj) {
        this.zzb.zzb(obj);
        this.zzd.zza(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
    public final void zzg(Object obj, Object obj2) {
        zzhn.zzq(this.zzb, obj, obj2);
        if (this.zzc) {
            zzhn.zzp(this.zzd, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
    public final void zzh(Object obj, byte[] bArr, int i2, int i3, zzej zzejVar) throws IOException {
        zzfu zzfuVar = (zzfu) obj;
        if (zzfuVar.zzc == zzic.zzc()) {
            zzfuVar.zzc = zzic.zzf();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
    public final void zzi(Object obj, zzit zzitVar) throws IOException {
        Iterator itZzf = ((zzfr) obj).zzb.zzf();
        while (itZzf.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzf.next();
            zzfl zzflVar = (zzfl) entry.getKey();
            if (zzflVar.zzc() != zzis.MESSAGE || zzflVar.zze() || zzflVar.zzd()) {
                j2b.h("Found invalid MessageSet item.");
                return;
            } else if (entry instanceof zzge) {
                zzitVar.zzx(zzflVar.zza(), ((zzge) entry).zza().zzb());
            } else {
                zzitVar.zzx(zzflVar.zza(), entry.getValue());
            }
        }
        ((zzfu) obj).zzc.zzk(zzitVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
    public final boolean zzj(Object obj, Object obj2) {
        if (!((zzfu) obj).zzc.equals(((zzfu) obj2).zzc)) {
            return false;
        }
        if (this.zzc) {
            return ((zzfr) obj).zzb.equals(((zzfr) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
    public final boolean zzk(Object obj) {
        return ((zzfr) obj).zzb.zzj();
    }
}
