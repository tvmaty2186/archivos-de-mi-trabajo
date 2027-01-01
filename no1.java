package defpackage;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class no1 {
    public final Uri a;
    public final boolean b;

    public no1(boolean z, Uri uri) {
        uri.getClass();
        this.a = uri;
        this.b = z;
    }

    public final Uri a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!no1.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        no1 no1Var = (no1) obj;
        return Intrinsics.b(this.a, no1Var.a) && this.b == no1Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }
}
