package defpackage;

import java.util.UUID;
import kotlin.Lazy;
import kotlin.a;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class we9 {
    public final Lazy a = a.b(new ue9(5));
    public final Lazy b = a.b(new u58(this, 26));
    public final Object c = new Object();
    public String d;
    public long e;

    public we9() {
        String string = UUID.randomUUID().toString();
        string.getClass();
        this.d = d.u(string, "-", "", false);
        this.e = System.currentTimeMillis();
    }
}
