package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.integrity.StandardIntegrityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class k1c extends m1c {
    public final /* synthetic */ du9 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TaskCompletionSource f;
    public final /* synthetic */ n1c g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1c(n1c n1cVar, TaskCompletionSource taskCompletionSource, du9 du9Var, long j, long j2, TaskCompletionSource taskCompletionSource2) {
        super(n1cVar, taskCompletionSource);
        this.c = du9Var;
        this.d = j;
        this.e = j2;
        this.f = taskCompletionSource2;
        this.g = n1cVar;
    }

    @Override // defpackage.y6c
    public final void c() {
        TaskCompletionSource taskCompletionSource = this.f;
        n1c n1cVar = this.g;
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
            Bundle bundleA = n1c.a(n1cVar, this.c, this.d, this.e);
            l1c l1cVar = new l1c(n1cVar, taskCompletionSource, 0);
            m4c m4cVar = (m4c) x4cVar;
            m4cVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(m4cVar.b);
            int i2 = i2c.a;
            parcelObtain.writeInt(1);
            bundleA.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(l1cVar);
            m4cVar.F(3, parcelObtain);
        } catch (RemoteException e) {
            s6c s6cVar = n1cVar.a;
            v4c v4cVar = (v4c) this.c;
            s6cVar.a(e, "requestExpressIntegrityToken(%s, %s, %s)", v4cVar.a, v4cVar.b, Long.valueOf(this.d));
            taskCompletionSource.trySetException(new StandardIntegrityException(-100, e));
        }
    }
}
