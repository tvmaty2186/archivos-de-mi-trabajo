package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class hgc implements ServiceConnection, BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {
    public volatile boolean a;
    public volatile ndc b;
    public final /* synthetic */ xfc c;

    public hgc(xfc xfcVar) {
        this.c = xfcVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        Preconditions.checkMainThread("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                Preconditions.checkNotNull(this.b);
                this.c.zzl().R(new ggc(this, (adc) this.b.getService(), 1));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.b = null;
                this.a = false;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        int i2;
        Preconditions.checkMainThread("MeasurementServiceConnection.onConnectionFailed");
        odc odcVar = ((oec) this.c.b).f3800i;
        if (odcVar == null || !odcVar.c) {
            odcVar = null;
        }
        if (odcVar != null) {
            odcVar.j.b("Service connection failed", connectionResult);
        }
        synchronized (this) {
            i2 = 0;
            this.a = false;
            this.b = null;
        }
        this.c.zzl().R(new igc(this, i2));
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i2) {
        Preconditions.checkMainThread("MeasurementServiceConnection.onConnectionSuspended");
        xfc xfcVar = this.c;
        xfcVar.zzj().n.a("Service connection suspended");
        xfcVar.zzl().R(new igc(this, 1));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Preconditions.checkMainThread("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            int i2 = 0;
            if (iBinder == null) {
                this.a = false;
                this.c.zzj().g.a("Service connected with null binder");
                return;
            }
            adc fdcVar = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    fdcVar = iInterfaceQueryLocalInterface instanceof adc ? (adc) iInterfaceQueryLocalInterface : new fdc(iBinder);
                    this.c.zzj().o.a("Bound to IMeasurementService interface");
                } else {
                    this.c.zzj().g.b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.c.zzj().g.a("Service connect failed to get IMeasurementService");
            }
            if (fdcVar == null) {
                this.a = false;
                try {
                    ConnectionTracker connectionTracker = ConnectionTracker.getInstance();
                    xfc xfcVar = this.c;
                    connectionTracker.unbindService(((oec) xfcVar.b).a, xfcVar.d);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.c.zzl().R(new ggc(this, fdcVar, i2));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Preconditions.checkMainThread("MeasurementServiceConnection.onServiceDisconnected");
        xfc xfcVar = this.c;
        xfcVar.zzj().n.a("Service disconnected");
        xfcVar.zzl().R(new y7a(this, 23, componentName, false));
    }
}
