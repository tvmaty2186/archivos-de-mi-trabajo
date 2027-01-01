package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"HandlerLeak"})
final class zzacj extends Handler implements Runnable {
    final /* synthetic */ zzaco zza;
    private final zzack zzb;
    private final long zzc;

    @Nullable
    private zzacg zzd;

    @Nullable
    private IOException zze;
    private int zzf;

    @Nullable
    private Thread zzg;
    private boolean zzh;
    private volatile boolean zzi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzacj(zzaco zzacoVar, Looper looper, zzack zzackVar, zzacg zzacgVar, int i2, long j) {
        super(looper);
        Objects.requireNonNull(zzacoVar);
        this.zza = zzacoVar;
        this.zzb = zzackVar;
        this.zzd = zzacgVar;
        this.zzc = j;
    }

    private final void zzd() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.zzc;
        zzacg zzacgVar = this.zzd;
        zzacgVar.getClass();
        zzacgVar.zzD(this.zzb, jElapsedRealtime, j, this.zzf);
        this.zze = null;
        zzaco zzacoVar = this.zza;
        zzacj zzacjVarZzi = zzacoVar.zzi();
        zzacjVarZzi.getClass();
        zzacoVar.zzh().execute(zzacjVarZzi);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.zzi) {
            return;
        }
        int i2 = message.what;
        if (i2 == 1) {
            zzd();
            return;
        }
        if (i2 == 4) {
            throw ((Error) message.obj);
        }
        zzaco zzacoVar = this.zza;
        zzacoVar.zzj(null);
        long j = this.zzc;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = jElapsedRealtime - j;
        zzacg zzacgVar = this.zzd;
        zzacgVar.getClass();
        if (this.zzh) {
            zzacgVar.zzB(this.zzb, jElapsedRealtime, j2, false);
            return;
        }
        int i3 = message.what;
        if (i3 == 2) {
            try {
                zzacgVar.zzC(this.zzb, jElapsedRealtime, j2);
                return;
            } catch (RuntimeException e) {
                zzeh.zzf("LoadTask", "Unexpected exception handling load completed", e);
                this.zza.zzk(new zzacn(e));
                return;
            }
        }
        if (i3 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.zze = iOException;
        int i4 = this.zzf + 1;
        this.zzf = i4;
        zzaci zzaciVarZzA = zzacgVar.zzA(this.zzb, jElapsedRealtime, j2, iOException, i4);
        if (zzaciVarZzA.zzb() == 3) {
            zzacoVar.zzk(this.zze);
        } else if (zzaciVarZzA.zzb() != 2) {
            if (zzaciVarZzA.zzb() == 1) {
                this.zzf = 1;
            }
            zzb(zzaciVarZzA.zzc() != C.TIME_UNSET ? zzaciVarZzA.zzc() : Math.min((this.zzf - 1) * 1000, 5000));
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        try {
            synchronized (this) {
                z = this.zzh;
                this.zzg = Thread.currentThread();
            }
            if (!z) {
                zzack zzackVar = this.zzb;
                String simpleName = zzackVar.getClass().getSimpleName();
                StringBuilder sb = new StringBuilder(simpleName.length() + 5);
                sb.append("load:");
                sb.append(simpleName);
                Trace.beginSection(sb.toString());
                try {
                    zzackVar.zzc();
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            synchronized (this) {
                this.zzg = null;
                Thread.interrupted();
            }
            if (this.zzi) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e) {
            if (this.zzi) {
                return;
            }
            obtainMessage(3, e).sendToTarget();
        } catch (Exception e2) {
            if (this.zzi) {
                return;
            }
            zzeh.zzf("LoadTask", "Unexpected exception loading stream", e2);
            obtainMessage(3, new zzacn(e2)).sendToTarget();
        } catch (OutOfMemoryError e3) {
            if (this.zzi) {
                return;
            }
            zzeh.zzf("LoadTask", "OutOfMemory error loading stream", e3);
            obtainMessage(3, new zzacn(e3)).sendToTarget();
        } catch (Error e4) {
            if (!this.zzi) {
                zzeh.zzf("LoadTask", "Unexpected error loading stream", e4);
                obtainMessage(4, e4).sendToTarget();
            }
            throw e4;
        }
    }

    public final void zza(int i2) throws IOException {
        IOException iOException = this.zze;
        if (iOException != null && this.zzf > i2) {
            throw iOException;
        }
    }

    public final void zzb(long j) {
        zzaco zzacoVar = this.zza;
        zzgvz.zzh(zzacoVar.zzi() == null);
        zzacoVar.zzj(this);
        if (j > 0) {
            sendEmptyMessageDelayed(1, j);
        } else {
            zzd();
        }
    }

    public final void zzc(boolean z) {
        this.zzi = z;
        this.zze = null;
        if (hasMessages(1)) {
            this.zzh = true;
            removeMessages(1);
            if (!z) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                try {
                    this.zzh = true;
                    this.zzb.zzb();
                    Thread thread = this.zzg;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z) {
            this.zza.zzj(null);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            zzacg zzacgVar = this.zzd;
            zzacgVar.getClass();
            zzacgVar.zzB(this.zzb, jElapsedRealtime, jElapsedRealtime - this.zzc, true);
            this.zzd = null;
        }
    }
}
