package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class hzb extends y6c {
    public final /* synthetic */ int b = 1;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public hzb(zp6 zp6Var, IBinder iBinder) {
        this.c = iBinder;
        this.d = zp6Var;
    }

    @Override // defpackage.y6c
    public final void c() {
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (i2) {
            case 0:
                mzb mzbVar = (mzb) ((zp6) obj).b;
                mzbVar.n = (IInterface) mzbVar.f3689i.b((IBinder) obj2);
                s6c s6cVar = mzbVar.b;
                int i3 = 0;
                s6cVar.b("linkToDeath", new Object[0]);
                try {
                    mzbVar.n.asBinder().linkToDeath(mzbVar.k, 0);
                } catch (RemoteException e) {
                    s6cVar.a(e, "linkToDeath failed", new Object[0]);
                }
                mzbVar.g = false;
                ArrayList arrayList = mzbVar.d;
                int size = arrayList.size();
                while (i3 < size) {
                    Object obj3 = arrayList.get(i3);
                    i3++;
                    ((Runnable) obj3).run();
                }
                mzbVar.d.clear();
                break;
            default:
                ((n1c) obj).c.trySetResult(Integer.valueOf(ozb.a((Context) obj2)));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hzb(n1c n1cVar, TaskCompletionSource taskCompletionSource, Context context) {
        super(taskCompletionSource);
        this.c = context;
        this.d = n1cVar;
    }
}
