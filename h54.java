package defpackage;

import io.bidmachine.rendering.model.EventType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class h54 implements u6c {
    public long a;
    public long b;
    public final /* synthetic */ i54 c;

    public h54(i54 i54Var) {
        this.c = i54Var;
        i54Var.b.add(this);
    }

    @Override // defpackage.h49
    public final void p() {
        i54 i54Var = this.c;
        i54Var.a.b(EventType.OnScheduled, null, null);
        i54Var.b.remove(this);
    }
}
