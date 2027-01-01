package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzekv implements zzhed {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzekw zzb;

    public zzekv(zzekw zzekwVar, boolean z) {
        this.zza = z;
        Objects.requireNonNull(zzekwVar);
        this.zzb = zzekwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzf("Failed to get signals bundle");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    /* JADX WARN: Code duplicated, block: B:33:0x0087  */
    /* JADX WARN: Code duplicated, block: B:35:0x008f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        List listUnmodifiableList;
        List listAsList;
        final ArrayList arrayList;
        Iterator it;
        zzbiw.zzd.zza zzaVar;
        zzekw zzekwVar = this.zzb;
        Bundle bundle = (Bundle) obj;
        if (zzekwVar.zzf()) {
            return;
        }
        Object obj2 = bundle.get("ad_types");
        if (!(obj2 instanceof List)) {
            if (obj2 instanceof String[]) {
                listAsList = Arrays.asList((String[]) obj2);
            } else {
                listUnmodifiableList = Collections.EMPTY_LIST;
            }
            arrayList = new ArrayList();
            it = listUnmodifiableList.iterator();
            while (it.hasNext()) {
                switch ((String) it.next()) {
                    case "banner":
                        zzaVar = zzbiw.zzd.zza.BANNER;
                        break;
                    case "native":
                        zzaVar = zzbiw.zzd.zza.NATIVE_APP_INSTALL;
                        break;
                    case "rewarded":
                        zzaVar = zzbiw.zzd.zza.REWARD_BASED_VIDEO_AD;
                        break;
                    case "interstitial":
                        zzaVar = zzbiw.zzd.zza.INTERSTITIAL;
                        break;
                    default:
                        zzaVar = zzbiw.zzd.zza.AD_FORMAT_TYPE_UNSPECIFIED;
                        break;
                }
                arrayList.add(zzaVar);
            }
            final zzbiw.zzaf.zzd zzdVarZze = zzekw.zze(bundle);
            final zzbiw.zzab zzabVarZzb = zzekwVar.zzb(bundle);
            final boolean z = this.zza;
            zzekwVar.zza.zza(new zzfpv() { // from class: com.google.android.gms.internal.ads.zzeku
                @Override // com.google.android.gms.internal.ads.zzfpv
                public final /* synthetic */ Object zza(Object obj3) {
                    zzekw zzekwVar2 = this.zza.zzb;
                    SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj3;
                    if (zzekwVar2.zzf()) {
                        return null;
                    }
                    zzbiw.zzaf.zzd zzdVar = zzdVarZze;
                    zzbiw.zzab zzabVar = zzabVarZzb;
                    ArrayList arrayList2 = arrayList;
                    boolean z2 = z;
                    byte[] bArrZzc = zzekwVar2.zzc(z2, arrayList2, zzabVar, zzdVar);
                    zzekz.zzf(sQLiteDatabase, z2, true);
                    zzekz.zze(sQLiteDatabase, zzekwVar2.zzd().zzb(), bArrZzc);
                    return null;
                }
            });
        }
        listAsList = (List) obj2;
        ArrayList arrayList2 = new ArrayList(listAsList.size());
        for (Object obj3 : listAsList) {
            if (obj3 instanceof String) {
                arrayList2.add((String) obj3);
            }
        }
        listUnmodifiableList = Collections.unmodifiableList(arrayList2);
        arrayList = new ArrayList();
        it = listUnmodifiableList.iterator();
        while (it.hasNext()) {
            switch ((String) it.next()) {
                case -1396342996:
                    if (!r2.equals("banner")) {
                        zzaVar = zzbiw.zzd.zza.BANNER;
                    } else {
                        zzaVar = zzbiw.zzd.zza.AD_FORMAT_TYPE_UNSPECIFIED;
                    }
                    break;
                case -1052618729:
                    if (!r2.equals("native")) {
                        zzaVar = zzbiw.zzd.zza.NATIVE_APP_INSTALL;
                    } else {
                        zzaVar = zzbiw.zzd.zza.AD_FORMAT_TYPE_UNSPECIFIED;
                    }
                    break;
                case -239580146:
                    if (!r2.equals("rewarded")) {
                        zzaVar = zzbiw.zzd.zza.REWARD_BASED_VIDEO_AD;
                    } else {
                        zzaVar = zzbiw.zzd.zza.AD_FORMAT_TYPE_UNSPECIFIED;
                    }
                    break;
                case 604727084:
                    if (!r2.equals("interstitial")) {
                        zzaVar = zzbiw.zzd.zza.INTERSTITIAL;
                    } else {
                        zzaVar = zzbiw.zzd.zza.AD_FORMAT_TYPE_UNSPECIFIED;
                    }
                    break;
                default:
                    zzaVar = zzbiw.zzd.zza.AD_FORMAT_TYPE_UNSPECIFIED;
                    break;
            }
            arrayList.add(zzaVar);
        }
        final zzbiw.zzaf.zzd zzdVarZze2 = zzekw.zze(bundle);
        final zzbiw.zzab zzabVarZzb2 = zzekwVar.zzb(bundle);
        final boolean z2 = this.zza;
        zzekwVar.zza.zza(new zzfpv() { // from class: com.google.android.gms.internal.ads.zzeku
            @Override // com.google.android.gms.internal.ads.zzfpv
            public final /* synthetic */ Object zza(Object obj4) {
                zzekw zzekwVar2 = this.zza.zzb;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj4;
                if (zzekwVar2.zzf()) {
                    return null;
                }
                zzbiw.zzaf.zzd zzdVar = zzdVarZze2;
                zzbiw.zzab zzabVar = zzabVarZzb2;
                ArrayList arrayList3 = arrayList;
                boolean z3 = z2;
                byte[] bArrZzc = zzekwVar2.zzc(z3, arrayList3, zzabVar, zzdVar);
                zzekz.zzf(sQLiteDatabase, z3, true);
                zzekz.zze(sQLiteDatabase, zzekwVar2.zzd().zzb(), bArrZzc);
                return null;
            }
        });
    }
}
