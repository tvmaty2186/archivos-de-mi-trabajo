package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class vc0 implements e30 {
    public c30 b;
    public c30 c;
    public c30 d;
    public c30 e;
    public ByteBuffer f;
    public ByteBuffer g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4374h;

    public vc0() {
        ByteBuffer byteBuffer = e30.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        c30 c30Var = c30.e;
        this.d = c30Var;
        this.e = c30Var;
        this.b = c30Var;
        this.c = c30Var;
    }

    @Override // defpackage.e30
    public final c30 a(c30 c30Var) {
        this.d = c30Var;
        this.e = b(c30Var);
        return isActive() ? this.e : c30.e;
    }

    public abstract c30 b(c30 c30Var);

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

    @Override // defpackage.e30
    public final void flush() {
        this.g = e30.a;
        this.f4374h = false;
        this.b = this.d;
        this.c = this.e;
        c();
    }

    @Override // defpackage.e30
    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.g;
        this.g = e30.a;
        return byteBuffer;
    }

    @Override // defpackage.e30
    public boolean isActive() {
        return this.e != c30.e;
    }

    @Override // defpackage.e30
    public boolean isEnded() {
        return this.f4374h && this.g == e30.a;
    }

    @Override // defpackage.e30
    public final void queueEndOfStream() {
        this.f4374h = true;
        d();
    }

    @Override // defpackage.e30
    public final void reset() {
        flush();
        this.f = e30.a;
        c30 c30Var = c30.e;
        this.d = c30Var;
        this.e = c30Var;
        this.b = c30Var;
        this.c = c30Var;
        e();
    }

    public void c() {
    }

    public void d() {
    }

    public void e() {
    }
}
