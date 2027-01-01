package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public interface e6c extends Runnable {
    void p();

    @Override // java.lang.Runnable
    default void run() {
        try {
            p();
        } catch (Throwable th) {
            try {
                az5.i(th);
            } catch (Throwable unused) {
            }
        }
    }
}
