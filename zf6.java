package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zf6 implements rl6 {
    public final /* synthetic */ int a;
    public final Context b;

    public /* synthetic */ zf6(Context context, int i2) {
        this.a = i2;
        this.b = context;
    }

    @Override // defpackage.rl6
    public final ql6 a(ve9 ve9Var) {
        int i2 = this.a;
        Context context = this.b;
        switch (i2) {
            case 0:
                return new bg6(context, 0);
            case 1:
                return new bg6(context, 1);
            default:
                return new bg6(context, 2);
        }
    }
}
