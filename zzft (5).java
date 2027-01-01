package com.google.android.gms.internal.pal;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.common.internal.ShowFirstParty;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@ShowFirstParty
public class zzft {
    protected zzfr zza;

    @Deprecated
    public final String zza(Context context, String str) throws RemoteException {
        return this.zza.zze(new vb7(context), "");
    }

    @Deprecated
    public final String zzb(Context context, byte[] bArr) throws RemoteException {
        return this.zza.zzg(new vb7(context), null);
    }

    public final String zzc(Context context, View view, Activity activity) throws RemoteException {
        return this.zza.zzk(new vb7(context), new vb7(null), new vb7(activity));
    }

    public final void zzd(MotionEvent motionEvent) throws RemoteException {
        this.zza.zzl(new vb7(motionEvent));
    }
}
