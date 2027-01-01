package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzpz implements zznu {
    private final zzdp zza;
    private final zzbd zzb;
    private final zzbe zzc;
    private final zzpy zzd;
    private final SparseArray zze;
    private zzeg zzf;
    private zzbb zzg;
    private zzea zzh;
    private boolean zzi;

    public zzpz(zzdp zzdpVar) {
        zzdpVar.getClass();
        this.zza = zzdpVar;
        this.zzf = new zzeg(zzfq.zzf().getThread());
        zzbd zzbdVar = new zzbd();
        this.zzb = zzbdVar;
        this.zzc = new zzbe();
        this.zzd = new zzpy(zzbdVar);
        this.zze = new SparseArray();
    }

    private final zznv zzad(@Nullable zzxt zzxtVar) {
        this.zzg.getClass();
        zzbf zzbfVarZze = zzxtVar == null ? null : this.zzd.zze(zzxtVar);
        if (zzxtVar != null && zzbfVarZze != null) {
            return zzaa(zzbfVarZze, zzbfVarZze.zzo(zzxtVar.zza, this.zzb).zzc, zzxtVar);
        }
        int iZzs = this.zzg.zzs();
        zzbf zzbfVarZzq = this.zzg.zzq();
        if (iZzs >= zzbfVarZzq.zza()) {
            zzbfVarZzq = zzbf.zza;
        }
        return zzaa(zzbfVarZzq, iZzs, null);
    }

    private final zznv zzae() {
        return zzad(this.zzd.zzb());
    }

    private final zznv zzaf() {
        return zzad(this.zzd.zzc());
    }

    private final zznv zzag(int i2, @Nullable zzxt zzxtVar) {
        zzbb zzbbVar = this.zzg;
        zzbbVar.getClass();
        if (zzxtVar != null) {
            return this.zzd.zze(zzxtVar) != null ? zzad(zzxtVar) : zzaa(zzbf.zza, i2, zzxtVar);
        }
        zzbf zzbfVarZzq = zzbbVar.zzq();
        if (i2 >= zzbfVarZzq.zza()) {
            zzbfVarZzq = zzbf.zza;
        }
        return zzaa(zzbfVarZzq, i2, null);
    }

    private final zznv zzah(@Nullable zzau zzauVar) {
        zzxt zzxtVar;
        return (!(zzauVar instanceof zzjr) || (zzxtVar = ((zzjr) zzauVar).zzh) == null) ? zzZ() : zzad(zzxtVar);
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzA() {
        if (this.zzi) {
            return;
        }
        final zznv zznvVarZzZ = zzZ();
        this.zzi = true;
        zzY(zznvVarZzZ, -1, new zzeb(zznvVarZzZ) { // from class: com.google.android.gms.internal.ads.zzoj
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzB(final int i2, final int i3, final boolean z) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, 1033, new zzeb(zznvVarZzaf, i2, i3, z) { // from class: com.google.android.gms.internal.ads.zzou
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzC(final zzji zzjiVar) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, 1007, new zzeb(zznvVarZzaf, zzjiVar) { // from class: com.google.android.gms.internal.ads.zzpf
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzD(final String str, final long j, final long j2) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, 1008, new zzeb(zznvVarZzaf, str, j2, j) { // from class: com.google.android.gms.internal.ads.zzpp
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzE(final zzv zzvVar, @Nullable final zzjj zzjjVar) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, 1009, new zzeb() { // from class: com.google.android.gms.internal.ads.zzps
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zznx) obj).zzk(zznvVarZzaf, zzvVar, zzjjVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzF(final long j) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, TTAdConstant.IMAGE_MODE_1010, new zzeb(zznvVarZzaf, j) { // from class: com.google.android.gms.internal.ads.zzpt
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzG(final int i2, final long j, final long j2) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, TTAdConstant.IMAGE_MODE_1011, new zzeb(zznvVarZzaf, i2, j, j2) { // from class: com.google.android.gms.internal.ads.zzpu
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzH(final String str) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, TTAdConstant.IMAGE_MODE_1012, new zzeb(zznvVarZzaf, str) { // from class: com.google.android.gms.internal.ads.zzpv
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzI(final zzji zzjiVar) {
        final zznv zznvVarZzae = zzae();
        zzY(zznvVarZzae, 1013, new zzeb(zznvVarZzae, zzjiVar) { // from class: com.google.android.gms.internal.ads.zzpw
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzJ(final Exception exc) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, 1014, new zzeb(zznvVarZzaf, exc) { // from class: com.google.android.gms.internal.ads.zznz
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzK(final Exception exc) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, 1029, new zzeb(zznvVarZzaf, exc) { // from class: com.google.android.gms.internal.ads.zzoa
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzL(final zzsg zzsgVar) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, 1031, new zzeb(zznvVarZzaf, zzsgVar) { // from class: com.google.android.gms.internal.ads.zzob
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzM(final zzsg zzsgVar) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, 1032, new zzeb(zznvVarZzaf, zzsgVar) { // from class: com.google.android.gms.internal.ads.zzoc
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzN(final zzji zzjiVar) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, 1015, new zzeb(zznvVarZzaf, zzjiVar) { // from class: com.google.android.gms.internal.ads.zzoe
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzO(final String str, final long j, final long j2) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, 1016, new zzeb(zznvVarZzaf, str, j2, j) { // from class: com.google.android.gms.internal.ads.zzof
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzP(final zzv zzvVar, @Nullable final zzjj zzjjVar) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, 1017, new zzeb() { // from class: com.google.android.gms.internal.ads.zzog
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zznx) obj).zzl(zznvVarZzaf, zzvVar, zzjjVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzQ(final int i2, final long j) {
        final zznv zznvVarZzae = zzae();
        zzY(zznvVarZzae, 1018, new zzeb() { // from class: com.google.android.gms.internal.ads.zzoh
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zznx) obj).zzm(zznvVarZzae, i2, j);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzR(final String str) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, 1019, new zzeb(zznvVarZzaf, str) { // from class: com.google.android.gms.internal.ads.zzoi
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzS(final zzji zzjiVar) {
        final zznv zznvVarZzae = zzae();
        zzY(zznvVarZzae, 1020, new zzeb() { // from class: com.google.android.gms.internal.ads.zzok
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zznx) obj).zzdi(zznvVarZzae, zzjiVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzT(final Object obj, final long j) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, 26, new zzeb() { // from class: com.google.android.gms.internal.ads.zzol
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj2) {
                ((zznx) obj2).zzo(zznvVarZzaf, obj, j);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzU(final long j, final int i2) {
        final zznv zznvVarZzae = zzae();
        zzY(zznvVarZzae, 1021, new zzeb(zznvVarZzae, j, i2) { // from class: com.google.android.gms.internal.ads.zzom
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzV(final Exception exc) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, 1030, new zzeb(zznvVarZzaf, exc) { // from class: com.google.android.gms.internal.ads.zzon
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzW(final int i2) {
        final zznv zznvVarZzZ = zzZ();
        zzY(zznvVarZzZ, 1034, new zzeb(zznvVarZzZ, i2) { // from class: com.google.android.gms.internal.ads.zzoo
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzabz
    public final void zzX(final int i2, final long j, final long j2) {
        final zznv zznvVarZzad = zzad(this.zzd.zzd());
        zzY(zznvVarZzad, 1006, new zzeb() { // from class: com.google.android.gms.internal.ads.zzpq
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zznx) obj).zzdh(zznvVarZzad, i2, j, j2);
            }
        });
    }

    public final void zzY(zznv zznvVar, int i2, zzeb zzebVar) {
        this.zze.put(i2, zznvVar);
        zzeg zzegVar = this.zzf;
        zzegVar.zze(i2, zzebVar);
        zzegVar.zzf();
    }

    public final zznv zzZ() {
        return zzad(this.zzd.zza());
    }

    public final zznv zzaa(zzbf zzbfVar, int i2, @Nullable zzxt zzxtVar) {
        zzxt zzxtVar2 = true == zzbfVar.zzg() ? null : zzxtVar;
        long jZzb = this.zza.zzb();
        boolean z = zzbfVar.equals(this.zzg.zzq()) && i2 == this.zzg.zzs();
        long jZzs = 0;
        if (zzxtVar2 == null || !zzxtVar2.zzb()) {
            if (z) {
                jZzs = this.zzg.zzA();
            } else if (!zzbfVar.zzg()) {
                long j = zzbfVar.zzb(i2, this.zzc, 0L).zzl;
                jZzs = zzfq.zzs(0L);
            }
        } else if (z && this.zzg.zzy() == zzxtVar2.zzb && this.zzg.zzz() == zzxtVar2.zzc) {
            jZzs = this.zzg.zzu();
        }
        return new zznv(jZzb, zzbfVar, i2, zzxtVar2, jZzs, this.zzg.zzq(), this.zzg.zzs(), this.zzd.zza(), this.zzg.zzu(), this.zzg.zzw());
    }

    public final /* synthetic */ void zzab(zzbb zzbbVar, zznx zznxVar, zzs zzsVar) {
        zznxVar.zzdj(zzbbVar, new zznw(zzsVar, this.zze));
    }

    public final /* synthetic */ void zzac() {
        final zznv zznvVarZzZ = zzZ();
        zzY(zznvVarZzZ, 1028, new zzeb(zznvVarZzZ) { // from class: com.google.android.gms.internal.ads.zzpr
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
        this.zzf.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzye
    public final void zzai(int i2, @Nullable zzxt zzxtVar, final zzxk zzxkVar, final zzxp zzxpVar, final int i3) {
        final zznv zznvVarZzag = zzag(i2, zzxtVar);
        zzY(zznvVarZzag, 1000, new zzeb(zznvVarZzag, zzxkVar, zzxpVar, i3) { // from class: com.google.android.gms.internal.ads.zzoq
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzye
    public final void zzaj(int i2, @Nullable zzxt zzxtVar, final zzxk zzxkVar, final zzxp zzxpVar) {
        final zznv zznvVarZzag = zzag(i2, zzxtVar);
        zzY(zznvVarZzag, 1001, new zzeb(zznvVarZzag, zzxkVar, zzxpVar) { // from class: com.google.android.gms.internal.ads.zzor
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzye
    public final void zzak(int i2, @Nullable zzxt zzxtVar, final zzxk zzxkVar, final zzxp zzxpVar) {
        final zznv zznvVarZzag = zzag(i2, zzxtVar);
        zzY(zznvVarZzag, 1002, new zzeb(zznvVarZzag, zzxkVar, zzxpVar) { // from class: com.google.android.gms.internal.ads.zzos
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzye
    public final void zzal(int i2, @Nullable zzxt zzxtVar, final zzxk zzxkVar, final zzxp zzxpVar, final IOException iOException, final boolean z) {
        final zznv zznvVarZzag = zzag(i2, zzxtVar);
        zzY(zznvVarZzag, 1003, new zzeb() { // from class: com.google.android.gms.internal.ads.zzot
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zznx) obj).zzh(zznvVarZzag, zzxkVar, zzxpVar, iOException, z);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzye
    public final void zzam(int i2, @Nullable zzxt zzxtVar, final zzxp zzxpVar) {
        final zznv zznvVarZzag = zzag(i2, zzxtVar);
        zzY(zznvVarZzag, 1004, new zzeb() { // from class: com.google.android.gms.internal.ads.zzov
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zznx) obj).zzdg(zznvVarZzag, zzxpVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzb(zzbf zzbfVar, final int i2) {
        zzbb zzbbVar = this.zzg;
        zzbbVar.getClass();
        this.zzd.zzg(zzbbVar);
        final zznv zznvVarZzZ = zzZ();
        zzY(zznvVarZzZ, 0, new zzeb(zznvVarZzZ, i2) { // from class: com.google.android.gms.internal.ads.zzow
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzc(@Nullable final zzak zzakVar, final int i2) {
        final zznv zznvVarZzZ = zzZ();
        zzY(zznvVarZzZ, 1, new zzeb(zznvVarZzZ, zzakVar, i2) { // from class: com.google.android.gms.internal.ads.zzox
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzd(final zzbn zzbnVar) {
        final zznv zznvVarZzZ = zzZ();
        zzY(zznvVarZzZ, 2, new zzeb(zznvVarZzZ, zzbnVar) { // from class: com.google.android.gms.internal.ads.zzoy
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zze(final zzan zzanVar) {
        final zznv zznvVarZzZ = zzZ();
        zzY(zznvVarZzZ, 14, new zzeb(zznvVarZzZ, zzanVar) { // from class: com.google.android.gms.internal.ads.zzpl
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzf(final boolean z) {
        final zznv zznvVarZzZ = zzZ();
        zzY(zznvVarZzZ, 3, new zzeb(zznvVarZzZ, z) { // from class: com.google.android.gms.internal.ads.zzoz
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzg(final zzax zzaxVar) {
        final zznv zznvVarZzZ = zzZ();
        zzY(zznvVarZzZ, 13, new zzeb(zznvVarZzZ, zzaxVar) { // from class: com.google.android.gms.internal.ads.zzpa
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzh(final boolean z, final int i2) {
        final zznv zznvVarZzZ = zzZ();
        zzY(zznvVarZzZ, -1, new zzeb(zznvVarZzZ, z, i2) { // from class: com.google.android.gms.internal.ads.zzpb
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzi(final int i2) {
        final zznv zznvVarZzZ = zzZ();
        zzY(zznvVarZzZ, 4, new zzeb() { // from class: com.google.android.gms.internal.ads.zzpc
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zznx) obj).zze(zznvVarZzZ, i2);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzj(final boolean z, final int i2) {
        final zznv zznvVarZzZ = zzZ();
        zzY(zznvVarZzZ, 5, new zzeb(zznvVarZzZ, z, i2) { // from class: com.google.android.gms.internal.ads.zzpd
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzk(final int i2) {
        final zznv zznvVarZzZ = zzZ();
        zzY(zznvVarZzZ, 6, new zzeb(zznvVarZzZ, i2) { // from class: com.google.android.gms.internal.ads.zzpe
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzl(final boolean z) {
        final zznv zznvVarZzZ = zzZ();
        zzY(zznvVarZzZ, 7, new zzeb(zznvVarZzZ, z) { // from class: com.google.android.gms.internal.ads.zzpg
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzm(final zzau zzauVar) {
        final zznv zznvVarZzah = zzah(zzauVar);
        zzY(zznvVarZzah, 10, new zzeb() { // from class: com.google.android.gms.internal.ads.zzph
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zznx) obj).zzg(zznvVarZzah, zzauVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzn(@Nullable final zzau zzauVar) {
        final zznv zznvVarZzah = zzah(zzauVar);
        zzY(zznvVarZzah, 10, new zzeb(zznvVarZzah, zzauVar) { // from class: com.google.android.gms.internal.ads.zzpi
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzo(final zzba zzbaVar, final zzba zzbaVar2, final int i2) {
        if (i2 == 1) {
            this.zzi = false;
            i2 = 1;
        }
        zzpy zzpyVar = this.zzd;
        zzbb zzbbVar = this.zzg;
        zzbbVar.getClass();
        zzpyVar.zzf(zzbbVar);
        final zznv zznvVarZzZ = zzZ();
        zzY(zznvVarZzZ, 11, new zzeb() { // from class: com.google.android.gms.internal.ads.zzpj
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zznx) obj).zzdf(zznvVarZzZ, zzbaVar, zzbaVar2, i2);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzp(final zzav zzavVar) {
        final zznv zznvVarZzZ = zzZ();
        zzY(zznvVarZzZ, 12, new zzeb(zznvVarZzZ, zzavVar) { // from class: com.google.android.gms.internal.ads.zzpk
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzq(final int i2) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, 21, new zzeb(zznvVarZzaf, i2) { // from class: com.google.android.gms.internal.ads.zzpn
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzr(final float f) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, 22, new zzeb(zznvVarZzaf, f) { // from class: com.google.android.gms.internal.ads.zzod
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzs(final boolean z) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, 23, new zzeb(zznvVarZzaf, z) { // from class: com.google.android.gms.internal.ads.zzpm
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzt(final zzbv zzbvVar) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, 25, new zzeb() { // from class: com.google.android.gms.internal.ads.zzpo
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                zznv zznvVar = zznvVarZzaf;
                zzbv zzbvVar2 = zzbvVar;
                ((zznx) obj).zzp(zznvVar, zzbvVar2);
                int i2 = zzbvVar2.zzb;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzu(final int i2, final int i3) {
        final zznv zznvVarZzaf = zzaf();
        zzY(zznvVarZzaf, 24, new zzeb(zznvVarZzaf, i2, i3) { // from class: com.google.android.gms.internal.ads.zzop
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzv(zznx zznxVar) {
        this.zzf.zzc(zznxVar);
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzw(zznx zznxVar) {
        this.zzf.zzd(zznxVar);
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzx(final zzbb zzbbVar, Looper looper) {
        boolean z = true;
        if (this.zzg != null && !this.zzd.zzi().isEmpty()) {
            z = false;
        }
        zzgvz.zzh(z);
        zzbbVar.getClass();
        this.zzg = zzbbVar;
        zzdp zzdpVar = this.zza;
        this.zzh = zzdpVar.zzd(looper, null);
        this.zzf = this.zzf.zza(looper, zzdpVar, new zzec() { // from class: com.google.android.gms.internal.ads.zzpx
            @Override // com.google.android.gms.internal.ads.zzec
            public final /* synthetic */ void zza(Object obj, zzs zzsVar) {
                this.zza.zzab(zzbbVar, (zznx) obj, zzsVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzy() {
        zzea zzeaVar = this.zzh;
        zzeaVar.getClass();
        zzeaVar.zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzny
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzac();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzz(List list, @Nullable zzxt zzxtVar) {
        zzbb zzbbVar = this.zzg;
        zzbbVar.getClass();
        this.zzd.zzh(list, zzxtVar, zzbbVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zza(zzbb zzbbVar, zzay zzayVar) {
    }
}
