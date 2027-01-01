package defpackage;

import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.b;
import com.bumptech.glide.load.engine.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class mq9 implements k12, j12 {
    public final v32 a;
    public final b b;
    public volatile int c;
    public volatile a12 d;
    public volatile Object e;
    public volatile pl6 f;
    public volatile b12 g;

    public mq9(v32 v32Var, b bVar) {
        this.a = v32Var;
        this.b = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0011  */
    @Override // defpackage.k12
    public final boolean a() {
        boolean z;
        if (this.e == null) {
            if (this.d != null) {
            }
            this.d = null;
            this.f = null;
            z = false;
            while (!z) {
                ArrayList arrayListB = this.a.b();
                int i2 = this.c;
                this.c = i2 + 1;
                this.f = (pl6) arrayListB.get(i2);
                if (this.f == null) {
                }
            }
            return z;
        }
        Object obj = this.e;
        this.e = null;
        try {
            if (b(obj)) {
                if (this.d != null || !this.d.a()) {
                    this.d = null;
                    this.f = null;
                    z = false;
                    while (!z && this.c < this.a.b().size()) {
                        ArrayList arrayListB2 = this.a.b();
                        int i3 = this.c;
                        this.c = i3 + 1;
                        this.f = (pl6) arrayListB2.get(i3);
                        if (this.f == null && (this.a.p.a(this.f.c.d()) || this.a.c(this.f.c.a()) != null)) {
                            this.f.c.c(this.a.o, new e(this, this.f));
                            z = true;
                        }
                    }
                    return z;
                }
            }
        } catch (IOException unused) {
        }
        return true;
    }

    public final boolean b(Object obj) throws Throwable {
        Throwable th;
        int i2 = sy5.a;
        SystemClock.elapsedRealtimeNanos();
        boolean z = false;
        try {
            u12 u12VarG = this.a.c.a().g(obj);
            Object objD = u12VarG.d();
            u83 u83VarD = this.a.d(objD);
            mna mnaVar = new mna(u83VarD, 17, objD, this.a.f4343i);
            ll5 ll5Var = this.f.a;
            v32 v32Var = this.a;
            b12 b12Var = new b12(ll5Var, v32Var.n);
            jv2 jv2VarA = v32Var.f4342h.a();
            jv2VarA.c(b12Var, mnaVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                b12Var.toString();
                obj.toString();
                u83VarD.toString();
                SystemClock.elapsedRealtimeNanos();
            }
            if (jv2VarA.a(b12Var) != null) {
                this.g = b12Var;
                this.d = new a12(Collections.singletonList(this.f.a), this.a, this);
                this.f.c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Objects.toString(this.g);
                obj.toString();
            }
            try {
                this.b.d(this.f.a, u12VarG.d(), this.f.c, this.f.c.d(), this.f.a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z = true;
                if (z) {
                    throw th;
                }
                this.f.c.b();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // defpackage.k12
    public final void cancel() {
        pl6 pl6Var = this.f;
        if (pl6Var != null) {
            pl6Var.c.cancel();
        }
    }

    @Override // defpackage.j12
    public final void d(ll5 ll5Var, Object obj, i12 i12Var, DataSource dataSource, ll5 ll5Var2) {
        this.b.d(ll5Var, obj, i12Var, this.f.c.d(), ll5Var);
    }

    @Override // defpackage.j12
    public final void e(ll5 ll5Var, Exception exc, i12 i12Var, DataSource dataSource) {
        this.b.e(ll5Var, exc, i12Var, this.f.c.d());
    }
}
