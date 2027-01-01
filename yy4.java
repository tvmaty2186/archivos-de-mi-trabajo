package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class yy4 extends wb3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e53 f4669h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ap8 f4670i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yy4(int i2, int i3, e53 e53Var, ap8 ap8Var) {
        super(i2, i3);
        e53Var.getClass();
        ap8Var.getClass();
        this.f4669h = e53Var;
        this.f4670i = ap8Var;
    }

    @Override // defpackage.wb3
    public final WritableMap h() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putMap(TJAdUnitConstants.String.INSETS, e94.s(this.f4669h));
        ap8 ap8Var = this.f4670i;
        ap8Var.getClass();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putDouble("x", jr0.S(ap8Var.a));
        writableMapCreateMap2.putDouble("y", jr0.S(ap8Var.b));
        writableMapCreateMap2.putDouble(TJAdUnitConstants.String.WIDTH, jr0.S(ap8Var.c));
        writableMapCreateMap2.putDouble(TJAdUnitConstants.String.HEIGHT, jr0.S(ap8Var.d));
        writableMapCreateMap.putMap("frame", writableMapCreateMap2);
        return writableMapCreateMap;
    }

    @Override // defpackage.wb3
    public final String i() {
        return "topInsetsChange";
    }
}
