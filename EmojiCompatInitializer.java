package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import defpackage.ds5;
import defpackage.jw;
import defpackage.m73;
import defpackage.n73;
import defpackage.o73;
import defpackage.qr5;
import defpackage.xx4;
import defpackage.xz1;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements xx4 {
    @Override // defpackage.xx4
    public final Object create(Context context) {
        xz1 xz1Var = new xz1();
        xz1Var.a = context.getApplicationContext();
        o73 o73Var = new o73(xz1Var);
        o73Var.b = 1;
        if (m73.k == null) {
            synchronized (m73.j) {
                try {
                    if (m73.k == null) {
                        m73.k = new m73(o73Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        qr5 lifecycle = ((ds5) jw.k(context).n(ProcessLifecycleInitializer.class)).getLifecycle();
        lifecycle.a(new n73(this, lifecycle));
        return Boolean.TRUE;
    }

    @Override // defpackage.xx4
    public final List dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
