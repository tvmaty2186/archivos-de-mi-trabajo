package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class e49 implements Runnable {
    public final /* synthetic */ int a;
    public final Runnable b;

    public /* synthetic */ e49(Runnable runnable, int i2) {
        this.a = i2;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    this.b.run();
                } catch (Exception e) {
                    r32.i(e, "Executor", "Background execution failure.");
                    return;
                }
                break;
            default:
                this.b.run();
                break;
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return this.b.toString();
            default:
                return super.toString();
        }
    }
}
