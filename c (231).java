package com.facebook.login;

import android.content.ComponentName;
import android.os.RemoteException;
import defpackage.bz1;
import defpackage.cz1;
import defpackage.dz1;
import defpackage.vy1;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends cz1 {
    public static bz1 b;
    public static dz1 c;
    public static final ReentrantLock d = new ReentrantLock();

    @Override // defpackage.cz1
    public final void onCustomTabsServiceConnected(ComponentName componentName, vy1 vy1Var) {
        bz1 bz1Var;
        componentName.getClass();
        try {
            vy1Var.a.warmup(0L);
        } catch (RemoteException unused) {
        }
        b = (bz1) vy1Var;
        ReentrantLock reentrantLock = d;
        reentrantLock.lock();
        if (c == null && (bz1Var = b) != null) {
            c = bz1Var.c(null);
        }
        reentrantLock.unlock();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        componentName.getClass();
    }
}
