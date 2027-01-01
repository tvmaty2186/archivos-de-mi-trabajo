package defpackage;

import android.content.Context;
import com.applovin.impl.n5;
import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.callback.TokenCallback;
import com.crazymaple.im.exception.ReplyError;
import com.crazymaple.im.exception.SubscriptionRefreshError;
import com.crazymaple.im.exception.SubscriptionTokenError;
import com.crazymaple.im.exception.UnauthorizedException;
import com.crazymaple.im.internal.protocol.Protocol;
import com.crazymaple.im.model.StreamPosition;
import com.crazymaple.im.subscription.Subscription;
import com.crazymaple.im.subscription.SubscriptionState;
import com.crazymaple.im.token.SubscriptionTokenEvent;
import com.crazymaple.im.token.SubscriptionTokenGetter;
import com.facebook.internal.a0;
import com.facebook.internal.c0;
import com.facebook.j0;
import defpackage.b1a;
import defpackage.wb0;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h8 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ h8(Context context, String str, long j) {
        this.a = 0;
        this.b = j;
        this.c = str;
        this.d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jf9 jf9Var;
        switch (this.a) {
            case 0:
                long j = this.b;
                String str = (String) this.c;
                Context context = (Context) this.d;
                jf9 jf9Var2 = j8.g;
                Long l = jf9Var2 != null ? jf9Var2.b : null;
                if (j8.g == null) {
                    j8.g = new jf9(Long.valueOf(j), null);
                    String str2 = j8.f3379i;
                    context.getClass();
                    mf9.q(context, str, str2);
                } else if (l != null) {
                    long jLongValue = j - l.longValue();
                    String str3 = j8.a;
                    a0 a0VarB = c0.b(j0.b());
                    if (jLongValue > (a0VarB == null ? 60 : a0VarB.d) * 1000) {
                        mf9.s(str, j8.g, j8.f3379i);
                        String str4 = j8.f3379i;
                        context.getClass();
                        mf9.q(context, str, str4);
                        j8.g = new jf9(Long.valueOf(j), null);
                    } else if (jLongValue > 1000 && (jf9Var = j8.g) != null) {
                        jf9Var.d++;
                    }
                }
                jf9 jf9Var3 = j8.g;
                if (jf9Var3 != null) {
                    jf9Var3.b = Long.valueOf(j);
                }
                jf9 jf9Var4 = j8.g;
                if (jf9Var4 != null) {
                    jf9Var4.a();
                    return;
                }
                return;
            case 1:
                cj5 cj5Var = (cj5) this.c;
                AtomicLong atomicLong = cj5Var.k;
                AtomicInteger atomicInteger = cj5Var.j;
                yi5 yi5Var = (yi5) this.d;
                long j2 = this.b;
                try {
                    cj5Var.c(yi5Var, j2);
                    return;
                } finally {
                    atomicInteger.decrementAndGet();
                    atomicLong.addAndGet(-j2);
                }
            case 2:
                SubscriptionTokenGetter subscriptionTokenGetter = (SubscriptionTokenGetter) this.c;
                final Subscription subscription = (Subscription) this.d;
                final long j3 = this.b;
                subscriptionTokenGetter.getSubscriptionToken(new SubscriptionTokenEvent(subscription.getB()), new TokenCallback() { // from class: com.crazymaple.im.subscription.Subscription$sendRefresh$1$1
                    @Override // com.crazymaple.im.callback.TokenCallback
                    public void onFail(@NotNull Throwable error) {
                        error.getClass();
                        Subscription subscription2 = subscription;
                        if (subscription2.t == j3 && subscription2.getF786h() == SubscriptionState.SUBSCRIBED) {
                            if (error instanceof UnauthorizedException) {
                                subscription2.a(1, "unauthorized", true);
                                return;
                            }
                            subscription2.c.onError(subscription2, new SubscriptionErrorEvent(new SubscriptionTokenError(error)));
                            ScheduledExecutorService q = subscription2.a.getQ();
                            b1a b1aVar = new b1a(subscription2, 2);
                            subscription2.j.getClass();
                            subscription2.k = q.schedule(b1aVar, wb0.a(0, 10000, 20000), TimeUnit.MILLISECONDS);
                        }
                    }

                    @Override // com.crazymaple.im.callback.TokenCallback
                    public void onSuccess(@NotNull String token) {
                        token.getClass();
                        final Subscription subscription2 = subscription;
                        long j4 = subscription2.t;
                        final long j5 = j3;
                        if (j4 == j5 && subscription2.getF786h() == SubscriptionState.SUBSCRIBED) {
                            if (token.length() == 0) {
                                subscription2.a(1, "unauthorized", true);
                            } else {
                                subscription2.n = token;
                                subscription2.a.subRefreshSynchronized(subscription2.b, token, new ResultCallback<Protocol.SubRefreshResult>() { // from class: com.crazymaple.im.subscription.Subscription$sendRefresh$1$1$onSuccess$1
                                    @Override // com.crazymaple.im.callback.ResultCallback
                                    public void onFail(@NotNull Throwable error) {
                                        error.getClass();
                                        Subscription subscription3 = subscription2;
                                        if (subscription3.t == j5 && subscription3.getF786h() == SubscriptionState.SUBSCRIBED) {
                                            subscription3.c.onError(subscription3, new SubscriptionErrorEvent(new SubscriptionRefreshError(error)));
                                            boolean z = error instanceof ReplyError;
                                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                            if (!z) {
                                                ScheduledExecutorService q = subscription3.a.getQ();
                                                b1a b1aVar = new b1a(subscription3, 2);
                                                subscription3.j.getClass();
                                                subscription3.k = q.schedule(b1aVar, wb0.a(0, 10000, 20000), timeUnit);
                                                return;
                                            }
                                            ReplyError replyError = (ReplyError) error;
                                            if (!replyError.getTemporary()) {
                                                subscription3.a(replyError.getCode(), error.getMessage(), true);
                                                return;
                                            }
                                            ScheduledExecutorService q2 = subscription3.a.getQ();
                                            b1a b1aVar2 = new b1a(subscription3, 2);
                                            subscription3.j.getClass();
                                            subscription3.k = q2.schedule(b1aVar2, wb0.a(0, 10000, 20000), timeUnit);
                                        }
                                    }

                                    @Override // com.crazymaple.im.callback.ResultCallback
                                    public void onSuccess(@NotNull Protocol.SubRefreshResult result) {
                                        result.getClass();
                                        Subscription subscription3 = subscription2;
                                        if (subscription3.t == j5 && subscription3.getF786h() == SubscriptionState.SUBSCRIBED && result.getExpires()) {
                                            subscription3.k = subscription3.a.getQ().schedule(new b1a(subscription3, 2), result.getTtl(), TimeUnit.SECONDS);
                                        }
                                    }
                                });
                            }
                        }
                    }
                });
                return;
            case 3:
                Subscription subscription2 = (Subscription) this.d;
                long j4 = this.b;
                String str5 = (String) this.c;
                str5.getClass();
                if (subscription2.t == j4 && subscription2.getF786h() == SubscriptionState.SUBSCRIBING) {
                    if (str5.length() == 0) {
                        subscription2.a(1, "unauthorized", false);
                        return;
                    } else {
                        subscription2.n = str5;
                        subscription2.a.sendSubscribe(subscription2, subscription2.createSubscribeRequest());
                        return;
                    }
                }
                return;
            case 4:
                Subscription subscription3 = (Subscription) this.c;
                long j5 = this.b;
                StreamPosition streamPosition = (StreamPosition) this.d;
                streamPosition.getClass();
                if (subscription3.t == j5 && subscription3.getF786h() == SubscriptionState.SUBSCRIBING) {
                    subscription3.e = true;
                    subscription3.f = streamPosition.getOffset();
                    String epoch = streamPosition.getEpoch();
                    if (epoch == null) {
                        epoch = "";
                    }
                    subscription3.g = epoch;
                    subscription3.b();
                    return;
                }
                return;
            case 5:
                j30 j30Var = (j30) this.c;
                Object obj = this.d;
                long j6 = this.b;
                lf3 lf3Var = j30Var.b;
                int i2 = jya.a;
                rf3 rf3Var = lf3Var.a;
                q52 q52Var = rf3Var.s;
                ak akVarH = q52Var.H();
                q52Var.I(akVarH, 26, new zj1(2, j6, akVarH, obj));
                if (rf3Var.Q == obj) {
                    rf3Var.m.e(26, new m53(18));
                    return;
                }
                return;
            case 6:
                k30 k30Var = (k30) this.c;
                Object obj2 = this.d;
                long j7 = this.b;
                mf3 mf3Var = k30Var.b;
                int i3 = iya.a;
                sf3 sf3Var = mf3Var.a;
                r52 r52Var = sf3Var.r;
                bk bkVarH = r52Var.H();
                r52Var.I(bkVarH, 26, new zj1(3, j7, bkVarH, obj2));
                if (sf3Var.R == obj2) {
                    sf3Var.l.d(26, new m53(19));
                    return;
                }
                return;
            default:
                ((n5) this.c).a((Thread) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ h8(int i2, long j, Object obj, Object obj2) {
        this.a = i2;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    public /* synthetic */ h8(Subscription subscription, long j, StreamPosition streamPosition) {
        this.a = 4;
        this.c = subscription;
        this.b = j;
        this.d = streamPosition;
    }

    public /* synthetic */ h8(Subscription subscription, long j, String str) {
        this.a = 3;
        this.d = subscription;
        this.b = j;
        this.c = str;
    }
}
