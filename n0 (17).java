package com.facebook.internal;

import android.content.Context;
import android.net.Uri;
import defpackage.a36;
import defpackage.kw3;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class n0 {
    public boolean a;
    public final Object b;
    public Object c;
    public Object d;
    public final Object e;

    public n0(Context context, Uri uri, kw3 kw3Var, boolean z, Object obj) {
        this.b = context;
        this.c = uri;
        this.d = kw3Var;
        this.a = z;
        this.e = obj;
    }

    public n0 a(n0 n0Var, boolean z) {
        if (((n0) this.c) != null) {
            com.facebook.g0.f("Validation failed");
            return null;
        }
        if (((n0) this.d) != null) {
            com.facebook.g0.f("Validation failed");
            return null;
        }
        if (n0Var == null) {
            this.d = this;
            this.c = this;
            n0Var = this;
        } else {
            this.c = n0Var;
            n0 n0Var2 = (n0) n0Var.d;
            this.d = n0Var2;
            if (n0Var2 != null) {
                n0Var2.c = this;
            }
            n0 n0Var3 = (n0) this.c;
            if (n0Var3 != null) {
                n0Var3.d = n0Var2 != null ? (n0) n0Var2.c : null;
            }
        }
        return z ? this : n0Var;
    }

    public n0 b(n0 n0Var) {
        if (!(((n0) this.c) != null)) {
            com.facebook.g0.f("Validation failed");
            return null;
        }
        if (!(((n0) this.d) != null)) {
            com.facebook.g0.f("Validation failed");
            return null;
        }
        if (n0Var == this && (n0Var = (n0) this.c) == this) {
            n0Var = null;
        }
        n0 n0Var2 = (n0) this.c;
        if (n0Var2 != null) {
            n0Var2.d = (n0) this.d;
        }
        n0 n0Var3 = (n0) this.d;
        if (n0Var3 != null) {
            n0Var3.c = n0Var2;
        }
        this.d = null;
        this.c = null;
        return n0Var;
    }

    public n0(a36 a36Var, Runnable runnable) {
        this.e = a36Var;
        this.b = runnable;
    }
}
