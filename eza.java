package defpackage;

import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class eza extends hn {
    public double e;
    public double f;
    public iv6 g;

    public eza(ReadableMap readableMap) {
        this.e = readableMap != null ? readableMap.getDouble("value") : Double.NaN;
        this.f = readableMap != null ? readableMap.getDouble("offset") : 0.0d;
    }

    @Override // defpackage.hn
    public String c() {
        return "ValueAnimatedNode[" + this.d + "]: value: " + this.e + " offset: " + this.f;
    }

    public Object e() {
        return null;
    }

    public final double f() {
        if (Double.isNaN(this.f + this.e)) {
            d();
        }
        return this.f + this.e;
    }
}
