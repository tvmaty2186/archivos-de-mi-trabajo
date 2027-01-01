package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.zg0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zziee {
    @Deprecated
    public zziee() {
    }

    public final String toString() {
        try {
            StringBuilder sb = new StringBuilder();
            zzifc zzifcVar = new zzifc(zziex.zza(sb));
            zzifcVar.zza(zziej.LENIENT);
            zziey.zza.zza(zzifcVar, this);
            return sb.toString();
        } catch (IOException e) {
            zg0.o(e);
            return null;
        }
    }

    public String zzd() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final zzieg zze() {
        if (this instanceof zzieg) {
            return (zzieg) this;
        }
        j2b.h("Not a JSON Object: ".concat(toString()));
        return null;
    }

    public final zzied zzf() {
        if (this instanceof zzied) {
            return (zzied) this;
        }
        j2b.h("Not a JSON Array: ".concat(toString()));
        return null;
    }

    public final zziei zzg() {
        if (this instanceof zziei) {
            return (zziei) this;
        }
        j2b.h("Not a JSON Primitive: ".concat(toString()));
        return null;
    }
}
