package defpackage;

import android.os.Parcel;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class khc extends zza {
    public final lp4 F(vb7 vb7Var, String str, int i2, vb7 vb7Var2) {
        Parcel parcelZza = zza();
        zzc.zze(parcelZza, vb7Var);
        parcelZza.writeString(str);
        parcelZza.writeInt(i2);
        zzc.zze(parcelZza, vb7Var2);
        return k5c.e(zzB(2, parcelZza));
    }

    public final lp4 G(vb7 vb7Var, String str, int i2, vb7 vb7Var2) {
        Parcel parcelZza = zza();
        zzc.zze(parcelZza, vb7Var);
        parcelZza.writeString(str);
        parcelZza.writeInt(i2);
        zzc.zze(parcelZza, vb7Var2);
        return k5c.e(zzB(3, parcelZza));
    }
}
