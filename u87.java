package defpackage;

import android.app.Notification;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class u87 {
    public final String a;
    public final int b;
    public final String c;
    public final Notification d;

    public u87(String str, int i2, String str2, Notification notification) {
        this.a = str;
        this.b = i2;
        this.c = str2;
        this.d = notification;
    }

    public final void a(ip4 ip4Var) {
        String str = this.a;
        int i2 = this.b;
        String str2 = this.c;
        gp4 gp4Var = (gp4) ip4Var;
        gp4Var.getClass();
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(ip4.f9);
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i2);
            parcelObtain.writeString(str2);
            Notification notification = this.d;
            if (notification != null) {
                parcelObtain.writeInt(1);
                notification.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            gp4Var.a.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotifyTask[packageName:");
        sb.append(this.a);
        sb.append(", id:");
        sb.append(this.b);
        sb.append(", tag:");
        return dv9.l(sb, this.c, "]");
    }
}
