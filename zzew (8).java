package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import com.google.ads.interactivemedia.v3.impl.JavaScriptMessage;
import com.google.ads.interactivemedia.v3.impl.data.JavaScriptNativeBridgeUriComponent;
import com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzew {
    protected ArrayList zza;

    public zzew() {
        this.zza = new ArrayList();
        this.zza = new ArrayList();
    }

    private static final zzev zzc(Context context, JavaScriptNativeBridgeUriComponent javaScriptNativeBridgeUriComponent, TestingConfiguration testingConfiguration, ExecutorService executorService) {
        zzafx zzafxVarZzb = zzafy.zzb();
        com.google.ads.interactivemedia.v3.impl.zzbv zzbvVarZza = com.google.ads.interactivemedia.v3.impl.zzbv.zza(context.getApplicationContext(), testingConfiguration, javaScriptNativeBridgeUriComponent, zzafxVarZzb, executorService);
        zzbvVarZza.zzg(Marker.ANY_MARKER, JavaScriptMessage.MsgChannel.log, new zzfb());
        return new zzeb(javaScriptNativeBridgeUriComponent, testingConfiguration, zzbvVarZza, zzafxVarZzb, executorService);
    }

    private static final boolean zzd(JavaScriptNativeBridgeUriComponent javaScriptNativeBridgeUriComponent, TestingConfiguration testingConfiguration, zzev zzevVar) {
        return Objects.equals(zzevVar.zza(), javaScriptNativeBridgeUriComponent) && Objects.equals(zzevVar.zzb(), testingConfiguration);
    }

    public final void zza(Context context, JavaScriptNativeBridgeUriComponent javaScriptNativeBridgeUriComponent, TestingConfiguration testingConfiguration, ExecutorService executorService) {
        if (!this.zza.isEmpty()) {
            if (zzd(javaScriptNativeBridgeUriComponent, testingConfiguration, (zzev) this.zza.get(0))) {
                return;
            } else {
                this.zza.remove(0);
            }
        }
        this.zza.add(zzc(context, javaScriptNativeBridgeUriComponent, testingConfiguration, executorService));
    }

    public final zzev zzb(Context context, JavaScriptNativeBridgeUriComponent javaScriptNativeBridgeUriComponent, TestingConfiguration testingConfiguration, ExecutorService executorService) {
        if (this.zza.isEmpty()) {
            return zzc(context, javaScriptNativeBridgeUriComponent, testingConfiguration, executorService);
        }
        zzev zzevVar = (zzev) this.zza.remove(0);
        return !zzd(javaScriptNativeBridgeUriComponent, testingConfiguration, zzevVar) ? zzc(context, javaScriptNativeBridgeUriComponent, testingConfiguration, executorService) : zzevVar;
    }
}
