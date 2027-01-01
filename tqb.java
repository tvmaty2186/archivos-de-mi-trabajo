package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class tqb {
    public static final vqb a;

    static {
        vqb u57Var;
        try {
            u57Var = new e1b((WebViewProviderFactoryBoundaryInterface) jr0.e(WebViewProviderFactoryBoundaryInterface.class, yzb.o()), 2);
        } catch (ClassNotFoundException unused) {
            u57Var = new u57(1);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            kd4.k(e);
            return;
        }
        a = u57Var;
    }
}
