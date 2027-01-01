package com.google.android.gms.internal.ads;

import defpackage.ho3;
import defpackage.j2b;
import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhog extends zziek {
    public static final zziee zza(zzifa zzifaVar) throws IOException {
        String strZzh;
        int iZzm = zzifaVar.zzm();
        zziee zzieeVarZzc = zzc(zzifaVar, iZzm);
        if (zzieeVarZzc == null) {
            return zzb(zzifaVar, iZzm);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (zzifaVar.zzf()) {
                if (zzieeVarZzc instanceof zzieg) {
                    strZzh = zzifaVar.zzh();
                    if (!zzhoi.zza(strZzh)) {
                        ho3.h("illegal characters in string");
                        return null;
                    }
                } else {
                    strZzh = null;
                }
                int iZzm2 = zzifaVar.zzm();
                zziee zzieeVarZzc2 = zzc(zzifaVar, iZzm2);
                zziee zzieeVarZzb = zzieeVarZzc2 == null ? zzb(zzifaVar, iZzm2) : zzieeVarZzc2;
                if (zzieeVarZzc instanceof zzied) {
                    ((zzied) zzieeVarZzc).zza(zzieeVarZzb);
                } else {
                    zzieg zziegVar = (zzieg) zzieeVarZzc;
                    if (zziegVar.zzc(strZzh)) {
                        ho3.h("duplicate key: ".concat(String.valueOf(strZzh)));
                        return null;
                    }
                    zziegVar.zza(strZzh, zzieeVarZzb);
                }
                if (zzieeVarZzc2 != null) {
                    arrayDeque.addLast(zzieeVarZzc);
                    if (arrayDeque.size() > 100) {
                        ho3.h("too many recursions");
                        return null;
                    }
                    zzieeVarZzc = zzieeVarZzb;
                } else {
                    continue;
                }
            } else {
                if (zzieeVarZzc instanceof zzied) {
                    zzifaVar.zzc();
                } else {
                    zzifaVar.zze();
                }
                if (arrayDeque.isEmpty()) {
                    return zzieeVarZzc;
                }
                zzieeVarZzc = (zziee) arrayDeque.removeLast();
            }
        }
    }

    private static final zziee zzb(zzifa zzifaVar, int i2) throws IOException {
        int i3 = i2 - 1;
        if (i3 == 5) {
            String strZzi = zzifaVar.zzi();
            if (zzhoi.zza(strZzi)) {
                return new zziei(strZzi);
            }
            ho3.h("illegal characters in string");
            return null;
        }
        if (i3 == 6) {
            return new zziei(new zzhoh(zzifaVar.zzi()));
        }
        if (i3 == 7) {
            return new zziei(Boolean.valueOf(zzifaVar.zzj()));
        }
        if (i3 == 8) {
            zzifaVar.zzk();
            return zzief.zza;
        }
        j2b.h("Unexpected token: ".concat(zzifb.zza(i2)));
        return null;
    }

    private static final zziee zzc(zzifa zzifaVar, int i2) throws IOException {
        int i3 = i2 - 1;
        if (i3 == 0) {
            zzifaVar.zzb();
            return new zzied();
        }
        if (i3 != 2) {
            return null;
        }
        zzifaVar.zzd();
        return new zzieg();
    }
}
