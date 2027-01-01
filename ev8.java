package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.permissionx.guolindev.request.InvisibleFragment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ev8 extends ch0 {
    @Override // defpackage.q31
    public final void a(List list) {
        list.getClass();
        so7 so7Var = this.a;
        InvisibleFragment invisibleFragmentC = so7Var.c();
        invisibleFragmentC.b = so7Var;
        invisibleFragmentC.c = this;
        if (Build.VERSION.SDK_INT < 26) {
            if (invisibleFragmentC.k()) {
                invisibleFragmentC.m(new q55(invisibleFragmentC, 3));
            }
        } else {
            Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
            intent.setData(Uri.parse("package:" + invisibleFragmentC.requireActivity().getPackageName()));
            invisibleFragmentC.f2435i.b(intent);
        }
    }

    @Override // defpackage.q31
    public final void request() {
        so7 so7Var = this.a;
        if (!so7Var.e.contains("android.permission.REQUEST_INSTALL_PACKAGES") || Build.VERSION.SDK_INT < 26 || so7Var.d() < 26) {
            b();
            return;
        }
        if (so7Var.a().getPackageManager().canRequestPackageInstalls()) {
            b();
            return;
        }
        if (so7Var.o == null) {
            b();
            return;
        }
        ArrayList arrayListK = cd1.k("android.permission.REQUEST_INSTALL_PACKAGES");
        tg3 tg3Var = so7Var.o;
        tg3Var.getClass();
        tg3Var.a(this.c, arrayListK);
    }
}
