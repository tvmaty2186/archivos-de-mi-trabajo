package io.bidmachine.ads.networks.gam;

import android.content.Context;
import defpackage.a64;
import defpackage.az5;
import defpackage.c64;
import defpackage.d64;
import defpackage.rya;
import defpackage.v54;
import defpackage.x54;
import defpackage.z54;
import java.util.ArrayList;
import java.util.Collections;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c implements Runnable {
    public final a64 b;
    public final c64 c;
    public final String a = UUID.randomUUID().toString();
    public final int d = 500;

    public c(a64 a64Var, c64 c64Var) {
        this.b = a64Var;
        this.c = c64Var;
    }

    public final boolean a(f fVar) {
        boolean z = true;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        int i2 = 0;
        try {
            Context context = this.b.b;
            z54 z54Var = new z54(countDownLatch);
            az5.b(fVar.a, new x54(fVar, 4));
            rya.l(new e(fVar, context.getApplicationContext(), z54Var, i2));
            countDownLatch.await();
        } catch (Throwable unused) {
            countDownLatch.countDown();
        }
        boolean z2 = fVar.f == InternalGAMAd$Status.Loaded;
        a64 a64Var = this.b;
        if (z2) {
            synchronized (a64Var.k) {
                try {
                    if (!a64Var.f33i.contains(fVar)) {
                        a64Var.f33i.add(fVar);
                        Collections.sort(a64Var.f33i, new v54(0));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        a64Var.getClass();
        try {
            InternalGAMAd$Status internalGAMAd$Status = fVar.f;
            if (internalGAMAd$Status == null || internalGAMAd$Status.ordinal() < InternalGAMAd$Status.Shown.ordinal()) {
                z = false;
            }
            fVar.a(z);
        } catch (Throwable unused2) {
        }
        a64Var.d(fVar);
        return false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c64 c64Var = this.c;
        try {
            ArrayList arrayList = new ArrayList(c64Var.b);
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                a64 a64Var = this.b;
                f fVarA = a64Var.c.a(a64Var, c64Var.a, (d64) obj);
                if (fVarA != null) {
                    if (a(fVarA)) {
                        return;
                    } else {
                        Thread.sleep(this.d);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }
}
