package defpackage;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;
import com.facebook.yoga.YogaUnit;
import com.tiktok.util.TTConst;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class qe0 implements oe0 {
    public float a;
    public Object b;

    @Override // defpackage.oe0
    public hm5 a() {
        return (hm5) this.b;
    }

    @Override // defpackage.oe0
    public float b() {
        return ((hm5) this.b).b();
    }

    public void c(Dynamic dynamic) {
        if (dynamic.isNull()) {
            this.b = YogaUnit.UNDEFINED;
            this.a = Float.NaN;
            return;
        }
        if (dynamic.getType() != ReadableType.String) {
            if (dynamic.getType() == ReadableType.Number) {
                this.b = YogaUnit.POINT;
                this.a = jr0.U((float) dynamic.asDouble());
                return;
            } else {
                this.b = YogaUnit.UNDEFINED;
                this.a = Float.NaN;
                return;
            }
        }
        String strAsString = dynamic.asString();
        if (strAsString.equals(TTConst.TRACK_TYPE_AUTO)) {
            this.b = YogaUnit.AUTO;
            this.a = Float.NaN;
        } else if (strAsString.endsWith("%")) {
            this.b = YogaUnit.PERCENT;
            this.a = Float.parseFloat(strAsString.substring(0, strAsString.length() - 1));
        } else {
            xi3.o("ReactNative", "Unknown value: ".concat(strAsString));
            this.b = YogaUnit.UNDEFINED;
            this.a = Float.NaN;
        }
    }

    @Override // defpackage.oe0
    public boolean e(float f) {
        if (this.a == f) {
            return true;
        }
        this.a = f;
        return false;
    }

    @Override // defpackage.oe0
    public boolean f(float f) {
        return !((hm5) this.b).c();
    }

    @Override // defpackage.oe0
    public float g() {
        return ((hm5) this.b).a();
    }

    @Override // defpackage.oe0
    public boolean isEmpty() {
        return false;
    }
}
