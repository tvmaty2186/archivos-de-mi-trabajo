package com.google.android.gms.internal.ads;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.k5c;
import defpackage.l2c;
import defpackage.v10;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhgn implements zzhgo {
    private final List zza;
    private final Map zzb;
    private final zzhgn zzc;

    private zzhgn(List list, Map map) throws GeneralSecurityException {
        this.zza = list;
        this.zzb = map;
        this.zzc = null;
    }

    public static final zzhgn zza(zzhvp zzhvpVar, zzhfz zzhfzVar) throws GeneralSecurityException {
        if (zzhvpVar == null || zzhvpVar.zzc() <= 0) {
            j2b.m("empty keyset");
            return null;
        }
        List<zzhgl> listZzl = zzl(zzhvpVar, zzhfzVar);
        if (zzk(zzhfzVar)) {
            HashSet hashSet = new HashSet();
            boolean zZzd = false;
            for (zzhgl zzhglVar : listZzl) {
                if (hashSet.contains(Integer.valueOf(zzhglVar.zzc()))) {
                    int iZzc = zzhglVar.zzc();
                    throw new GeneralSecurityException(v10.i(new StringBuilder(String.valueOf(iZzc).length() + Sdk.SDKError.Reason.TPAT_ERROR_VALUE), "KeyID ", iZzc, " is duplicated in the keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing."));
                }
                hashSet.add(Integer.valueOf(zzhglVar.zzc()));
                zZzd |= zzhglVar.zzd();
            }
            if (!zZzd) {
                j2b.m("Primary key id not found in keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
                return null;
            }
        }
        return new zzhgn(listZzl, new HashMap());
    }

    @Deprecated
    public static final zzhgn zzh(zzhgf zzhgfVar) throws GeneralSecurityException {
        zzhgt zzhgtVarZzc = zzhgfVar.zzc();
        zzhfz zzhfzVarZza = zzhhf.zza();
        zzhgi zzhgiVar = new zzhgi();
        zzhgiVar.zzb(zzhfzVarZza);
        zzhgg zzhggVar = new zzhgg(zzhgtVarZzc, null);
        zzhggVar.zzb();
        zzhggVar.zza();
        zzhgiVar.zza(zzhggVar);
        return zzhgiVar.zzc();
    }

    public static /* synthetic */ zzhgn zzj(final zzhgn zzhgnVar) {
        final zzhox zzhoxVar = (zzhox) zzhgnVar.zzf(zzhox.class);
        if (zzhoxVar == null) {
            return zzhgnVar;
        }
        zzhgj zzhgjVar = new zzhgj() { // from class: com.google.android.gms.internal.ads.zzhgm
            @Override // com.google.android.gms.internal.ads.zzhgj
            public final /* synthetic */ void zza(zzhgl zzhglVar) {
                zzhph.zza().zzb().zza(this.zza, zzhoxVar, "keyset_handle", "get_key");
            }
        };
        List<zzhgl> list = zzhgnVar.zza;
        ArrayList arrayList = new ArrayList(list.size());
        for (zzhgl zzhglVar : list) {
            arrayList.add(new zzhgl(zzhglVar.zzf(), zzhglVar.zzj(), zzhglVar.zzg(), zzhglVar.zzh(), zzhglVar.zzi(), zzhgjVar, null));
        }
        return new zzhgn(arrayList, zzhgnVar.zzb, zzhgnVar);
    }

    private static boolean zzk(zzhfz zzhfzVar) {
        return zzhfzVar.zzb(zzhqn.class) == null;
    }

    private static List zzl(zzhvp zzhvpVar, zzhfz zzhfzVar) throws GeneralSecurityException {
        zzhgc zzhouVar;
        boolean z;
        ArrayList arrayList = new ArrayList(zzhvpVar.zzc());
        for (zzhvo zzhvoVar : zzhvpVar.zzb()) {
            int iZzb = zzhvoVar.zzb();
            try {
                zzhgx zzhgxVarZzn = zzn(zzhvoVar);
                zzhgy zzhgyVar = (zzhgy) zzhfzVar.zzb(zzhgy.class);
                if (zzhgyVar == null) {
                    throw new GeneralSecurityException("Passed in configuration cannot be used to serialize into proto keyset format.");
                }
                zzhouVar = zzhgyVar.zza(zzhgxVarZzn, zzhhg.zza());
                z = false;
            } catch (GeneralSecurityException e) {
                if (zzk(zzhfzVar)) {
                    throw e;
                }
                zzhouVar = new zzhou(zzn(zzhvoVar), zzhhg.zza());
                z = true;
            }
            if (zzk(zzhfzVar) && !zzo(zzhvoVar.zzh())) {
                j2b.m("Parsing of a single key failed (wrong status) and Tink is configured via validateKeysetsOnParsing to reject such keysets.");
                return null;
            }
            arrayList.add(new zzhgl(zzhouVar, zzhvoVar.zzh(), iZzb, iZzb == zzhvpVar.zza(), z, zzhgl.zza, null));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private final zzhgn zzm() {
        zzhgn zzhgnVar = this.zzc;
        return zzhgnVar == null ? this : zzhgnVar;
    }

    private static zzhgx zzn(zzhvo zzhvoVar) throws GeneralSecurityException {
        return zzhgx.zza(zzhvoVar.zza().zza(), zzhvoVar.zza().zzb(), zzhqi.zzc(zzhvoVar.zza().zzi()), zzhqi.zzd(zzhvoVar.zzi()), zzhvoVar.zzi() == 5 ? null : Integer.valueOf(zzhvoVar.zzb()));
    }

    private static boolean zzo(int i2) {
        int i3 = i2 - 2;
        return i3 == 1 || i3 == 2 || i3 == 3;
    }

    public final String toString() {
        return zzg().toString();
    }

    public final zzhvp zzb(zzhfz zzhfzVar) throws GeneralSecurityException {
        List<zzhgl> list = this.zza;
        zzhvm zzhvmVarZzg = zzhvp.zzg();
        for (zzhgl zzhglVar : list) {
            zzhgc zzhgcVarZza = zzhglVar.zza();
            int iZzj = zzhglVar.zzj();
            int iZzc = zzhglVar.zzc();
            zzhgy zzhgyVar = (zzhgy) zzhfzVar.zzb(zzhgy.class);
            if (zzhgyVar == null) {
                j2b.m("Passed in configuration cannot be used to parse and serialize proto keysets.");
                return null;
            }
            zzhgx zzhgxVarZzb = zzhgyVar.zzb(zzhgcVarZza, zzhhg.zza());
            Integer numZzb = zzhgcVarZza.zzb();
            if (numZzb != null && numZzb.intValue() != iZzc) {
                j2b.m("Wrong ID set for key with ID requirement");
                return null;
            }
            zzhvn zzhvnVarZzc = zzhvo.zzc();
            zzhvf zzhvfVarZzc = zzhvg.zzc();
            zzhvfVarZzc.zza(zzhgxVarZzb.zzb());
            zzhvfVarZzc.zzb(zzhgxVarZzb.zzc());
            zzhvfVarZzc.zzc(zzhqi.zzb(zzhgxVarZzb.zzd()));
            zzhvnVarZzc.zzb(zzhvfVarZzc);
            zzhvnVarZzc.zzd(iZzj);
            zzhvnVarZzc.zzc(iZzc);
            zzhvnVarZzc.zze(zzhqi.zze(zzhgxVarZzb.zze()));
            zzhvmVarZzg.zzb((zzhvo) zzhvnVarZzc.zzbu());
            if (zzhglVar.zzd()) {
                zzhvmVarZzg.zza(zzhglVar.zzc());
            }
        }
        return (zzhvp) zzhvmVarZzg.zzbu();
    }

    public final zzhgl zzc() {
        for (zzhgl zzhglVar : this.zza) {
            if (zzhglVar != null && zzhglVar.zzd()) {
                if (zzhglVar.zzb() == zzhge.zza) {
                    return zzhglVar;
                }
                j2b.h("Keyset has primary which isn't enabled");
                return null;
            }
        }
        j2b.h("Keyset has no valid primary");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzhgo
    public final int zzd() {
        return this.zza.size();
    }

    public final zzhgl zze(int i2) {
        if (i2 < 0 || i2 >= zzd()) {
            int iZzd = zzd();
            l2c.i(k5c.g(i2, iZzd, "Invalid index ", " for keyset of size ", new StringBuilder(String.valueOf(i2).length() + 34 + String.valueOf(iZzd).length())));
            return null;
        }
        List list = this.zza;
        zzhgl zzhglVar = (zzhgl) list.get(i2);
        if (!zzo(zzhglVar.zzj())) {
            j2b.h(v10.i(new StringBuilder(String.valueOf(i2).length() + 42), "Keyset-Entry at position ", i2, " has wrong status"));
            return null;
        }
        if (!zzhglVar.zzi()) {
            return (zzhgl) list.get(i2);
        }
        j2b.h(v10.i(new StringBuilder(String.valueOf(i2).length() + 48), "Keyset-Entry at position ", i2, " didn't parse correctly"));
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzhgo
    public final zzhfx zzf(Class cls) {
        return (zzhfx) this.zzb.get(cls);
    }

    @Deprecated
    public final zzhvt zzg() {
        try {
            zzhvp zzhvpVarZzb = zzb(zzhhf.zza());
            int i2 = zzhhk.zza;
            zzhvq zzhvqVarZza = zzhvt.zza();
            zzhvqVarZza.zza(zzhvpVarZzb.zza());
            for (zzhvo zzhvoVar : zzhvpVarZzb.zzb()) {
                zzhvr zzhvrVarZza = zzhvs.zza();
                zzhvrVarZza.zza(zzhvoVar.zza().zza());
                zzhvrVarZza.zzc(zzhvoVar.zzh());
                zzhvrVarZza.zzd(zzhvoVar.zzi());
                zzhvrVarZza.zzb(zzhvoVar.zzb());
                zzhvqVarZza.zzb((zzhvs) zzhvrVarZza.zzbu());
            }
            return (zzhvt) zzhvqVarZza.zzbu();
        } catch (GeneralSecurityException e) {
            l2c.l("Cannot get keyset info: key cannot be serialized", e);
            return null;
        }
    }

    public final Object zzi(zzhfz zzhfzVar, Class cls) throws GeneralSecurityException {
        for (int i2 = 0; i2 < zzd(); i2++) {
            List list = this.zza;
            zzhge zzhgeVarZzb = ((zzhgl) list.get(i2)).zzb();
            zzhge zzhgeVar = zzhge.zza;
            if (zzhgeVarZzb == zzhgeVar) {
                for (int i3 = 0; i3 < zzd(); i3++) {
                    if (((zzhgl) list.get(i3)).zzi() || !zzo(((zzhgl) list.get(i3)).zzj())) {
                        zzhgc zzhgcVarZzf = ((zzhgl) list.get(i3)).zzf();
                        String strZzb = zzhgcVarZzf instanceof zzhou ? ((zzhou) zzhgcVarZzf).zzc(zzhhg.zza()).zzb() : "(unknown)";
                        StringBuilder sb = new StringBuilder(String.valueOf(strZzb).length() + String.valueOf(i3).length() + 44 + 32);
                        v10.r(i3, "Key parsing of key with index ", " and type_url ", strZzb, sb);
                        sb.append(" failed, unable to get primitive");
                        throw new GeneralSecurityException(sb.toString());
                    }
                }
                zzhgn zzhgnVarZzm = zzm();
                int i4 = zzhhk.zza;
                boolean z = false;
                for (int i5 = 0; i5 < zzhgnVarZzm.zzd(); i5++) {
                    zzhgl zzhglVarZze = zzhgnVarZzm.zze(i5);
                    if (zzhglVarZze.zzb() == zzhgeVar && zzhglVarZze.zzd()) {
                        if (z) {
                            j2b.m("keyset contains multiple primary keys");
                            return null;
                        }
                        z = true;
                    }
                }
                return zzhfzVar.zza(zzm(), cls);
            }
        }
        j2b.m("keyset must contain at least one ENABLED key");
        return null;
    }

    private zzhgn(List list, Map map, zzhgn zzhgnVar) {
        this.zza = list;
        this.zzb = map;
        this.zzc = zzhgnVar;
    }

    public /* synthetic */ zzhgn(List list, Map map, byte[] bArr) {
        this(list, map);
    }
}
