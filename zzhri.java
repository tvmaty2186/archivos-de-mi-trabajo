package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhri {
    public static final /* synthetic */ int zza = 0;
    private static final zzhqb zzb = zzhqb.zzd(zzhre.zza, zzhrd.class, zzhra.class);
    private static final zzhqb zzc = zzhqb.zzd(zzhrh.zza, zzhrd.class, zzhgs.class);
    private static final zzhgd zzd;
    private static final zzhpe zze;
    private static final zzhoj zzf;
    private static final int zzg;

    static {
        int i2 = zzhva.zza;
        zzd = zzhos.zzf("type.googleapis.com/google.crypto.tink.HmacKey", zzhgs.class, 3, zzihc.zzbt(zzhva.class));
        zze = zzhrg.zza;
        zzf = zzhrf.zza;
        zzg = 2;
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        int i2 = zzg;
        if (!zzhnn.zza(i2)) {
            j2b.m("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        int i3 = zzhsn.zza;
        zzhsn.zze(zzhpn.zza());
        zzhpj.zza().zzb(zzb);
        zzhpj.zza().zzb(zzc);
        zzhpi zzhpiVarZza = zzhpi.zza();
        HashMap map = new HashMap();
        map.put("HMAC_SHA256_128BITTAG", zzhrz.zza);
        zzhrj zzhrjVar = new zzhrj(null);
        zzhrjVar.zza(32);
        zzhrjVar.zzb(16);
        zzhrl zzhrlVar = zzhrl.zzd;
        zzhrjVar.zzc(zzhrlVar);
        zzhrk zzhrkVar = zzhrk.zzc;
        zzhrjVar.zzd(zzhrkVar);
        map.put("HMAC_SHA256_128BITTAG_RAW", zzhrjVar.zze());
        zzhrj zzhrjVar2 = new zzhrj(null);
        zzhrjVar2.zza(32);
        zzhrjVar2.zzb(32);
        zzhrl zzhrlVar2 = zzhrl.zza;
        zzhrjVar2.zzc(zzhrlVar2);
        zzhrjVar2.zzd(zzhrkVar);
        map.put("HMAC_SHA256_256BITTAG", zzhrjVar2.zze());
        zzhrj zzhrjVar3 = new zzhrj(null);
        zzhrjVar3.zza(32);
        zzhrjVar3.zzb(32);
        zzhrjVar3.zzc(zzhrlVar);
        zzhrjVar3.zzd(zzhrkVar);
        map.put("HMAC_SHA256_256BITTAG_RAW", zzhrjVar3.zze());
        zzhrj zzhrjVar4 = new zzhrj(null);
        zzhrjVar4.zza(64);
        zzhrjVar4.zzb(16);
        zzhrjVar4.zzc(zzhrlVar2);
        zzhrk zzhrkVar2 = zzhrk.zze;
        zzhrjVar4.zzd(zzhrkVar2);
        map.put("HMAC_SHA512_128BITTAG", zzhrjVar4.zze());
        zzhrj zzhrjVar5 = new zzhrj(null);
        zzhrjVar5.zza(64);
        zzhrjVar5.zzb(16);
        zzhrjVar5.zzc(zzhrlVar);
        zzhrjVar5.zzd(zzhrkVar2);
        map.put("HMAC_SHA512_128BITTAG_RAW", zzhrjVar5.zze());
        zzhrj zzhrjVar6 = new zzhrj(null);
        zzhrjVar6.zza(64);
        zzhrjVar6.zzb(32);
        zzhrjVar6.zzc(zzhrlVar2);
        zzhrjVar6.zzd(zzhrkVar2);
        map.put("HMAC_SHA512_256BITTAG", zzhrjVar6.zze());
        zzhrj zzhrjVar7 = new zzhrj(null);
        zzhrjVar7.zza(64);
        zzhrjVar7.zzb(32);
        zzhrjVar7.zzc(zzhrlVar);
        zzhrjVar7.zzd(zzhrkVar2);
        map.put("HMAC_SHA512_256BITTAG_RAW", zzhrjVar7.zze());
        map.put("HMAC_SHA512_512BITTAG", zzhrz.zzb);
        zzhrj zzhrjVar8 = new zzhrj(null);
        zzhrjVar8.zza(64);
        zzhrjVar8.zzb(64);
        zzhrjVar8.zzc(zzhrlVar);
        zzhrjVar8.zzd(zzhrkVar2);
        map.put("HMAC_SHA512_512BITTAG_RAW", zzhrjVar8.zze());
        zzhpiVarZza.zzd(Collections.unmodifiableMap(map));
        zzhpd.zza().zzb(zzf, zzhrm.class);
        zzhpf.zza().zzb(zze, zzhrm.class);
        zzhok.zza().zzf(zzd, i2, true);
    }
}
