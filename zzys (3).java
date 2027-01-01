package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzys<T, A> extends zzvp<T> {
    private final zzyv zza;

    public zzys(zzyv zzyvVar) {
        this.zza = zzyvVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final T read(zzabb zzabbVar) throws IOException {
        if (zzabbVar.zzr() == 9) {
            zzabbVar.zzi();
            return null;
        }
        Object objZza = zza();
        Map map = this.zza.zzb;
        try {
            zzabbVar.zzc();
            while (zzabbVar.zze()) {
                zzyt zzytVar = (zzyt) map.get(zzabbVar.zzf());
                if (zzytVar == null) {
                    zzabbVar.zzn();
                } else {
                    zzb(objZza, zzabbVar, zzytVar);
                }
            }
            zzabbVar.zzd();
            return (T) zzc(objZza);
        } catch (IllegalAccessException e) {
            throw zzaap.zzk(e);
        } catch (IllegalStateException e2) {
            throw new zzvk(e2);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final void write(zzabd zzabdVar, T t) throws IOException {
        if (t == null) {
            zzabdVar.zzm();
            return;
        }
        zzabdVar.zzd();
        try {
            Iterator it = this.zza.zzc.iterator();
            while (it.hasNext()) {
                ((zzyt) it.next()).zza(zzabdVar, t);
            }
            zzabdVar.zze();
        } catch (IllegalAccessException e) {
            throw zzaap.zzk(e);
        }
    }

    public abstract Object zza();

    public abstract void zzb(Object obj, zzabb zzabbVar, zzyt zzytVar) throws IllegalAccessException, IOException;

    public abstract Object zzc(Object obj);
}
