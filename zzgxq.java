package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
class zzgxq extends zzgxo implements List {
    final /* synthetic */ zzgxr zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgxq(zzgxr zzgxrVar, Object obj, List list, zzgxo zzgxoVar) {
        super(zzgxrVar, obj, list, zzgxoVar);
        Objects.requireNonNull(zzgxrVar);
        this.zzf = zzgxrVar;
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        zza();
        boolean zIsEmpty = this.zzb.isEmpty();
        ((List) this.zzb).add(i2, obj);
        zzgxr zzgxrVar = this.zzf;
        zzgxrVar.zzq(zzgxrVar.zzp() + 1);
        if (zIsEmpty) {
            zzc();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.zzb).addAll(i2, collection);
        if (zAddAll) {
            int size2 = this.zzb.size();
            zzgxr zzgxrVar = this.zzf;
            zzgxrVar.zzq(zzgxrVar.zzp() + (size2 - size));
            if (size == 0) {
                zzc();
                return true;
            }
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        zza();
        return ((List) this.zzb).get(i2);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        zza();
        return ((List) this.zzb).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        zza();
        return ((List) this.zzb).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        zza();
        return new zzgxp(this);
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        zza();
        Object objRemove = ((List) this.zzb).remove(i2);
        zzgxr zzgxrVar = this.zzf;
        zzgxrVar.zzq(zzgxrVar.zzp() - 1);
        zzb();
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        zza();
        return ((List) this.zzb).set(i2, obj);
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        zza();
        List listSubList = ((List) this.zzb).subList(i2, i3);
        zzgxo zzgxoVar = this.zzc;
        if (zzgxoVar == null) {
            zzgxoVar = this;
        }
        return this.zzf.zzg(this.zza, listSubList, zzgxoVar);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        zza();
        return new zzgxp(this, i2);
    }
}
