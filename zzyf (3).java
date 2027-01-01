package com.google.ads.interactivemedia.v3.internal;

import defpackage.j2b;
import defpackage.zg0;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzyf extends zzvp {
    static final zzyf zza = new zzyf();

    private zzyf() {
    }

    private static final zzvc zzb(zzabb zzabbVar, int i2) throws IOException {
        int i3 = i2 - 1;
        if (i3 == 5) {
            return new zzvh(zzabbVar.zzg());
        }
        if (i3 == 6) {
            return new zzvh(new zzww(zzabbVar.zzg()));
        }
        if (i3 == 7) {
            return new zzvh(Boolean.valueOf(zzabbVar.zzh()));
        }
        if (i3 == 8) {
            zzabbVar.zzi();
            return zzve.zza;
        }
        j2b.h("Unexpected token: ".concat(zzabc.zza(i2)));
        return null;
    }

    private static final zzvc zzc(zzabb zzabbVar, int i2) throws IOException {
        int i3 = i2 - 1;
        if (i3 == 0) {
            zzabbVar.zza();
            return new zzva();
        }
        if (i3 != 2) {
            return null;
        }
        zzabbVar.zzc();
        return new zzvf();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final /* bridge */ /* synthetic */ Object read(zzabb zzabbVar) throws IOException {
        if (zzabbVar instanceof zzyh) {
            return ((zzyh) zzabbVar).zzm();
        }
        int iZzr = zzabbVar.zzr();
        zzvc zzvcVarZzc = zzc(zzabbVar, iZzr);
        if (zzvcVarZzc == null) {
            return zzb(zzabbVar, iZzr);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (zzabbVar.zze()) {
                String strZzf = zzvcVarZzc instanceof zzvf ? zzabbVar.zzf() : null;
                int iZzr2 = zzabbVar.zzr();
                zzvc zzvcVarZzc2 = zzc(zzabbVar, iZzr2);
                zzvc zzvcVarZzb = zzvcVarZzc2 == null ? zzb(zzabbVar, iZzr2) : zzvcVarZzc2;
                if (zzvcVarZzc instanceof zzva) {
                    ((zzva) zzvcVarZzc).zza(zzvcVarZzb);
                } else {
                    ((zzvf) zzvcVarZzc).zza(strZzf, zzvcVarZzb);
                }
                if (zzvcVarZzc2 != null) {
                    arrayDeque.addLast(zzvcVarZzc);
                    zzvcVarZzc = zzvcVarZzb;
                }
            } else {
                if (zzvcVarZzc instanceof zzva) {
                    zzabbVar.zzb();
                } else {
                    zzabbVar.zzd();
                }
                if (arrayDeque.isEmpty()) {
                    return zzvcVarZzc;
                }
                zzvcVarZzc = (zzvc) arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final void write(zzabd zzabdVar, zzvc zzvcVar) throws IOException {
        if (zzvcVar == null || (zzvcVar instanceof zzve)) {
            zzabdVar.zzm();
            return;
        }
        if (zzvcVar instanceof zzvh) {
            zzvh zzvhVar = (zzvh) zzvcVar;
            if (zzvhVar.zzc()) {
                zzabdVar.zzl(zzvhVar.zzd());
                return;
            } else if (zzvhVar.zza()) {
                zzabdVar.zzh(zzvhVar.zzb());
                return;
            } else {
                zzabdVar.zzg(zzvhVar.zzf());
                return;
            }
        }
        if (zzvcVar instanceof zzva) {
            zzabdVar.zzb();
            Iterator it = ((zzva) zzvcVar).iterator();
            while (it.hasNext()) {
                write(zzabdVar, (zzvc) it.next());
            }
            zzabdVar.zzc();
            return;
        }
        if (!(zzvcVar instanceof zzvf)) {
            zg0.p("Couldn't write ".concat(String.valueOf(zzvcVar.getClass())));
            return;
        }
        zzabdVar.zzd();
        for (Map.Entry entry : ((zzvf) zzvcVar).zzb()) {
            zzabdVar.zzf((String) entry.getKey());
            write(zzabdVar, (zzvc) entry.getValue());
        }
        zzabdVar.zze();
    }
}
