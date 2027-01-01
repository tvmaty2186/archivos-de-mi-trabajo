package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.os.ResultReceiver;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class sx8 extends Binder implements eq4 {
    public static final /* synthetic */ int b = 0;
    public final /* synthetic */ ResultReceiver a;

    public sx8(ResultReceiver resultReceiver) {
        this.a = resultReceiver;
        attachInterface(this, eq4.g9);
    }

    @Override // defpackage.eq4
    public final void h(int i2, Bundle bundle) {
        ResultReceiver resultReceiver = this.a;
        Handler handler = resultReceiver.b;
        if (handler != null) {
            handler.post(new wu(resultReceiver, i2, bundle, 3));
        } else {
            resultReceiver.a(i2, bundle);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        String str = eq4.g9;
        if (i2 >= 1 && i2 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i2 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i2 != 1) {
            return super.onTransact(i2, parcel, parcel2, i3);
        }
        h(parcel.readInt(), (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
