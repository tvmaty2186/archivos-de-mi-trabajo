package defpackage;

import io.bidmachine.rendering.model.FontStyleType;
import io.bidmachine.rendering.model.HorizontalGravity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class jx {
    public static final HorizontalGravity q = HorizontalGravity.Center;
    public final ib0 a;
    public final Boolean b;
    public final Boolean c;
    public final Float d;
    public final Float e;
    public final FontStyleType f;
    public final Boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Float f3440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f3441i;
    public final Integer j;
    public final Integer k;
    public final rr6 l;
    public final Float m;
    public final Integer n;
    public final Float o;
    public final HorizontalGravity p;

    public /* synthetic */ jx(int i2, Integer num) {
        this(null, (i2 & 2) != 0 ? null : Boolean.FALSE, (i2 & 4) != 0 ? null : Boolean.TRUE, null, null, null, null, (i2 & 128) != 0 ? null : Float.valueOf(2.0f), (i2 & 256) != 0 ? null : num, null, null, null, null, null, null, q);
    }

    public jx(ib0 ib0Var, Boolean bool, Boolean bool2, Float f, Float f2, FontStyleType fontStyleType, Boolean bool3, Float f3, Integer num, Integer num2, Integer num3, rr6 rr6Var, Float f4, Integer num4, Float f5, HorizontalGravity horizontalGravity) {
        horizontalGravity.getClass();
        this.a = ib0Var;
        this.b = bool;
        this.c = bool2;
        this.d = f;
        this.e = f2;
        this.f = fontStyleType;
        this.g = bool3;
        this.f3440h = f3;
        this.f3441i = num;
        this.j = num2;
        this.k = num3;
        this.l = rr6Var;
        this.m = f4;
        this.n = num4;
        this.o = f5;
        this.p = horizontalGravity;
    }
}
