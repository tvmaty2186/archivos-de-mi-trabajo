package com.google.android.gms.internal.pal;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public interface zzcq {
    String zza(Context context, String str, View view, Activity activity);

    String zzb(Context context);

    @Deprecated
    String zzc(Context context, byte[] bArr);

    String zzd(Context context, View view, Activity activity);

    void zze(MotionEvent motionEvent);

    void zzf(View view);
}
