package defpackage;

import android.content.Context;
import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class n92 implements pb6 {
    public Context a;

    public n92(Context context) {
        this.a = context;
    }

    @Override // defpackage.pb6
    public rb6 d(p52 p52Var) {
        Context context;
        int i2 = jya.a;
        if (i2 < 23 || (i2 < 31 && ((context = this.a) == null || i2 < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen")))) {
            return new mk3(17).d(p52Var);
        }
        int i3 = rk6.i(((b) p52Var.b).n);
        te6.k0("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(jya.E(i3)));
        return new pz(new d10(i3, 0), new d10(i3, 2)).d(p52Var);
    }
}
