package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class x87 implements Handler.Callback, ServiceConnection {
    public final Context a;
    public final Handler b;
    public final HashMap c = new HashMap();
    public HashSet d = new HashSet();

    public x87(Context context) {
        this.a = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(w87 w87Var) {
        boolean z;
        ArrayDeque arrayDeque = w87Var.d;
        ComponentName componentName = w87Var.a;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
            arrayDeque.size();
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (w87Var.b) {
            z = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.a;
            boolean zBindService = context.bindService(component, this, 33);
            w87Var.b = zBindService;
            if (zBindService) {
                w87Var.e = 0;
            } else {
                Objects.toString(componentName);
                context.unbindService(this);
            }
            z = w87Var.b;
        }
        if (!z || w87Var.c == null) {
            b(w87Var);
            return;
        }
        while (true) {
            u87 u87Var = (u87) arrayDeque.peek();
            if (u87Var == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    u87Var.toString();
                }
                u87Var.a(w87Var.c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Objects.toString(componentName);
                }
            } catch (RemoteException unused2) {
                Objects.toString(componentName);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        b(w87Var);
    }

    public final void b(w87 w87Var) {
        ComponentName componentName = w87Var.a;
        ArrayDeque arrayDeque = w87Var.d;
        Handler handler = this.b;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i2 = w87Var.e;
        int i3 = i2 + 1;
        w87Var.e = i3;
        if (i3 <= 6) {
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), (1 << i2) * 1000);
            return;
        }
        arrayDeque.size();
        Objects.toString(componentName);
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i2 = message.what;
        ip4 ip4Var = null;
        if (i2 == 0) {
            u87 u87Var = (u87) message.obj;
            String string = Settings.Secure.getString(this.a.getContentResolver(), "enabled_notification_listeners");
            synchronized (y87.c) {
                if (string != null) {
                    try {
                        if (!string.equals(y87.d)) {
                            String[] strArrSplit = string.split(":", -1);
                            HashSet hashSet2 = new HashSet(strArrSplit.length);
                            for (String str : strArrSplit) {
                                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                                if (componentNameUnflattenFromString != null) {
                                    hashSet2.add(componentNameUnflattenFromString.getPackageName());
                                }
                            }
                            y87.e = hashSet2;
                            y87.d = string;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                hashSet = y87.e;
            }
            if (!hashSet.equals(this.d)) {
                this.d = hashSet;
                List<ResolveInfo> listQueryIntentServices = this.a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet<ComponentName> hashSet3 = new HashSet();
                for (ResolveInfo resolveInfo : listQueryIntentServices) {
                    if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            componentName.toString();
                        } else {
                            hashSet3.add(componentName);
                        }
                    }
                }
                for (ComponentName componentName2 : hashSet3) {
                    if (!this.c.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Objects.toString(componentName2);
                        }
                        this.c.put(componentName2, new w87(componentName2));
                    }
                }
                Iterator it = this.c.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Objects.toString(entry.getKey());
                        }
                        w87 w87Var = (w87) entry.getValue();
                        if (w87Var.b) {
                            this.a.unbindService(this);
                            w87Var.b = false;
                        }
                        w87Var.c = null;
                        it.remove();
                    }
                }
            }
            for (w87 w87Var2 : this.c.values()) {
                w87Var2.d.add(u87Var);
                a(w87Var2);
            }
        } else if (i2 == 1) {
            v87 v87Var = (v87) message.obj;
            ComponentName componentName3 = v87Var.a;
            IBinder iBinder = v87Var.b;
            w87 w87Var3 = (w87) this.c.get(componentName3);
            if (w87Var3 != null) {
                int i3 = hp4.a;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ip4.f9);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ip4)) {
                        gp4 gp4Var = new gp4();
                        gp4Var.a = iBinder;
                        ip4Var = gp4Var;
                    } else {
                        ip4Var = (ip4) iInterfaceQueryLocalInterface;
                    }
                }
                w87Var3.c = ip4Var;
                w87Var3.e = 0;
                a(w87Var3);
                return true;
            }
        } else if (i2 == 2) {
            w87 w87Var4 = (w87) this.c.get((ComponentName) message.obj);
            if (w87Var4 != null) {
                if (w87Var4.b) {
                    this.a.unbindService(this);
                    w87Var4.b = false;
                }
                w87Var4.c = null;
                return true;
            }
        } else {
            if (i2 != 3) {
                return false;
            }
            w87 w87Var5 = (w87) this.c.get((ComponentName) message.obj);
            if (w87Var5 != null) {
                a(w87Var5);
                return true;
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.b.obtainMessage(1, new v87(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.b.obtainMessage(2, componentName).sendToTarget();
    }
}
