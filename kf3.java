package defpackage;

import io.bidmachine.nativead.view.MediaView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class kf3 implements kv5, kq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ kf3(int i2, boolean z) {
        this.a = i2;
        this.b = z;
    }

    @Override // defpackage.kq5
    public Object get() {
        int i2 = MediaView.C;
        return "MediaView videoPlayerActivityClosed, position: " + this.a + ", finished: " + this.b;
    }

    @Override // defpackage.kv5
    public void invoke(Object obj) {
        ((pu7) obj).m(this.a, this.b);
    }
}
