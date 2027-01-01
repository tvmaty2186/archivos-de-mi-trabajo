package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.IInterface;
import android.os.RemoteException;
import defpackage.lp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public interface zzbzy extends IInterface {
    void zze(Intent intent) throws RemoteException;

    void zzf(lp4 lp4Var, String str, String str2) throws RemoteException;

    void zzg() throws RemoteException;

    void zzh(lp4 lp4Var) throws RemoteException;

    void zzi(String[] strArr, int[] iArr, lp4 lp4Var) throws RemoteException;

    void zzj(lp4 lp4Var, com.google.android.gms.ads.internal.offline.buffering.zza zzaVar) throws RemoteException;
}
