package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class wc0 implements f30 {
    public b30 b;
    public b30 c;
    public b30 d;
    public b30 e;
    public ByteBuffer f;
    public ByteBuffer g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4482h;

    public wc0() {
        ByteBuffer byteBuffer = f30.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        b30 b30Var = b30.e;
        this.d = b30Var;
        this.e = b30Var;
        this.b = b30Var;
        this.c = b30Var;
    }

    @Override // defpackage.f30
    public final b30 a(b30 b30Var) {
        this.d = b30Var;
        this.e = b(b30Var);
        return isActive() ? this.e : b30.e;
    }

    public abstract b30 b(b30 b30Var);

    public final ByteBuffer f(int i2) {
        if (this.f.capacity() < i2) {
            this.f = ByteBuffer.allocateDirect(i2).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        ByteBuffer byteBuffer = this.f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override // defpackage.f30
    public final void flush() {
        this.g = f30.a;
        this.f4482h = false;
        this.b = this.d;
        this.c = this.e;
        c();
    }

    @Override // defpackage.f30
    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.g;
        this.g = f30.a;
        return byteBuffer;
    }

    @Override // defpackage.f30
    public boolean isActive() {
        return this.e != b30.e;
    }

    @Override // defpackage.f30
    public boolean isEnded() {
        return this.f4482h && this.g == f30.a;
    }

    @Override // defpackage.f30
    public final void queueEndOfStream() {
        this.f4482h = true;
        d();
    }

    @Override // defpackage.f30
    public final void reset() {
        flush();
        this.f = f30.a;
        b30 b30Var = b30.e;
        this.d = b30Var;
        this.e = b30Var;
        this.b = b30Var;
        this.c = b30Var;
        e();
    }

    public void c() {
    }

    public void d() {
    }

    public void e() {
    }
}
