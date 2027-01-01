package com.google.android.gms.internal.ads;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzelf {
    private final zzbiq zza;
    private final Context zzb;
    private final zzekk zzc;
    private final VersionInfoParcel zzd;

    public zzelf(Context context, VersionInfoParcel versionInfoParcel, zzbiq zzbiqVar, zzekk zzekkVar) {
        this.zzb = context;
        this.zzd = versionInfoParcel;
        this.zza = zzbiqVar;
        this.zzc = zzekkVar;
    }

    public final void zza(final boolean z) {
        try {
            this.zzc.zza(new zzfpv() { // from class: com.google.android.gms.internal.ads.zzele
                @Override // com.google.android.gms.internal.ads.zzfpv
                public final /* synthetic */ Object zza(Object obj) {
                    this.zza.zzb(z, (SQLiteDatabase) obj);
                    return null;
                }
            });
        } catch (Exception e) {
            String strValueOf = String.valueOf(e.getMessage());
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Error in offline signals database startup: ".concat(strValueOf));
        }
    }

    public final /* synthetic */ Void zzb(boolean z, SQLiteDatabase sQLiteDatabase) {
        if (z) {
            this.zzb.deleteDatabase("OfflineUpload.db");
        } else {
            ArrayList arrayList = new ArrayList();
            Cursor cursorQuery = sQLiteDatabase.query("offline_signal_contents", new String[]{"serialized_proto_data"}, null, null, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(zzbiw.zzaf.zza.zzk(cursorQuery.getBlob(cursorQuery.getColumnIndexOrThrow("serialized_proto_data"))));
                } catch (zzihu e) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzf("Unable to deserialize proto from offline signals database:");
                    com.google.android.gms.ads.internal.util.client.zzo.zzf(e.getMessage());
                }
            }
            cursorQuery.close();
            Context context = this.zzb;
            zzbiw.zzaf.zzc zzcVarZzB = zzbiw.zzaf.zzB();
            zzcVarZzB.zzB(context.getPackageName());
            zzcVarZzB.zzH(Build.MODEL);
            zzcVarZzB.zzo(zzekz.zzc(sQLiteDatabase, 0));
            zzcVarZzB.zzj(arrayList);
            zzcVarZzB.zzs(zzekz.zzc(sQLiteDatabase, 1));
            zzcVarZzB.zzQ(zzekz.zzc(sQLiteDatabase, 3));
            zzcVarZzB.zzw(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
            zzcVarZzB.zzM(zzekz.zzd(sQLiteDatabase, 2));
            final zzbiw.zzaf zzafVarZzbu = zzcVarZzB.zzbu();
            int size = arrayList.size();
            long jZzb = 0;
            for (int i3 = 0; i3 < size; i3++) {
                zzbiw.zzaf.zza zzaVar = (zzbiw.zzaf.zza) arrayList.get(i3);
                if (zzaVar.zzf() == zzbiw.zzq.ENUM_TRUE && zzaVar.zzb() > jZzb) {
                    jZzb = zzaVar.zzb();
                }
            }
            if (jZzb != 0) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("value", Long.valueOf(jZzb));
                sQLiteDatabase.update("offline_signal_statistics", contentValues, "statistic_name = 'last_successful_request_time'", null);
            }
            zzbiq zzbiqVar = this.zza;
            zzbiqVar.zzb(new zzbip() { // from class: com.google.android.gms.internal.ads.zzelc
                @Override // com.google.android.gms.internal.ads.zzbip
                public final /* synthetic */ void zza(zzbiw.zzt.zza zzaVar2) {
                    zzaVar2.zzaf(zzafVarZzbu);
                }
            });
            VersionInfoParcel versionInfoParcel = this.zzd;
            zzbiw.zzar.zza zzaVarZzs = zzbiw.zzar.zzs();
            zzaVarZzs.zzc(versionInfoParcel.buddyApkVersion);
            zzaVarZzs.zzg(versionInfoParcel.clientJarVersion);
            zzaVarZzs.zzk(true == versionInfoParcel.isClientJar ? 0 : 2);
            final zzbiw.zzar zzarVarZzbu = zzaVarZzs.zzbu();
            zzbiqVar.zzb(new zzbip() { // from class: com.google.android.gms.internal.ads.zzeld
                @Override // com.google.android.gms.internal.ads.zzbip
                public final /* synthetic */ void zza(zzbiw.zzt.zza zzaVar2) {
                    zzbiw.zzm.zza zzaVarZzcd = zzaVar2.zzG().zzcd();
                    zzaVarZzcd.zzs(zzarVarZzbu);
                    zzaVar2.zzI(zzaVarZzcd);
                }
            });
            zzbiqVar.zzc(10004);
            zzekz.zzb(sQLiteDatabase);
        }
        return null;
    }
}
