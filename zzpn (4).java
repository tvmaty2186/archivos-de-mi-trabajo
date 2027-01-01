package com.google.ads.interactivemedia.v3.internal;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.gx8;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.l2c;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzpn {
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
        zg0.p(zzps.zzc(str, Character.valueOf(c)));
    }

    public static void zzd(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        zg0.p(zzps.zzc(str, obj));
    }

    public static void zze(boolean z, Object obj) {
        if (z) {
            return;
        }
        j2b.h((String) obj);
    }

    public static Object zzf(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        j2b.o((String) obj2);
        return null;
    }

    public static int zzg(int i2, int i3, String str) {
        String strZzc;
        if (i2 >= 0 && i2 < i3) {
            return i2;
        }
        if (i2 < 0) {
            strZzc = zzps.zzc("%s (%s) must not be negative", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(i2));
        } else {
            if (i3 < 0) {
                zg0.p(jl5.j(new StringBuilder(String.valueOf(i3).length() + 15), "negative size: ", i3));
                return 0;
            }
            strZzc = zzps.zzc("%s (%s) must be less than size (%s)", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        throw new IndexOutOfBoundsException(strZzc);
    }

    public static int zzh(int i2, int i3, String str) {
        if (i2 >= 0 && i2 <= i3) {
            return i2;
        }
        l2c.i(zzj(i2, i3, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX));
        return 0;
    }

    public static void zzi(int i2, int i3, int i4) {
        String strZzj;
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            if (i2 < 0 || i2 > i4) {
                strZzj = zzj(i2, i4, "start index");
            } else {
                strZzj = (i3 < 0 || i3 > i4) ? zzj(i3, i4, "end index") : zzps.zzc("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strZzj);
        }
    }

    private static String zzj(int i2, int i3, String str) {
        if (i2 < 0) {
            return zzps.zzc("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return zzps.zzc("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        zg0.p(jl5.j(new StringBuilder(String.valueOf(i3).length() + 15), "negative size: ", i3));
        return null;
    }
}
