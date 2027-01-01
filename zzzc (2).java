package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzzc<T> extends zzvp<T> {
    private final zzux zza;
    private final zzvp zzb;
    private final Type zzc;

    public zzzc(zzux zzuxVar, zzvp zzvpVar, Type type) {
        this.zza = zzuxVar;
        this.zzb = zzvpVar;
        this.zzc = type;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final T read(zzabb zzabbVar) throws IOException {
        return (T) this.zzb.read(zzabbVar);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x003b  */
    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final void write(zzabd zzabdVar, T t) throws IOException {
        zzvp zzvpVarZzb;
        Type type = this.zzc;
        Type type2 = (t == null || !((type instanceof Class) || (type instanceof TypeVariable))) ? type : t.getClass();
        zzvp zzvpVar = this.zzb;
        if (type2 != type) {
            zzvp zzvpVarZzb2 = this.zza.zzb(zzaaz.zzc(type2));
            if (zzvpVarZzb2 instanceof zzys) {
                zzvp zzvpVar2 = zzvpVar;
                while ((zzvpVar2 instanceof zzyy) && (zzvpVarZzb = ((zzyy) zzvpVar2).zzb()) != zzvpVar2) {
                    zzvpVar2 = zzvpVarZzb;
                }
                if (zzvpVar2 instanceof zzys) {
                    zzvpVar = zzvpVarZzb2;
                }
            } else {
                zzvpVar = zzvpVarZzb2;
            }
        }
        zzvpVar.write(zzabdVar, t);
    }
}
