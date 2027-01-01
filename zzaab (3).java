package com.google.ads.interactivemedia.v3.internal;

import defpackage.dv9;
import defpackage.js1;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaab extends zzvp {
    final /* synthetic */ zzvp zza;
    final /* synthetic */ Class zzb;

    public zzaab(zzaac zzaacVar, zzvp zzvpVar, Class cls) {
        this.zza = zzvpVar;
        this.zzb = cls;
        Objects.requireNonNull(zzaacVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final Object read(zzabb zzabbVar) throws IOException {
        Object obj = this.zza.read(zzabbVar);
        if (obj != null) {
            Class cls = this.zzb;
            if (!cls.isInstance(obj)) {
                Class<?> cls2 = obj.getClass();
                String name = cls.getName();
                String name2 = cls2.getName();
                String strZzq = zzabbVar.zzq();
                StringBuilder sb = new StringBuilder(js1.d(name.length() + 20, 10, name2) + strZzq.length());
                dv9.x(sb, "Expected a ", name, " but was ", name2);
                throw new zzvk(dv9.l(sb, "; at path ", strZzq));
            }
        }
        return obj;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final void write(zzabd zzabdVar, Object obj) throws IOException {
        this.zza.write(zzabdVar, obj);
    }
}
