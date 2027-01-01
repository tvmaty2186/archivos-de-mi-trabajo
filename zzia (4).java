package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import defpackage.ij6;
import defpackage.js1;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzia {
    public static final /* synthetic */ int zzh = 0;
    public final Uri zza;
    public final int zzb;

    @Nullable
    public final byte[] zzc;
    public final Map zzd;
    public final long zze;
    public final long zzf;
    public final int zzg;

    static {
        zzal.zzb("media3.datasource");
    }

    private zzia(Uri uri, long j, int i2, @Nullable byte[] bArr, Map map, long j2, long j3, @Nullable String str, int i3, @Nullable Object obj) {
        boolean z = false;
        boolean z2 = j2 >= 0;
        zzgvz.zza(z2);
        zzgvz.zza(z2);
        if (j3 > 0) {
            z = true;
        } else if (j3 == -1) {
            j3 = -1;
            z = true;
        }
        zzgvz.zza(z);
        uri.getClass();
        this.zza = uri;
        this.zzb = 1;
        this.zzc = null;
        this.zzd = Collections.unmodifiableMap(new HashMap(map));
        this.zze = j2;
        this.zzf = j3;
        this.zzg = i3;
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        long j = this.zze;
        int length2 = String.valueOf(j).length();
        long j2 = this.zzf;
        int length3 = String.valueOf(j2).length();
        int i2 = this.zzg;
        StringBuilder sb = new StringBuilder(length + 15 + length2 + 2 + length3 + 8 + String.valueOf(i2).length() + 1);
        js1.s(sb, "DataSpec[GET ", string, ", ");
        sb.append(j);
        ij6.y(sb, j2, ", ", ", null, ");
        return js1.k(sb, "]", i2);
    }

    public final boolean zza(int i2) {
        return (this.zzg & i2) == i2;
    }

    public final zzhz zzb() {
        return new zzhz(this, null);
    }

    public /* synthetic */ zzia(Uri uri, long j, int i2, byte[] bArr, Map map, long j2, long j3, String str, int i3, Object obj, byte[] bArr2) {
        this(uri, 0L, 1, null, map, j2, j3, null, i3, null);
    }

    @Deprecated
    public zzia(Uri uri, long j, long j2, @Nullable String str) {
        this(uri, 0L, 1, null, Collections.EMPTY_MAP, j, j2, null, 0, null);
    }
}
