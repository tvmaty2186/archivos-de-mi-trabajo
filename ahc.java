package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ahc extends zza {
    public ahc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final lp4 F(vb7 vb7Var, String str, int i2) {
        Parcel parcelZza = zza();
        zzc.zze(parcelZza, vb7Var);
        parcelZza.writeString(str);
        parcelZza.writeInt(i2);
        return k5c.e(zzB(2, parcelZza));
    }

    public final int G(vb7 vb7Var, String str, boolean z) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zze(parcelZza, vb7Var);
        parcelZza.writeString(str);
        parcelZza.writeInt(z ? 1 : 0);
        Parcel parcelZzB = zzB(3, parcelZza);
        int i2 = parcelZzB.readInt();
        parcelZzB.recycle();
        return i2;
    }

    public final lp4 H(vb7 vb7Var, String str, int i2) {
        Parcel parcelZza = zza();
        zzc.zze(parcelZza, vb7Var);
        parcelZza.writeString(str);
        parcelZza.writeInt(i2);
        return k5c.e(zzB(4, parcelZza));
    }

    public final int I(vb7 vb7Var, String str, boolean z) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zze(parcelZza, vb7Var);
        parcelZza.writeString(str);
        parcelZza.writeInt(z ? 1 : 0);
        Parcel parcelZzB = zzB(5, parcelZza);
        int i2 = parcelZzB.readInt();
        parcelZzB.recycle();
        return i2;
    }

    public final lp4 J(vb7 vb7Var, String str, boolean z, long j) {
        Parcel parcelZza = zza();
        zzc.zze(parcelZza, vb7Var);
        parcelZza.writeString(str);
        parcelZza.writeInt(z ? 1 : 0);
        parcelZza.writeLong(j);
        return k5c.e(zzB(7, parcelZza));
    }

    public final lp4 K(vb7 vb7Var, String str, int i2, vb7 vb7Var2) {
        Parcel parcelZza = zza();
        zzc.zze(parcelZza, vb7Var);
        parcelZza.writeString(str);
        parcelZza.writeInt(i2);
        zzc.zze(parcelZza, vb7Var2);
        return k5c.e(zzB(8, parcelZza));
    }

    public final int zzi() throws RemoteException {
        Parcel parcelZzB = zzB(6, zza());
        int i2 = parcelZzB.readInt();
        parcelZzB.recycle();
        return i2;
    }
}
