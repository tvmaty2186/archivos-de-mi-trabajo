package com.facebook.internal;

import defpackage.st1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class j0 implements Runnable {
    public final l0 a;
    public final boolean b;

    public j0(l0 l0Var, boolean z) {
        this.a = l0Var;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            m0 m0Var = m0.a;
            m0.b(this.a, this.b);
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }
}
