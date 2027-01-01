package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zi5 {
    public final ve9 a;
    public final String b;
    public final long c;
    public final int d;
    public final long e;
    public final List f;

    public zi5(ve9 ve9Var) {
        EmptyList emptyList = EmptyList.INSTANCE;
        emptyList.getClass();
        this.a = ve9Var;
        this.b = "prod";
        this.c = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        this.d = 20;
        this.e = PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        this.f = emptyList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zi5)) {
            return false;
        }
        zi5 zi5Var = (zi5) obj;
        return Intrinsics.b(this.a, zi5Var.a) && Intrinsics.b(this.b, zi5Var.b) && this.c == zi5Var.c && this.d == zi5Var.d && this.e == zi5Var.e && Intrinsics.b(this.f, zi5Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + y02.c(ij6.d(this.d, y02.c(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JsErrorReportConfig(channel=");
        sb.append(this.a);
        sb.append(", env=");
        sb.append(this.b);
        sb.append(", flushTimeMs=");
        yz0.r(sb, this.c, ", maxEventCount=", this.d);
        ij6.y(sb, this.e, ", maxBufferedBytes=", ", filters=");
        return dv9.m(sb, this.f, ")");
    }
}
