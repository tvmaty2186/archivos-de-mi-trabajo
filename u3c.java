package defpackage;

import io.bidmachine.rendering.internal.adform.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class u3c implements u6c {
    public final /* synthetic */ int a;
    public final /* synthetic */ ws1 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ ao e;
    public final /* synthetic */ Function0 f;

    public /* synthetic */ u3c(Object obj, ws1 ws1Var, Function0 function0, ao aoVar, Function0 function1, int i2) {
        this.a = i2;
        this.c = obj;
        this.d = function0;
        this.e = aoVar;
        this.f = function1;
        this.b = ws1Var;
    }

    @Override // defpackage.h49
    public final void p() {
        int i2 = this.a;
        Function0 function0 = this.d;
        Function0 function1 = this.f;
        ao aoVar = this.e;
        Object obj = this.c;
        switch (i2) {
            case 0:
                try {
                    ((a) obj).z(false, aoVar, function1);
                    return;
                } catch (Throwable th) {
                    try {
                        function0.invoke();
                        break;
                    } catch (Throwable unused) {
                    }
                    throw th;
                }
            default:
                try {
                    ((a) obj).z(true, aoVar, function1);
                    return;
                } catch (Throwable th2) {
                    try {
                        function0.invoke();
                        break;
                    } catch (Throwable unused2) {
                    }
                    throw th2;
                }
        }
    }
}
