package com.google.ads.interactivemedia.v3.internal;

import defpackage.j2b;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzyp extends zzvp {
    private static final zzvq zza = new zzyo(1);
    private final zzux zzb;
    private final int zzc;

    public /* synthetic */ zzyp(zzux zzuxVar, int i2, byte[] bArr) {
        this.zzb = zzuxVar;
        this.zzc = i2;
    }

    public static zzvq zza(int i2) {
        return i2 == 1 ? zza : new zzyo(0);
    }

    private final Object zzb(zzabb zzabbVar, int i2) throws IOException {
        int i3 = i2 - 1;
        if (i3 == 5) {
            return zzabbVar.zzg();
        }
        if (i3 == 6) {
            return zzvn.zza(this.zzc, zzabbVar);
        }
        if (i3 == 7) {
            return Boolean.valueOf(zzabbVar.zzh());
        }
        if (i3 == 8) {
            zzabbVar.zzi();
            return null;
        }
        j2b.h("Unexpected token: ".concat(zzabc.zza(i2)));
        return null;
    }

    private static final Object zzc(zzabb zzabbVar, int i2) throws IOException {
        int i3 = i2 - 1;
        if (i3 == 0) {
            zzabbVar.zza();
            return new ArrayList();
        }
        if (i3 != 2) {
            return null;
        }
        zzabbVar.zzc();
        return new zzxe();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final Object read(zzabb zzabbVar) throws IOException {
        int iZzr = zzabbVar.zzr();
        Object objZzc = zzc(zzabbVar, iZzr);
        if (objZzc == null) {
            return zzb(zzabbVar, iZzr);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (zzabbVar.zze()) {
                String strZzf = objZzc instanceof Map ? zzabbVar.zzf() : null;
                int iZzr2 = zzabbVar.zzr();
                Object objZzc2 = zzc(zzabbVar, iZzr2);
                Object objZzb = objZzc2 == null ? zzb(zzabbVar, iZzr2) : objZzc2;
                if (objZzc instanceof List) {
                    ((List) objZzc).add(objZzb);
                } else {
                    ((Map) objZzc).put(strZzf, objZzb);
                }
                if (objZzc2 != null) {
                    arrayDeque.addLast(objZzc);
                    objZzc = objZzb;
                }
            } else {
                if (objZzc instanceof List) {
                    zzabbVar.zzb();
                } else {
                    zzabbVar.zzd();
                }
                if (arrayDeque.isEmpty()) {
                    return objZzc;
                }
                objZzc = arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final void write(zzabd zzabdVar, Object obj) throws IOException {
        if (obj == null) {
            zzabdVar.zzm();
            return;
        }
        zzvp zzvpVarZzb = this.zzb.zzb(zzaaz.zzd(obj.getClass()));
        if (!(zzvpVarZzb instanceof zzyp)) {
            zzvpVarZzb.write(zzabdVar, obj);
        } else {
            zzabdVar.zzd();
            zzabdVar.zze();
        }
    }
}
