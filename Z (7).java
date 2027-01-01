package io.adjoe.foundation;

import android.app.Activity;
import android.os.Build;
import android.os.CancellationSignal;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.johttp.Call;
import io.adjoe.johttp.JoHttp;
import io.adjoe.johttp.Request;
import io.adjoe.johttp.RetryPolicy;
import io.adjoe.logger.JoeLogger;
import io.adjoe.passkey.PasskeyClient;
import io.adjoe.passkey.PasskeyException;
import io.adjoe.passkey.api.LoginStartRequest;
import io.adjoe.passkey.api.LoginStartResponse;
import io.adjoe.passkey.api.RegistrationStartRequest;
import io.adjoe.passkey.api.RegistrationStartResponse;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class Z implements PasskeyClient {
    public static final Time e = TimeKt.seconds(1);
    public final JoExecutorScope a;
    public final G b;
    public final C3017f c;
    public final JoeLogger d;

    public Z(JoExecutorScope joExecutorScope, G g, C3017f c3017f, JoeLogger joeLogger) {
        joExecutorScope.getClass();
        g.getClass();
        c3017f.getClass();
        this.a = joExecutorScope;
        this.b = g;
        this.c = c3017f;
        this.d = joeLogger;
    }

    public static final void a(Z z, Activity activity, U0 u0, V v, W w) {
        CancellationSignal cancellationSignal = new CancellationSignal();
        y1 y1Var = new y1(activity, z.a.cpu);
        y1Var.a(e, new L(cancellationSignal, w));
        try {
            z.c.a(activity, u0.a, z.a.cpu, cancellationSignal, new J(y1Var, v), new H(new K(y1Var, w)));
        } catch (Exception e2) {
            if (y1Var.a()) {
                w.invoke(new PasskeyException("Unexpected error while launching credential flow.", e2));
            }
        }
    }

    @Override // io.adjoe.passkey.PasskeyClient
    public final void login(Activity activity, String str, String str2, String str3, String str4, Function1 function1, Function1 function2) {
        activity.getClass();
        function1.getClass();
        function2.getClass();
        if (Build.VERSION.SDK_INT < 28) {
            function2.invoke(new PasskeyException("Passkey not supported by Android version.", null, 2, null));
            return;
        }
        G g = this.b;
        Q q = new Q(this, activity, str, str3, function1, function2);
        S s = new S(function2);
        JoHttp joHttp = (JoHttp) g.c.getValue();
        Request.Companion companion = Request.INSTANCE;
        LoginStartRequest loginStartRequest = new LoginStartRequest(str2, str3, str4);
        Call call = new Call(joHttp, companion.post(companion.stringToUrl("https://rewardsconnect.net/v1/rewards-connect/passkey/login/start"), new C3054y(C3050w.a, loginStartRequest)), LoginStartResponse.class, null, 8, null);
        call.onSuccess(new C3056z(g, q));
        call.onFailure(new A(g, s));
        call.withRetry(RetryPolicy.INSTANCE.exponential(3)).enqueue();
    }

    @Override // io.adjoe.passkey.PasskeyClient
    public final void register(Activity activity, String str, String str2, String str3, Function1 function1, Function1 function2, Function1 function3) {
        activity.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        if (Build.VERSION.SDK_INT < 28) {
            function3.invoke(new PasskeyException("Passkey not supported by Android version.", null, 2, null));
            return;
        }
        G g = this.b;
        X x = new X(this, activity, function1, str, function2, function3);
        Y y = new Y(function3);
        JoHttp joHttp = (JoHttp) g.c.getValue();
        Request.Companion companion = Request.INSTANCE;
        RegistrationStartRequest registrationStartRequest = new RegistrationStartRequest(str, str2, str3);
        Call call = new Call(joHttp, companion.post(companion.stringToUrl("https://rewardsconnect.net/v1/rewards-connect/passkey/registration/start"), new D(B.a, registrationStartRequest)), RegistrationStartResponse.class, null, 8, null);
        call.onSuccess(new E(g, x));
        call.onFailure(new F(g, y));
        call.withRetry(RetryPolicy.INSTANCE.exponential(3)).enqueue();
    }

    public static final void a(Z z, Activity activity, J0 j0, O o, P p) {
        CancellationSignal cancellationSignal = new CancellationSignal();
        y1 y1Var = new y1(activity, z.a.cpu);
        y1Var.a(e, new L(cancellationSignal, p));
        try {
            z.c.a(activity, j0.a, z.a.cpu, cancellationSignal, new J(y1Var, o), new I(new K(y1Var, p)));
        } catch (Exception e2) {
            if (y1Var.a()) {
                p.invoke(new PasskeyException("Unexpected error while launching credential flow.", e2));
            }
        }
    }
}
