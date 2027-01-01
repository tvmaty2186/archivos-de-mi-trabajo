package com.google.android.gms.internal.ads;

import defpackage.jl5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgoi extends RuntimeException {
    public zzgoi(int i2) {
        super(jl5.j(new StringBuilder(String.valueOf(i2).length() + 3), "r: ", i2));
    }

    public zzgoi() {
        this(0);
    }

    public zzgoi(int i2, Throwable th) {
        super("r: 2", th);
    }
}
