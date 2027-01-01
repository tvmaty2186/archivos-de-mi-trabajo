package com.google.android.gms.internal.ads;

import defpackage.gha;
import defpackage.j2b;
import defpackage.v10;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhgi {
    private final List zza = new ArrayList();
    private zzhfz zzb;
    private final Map zzc;
    private boolean zzd;

    public zzhgi() {
        this.zzb = zzhnl.zzb.zza() ? null : zze();
        this.zzc = new HashMap();
        this.zzd = false;
    }

    private static zzhfz zze() {
        try {
            return zzhhf.zza();
        } catch (GeneralSecurityException e) {
            gha.q(e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public final void zzd() {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            ((zzhgg) it.next()).zzd(false);
        }
    }

    public final zzhgi zza(zzhgg zzhggVar) {
        if (zzhggVar.zzh() != null) {
            j2b.h("Entry has already been added to a KeysetHandle.Builder");
            return null;
        }
        if (zzhggVar.zzc()) {
            zzd();
        }
        zzhggVar.zzi(this);
        this.zza.add(zzhggVar);
        return this;
    }

    public final zzhgi zzb(zzhfz zzhfzVar) {
        this.zzb = zzhfzVar;
        return this;
    }

    public final zzhgn zzc() throws GeneralSecurityException {
        int i2;
        byte[] bArr = null;
        if (this.zzd) {
            j2b.m("KeysetHandle.Builder#build must only be called once");
            return null;
        }
        this.zzd = true;
        List<zzhgg> list = this.zza;
        ArrayList arrayList = new ArrayList(list.size());
        int i3 = 0;
        while (i3 < list.size() - 1) {
            int i4 = i3 + 1;
            if (((zzhgg) list.get(i3)).zzg() == zzhgh.zza && ((zzhgg) list.get(i4)).zzg() != zzhgh.zza) {
                j2b.m("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
                return null;
            }
            i3 = i4;
        }
        HashSet hashSet = new HashSet();
        Integer num = null;
        for (zzhgg zzhggVar : list) {
            zzhggVar.zze();
            if (zzhggVar.zzg() == null) {
                j2b.m("No ID was set (with withFixedId or withRandomId)");
                return null;
            }
            int i5 = 3;
            if (zzhggVar.zzg() == zzhgh.zza) {
                int i6 = 0;
                while (true) {
                    if (i6 != 0 && !hashSet.contains(Integer.valueOf(i6))) {
                        break;
                    }
                    int i7 = zzhqq.zza;
                    i6 = 0;
                    while (i6 == 0) {
                        byte[] bArrZza = zzhqk.zza(4);
                        i6 = (bArrZza[3] & 255) | ((bArrZza[0] & 255) << 24) | ((bArrZza[1] & 255) << 16) | ((bArrZza[2] & 255) << 8);
                    }
                }
                i2 = i6;
            } else {
                zzhggVar.zzg();
                i2 = 0;
            }
            Integer numValueOf = Integer.valueOf(i2);
            if (hashSet.contains(numValueOf)) {
                int i8 = i2;
                throw new GeneralSecurityException(v10.i(new StringBuilder(String.valueOf(i8).length() + 31), "Id ", i8, " is used twice in the keyset"));
            }
            hashSet.add(numValueOf);
            if (this.zzb == null) {
                j2b.m("Cannot build keyset: a target Configuration is required to generate a key from Parameters. Use Builder#setConfiguration.");
                return null;
            }
            zzhgc zzhgcVarZzc = zzhpd.zza().zzc(zzhggVar.zzf(), true != zzhggVar.zzf().zza() ? null : numValueOf);
            zzhge zzhgeVarZze = zzhggVar.zze();
            zzhge zzhgeVar = zzhge.zza;
            if (!zzhgeVar.equals(zzhgeVarZze)) {
                if (zzhge.zzb.equals(zzhgeVarZze)) {
                    i5 = 4;
                } else {
                    if (!zzhge.zzc.equals(zzhgeVarZze)) {
                        j2b.h("Unknown key status");
                        return null;
                    }
                    i5 = 5;
                }
            }
            zzhgl zzhglVar = new zzhgl(zzhgcVarZzc, i5, i2, zzhggVar.zzc(), false, zzhgl.zza, null);
            if (zzhggVar.zzc()) {
                if (num != null) {
                    j2b.m("Two primaries were set");
                    return null;
                }
                if (zzhggVar.zze() != zzhgeVar) {
                    j2b.m("Primary key is not enabled");
                    return null;
                }
                num = numValueOf;
            }
            arrayList.add(zzhglVar);
        }
        if (num != null) {
            return zzhgn.zzj(new zzhgn(arrayList, this.zzc, bArr));
        }
        j2b.m("No primary was set");
        return null;
    }
}
