package com.google.android.gms.ads.internal.util;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.NetworkType;
import androidx.work.impl.a;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.ads.internal.offline.buffering.OfflineNotificationPoster;
import com.google.android.gms.ads.internal.offline.buffering.OfflinePingSender;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.aa4;
import defpackage.evb;
import defpackage.hf7;
import defpackage.if7;
import defpackage.k07;
import defpackage.lp4;
import defpackage.mq5;
import defpackage.oo1;
import defpackage.tm1;
import defpackage.vb7;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class WorkManagerUtil extends zzbn {
    @UsedByReflection("This class must be instantiated reflectively so that the default class loader can be used.")
    public WorkManagerUtil() {
    }

    private static void zza(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            tm1 tm1Var = new tm1(new aa4(8, false));
            applicationContext.getClass();
            a.c(applicationContext, tm1Var);
        } catch (IllegalStateException unused) {
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzbo
    public final boolean zze(@NonNull lp4 lp4Var, @NonNull String str, @NonNull String str2) {
        return zzg(lp4Var, new com.google.android.gms.ads.internal.offline.buffering.zza(str, str2, ""));
    }

    @Override // com.google.android.gms.ads.internal.util.zzbo
    public final void zzf(@NonNull lp4 lp4Var) {
        Context context = (Context) vb7.G(lp4Var);
        zza(context);
        try {
            context.getClass();
            a aVarB = a.b(context);
            aVarB.getClass();
            androidx.work.impl.utils.a.d(aVarB, "offline_ping_sender_work");
            NetworkType networkType = NetworkType.NOT_REQUIRED;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            NetworkType networkType2 = NetworkType.CONNECTED;
            networkType2.getClass();
            oo1 oo1Var = new oo1(new k07(null), networkType2, false, false, false, false, -1L, -1L, CollectionsKt.t0(linkedHashSet));
            hf7 hf7Var = new hf7(OfflinePingSender.class);
            ((evb) hf7Var.c).j = oo1Var;
            ((Set) hf7Var.d).add("offline_ping_sender_work");
            aVarB.a((if7) hf7Var.c());
        } catch (IllegalStateException e) {
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to instantiate WorkManager.", e);
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzbo
    public final boolean zzg(lp4 lp4Var, com.google.android.gms.ads.internal.offline.buffering.zza zzaVar) {
        Context context = (Context) vb7.G(lp4Var);
        zza(context);
        NetworkType networkType = NetworkType.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        NetworkType networkType2 = NetworkType.CONNECTED;
        networkType2.getClass();
        oo1 oo1Var = new oo1(new k07(null), networkType2, false, false, false, false, -1L, -1L, CollectionsKt.t0(linkedHashSet));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("uri", zzaVar.zza);
        linkedHashMap.put("gws_query_id", zzaVar.zzb);
        linkedHashMap.put(CampaignEx.JSON_KEY_IMAGE_URL, zzaVar.zzc);
        androidx.work.a aVar = new androidx.work.a(linkedHashMap);
        mq5.k0(aVar);
        hf7 hf7Var = new hf7(OfflineNotificationPoster.class);
        ((evb) hf7Var.c).j = oo1Var;
        hf7 hf7Var2 = (hf7) hf7Var.k(aVar);
        ((Set) hf7Var2.d).add("offline_notification_work");
        if7 if7Var = (if7) hf7Var2.c();
        try {
            context.getClass();
            a aVarB = a.b(context);
            aVarB.getClass();
            aVarB.a(if7Var);
            return true;
        } catch (IllegalStateException e) {
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to instantiate WorkManager.", e);
            return false;
        }
    }
}
