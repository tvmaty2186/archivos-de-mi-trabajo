package defpackage;

import com.mbridge.msdk.MBridgeConstans;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class ka9 {
    public static final aa9 a = new aa9(new byte[0], 0, 0, null);
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;
    public static final AtomicReferenceArray f;
    public static final AtomicReferenceArray g;

    static {
        int iIntValue;
        int i2 = 0;
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        int i3 = iHighestOneBit / 2;
        int i4 = i3 >= 1 ? i3 : 1;
        c = i4;
        String property = System.getProperty("kotlinx.io.pool.size.bytes", Intrinsics.b(System.getProperty("java.vm.name"), "Dalvik") ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "4194304");
        property.getClass();
        Integer intOrNull = StringsKt.toIntOrNull(property);
        if (intOrNull != null && (iIntValue = intOrNull.intValue()) >= 0) {
            i2 = iIntValue;
        }
        d = i2;
        int i5 = i2 / i4;
        if (i5 < 8192) {
            i5 = 8192;
        }
        e = i5;
        f = new AtomicReferenceArray(iHighestOneBit);
        g = new AtomicReferenceArray(i4);
    }

    public static final void a(aa9 aa9Var) {
        aa9Var.getClass();
        if (aa9Var.f != null || aa9Var.g != null) {
            zg0.p("Failed requirement.");
            return;
        }
        uq8 uq8Var = aa9Var.d;
        if (uq8Var != null && uq8Var.b()) {
            return;
        }
        int id = (int) ((((long) b) - 1) & Thread.currentThread().getId());
        aa9Var.b = 0;
        aa9Var.e = true;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = f;
            aa9 aa9Var2 = (aa9) atomicReferenceArray.get(id);
            aa9 aa9Var3 = a;
            if (aa9Var2 != aa9Var3) {
                int i2 = aa9Var2 != null ? aa9Var2.c : 0;
                if (i2 < 65536) {
                    aa9Var.f = aa9Var2;
                    aa9Var.c = i2 + 8192;
                    while (!atomicReferenceArray.compareAndSet(id, aa9Var2, aa9Var)) {
                        if (atomicReferenceArray.get(id) != aa9Var2) {
                        }
                    }
                    return;
                }
                if (d <= 0) {
                    return;
                }
                aa9Var.b = 0;
                aa9Var.e = true;
                int i3 = c;
                int id2 = (int) (Thread.currentThread().getId() & (((long) i3) - 1));
                int i4 = 0;
                while (true) {
                    AtomicReferenceArray atomicReferenceArray2 = g;
                    aa9 aa9Var4 = (aa9) atomicReferenceArray2.get(id2);
                    if (aa9Var4 != aa9Var3) {
                        int i5 = (aa9Var4 != null ? aa9Var4.c : 0) + 8192;
                        if (i5 <= e) {
                            aa9Var.f = aa9Var4;
                            aa9Var.c = i5;
                            while (!atomicReferenceArray2.compareAndSet(id2, aa9Var4, aa9Var)) {
                                if (atomicReferenceArray2.get(id2) != aa9Var4) {
                                }
                            }
                            return;
                        }
                        if (i4 >= i3) {
                            return;
                        }
                        i4++;
                        id2 = (id2 + 1) & (i3 - 1);
                    }
                }
            }
        }
    }

    public static final aa9 b() {
        AtomicReferenceArray atomicReferenceArray;
        aa9 aa9Var;
        aa9 aa9Var2;
        int id = (int) ((((long) b) - 1) & Thread.currentThread().getId());
        do {
            atomicReferenceArray = f;
            aa9Var = a;
            aa9Var2 = (aa9) atomicReferenceArray.getAndSet(id, aa9Var);
        } while (Intrinsics.b(aa9Var2, aa9Var));
        if (aa9Var2 != null) {
            atomicReferenceArray.set(id, aa9Var2.f);
            aa9Var2.f = null;
            aa9Var2.c = 0;
            return aa9Var2;
        }
        atomicReferenceArray.set(id, null);
        if (d <= 0) {
            return new aa9();
        }
        int i2 = c;
        int id2 = (int) (Thread.currentThread().getId() & (((long) i2) - 1));
        int i3 = 0;
        while (true) {
            AtomicReferenceArray atomicReferenceArray2 = g;
            aa9 aa9Var3 = (aa9) atomicReferenceArray2.getAndSet(id2, aa9Var);
            if (!Intrinsics.b(aa9Var3, aa9Var)) {
                if (aa9Var3 != null) {
                    atomicReferenceArray2.set(id2, aa9Var3.f);
                    aa9Var3.f = null;
                    aa9Var3.c = 0;
                    return aa9Var3;
                }
                atomicReferenceArray2.set(id2, null);
                if (i3 >= i2) {
                    return new aa9();
                }
                id2 = (id2 + 1) & (i2 - 1);
                i3++;
            }
        }
    }
}
