package defpackage;

import com.newleaf.app.android.victor.view.floatview.WatchTaskFloatContainer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class olb implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ WatchTaskFloatContainer b;

    public /* synthetic */ olb(WatchTaskFloatContainer watchTaskFloatContainer, int i2) {
        this.a = i2;
        this.b = watchTaskFloatContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        WatchTaskFloatContainer watchTaskFloatContainer = this.b;
        switch (i2) {
            case 0:
                int i3 = WatchTaskFloatContainer.F;
                watchTaskFloatContainer.s();
                break;
            default:
                int i4 = WatchTaskFloatContainer.F;
                if (watchTaskFloatContainer.isAttachedToWindow()) {
                    watchTaskFloatContainer.s();
                }
                break;
        }
    }
}
