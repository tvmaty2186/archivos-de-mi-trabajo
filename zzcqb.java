package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcqb extends zzfex {
    final zzipo zza;
    final zzipo zzb;
    final zzipo zzc;
    final zzipo zzd;
    final zzipo zze;
    final zzipo zzf;
    final zzipo zzg;
    final zzipo zzh;
    final zzipo zzi;
    final zzipo zzj;
    final zzipo zzk;
    final zzipo zzl;
    final zzipo zzm;
    final zzipo zzn;
    final zzipo zzo;
    final zzipo zzp;
    final zzipo zzq;
    final zzipo zzr;
    final zzipo zzs;
    final zzipo zzt;
    final zzipo zzu;
    final zzipo zzv;
    final zzipo zzw;
    private final zzfga zzx;
    private final zzcqc zzy;

    public zzcqb(zzcqc zzcqcVar, zzfga zzfgaVar) {
        this.zzy = zzcqcVar;
        this.zzx = zzfgaVar;
        zzfgb zzfgbVarZzc = zzfgb.zzc(zzfgaVar);
        this.zza = zzfgbVarZzc;
        this.zzb = zzffs.zzc(zzcsm.zza, zzfpl.zza(), zzfgbVarZzc);
        zzcsp zzcspVar = zzcso.zza;
        zzipo zzipoVar = zzcqcVar.zzc;
        zzipo zzipoVar2 = zzcqcVar.zzf;
        this.zzc = zzffz.zzc(zzcspVar, zzipoVar, zzipoVar2);
        zzfgc zzfgcVarZzc = zzfgc.zzc(zzfgaVar);
        this.zzd = zzfgcVarZzc;
        zzfgd zzfgdVarZzc = zzfgd.zzc(zzfgaVar);
        this.zze = zzfgdVarZzc;
        zzfge zzfgeVarZzc = zzfge.zzc(zzfgaVar);
        this.zzf = zzfgeVarZzc;
        this.zzg = zzfew.zzc(zzcsq.zza, zzipoVar2, zzipoVar, zzfpl.zza(), zzfgcVarZzc, zzfgdVarZzc, zzfgeVarZzc);
        this.zzh = zzfgq.zza(zzfpl.zza());
        this.zzi = zzffk.zzc(zzcsk.zza, zzfpl.zza(), zzipoVar2);
        zzcsj zzcsjVar = zzcsi.zza;
        zzipo zzipoVar3 = zzcqcVar.zzU;
        this.zzj = zzffg.zzc(zzfgbVarZzc, zzcsjVar, zzipoVar3, zzipoVar, zzfpl.zza());
        zzfgg zzfggVarZzc = zzfgg.zzc(zzfgaVar);
        this.zzk = zzfggVarZzc;
        this.zzl = zzfgm.zzc(zzipoVar3, zzfgeVarZzc, zzcss.zza, zzfpl.zza(), zzfgbVarZzc, zzipoVar, zzfggVarZzc);
        this.zzm = zzipe.zza(zzfru.zza(zzcqcVar.zzG));
        zzfgf zzfgfVarZzc = zzfgf.zzc(zzfgaVar);
        this.zzn = zzfgfVarZzc;
        zzipo zzipoVarZza = zzipe.zza(zzdzr.zza());
        this.zzo = zzipoVarZza;
        zzipo zzipoVarZza2 = zzipe.zza(zzdzp.zza());
        this.zzp = zzipoVarZza2;
        zzipo zzipoVarZza3 = zzipe.zza(zzdzt.zza());
        this.zzq = zzipoVarZza3;
        zzipo zzipoVarZza4 = zzipe.zza(zzdzv.zza());
        this.zzr = zzipoVarZza4;
        zzipi zzipiVarZzc = zzipj.zzc(4);
        zzipiVarZzc.zzb(zzfqp.GMS_SIGNALS, zzipoVarZza);
        zzipiVarZzc.zzb(zzfqp.BUILD_URL, zzipoVarZza2);
        zzipiVarZzc.zzb(zzfqp.HTTP, zzipoVarZza3);
        zzipiVarZzc.zzb(zzfqp.PRE_PROCESS, zzipoVarZza4);
        zzipj zzipjVarZzc = zzipiVarZzc.zzc();
        this.zzs = zzipjVarZzc;
        zzipo zzipoVarZza5 = zzipe.zza(zzdzw.zza(zzfgfVarZzc, zzcqcVar.zzf, zzfpl.zza(), zzipjVarZzc));
        this.zzt = zzipoVarZza5;
        zzipq zzipqVarZza = zzipr.zza(0, 1);
        zzipqVarZza.zzb(zzipoVarZza5);
        zzipr zziprVarZzc = zzipqVarZza.zzc();
        this.zzu = zziprVarZzc;
        zzfqy zzfqyVarZzc = zzfqy.zzc(zziprVarZzc);
        this.zzv = zzfqyVarZzc;
        this.zzw = zzipe.zza(zzfqx.zza(zzfpl.zza(), zzcqcVar.zzc, zzfqyVarZzc));
    }

    public final zzffu zza() {
        zzfga zzfgaVar = this.zzx;
        zzbjb zzbjbVarZza = zzcsg.zza();
        zzher zzherVarZzc = zzfpl.zzc();
        List listZzd = zzfgaVar.zzd();
        zzipn.zzb(listZzd);
        return new zzffu(zzbjbVarZza, zzherVarZzc, listZzd);
    }

    public final zzffa zzb() {
        zzfga zzfgaVar = this.zzx;
        return new zzffa(zzcsr.zza(), zzfpl.zzc(), zzfgaVar.zzb(), zzfgaVar.zzc(), zzfgaVar.zzf());
    }

    @Override // com.google.android.gms.internal.ads.zzfex
    public final zzfdy zzc() {
        zzipo zzipoVar = this.zzb;
        zzcqc zzcqcVar = this.zzy;
        Context contextZzd = zzcox.zzd(zzcqcVar.zzI());
        zzher zzherVarZzc = zzfpl.zzc();
        zzffq zzffqVarZzb = ((zzffs) zzipoVar).zzb();
        zzipo zzipoVar2 = zzcqcVar.zzc;
        return new zzfdy(contextZzd, zzherVarZzc, zzgzl.zzn(new zzfch(zzffqVarZzb, 0L, (ScheduledExecutorService) zzipoVar2.zzb()), new zzfch(((zzffz) this.zzc).zzb(), ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzft)).longValue(), (ScheduledExecutorService) zzipoVar2.zzb()), new zzfch(((zzfew) this.zzg).zzb(), 0L, (ScheduledExecutorService) zzipoVar2.zzb()), new zzfch(zzfgq.zzc(), 0L, (ScheduledExecutorService) zzipoVar2.zzb()), ((zzffk) this.zzi).zzb(), zza(), zzb(), (zzfdv) zzcqcVar.zzbE.zzb(), ((zzffg) this.zzj).zzb(), ((zzfgm) this.zzl).zzb()), (zzfrt) this.zzm.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzfex
    public final zzfdy zzd() {
        zzipo zzipoVar = this.zzm;
        zzipo zzipoVar2 = this.zzj;
        zzipo zzipoVar3 = this.zzl;
        zzipo zzipoVar4 = this.zzh;
        zzipo zzipoVar5 = this.zzc;
        zzipo zzipoVar6 = this.zzb;
        zzipo zzipoVar7 = this.zzi;
        zzipo zzipoVar8 = this.zzg;
        zzcqc zzcqcVar = this.zzy;
        return zzfgh.zza(zzcox.zzd(zzcqcVar.zzI()), zzcsn.zza(), zzcst.zza(), zzcqcVar.zzbE.zzb(), zzb(), zza(), zzipe.zzc(zzipoVar8), zzipe.zzc(zzipoVar7), zzipe.zzc(zzipoVar6), zzipe.zzc(zzipoVar5), zzipe.zzc(zzipoVar4), zzipe.zzc(zzipoVar3), zzipe.zzc(zzipoVar2), zzfpl.zzc(), (zzfrt) zzipoVar.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzfex
    public final zzfqv zze() {
        return (zzfqv) this.zzw.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzfex
    public final zzfrt zzf() {
        return (zzfrt) this.zzm.zzb();
    }
}
