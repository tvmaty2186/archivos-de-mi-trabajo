package io.adjoe.core.net;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s5 implements n6 {
    public final p6 a;
    public final ld b;

    public s5(n6 n6Var, p6 p6Var) {
        n6Var.getClass();
        p6Var.getClass();
        this.a = new p6(p6Var);
        this.b = n6Var.a();
    }

    @Override // io.adjoe.core.net.n6
    public final s5 a(p6 p6Var) {
        p6Var.getClass();
        p6 p6Var2 = new p6();
        p6 p6Var3 = this.a;
        p6Var3.getClass();
        for (Map.Entry entry : p6Var3.a.entrySet()) {
            p6Var2.a((String) entry.getKey(), (String) entry.getValue());
        }
        p6Var.getClass();
        for (Map.Entry entry2 : p6Var.a.entrySet()) {
            p6Var2.a((String) entry2.getKey(), (String) entry2.getValue());
        }
        return new s5(this.b, p6Var2);
    }

    @Override // io.adjoe.core.net.n6
    public final ld a() {
        return this.b;
    }

    @Override // io.adjoe.core.net.n6
    public final void a(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.b.a(str, str2, null, o6.ERROR, this.a.a);
    }
}
