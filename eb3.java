package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class eb3 {
    public final String a;

    public eb3(Throwable th) {
        th.getClass();
        String message = th.getMessage();
        this.a = message == null ? "Empty throwable" : message;
    }

    public final String toString() {
        return this.a;
    }

    public eb3(String str) {
        this.a = str;
    }
}
