package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfku implements OnAdMetadataChangedListener, zzdfq, zzdef, zzdec, zzdes, zzdgt, zzfje, zzdmj {
    private final zzfnu zza;
    private final AtomicReference zzb = new AtomicReference();
    private final AtomicReference zzc = new AtomicReference();
    private final AtomicReference zzd = new AtomicReference();
    private final AtomicReference zze = new AtomicReference();
    private final AtomicReference zzf = new AtomicReference();
    private final AtomicReference zzg = new AtomicReference();
    private final AtomicReference zzh = new AtomicReference();
    private final AtomicReference zzi = new AtomicReference();
    private zzfku zzj = null;

    public zzfku(zzfnu zzfnuVar) {
        this.zza = zzfnuVar;
    }

    @Override // com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener
    public final void onAdMetadataChanged() {
        zzfku zzfkuVar = this.zzj;
        if (zzfkuVar != null) {
            zzfkuVar.onAdMetadataChanged();
        } else {
            zzfiw.zza(this.zzb, zzfkt.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzd(final zzcct zzcctVar, final String str, final String str2) {
        zzfku zzfkuVar = this.zzj;
        if (zzfkuVar != null) {
            zzfkuVar.zzd(zzcctVar, str, str2);
            return;
        }
        zzfiw.zza(this.zzd, new zzfiv() { // from class: com.google.android.gms.internal.ads.zzfjz
            @Override // com.google.android.gms.internal.ads.zzfiv
            public final /* synthetic */ void zza(Object obj) throws RemoteException {
                zzcct zzcctVar2 = zzcctVar;
                ((zzcdp) obj).zzg(new zzced(zzcctVar2.zza(), zzcctVar2.zzb()));
            }
        });
        zzfiw.zza(this.zzf, new zzfiv() { // from class: com.google.android.gms.internal.ads.zzfka
            @Override // com.google.android.gms.internal.ads.zzfiv
            public final /* synthetic */ void zza(Object obj) throws RemoteException {
                zzcct zzcctVar2 = zzcctVar;
                ((zzcdu) obj).zze(new zzced(zzcctVar2.zza(), zzcctVar2.zzb()), str, str2);
            }
        });
        zzfiw.zza(this.zze, new zzfiv() { // from class: com.google.android.gms.internal.ads.zzfkb
            @Override // com.google.android.gms.internal.ads.zzfiv
            public final /* synthetic */ void zza(Object obj) throws RemoteException {
                ((zzccz) obj).zzi(zzcctVar);
            }
        });
        zzfiw.zza(this.zzg, new zzfiv() { // from class: com.google.android.gms.internal.ads.zzfkc
            @Override // com.google.android.gms.internal.ads.zzfiv
            public final /* synthetic */ void zza(Object obj) throws RemoteException {
                ((zzccu) obj).zze(zzcctVar, str, str2);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdef
    public final void zzdK(final com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzfku zzfkuVar = this.zzj;
        if (zzfkuVar != null) {
            zzfkuVar.zzdK(zzeVar);
            return;
        }
        final int i2 = zzeVar.zza;
        AtomicReference atomicReference = this.zzc;
        zzfiw.zza(atomicReference, new zzfiv() { // from class: com.google.android.gms.internal.ads.zzfkg
            @Override // com.google.android.gms.internal.ads.zzfiv
            public final /* synthetic */ void zza(Object obj) throws RemoteException {
                ((zzcdt) obj).zzg(zzeVar);
            }
        });
        zzfiw.zza(atomicReference, new zzfiv() { // from class: com.google.android.gms.internal.ads.zzfjx
            @Override // com.google.android.gms.internal.ads.zzfiv
            public final /* synthetic */ void zza(Object obj) throws RemoteException {
                ((zzcdt) obj).zzf(i2);
            }
        });
        zzfiw.zza(this.zze, new zzfiv() { // from class: com.google.android.gms.internal.ads.zzfjy
            @Override // com.google.android.gms.internal.ads.zzfiv
            public final /* synthetic */ void zza(Object obj) throws RemoteException {
                ((zzccz) obj).zzk(i2);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzdL() {
        zzfku zzfkuVar = this.zzj;
        if (zzfkuVar != null) {
            zzfkuVar.zzdL();
        } else {
            zzfiw.zza(this.zze, zzfko.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzdt() {
        zzfku zzfkuVar = this.zzj;
        if (zzfkuVar != null) {
            zzfkuVar.zzdt();
            return;
        }
        this.zza.zzb();
        zzfiw.zza(this.zzd, zzfki.zza);
        zzfiw.zza(this.zze, zzfkn.zza);
        zzfiw.zza(this.zzi, zzfks.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzdu() {
        zzfku zzfkuVar = this.zzj;
        if (zzfkuVar != null) {
            zzfkuVar.zzdu();
            return;
        }
        AtomicReference atomicReference = this.zzd;
        zzfiw.zza(atomicReference, zzfkk.zza);
        zzfiw.zza(this.zze, zzfkm.zza);
        zzfiw.zza(atomicReference, zzfkh.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzdmj
    public final void zzdv() {
        zzfku zzfkuVar = this.zzj;
        if (zzfkuVar != null) {
            zzfkuVar.zzdv();
        } else {
            zzfiw.zza(this.zzd, zzfkj.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zze() {
        zzfku zzfkuVar = this.zzj;
        if (zzfkuVar != null) {
            zzfkuVar.zze();
        } else {
            zzfiw.zza(this.zze, zzfkp.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzf() {
        zzfku zzfkuVar = this.zzj;
        if (zzfkuVar != null) {
            zzfkuVar.zzf();
        } else {
            zzfiw.zza(this.zze, zzfkq.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdfq
    public final void zzg() {
        zzfku zzfkuVar = this.zzj;
        if (zzfkuVar != null) {
            zzfkuVar.zzg();
        } else {
            zzfiw.zza(this.zzc, zzfkl.zza);
            zzfiw.zza(this.zze, zzfkr.zza);
        }
    }

    public final void zzh(zzcdt zzcdtVar) {
        this.zzc.set(zzcdtVar);
    }

    public final void zzi(zzcdp zzcdpVar) {
        this.zzd.set(zzcdpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzdes
    public final void zzj(final com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzfku zzfkuVar = this.zzj;
        if (zzfkuVar != null) {
            zzfkuVar.zzj(zzeVar);
            return;
        }
        AtomicReference atomicReference = this.zzd;
        zzfiw.zza(atomicReference, new zzfiv() { // from class: com.google.android.gms.internal.ads.zzfkd
            @Override // com.google.android.gms.internal.ads.zzfiv
            public final /* synthetic */ void zza(Object obj) throws RemoteException {
                ((zzcdp) obj).zzi(zzeVar);
            }
        });
        zzfiw.zza(atomicReference, new zzfiv() { // from class: com.google.android.gms.internal.ads.zzfke
            @Override // com.google.android.gms.internal.ads.zzfiv
            public final /* synthetic */ void zza(Object obj) throws RemoteException {
                ((zzcdp) obj).zzh(zzeVar.zza);
            }
        });
    }

    public final void zzk(OnAdMetadataChangedListener onAdMetadataChangedListener) {
        this.zzb.set(onAdMetadataChangedListener);
    }

    public final void zzl(com.google.android.gms.ads.internal.client.zzdq zzdqVar) {
        this.zzh.set(zzdqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzdgt
    public final void zzm(@NonNull final com.google.android.gms.ads.internal.client.zzt zztVar) {
        zzfku zzfkuVar = this.zzj;
        if (zzfkuVar != null) {
            zzfkuVar.zzm(zztVar);
        } else {
            zzfiw.zza(this.zzh, new zzfiv() { // from class: com.google.android.gms.internal.ads.zzfkf
                @Override // com.google.android.gms.internal.ads.zzfiv
                public final /* synthetic */ void zza(Object obj) throws RemoteException {
                    ((com.google.android.gms.ads.internal.client.zzdq) obj).zze(zztVar);
                }
            });
        }
    }

    @Deprecated
    public final void zzn(zzccz zzcczVar) {
        this.zze.set(zzcczVar);
    }

    public final void zzo(zzfut zzfutVar) {
        this.zzi.set(zzfutVar);
    }

    public final void zzp(zzcdu zzcduVar) {
        this.zzf.set(zzcduVar);
    }

    @Deprecated
    public final void zzq(zzccu zzccuVar) {
        this.zzg.set(zzccuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfje
    public final void zzv(zzfje zzfjeVar) {
        this.zzj = (zzfku) zzfjeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdmj
    public final void zzdU() {
    }
}
