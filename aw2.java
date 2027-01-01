package defpackage;

import coil.disk.a;
import java.io.Closeable;
import kotlin.Unit;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class aw2 implements Closeable {
    public final zv2 a;
    public boolean b;
    public final /* synthetic */ a c;

    public aw2(a aVar, zv2 zv2Var) {
        this.c = aVar;
        this.a = zv2Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.b) {
            return;
        }
        this.b = true;
        a aVar = this.c;
        synchronized (aVar) {
            try {
                zv2 zv2Var = this.a;
                int i2 = zv2Var.f4774h - 1;
                zv2Var.f4774h = i2;
                if (i2 == 0 && zv2Var.f) {
                    Regex regex = a.q;
                    aVar.r(zv2Var);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
