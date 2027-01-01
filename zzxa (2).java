package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzxa extends zzwt {
    private final HashMap zza = new HashMap();

    @Nullable
    private Handler zzb;

    @Override // com.google.android.gms.internal.ads.zzwt
    public final void zzN() {
        for (zzwz zzwzVar : this.zza.values()) {
            zzwzVar.zza.zzr(zzwzVar.zzb);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwt
    public void zza(@Nullable zziu zziuVar) {
        this.zzb = zzfq.zzd(null);
    }

    @Override // com.google.android.gms.internal.ads.zzwt
    public final void zzc() {
        for (zzwz zzwzVar : this.zza.values()) {
            zzwzVar.zza.zzs(zzwzVar.zzb);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwt
    public void zzd() {
        HashMap map = this.zza;
        for (zzwz zzwzVar : map.values()) {
            zzxv zzxvVar = zzwzVar.zza;
            zzxvVar.zzt(zzwzVar.zzb);
            zzwy zzwyVar = zzwzVar.zzc;
            zzxvVar.zzn(zzwyVar);
            zzxvVar.zzp(zzwyVar);
        }
        map.clear();
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public void zzu() throws IOException {
        Iterator it = this.zza.values().iterator();
        while (it.hasNext()) {
            ((zzwz) it.next()).zza.zzu();
        }
    }

    public abstract void zzv(Object obj, zzxv zzxvVar, zzbf zzbfVar);

    public final void zzw(final Object obj, zzxv zzxvVar) {
        HashMap map = this.zza;
        zzgvz.zza(!map.containsKey(obj));
        zzxu zzxuVar = new zzxu() { // from class: com.google.android.gms.internal.ads.zzwx
            @Override // com.google.android.gms.internal.ads.zzxu
            public final /* synthetic */ void zza(zzxv zzxvVar2, zzbf zzbfVar) {
                this.zza.zzv(obj, zzxvVar2, zzbfVar);
            }
        };
        zzwy zzwyVar = new zzwy(this, obj);
        map.put(obj, new zzwz(zzxvVar, zzxuVar, zzwyVar));
        Handler handler = this.zzb;
        handler.getClass();
        zzxvVar.zzm(handler, zzwyVar);
        Handler handler2 = this.zzb;
        handler2.getClass();
        zzxvVar.zzo(handler2, zzwyVar);
        zzxvVar.zzq(zzxuVar, zzk(), zzl());
        if (zzj()) {
            return;
        }
        zzxvVar.zzs(zzxuVar);
    }

    public int zzx(Object obj, int i2) {
        return 0;
    }

    @Nullable
    public zzxt zzy(Object obj, zzxt zzxtVar) {
        throw null;
    }

    public long zzz(Object obj, long j, @Nullable zzxt zzxtVar) {
        return j;
    }
}
