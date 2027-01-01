package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import defpackage.zu5;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfrs {
    public static boolean zza(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.matches((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkp), str);
    }

    public static void zzb(zu5 zu5Var, zzfrj zzfrjVar) {
        if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
            zzheh.zzs(zzhdy.zzw(zu5Var), new zzfro(zzfrjVar), zzcgv.zzh);
        }
    }

    public static zzfpv zzc(final zzfrj zzfrjVar) {
        return new zzfpv() { // from class: com.google.android.gms.internal.ads.zzfrr
            @Override // com.google.android.gms.internal.ads.zzfpv
            public final /* synthetic */ Object zza(Object obj) {
                if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
                    zzfrjVar.zza();
                }
                return obj;
            }
        };
    }

    public static void zzd(zu5 zu5Var, zzfrt zzfrtVar, zzfrj zzfrjVar) {
        zzh(zu5Var, zzfrtVar, zzfrjVar, false);
    }

    public static void zze(zu5 zu5Var, zzfrt zzfrtVar, zzfrj zzfrjVar) {
        zzh(zu5Var, zzfrtVar, zzfrjVar, true);
    }

    public static void zzf(zu5 zu5Var, zzfrt zzfrtVar, zzfrj zzfrjVar) {
        if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
            zzheh.zzs(zzhdy.zzw(zu5Var), new zzfrq(zzfrtVar, zzfrjVar), zzcgv.zzh);
        }
    }

    public static int zzg(zzfmj zzfmjVar) {
        int iZzg = com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzg(zzfmjVar) - 1;
        return (iZzg == 0 || iZzg == 1) ? 7 : 23;
    }

    private static void zzh(zu5 zu5Var, zzfrt zzfrtVar, zzfrj zzfrjVar, boolean z) {
        if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
            zzheh.zzs(zzhdy.zzw(zu5Var), new zzfrp(zzfrtVar, zzfrjVar, z), zzcgv.zzh);
        }
    }
}
