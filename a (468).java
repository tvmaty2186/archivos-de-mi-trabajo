package com.facebook.applinks;

import android.content.Context;
import defpackage.ij3;
import defpackage.st1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ij3 c;

    public a(Context context, String str, ij3 ij3Var) {
        this.a = context;
        this.b = str;
        this.c = ij3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            c.a(this.a, this.b, this.c);
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }
}
