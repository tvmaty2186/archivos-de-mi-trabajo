package com.google.ads.interactivemedia.v3.internal;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface zzhj {
    boolean zze();

    boolean zzf();

    void zzg(@Nullable MotionEvent motionEvent);

    @Deprecated
    void zzh(int i2, int i3, int i4);

    String zzi(Context context, @Nullable String str, @Nullable View view, @Nullable Activity activity);

    void zzj(@Nullable View view);

    String zzk(Context context, @Nullable View view, @Nullable Activity activity);

    String zzl(Context context);

    @Deprecated
    String zzm(Context context, byte[] bArr);
}
