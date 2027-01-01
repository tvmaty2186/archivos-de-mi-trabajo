package defpackage;

import com.crazymaple.im.exception.SubscriptionGetStateError;
import com.crazymaple.im.exception.SubscriptionTokenError;
import com.crazymaple.im.exception.UnauthorizedException;
import com.crazymaple.im.subscription.Subscription;
import com.crazymaple.im.subscription.SubscriptionErrorEvent;
import com.crazymaple.im.subscription.SubscriptionState;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d1a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Subscription b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Throwable d;

    public /* synthetic */ d1a(Subscription subscription, long j, Throwable th, int i2) {
        this.a = i2;
        this.b = subscription;
        this.c = j;
        this.d = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Throwable th = this.d;
        long j = this.c;
        Subscription subscription = this.b;
        switch (i2) {
            case 0:
                th.getClass();
                if (subscription.t == j && subscription.getF786h() == SubscriptionState.SUBSCRIBING) {
                    if (!(th instanceof UnauthorizedException)) {
                        subscription.c.onError(subscription, new SubscriptionErrorEvent(new SubscriptionTokenError(th)));
                        subscription.c();
                    } else {
                        subscription.a(1, "unauthorized", true);
                    }
                    break;
                }
                break;
            default:
                th.getClass();
                if (subscription.t == j && subscription.getF786h() == SubscriptionState.SUBSCRIBING) {
                    subscription.c.onError(subscription, new SubscriptionErrorEvent(new SubscriptionGetStateError(th)));
                    subscription.c();
                    break;
                }
                break;
        }
    }
}
