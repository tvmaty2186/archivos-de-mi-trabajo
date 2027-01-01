package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g82 implements sk1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ xd8 b;

    public /* synthetic */ g82(xd8 xd8Var, int i2) {
        this.a = i2;
        this.b = xd8Var;
    }

    @Override // defpackage.sk1
    public final Object c(tr trVar) {
        int i2 = this.a;
        xd8 xd8Var = this.b;
        switch (i2) {
            case 0:
                return new i82((Context) trVar.a(Context.class), ((go3) trVar.a(go3.class)).d(), trVar.g(xd8.a(fi4.class)), trVar.d(gc2.class), (Executor) trVar.c(xd8Var));
            default:
                return FirebaseMessagingRegistrar.lambda$getComponents$0(xd8Var, trVar);
        }
    }
}
