package defpackage;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class f24 extends yk7 {
    public final /* synthetic */ int q;
    public final /* synthetic */ Rect r;

    public /* synthetic */ f24(int i2, Rect rect) {
        this.q = i2;
        this.r = rect;
    }

    @Override // defpackage.yk7
    public final Rect K() {
        int i2 = this.q;
        Rect rect = this.r;
        switch (i2) {
            case 0:
                return rect;
            default:
                if (rect.isEmpty()) {
                    return null;
                }
                return rect;
        }
    }
}
