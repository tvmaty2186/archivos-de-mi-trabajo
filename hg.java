package defpackage;

import android.content.Context;
import io.adjoe.sdk.internal.AdjoeActivity;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class hg implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ WeakReference b;
    public final /* synthetic */ Context c;

    public /* synthetic */ hg(WeakReference weakReference, Context context, int i2) {
        this.a = i2;
        this.b = weakReference;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Context context = this.c;
        WeakReference weakReference = this.b;
        switch (i2) {
            case 0:
                AdjoeActivity.a(weakReference, context);
                break;
            default:
                AdjoeActivity.c(weakReference, context);
                break;
        }
    }
}
