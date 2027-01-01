package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class g31 extends l42 implements k1a {
    public k1a e;
    public long f;
    public final /* synthetic */ int g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f2824h;

    public g31(cn0 cn0Var) {
        super(1);
        this.f2824h = cn0Var;
    }

    @Override // defpackage.l42
    public final void g() {
        this.b = 0;
        this.c = 0L;
        this.d = false;
        this.e = null;
    }

    @Override // defpackage.k1a
    public final List getCues(long j) {
        k1a k1aVar = this.e;
        k1aVar.getClass();
        return k1aVar.getCues(j - this.f);
    }

    @Override // defpackage.k1a
    public final long getEventTime(int i2) {
        k1a k1aVar = this.e;
        k1aVar.getClass();
        return k1aVar.getEventTime(i2) + this.f;
    }

    @Override // defpackage.k1a
    public final int getEventTimeCount() {
        k1a k1aVar = this.e;
        k1aVar.getClass();
        return k1aVar.getEventTimeCount();
    }

    @Override // defpackage.k1a
    public final int getNextEventTimeIndex(long j) {
        k1a k1aVar = this.e;
        k1aVar.getClass();
        return k1aVar.getNextEventTimeIndex(j - this.f);
    }

    @Override // defpackage.l42
    public final void h() {
        switch (this.g) {
            case 0:
                i31 i31Var = (i31) ((zc) this.f2824h).b;
                g();
                i31Var.b.add(this);
                break;
            default:
                ((cn0) this.f2824h).h(this);
                break;
        }
    }

    public /* synthetic */ g31() {
        super(1);
    }
}
