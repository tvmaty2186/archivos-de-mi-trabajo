package com.facebook.internal;

import android.content.Intent;
import defpackage.st1;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final com.facebook.l d = new com.facebook.l(5);
    public static a e;
    public final int a;
    public final UUID b;
    public Intent c;

    public a(int i2) {
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        this.a = i2;
        this.b = uuidRandomUUID;
    }

    public final UUID a() {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            return this.b;
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }

    public final int b() {
        if (st1.a.contains(this)) {
            return 0;
        }
        try {
            return this.a;
        } catch (Throwable th) {
            st1.a(this, th);
            return 0;
        }
    }

    public final Intent c() {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            return this.c;
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }

    public final void d() {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            d.q(this);
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }
}
