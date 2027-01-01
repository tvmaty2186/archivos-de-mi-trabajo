package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i52 implements kv5, jv5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;

    public /* synthetic */ i52(Object obj, List list, int i2) {
        this.a = i2;
        this.b = list;
    }

    @Override // defpackage.kv5
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                ((dk) obj).getClass();
                break;
            case 1:
                ((ck) obj).getClass();
                break;
            case 2:
                ((pu7) obj).onCues(this.b);
                break;
            default:
                ((ou7) obj).onCues(this.b);
                break;
        }
    }

    public /* synthetic */ i52(List list, int i2) {
        this.a = i2;
        this.b = list;
    }
}
