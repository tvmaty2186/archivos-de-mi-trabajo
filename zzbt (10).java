package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration;
import defpackage.do3;
import defpackage.dv9;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbt implements ImaSdkSettings {
    private String zza;
    private String zzb;
    private String zzc;
    private int zzd = 4;
    private boolean zze = true;
    private boolean zzf = false;
    private transient String zzg = "en";
    private transient boolean zzh;
    private String zzi;
    private TestingConfiguration zzj;
    private Map zzk;

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final boolean doesRestrictToCustomPlayer() {
        return this.zzh;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final boolean getAutoPlayAdBreaks() {
        return this.zze;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final Map<String, String> getFeatureFlags() {
        return this.zzk;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final String getLanguage() {
        return this.zzg;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final int getMaxRedirects() {
        return this.zzd;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final String getPlayerType() {
        return this.zzb;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final String getPlayerVersion() {
        return this.zzc;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final String getPpid() {
        return this.zza;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final String getSessionId() {
        return this.zzi;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final TestingConfiguration getTestingConfig() {
        return this.zzj;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final boolean isDebugMode() {
        return this.zzf;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final void setAutoPlayAdBreaks(boolean z) {
        this.zze = z;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final void setDebugMode(boolean z) {
        this.zzf = z;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final void setFeatureFlags(Map<String, String> map) {
        this.zzk = map;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final void setLanguage(String str) {
        this.zzg = str;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final void setMaxRedirects(int i2) {
        this.zzd = i2;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final void setPlayerType(String str) {
        this.zzb = str;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final void setPlayerVersion(String str) {
        this.zzc = str;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final void setPpid(String str) {
        this.zza = str;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final void setRestrictToCustomPlayer(boolean z) {
        this.zzh = z;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final void setSessionId(String str) {
        this.zzi = str;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final void setTestingConfig(TestingConfiguration testingConfiguration) {
        this.zzj = testingConfiguration;
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkSettings
    public final String toString() {
        String str = this.zza;
        int i2 = this.zzd;
        String str2 = this.zzb;
        String str3 = this.zzc;
        String str4 = this.zzg;
        boolean z = this.zzh;
        boolean z2 = this.zze;
        String str5 = this.zzi;
        int length = String.valueOf(str).length();
        int length2 = String.valueOf(i2).length();
        int length3 = String.valueOf(str2).length();
        int length4 = String.valueOf(str3).length();
        int length5 = String.valueOf(str4).length();
        int length6 = String.valueOf(z).length();
        StringBuilder sb = new StringBuilder(length + 36 + length2 + 13 + length3 + 16 + length4 + 11 + length5 + 19 + length6 + 19 + String.valueOf(z2).length() + 12 + String.valueOf(str5).length() + 1);
        do3.p(i2, "ImaSdkSettings [ppid=", str, ", numRedirects=", sb);
        dv9.x(sb, ", playerType=", str2, ", playerVersion=", str3);
        sb.append(", language=");
        sb.append(str4);
        sb.append(", restrictToCustom=");
        sb.append(z);
        sb.append(", autoPlayAdBreaks=");
        sb.append(z2);
        sb.append(", sessionId=");
        sb.append(str5);
        sb.append("]");
        return sb.toString();
    }
}
