package defpackage;

import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.JoeLoggerExtKt;
import io.adjoe.logger.LogListener;
import io.adjoe.logger.LogcatLoggerKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class pi5 implements LogListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pi5(Function1 function1, Object obj, int i2) {
        this.a = i2;
        this.b = function1;
        this.c = obj;
    }

    @Override // io.adjoe.logger.LogListener
    public final void onLog(JoeLogger.LogItem logItem) {
        switch (this.a) {
            case 0:
                JoeLoggerExtKt.withCustomListener$lambda$3(this.b, (Function1) this.c, logItem);
                break;
            default:
                LogcatLoggerKt.withLogCatLogging$lambda$2(this.b, (String) this.c, logItem);
                break;
        }
    }
}
