package com.google.android.gms.internal.play_billing;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbj {
    public static int zza(int i2, int i3, String str) {
        String strZzb;
        if (i2 >= 0 && i2 < i3) {
            return i2;
        }
        if (i2 < 0) {
            strZzb = zzbm.zzb("%s (%s) must not be negative", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(i2));
        } else {
            if (i3 < 0) {
                zg0.p(dv9.h("negative size: ", i3));
                return 0;
            }
            strZzb = zzbm.zzb("%s (%s) must be less than size (%s)", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        throw new IndexOutOfBoundsException(strZzb);
    }

    public static int zzb(int i2, int i3, String str) {
        if (i2 >= 0 && i2 <= i3) {
            return i2;
        }
        l2c.i(zzf(i2, i3, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX));
        return 0;
    }

    public static Object zzc(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        j2b.o((String) obj2);
        return null;
    }

    public static void zzd(int i2, int i3, int i4) {
        String strZzf;
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            if (i2 < 0 || i2 > i4) {
                strZzf = zzf(i2, i4, "start index");
            } else {
                strZzf = (i3 < 0 || i3 > i4) ? zzf(i3, i4, "end index") : zzbm.zzb("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strZzf);
        }
    }

    public static void zze(boolean z, Object obj) {
        if (z) {
            return;
        }
        j2b.h((String) obj);
    }

    private static String zzf(int i2, int i3, String str) {
        if (i2 < 0) {
            return zzbm.zzb("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return zzbm.zzb("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        zg0.p(dv9.h("negative size: ", i3));
        return null;
    }
}
