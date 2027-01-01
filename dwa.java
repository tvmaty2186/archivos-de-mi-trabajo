package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.core.content.UnusedAppRestrictionsBackportService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class dwa extends Binder implements mq4 {
    public final /* synthetic */ UnusedAppRestrictionsBackportService a;

    public dwa(UnusedAppRestrictionsBackportService unusedAppRestrictionsBackportService) {
        this.a = unusedAppRestrictionsBackportService;
        attachInterface(this, mq4.i9);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        lq4 lq4Var;
        String str = mq4.i9;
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
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            lq4Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(lq4.h9);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof lq4)) {
                kq4 kq4Var = new kq4();
                kq4Var.a = strongBinder;
                lq4Var = kq4Var;
            } else {
                lq4Var = (lq4) iInterfaceQueryLocalInterface;
            }
        }
        if (lq4Var == null) {
            return true;
        }
        this.a.a();
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
