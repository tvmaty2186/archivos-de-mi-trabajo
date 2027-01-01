package com.google.android.gms.internal.ads;

import android.net.Network;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgda extends zzgco {
    private zzgwr<Integer> zza;
    private zzgwr<Integer> zzb;

    @Nullable
    private zzgcq zzc;

    @Nullable
    private HttpURLConnection zzd;

    public zzgda(zzgwr<Integer> zzgwrVar, zzgwr<Integer> zzgwrVar2, @Nullable zzgcq zzgcqVar) {
        this.zza = zzgwrVar;
        this.zzb = zzgwrVar2;
        this.zzc = zzgcqVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer zzA() {
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer zzB() {
        return -1;
    }

    public static void zzi(@Nullable HttpURLConnection httpURLConnection) {
        zzgcp.zzb();
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        zzi(this.zzd);
    }

    public URLConnection zzf(@NonNull final URL url, final int i2) throws IOException {
        this.zza = new zzgwr() { // from class: com.google.android.gms.internal.ads.zzgcs
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                return Integer.valueOf(i2);
            }
        };
        this.zzc = new zzgcq() { // from class: com.google.android.gms.internal.ads.zzgct
            @Override // com.google.android.gms.internal.ads.zzgcq
            public final /* synthetic */ URLConnection zza() {
                return url.openConnection();
            }
        };
        return zzj();
    }

    public HttpURLConnection zzg(@NonNull final Network network, @NonNull final URL url, final int i2, final int i3) throws IOException {
        this.zza = new zzgwr() { // from class: com.google.android.gms.internal.ads.zzgcu
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                return Integer.valueOf(i2);
            }
        };
        this.zzb = new zzgwr() { // from class: com.google.android.gms.internal.ads.zzgcv
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                return Integer.valueOf(i3);
            }
        };
        this.zzc = new zzgcq() { // from class: com.google.android.gms.internal.ads.zzgcw
            @Override // com.google.android.gms.internal.ads.zzgcq
            public final /* synthetic */ URLConnection zza() {
                return network.openConnection(url);
            }
        };
        return zzj();
    }

    public HttpURLConnection zzh(zzgcq zzgcqVar, final int i2, final int i3) throws IOException {
        this.zza = new zzgwr() { // from class: com.google.android.gms.internal.ads.zzgcx
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                return Integer.valueOf(i2);
            }
        };
        this.zzb = new zzgwr() { // from class: com.google.android.gms.internal.ads.zzgcy
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                return Integer.valueOf(i3);
            }
        };
        this.zzc = zzgcqVar;
        return zzj();
    }

    public HttpURLConnection zzj() throws IOException {
        zzgcp.zza(((Integer) this.zza.zza()).intValue(), ((Integer) this.zzb.zza()).intValue());
        zzgcq zzgcqVar = this.zzc;
        zzgcqVar.getClass();
        HttpURLConnection httpURLConnection = (HttpURLConnection) zzgcqVar.zza();
        this.zzd = httpURLConnection;
        return httpURLConnection;
    }

    public zzgda() {
        this(zzgcz.zza, zzgcr.zza, null);
    }
}
