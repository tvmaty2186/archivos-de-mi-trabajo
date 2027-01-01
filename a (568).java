package com.crazymaple.im.subscription;

import com.crazymaple.im.callback.ResultCallback;
import defpackage.c1a;
import defpackage.do3;
import defpackage.j91;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Subscription b;
    public final /* synthetic */ ResultCallback c;

    public /* synthetic */ a(Subscription subscription, ResultCallback resultCallback, int i2) {
        this.a = i2;
        this.b = subscription;
        this.c = resultCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        final ResultCallback resultCallback = this.c;
        final Subscription subscription = this.b;
        switch (i2) {
            case 0:
                resultCallback.getClass();
                java8.util.concurrent.a aVar = new java8.util.concurrent.a();
                final String strD = do3.d();
                subscription.f787i.put(strD, aVar);
                java8.util.concurrent.a aVarK = aVar.k(new j91(26, new Function1<Throwable, Unit>() { // from class: com.crazymaple.im.subscription.Subscription$presenceSynchronized$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(Throwable th) {
                        if (th != null) {
                            resultCallback.onFail(th);
                        } else {
                            subscription.f787i.remove(strD);
                            subscription.a.presence(subscription.getB(), resultCallback);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Throwable) obj);
                        return Unit.a;
                    }
                }));
                aVarK.g(subscription.a.getB().getF771h());
                aVarK.e(new c1a(subscription, strD, resultCallback, 3));
                if (subscription.getF786h() == SubscriptionState.SUBSCRIBED) {
                    aVar.b(null);
                }
                break;
            default:
                resultCallback.getClass();
                java8.util.concurrent.a aVar2 = new java8.util.concurrent.a();
                final String strD2 = do3.d();
                subscription.f787i.put(strD2, aVar2);
                java8.util.concurrent.a aVarK2 = aVar2.k(new j91(25, new Function1<Throwable, Unit>() { // from class: com.crazymaple.im.subscription.Subscription$presenceStatsSynchronized$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(Throwable th) {
                        if (th != null) {
                            resultCallback.onFail(th);
                        } else {
                            subscription.f787i.remove(strD2);
                            subscription.a.presenceStats(subscription.getB(), resultCallback);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Throwable) obj);
                        return Unit.a;
                    }
                }));
                aVarK2.g(subscription.a.getB().getF771h());
                aVarK2.e(new c1a(subscription, strD2, resultCallback, 2));
                if (subscription.getF786h() == SubscriptionState.SUBSCRIBED) {
                    aVar2.b(null);
                }
                break;
        }
    }
}
