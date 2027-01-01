package defpackage;

import androidx.window.core.VerificationMode;
import androidx.window.core.WindowStrictModeException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ek3 extends e94 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f2688h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f2689i;
    public final VerificationMode j;
    public final Object k;

    public ek3(Object obj, String str, yy5 yy5Var, VerificationMode verificationMode) {
        obj.getClass();
        verificationMode.getClass();
        this.f2689i = obj;
        this.j = verificationMode;
        WindowStrictModeException windowStrictModeException = new WindowStrictModeException(str + " value: " + obj);
        StackTraceElement[] stackTrace = windowStrictModeException.getStackTrace();
        stackTrace.getClass();
        int length = stackTrace.length + (-2);
        windowStrictModeException.setStackTrace((StackTraceElement[]) oz.L(length < 0 ? 0 : length, stackTrace).toArray(new StackTraceElement[0]));
        this.k = windowStrictModeException;
    }

    @Override // defpackage.e94
    public final e94 I(String str, Function1 function1) {
        int i2 = this.f2688h;
        function1.getClass();
        switch (i2) {
            case 0:
                return this;
            default:
                Object obj = this.f2689i;
                return ((Boolean) function1.invoke(obj)).booleanValue() ? this : new ek3(obj, str, (yy5) this.k, this.j);
        }
    }

    @Override // defpackage.e94
    public final Object n() throws WindowStrictModeException {
        int i2 = this.f2688h;
        Object obj = this.f2689i;
        switch (i2) {
            case 0:
                int i3 = dk3.$EnumSwitchMapping$0[this.j.ordinal()];
                if (i3 == 1) {
                    throw ((WindowStrictModeException) this.k);
                }
                if (i3 == 2) {
                    obj.getClass();
                    obj.toString();
                    return null;
                }
                if (i3 == 3) {
                    return null;
                }
                l2c.g();
                return null;
            default:
                return obj;
        }
    }

    public ek3(Object obj, VerificationMode verificationMode, yy5 yy5Var) {
        obj.getClass();
        verificationMode.getClass();
        this.f2689i = obj;
        this.j = verificationMode;
        this.k = yy5Var;
    }
}
