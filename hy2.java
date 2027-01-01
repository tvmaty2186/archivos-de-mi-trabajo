package defpackage;

import com.liulishuo.okdownload.core.exception.FileBusyAfterRunException;
import com.liulishuo.okdownload.core.exception.InterruptException;
import com.liulishuo.okdownload.core.exception.PreAllocateException;
import com.liulishuo.okdownload.core.exception.ResumeFailedException;
import com.liulishuo.okdownload.core.exception.ServerCanceledException;
import java.io.IOException;
import java.net.SocketException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class hy2 {
    public String a;
    public final gq6 b;
    public volatile boolean c;
    public volatile boolean d;
    public volatile boolean e;
    public volatile boolean f;
    public volatile boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f2970h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile IOException f2971i;

    public hy2(gq6 gq6Var) {
        this.b = gq6Var;
    }

    public final void a(IOException iOException) {
        if (this.d) {
            return;
        }
        if (iOException instanceof ResumeFailedException) {
            this.c = true;
            this.f2971i = iOException;
            return;
        }
        if (iOException instanceof ServerCanceledException) {
            this.e = true;
            this.f2971i = iOException;
            return;
        }
        if (iOException == FileBusyAfterRunException.SIGNAL) {
            this.g = true;
            return;
        }
        if (iOException instanceof PreAllocateException) {
            this.f2970h = true;
            this.f2971i = iOException;
        } else if (iOException != InterruptException.SIGNAL) {
            this.f = true;
            this.f2971i = iOException;
            if (iOException instanceof SocketException) {
                return;
            }
            Objects.toString(iOException);
        }
    }

    public final gq6 b() {
        gq6 gq6Var = this.b;
        if (gq6Var != null) {
            return gq6Var;
        }
        gx8.c();
        return null;
    }

    public final boolean c() {
        return this.c || this.d || this.e || this.f || this.g || this.f2970h;
    }
}
