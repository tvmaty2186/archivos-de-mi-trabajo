package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class v07 extends ho1 {
    public final ConnectivityManager f;
    public final u07 g;

    public v07(Context context, vub vubVar) {
        super(context, vubVar);
        Object systemService = this.b.getSystemService("connectivity");
        systemService.getClass();
        this.f = (ConnectivityManager) systemService;
        this.g = new u07(this);
    }

    @Override // defpackage.ho1
    public final Object a() {
        return w07.a(this.f);
    }

    @Override // defpackage.ho1
    public final void c() {
        try {
            vy5 vy5VarC = vy5.c();
            String str = w07.a;
            vy5VarC.getClass();
            bh7.I(this.f, this.g);
        } catch (IllegalArgumentException e) {
            vy5.c().b(w07.a, "Received exception while registering network callback", e);
        } catch (SecurityException e2) {
            vy5.c().b(w07.a, "Received exception while registering network callback", e2);
        }
    }

    @Override // defpackage.ho1
    public final void d() {
        try {
            vy5 vy5VarC = vy5.c();
            String str = w07.a;
            vy5VarC.getClass();
            iw6.a0(this.f, this.g);
        } catch (IllegalArgumentException e) {
            vy5.c().b(w07.a, "Received exception while unregistering network callback", e);
        } catch (SecurityException e2) {
            vy5.c().b(w07.a, "Received exception while unregistering network callback", e2);
        }
    }
}
