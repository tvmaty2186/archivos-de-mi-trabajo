package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class mz implements Iterable, bl5 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ mz(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return mq5.M((Object[]) obj);
            case 1:
                return new k23((Iterator) ((Function0) obj).invoke());
            case 2:
                return new te2((ue2) obj);
            default:
                return new f1((ca3) obj);
        }
    }
}
