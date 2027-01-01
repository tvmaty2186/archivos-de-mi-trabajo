package defpackage;

import android.app.Notification;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.newleaf.app.android.victor.services.PushService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class hd8 extends Binder implements tn4 {
    public static final /* synthetic */ int b = 0;
    public final /* synthetic */ PushService a;

    public hd8(PushService pushService) {
        this.a = pushService;
        attachInterface(this, "com.newleaf.app.android.victor.IForegroundServiceController");
    }

    @Override // defpackage.tn4
    public final void b(Notification notification) {
        if (notification == null) {
            return;
        }
        try {
            this.a.startForeground(1002, notification);
        } catch (Exception e) {
            yz0.n(e, "startForegroundNotification error :", "ForegroundService");
        }
    }

    @Override // defpackage.tn4
    public final void j(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            new li3(this.a, yzb.r(bundle)).j();
        } catch (Exception e) {
            yz0.n(e, "displayNotification error :", "ForegroundService");
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        IInterface iInterfaceQueryLocalInterface;
        if (i2 >= 1 && i2 <= 16777215) {
            parcel.enforceInterface("com.newleaf.app.android.victor.IForegroundServiceController");
        }
        if (i2 == 1598968902) {
            parcel2.writeString("com.newleaf.app.android.victor.IForegroundServiceController");
            return true;
        }
        if (i2 == 1) {
            parcel.readString();
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null && (iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.newleaf.app.android.victor.ICallback")) != null && (iInterfaceQueryLocalInterface instanceof mn4)) {
            }
            parcel2.writeNoException();
            return true;
        }
        if (i2 == 2) {
            j((Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
            parcel2.writeNoException();
            return true;
        }
        if (i2 == 3) {
            b((Notification) (parcel.readInt() != 0 ? Notification.CREATOR.createFromParcel(parcel) : null));
            parcel2.writeNoException();
            return true;
        }
        if (i2 == 4) {
            v();
            parcel2.writeNoException();
            return true;
        }
        if (i2 != 5) {
            return super.onTransact(i2, parcel, parcel2, i3);
        }
        parcel.readInt();
        parcel.readLong();
        parcel.readInt();
        parcel.readFloat();
        parcel.readDouble();
        parcel.readString();
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.tn4
    public final void v() {
        try {
            this.a.stopForeground(1);
        } catch (Exception e) {
            yz0.n(e, "stopForegroundNotification error :", "ForegroundService");
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
