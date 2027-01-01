package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class n82 implements k48 {
    public final /* synthetic */ int a;

    @Override // defpackage.k48
    public final boolean apply(Object obj) {
        switch (this.a) {
            case 0:
                return ((Map.Entry) obj).getKey() != null;
            case 1:
                return ((String) obj) != null;
            case 2:
                return ((String) obj) != null;
            case 3:
                return ((Map.Entry) obj).getKey() != null;
            default:
                return ((Class) obj).isInterface();
        }
    }
}
