package defpackage;

import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class qv6 extends mv6 {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ReadableMap d;

    public /* synthetic */ qv6(int i2, ReadableMap readableMap, int i3) {
        this.b = i3;
        this.c = i2;
        this.d = readableMap;
    }

    @Override // defpackage.mv6
    public final void a(wv6 wv6Var) {
        int i2 = this.b;
        ReadableMap readableMap = this.d;
        int i3 = this.c;
        wv6Var.getClass();
        switch (i2) {
            case 0:
                wv6Var.d(i3, readableMap);
                break;
            default:
                wv6Var.v(i3, readableMap);
                break;
        }
    }
}
