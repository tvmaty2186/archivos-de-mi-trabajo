package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzxv extends zzvp {
    private final zzvp zza;
    private final zzxg zzb;

    public zzxv(zzvp zzvpVar, zzxg zzxgVar) {
        this.zza = zzvpVar;
        this.zzb = zzxgVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final /* bridge */ /* synthetic */ Object read(zzabb zzabbVar) throws IOException {
        if (zzabbVar.zzr() == 9) {
            zzabbVar.zzi();
            return null;
        }
        Collection collection = (Collection) this.zzb.zza();
        zzabbVar.zza();
        while (zzabbVar.zze()) {
            collection.add(this.zza.read(zzabbVar));
        }
        zzabbVar.zzb();
        return collection;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final /* bridge */ /* synthetic */ void write(zzabd zzabdVar, Object obj) throws IOException {
        Collection collection = (Collection) obj;
        if (collection == null) {
            zzabdVar.zzm();
            return;
        }
        zzabdVar.zzb();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            this.zza.write(zzabdVar, it.next());
        }
        zzabdVar.zzc();
    }
}
