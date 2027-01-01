package com.google.android.gms.internal.location;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.l2c;
import defpackage.x7c;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbm {
    public static int zza(int i2, int i3, @NullableDecl String str) {
        String strZza;
        if (i2 >= 0 && i2 < i3) {
            return i2;
        }
        if (i2 < 0) {
            strZza = zzbn.zza("%s (%s) must not be negative", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(i2));
        } else {
            if (i3 < 0) {
                x7c.i(26, "negative size: ", i3);
                return 0;
            }
            strZza = zzbn.zza("%s (%s) must be less than size (%s)", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        throw new IndexOutOfBoundsException(strZza);
    }

    public static int zzb(int i2, int i3, @NullableDecl String str) {
        if (i2 >= 0 && i2 <= i3) {
            return i2;
        }
        l2c.i(zzd(i2, i3, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX));
        return 0;
    }

    public static void zzc(int i2, int i3, int i4) {
        String strZzd;
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            if (i2 < 0 || i2 > i4) {
                strZzd = zzd(i2, i4, "start index");
            } else {
                strZzd = (i3 < 0 || i3 > i4) ? zzd(i3, i4, "end index") : zzbn.zza("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strZzd);
        }
    }

    private static String zzd(int i2, int i3, @NullableDecl String str) {
        if (i2 < 0) {
            return zzbn.zza("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return zzbn.zza("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        x7c.i(26, "negative size: ", i3);
        return null;
    }
}
