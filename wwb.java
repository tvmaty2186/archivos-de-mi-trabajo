package defpackage;

import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class wwb implements PrivilegedAction {
    public final /* synthetic */ String a;
    public final /* synthetic */ xwb b;

    public wwb(xwb xwbVar, String str) {
        this.b = xwbVar;
        this.a = str;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        ClassLoader classLoader = this.b.c;
        String str = this.a;
        return classLoader != null ? classLoader.getResourceAsStream(str) : ClassLoader.getSystemResourceAsStream(str);
    }
}
