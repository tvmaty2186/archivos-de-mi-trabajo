package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzekw extends zzekx {
    private static final SparseArray zzg;
    private final Context zzb;
    private final zzddh zzc;
    private final TelephonyManager zzd;
    private final zzeko zze;
    private zzbiw.zzq zzf;

    static {
        SparseArray sparseArray = new SparseArray();
        zzg = sparseArray;
        sparseArray.put(NetworkInfo.DetailedState.CONNECTED.ordinal(), zzbiw.zzaf.zzd.CONNECTED);
        int iOrdinal = NetworkInfo.DetailedState.AUTHENTICATING.ordinal();
        zzbiw.zzaf.zzd zzdVar = zzbiw.zzaf.zzd.CONNECTING;
        sparseArray.put(iOrdinal, zzdVar);
        sparseArray.put(NetworkInfo.DetailedState.CONNECTING.ordinal(), zzdVar);
        sparseArray.put(NetworkInfo.DetailedState.OBTAINING_IPADDR.ordinal(), zzdVar);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTING.ordinal(), zzbiw.zzaf.zzd.DISCONNECTING);
        int iOrdinal2 = NetworkInfo.DetailedState.BLOCKED.ordinal();
        zzbiw.zzaf.zzd zzdVar2 = zzbiw.zzaf.zzd.DISCONNECTED;
        sparseArray.put(iOrdinal2, zzdVar2);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTED.ordinal(), zzdVar2);
        sparseArray.put(NetworkInfo.DetailedState.FAILED.ordinal(), zzdVar2);
        sparseArray.put(NetworkInfo.DetailedState.IDLE.ordinal(), zzdVar2);
        sparseArray.put(NetworkInfo.DetailedState.SCANNING.ordinal(), zzdVar2);
        sparseArray.put(NetworkInfo.DetailedState.SUSPENDED.ordinal(), zzbiw.zzaf.zzd.SUSPENDED);
        sparseArray.put(NetworkInfo.DetailedState.CAPTIVE_PORTAL_CHECK.ordinal(), zzdVar);
        sparseArray.put(NetworkInfo.DetailedState.VERIFYING_POOR_LINK.ordinal(), zzdVar);
    }

    public zzekw(Context context, zzddh zzddhVar, zzeko zzekoVar, zzekk zzekkVar, com.google.android.gms.ads.internal.util.zzg zzgVar) {
        super(zzekkVar, zzgVar);
        this.zzb = context;
        this.zzc = zzddhVar;
        this.zze = zzekoVar;
        this.zzd = (TelephonyManager) context.getSystemService("phone");
    }

    public static final /* synthetic */ zzbiw.zzaf.zzd zze(Bundle bundle) {
        return (zzbiw.zzaf.zzd) zzg.get(zzfmy.zza(zzfmy.zza(bundle, "device"), "network").getInt("active_network_state", -1), zzbiw.zzaf.zzd.UNSPECIFIED);
    }

    private static final zzbiw.zzq zzg(boolean z) {
        return z ? zzbiw.zzq.ENUM_TRUE : zzbiw.zzq.ENUM_FALSE;
    }

    public final void zza(boolean z) {
        zzheh.zzs(this.zzc.zza(new Bundle()), new zzekv(this, z), zzcgv.zzh);
    }

    public final /* synthetic */ zzbiw.zzab zzb(Bundle bundle) {
        zzbiw.zzab.zzb zzbVar;
        zzbiw.zzab.zza zzaVarZzq = zzbiw.zzab.zzq();
        int i2 = bundle.getInt("cnt", -2);
        int i3 = bundle.getInt("gnt", 0);
        if (i2 == -1) {
            this.zzf = zzbiw.zzq.ENUM_TRUE;
        } else {
            this.zzf = zzbiw.zzq.ENUM_FALSE;
            if (i2 == 0) {
                zzaVarZzq.zzc(zzbiw.zzab.zzc.CELL);
            } else if (i2 != 1) {
                zzaVarZzq.zzc(zzbiw.zzab.zzc.NETWORKTYPE_UNSPECIFIED);
            } else {
                zzaVarZzq.zzc(zzbiw.zzab.zzc.WIFI);
            }
            switch (i3) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    zzbVar = zzbiw.zzab.zzb.TWO_G;
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    zzbVar = zzbiw.zzab.zzb.THREE_G;
                    break;
                case 13:
                    zzbVar = zzbiw.zzab.zzb.LTE;
                    break;
                default:
                    zzbVar = zzbiw.zzab.zzb.CELLULAR_NETWORK_TYPE_UNSPECIFIED;
                    break;
            }
            zzaVarZzq.zzg(zzbVar);
        }
        return zzaVarZzq.zzbu();
    }

    public final /* synthetic */ byte[] zzc(boolean z, ArrayList arrayList, zzbiw.zzab zzabVar, zzbiw.zzaf.zzd zzdVar) {
        zzbiw.zzaf.zza.C0160zza c0160zzaZzz = zzbiw.zzaf.zza.zzz();
        c0160zzaZzz.zzv(arrayList);
        Context context = this.zzb;
        c0160zzaZzz.zzJ(zzg(Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0));
        c0160zzaZzz.zzN(com.google.android.gms.ads.internal.zzt.zzf().zzd(context, this.zzd));
        zzeko zzekoVar = this.zze;
        c0160zzaZzz.zzk(zzekoVar.zzf());
        c0160zzaZzz.zzo(zzekoVar.zzj());
        c0160zzaZzz.zzR(zzekoVar.zzd());
        c0160zzaZzz.zzZ(zzdVar);
        c0160zzaZzz.zzz(zzabVar);
        c0160zzaZzz.zzV(this.zzf);
        c0160zzaZzz.zzg(zzg(z));
        c0160zzaZzz.zzad(zzekoVar.zzb());
        c0160zzaZzz.zzc(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
        c0160zzaZzz.zzF(zzg(Settings.Global.getInt(context.getContentResolver(), "wifi_on", 0) != 0));
        return c0160zzaZzz.zzbu().zzaN();
    }

    public final /* synthetic */ zzeko zzd() {
        return this.zze;
    }
}
