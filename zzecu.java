package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzecu implements zzecf {
    private final long zza;
    private final zzecj zzb;
    private final zzflh zzc;

    public zzecu(long j, Context context, zzecj zzecjVar, zzcoo zzcooVar, String str) {
        this.zza = j;
        this.zzb = zzecjVar;
        zzflj zzfljVarZzq = zzcooVar.zzq();
        zzfljVarZzq.zzc(context);
        zzfljVarZzq.zzb(str);
        this.zzc = zzfljVarZzq.zza().zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzecf
    public final void zza(com.google.android.gms.ads.internal.client.zzm zzmVar) {
        try {
            this.zzc.zzb(zzmVar, new zzecs(this));
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzecf
    public final void zzb() {
        try {
            zzflh zzflhVar = this.zzc;
            zzflhVar.zzd(new zzect(this));
            zzflhVar.zza(new vb7(null));
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e);
        }
    }

    public final /* synthetic */ long zzd() {
        return this.zza;
    }

    public final /* synthetic */ zzecj zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzecf
    public final void zzc() {
    }
}
