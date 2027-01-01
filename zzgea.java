package com.google.android.gms.internal.ads;

import defpackage.abc;
import defpackage.ae3;
import defpackage.ws1;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgea {
    @NotNull
    public static final zzgdy zza(@NotNull final ExecutorService executorService) {
        executorService.getClass();
        return new zzgdy() { // from class: com.google.android.gms.internal.ads.zzgdz
            @Override // com.google.android.gms.internal.ads.zzgdy
            public final ws1 zza() {
                return abc.b(new ae3(executorService));
            }
        };
    }
}
