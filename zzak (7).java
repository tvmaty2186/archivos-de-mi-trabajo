package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public interface zzak extends IInterface {
    void zzb(int i2, String[] strArr) throws RemoteException;

    void zzc(int i2, String[] strArr) throws RemoteException;

    void zzd(int i2, PendingIntent pendingIntent) throws RemoteException;
}
