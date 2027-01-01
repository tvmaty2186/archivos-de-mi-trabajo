package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.integrity.StandardIntegrityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class j1c extends m1c {
    public final /* synthetic */ long c;
    public final /* synthetic */ TaskCompletionSource d;
    public final /* synthetic */ n1c e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1c(n1c n1cVar, TaskCompletionSource taskCompletionSource, long j, TaskCompletionSource taskCompletionSource2) {
        super(n1cVar, taskCompletionSource);
        this.c = j;
        this.d = taskCompletionSource2;
        this.e = n1cVar;
    }

    @Override // defpackage.y6c
    public final void c() {
        TaskCompletionSource taskCompletionSource = this.d;
        long j = this.c;
        n1c n1cVar = this.e;
        if (n1c.d(n1cVar)) {
            a(new StandardIntegrityException(-2, null));
            return;
        }
        if (n1c.c(n1cVar)) {
            a(new StandardIntegrityException(-14, null));
            return;
        }
        try {
            x4c x4cVar = (x4c) n1cVar.e.n;
            Bundle bundleB = n1c.b(n1cVar, j);
            l1c l1cVar = new l1c(n1cVar, taskCompletionSource, 1);
            m4c m4cVar = (m4c) x4cVar;
            m4cVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(m4cVar.b);
            int i2 = i2c.a;
            parcelObtain.writeInt(1);
            bundleB.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(l1cVar);
            m4cVar.F(2, parcelObtain);
        } catch (RemoteException e) {
            n1cVar.a.a(e, "warmUpIntegrityToken(%s)", Long.valueOf(j));
            taskCompletionSource.trySetException(new StandardIntegrityException(-100, e));
        }
    }
}
