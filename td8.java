package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class td8 implements rl6 {
    public final Context a;
    public final Class b;

    public td8(Context context, Class cls) {
        this.a = context;
        this.b = cls;
    }

    @Override // defpackage.rl6
    public final ql6 a(ve9 ve9Var) {
        Class cls = this.b;
        return new vd8(this.a, ve9Var.r(File.class, cls), ve9Var.r(Uri.class, cls), cls);
    }
}
