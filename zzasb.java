package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.cicada.player.utils.webVtt.VttCssStyle;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzasb {
    public final int zza;

    @Nullable
    public final String zzb;
    public final int zzc;
    public final List zzd;
    public final byte[] zze;

    public zzasb(int i2, @Nullable String str, int i3, @Nullable List list, byte[] bArr) {
        this.zza = i2;
        this.zzb = str;
        this.zzc = i3;
        this.zzd = list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list);
        this.zze = bArr;
    }

    public final int zza() {
        int i2 = this.zzc;
        if (i2 != 2) {
            return i2 != 3 ? 0 : 512;
        }
        return VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
    }
}
