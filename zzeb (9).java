package com.google.ads.interactivemedia.v3.internal;

import com.google.ads.interactivemedia.v3.impl.data.JavaScriptNativeBridgeUriComponent;
import com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.j2b;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzeb extends zzev {
    private final JavaScriptNativeBridgeUriComponent zza;
    private final TestingConfiguration zzb;
    private final com.google.ads.interactivemedia.v3.impl.zzbv zzc;
    private final zzafx zzd;
    private final ExecutorService zze;

    public zzeb(JavaScriptNativeBridgeUriComponent javaScriptNativeBridgeUriComponent, TestingConfiguration testingConfiguration, com.google.ads.interactivemedia.v3.impl.zzbv zzbvVar, zzafx zzafxVar, ExecutorService executorService) {
        this.zza = javaScriptNativeBridgeUriComponent;
        this.zzb = testingConfiguration;
        this.zzc = zzbvVar;
        if (zzafxVar == null) {
            j2b.o("Null latencyEventsBuilder");
            throw null;
        }
        this.zzd = zzafxVar;
        if (executorService != null) {
            this.zze = executorService;
        } else {
            j2b.o("Null executorService");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        TestingConfiguration testingConfiguration;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzev) {
            zzev zzevVar = (zzev) obj;
            if (this.zza.equals(zzevVar.zza()) && ((testingConfiguration = this.zzb) != null ? testingConfiguration.equals(zzevVar.zzb()) : zzevVar.zzb() == null) && this.zzc.equals(zzevVar.zzc()) && this.zzd.equals(zzevVar.zzd()) && this.zze.equals(zzevVar.zze())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        TestingConfiguration testingConfiguration = this.zzb;
        return this.zze.hashCode() ^ (((((((iHashCode * 1000003) ^ (testingConfiguration == null ? 0 : testingConfiguration.hashCode())) * 1000003) ^ this.zzc.hashCode()) * 1000003) ^ this.zzd.hashCode()) * 1000003);
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        ExecutorService executorService = this.zze;
        zzafx zzafxVar = this.zzd;
        com.google.ads.interactivemedia.v3.impl.zzbv zzbvVar = this.zzc;
        String strValueOf = String.valueOf(this.zzb);
        String string2 = zzbvVar.toString();
        String string3 = zzafxVar.toString();
        String string4 = executorService.toString();
        int length2 = strValueOf.length();
        int length3 = string2.length();
        StringBuilder sb = new StringBuilder(length + 70 + length2 + 18 + length3 + 23 + string3.length() + 18 + string4.length() + 1);
        dv9.x(sb, "JsComponent{javaScriptNativeBridgeUriComponent=", string, ", testingConfiguration=", strValueOf);
        dv9.x(sb, ", jsMessageRouter=", string2, ", latencyEventsBuilder=", string3);
        return ij6.q(sb, ", executorService=", string4, "}");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzev
    public final JavaScriptNativeBridgeUriComponent zza() {
        return this.zza;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzev
    public final TestingConfiguration zzb() {
        return this.zzb;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzev
    public final com.google.ads.interactivemedia.v3.impl.zzbv zzc() {
        return this.zzc;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzev
    public final zzafx zzd() {
        return this.zzd;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzev
    public final ExecutorService zze() {
        return this.zze;
    }
}
