package defpackage;

import android.view.ContentInfo;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rp1 {
    public final qp1 a;

    public rp1(qp1 qp1Var) {
        this.a = qp1Var;
    }

    public final ContentInfo a() {
        ContentInfo contentInfoB = this.a.b();
        Objects.requireNonNull(contentInfoB);
        return contentInfoB;
    }

    public final String toString() {
        return this.a.toString();
    }
}
