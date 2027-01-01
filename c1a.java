package defpackage;

import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.subscription.Subscription;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c1a implements v44 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Subscription b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ResultCallback d;

    public /* synthetic */ c1a(Subscription subscription, String str, ResultCallback resultCallback, int i2) {
        this.a = i2;
        this.b = subscription;
        this.c = str;
        this.d = resultCallback;
    }

    @Override // defpackage.v44
    public final void b(Throwable th) {
        int i2 = this.a;
        ResultCallback resultCallback = this.d;
        String str = this.c;
        Subscription subscription = this.b;
        switch (i2) {
            case 0:
                str.getClass();
                resultCallback.getClass();
                subscription.f787i.remove(str);
                th.getClass();
                resultCallback.onFail(th);
                break;
            case 1:
                str.getClass();
                resultCallback.getClass();
                subscription.f787i.remove(str);
                th.getClass();
                resultCallback.onFail(th);
                break;
            case 2:
                str.getClass();
                resultCallback.getClass();
                subscription.f787i.remove(str);
                th.getClass();
                resultCallback.onFail(th);
                break;
            default:
                str.getClass();
                resultCallback.getClass();
                subscription.f787i.remove(str);
                th.getClass();
                resultCallback.onFail(th);
                break;
        }
    }
}
