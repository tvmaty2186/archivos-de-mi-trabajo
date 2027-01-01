package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfmi {
    private com.google.android.gms.ads.internal.client.zzm zza;
    private com.google.android.gms.ads.internal.client.zzr zzb;
    private String zzc;

    @Nullable
    private com.google.android.gms.ads.internal.client.zzfw zzd;
    private boolean zze;
    private ArrayList zzf;
    private ArrayList zzg;

    @Nullable
    private zzbmv zzh;
    private com.google.android.gms.ads.internal.client.zzx zzi;
    private AdManagerAdViewOptions zzj;
    private PublisherAdViewOptions zzk;

    @Nullable
    private com.google.android.gms.ads.internal.client.zzcl zzl;

    @Nullable
    private zzbtf zzn;

    @Nullable
    private zzeun zzr;
    private Bundle zzt;

    @Nullable
    private JSONArray zzw;

    @Nullable
    private com.google.android.gms.ads.internal.client.zzcp zzx;
    private int zzm = 1;
    private final zzflw zzo = new zzflw();
    private boolean zzp = false;
    private boolean zzq = false;
    private boolean zzs = false;
    private final AtomicLong zzu = new AtomicLong();
    private boolean zzv = false;

    public final zzfmi zzA(zzfmj zzfmjVar) {
        this.zzo.zza(zzfmjVar.zzp.zza);
        this.zza = zzfmjVar.zzd;
        this.zzb = zzfmjVar.zzf;
        this.zzx = zzfmjVar.zzx;
        this.zzc = zzfmjVar.zzg;
        this.zzd = zzfmjVar.zza;
        this.zzf = zzfmjVar.zzh;
        this.zzg = zzfmjVar.zzi;
        this.zzh = zzfmjVar.zzj;
        this.zzi = zzfmjVar.zzk;
        zzs(zzfmjVar.zzm);
        zzr(zzfmjVar.zzn);
        this.zzp = zzfmjVar.zzq;
        this.zzq = zzfmjVar.zzr;
        this.zzr = zzfmjVar.zzc;
        this.zzs = zzfmjVar.zzs;
        this.zzt = zzfmjVar.zzt;
        this.zzu.set(zzfmjVar.zzu.get());
        this.zzv = zzfmjVar.zzv;
        this.zzw = zzfmjVar.zzw;
        return this;
    }

    public final zzfmj zzB() {
        Preconditions.checkNotNull(this.zzc, "ad unit must not be null");
        Preconditions.checkNotNull(this.zzb, "ad size must not be null");
        Preconditions.checkNotNull(this.zza, "ad request must not be null");
        return new zzfmj(this, null);
    }

    public final boolean zzC() {
        return this.zzp;
    }

    public final boolean zzD() {
        return this.zzq;
    }

    public final /* synthetic */ com.google.android.gms.ads.internal.client.zzm zzE() {
        return this.zza;
    }

    public final /* synthetic */ com.google.android.gms.ads.internal.client.zzr zzF() {
        return this.zzb;
    }

    public final /* synthetic */ String zzG() {
        return this.zzc;
    }

    public final /* synthetic */ com.google.android.gms.ads.internal.client.zzfw zzH() {
        return this.zzd;
    }

    public final /* synthetic */ boolean zzI() {
        return this.zze;
    }

    public final /* synthetic */ ArrayList zzJ() {
        return this.zzf;
    }

    public final /* synthetic */ ArrayList zzK() {
        return this.zzg;
    }

    public final /* synthetic */ zzbmv zzL() {
        return this.zzh;
    }

    public final /* synthetic */ com.google.android.gms.ads.internal.client.zzx zzM() {
        return this.zzi;
    }

    public final /* synthetic */ AdManagerAdViewOptions zzN() {
        return this.zzj;
    }

    public final /* synthetic */ PublisherAdViewOptions zzO() {
        return this.zzk;
    }

    public final /* synthetic */ com.google.android.gms.ads.internal.client.zzcl zzP() {
        return this.zzl;
    }

    public final /* synthetic */ int zzQ() {
        return this.zzm;
    }

    public final /* synthetic */ zzbtf zzR() {
        return this.zzn;
    }

    public final /* synthetic */ zzflw zzS() {
        return this.zzo;
    }

    public final /* synthetic */ boolean zzT() {
        return this.zzp;
    }

    public final /* synthetic */ boolean zzU() {
        return this.zzq;
    }

    public final /* synthetic */ zzeun zzV() {
        return this.zzr;
    }

    public final /* synthetic */ boolean zzW() {
        return this.zzs;
    }

    public final /* synthetic */ Bundle zzX() {
        return this.zzt;
    }

    public final /* synthetic */ AtomicLong zzY() {
        return this.zzu;
    }

    public final /* synthetic */ boolean zzZ() {
        return this.zzv;
    }

    public final zzfmi zza(com.google.android.gms.ads.internal.client.zzm zzmVar) {
        this.zza = zzmVar;
        return this;
    }

    public final /* synthetic */ JSONArray zzaa() {
        return this.zzw;
    }

    public final zzfmi zzab(@Nullable com.google.android.gms.ads.internal.client.zzcp zzcpVar) {
        this.zzx = zzcpVar;
        return this;
    }

    public final /* synthetic */ com.google.android.gms.ads.internal.client.zzcp zzac() {
        return this.zzx;
    }

    public final com.google.android.gms.ads.internal.client.zzm zzb() {
        return this.zza;
    }

    public final zzfmi zzc(com.google.android.gms.ads.internal.client.zzr zzrVar) {
        this.zzb = zzrVar;
        return this;
    }

    public final zzfmi zzd(boolean z) {
        this.zzp = z;
        return this;
    }

    public final zzfmi zze(boolean z) {
        this.zzq = z;
        return this;
    }

    public final com.google.android.gms.ads.internal.client.zzr zzf() {
        return this.zzb;
    }

    public final zzfmi zzg(String str) {
        this.zzc = str;
        return this;
    }

    public final String zzh() {
        return this.zzc;
    }

    public final zzfmi zzi(@Nullable com.google.android.gms.ads.internal.client.zzfw zzfwVar) {
        this.zzd = zzfwVar;
        return this;
    }

    public final zzflw zzj() {
        return this.zzo;
    }

    public final zzfmi zzk(boolean z) {
        this.zze = z;
        return this;
    }

    public final zzfmi zzl(int i2) {
        this.zzm = i2;
        return this;
    }

    public final zzfmi zzm(ArrayList arrayList) {
        this.zzf = arrayList;
        return this;
    }

    public final zzfmi zzn(ArrayList arrayList) {
        this.zzg = arrayList;
        return this;
    }

    public final zzfmi zzo(@Nullable zzbmv zzbmvVar) {
        this.zzh = zzbmvVar;
        return this;
    }

    public final zzfmi zzp(com.google.android.gms.ads.internal.client.zzx zzxVar) {
        this.zzi = zzxVar;
        return this;
    }

    public final zzfmi zzq(@Nullable zzbtf zzbtfVar) {
        this.zzn = zzbtfVar;
        this.zzd = new com.google.android.gms.ads.internal.client.zzfw(false, true, false);
        return this;
    }

    public final zzfmi zzr(PublisherAdViewOptions publisherAdViewOptions) {
        this.zzk = publisherAdViewOptions;
        if (publisherAdViewOptions != null) {
            this.zze = publisherAdViewOptions.zza();
            this.zzl = publisherAdViewOptions.zzb();
        }
        return this;
    }

    public final zzfmi zzs(AdManagerAdViewOptions adManagerAdViewOptions) {
        this.zzj = adManagerAdViewOptions;
        if (adManagerAdViewOptions != null) {
            this.zze = adManagerAdViewOptions.getManualImpressionsEnabled();
        }
        return this;
    }

    public final zzfmi zzt(@Nullable zzeun zzeunVar) {
        this.zzr = zzeunVar;
        return this;
    }

    public final zzfmi zzu(boolean z) {
        this.zzs = true;
        return this;
    }

    public final zzfmi zzv(Bundle bundle) {
        this.zzt = bundle;
        return this;
    }

    public final long zzw() {
        return this.zzu.get();
    }

    public final zzfmi zzx(long j) {
        this.zzu.set(j);
        return this;
    }

    public final zzfmi zzy(boolean z) {
        this.zzv = true;
        return this;
    }

    public final zzfmi zzz(@Nullable JSONArray jSONArray) {
        this.zzw = jSONArray;
        return this;
    }
}
