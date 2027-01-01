package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaea implements zzafk {
    final /* synthetic */ zzaeg zza;
    private zzgzb zzb;

    @Nullable
    private zzv zzc;
    private long zzd;
    private long zze;
    private int zzf;

    public zzaea(zzaeg zzaegVar, Context context, int i2) {
        Objects.requireNonNull(zzaegVar);
        this.zza = zzaegVar;
        zzfq.zzV(context);
        this.zzb = zzgzb.zzi();
        this.zze = C.TIME_UNSET;
        zzafh zzafhVar = zzafh.zzb;
    }

    private static final void zzy(zzv zzvVar) {
        zzt zztVarZza = zzvVar.zza();
        zztVarZza.zzF(zzaeg.zzC(zzvVar.zzG));
        zztVarZza.zzQ();
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zza() {
        zzaeg zzaegVar = this.zza;
        if (zzaegVar.zzt()) {
            zzaegVar.zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzb() {
        zzaeg zzaegVar = this.zza;
        if (zzaegVar.zzt()) {
            zzaegVar.zzf();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final boolean zzd(zzv zzvVar) throws zzafj {
        return this.zza.zzi(zzvVar, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final boolean zze() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzg(boolean z) {
        this.zze = C.TIME_UNSET;
        this.zza.zzm(z);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final boolean zzh(boolean z) {
        return this.zza.zzj(false);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzi() {
        zzaeg zzaegVar = this.zza;
        zzaegVar.zzA(this.zze);
        if (zzaegVar.zzy() >= zzaegVar.zzz()) {
            zzaegVar.zzk();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final boolean zzj() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final Surface zzk() {
        zzgvz.zzh(false);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzl(zzaeh zzaehVar) {
        this.zza.zzp(zzaehVar);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzm(float f) {
        this.zza.zzq(f);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzn(List list) {
        if (this.zzb.equals(list)) {
            return;
        }
        this.zzb = zzgzb.zzp(list);
        zzv zzvVar = this.zzc;
        if (zzvVar != null) {
            zzy(zzvVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzo(long j) {
        this.zzd = j;
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzp(Surface surface, zzez zzezVar) {
        this.zza.zzc(surface, zzezVar);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzq() {
        this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzr(int i2) {
        this.zza.zzr(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzs(int i2, zzv zzvVar, long j, int i3, List list) {
        zzgvz.zzh(false);
        this.zzb = zzgzb.zzp(list);
        this.zzc = zzvVar;
        zzaeg zzaegVar = this.zza;
        zzaegVar.zzA(C.TIME_UNSET);
        zzy(zzvVar);
        long j2 = this.zze;
        long j3 = -4611686018427387904L;
        if (zzaegVar.zzt()) {
            if (j2 != C.TIME_UNSET) {
                j3 = j2 + 1;
            }
        } else if (j2 != C.TIME_UNSET) {
            return;
        }
        long j4 = j3;
        zzaegVar.zzw().zza(j4, new zzaef(j + this.zzd, i3, j4));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzt() {
        zzaeg zzaegVar = this.zza;
        if (zzaegVar.zzw().zzc() == 0) {
            zzaegVar.zzo();
            return;
        }
        zzfm zzfmVar = new zzfm(10);
        boolean z = true;
        while (zzaegVar.zzw().zzc() > 0) {
            zzaef zzaefVar = (zzaef) zzaegVar.zzw().zzd();
            zzaefVar.getClass();
            if (z) {
                int i2 = zzaefVar.zzb;
                if (i2 == 0 || i2 == 1) {
                    zzaefVar = new zzaef(zzaefVar.zza, 0, zzaefVar.zzc);
                } else {
                    zzaegVar.zzo();
                }
            }
            zzfmVar.zza(zzaefVar.zzc, zzaefVar);
            z = false;
        }
        zzaegVar.zzx(zzfmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final boolean zzu(long j, zzafi zzafiVar) {
        int i2;
        zzgvz.zzh(false);
        long j2 = j + this.zzd;
        zzaeg zzaegVar = this.zza;
        long jZzb = zzaegVar.zzv().zzb(j2);
        if (jZzb == C.TIME_UNSET || jZzb >= zzaegVar.zzu() || (i2 = this.zzf) >= 2) {
            if (zzaegVar.zzs()) {
                throw null;
            }
            return false;
        }
        this.zzf = i2 + 1;
        zzafiVar.zzb();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzv(long j, long j2) throws zzafj {
        this.zza.zzl(j + this.zzd, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzw(boolean z) {
        zzaeg zzaegVar = this.zza;
        if (zzaegVar.zzt()) {
            zzaegVar.zzn(z);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzx() {
        this.zza.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzf() {
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzc(zzafh zzafhVar, Executor executor) {
    }
}
