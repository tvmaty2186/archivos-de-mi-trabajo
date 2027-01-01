package defpackage;

import android.app.Application;
import com.crazymaple.im.client.Options;
import com.crazymaple.im.core.AndroidRSIMAppStateMonitor;
import com.crazymaple.im.core.MessageProvider;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class rf8 {
    public Application b;
    public uf8 c;
    public String d;
    public final AndroidRSIMAppStateMonitor a = new AndroidRSIMAppStateMonitor();
    public int e = 3;
    public final CopyOnWriteArraySet f = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet g = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final aa4 f4048h = new aa4(this, 24);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final pf8 f4049i = new pf8(this);

    public final void a(String str, String str2, oya oyaVar) {
        Application application = this.b;
        if (application == null || this.c == null) {
            oya.m(6013, "SDK is not initialized");
            return;
        }
        if (StringsKt.V(str)) {
            oya.m(6017, "userID must not be blank");
            return;
        }
        if (this.e == 1 && Intrinsics.b(this.d, str)) {
            return;
        }
        this.d = str;
        if (this.e != 2) {
            this.e = 2;
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                ((q36) it.next()).getClass();
            }
        }
        Options options = new Options();
        String strH = yz0.h("{\"token\":\"", d.u(d.u(str2, "\\", "\\\\", false), "\"", "\\\"", false), "\"}");
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        byte[] bytes = strH.getBytes(charset);
        bytes.getClass();
        options.setData(bytes);
        MessageProvider.Companion companion = MessageProvider.INSTANCE;
        companion.get().initialize(application, false);
        companion.get().connect(application, options, new nf8(oyaVar));
    }

    public final void b() {
        Application application = this.b;
        if (application != null) {
            MessageProvider.INSTANCE.get().disconnect(application);
        }
        this.d = null;
        this.e = 3;
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((q36) it.next()).getClass();
        }
    }
}
