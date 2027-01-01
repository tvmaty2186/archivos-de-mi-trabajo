package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class wec extends ve {
    public boolean c;

    public wec(oec oecVar) {
        super(oecVar);
        ((oec) this.b).F++;
    }

    public final void J() {
        if (this.c) {
            return;
        }
        j2b.h("Not initialized");
    }

    public final void K() {
        if (this.c) {
            j2b.h("Can't initialize twice");
        } else {
            if (L()) {
                return;
            }
            ((oec) this.b).H.incrementAndGet();
            this.c = true;
        }
    }

    public abstract boolean L();
}
