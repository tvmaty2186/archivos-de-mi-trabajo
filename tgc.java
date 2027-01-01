package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzgc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class tgc extends sgc {
    public static boolean O(String str) {
        String str2 = (String) vbc.t.a(null);
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        for (String str3 : str2.split(",")) {
            if (str.equalsIgnoreCase(str3.trim())) {
                return true;
            }
        }
        return false;
    }

    public final boolean M(String str, String str2) {
        vdc vdcVarH0;
        zzgc.zzd zzdVarZ = L().Z(str);
        if (zzdVarZ == null || (vdcVarH0 = K().H0(str)) == null) {
            return false;
        }
        if ((zzdVarZ.zzq() && zzdVarZ.zzh().zza() == 100) || H().K0(str, vdcVarH0.l())) {
            return true;
        }
        return !TextUtils.isEmpty(str2) && Math.abs(str2.hashCode() % 100) < zzdVarZ.zzh().zza();
    }

    public final String N(String str) {
        String strD0 = L().d0(str);
        if (TextUtils.isEmpty(strD0)) {
            return (String) vbc.r.a(null);
        }
        Uri uri = Uri.parse((String) vbc.r.a(null));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.authority(strD0 + "." + uri.getAuthority());
        return builderBuildUpon.build().toString();
    }
}
