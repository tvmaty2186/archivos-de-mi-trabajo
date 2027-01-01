package androidx.window.layout;

import androidx.window.extensions.layout.WindowLayoutComponent;
import defpackage.dsb;
import defpackage.kl4;
import defpackage.nsb;
import defpackage.oz6;
import defpackage.sh3;
import defpackage.th3;
import defpackage.uh3;
import defpackage.wq8;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final /* synthetic */ b a = new b();
    public static final Lazy b;
    public static final kl4 c;

    static {
        wq8.a(nsb.class).getSimpleName();
        b = kotlin.a.b(new Function0<dsb>() { // from class: androidx.window.layout.WindowInfoTracker$Companion$extensionBackend$2
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final dsb invoke() {
                WindowLayoutComponent windowLayoutComponentA;
                try {
                    ClassLoader classLoader = nsb.class.getClassLoader();
                    a aVar = classLoader != null ? new a(classLoader, new oz6(classLoader)) : null;
                    if (aVar == null || (windowLayoutComponentA = aVar.a()) == null) {
                        return null;
                    }
                    classLoader.getClass();
                    oz6 oz6Var = new oz6(classLoader);
                    int iA = uh3.a();
                    if (iA >= 2) {
                        return new th3(windowLayoutComponentA);
                    }
                    return iA == 1 ? new androidx.window.layout.adapter.extensions.a(windowLayoutComponentA, oz6Var) : new sh3();
                } catch (Throwable unused) {
                    b bVar = b.a;
                    return null;
                }
            }
        });
        c = kl4.b;
    }
}
