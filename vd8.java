package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class vd8 implements ql6 {
    public final Context a;
    public final ql6 b;
    public final ql6 c;
    public final Class d;

    public vd8(Context context, ql6 ql6Var, ql6 ql6Var2, Class cls) {
        this.a = context.getApplicationContext();
        this.b = ql6Var;
        this.c = ql6Var2;
        this.d = cls;
    }

    @Override // defpackage.ql6
    public final pl6 a(Object obj, int i2, int i3, ih7 ih7Var) {
        Uri uri = (Uri) obj;
        return new pl6(new tb7(uri), new ud8(this.a, this.b, this.c, uri, i2, i3, ih7Var, this.d));
    }

    @Override // defpackage.ql6
    public final boolean b(Object obj) {
        return Build.VERSION.SDK_INT >= 29 && in7.w0((Uri) obj);
    }
}
