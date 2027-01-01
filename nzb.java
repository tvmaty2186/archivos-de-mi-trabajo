package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.integrity.IntegrityServiceException;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import com.google.android.play.integrity.internal.af;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class nzb extends y6c {
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ Long c;
    public final /* synthetic */ TaskCompletionSource d;
    public final /* synthetic */ IntegrityTokenRequest e;
    public final /* synthetic */ qzb f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nzb(qzb qzbVar, TaskCompletionSource taskCompletionSource, byte[] bArr, Long l, TaskCompletionSource taskCompletionSource2, IntegrityTokenRequest integrityTokenRequest) {
        super(taskCompletionSource);
        this.b = bArr;
        this.c = l;
        this.d = taskCompletionSource2;
        this.e = integrityTokenRequest;
        this.f = qzbVar;
    }

    @Override // defpackage.y6c
    public final void a(Exception exc) {
        if (exc instanceof af) {
            super.a(new IntegrityServiceException(-9, exc));
        } else {
            super.a(exc);
        }
    }

    @Override // defpackage.y6c
    public final void c() {
        TaskCompletionSource taskCompletionSource = this.d;
        qzb qzbVar = this.f;
        try {
            v5c v5cVar = (v5c) qzbVar.e.n;
            Bundle bundleA = qzb.a(qzbVar, this.b, this.c);
            pzb pzbVar = new pzb(qzbVar, taskCompletionSource);
            o5c o5cVar = (o5c) v5cVar;
            o5cVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(o5cVar.b);
            int i2 = i2c.a;
            parcelObtain.writeInt(1);
            bundleA.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(pzbVar);
            o5cVar.F(2, parcelObtain);
        } catch (RemoteException e) {
            qzbVar.a.a(e, "requestIntegrityToken(%s)", this.e);
            taskCompletionSource.trySetException(new IntegrityServiceException(-100, e));
        }
    }
}
