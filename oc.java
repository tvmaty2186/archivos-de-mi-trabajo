package defpackage;

import com.crazymaple.eventtracking.EventTrackingClient;
import com.crazymaple.im.client.ClientLogger;
import com.crazymaple.im.core.MessageProvider;
import io.adjoe.executor.JoExecutor;
import io.adjoe.executor.JoExecutorScope;
import kotlin.Result;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class oc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ oc(int i2, Function0 function0) {
        this.a = i2;
        this.b = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                function0.invoke();
                break;
            case 1:
                function0.invoke();
                break;
            case 2:
                function0.invoke();
                break;
            case 3:
                function0.getClass();
                function0.invoke();
                break;
            case 4:
                function0.getClass();
                function0.invoke();
                break;
            case 5:
                function0.getClass();
                function0.invoke();
                break;
            case 6:
                function0.invoke();
                break;
            case 7:
                function0.invoke();
                break;
            case 8:
                try {
                    px8 px8Var = Result.Companion;
                    Result.m806constructorimpl(function0.invoke());
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    js1.u(th);
                    return;
                }
                break;
            case 9:
                function0.invoke();
                break;
            case 10:
                function0.invoke();
                break;
            case 11:
                EventTrackingClient.Companion companion = EventTrackingClient.Companion;
                function0.invoke();
                break;
            case 12:
                function0.getClass();
                function0.invoke();
                break;
            case 13:
                function0.getClass();
                function0.invoke();
                break;
            case 14:
                function0.invoke();
                break;
            case 15:
                function0.invoke();
                break;
            case 16:
                function0.invoke();
                break;
            case 17:
                JoExecutor.b(function0);
                break;
            case 18:
                JoExecutorScope.f(function0);
                break;
            case 19:
                JoExecutorScope.c(function0);
                break;
            case 20:
                JoExecutorScope.b(function0);
                break;
            case 21:
                JoExecutorScope.a(function0);
                break;
            case 22:
                function0.invoke();
                break;
            case 23:
                function0.invoke();
                break;
            case 24:
                MessageProvider.Companion companion2 = MessageProvider.Companion;
                function0.getClass();
                try {
                    function0.invoke();
                } catch (Throwable th2) {
                    ClientLogger.d("CMS_IM_LOG", "listener callback failed: " + th2.getMessage());
                    return;
                }
                break;
            case 25:
                try {
                    function0.invoke();
                } catch (Exception e) {
                    yz0.n(e, "executeTask tryCatch: ", "PushThreadPool");
                    return;
                }
                break;
            case 26:
                function0.invoke();
                break;
            case 27:
                function0.invoke();
                break;
            case 28:
                function0.invoke();
                break;
            default:
                if (function0 != null) {
                    function0.invoke();
                }
                break;
        }
    }
}
