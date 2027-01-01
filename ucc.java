package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ucc extends bdc {
    public boolean c;

    public ucc(oec oecVar) {
        super(oecVar);
        ((oec) this.b).F++;
    }

    public abstract boolean M();

    public final void N() {
        if (this.c) {
            return;
        }
        j2b.h("Not initialized");
    }

    public final void O() {
        if (this.c) {
            j2b.h("Can't initialize twice");
        } else {
            if (M()) {
                return;
            }
            ((oec) this.b).H.incrementAndGet();
            this.c = true;
        }
    }
}
