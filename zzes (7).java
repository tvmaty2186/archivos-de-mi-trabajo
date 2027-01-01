package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzes {

    @Nullable
    private static zzes zza;
    private final Executor zzb;
    private final CopyOnWriteArrayList zzc;
    private final Object zzd;
    private int zze;
    private boolean zzf;

    private zzes(final Context context) {
        Executor executorZza = zzdi.zza();
        this.zzb = executorZza;
        this.zzc = new CopyOnWriteArrayList();
        this.zzd = new Object();
        this.zze = 0;
        executorZza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzep
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(new zzer(this.zza, null), intentFilter);
            }
        });
    }

    public static synchronized zzes zza(Context context) {
        try {
            if (zza == null) {
                zza = new zzes(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }

    private final void zzg() {
        CopyOnWriteArrayList<zzeo> copyOnWriteArrayList = this.zzc;
        for (zzeo zzeoVar : copyOnWriteArrayList) {
            if (zzeoVar.zza()) {
                copyOnWriteArrayList.remove(zzeoVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzh, reason: merged with bridge method [inline-methods] */
    public final void zze(int i2) {
        zzg();
        synchronized (this.zzd) {
            try {
                if (this.zzf && this.zze == i2) {
                    return;
                }
                this.zzf = true;
                this.zze = i2;
                Iterator it = this.zzc.iterator();
                while (it.hasNext()) {
                    ((zzeo) it.next()).zzb();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzb(zzem zzemVar, Executor executor) {
        boolean z;
        zzg();
        zzeo zzeoVar = new zzeo(this, zzemVar, executor);
        synchronized (this.zzd) {
            this.zzc.add(zzeoVar);
            z = this.zzf;
        }
        if (z) {
            zzeoVar.zzb();
        }
    }

    public final int zzc() {
        int i2;
        synchronized (this.zzd) {
            i2 = this.zze;
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:21:0x0038  */
    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x004d  */
    public final /* synthetic */ void zzd(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i2 = 0;
        if (connectivityManager != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                    i2 = 1;
                } else {
                    int type = activeNetworkInfo.getType();
                    if (type == 0) {
                        switch (activeNetworkInfo.getSubtype()) {
                            case 1:
                            case 2:
                                i2 = 3;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 14:
                            case 15:
                            case 17:
                                i2 = 4;
                                break;
                            case 13:
                                i2 = 5;
                                break;
                            case 16:
                            case 19:
                            default:
                                i2 = 6;
                                break;
                            case 18:
                                i2 = 2;
                                break;
                            case 20:
                                if (Build.VERSION.SDK_INT >= 29) {
                                    i2 = 9;
                                }
                                break;
                        }
                    } else if (type == 1) {
                        i2 = 2;
                    } else if (type == 4 || type == 5) {
                        switch (activeNetworkInfo.getSubtype()) {
                            case 1:
                            case 2:
                                i2 = 3;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 14:
                            case 15:
                            case 17:
                                i2 = 4;
                                break;
                            case 13:
                                i2 = 5;
                                break;
                            case 16:
                            case 19:
                            default:
                                i2 = 6;
                                break;
                            case 18:
                                i2 = 2;
                                break;
                            case 20:
                                if (Build.VERSION.SDK_INT >= 29) {
                                    i2 = 9;
                                }
                                break;
                        }
                    } else if (type != 6) {
                        i2 = type != 9 ? 8 : 7;
                    } else {
                        i2 = 5;
                    }
                }
            } catch (SecurityException unused) {
            }
        }
        if (Build.VERSION.SDK_INT < 31 || i2 != 5) {
            zze(i2);
            return;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                throw null;
            }
            zzel zzelVar = new zzel(this);
            telephonyManager.registerTelephonyCallback(this.zzb, zzelVar);
            telephonyManager.unregisterTelephonyCallback(zzelVar);
        } catch (RuntimeException unused2) {
            zze(5);
        }
    }

    public final /* synthetic */ Executor zzf() {
        return this.zzb;
    }
}
