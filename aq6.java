package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.room.MultiInstanceInvalidationService;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class aq6 extends Binder implements dp4 {
    public static final /* synthetic */ int b = 0;
    public final /* synthetic */ MultiInstanceInvalidationService a;

    public aq6(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.a = multiInstanceInvalidationService;
        attachInterface(this, dp4.e9);
    }

    @Override // defpackage.dp4
    public final void B(bp4 bp4Var, int i2) {
        bp4Var.getClass();
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.a;
        synchronized (multiInstanceInvalidationService.c) {
            multiInstanceInvalidationService.c.unregister(bp4Var);
        }
    }

    @Override // defpackage.dp4
    public final int n(bp4 bp4Var, String str) {
        bp4Var.getClass();
        int i2 = 0;
        if (str == null) {
            return 0;
        }
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.a;
        synchronized (multiInstanceInvalidationService.c) {
            try {
                int i3 = multiInstanceInvalidationService.a + 1;
                multiInstanceInvalidationService.a = i3;
                if (multiInstanceInvalidationService.c.register(bp4Var, Integer.valueOf(i3))) {
                    multiInstanceInvalidationService.b.put(Integer.valueOf(i3), str);
                    i2 = i3;
                } else {
                    multiInstanceInvalidationService.a--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i2;
    }

    @Override // defpackage.dp4
    public final void o(int i2, String[] strArr) {
        strArr.getClass();
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.a;
        synchronized (multiInstanceInvalidationService.c) {
            try {
                String str = (String) multiInstanceInvalidationService.b.get(Integer.valueOf(i2));
                if (str == null) {
                    return;
                }
                int iBeginBroadcast = multiInstanceInvalidationService.c.beginBroadcast();
                int i3 = 0;
                while (true) {
                    bq6 bq6Var = multiInstanceInvalidationService.c;
                    if (i3 >= iBeginBroadcast) {
                        bq6Var.finishBroadcast();
                        Unit unit = Unit.a;
                        return;
                    }
                    try {
                        Object broadcastCookie = bq6Var.getBroadcastCookie(i3);
                        broadcastCookie.getClass();
                        Integer num = (Integer) broadcastCookie;
                        int iIntValue = num.intValue();
                        String str2 = (String) multiInstanceInvalidationService.b.get(num);
                        if (i2 != iIntValue && str.equals(str2)) {
                            try {
                                ((bp4) multiInstanceInvalidationService.c.getBroadcastItem(i3)).e(strArr);
                                Unit unit2 = Unit.a;
                            } catch (RemoteException unused) {
                            }
                        }
                        i3++;
                    } catch (Throwable th) {
                        multiInstanceInvalidationService.c.finishBroadcast();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        String str = dp4.e9;
        if (i2 >= 1 && i2 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i2 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        bp4 bp4Var = null;
        bp4 bp4Var2 = null;
        if (i2 == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(bp4.d9);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof bp4)) {
                    ap4 ap4Var = new ap4();
                    ap4Var.a = strongBinder;
                    bp4Var = ap4Var;
                } else {
                    bp4Var = (bp4) iInterfaceQueryLocalInterface;
                }
            }
            int iN = n(bp4Var, parcel.readString());
            parcel2.writeNoException();
            parcel2.writeInt(iN);
            return true;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                return super.onTransact(i2, parcel, parcel2, i3);
            }
            o(parcel.readInt(), parcel.createStringArray());
            return true;
        }
        IBinder strongBinder2 = parcel.readStrongBinder();
        if (strongBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(bp4.d9);
            if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof bp4)) {
                ap4 ap4Var2 = new ap4();
                ap4Var2.a = strongBinder2;
                bp4Var2 = ap4Var2;
            } else {
                bp4Var2 = (bp4) iInterfaceQueryLocalInterface2;
            }
        }
        B(bp4Var2, parcel.readInt());
        parcel2.writeNoException();
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
