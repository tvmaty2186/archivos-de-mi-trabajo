package defpackage;

import com.tapjoy.TJKeyValueStorageKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class u40 implements qb7 {
    public static final u40 a = new u40();
    public static final vk3 b = vk3.a(TJKeyValueStorageKt.KEY);
    public static final vk3 c = vk3.a("value");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        gu1 gu1Var = (gu1) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, gu1Var.b());
        rb7Var.g(c, gu1Var.c());
    }
}
