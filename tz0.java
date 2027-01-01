package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class tz0 implements Runnable, qz0 {
    public final /* synthetic */ int a;
    public final AtomicBoolean b;

    public tz0(int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = new AtomicBoolean(false);
                break;
            default:
                this.b = new AtomicBoolean(false);
                break;
        }
    }

    @Override // defpackage.qz0
    public void a(boolean z) {
        switch (this.a) {
            case 0:
                this.b.set(z);
                break;
            default:
                this.b.set(z);
                break;
        }
    }

    public abstract void c();

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                if (!this.b.get()) {
                    c();
                    break;
                }
                break;
            default:
                if (!this.b.get()) {
                    c();
                    break;
                }
                break;
        }
    }
}
