package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p000authapi.zbc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class e9c extends f9c {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final void doExecute(Api.AnyClient anyClient) throws RemoteException {
        a9c a9cVar = (a9c) anyClient;
        i9c i9cVar = (i9c) a9cVar.getService();
        c9c c9cVar = new c9c(this, 1);
        GoogleSignInOptions googleSignInOptions = a9cVar.a;
        Parcel parcelZba = i9cVar.zba();
        zbc.zbd(parcelZba, c9cVar);
        zbc.zbc(parcelZba, googleSignInOptions);
        i9cVar.zbb(103, parcelZba);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ Result createFailedResult(Status status) {
        return status;
    }
}
