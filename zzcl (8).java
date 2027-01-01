package com.google.ads.interactivemedia.v3.impl;

import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.FriendlyObstruction;
import com.google.ads.interactivemedia.v3.impl.data.ObstructionListData;
import com.google.ads.interactivemedia.v3.internal.zzfe;
import com.google.ads.interactivemedia.v3.internal.zzff;
import com.tapjoy.TJAdUnitConstants;
import defpackage.ij6;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzcl implements zzcu {
    private final zzbz zza;
    private final WebView zzb;
    private final zzfe zzc;
    private final View zzd;

    @Nullable
    private String zze;

    @Nullable
    private com.google.ads.interactivemedia.omid.library.adsession.zza zzi;
    private boolean zzg = false;

    @Nullable
    private String zzh = null;
    private final Set zzf = new HashSet();

    private zzcl(zzbz zzbzVar, WebView webView, zzfe zzfeVar, View view, zzff zzffVar) {
        this.zza = zzbzVar;
        this.zzb = webView;
        this.zzc = zzfeVar;
        this.zzd = view;
    }

    public static zzcl zzc(zzbz zzbzVar, WebView webView, zzfe zzfeVar, View view, Set set) {
        zzcl zzclVar = new zzcl(zzbzVar, webView, zzfeVar, view, new zzff());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            zzclVar.zzi((FriendlyObstruction) it.next());
        }
        return zzclVar;
    }

    private final void zzi(FriendlyObstruction friendlyObstruction) {
        Set set = this.zzf;
        if (set.contains(friendlyObstruction)) {
            return;
        }
        set.add(friendlyObstruction);
        com.google.ads.interactivemedia.omid.library.adsession.zza zzaVar = this.zzi;
        if (zzaVar != null) {
            zzaVar.zzd(friendlyObstruction.getView(), friendlyObstruction.getPurpose().getOmidPurpose(), friendlyObstruction.getDetailedReason());
            zzj(Arrays.asList(friendlyObstruction));
        }
    }

    private final void zzj(List list) {
        ObstructionListData obstructionListDataBuild;
        if (list == null) {
            obstructionListDataBuild = null;
        } else if (list.isEmpty()) {
            return;
        } else {
            obstructionListDataBuild = ObstructionListData.builder().friendlyObstructions(list).build();
        }
        this.zza.zzj(new JavaScriptMessage(JavaScriptMessage.MsgChannel.omid, JavaScriptMessage.MsgType.registerFriendlyObstructions, this.zze, obstructionListDataBuild, null));
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent.AdErrorListener
    public final void onAdError(AdErrorEvent adErrorEvent) {
        com.google.ads.interactivemedia.omid.library.adsession.zza zzaVar;
        if (!this.zzc.zzc() || (zzaVar = this.zzi) == null) {
            return;
        }
        zzaVar.zzc();
        this.zzi = null;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdEvent.AdEventListener
    public final void onAdEvent(AdEvent adEvent) {
        View view;
        zzfe zzfeVar = this.zzc;
        if (zzfeVar.zzc()) {
            AdEvent.AdEventType adEventType = AdEvent.AdEventType.ALL_ADS_COMPLETED;
            int iOrdinal = adEvent.getType().ordinal();
            if (iOrdinal == 3 || iOrdinal == 15) {
                zzh();
                return;
            }
            if (iOrdinal == 16 && zzfeVar.zzc() && this.zzi == null && (view = this.zzd) != null) {
                com.google.ads.interactivemedia.omid.library.adsession.zzf zzfVar = com.google.ads.interactivemedia.omid.library.adsession.zzf.DEFINED_BY_JAVASCRIPT;
                com.google.ads.interactivemedia.omid.library.adsession.zzh zzhVar = com.google.ads.interactivemedia.omid.library.adsession.zzh.DEFINED_BY_JAVASCRIPT;
                com.google.ads.interactivemedia.omid.library.adsession.zzk zzkVar = com.google.ads.interactivemedia.omid.library.adsession.zzk.JAVASCRIPT;
                com.google.ads.interactivemedia.omid.library.adsession.zzb zzbVarZza = com.google.ads.interactivemedia.omid.library.adsession.zzb.zza(zzfVar, zzhVar, zzkVar, zzkVar, true);
                WebView webView = this.zzb;
                com.google.ads.interactivemedia.omid.library.adsession.zzl zzlVarZza = zzff.zza("Google1", "3.38.0");
                String str = this.zzh;
                String str2 = true != this.zzg ? TJAdUnitConstants.String.FALSE : "true";
                com.google.ads.interactivemedia.omid.library.adsession.zza zzaVarZzf = com.google.ads.interactivemedia.omid.library.adsession.zza.zzf(zzbVarZza, com.google.ads.interactivemedia.omid.library.adsession.zzc.zza(zzlVarZza, webView, str, ij6.q(new StringBuilder(str2.length() + 7), "{ssai:", str2, "}")));
                zzaVarZzf.zzb(view);
                Set<FriendlyObstruction> set = this.zzf;
                for (FriendlyObstruction friendlyObstruction : set) {
                    zzaVarZzf.zzd(friendlyObstruction.getView(), friendlyObstruction.getPurpose().getOmidPurpose(), friendlyObstruction.getDetailedReason());
                }
                zzj(new ArrayList(set));
                zzaVarZzf.zza();
                this.zzi = zzaVarZzf;
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzaz
    public final void zza(FriendlyObstruction friendlyObstruction) {
        zzi(friendlyObstruction);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzaz
    public final void zzb() {
        this.zzf.clear();
        com.google.ads.interactivemedia.omid.library.adsession.zza zzaVar = this.zzi;
        if (zzaVar == null) {
            return;
        }
        zzaVar.zze();
        zzj(null);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzcu
    public final void zzd(String str) {
        this.zzh = str;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzcu
    public final void zze(boolean z) {
        this.zzg = true;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzcu
    public final void zzf(String str) {
        this.zze = str;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzcu
    public final void zzg() {
        zzh();
    }

    public final boolean zzh() {
        com.google.ads.interactivemedia.omid.library.adsession.zza zzaVar;
        if (!this.zzc.zzc() || (zzaVar = this.zzi) == null) {
            return false;
        }
        zzaVar.zzc();
        this.zzi = null;
        return true;
    }
}
