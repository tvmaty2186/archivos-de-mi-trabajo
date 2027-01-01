package defpackage;

import android.os.Build;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.media.MediaBrowserServiceCompat;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bb6 implements IBinder.DeathRecipient {
    public final String a;
    public final int b;
    public final int c;
    public final si5 d;
    public final HashMap e = new HashMap();
    public final /* synthetic */ MediaBrowserServiceCompat f;

    public bb6(MediaBrowserServiceCompat mediaBrowserServiceCompat, String str, int i2, int i3, si5 si5Var) {
        this.f = mediaBrowserServiceCompat;
        this.a = str;
        this.b = i2;
        this.c = i3;
        if (str == null) {
            j2b.o("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            zg0.p("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            ue6.a(i2, i3, str);
        }
        this.d = si5Var;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.f.d.post(new gi5(this, 5));
    }
}
