package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class bx5 extends Handler {
    public final /* synthetic */ kc1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx5(kc1 kc1Var, Looper looper) {
        super(looper);
        this.a = kc1Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int size;
        b72[] b72VarArr;
        if (message.what != 1) {
            super.handleMessage(message);
            return;
        }
        kc1 kc1Var = this.a;
        while (true) {
            synchronized (((HashMap) kc1Var.a)) {
                try {
                    size = ((ArrayList) kc1Var.d).size();
                    if (size <= 0) {
                        return;
                    }
                    b72VarArr = new b72[size];
                    ((ArrayList) kc1Var.d).toArray(b72VarArr);
                    ((ArrayList) kc1Var.d).clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i2 = 0; i2 < size; i2++) {
                b72 b72Var = b72VarArr[i2];
                int size2 = ((ArrayList) b72Var.c).size();
                for (int i3 = 0; i3 < size2; i3++) {
                    cx5 cx5Var = (cx5) ((ArrayList) b72Var.c).get(i3);
                    if (!cx5Var.d) {
                        cx5Var.b.onReceive((Context) kc1Var.b, (Intent) b72Var.b);
                    }
                }
            }
        }
    }
}
