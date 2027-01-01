package defpackage;

import java.util.Arrays;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a3 {
    public b3[] a;
    public int b;
    public int c;
    public f1a d;

    public final b3 b() {
        b3 b3VarC;
        f1a f1aVar;
        synchronized (this) {
            try {
                b3[] b3VarArrF = this.a;
                if (b3VarArrF == null) {
                    b3VarArrF = f();
                    this.a = b3VarArrF;
                } else if (this.b >= b3VarArrF.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(b3VarArrF, b3VarArrF.length * 2);
                    this.a = (b3[]) objArrCopyOf;
                    b3VarArrF = (b3[]) objArrCopyOf;
                }
                int i2 = this.c;
                do {
                    b3VarC = b3VarArrF[i2];
                    if (b3VarC == null) {
                        b3VarC = c();
                        b3VarArrF[i2] = b3VarC;
                    }
                    i2++;
                    if (i2 >= b3VarArrF.length) {
                        i2 = 0;
                    }
                } while (!b3VarC.a(this));
                this.c = i2;
                this.b++;
                f1aVar = this.d;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (f1aVar != null) {
            f1aVar.v(1);
        }
        return b3VarC;
    }

    public abstract b3 c();

    public abstract b3[] f();

    public final void g(b3 b3Var) {
        f1a f1aVar;
        int i2;
        Continuation[] continuationArrB;
        synchronized (this) {
            try {
                int i3 = this.b - 1;
                this.b = i3;
                f1aVar = this.d;
                if (i3 == 0) {
                    this.c = 0;
                }
                b3Var.getClass();
                continuationArrB = b3Var.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation continuation : continuationArrB) {
            if (continuation != null) {
                px8 px8Var = Result.Companion;
                continuation.resumeWith(Result.m806constructorimpl(Unit.a));
            }
        }
        if (f1aVar != null) {
            f1aVar.v(-1);
        }
    }

    public final f1a h() {
        f1a f1aVar;
        synchronized (this) {
            f1aVar = this.d;
            if (f1aVar == null) {
                f1aVar = new f1a(this.b);
                this.d = f1aVar;
            }
        }
        return f1aVar;
    }
}
