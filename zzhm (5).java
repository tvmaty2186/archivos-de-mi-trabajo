package com.google.android.gms.internal.measurement;

import android.net.Uri;
import defpackage.do3;
import defpackage.hl9;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhm implements zzhr {
    private final hl9 zza;

    public zzhm(hl9 hl9Var) {
        this.zza = hl9Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0018 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0019 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x001b  */
    /* JADX WARN: Code duplicated, block: B:8:0x000e  */
    @Override // com.google.android.gms.internal.measurement.zzhr
    public final String zza(Uri uri, String str, String str2, String str3) {
        hl9 hl9Var;
        if (uri == null) {
            if (str == null) {
                hl9Var = null;
            }
            if (hl9Var == null) {
                return null;
            }
            if (str2 != null) {
                str3 = do3.i(str2, str3);
            }
            return (String) hl9Var.get(str3);
        }
        str = uri.toString();
        hl9 hl9Var2 = this.zza;
        if (hl9Var2 == null) {
            hl9Var = null;
        } else {
            hl9Var = (hl9) hl9Var2.get(str);
        }
        if (hl9Var == null) {
            return null;
        }
        if (str2 != null) {
            str3 = do3.i(str2, str3);
        }
        return (String) hl9Var.get(str3);
    }
}
