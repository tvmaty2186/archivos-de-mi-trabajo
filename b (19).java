package razerdp.util.animation;

import defpackage.ij6;
import defpackage.v59;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class b extends a {
    public static final v59 r;
    public float l;
    public float m;
    public float n;
    public float o;
    public boolean p;
    public boolean q;

    static {
        new v59(0, 1);
        new v59(0, 2);
        new v59(0, 3);
        new v59(0, 4);
        r = new v59(0, 0);
    }

    public b() {
        super(false, false);
        this.l = 0.0f;
        this.m = 0.0f;
        this.n = 1.0f;
        this.o = 1.0f;
        b();
    }

    @Override // razerdp.util.animation.a
    public void b() {
        this.l = 0.0f;
        this.m = 0.0f;
        this.n = 1.0f;
        this.o = 1.0f;
        this.p = false;
        this.q = false;
        this.d = 0.5f;
        this.e = 0.5f;
        this.f = 0.5f;
        this.g = 0.5f;
    }

    public final void c(Direction... directionArr) {
        if (!this.p) {
            this.m = 1.0f;
            this.l = 1.0f;
        }
        int i2 = 0;
        for (Direction direction : directionArr) {
            i2 |= direction.flag;
        }
        if (Direction.isDirectionFlag(Direction.LEFT, i2)) {
            this.d = 0.0f;
            this.l = this.p ? this.l : 0.0f;
        }
        if (Direction.isDirectionFlag(Direction.RIGHT, i2)) {
            this.d = 1.0f;
            this.l = this.p ? this.l : 0.0f;
        }
        if (Direction.isDirectionFlag(Direction.CENTER_HORIZONTAL, i2)) {
            this.d = 0.5f;
            this.l = this.p ? this.l : 0.0f;
        }
        if (Direction.isDirectionFlag(Direction.TOP, i2)) {
            this.e = 0.0f;
            this.m = this.p ? this.m : 0.0f;
        }
        if (Direction.isDirectionFlag(Direction.BOTTOM, i2)) {
            this.e = 1.0f;
            this.m = this.p ? this.m : 0.0f;
        }
        if (Direction.isDirectionFlag(Direction.CENTER_VERTICAL, i2)) {
            this.e = 0.5f;
            this.m = this.p ? this.m : 0.0f;
        }
    }

    public final void d(Direction... directionArr) {
        if (!this.q) {
            this.o = 1.0f;
            this.n = 1.0f;
        }
        int i2 = 0;
        for (Direction direction : directionArr) {
            i2 |= direction.flag;
        }
        if (Direction.isDirectionFlag(Direction.LEFT, i2)) {
            this.f = 0.0f;
        }
        if (Direction.isDirectionFlag(Direction.RIGHT, i2)) {
            this.f = 1.0f;
        }
        if (Direction.isDirectionFlag(Direction.CENTER_HORIZONTAL, i2)) {
            this.f = 0.5f;
        }
        if (Direction.isDirectionFlag(Direction.TOP, i2)) {
            this.g = 0.0f;
        }
        if (Direction.isDirectionFlag(Direction.BOTTOM, i2)) {
            this.g = 1.0f;
        }
        if (Direction.isDirectionFlag(Direction.CENTER_VERTICAL, i2)) {
            this.g = 0.5f;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScaleConfig{scaleFromX=");
        sb.append(this.l);
        sb.append(", scaleFromY=");
        sb.append(this.m);
        sb.append(", scaleToX=");
        sb.append(this.n);
        sb.append(", scaleToY=");
        return ij6.p(sb, this.o, '}');
    }
}
