package defpackage;

import com.applovin.sdk.AppLovinMediationProvider;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class mn2 extends eza {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final wv6 f3655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3656i;
    public final double j;
    public final double k;
    public double l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mn2(ReadableMap readableMap, wv6 wv6Var) {
        super(null);
        readableMap.getClass();
        this.f3655h = wv6Var;
        this.f3656i = readableMap.getInt("input");
        this.j = readableMap.getDouble("min");
        this.k = readableMap.getDouble(AppLovinMediationProvider.MAX);
        this.e = this.l;
    }

    @Override // defpackage.eza, defpackage.hn
    public final String c() {
        int i2 = this.d;
        double d = this.l;
        String strC = super.c();
        StringBuilder sbM = jl5.m(i2, this.f3656i, "DiffClampAnimatedNode[", "]: InputNodeTag: ", " min: ");
        sbM.append(this.j);
        sbM.append(" max: ");
        sbM.append(this.k);
        sbM.append(" lastValue: ");
        sbM.append(d);
        sbM.append(" super: ");
        sbM.append(strC);
        return sbM.toString();
    }

    @Override // defpackage.hn
    public final void d() {
        hn hnVarI = this.f3655h.i(this.f3656i);
        if (hnVarI == null || !(hnVarI instanceof eza)) {
            throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.DiffClamp node");
        }
        double dF = ((eza) hnVarI).f();
        double d = dF - this.l;
        this.l = dF;
        this.e = Math.min(Math.max(this.e + d, this.j), this.k);
    }
}
