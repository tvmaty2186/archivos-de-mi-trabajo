package com.google.ads.interactivemedia.v3.internal;

import android.app.Activity;
import android.content.Context;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzod implements zzni {
    private final Object zza;
    private final zzoe zzb;
    private final zzop zzc;
    private final zznf zzd;

    public zzod(@NonNull Object obj, @NonNull zzoe zzoeVar, @NonNull zzop zzopVar, @NonNull zznf zznfVar, boolean z) {
        this.zza = obj;
        this.zzb = zzoeVar;
        this.zzc = zzopVar;
        this.zzd = zznfVar;
    }

    @Nullable
    private static String zzi(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        zzbq zzbqVarZza = zzbr.zza();
        zzbqVarZza.zzd(5);
        zzbqVarZza.zza(zzabt.zzn(bArr, 0, bArr.length));
        return Base64.encodeToString(((zzbr) zzbqVarZza.zzal()).zzaq(), 11);
    }

    @Nullable
    private final synchronized byte[] zzj(Map map, Map map2) {
        Object obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            obj = this.zza;
        } catch (Exception e) {
            this.zzd.zzc(2007, System.currentTimeMillis() - jCurrentTimeMillis, e);
            return null;
        }
        return (byte[]) obj.getClass().getDeclaredMethod("xss", Map.class, Map.class).invoke(obj, null, map2);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzni
    @Nullable
    public final synchronized String zza(Context context, String str) {
        Map mapZzb;
        mapZzb = this.zzc.zzb();
        mapZzb.put("f", CampaignEx.JSON_KEY_AD_Q);
        mapZzb.put("ctx", context);
        mapZzb.put("aid", null);
        return zzi(zzj(null, mapZzb));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzni
    @Nullable
    public final synchronized String zzb(Context context, String str, View view, Activity activity) {
        Map mapZzc;
        mapZzc = this.zzc.zzc();
        mapZzc.put("f", "v");
        mapZzc.put("ctx", context);
        mapZzc.put("aid", null);
        mapZzc.put(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, view);
        mapZzc.put("act", activity);
        return zzi(zzj(null, mapZzc));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzni
    @Nullable
    public final synchronized String zzc(Context context, String str, String str2, View view, Activity activity) {
        Map mapZzd;
        mapZzd = this.zzc.zzd();
        mapZzd.put("f", "c");
        mapZzd.put("ctx", context);
        mapZzd.put("cs", str2);
        mapZzd.put("aid", null);
        mapZzd.put(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, view);
        mapZzd.put("act", activity);
        return zzi(zzj(null, mapZzd));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzni
    public final synchronized void zzd(String str, MotionEvent motionEvent) throws zzon {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap map = new HashMap();
            map.put("t", new Throwable());
            map.put("aid", null);
            map.put("evt", motionEvent);
            Object obj = this.zza;
            obj.getClass().getDeclaredMethod("he", Map.class).invoke(obj, map);
            this.zzd.zzb(3003, System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e) {
            throw new zzon(2005, e);
        }
    }

    public final zzoe zze() {
        return this.zzb;
    }

    public final synchronized boolean zzf() throws zzon {
        Object obj;
        try {
            obj = this.zza;
        } catch (Exception e) {
            throw new zzon(2001, e);
        }
        return ((Boolean) obj.getClass().getDeclaredMethod("init", null).invoke(obj, null)).booleanValue();
    }

    public final synchronized void zzg() throws zzon {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object obj = this.zza;
            obj.getClass().getDeclaredMethod("close", null).invoke(obj, null);
            this.zzd.zzb(3001, System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e) {
            throw new zzon(2003, e);
        }
    }

    public final synchronized int zzh() throws zzon {
        Object obj;
        try {
            obj = this.zza;
        } catch (Exception e) {
            throw new zzon(2006, e);
        }
        return ((Integer) obj.getClass().getDeclaredMethod(CampaignEx.KEY_LOCAL_CHECK_STATE, null).invoke(obj, null)).intValue();
    }
}
