package defpackage;

import android.os.SystemClock;
import android.util.Printer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class p46 implements Printer {
    public final Printer a;
    public boolean b;
    public final /* synthetic */ q46 c;

    public p46(q46 q46Var, Printer printer) {
        this.c = q46Var;
        this.a = printer;
    }

    @Override // android.util.Printer
    public final void println(String str) {
        str.getClass();
        if (this.b) {
            return;
        }
        this.b = true;
        try {
            Printer printer = this.a;
            if (printer != null) {
                printer.println(str);
            }
            if (this.c.m && this.c.q) {
                q46 q46Var = this.c;
                if (q46Var.o == this && !Intrinsics.b(q46Var.n, "unavailable")) {
                    this.c.m(SystemClock.uptimeMillis(), str);
                }
            }
        } finally {
            this.b = false;
        }
    }
}
