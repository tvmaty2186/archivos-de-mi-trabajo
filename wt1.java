package defpackage;

import android.os.Bundle;
import com.google.firebase.crashlytics.internal.common.a;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class wt1 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ a b;

    public wt1(a aVar, long j) {
        this.b = aVar;
        this.a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle bundle = new Bundle();
        bundle.putInt("fatal", 1);
        bundle.putLong("timestamp", this.a);
        this.b.k.e(bundle);
        return null;
    }
}
