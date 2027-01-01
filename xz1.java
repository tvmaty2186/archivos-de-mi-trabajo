package defpackage;

import android.content.Context;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class xz1 implements l73, zzb {
    public Context a;

    public /* synthetic */ xz1(Context context, boolean z) {
        this.a = context;
    }

    @Override // defpackage.l73
    public void a(f6c f6cVar) {
        gm1 gm1Var = new gm1(0, "EmojiCompatInitializer");
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), gm1Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new be(this, 21, f6cVar, threadPoolExecutor));
    }

    public yz1 b() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        yz1 yz1Var = new yz1();
        yz1Var.a = zx2.a(xd3.a);
        aa4 aa4Var = new aa4(context, 18);
        yz1Var.b = aa4Var;
        int i2 = 11;
        yz1Var.c = zx2.a(new py5(i2, aa4Var, new aa4(aa4Var, 12)));
        aa4 aa4Var2 = yz1Var.b;
        yz1Var.d = new cd3(aa4Var2, 1);
        Provider providerA = zx2.a(new cd3(aa4Var2, 0));
        yz1Var.e = providerA;
        Provider providerA2 = zx2.a(new py5(17, yz1Var.d, providerA));
        yz1Var.f = providerA2;
        xj6 xj6Var = new xj6(29);
        aa4 aa4Var3 = yz1Var.b;
        jw jwVar = new jw(aa4Var3, 9, providerA2, xj6Var);
        Provider provider = yz1Var.a;
        Provider provider2 = yz1Var.c;
        kc1 kc1Var = new kc1(provider, provider2, jwVar, providerA2, providerA2);
        wk1 wk1Var = new wk1();
        wk1Var.a = aa4Var3;
        wk1Var.b = provider2;
        wk1Var.c = providerA2;
        wk1Var.d = jwVar;
        wk1Var.e = provider;
        wk1Var.f = providerA2;
        wk1Var.g = providerA2;
        yz1Var.g = zx2.a(new jw(kc1Var, i2, wk1Var, new pq(provider, providerA2, jwVar, providerA2)));
        return yz1Var;
    }

    @Override // defpackage.i1c
    public Object a() {
        return this.a;
    }
}
