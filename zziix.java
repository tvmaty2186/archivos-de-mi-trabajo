package com.google.android.gms.internal.ads;

import defpackage.gha;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zziix implements Iterator {
    private final ArrayDeque zza;
    private zzifu zzb;

    public /* synthetic */ zziix(zzifx zzifxVar, byte[] bArr) {
        if (!(zzifxVar instanceof zziiy)) {
            this.zza = null;
            this.zzb = (zzifu) zzifxVar;
            return;
        }
        zziiy zziiyVar = (zziiy) zzifxVar;
        ArrayDeque arrayDeque = new ArrayDeque(zziiyVar.zzp());
        this.zza = arrayDeque;
        arrayDeque.push(zziiyVar);
        this.zzb = zzb(zziiyVar.zzo());
    }

    private final zzifu zzb(zzifx zzifxVar) {
        while (zzifxVar instanceof zziiy) {
            zziiy zziiyVar = (zziiy) zzifxVar;
            this.zza.push(zziiyVar);
            zzifxVar = zziiyVar.zzo();
        }
        return (zzifu) zzifxVar;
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
    public final zzifu next() {
        zzifu zzifuVarZzb;
        zzifu zzifuVar = this.zzb;
        zzifu zzifuVar2 = null;
        if (zzifuVar == null) {
            gha.e();
            return null;
        }
        do {
            ArrayDeque arrayDeque = this.zza;
            if (arrayDeque != null && !arrayDeque.isEmpty()) {
                zzifuVarZzb = zzb(((zziiy) arrayDeque.pop()).zzF());
            }
            this.zzb = zzifuVar2;
            return zzifuVar;
        } while (zzifuVarZzb.zzs());
        zzifuVar2 = zzifuVarZzb;
        this.zzb = zzifuVar2;
        return zzifuVar;
    }
}
