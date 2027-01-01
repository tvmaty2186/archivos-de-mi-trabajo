package defpackage;

import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class im6 extends eza {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final wv6 f3033h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3034i;
    public final double j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im6(ReadableMap readableMap, wv6 wv6Var) {
        super(null);
        readableMap.getClass();
        this.f3033h = wv6Var;
        this.f3034i = readableMap.getInt("input");
        this.j = readableMap.getDouble("modulus");
    }

    @Override // defpackage.eza, defpackage.hn
    public final String c() {
        int i2 = this.d;
        String strC = super.c();
        StringBuilder sbM = jl5.m(i2, this.f3034i, "NativeAnimatedNodesManager[", "] inputNode: ", " modulus: ");
        sbM.append(this.j);
        sbM.append(" super: ");
        sbM.append(strC);
        return sbM.toString();
    }

    @Override // defpackage.hn
    public final void d() {
        hn hnVarI = this.f3033h.i(this.f3034i);
        if (!(hnVarI instanceof eza)) {
            throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.modulus node");
        }
        double dF = ((eza) hnVarI).f();
        double d = this.j;
        this.e = ((dF % d) + d) % d;
    }
}
