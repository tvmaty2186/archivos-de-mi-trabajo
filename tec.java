package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.cloudmessaging.zzd;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tec implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ zgc b;

    public /* synthetic */ tec(zgc zgcVar, int i2) {
        this.a = i2;
        this.b = zgcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                break;
            default:
                zgc zgcVar = this.b;
                synchronized (zgcVar) {
                    if (zgcVar.a == 1) {
                        zgcVar.a(1, "Timed out while binding");
                    }
                    break;
                }
                return;
        }
        while (true) {
            zgc zgcVar2 = this.b;
            synchronized (zgcVar2) {
                try {
                    if (zgcVar2.a != 2) {
                        return;
                    }
                    if (zgcVar2.d.isEmpty()) {
                        zgcVar2.c();
                        return;
                    }
                    rhc rhcVar = (rhc) zgcVar2.d.poll();
                    zgcVar2.e.put(rhcVar.a, rhcVar);
                    zgcVar2.f.b.schedule(new ms5(zgcVar2, rhcVar, 3), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        "Sending ".concat(String.valueOf(rhcVar));
                    }
                    vhc vhcVar = zgcVar2.f;
                    Messenger messenger = zgcVar2.b;
                    int i2 = rhcVar.c;
                    Context context = vhcVar.a;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i2;
                    messageObtain.arg1 = rhcVar.a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", rhcVar.b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", rhcVar.d);
                    messageObtain.setData(bundle);
                    try {
                        py5 py5Var = zgcVar2.c;
                        Messenger messenger2 = (Messenger) py5Var.b;
                        if (messenger2 != null) {
                            messenger2.send(messageObtain);
                        } else {
                            zzd zzdVar = (zzd) py5Var.c;
                            if (zzdVar == null) {
                                throw new IllegalStateException("Both messengers are null");
                            }
                            zzdVar.zzb(messageObtain);
                        }
                    } catch (RemoteException e) {
                        zgcVar2.a(2, e.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
