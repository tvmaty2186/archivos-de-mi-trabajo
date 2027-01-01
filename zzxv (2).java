package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public interface zzxv {
    void zzE(zzxr zzxrVar);

    zzxr zzH(zzxt zzxtVar, zzabv zzabvVar, long j);

    @Nullable
    default zzbf zzI() {
        return null;
    }

    default boolean zzJ() {
        return true;
    }

    zzak zzK();

    void zzm(Handler handler, zzye zzyeVar);

    void zzn(zzye zzyeVar);

    void zzo(Handler handler, zzut zzutVar);

    void zzp(zzut zzutVar);

    default void zzq(zzxu zzxuVar, zzqn zzqnVar, zzaca zzacaVar) {
        zzacaVar.zze();
        throw new IllegalStateException("prepareSource(MediaSourceCaller, TransferListener, PlayerId) not implemented");
    }

    void zzr(zzxu zzxuVar);

    void zzs(zzxu zzxuVar);

    void zzt(zzxu zzxuVar);

    void zzu() throws IOException;

    default void zzB(zzak zzakVar) {
    }
}
