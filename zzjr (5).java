package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.facebook.g0;
import defpackage.ij6;
import defpackage.js1;
import defpackage.yz0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzjr extends zzau {
    public final int zzc;

    @Nullable
    public final String zzd;
    public final int zze;

    @Nullable
    public final zzv zzf;
    public final int zzg;

    @Nullable
    public final zzxt zzh;
    final boolean zzi;

    /* JADX WARN: Illegal instructions before constructor call */
    private zzjr(int i2, @Nullable Throwable th, @Nullable String str, int i3, @Nullable String str2, int i4, @Nullable zzv zzvVar, int i5, @Nullable zzxt zzxtVar, boolean z) {
        String str3;
        int i6;
        String strQ;
        String str4;
        if (i2 == 0) {
            str3 = str2;
            i6 = i4;
            strQ = "Source error";
        } else if (i2 != 1) {
            strQ = "Unexpected runtime error";
            str3 = str2;
            i6 = i4;
        } else {
            String strValueOf = String.valueOf(zzvVar);
            String str5 = zzfq.zza;
            if (i5 == 0) {
                str4 = "NO";
            } else if (i5 == 1) {
                str4 = "NO_UNSUPPORTED_SUBTYPE";
            } else if (i5 == 2) {
                str4 = "NO_UNSUPPORTED_DRM";
            } else if (i5 == 3) {
                str4 = "NO_EXCEEDS_CAPABILITIES";
            } else {
                if (i5 != 4) {
                    g0.e();
                    throw null;
                }
                str4 = "YES";
            }
            StringBuilder sb = new StringBuilder(str4.length() + strValueOf.length() + js1.d(String.valueOf(str2).length() + 14, 9, String.valueOf(i4)) + 19);
            str3 = str2;
            i6 = i4;
            yz0.l(i6, str3, " error, index=", ", format=", sb);
            strQ = ij6.q(sb, strValueOf, ", format_supported=", str4);
        }
        this(TextUtils.isEmpty(null) ? strQ : strQ.concat(": null"), th, i3, i2, str3, i6, zzvVar, i5, zzxtVar, SystemClock.elapsedRealtime(), z);
    }

    public static zzjr zza(IOException iOException, int i2) {
        return new zzjr(0, iOException, null, i2, null, -1, null, 4, null, false);
    }

    public static zzjr zzb(Throwable th, String str, int i2, @Nullable zzv zzvVar, int i3, @Nullable zzxt zzxtVar, boolean z, int i4) {
        if (zzvVar == null) {
            i3 = 4;
        }
        return new zzjr(1, th, null, i4, str, i2, zzvVar, i3, zzxtVar, z);
    }

    public static zzjr zzc(RuntimeException runtimeException, int i2) {
        return new zzjr(2, runtimeException, null, i2, null, -1, null, 4, null, false);
    }

    @CheckResult
    public final zzjr zzd(@Nullable zzxt zzxtVar) {
        String message = getMessage();
        String str = zzfq.zza;
        return new zzjr(message, getCause(), this.zza, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, zzxtVar, this.zzb, this.zzi);
    }

    private zzjr(String str, @Nullable Throwable th, int i2, int i3, @Nullable String str2, int i4, @Nullable zzv zzvVar, int i5, @Nullable zzxt zzxtVar, long j, boolean z) {
        boolean z2;
        super(str, th, i2, Bundle.EMPTY, j);
        if (!z) {
            z2 = true;
        } else if (i3 == 1) {
            i3 = 1;
            z2 = true;
        } else {
            z2 = false;
        }
        zzgvz.zza(z2);
        zzgvz.zza(th != null);
        this.zzc = i3;
        this.zzd = str2;
        this.zze = i4;
        this.zzf = zzvVar;
        this.zzg = i5;
        this.zzh = zzxtVar;
        this.zzi = z;
    }
}
