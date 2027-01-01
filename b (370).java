package com.applovin.impl.sdk;

import com.applovin.impl.c5;
import com.applovin.impl.m7;
import com.applovin.impl.u1;
import defpackage.iub;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    private final l a;
    private final WeakReference b;
    private final WeakReference c;
    private m7 d;

    private b(u1 u1Var, a.InterfaceC0029a interfaceC0029a, l lVar) {
        this.b = new WeakReference(u1Var);
        this.c = new WeakReference(interfaceC0029a);
        this.a = lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        d();
        this.a.f().a(this);
    }

    public void a(long j) {
        a();
        if (((Boolean) this.a.a(c5.i1)).booleanValue() || !this.a.o0().isApplicationPaused()) {
            this.d = m7.a(j, this.a, new iub(this, 7));
        }
    }

    public u1 b() {
        return (u1) this.b.get();
    }

    public void d() {
        a();
        u1 u1VarB = b();
        if (u1VarB == null) {
            return;
        }
        u1VarB.setExpired();
        a.InterfaceC0029a interfaceC0029a = (a.InterfaceC0029a) this.c.get();
        if (interfaceC0029a == null) {
            return;
        }
        interfaceC0029a.onAdExpired(u1VarB);
    }

    public static b a(u1 u1Var, a.InterfaceC0029a interfaceC0029a, l lVar) {
        b bVar = new b(u1Var, interfaceC0029a, lVar);
        bVar.a(u1Var.getTimeToLiveMillis());
        return bVar;
    }

    public void a() {
        m7 m7Var = this.d;
        if (m7Var != null) {
            m7Var.a();
            this.d = null;
        }
    }
}
