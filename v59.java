package defpackage;

import razerdp.util.animation.Direction;
import razerdp.util.animation.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class v59 extends b {
    public final /* synthetic */ int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v59(int i2, int i3) {
        super(true, true);
        this.s = i3;
        this.l = 0.0f;
        this.m = 0.0f;
        this.n = 1.0f;
        this.o = 1.0f;
        b();
    }

    @Override // razerdp.util.animation.b, razerdp.util.animation.a
    public final void b() {
        switch (this.s) {
            case 0:
                super.b();
                Direction direction = Direction.CENTER;
                c(direction);
                d(direction);
                break;
            case 1:
                super.b();
                c(Direction.LEFT);
                d(Direction.RIGHT);
                break;
            case 2:
                super.b();
                c(Direction.RIGHT);
                d(Direction.LEFT);
                break;
            case 3:
                super.b();
                c(Direction.TOP);
                d(Direction.BOTTOM);
                break;
            default:
                super.b();
                c(Direction.BOTTOM);
                d(Direction.TOP);
                break;
        }
    }
}
