package defpackage;

import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ml1 extends ll1 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ ml1(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.ll1
    public final void a(String str) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((PrintStream) obj).getClass();
                break;
            default:
                ((PrintWriter) obj).println((Object) str);
                break;
        }
    }
}
