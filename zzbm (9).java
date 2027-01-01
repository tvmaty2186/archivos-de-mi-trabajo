package com.google.android.gms.internal.fido;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.dv9;
import defpackage.gx8;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbm {
    public static int zza(int i2, int i3, String str) {
        String strZza;
        if (i2 >= 0 && i2 < i3) {
            return i2;
        }
        if (i2 < 0) {
            strZza = zzbo.zza("%s (%s) must not be negative", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(i2));
        } else {
            if (i3 < 0) {
                zg0.p(dv9.h("negative size: ", i3));
                return 0;
            }
            strZza = zzbo.zza("%s (%s) must be less than size (%s)", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        throw new IndexOutOfBoundsException(strZza);
    }

    public static int zzb(int i2, int i3, String str) {
        if (i2 >= 0 && i2 <= i3) {
            return i2;
        }
        l2c.i(zzg(i2, i3, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX));
        return 0;
    }

    public static void zzc(boolean z) {
        if (z) {
            return;
        }
        gx8.c();
    }

    public static void zzd(boolean z, String str, char c) {
        if (z) {
            return;
        }
        zg0.p(zzbo.zza(str, Character.valueOf(c)));
    }

    public static void zze(int i2, int i3, int i4) {
        String strZzg;
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            if (i2 < 0 || i2 > i4) {
                strZzg = zzg(i2, i4, "start index");
            } else {
                strZzg = (i3 < 0 || i3 > i4) ? zzg(i3, i4, "end index") : zzbo.zza("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strZzg);
        }
    }

    public static void zzf(boolean z, Object obj) {
        if (z) {
            return;
        }
        j2b.h((String) obj);
    }

    private static String zzg(int i2, int i3, String str) {
        if (i2 < 0) {
            return zzbo.zza("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return zzbo.zza("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        zg0.p(dv9.h("negative size: ", i3));
        return null;
    }
}
