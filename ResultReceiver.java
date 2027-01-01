package android.support.v4.os;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import defpackage.a78;
import defpackage.dq4;
import defpackage.eq4;
import defpackage.sx8;
import defpackage.wu;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"BanParcelableUsage"})
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new a78(7);
    public final boolean a;
    public final Handler b;
    public eq4 c;

    public ResultReceiver(Parcel parcel) {
        this.a = false;
        eq4 eq4Var = null;
        this.b = null;
        IBinder strongBinder = parcel.readStrongBinder();
        int i2 = sx8.b;
        if (strongBinder != null) {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(eq4.g9);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof eq4)) {
                dq4 dq4Var = new dq4();
                dq4Var.a = strongBinder;
                eq4Var = dq4Var;
            } else {
                eq4Var = (eq4) iInterfaceQueryLocalInterface;
            }
        }
        this.c = eq4Var;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void send(int i2, Bundle bundle) {
        if (this.a) {
            Handler handler = this.b;
            if (handler != null) {
                handler.post(new wu(this, i2, bundle, 3));
                return;
            } else {
                a(i2, bundle);
                return;
            }
        }
        eq4 eq4Var = this.c;
        if (eq4Var != null) {
            try {
                eq4Var.h(i2, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i2) {
        synchronized (this) {
            try {
                if (this.c == null) {
                    this.c = new sx8(this);
                }
                parcel.writeStrongBinder(this.c.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ResultReceiver(Handler handler) {
        this.a = true;
        this.b = handler;
    }

    public void a(int i2, Bundle bundle) {
    }
}
