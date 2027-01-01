package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzwt implements zzxv {
    private final ArrayList zza = new ArrayList(1);
    private final HashSet zzb = new HashSet(1);
    private final zzyd zzc = new zzyd();
    private final zzus zzd = new zzus();

    @Nullable
    private Looper zze;

    @Nullable
    private zzbf zzf;

    @Nullable
    private zzqn zzg;

    @Nullable
    private zzaca zzh;

    public abstract void zza(@Nullable zziu zziuVar);

    public abstract void zzd();

    public final void zze(zzbf zzbfVar) {
        this.zzf = zzbfVar;
        ArrayList arrayList = this.zza;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((zzxu) arrayList.get(i2)).zza(this, zzbfVar);
        }
    }

    public final zzyd zzf(@Nullable zzxt zzxtVar) {
        return this.zzc.zza(0, zzxtVar);
    }

    public final zzyd zzg(int i2, @Nullable zzxt zzxtVar) {
        return this.zzc.zza(0, zzxtVar);
    }

    public final zzus zzh(@Nullable zzxt zzxtVar) {
        return this.zzd.zza(0, zzxtVar);
    }

    public final zzus zzi(int i2, @Nullable zzxt zzxtVar) {
        return this.zzd.zza(0, zzxtVar);
    }

    public final boolean zzj() {
        return !this.zzb.isEmpty();
    }

    public final zzqn zzk() {
        zzqn zzqnVar = this.zzg;
        zzqnVar.getClass();
        return zzqnVar;
    }

    public final zzaca zzl() {
        zzaca zzacaVar = this.zzh;
        zzacaVar.getClass();
        return zzacaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final void zzm(Handler handler, zzye zzyeVar) {
        this.zzc.zzb(handler, zzyeVar);
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final void zzn(zzye zzyeVar) {
        this.zzc.zzc(zzyeVar);
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final void zzo(Handler handler, zzut zzutVar) {
        this.zzd.zzb(handler, zzutVar);
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final void zzp(zzut zzutVar) {
        this.zzd.zzc(zzutVar);
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final void zzq(zzxu zzxuVar, zzqn zzqnVar, zzaca zzacaVar) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.zze;
        boolean z = true;
        if (looper != null && looper != looperMyLooper) {
            z = false;
        }
        zzgvz.zza(z);
        this.zzg = zzqnVar;
        this.zzh = zzacaVar;
        zzbf zzbfVar = this.zzf;
        this.zza.add(zzxuVar);
        if (this.zze == null) {
            this.zze = looperMyLooper;
            this.zzb.add(zzxuVar);
            zza(zzacaVar.zze());
        } else if (zzbfVar != null) {
            zzr(zzxuVar);
            zzxuVar.zza(this, zzbfVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final void zzr(zzxu zzxuVar) {
        this.zze.getClass();
        HashSet hashSet = this.zzb;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(zzxuVar);
        if (zIsEmpty) {
            zzN();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final void zzs(zzxu zzxuVar) {
        HashSet hashSet = this.zzb;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(zzxuVar);
        if (zIsEmpty || !hashSet.isEmpty()) {
            return;
        }
        zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final void zzt(zzxu zzxuVar) {
        ArrayList arrayList = this.zza;
        arrayList.remove(zzxuVar);
        if (!arrayList.isEmpty()) {
            zzs(zzxuVar);
            return;
        }
        this.zze = null;
        this.zzf = null;
        this.zzg = null;
        this.zzb.clear();
        zzd();
    }

    public void zzN() {
    }

    public void zzc() {
    }
}
