package defpackage;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class lx3 extends tu8 {
    public static final cg6 e;
    public final List c;
    public final List d;

    static {
        Pattern pattern = cg6.e;
        e = xz8.E("application/x-www-form-urlencoded");
    }

    public lx3(ArrayList arrayList, ArrayList arrayList2) {
        arrayList.getClass();
        arrayList2.getClass();
        this.c = Util.toImmutableList(arrayList);
        this.d = Util.toImmutableList(arrayList2);
    }

    public final String a(int i2) {
        return xj6.p(0, 0, 3, (String) this.c.get(i2));
    }

    public final String b(int i2) {
        return xj6.p(0, 0, 3, (String) this.d.get(i2));
    }

    public final long c(kt0 kt0Var, boolean z) throws EOFException {
        bt0 buffer;
        if (z) {
            buffer = new bt0();
        } else {
            kt0Var.getClass();
            buffer = kt0Var.getBuffer();
        }
        List list = this.c;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 > 0) {
                buffer.m0(38);
            }
            buffer.C0((String) list.get(i2));
            buffer.m0(61);
            buffer.C0((String) this.d.get(i2));
        }
        if (!z) {
            return 0L;
        }
        long j = buffer.b;
        buffer.k();
        return j;
    }

    @Override // defpackage.tu8
    public final long contentLength() {
        return c(null, true);
    }

    @Override // defpackage.tu8
    public final cg6 contentType() {
        return e;
    }

    @Override // defpackage.tu8
    public final void writeTo(kt0 kt0Var) throws EOFException {
        kt0Var.getClass();
        c(kt0Var, false);
    }
}
