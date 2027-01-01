package com.google.ads.interactivemedia.v3.internal;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.common.internal.ShowFirstParty;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@ShowFirstParty
public class zzlb {
    protected zzkz zza;

    public final String zza(Context context) throws RemoteException {
        return this.zza.zze(new vb7(context));
    }

    public final String zzb(Context context, View view, Activity activity) throws RemoteException {
        return this.zza.zzf(new vb7(context), new vb7(view), new vb7(null));
    }

    public final void zzc(MotionEvent motionEvent) throws RemoteException {
        this.zza.zzh(new vb7(motionEvent));
    }

    public final String zzd(Context context, String str, View view, Activity activity) throws RemoteException {
        return this.zza.zzi(new vb7(context), new vb7(""), new vb7(view), new vb7(null));
    }
}
