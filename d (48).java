package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import defpackage.bp4;
import defpackage.ki1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends Binder implements bp4 {
    public final /* synthetic */ e a;

    public d(e eVar) {
        this.a = eVar;
        attachInterface(this, bp4.d9);
    }

    @Override // defpackage.bp4
    public final void e(String[] strArr) {
        strArr.getClass();
        e eVar = this.a;
        ki1.C(eVar.d, null, null, new MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1(strArr, eVar, null), 3);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        String str = bp4.d9;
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
        e(parcel.createStringArray());
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
