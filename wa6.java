package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Messenger;
import android.os.Process;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class wa6 {
    public final Context a;
    public final MediaBrowser b;
    public final Bundle c;
    public final nr1 d = new nr1(this);
    public final uy e = new uy(0);
    public j72 f;
    public Messenger g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MediaSessionCompat$Token f4475h;

    public wa6(Context context, ComponentName componentName, p52 p52Var) {
        this.a = context;
        Bundle bundle = new Bundle();
        this.c = bundle;
        bundle.putInt("extra_client_version", 1);
        bundle.putInt("extra_calling_pid", Process.myPid());
        p52Var.a = this;
        this.b = new MediaBrowser(context, componentName, (ta6) p52Var.c, bundle);
    }
}
