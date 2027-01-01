package com.google.ads.interactivemedia.v3.impl;

import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.api.AdSlot;
import com.google.ads.interactivemedia.v3.internal.zzpg;
import com.google.ads.interactivemedia.v3.internal.zzpl;
import com.google.ads.interactivemedia.v3.internal.zzps;
import com.google.ads.interactivemedia.v3.internal.zzsn;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class zzr implements AdSlot {
    protected int zza;
    protected int zzb;
    private double zzc;
    private zzpl zzd;

    @Nullable
    private String zze;

    public zzr() {
        this.zzd = zzpl.zzf();
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdSlot
    @Nullable
    public final ViewGroup getContainer() {
        return (ViewGroup) this.zzd.zzd();
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdSlot
    public final int getHeight() {
        return this.zzb;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdSlot
    public final int getWidth() {
        return this.zza;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdSlot
    public final boolean isFilled() {
        return ((Boolean) this.zzd.zze(new zzpg() { // from class: com.google.ads.interactivemedia.v3.impl.zzq
            @Override // com.google.ads.interactivemedia.v3.internal.zzpg
            public final /* synthetic */ Object apply(Object obj) {
                return this.zza.zzj((ViewGroup) obj);
            }
        }).zzc(Boolean.FALSE)).booleanValue();
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdSlot
    public final void setContainer(ViewGroup viewGroup) {
        this.zzd = zzpl.zzg(viewGroup);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdSlot
    public final void setSize(int i2, int i3) {
        this.zza = i2;
        this.zzb = i3;
    }

    public int zza() {
        return (int) (((double) this.zza) * this.zzc);
    }

    public final int zzb() {
        if (!this.zzd.zza()) {
            return 0;
        }
        ViewGroup viewGroup = (ViewGroup) this.zzd.zzb();
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        return (layoutParams == null || layoutParams.width != -2) ? viewGroup.getWidth() : zza();
    }

    public final int zzc(double d) {
        return (int) (zzi(d) * ((double) zza()));
    }

    public int zzd() {
        return (int) (((double) this.zzb) * this.zzc);
    }

    public final int zze() {
        if (!this.zzd.zza()) {
            return 0;
        }
        ViewGroup viewGroup = (ViewGroup) this.zzd.zzb();
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        return (layoutParams == null || layoutParams.height != -2) ? viewGroup.getHeight() : zzd();
    }

    public final int zzf(double d) {
        return (int) (zzi(d) * ((double) zzd()));
    }

    public final void zzg(String str) {
        this.zze = str;
    }

    public final void zzh(double d) {
        this.zzc = d;
    }

    public final double zzi(double d) {
        double dMin = Math.min(zzb() / ((double) zza()), ((double) zze()) / ((double) zzd()));
        int i2 = zzsn.zza;
        double d2 = 1.0d - d;
        double d3 = d + 1.0d;
        if (d2 <= d3) {
            return Math.min(Math.max(dMin, d2), d3);
        }
        zg0.p(zzps.zzc("min (%s) must be less than or equal to max (%s)", Double.valueOf(d2), Double.valueOf(d3)));
        return 0.0d;
    }

    public final /* synthetic */ Boolean zzj(ViewGroup viewGroup) {
        return Boolean.valueOf(viewGroup.findViewWithTag(this.zze) != null);
    }

    public zzr(ViewGroup viewGroup) {
        this.zzd = zzpl.zzg(viewGroup);
    }
}
