package com.bumptech.glide.load.engine;

import defpackage.k93;
import defpackage.lu0;
import defpackage.m93;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements Runnable {
    public final /* synthetic */ int a;
    public final com.bumptech.glide.request.a b;
    public final /* synthetic */ m93 c;

    public /* synthetic */ d(m93 m93Var, com.bumptech.glide.request.a aVar, int i2) {
        this.a = i2;
        this.c = m93Var;
        this.b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                com.bumptech.glide.request.a aVar = this.b;
                aVar.a.a();
                synchronized (aVar.b) {
                    synchronized (this.c) {
                        try {
                            if (((ArrayList) this.c.a.b).contains(new k93(this.b, lu0.f3599h))) {
                                m93 m93Var = this.c;
                                com.bumptech.glide.request.a aVar2 = this.b;
                                m93Var.getClass();
                                try {
                                    aVar2.h(m93Var.q, 5);
                                } catch (Throwable th) {
                                    throw new CallbackException(th);
                                }
                            }
                            this.c.b();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                }
                return;
            default:
                com.bumptech.glide.request.a aVar3 = this.b;
                aVar3.a.a();
                synchronized (aVar3.b) {
                    synchronized (this.c) {
                        try {
                            if (((ArrayList) this.c.a.b).contains(new k93(this.b, lu0.f3599h))) {
                                this.c.s.b();
                                m93 m93Var2 = this.c;
                                com.bumptech.glide.request.a aVar4 = this.b;
                                m93Var2.getClass();
                                try {
                                    aVar4.i(m93Var2.s, m93Var2.o);
                                    this.c.g(this.b);
                                } catch (Throwable th3) {
                                    throw new CallbackException(th3);
                                }
                            }
                            this.c.b();
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
                return;
        }
    }
}
