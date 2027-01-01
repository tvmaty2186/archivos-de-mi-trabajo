package com.google.ads.interactivemedia.v3.internal;

import defpackage.zg0;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzwp implements Cloneable, zzvq {
    public static final zzwp zza = new zzwp();
    private List zzb;
    private final List zzc;

    public zzwp() {
        List list = Collections.EMPTY_LIST;
        this.zzb = list;
        this.zzc = list;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvq
    public final zzvp zza(zzux zzuxVar, zzaaz zzaazVar) {
        Class clsZza = zzaazVar.zza();
        boolean zZzd = zzd(clsZza, true);
        boolean zZzd2 = zzd(clsZza, false);
        if (zZzd || zZzd2) {
            return new zzwo(this, zZzd2, zZzd, zzuxVar, zzaazVar);
        }
        return null;
    }

    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzwp clone() {
        try {
            return (zzwp) super.clone();
        } catch (CloneNotSupportedException e) {
            zg0.o(e);
            return null;
        }
    }

    public final boolean zzc(Field field, boolean z) {
        if ((field.getModifiers() & 136) != 0 || field.isSynthetic() || zzd(field.getType(), z)) {
            return true;
        }
        List<zzpb> list = z ? this.zzb : this.zzc;
        if (list.isEmpty()) {
            return false;
        }
        for (zzpb zzpbVar : list) {
            zzpa zzpaVar = (zzpa) zzuq.zza(field).getAnnotation(zzpa.class);
            if (zzpaVar != null && Arrays.asList(zzpaVar.zzb()).contains(zzuq.zzb(field))) {
                return true;
            }
        }
        return false;
    }

    public final boolean zzd(Class cls, boolean z) {
        List<zzpb> list;
        if (z) {
            list = this.zzb;
        } else {
            if (!Enum.class.isAssignableFrom(cls) && zzaap.zze(cls)) {
                return true;
            }
            list = this.zzc;
        }
        for (zzpb zzpbVar : list) {
        }
        return false;
    }

    public final zzwp zze(zzpb zzpbVar, boolean z, boolean z2) {
        zzwp zzwpVarClone = clone();
        ArrayList arrayList = new ArrayList(this.zzb);
        zzwpVarClone.zzb = arrayList;
        arrayList.add(zzpbVar);
        return zzwpVarClone;
    }
}
