package defpackage;

import android.os.Bundle;
import android.os.Messenger;
import android.support.v4.os.ResultReceiver;
import androidx.media.MediaBrowserServiceCompat;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class jb6 implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ si5 b;
    public final /* synthetic */ ResultReceiver c;
    public final /* synthetic */ fo4 d;

    public jb6(fo4 fo4Var, si5 si5Var, String str, ResultReceiver resultReceiver) {
        this.d = fo4Var;
        this.b = si5Var;
        this.c = resultReceiver;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        ResultReceiver resultReceiver = this.c;
        fo4 fo4Var = this.d;
        si5 si5Var = this.b;
        switch (i2) {
            case 0:
                if (((bb6) ((MediaBrowserServiceCompat) fo4Var.a).c.get(((Messenger) si5Var.b).getBinder())) != null) {
                    if ((2 & 2) == 0) {
                        Bundle bundle = new Bundle();
                        bundle.putParcelable("media_item", null);
                        resultReceiver.send(0, bundle);
                    } else {
                        resultReceiver.send(-1, null);
                    }
                    break;
                }
                break;
            default:
                if (((bb6) ((MediaBrowserServiceCompat) fo4Var.a).c.get(((Messenger) si5Var.b).getBinder())) != null) {
                    resultReceiver.send(-1, null);
                    break;
                }
                break;
        }
    }

    public jb6(fo4 fo4Var, si5 si5Var, String str, Bundle bundle, ResultReceiver resultReceiver) {
        this.d = fo4Var;
        this.b = si5Var;
        this.c = resultReceiver;
    }
}
