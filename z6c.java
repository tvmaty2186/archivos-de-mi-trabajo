package defpackage;

import android.content.Context;
import io.bidmachine.Executable;
import io.bidmachine.NetworkRegistry;
import io.bidmachine.SessionManager;
import io.bidmachine.protobuf.AdNetwork;
import io.bidmachine.t;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class z6c implements Executable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ppb b;

    public /* synthetic */ z6c(ppb ppbVar, int i2) {
        this.a = i2;
        this.b = ppbVar;
    }

    @Override // io.bidmachine.Executable
    public final void execute(Object obj) {
        List<AdNetwork> adNetworksList;
        int i2 = this.a;
        ppb ppbVar = this.b;
        a7c a7cVar = (a7c) obj;
        switch (i2) {
            case 0:
                ((t) ppbVar.a).b(SessionManager.get().getSessionId(), a7cVar.a, a7cVar.b);
                break;
            default:
                Context context = ((t) ppbVar.a).s;
                if (context != null && (adNetworksList = a7cVar.a.getAdNetworksList()) != null) {
                    Iterator<AdNetwork> it = adNetworksList.iterator();
                    while (it.hasNext()) {
                        NetworkRegistry.registerInitNetwork(context, it.next());
                    }
                }
                break;
        }
    }
}
