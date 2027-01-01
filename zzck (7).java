package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzck {
    private final zzgzb zza;
    private final List zzb = new ArrayList();
    private ByteBuffer[] zzc = new ByteBuffer[0];
    private boolean zzd;

    public zzck(zzgzb zzgzbVar) {
        this.zza = zzgzbVar;
        zzcl zzclVar = zzcl.zza;
        this.zzd = false;
    }

    private final void zzi(ByteBuffer byteBuffer) {
        boolean z;
        do {
            z = false;
            for (int i2 = 0; i2 <= zzj(); i2++) {
                if (!this.zzc[i2].hasRemaining()) {
                    List list = this.zzb;
                    zzcp zzcpVar = (zzcp) list.get(i2);
                    if (!zzcpVar.zzg()) {
                        ByteBuffer byteBuffer2 = i2 > 0 ? this.zzc[i2 - 1] : byteBuffer.hasRemaining() ? byteBuffer : zzcp.zza;
                        long jRemaining = byteBuffer2.remaining();
                        zzcpVar.zzd(byteBuffer2);
                        this.zzc[i2] = zzcpVar.zzf();
                        boolean z2 = true;
                        if (jRemaining - ((long) byteBuffer2.remaining()) <= 0 && !this.zzc[i2].hasRemaining()) {
                            z2 = false;
                        }
                        z |= z2;
                    } else if (!this.zzc[i2].hasRemaining() && i2 < zzj()) {
                        ((zzcp) list.get(i2 + 1)).zze();
                    }
                }
            }
        } while (z);
    }

    private final int zzj() {
        return this.zzc.length - 1;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzck)) {
            return false;
        }
        zzgzb zzgzbVar = this.zza;
        int size = zzgzbVar.size();
        zzgzb zzgzbVar2 = ((zzck) obj).zza;
        if (size != zzgzbVar2.size()) {
            return false;
        }
        for (int i2 = 0; i2 < zzgzbVar.size(); i2++) {
            if (zzgzbVar.get(i2) != zzgzbVar2.get(i2)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final zzcl zza(zzcl zzclVar) throws zzco {
        zzcl zzclVar2 = zzcl.zza;
        if (zzclVar.equals(zzclVar2)) {
            throw new zzco("Unhandled input format:", zzclVar);
        }
        int i2 = 0;
        while (true) {
            zzgzb zzgzbVar = this.zza;
            if (i2 >= zzgzbVar.size()) {
                return zzclVar;
            }
            zzcp zzcpVar = (zzcp) zzgzbVar.get(i2);
            zzcl zzclVarZzb = zzcpVar.zzb(zzclVar);
            if (zzcpVar.zzc()) {
                zzgvz.zzh(!zzclVarZzb.equals(zzclVar2));
                zzclVar = zzclVarZzb;
            }
            i2++;
        }
    }

    public final void zzb(zzcn zzcnVar) {
        List list = this.zzb;
        list.clear();
        this.zzd = false;
        int i2 = 0;
        while (true) {
            zzgzb zzgzbVar = this.zza;
            if (i2 >= zzgzbVar.size()) {
                break;
            }
            zzcp zzcpVar = (zzcp) zzgzbVar.get(i2);
            zzcpVar.zzi(zzcnVar);
            if (zzcpVar.zzc()) {
                zzcm zzcmVar = new zzcm(zzcnVar, null);
                zzcmVar.zza(zzcpVar.zza(zzcnVar.zzb));
                zzcnVar = zzcmVar.zzd();
                list.add(zzcpVar);
            }
            i2++;
        }
        this.zzc = new ByteBuffer[list.size()];
        for (int i3 = 0; i3 <= zzj(); i3++) {
            this.zzc[i3] = ((zzcp) list.get(i3)).zzf();
        }
    }

    public final boolean zzc() {
        return !this.zzb.isEmpty();
    }

    public final void zzd(ByteBuffer byteBuffer) {
        if (!zzc() || this.zzd) {
            return;
        }
        zzi(byteBuffer);
    }

    public final ByteBuffer zze() {
        if (!zzc()) {
            return zzcp.zza;
        }
        ByteBuffer byteBuffer = this.zzc[zzj()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        zzi(zzcp.zza);
        return this.zzc[zzj()];
    }

    public final void zzf() {
        if (!zzc() || this.zzd) {
            return;
        }
        this.zzd = true;
        ((zzcp) this.zzb.get(0)).zze();
    }

    public final boolean zzg() {
        return this.zzd && ((zzcp) this.zzb.get(zzj())).zzg() && !this.zzc[zzj()].hasRemaining();
    }

    public final void zzh() {
        int i2 = 0;
        while (true) {
            zzgzb zzgzbVar = this.zza;
            if (i2 >= zzgzbVar.size()) {
                this.zzb.clear();
                this.zzc = new ByteBuffer[0];
                zzcl zzclVar = zzcl.zza;
                this.zzd = false;
                return;
            }
            zzcp zzcpVar = (zzcp) zzgzbVar.get(i2);
            zzcpVar.zzi(zzcn.zza);
            zzcpVar.zzj();
            i2++;
        }
    }
}
