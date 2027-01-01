package defpackage;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzjj$zza;
import com.google.android.gms.measurement.internal.zzjl;
import com.google.android.gms.measurement.internal.zzjm;
import com.vungle.ads.internal.protos.Sdk;
import java.util.EnumMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class mbc {
    public static final mbc f = new mbc(100, (String) null, (Boolean) null, (Boolean) null);
    public final int a;
    public final String b;
    public final Boolean c;
    public final String d;
    public final EnumMap e;

    public mbc(int i2, String str, Boolean bool, Boolean bool2) {
        EnumMap enumMap = new EnumMap(zzjj$zza.class);
        this.e = enumMap;
        enumMap.put(zzjj$zza.AD_USER_DATA, bool == null ? zzjm.UNINITIALIZED : bool.booleanValue() ? zzjm.GRANTED : zzjm.DENIED);
        this.a = i2;
        this.b = e();
        this.c = bool2;
        this.d = str;
    }

    public static Boolean a(Bundle bundle) {
        zzjm zzjmVarC;
        if (bundle == null || (zzjmVarC = xec.c(bundle.getString("ad_personalization"))) == null) {
            return null;
        }
        int i2 = jbc.a[zzjmVarC.ordinal()];
        if (i2 == 3) {
            return Boolean.FALSE;
        }
        if (i2 != 4) {
            return null;
        }
        return Boolean.TRUE;
    }

    public static mbc b(int i2, Bundle bundle) {
        if (bundle == null) {
            return new mbc(i2, (String) null, (Boolean) null, (Boolean) null);
        }
        EnumMap enumMap = new EnumMap(zzjj$zza.class);
        for (zzjj$zza zzjj_zza : zzjl.DMA.zza()) {
            enumMap.put(zzjj_zza, xec.c(bundle.getString(zzjj_zza.zze)));
        }
        return new mbc(enumMap, i2, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    public static mbc c(String str) {
        if (str == null || str.length() <= 0) {
            return f;
        }
        String[] strArrSplit = str.split(":");
        int i2 = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(zzjj$zza.class);
        zzjj$zza[] zzjj_zzaArrZza = zzjl.DMA.zza();
        int length = zzjj_zzaArrZza.length;
        int i3 = 1;
        int i4 = 0;
        while (i4 < length) {
            enumMap.put(zzjj_zzaArrZza[i4], xec.b(strArrSplit[i3].charAt(0)));
            i4++;
            i3++;
        }
        return new mbc(enumMap, i2, (Boolean) null, (String) null);
    }

    public final zzjm d() {
        zzjm zzjmVar = (zzjm) this.e.get(zzjj$zza.AD_USER_DATA);
        return zzjmVar == null ? zzjm.UNINITIALIZED : zzjmVar;
    }

    public final String e() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        for (zzjj$zza zzjj_zza : zzjl.DMA.zza()) {
            sb.append(":");
            sb.append(xec.a((zzjm) this.e.get(zzjj_zza)));
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mbc)) {
            return false;
        }
        mbc mbcVar = (mbc) obj;
        if (this.b.equalsIgnoreCase(mbcVar.b) && Objects.equals(this.c, mbcVar.c)) {
            return Objects.equals(this.d, mbcVar.d);
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        Boolean bool = this.c;
        if (bool == null) {
            i2 = 3;
        } else {
            i2 = bool == Boolean.TRUE ? 7 : 13;
        }
        String str = this.d;
        return ((str == null ? 17 : str.hashCode()) * Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE) + (i2 * 29) + this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(xec.d(this.a));
        for (zzjj$zza zzjj_zza : zzjl.DMA.zza()) {
            sb.append(",");
            sb.append(zzjj_zza.zze);
            sb.append("=");
            zzjm zzjmVar = (zzjm) this.e.get(zzjj_zza);
            if (zzjmVar == null) {
                sb.append("uninitialized");
            } else {
                int i2 = jbc.a[zzjmVar.ordinal()];
                if (i2 == 1) {
                    sb.append("uninitialized");
                } else if (i2 == 2) {
                    sb.append("eu_consent_policy");
                } else if (i2 == 3) {
                    sb.append("denied");
                } else if (i2 == 4) {
                    sb.append("granted");
                }
            }
        }
        Boolean bool = this.c;
        if (bool != null) {
            sb.append(",isDmaRegion=");
            sb.append(bool);
        }
        String str = this.d;
        if (str != null) {
            sb.append(",cpsDisplayStr=");
            sb.append(str);
        }
        return sb.toString();
    }

    public mbc(EnumMap enumMap, int i2, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(zzjj$zza.class);
        this.e = enumMap2;
        enumMap2.putAll(enumMap);
        this.a = i2;
        this.b = e();
        this.c = bool;
        this.d = str;
    }
}
