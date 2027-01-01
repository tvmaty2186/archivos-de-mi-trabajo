package com.google.android.gms.internal.ads;

import com.facebook.g0;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.gx8;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.l2c;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgvz {
    public static void zza(boolean z) {
        if (z) {
            return;
        }
        gx8.c();
    }

    public static void zzb(boolean z, Object obj) {
        if (z) {
            return;
        }
        zg0.p((String) obj);
    }

    public static void zzc(boolean z, String str, char c) {
        if (z) {
            return;
        }
        zg0.p(zzgwq.zzd(str, Character.valueOf(c)));
    }

    public static void zzd(boolean z, String str, int i2) {
        if (z) {
            return;
        }
        zg0.p(zzgwq.zzd(str, Integer.valueOf(i2)));
    }

    public static void zze(boolean z, String str, long j) {
        if (z) {
            return;
        }
        zg0.p(zzgwq.zzd(str, Long.valueOf(j)));
    }

    public static void zzf(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        zg0.p(zzgwq.zzd(str, obj));
    }

    public static void zzg(boolean z, String str, int i2, int i3) {
        if (z) {
            return;
        }
        zg0.p(zzgwq.zzd(str, Integer.valueOf(i2), Integer.valueOf(i3)));
    }

    public static void zzh(boolean z) {
        if (z) {
            return;
        }
        g0.e();
    }

    public static void zzi(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static Object zzj(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        j2b.o((String) obj2);
        return null;
    }

    public static Object zzk(Object obj, String str, Object obj2) {
        if (obj != null) {
            return obj;
        }
        j2b.o(zzgwq.zzd(str, obj2));
        return null;
    }

    public static int zzl(int i2, int i3, String str) {
        String strZzd;
        if (i2 >= 0 && i2 < i3) {
            return i2;
        }
        if (i2 < 0) {
            strZzd = zzgwq.zzd("%s (%s) must not be negative", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(i2));
        } else {
            if (i3 < 0) {
                zg0.p(jl5.j(new StringBuilder(String.valueOf(i3).length() + 15), "negative size: ", i3));
                return 0;
            }
            strZzd = zzgwq.zzd("%s (%s) must be less than size (%s)", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        throw new IndexOutOfBoundsException(strZzd);
    }

    public static int zzm(int i2, int i3, String str) {
        if (i2 >= 0 && i2 <= i3) {
            return i2;
        }
        l2c.i(zzo(i2, i3, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX));
        return 0;
    }

    public static void zzn(int i2, int i3, int i4) {
        String strZzo;
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            if (i2 < 0 || i2 > i4) {
                strZzo = zzo(i2, i4, "start index");
            } else {
                strZzo = (i3 < 0 || i3 > i4) ? zzo(i3, i4, "end index") : zzgwq.zzd("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strZzo);
        }
    }

    private static String zzo(int i2, int i3, String str) {
        if (i2 < 0) {
            return zzgwq.zzd("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return zzgwq.zzd("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        zg0.p(jl5.j(new StringBuilder(String.valueOf(i3).length() + 15), "negative size: ", i3));
        return null;
    }
}
