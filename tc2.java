package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class tc2 extends Handler {
    public final int a;
    public final Function0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc2(Looper looper, int i2, Function0 function0) {
        super(looper);
        looper.getClass();
        this.a = i2;
        this.b = function0;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Function0 function0;
        message.getClass();
        if (message.what != this.a || (function0 = this.b) == null) {
            return;
        }
        function0.invoke();
    }
}
