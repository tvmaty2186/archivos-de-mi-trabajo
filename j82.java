package defpackage;

import com.google.common.primitives.a;
import io.bidmachine.media3.common.b;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class j82 {
    public static final int[] c = {8, 13, 11, 2, 0, 1, 7};
    public nl4 a;
    public boolean b;

    public static void a(int i2, ArrayList arrayList) {
        if (a.d(c, i2, 0, 7) == -1 || arrayList.contains(Integer.valueOf(i2))) {
            return;
        }
        arrayList.add(Integer.valueOf(i2));
    }

    public b b(b bVar) {
        if (!this.b || !this.a.c(bVar)) {
            return bVar;
        }
        mx3 mx3VarA = bVar.a();
        String str = bVar.k;
        mx3VarA.m = rk6.p("application/x-media3-cues");
        mx3VarA.I = this.a.l(bVar);
        StringBuilder sb = new StringBuilder();
        sb.append(bVar.n);
        sb.append(str != null ? " ".concat(str) : "");
        mx3VarA.j = sb.toString();
        mx3VarA.r = Long.MAX_VALUE;
        return new b(mx3VarA);
    }
}
