package com.google.android.gms.internal.ads;

import defpackage.kc9;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgds implements kc9 {

    @NotNull
    public static final zzgds zza = new zzgds();

    @NotNull
    private static final zzgdp zzb;

    static {
        zzgdp zzgdpVarZzd = zzgdp.zzd();
        zzgdpVarZzd.getClass();
        zzb = zzgdpVarZzd;
    }

    private zzgds() {
    }

    @Override // defpackage.kc9
    public final /* synthetic */ Object getDefaultValue() {
        return zzb;
    }

    @Override // defpackage.kc9
    @Nullable
    public final Object readFrom(@NotNull InputStream inputStream, @NotNull Continuation continuation) {
        try {
            zzgdp zzgdpVarZzc = zzgdp.zzc(inputStream);
            zzgdpVarZzc.getClass();
            return zzgdpVarZzc;
        } catch (Exception unused) {
            return zzb;
        }
    }

    @Override // defpackage.kc9
    public final /* synthetic */ Object writeTo(Object obj, OutputStream outputStream, Continuation continuation) throws IOException {
        ((zzgdp) obj).zzaO(outputStream);
        return Unit.a;
    }
}
