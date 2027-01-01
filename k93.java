package defpackage;

import com.bumptech.glide.request.a;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class k93 {
    public final a a;
    public final Executor b;

    public k93(a aVar, Executor executor) {
        this.a = aVar;
        this.b = executor;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof k93) && this.a == ((k93) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
