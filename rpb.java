package defpackage;

import android.webkit.WebResourceError;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rpb extends qpb {
    public WebResourceError a;
    public WebResourceErrorBoundaryInterface b;

    @Override // defpackage.qpb
    public final CharSequence a() {
        pqb.a.getClass();
        if (this.a == null) {
            zqb zqbVar = sqb.a;
            this.a = (WebResourceError) zqbVar.a.convertWebResourceError(Proxy.getInvocationHandler(this.b));
        }
        return this.a.getDescription();
    }

    @Override // defpackage.qpb
    public final int b() {
        pqb.b.getClass();
        if (this.a == null) {
            zqb zqbVar = sqb.a;
            this.a = (WebResourceError) zqbVar.a.convertWebResourceError(Proxy.getInvocationHandler(this.b));
        }
        return this.a.getErrorCode();
    }
}
