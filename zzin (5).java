package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.jl5;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzin extends zzil {
    public final int zzc;

    public zzin(int i2, @Nullable String str, @Nullable IOException iOException, Map map, zzia zziaVar, byte[] bArr) {
        super(jl5.j(new StringBuilder(String.valueOf(i2).length() + 15), "Response code: ", i2), iOException, zziaVar, 2004, 1);
        this.zzc = i2;
    }
}
