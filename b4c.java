package defpackage;

import io.bidmachine.rendering.model.EventType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b4c extends i54 {
    @Override // defpackage.i54, defpackage.j7c
    public final void a(Integer num) {
        this.a.b(EventType.OnUnMute, num, cd1.j(num));
    }

    @Override // defpackage.i54, defpackage.j7c
    public final void d(Integer num) {
        this.a.b(EventType.OnMute, num, cd1.j(num));
    }

    @Override // defpackage.i54
    public final String o() {
        return this.a.a;
    }
}
