package defpackage;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class cv3 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ oc2 d;
    public final /* synthetic */ int e;

    public /* synthetic */ cv3(String str, Context context, oc2 oc2Var, int i2, int i3) {
        this.a = i3;
        this.b = str;
        this.c = context;
        this.d = oc2Var;
        this.e = i2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.a;
        int i3 = this.e;
        oc2 oc2Var = this.d;
        Context context = this.c;
        String str = this.b;
        switch (i2) {
            case 0:
                return fv3.a(str, context, oc2Var, i3);
            default:
                try {
                    return fv3.a(str, context, oc2Var, i3);
                } catch (Throwable unused) {
                    return new ev3(-3);
                }
        }
    }
}
