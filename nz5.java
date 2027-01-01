package defpackage;

import android.content.DialogInterface;
import android.net.Uri;
import com.applovin.impl.t3;
import com.applovin.impl.v0;
import com.facebook.login.i0;
import com.tapjoy.TJSplitWebView;
import com.vungle.ads.internal.presenter.w;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nz5 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nz5(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        int i3 = this.a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                i0 i0Var = (i0) obj;
                if (!st1.a.contains(oz5.class)) {
                    try {
                        i0Var.getClass();
                        i0Var.d();
                    } catch (Throwable th) {
                        st1.a(oz5.class, th);
                        return;
                    }
                    break;
                }
                break;
            case 1:
                ((TJSplitWebView) obj).b(dialogInterface, i2);
                break;
            case 2:
                ((t3) obj).a(dialogInterface, i2);
                break;
            case 3:
                v0.b((Uri) obj, dialogInterface, i2);
                break;
            default:
                w.a((w) obj, dialogInterface, i2);
                break;
        }
    }
}
