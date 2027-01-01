package defpackage;

import android.net.Uri;
import coil.fetch.a;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class tm4 implements qk3 {
    public final Lazy a;
    public final Lazy b;
    public final boolean c;

    public tm4(Lazy lazy, Lazy lazy2, boolean z) {
        this.a = lazy;
        this.b = lazy2;
        this.c = z;
    }

    @Override // defpackage.qk3
    public final rk3 a(Object obj, kh7 kh7Var) {
        Uri uri = (Uri) obj;
        if (!Intrinsics.b(uri.getScheme(), HttpHost.DEFAULT_SCHEME_NAME) && !Intrinsics.b(uri.getScheme(), "https")) {
            return null;
        }
        return new a(uri.toString(), kh7Var, this.a, this.b, this.c);
    }
}
