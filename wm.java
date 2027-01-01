package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class wm extends ve {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wm(List list, int i2) {
        super(list, 1);
        this.c = i2;
    }

    @Override // defpackage.fn
    public final re0 c() {
        switch (this.c) {
            case 0:
                return new rd1((List) this.b, 0);
            case 1:
                return new bb4((List) this.b, 0);
            case 2:
                return new rd1((List) this.b, 1);
            case 3:
                return new bb4((List) this.b, 1);
            case 4:
                return new bb4((List) this.b, 2);
            case 5:
                return new kh9((List) this.b);
            default:
                return new rd1((List) this.b, 2);
        }
    }
}
