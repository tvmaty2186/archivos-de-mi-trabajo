package com.google.android.gms.internal.play_billing;

import defpackage.j2b;
import defpackage.yz0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbr {
    public static void zza(Object obj, Object obj2) {
        if (obj == null) {
            j2b.o("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            j2b.o(yz0.h("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
