package defpackage;

import com.crazymaple.im.event.SubscribingEvent;
import com.crazymaple.im.subscription.Subscription;
import com.crazymaple.im.subscription.SubscriptionState;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b1a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Subscription b;

    public /* synthetic */ b1a(Subscription subscription, int i2) {
        this.a = i2;
        this.b = subscription;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Subscription subscription = this.b;
        switch (i2) {
            case 0:
                subscription.sendSubscribe();
                break;
            case 1:
                subscription.startResubscribing();
                break;
            case 2:
                subscription.sendRefresh();
                break;
            case 3:
                subscription.a(0, "unsubscribe called", true);
                break;
            default:
                if (subscription.getF786h() != SubscriptionState.SUBSCRIBED) {
                    SubscriptionState f786h = subscription.getF786h();
                    SubscriptionState subscriptionState = SubscriptionState.SUBSCRIBING;
                    if (f786h != subscriptionState) {
                        subscription.setState(subscriptionState);
                        subscription.c.onSubscribing(subscription, new SubscribingEvent(0, "subscribe called"));
                        subscription.sendSubscribe();
                        break;
                    }
                }
                break;
        }
    }
}
