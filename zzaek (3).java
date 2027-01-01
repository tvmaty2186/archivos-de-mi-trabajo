package com.google.ads.interactivemedia.v3.internal;

import defpackage.gha;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaek implements Iterator {
    private final ArrayDeque zza;
    private zzabr zzb;

    public /* synthetic */ zzaek(zzabt zzabtVar, byte[] bArr) {
        if (!(zzabtVar instanceof zzael)) {
            this.zza = null;
            this.zzb = (zzabr) zzabtVar;
            return;
        }
        zzael zzaelVar = (zzael) zzabtVar;
        ArrayDeque arrayDeque = new ArrayDeque(zzaelVar.zzf());
        this.zza = arrayDeque;
        arrayDeque.push(zzaelVar);
        this.zzb = zzb(zzaelVar.zzu());
    }

    private final zzabr zzb(zzabt zzabtVar) {
        while (zzabtVar instanceof zzael) {
            zzael zzaelVar = (zzael) zzabtVar;
            this.zza.push(zzaelVar);
            zzabtVar = zzaelVar.zzu();
        }
        return (zzabr) zzabtVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzabr next() {
        zzabr zzabrVarZzb;
        zzabr zzabrVar = this.zzb;
        zzabr zzabrVar2 = null;
        if (zzabrVar == null) {
            gha.e();
            return null;
        }
        do {
            ArrayDeque arrayDeque = this.zza;
            if (arrayDeque != null && !arrayDeque.isEmpty()) {
                zzabrVarZzb = zzb(((zzael) arrayDeque.pop()).zzv());
            }
            this.zzb = zzabrVar2;
            return zzabrVar;
        } while (zzabrVarZzb.zzc() == 0);
        zzabrVar2 = zzabrVarZzb;
        this.zzb = zzabrVar2;
        return zzabrVar;
    }
}
