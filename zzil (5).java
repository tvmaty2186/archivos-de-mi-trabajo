package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzil extends zzhx {
    public final int zzb;

    public zzil(zzia zziaVar, int i2, int i3) {
        super(zzb(2008, 1));
        this.zzb = 1;
    }

    public static zzil zza(IOException iOException, zzia zziaVar, int i2) {
        int i3;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i3 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i3 = 1004;
        } else {
            i3 = (message == null || !zzgvh.zza(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i3 == 2007 ? new zzik(iOException, zziaVar) : new zzil(iOException, zziaVar, i3, i2);
    }

    private static int zzb(int i2, int i3) {
        if (i2 == 2000) {
            return i3 != 1 ? 2000 : 2001;
        }
        return i2;
    }

    public zzil(IOException iOException, zzia zziaVar, int i2, int i3) {
        super(iOException, zzb(i2, i3));
        this.zzb = i3;
    }

    public zzil(String str, zzia zziaVar, int i2, int i3) {
        super(str, zzb(i2, i3));
        this.zzb = i3;
    }

    public zzil(String str, @Nullable IOException iOException, zzia zziaVar, int i2, int i3) {
        super(str, iOException, zzb(i2, i3));
        this.zzb = i3;
    }
}
