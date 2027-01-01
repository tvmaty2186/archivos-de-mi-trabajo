package defpackage;

import android.os.Build;
import android.os.Environment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class jv8 extends ch0 {
    @Override // defpackage.q31
    public final void a(List list) {
        list.getClass();
        so7 so7Var = this.a;
        so7Var.c().n(so7Var, this);
    }

    @Override // defpackage.q31
    public final void request() {
        so7 so7Var = this.a;
        if (!so7Var.e.contains("android.permission.MANAGE_EXTERNAL_STORAGE") || Build.VERSION.SDK_INT < 30) {
            b();
            return;
        }
        if (Environment.isExternalStorageManager()) {
            b();
            return;
        }
        if (so7Var.o == null) {
            b();
            return;
        }
        ArrayList arrayListK = cd1.k("android.permission.MANAGE_EXTERNAL_STORAGE");
        tg3 tg3Var = so7Var.o;
        tg3Var.getClass();
        tg3Var.a(this.c, arrayListK);
    }
}
