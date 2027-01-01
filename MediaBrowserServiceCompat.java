package androidx.media;

import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import defpackage.ai;
import defpackage.bb6;
import defpackage.cb6;
import defpackage.eb6;
import defpackage.fb6;
import defpackage.te6;
import defpackage.uy;
import defpackage.x72;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class MediaBrowserServiceCompat extends Service {
    public x72 a;
    public final ArrayList b;
    public final uy c;
    public final ai d;

    public MediaBrowserServiceCompat() {
        new bb6(this, "android.media.session.MediaController", -1, -1, null);
        this.b = new ArrayList();
        this.c = new uy(0);
        this.d = new ai(this);
    }

    public abstract te6 a();

    public abstract void b();

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return ((cb6) this.a.c).onBind(intent);
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            this.a = new fb6(this);
        } else if (i2 >= 26) {
            this.a = new eb6(this);
        } else {
            this.a = new x72(this);
        }
        this.a.g();
    }

    @Override // android.app.Service
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
