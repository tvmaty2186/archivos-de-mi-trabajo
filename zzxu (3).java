package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzxu extends zzvp {
    public static final zzvq zza = new zzxt();
    private final Class zzb;
    private final zzvp zzc;

    public zzxu(zzux zzuxVar, zzvp zzvpVar, Class cls) {
        this.zzc = new zzzc(zzuxVar, zzvpVar, cls);
        this.zzb = cls;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final Object read(zzabb zzabbVar) throws IOException {
        if (zzabbVar.zzr() == 9) {
            zzabbVar.zzi();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        zzabbVar.zza();
        while (zzabbVar.zze()) {
            arrayList.add(this.zzc.read(zzabbVar));
        }
        zzabbVar.zzb();
        int size = arrayList.size();
        Class cls = this.zzb;
        if (!cls.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
        }
        Object objNewInstance = Array.newInstance((Class<?>) cls, size);
        for (int i2 = 0; i2 < size; i2++) {
            Array.set(objNewInstance, i2, arrayList.get(i2));
        }
        return objNewInstance;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final void write(zzabd zzabdVar, Object obj) throws IOException {
        if (obj == null) {
            zzabdVar.zzm();
            return;
        }
        zzabdVar.zzb();
        int length = Array.getLength(obj);
        for (int i2 = 0; i2 < length; i2++) {
            this.zzc.write(zzabdVar, Array.get(obj, i2));
        }
        zzabdVar.zzc();
    }
}
