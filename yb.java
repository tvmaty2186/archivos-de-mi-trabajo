package defpackage;

import android.window.OnBackInvokedCallback;
import com.mbridge.msdk.config.activity.backdispatcher.b;
import com.tapjoy.TJActivity;
import com.vungle.ads.internal.ui.l;
import io.bidmachine.rendering.internal.AdActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class yb implements OnBackInvokedCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yb(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    public final void onBackInvoked() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                int i3 = AdActivity.a;
                ((AdActivity) obj).a();
                break;
            case 1:
                ((du) obj).E();
                break;
            case 2:
                ((o86) obj).b();
                break;
            case 3:
                ((Function0) obj).invoke();
                break;
            case 4:
                ((TJActivity) obj).a();
                break;
            case 5:
                ((Runnable) obj).run();
                break;
            case 6:
                ((b) obj).a();
                break;
            default:
                l.b((l) obj);
                break;
        }
    }
}
