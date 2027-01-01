package com.google.android.gms.internal.pal;

import defpackage.j2b;
import defpackage.zg0;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaam extends zzzg {
    private static final zzyy zze(zzabc zzabcVar, int i2) throws IOException {
        int i3 = i2 - 1;
        if (i3 == 5) {
            return new zzzd(zzabcVar.zzd());
        }
        if (i3 == 6) {
            return new zzzd(new zzzj(zzabcVar.zzd()));
        }
        if (i3 == 7) {
            return new zzzd(Boolean.valueOf(zzabcVar.zzk()));
        }
        if (i3 == 8) {
            zzabcVar.zzi();
            return zzza.zza;
        }
        zzabd.zza(i2);
        j2b.h("Unexpected token: ".concat(zzabd.zza(i2)));
        return null;
    }

    private static final zzyy zzf(zzabc zzabcVar, int i2) throws IOException {
        int i3 = i2 - 1;
        if (i3 == 0) {
            zzabcVar.zze();
            return new zzyx();
        }
        if (i3 != 2) {
            return null;
        }
        zzabcVar.zzf();
        return new zzzb();
    }

    @Override // com.google.android.gms.internal.pal.zzzg
    public final /* bridge */ /* synthetic */ Object zza(zzabc zzabcVar) throws IOException {
        int iZzl = zzabcVar.zzl();
        zzyy zzyyVarZzf = zzf(zzabcVar, iZzl);
        if (zzyyVarZzf == null) {
            return zze(zzabcVar, iZzl);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (zzabcVar.zzj()) {
                String strZzc = zzyyVarZzf instanceof zzzb ? zzabcVar.zzc() : null;
                int iZzl2 = zzabcVar.zzl();
                zzyy zzyyVarZzf2 = zzf(zzabcVar, iZzl2);
                zzyy zzyyVarZze = zzyyVarZzf2 == null ? zze(zzabcVar, iZzl2) : zzyyVarZzf2;
                if (zzyyVarZzf instanceof zzyx) {
                    ((zzyx) zzyyVarZzf).zze(zzyyVarZze);
                } else {
                    ((zzzb) zzyyVarZzf).zzh(strZzc, zzyyVarZze);
                }
                if (zzyyVarZzf2 != null) {
                    arrayDeque.addLast(zzyyVarZzf);
                    zzyyVarZzf = zzyyVarZze;
                }
            } else {
                if (zzyyVarZzf instanceof zzyx) {
                    zzabcVar.zzg();
                } else {
                    zzabcVar.zzh();
                }
                if (arrayDeque.isEmpty()) {
                    return zzyyVarZzf;
                }
                zzyyVarZzf = (zzyy) arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.android.gms.internal.pal.zzzg
    /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final void zzb(zzabe zzabeVar, zzyy zzyyVar) throws IOException {
        if (zzyyVar == null || (zzyyVar instanceof zzza)) {
            zzabeVar.zzf();
            return;
        }
        if (zzyyVar instanceof zzzd) {
            zzzd zzzdVar = (zzzd) zzyyVar;
            if (zzzdVar.zzg()) {
                zzabeVar.zzg(zzzdVar.zzb());
                return;
            } else if (zzzdVar.zze()) {
                zzabeVar.zzi(zzzdVar.zzc());
                return;
            } else {
                zzabeVar.zzh(zzzdVar.zzd());
                return;
            }
        }
        if (zzyyVar instanceof zzyx) {
            zzabeVar.zza();
            Iterator it = ((zzyx) zzyyVar).iterator();
            while (it.hasNext()) {
                zzb(zzabeVar, (zzyy) it.next());
            }
            zzabeVar.zzc();
            return;
        }
        if (!(zzyyVar instanceof zzzb)) {
            Class<?> cls = zzyyVar.getClass();
            cls.toString();
            zg0.p("Couldn't write ".concat(String.valueOf(cls)));
            return;
        }
        zzabeVar.zzb();
        for (Map.Entry entry : zzyyVar.zzf().zzg()) {
            zzabeVar.zze((String) entry.getKey());
            zzb(zzabeVar, (zzyy) entry.getValue());
        }
        zzabeVar.zzd();
    }
}
