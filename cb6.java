package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Messenger;
import android.service.media.MediaBrowserService;
import androidx.media.MediaBrowserServiceCompat;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class cb6 extends MediaBrowserService {
    public final /* synthetic */ x72 a;

    public cb6(x72 x72Var, Context context) {
        this.a = x72Var;
        attachBaseContext(context);
    }

    @Override // android.service.media.MediaBrowserService
    public final MediaBrowserService.BrowserRoot onGetRoot(String str, int i2, Bundle bundle) {
        te6.f0(bundle);
        x72 x72Var = this.a;
        MediaBrowserServiceCompat mediaBrowserServiceCompat = (MediaBrowserServiceCompat) x72Var.e;
        Bundle bundle2 = bundle == null ? null : new Bundle(bundle);
        int i3 = -1;
        if (bundle2 != null && bundle2.getInt("extra_client_version", 0) != 0) {
            bundle2.remove("extra_client_version");
            x72Var.d = new Messenger(mediaBrowserServiceCompat.d);
            Bundle bundle3 = new Bundle();
            bundle3.putInt("extra_service_version", 2);
            bundle3.putBinder("extra_messenger", ((Messenger) x72Var.d).getBinder());
            ((ArrayList) x72Var.b).add(bundle3);
            i3 = bundle2.getInt("extra_calling_pid", -1);
            bundle2.remove("extra_calling_pid");
        }
        bb6 bb6Var = new bb6(mediaBrowserServiceCompat, str, i3, i2, null);
        if (mediaBrowserServiceCompat.a() == null) {
            return null;
        }
        if (((Messenger) x72Var.d) == null) {
            throw null;
        }
        mediaBrowserServiceCompat.b.add(bb6Var);
        throw null;
    }

    @Override // android.service.media.MediaBrowserService
    public final void onLoadChildren(String str, MediaBrowserService.Result result) {
        ((MediaBrowserServiceCompat) this.a.e).b();
    }

    @Override // android.service.media.MediaBrowserService
    public final void onLoadItem(String str, MediaBrowserService.Result result) {
        ((MediaBrowserService.Result) new gb6(result).a).sendResult(null);
    }
}
