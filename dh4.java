package defpackage;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class dh4 implements mx2 {
    public static final dh4 c = new dh4("FOLD");
    public static final dh4 d = new dh4("HINGE");
    public final /* synthetic */ int a;
    public String b;

    public dh4(String str) {
        this.a = 0;
        this.b = str;
    }

    @Override // defpackage.mx2
    public List lookup(String str) throws UnknownHostException {
        InetAddress byName = InetAddress.getByName(this.b);
        ArrayList arrayList = new ArrayList();
        arrayList.add(byName);
        return arrayList;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return this.b;
            default:
                return super.toString();
        }
    }
}
