package defpackage;

import androidx.window.core.VerificationMode;
import androidx.window.extensions.WindowExtensionsProvider;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class uh3 {
    static {
        wq8.a(uh3.class).getSimpleName();
    }

    public static int a() {
        try {
            return WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel();
        } catch (NoClassDefFoundError unused) {
            int i2 = pt0.a;
            VerificationMode verificationMode = VerificationMode.STRICT;
            return 0;
        } catch (UnsupportedOperationException unused2) {
            int i3 = pt0.a;
            VerificationMode verificationMode2 = VerificationMode.STRICT;
            return 0;
        }
    }
}
