package defpackage;

import com.facebook.react.bridge.Callback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class sv6 extends mv6 {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sv6(int i2, Object obj, int i3) {
        this.b = i3;
        this.c = i2;
        this.d = obj;
    }

    @Override // defpackage.mv6
    public final void a(wv6 wv6Var) {
        int i2 = this.b;
        Object obj = this.d;
        int i3 = this.c;
        wv6Var.getClass();
        switch (i2) {
            case 0:
                wv6Var.j(i3, (Callback) obj);
                break;
            default:
                wv6Var.r(i3, (iv6) obj);
                break;
        }
    }
}
