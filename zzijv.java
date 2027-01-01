package com.google.android.gms.internal.ads;

import defpackage.k5c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzijv extends Exception {
    public zzijv(int i2, int i3) {
        super(k5c.g(i2, i3, "Unpaired surrogate at index ", " of ", new StringBuilder(String.valueOf(i2).length() + 32 + String.valueOf(i3).length())));
    }
}
