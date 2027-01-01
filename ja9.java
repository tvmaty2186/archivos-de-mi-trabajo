package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ja9 {
    public static final ba9 a = new ba9(new byte[0], 0, 0, false, false);
    public static final int b;
    public static final AtomicReference[] c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i2 = 0; i2 < iHighestOneBit; i2++) {
            atomicReferenceArr[i2] = new AtomicReference();
        }
        c = atomicReferenceArr;
    }

    public static final void a(ba9 ba9Var) {
        ba9Var.getClass();
        if (ba9Var.f != null || ba9Var.g != null) {
            zg0.p("Failed requirement.");
            return;
        }
        if (ba9Var.d) {
            return;
        }
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        ba9 ba9Var2 = a;
        ba9 ba9Var3 = (ba9) atomicReference.getAndSet(ba9Var2);
        if (ba9Var3 == ba9Var2) {
            return;
        }
        int i2 = ba9Var3 != null ? ba9Var3.c : 0;
        if (i2 >= 65536) {
            atomicReference.set(ba9Var3);
            return;
        }
        ba9Var.f = ba9Var3;
        ba9Var.b = 0;
        ba9Var.c = i2 + 8192;
        atomicReference.set(ba9Var);
    }

    public static final ba9 b() {
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        ba9 ba9Var = a;
        ba9 ba9Var2 = (ba9) atomicReference.getAndSet(ba9Var);
        if (ba9Var2 == ba9Var) {
            return new ba9();
        }
        if (ba9Var2 == null) {
            atomicReference.set(null);
            return new ba9();
        }
        atomicReference.set(ba9Var2.f);
        ba9Var2.f = null;
        ba9Var2.c = 0;
        return ba9Var2;
    }
}
