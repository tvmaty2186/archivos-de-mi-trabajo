package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzbu;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class gdc extends zzbu implements edc {
    @Override // defpackage.edc
    public final void zza(List list) throws RemoteException {
        Parcel parcelB_ = b_();
        parcelB_.writeTypedList(list);
        zzc(2, parcelB_);
    }
}
