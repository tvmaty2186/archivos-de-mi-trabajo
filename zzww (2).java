package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import defpackage.ij6;
import java.io.EOFException;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzww implements zzyn {
    private final zzagu zza;

    @Nullable
    private zzago zzb;

    @Nullable
    private zzagp zzc;

    public zzww(zzagu zzaguVar) {
        this.zza = zzaguVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // com.google.android.gms.internal.ads.zzyn
    public final void zza(zzj zzjVar, Uri uri, Map map, long j, long j2, zzagr zzagrVar) throws IOException {
        zzagf zzagfVar = new zzagf(zzjVar, j, j2);
        this.zzc = zzagfVar;
        if (this.zzb != null) {
            return;
        }
        zzago[] zzagoVarArrZzb = this.zza.zzb(uri, map);
        int length = zzagoVarArrZzb.length;
        zzgyy zzgyyVarZzu = zzgzb.zzu(length);
        if (length == 1) {
            this.zzb = zzagoVarArrZzb[0];
        } else {
            for (zzago zzagoVar : zzagoVarArrZzb) {
                try {
                    if (zzagoVar.zza(zzagfVar)) {
                        this.zzb = zzagoVar;
                        zzgvz.zzh(true);
                        zzagfVar.zzl();
                        break;
                    } else {
                        zzgyyVarZzu.zzh(zzagoVar.zzb());
                        boolean z = this.zzb != null || zzagfVar.zzn() == j;
                        zzgvz.zzh(z);
                        zzagfVar.zzl();
                    }
                } catch (EOFException unused) {
                    if (this.zzb != null || zzagfVar.zzn() == j) {
                    }
                } catch (Throwable th) {
                    zzgvz.zzh(this.zzb != null || zzagfVar.zzn() == j);
                    zzagfVar.zzl();
                    throw th;
                }
                zzgvz.zzh(z);
                zzagfVar.zzl();
            }
            if (this.zzb == null) {
                String strZzd = zzgvt.zzd(zzhab.zzc(zzgzb.zzq(zzagoVarArrZzb), zzwv.zza), ", ");
                throw new zzzy(ij6.q(new StringBuilder(strZzd.length() + 58), "None of the available extractors (", strZzd, ") could read the stream."), uri, zzgyyVarZzu.zzi());
            }
        }
        this.zzb.zzc(zzagrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzyn
    public final void zzb() {
        zzago zzagoVar = this.zzb;
        if (zzagoVar != null) {
            zzagoVar.zzf();
            this.zzb = null;
        }
        this.zzc = null;
    }

    @Override // com.google.android.gms.internal.ads.zzyn
    public final void zzc() {
        zzago zzagoVar = this.zzb;
        if (zzagoVar != null && (zzagoVar instanceof zzali)) {
            ((zzali) zzagoVar).zzh();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzyn
    public final long zzd() {
        zzagp zzagpVar = this.zzc;
        if (zzagpVar != null) {
            return zzagpVar.zzn();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzyn
    public final void zze(long j, long j2) {
        zzago zzagoVar = this.zzb;
        zzagoVar.getClass();
        zzagoVar.zze(j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzyn
    public final int zzf(zzaho zzahoVar) throws IOException {
        zzagp zzagpVar;
        zzago zzagoVar = this.zzb;
        if (zzagoVar == null || (zzagpVar = this.zzc) == null) {
            throw null;
        }
        return zzagoVar.zzd(zzagpVar, zzahoVar);
    }
}
