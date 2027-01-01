package com.google.android.gms.ads.nonagon.signalgeneration;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.util.zzbs;
import com.google.android.gms.internal.ads.zzbbo;
import com.google.android.gms.internal.ads.zzbbp;
import com.google.android.gms.internal.ads.zzbji;
import com.google.android.gms.internal.ads.zzbjr;
import com.google.android.gms.internal.ads.zzbkw;
import com.google.android.gms.internal.ads.zzbll;
import com.google.android.gms.internal.ads.zzblx;
import com.google.android.gms.internal.ads.zzcau;
import com.google.android.gms.internal.ads.zzcax;
import com.google.android.gms.internal.ads.zzcfn;
import com.google.android.gms.internal.ads.zzcfp;
import com.google.android.gms.internal.ads.zzcfu;
import com.google.android.gms.internal.ads.zzcgv;
import com.google.android.gms.internal.ads.zzcoo;
import com.google.android.gms.internal.ads.zzddl;
import com.google.android.gms.internal.ads.zzdkb;
import com.google.android.gms.internal.ads.zzdwi;
import com.google.android.gms.internal.ads.zzeaf;
import com.google.android.gms.internal.ads.zzebb;
import com.google.android.gms.internal.ads.zzfmi;
import com.google.android.gms.internal.ads.zzfmn;
import com.google.android.gms.internal.ads.zzfni;
import com.google.android.gms.internal.ads.zzfrj;
import com.google.android.gms.internal.ads.zzfrt;
import com.google.android.gms.internal.ads.zzfrw;
import com.google.android.gms.internal.ads.zzftx;
import com.google.android.gms.internal.ads.zzgvq;
import com.google.android.gms.internal.ads.zzgwq;
import com.google.android.gms.internal.ads.zzhdn;
import com.google.android.gms.internal.ads.zzhdo;
import com.google.android.gms.internal.ads.zzhdy;
import com.google.android.gms.internal.ads.zzheh;
import com.google.android.gms.internal.ads.zzher;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.dv9;
import defpackage.lp4;
import defpackage.oy1;
import defpackage.vb7;
import defpackage.vy1;
import defpackage.zu5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzap extends zzcfp {
    protected static final List zza = new ArrayList(Arrays.asList("/aclk", "/pcs/click", "/dbm/clk"));
    protected static final List zzb = new ArrayList(Arrays.asList(".doubleclick.net", ".googleadservices.com"));
    protected static final List zzc = new ArrayList(Arrays.asList("/pagead/adview", "/pcs/view", "/pagead/conversion", "/dbm/ad"));
    protected static final List zzd = new ArrayList(Arrays.asList(".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"));
    public static final /* synthetic */ int zze = 0;
    private final List zzB;
    private final List zzC;
    private final List zzD;
    private final List zzE;
    private final zzbkw zzI;
    private final zzj zzJ;
    private final zza zzK;
    private final zzcoo zzf;
    private Context zzg;
    private final zzbbo zzh;
    private final zzfmn zzi;
    private final zzfni zzj;
    private final zzher zzk;
    private final ScheduledExecutorService zzl;

    @Nullable
    private zzcax zzm;
    private final zzebb zzp;
    private final zzftx zzq;
    private final VersionInfoParcel zzy;
    private String zzz;
    private Point zzn = new Point();
    private Point zzo = new Point();
    private final AtomicInteger zzx = new AtomicInteger(0);
    private final AtomicBoolean zzF = new AtomicBoolean(false);
    private final AtomicBoolean zzG = new AtomicBoolean(false);
    private final AtomicInteger zzH = new AtomicInteger(0);
    private final boolean zzr = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzix)).booleanValue();
    private final boolean zzs = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziw)).booleanValue();
    private final boolean zzt = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziz)).booleanValue();
    private final boolean zzu = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziB)).booleanValue();
    private final String zzv = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziA);
    private final String zzw = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziC);
    private final String zzA = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziD);

    public zzap(zzcoo zzcooVar, Context context, zzbbo zzbboVar, zzfni zzfniVar, zzher zzherVar, ScheduledExecutorService scheduledExecutorService, zzebb zzebbVar, zzftx zzftxVar, VersionInfoParcel versionInfoParcel, zzbkw zzbkwVar, zzfmn zzfmnVar, zzj zzjVar, zza zzaVar) {
        List listZzZ;
        this.zzf = zzcooVar;
        this.zzg = context;
        this.zzh = zzbboVar;
        this.zzi = zzfmnVar;
        this.zzj = zzfniVar;
        this.zzk = zzherVar;
        this.zzl = scheduledExecutorService;
        this.zzp = zzebbVar;
        this.zzq = zzftxVar;
        this.zzy = versionInfoParcel;
        this.zzI = zzbkwVar;
        this.zzJ = zzjVar;
        this.zzK = zzaVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziE)).booleanValue()) {
            this.zzB = zzZ((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziF));
            this.zzC = zzZ((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziG));
            this.zzD = zzZ((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziH));
            listZzZ = zzZ((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziI));
        } else {
            this.zzB = zza;
            this.zzC = zzb;
            this.zzD = zzc;
            listZzZ = zzd;
        }
        this.zzE = listZzZ;
    }

    public static final /* synthetic */ Uri zzP(Uri uri, String str) {
        return !TextUtils.isEmpty(str) ? zzY(uri, "nas", str) : uri;
    }

    private final void zzQ(final List list, final lp4 lp4Var, zzcau zzcauVar, boolean z) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziN)).booleanValue()) {
            try {
                zzcauVar.zzf("The updating URL feature is not enabled.");
                return;
            } catch (RemoteException e) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("", e);
                return;
            }
        }
        zzher zzherVar = this.zzk;
        zu5 zu5VarSubmit = zzherVar.submit(new Callable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzad
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzn(list, lp4Var);
            }
        });
        if (zzX()) {
            zu5VarSubmit = zzheh.zzj(zu5VarSubmit, new zzhdo() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzaf
                @Override // com.google.android.gms.internal.ads.zzhdo
                public final /* synthetic */ zu5 zza(Object obj) {
                    return this.zza.zzo((ArrayList) obj);
                }
            }, zzherVar);
        } else {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Asset view map is empty.");
        }
        zzheh.zzs(zu5VarSubmit, new zzz(this, zzcauVar, z), this.zzf.zzb());
    }

    private final void zzR(List list, final lp4 lp4Var, zzcau zzcauVar, boolean z) {
        zu5 zu5VarSubmit;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziN)).booleanValue()) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("The updating URL feature is not enabled.");
            try {
                zzcauVar.zzf("The updating URL feature is not enabled.");
                return;
            } catch (RemoteException e) {
                com.google.android.gms.ads.internal.util.client.zzo.zzg("", e);
                return;
            }
        }
        Iterator it = list.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            if (zzc((Uri) it.next())) {
                i3++;
            }
        }
        if (i3 > 1) {
            String strValueOf = String.valueOf(list);
            int i4 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Multiple google urls found: ".concat(strValueOf));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            final Uri uri = (Uri) it2.next();
            if (zzc(uri)) {
                zzher zzherVar = this.zzk;
                zu5VarSubmit = zzherVar.submit(new Callable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzag
                    @Override // java.util.concurrent.Callable
                    public final /* synthetic */ Object call() {
                        return this.zza.zzp(uri, lp4Var);
                    }
                });
                if (zzX()) {
                    zu5VarSubmit = zzheh.zzj(zu5VarSubmit, new zzhdo() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzah
                        @Override // com.google.android.gms.internal.ads.zzhdo
                        public final /* synthetic */ zu5 zza(Object obj) {
                            return this.zza.zzq((Uri) obj);
                        }
                    }, zzherVar);
                } else {
                    int i5 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzh("Asset view map is empty.");
                }
            } else {
                String strValueOf2 = String.valueOf(uri);
                int i6 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Not a Google URL: ".concat(strValueOf2));
                zu5VarSubmit = zzheh.zza(uri);
            }
            arrayList.add(zu5VarSubmit);
        }
        zzheh.zzs(zzheh.zzm(arrayList), new zzaa(this, zzcauVar, z), this.zzf.zzb());
    }

    private final void zzS() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlp)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzls)).booleanValue()) {
                return;
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlw)).booleanValue() && this.zzF.getAndSet(true)) {
                return;
            }
            zzw();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzT, reason: merged with bridge method [inline-methods] */
    public final void zzw() {
        zzap zzapVar;
        zu5 zu5VarZzc;
        if (((Boolean) zzblx.zze.zze()).booleanValue()) {
            this.zzJ.zza();
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmT)).booleanValue()) {
            zu5VarZzc = zzheh.zzf(new zzhdn() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzai
                @Override // com.google.android.gms.internal.ads.zzhdn
                public final /* synthetic */ zu5 zza() {
                    return this.zza.zzr();
                }
            }, zzcgv.zza);
            zzapVar = this;
        } else {
            try {
                zzapVar = this;
                try {
                    zu5VarZzc = zzapVar.zzV(this.zzg, null, AdFormat.BANNER.name(), null, null, new Bundle()).zza();
                } catch (NullPointerException e) {
                    e = e;
                    zu5VarZzc = zzheh.zzc(e);
                }
            } catch (NullPointerException e2) {
                e = e2;
                zzapVar = this;
            }
        }
        zzheh.zzs(zu5VarZzc, new zzab(zzapVar), zzapVar.zzf.zzb());
    }

    private static boolean zzU(@NonNull Uri uri, List list, List list2) {
        String host = uri.getHost();
        String path = uri.getPath();
        if (host != null && path != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (path.contains((String) it.next())) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (host.endsWith((String) it2.next())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:34:0x008f  */
    private final zzx zzV(Context context, String str, String str2, com.google.android.gms.ads.internal.client.zzr zzrVar, com.google.android.gms.ads.internal.client.zzm zzmVar, Bundle bundle) {
        zzfmi zzfmiVar = new zzfmi();
        if ("REWARDED".equals(str2)) {
            zzfmiVar.zzj().zza(2);
        } else if ("REWARDED_INTERSTITIAL".equals(str2)) {
            zzfmiVar.zzj().zza(3);
        }
        zzw zzwVarZzr = this.zzf.zzr();
        zzddl zzddlVar = new zzddl();
        zzddlVar.zza(context);
        if (str == null) {
            str = HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID;
        }
        zzfmiVar.zzg(str);
        if (zzmVar == null) {
            zzmVar = new com.google.android.gms.ads.internal.client.zzn().zza();
        }
        zzfmiVar.zza(zzmVar);
        if (zzrVar == null) {
            switch (str2) {
                case "NATIVE":
                    zzrVar = com.google.android.gms.ads.internal.client.zzr.zzb();
                    break;
                case "APP_OPEN_AD":
                    zzrVar = com.google.android.gms.ads.internal.client.zzr.zzd();
                    break;
                case "REWARDED":
                case "REWARDED_INTERSTITIAL":
                    zzrVar = com.google.android.gms.ads.internal.client.zzr.zzc();
                    break;
                case "BANNER":
                    zzrVar = new com.google.android.gms.ads.internal.client.zzr(context, AdSize.BANNER);
                    break;
                default:
                    zzrVar = new com.google.android.gms.ads.internal.client.zzr();
                    break;
            }
        }
        zzfmiVar.zzc(zzrVar);
        zzfmiVar.zzu(true);
        zzfmiVar.zzv(bundle);
        zzddlVar.zzb(zzfmiVar.zzB());
        zzwVarZzr.zzc(zzddlVar.zze());
        zzas zzasVar = new zzas();
        zzasVar.zza(str2);
        zzwVarZzr.zzb(new zzat(zzasVar, null));
        new zzdkb();
        return zzwVarZzr.zza();
    }

    private final zu5 zzW(final String str) {
        final zzdwi[] zzdwiVarArr = new zzdwi[1];
        zu5 zu5VarZzb = this.zzj.zzb();
        zzhdo zzhdoVar = new zzhdo() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzan
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzt(zzdwiVarArr, str, (zzdwi) obj);
            }
        };
        zzher zzherVar = this.zzk;
        zu5 zu5VarZzj = zzheh.zzj(zu5VarZzb, zzhdoVar, zzherVar);
        zu5VarZzj.addListener(new Runnable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzae
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzu(zzdwiVarArr);
            }
        }, zzherVar);
        return (zzhdy) zzheh.zzg((zzhdy) zzheh.zzk((zzhdy) zzheh.zzi(zzhdy.zzw(zu5VarZzj), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziO)).intValue(), TimeUnit.MILLISECONDS, this.zzl), zzal.zza, zzherVar), Exception.class, zzam.zza, zzherVar);
    }

    private final boolean zzX() {
        Map map;
        zzcax zzcaxVar = this.zzm;
        return (zzcaxVar == null || (map = zzcaxVar.zzb) == null || map.isEmpty()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Uri zzY(Uri uri, String str, String str2) {
        String string = uri.toString();
        int iIndexOf = string.indexOf("&adurl=");
        if (iIndexOf == -1) {
            iIndexOf = string.indexOf("?adurl=");
        }
        if (iIndexOf == -1) {
            return uri.buildUpon().appendQueryParameter(str, str2).build();
        }
        int i2 = iIndexOf + 1;
        StringBuilder sb = new StringBuilder(string.substring(0, i2));
        dv9.x(sb, str, "=", str2, "&");
        sb.append(string.substring(i2));
        return Uri.parse(sb.toString());
    }

    private static final List zzZ(String str) {
        String[] strArrSplit = TextUtils.split(str, ",");
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArrSplit) {
            if (!zzgwq.zzc(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ zzfrt zzx(zu5 zu5Var, zzcfu zzcfuVar) {
        if (!zzfrw.zza() || !((Boolean) zzbll.zze.zze()).booleanValue()) {
            return null;
        }
        try {
            zzfrt zzfrtVarZzb = ((zzx) zzheh.zzt(zu5Var)).zzb();
            zzfrtVarZzb.zzb(new ArrayList(Collections.singletonList(zzcfuVar.zzb)));
            com.google.android.gms.ads.internal.client.zzm zzmVar = zzcfuVar.zzd;
            zzfrtVarZzb.zzc(zzmVar == null ? "" : zzmVar.zzp);
            zzfrtVarZzb.zzd(zzmVar.zzm);
            return zzfrtVarZzb;
        } catch (ExecutionException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "SignalGeneratorImpl.getConfiguredCriticalUserJourney");
            return null;
        }
    }

    public final /* synthetic */ zzftx zzA() {
        return this.zzq;
    }

    public final /* synthetic */ boolean zzB() {
        return this.zzr;
    }

    public final /* synthetic */ boolean zzC() {
        return this.zzs;
    }

    public final /* synthetic */ boolean zzD() {
        return this.zzt;
    }

    public final /* synthetic */ boolean zzE() {
        return this.zzu;
    }

    public final /* synthetic */ String zzF() {
        return this.zzv;
    }

    public final /* synthetic */ String zzG() {
        return this.zzw;
    }

    public final /* synthetic */ AtomicInteger zzH() {
        return this.zzx;
    }

    public final /* synthetic */ VersionInfoParcel zzI() {
        return this.zzy;
    }

    public final /* synthetic */ String zzJ() {
        return this.zzz;
    }

    public final /* synthetic */ void zzK(String str) {
        this.zzz = str;
    }

    public final /* synthetic */ String zzL() {
        return this.zzA;
    }

    public final /* synthetic */ AtomicBoolean zzM() {
        return this.zzG;
    }

    public final /* synthetic */ AtomicInteger zzN() {
        return this.zzH;
    }

    public final boolean zzb(@NonNull Uri uri) {
        return zzU(uri, this.zzD, this.zzE);
    }

    public final boolean zzc(@NonNull Uri uri) {
        return zzU(uri, this.zzB, this.zzC);
    }

    public final /* synthetic */ zzx zzd(zzcfu zzcfuVar, Bundle bundle) {
        return zzV(this.zzg, zzcfuVar.zza, zzcfuVar.zzb, zzcfuVar.zzc, zzcfuVar.zzd, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:18:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:23:0x00e3  */
    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zze(lp4 lp4Var, final zzcfu zzcfuVar, @Nullable zzcfn zzcfnVar) {
        zu5 zu5VarZzc;
        zu5 zu5Var;
        zzap zzapVar;
        zu5 zu5VarZzc2;
        final Bundle bundle = new Bundle();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue()) {
            bundle.putLong(zzeaf.PUBLIC_API_CALL.zza(), zzcfuVar.zzd.zzz);
            bundle.putLong(zzeaf.DYNAMITE_ENTER.zza(), com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
        }
        this.zzg = (Context) vb7.G(lp4Var);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdq)).booleanValue()) {
            com.google.android.gms.ads.internal.client.zzay.zzc();
        }
        zzfrj zzfrjVarZzn = zzfrj.zzn(this.zzg, 22);
        zzfrjVarZzn.zza();
        if ("UNKNOWN".equals(zzcfuVar.zzb)) {
            List arrayList = new ArrayList();
            zzbji zzbjiVar = zzbjr.zziM;
            if (!((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).isEmpty()) {
                arrayList = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).split(","));
            }
            if (arrayList.contains(zzv.zzc(zzcfuVar.zzd))) {
                zu5 zu5VarZzc3 = zzheh.zzc(new IllegalArgumentException("Unknown format is no longer supported."));
                zzapVar = this;
                zu5Var = zu5VarZzc3;
                zu5VarZzc = zzheh.zzc(new IllegalArgumentException("Unknown format is no longer supported."));
            } else {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmT)).booleanValue()) {
                    zzher zzherVar = zzcgv.zza;
                    zu5 zu5VarSubmit = zzherVar.submit(new Callable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzao
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            return this.zza.zzd(zzcfuVar, bundle);
                        }
                    });
                    try {
                        zu5VarZzc2 = zzheh.zzj(zu5VarSubmit, zzac.zza, zzherVar);
                    } catch (NullPointerException e) {
                        zu5VarZzc2 = zzheh.zzc(e);
                    }
                    zzapVar = this;
                    zu5VarZzc = zu5VarZzc2;
                    zu5Var = zu5VarSubmit;
                } else {
                    zzx zzxVarZzV = zzV(this.zzg, zzcfuVar.zza, zzcfuVar.zzb, zzcfuVar.zzc, zzcfuVar.zzd, bundle);
                    zu5 zu5VarZza = zzheh.zza(zzxVarZzV);
                    try {
                        zu5VarZzc = zzxVarZzV.zza();
                    } catch (NullPointerException e2) {
                        zu5VarZzc = zzheh.zzc(e2);
                    }
                    zu5Var = zu5VarZza;
                    zzapVar = this;
                }
            }
        } else {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmT)).booleanValue()) {
                zzher zzherVar2 = zzcgv.zza;
                zu5 zu5VarSubmit2 = zzherVar2.submit(new Callable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzao
                    @Override // java.util.concurrent.Callable
                    public final /* synthetic */ Object call() {
                        return this.zza.zzd(zzcfuVar, bundle);
                    }
                });
                zu5VarZzc2 = zzheh.zzj(zu5VarSubmit2, zzac.zza, zzherVar2);
                zzapVar = this;
                zu5VarZzc = zu5VarZzc2;
                zu5Var = zu5VarSubmit2;
            } else {
                zzx zzxVarZzV2 = zzV(this.zzg, zzcfuVar.zza, zzcfuVar.zzb, zzcfuVar.zzc, zzcfuVar.zzd, bundle);
                zu5 zu5VarZza2 = zzheh.zza(zzxVarZzV2);
                zu5VarZzc = zzxVarZzV2.zza();
                zu5Var = zu5VarZza2;
                zzapVar = this;
            }
        }
        zzheh.zzs(zu5VarZzc, new zzy(zzapVar, zu5Var, zzcfuVar, zzcfnVar, zzfrjVarZzn), zzapVar.zzf.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzf(lp4 lp4Var) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziN)).booleanValue()) {
            MotionEvent motionEvent = (MotionEvent) vb7.G(lp4Var);
            zzcax zzcaxVar = this.zzm;
            this.zzn = zzbs.zzh(motionEvent, zzcaxVar == null ? null : zzcaxVar.zza);
            if (motionEvent.getAction() == 0) {
                this.zzo = this.zzn;
            }
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            Point point = this.zzn;
            motionEventObtain.setLocation(point.x, point.y);
            this.zzh.zzc(motionEventObtain);
            motionEventObtain.recycle();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzg(List list, lp4 lp4Var, zzcau zzcauVar) {
        zzQ(list, lp4Var, zzcauVar, false);
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzh(List list, lp4 lp4Var, zzcau zzcauVar) {
        zzR(list, lp4Var, zzcauVar, false);
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzi(zzcax zzcaxVar) {
        this.zzm = zzcaxVar;
        this.zzj.zza(1);
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    @SuppressLint({"AddJavascriptInterface"})
    public final void zzj(lp4 lp4Var) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlo)).booleanValue()) {
            zzbji zzbjiVar = zzbjr.zziL;
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
                zzS();
            }
            WebView webView = (WebView) vb7.G(lp4Var);
            if (webView == null) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzf("The webView cannot be null.");
                return;
            }
            zza zzaVar = this.zzK;
            zze zzeVar = new zze(webView, zzaVar, zzcgv.zzf);
            webView.addJavascriptInterface(new TaggingLibraryJsInterface(webView, this.zzh, this.zzp, this.zzq, this.zzi, this.zzJ, zzaVar, zzeVar), "gmaSdk");
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzly)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.zzh().zzn();
            }
            if (((Boolean) zzblx.zzc.zze()).booleanValue()) {
                zzaVar.zza(webView);
                if (((Boolean) zzblx.zzd.zze()).booleanValue()) {
                    zzeVar.zza();
                }
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
                zzS();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzk(List list, lp4 lp4Var, zzcau zzcauVar) {
        zzQ(list, lp4Var, zzcauVar, true);
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final void zzl(List list, lp4 lp4Var, zzcau zzcauVar) {
        zzR(list, lp4Var, zzcauVar, true);
    }

    @Override // com.google.android.gms.internal.ads.zzcfq
    public final lp4 zzm(lp4 lp4Var, lp4 lp4Var2, String str, lp4 lp4Var3) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlC)).booleanValue()) {
            return new vb7(null);
        }
        Context context = (Context) vb7.G(lp4Var);
        vy1 vy1Var = (vy1) vb7.G(lp4Var2);
        oy1 oy1Var = (oy1) vb7.G(lp4Var3);
        zzbkw zzbkwVar = this.zzI;
        zzbkwVar.zza(context, vy1Var, str, oy1Var);
        if (((Boolean) zzblx.zze.zze()).booleanValue()) {
            this.zzJ.zza();
        }
        if (((Boolean) zzblx.zzc.zze()).booleanValue()) {
            this.zzK.zza(null);
        }
        return new vb7(zzbkwVar.zzb());
    }

    public final /* synthetic */ ArrayList zzn(List list, lp4 lp4Var) throws Exception {
        zzbbo zzbboVar = this.zzh;
        String strZzj = zzbboVar.zzb() != null ? zzbboVar.zzb().zzj(this.zzg, (View) vb7.G(lp4Var), null) : "";
        if (TextUtils.isEmpty(strZzj)) {
            throw new Exception("Failed to get view signals.");
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            if (zzb(uri)) {
                arrayList.add(zzY(uri, "ms", strZzj));
            } else {
                String strValueOf = String.valueOf(uri);
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Not a Google URL: ".concat(strValueOf));
                arrayList.add(uri);
            }
        }
        if (arrayList.isEmpty()) {
            throw new Exception("Empty impression URLs result.");
        }
        return arrayList;
    }

    public final /* synthetic */ zu5 zzo(final ArrayList arrayList) {
        return zzheh.zzk(zzW("google.afma.nativeAds.getPublisherCustomRenderedImpressionSignals"), new zzgvq() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzaj
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return this.zza.zzs(arrayList, (String) obj);
            }
        }, this.zzk);
    }

    public final /* synthetic */ Uri zzp(Uri uri, lp4 lp4Var) throws Exception {
        zzfmn zzfmnVar;
        try {
            uri = (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznR)).booleanValue() || (zzfmnVar = this.zzi) == null) ? this.zzh.zzd(uri, this.zzg, (View) vb7.G(lp4Var), null) : zzfmnVar.zza(uri, this.zzg, (View) vb7.G(lp4Var), null);
        } catch (zzbbp e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("", e);
        }
        if (uri.getQueryParameter("ms") != null) {
            return uri;
        }
        throw new Exception("Failed to append spam signals to click url.");
    }

    public final /* synthetic */ zu5 zzq(final Uri uri) {
        return zzheh.zzk(zzW("google.afma.nativeAds.getPublisherCustomRenderedClickSignals"), new zzgvq(this) { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzak
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return zzap.zzP(uri, (String) obj);
            }
        }, this.zzk);
    }

    public final /* synthetic */ zu5 zzr() {
        try {
            return zzV(this.zzg, null, AdFormat.BANNER.name(), null, null, new Bundle()).zza();
        } catch (NullPointerException e) {
            return zzheh.zzc(e);
        }
    }

    public final /* synthetic */ ArrayList zzs(List list, String str) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            if (!zzb(uri) || TextUtils.isEmpty(str)) {
                arrayList.add(uri);
            } else {
                arrayList.add(zzY(uri, "nas", str));
            }
        }
        return arrayList;
    }

    public final /* synthetic */ zu5 zzt(zzdwi[] zzdwiVarArr, String str, zzdwi zzdwiVar) throws JSONException {
        zzdwiVarArr[0] = zzdwiVar;
        Context context = this.zzg;
        zzcax zzcaxVar = this.zzm;
        Map map = zzcaxVar.zzb;
        JSONObject jSONObjectZze = zzbs.zze(context, map, map, zzcaxVar.zza, null);
        JSONObject jSONObjectZzb = zzbs.zzb(this.zzg, this.zzm.zza);
        JSONObject jSONObjectZzc = zzbs.zzc(this.zzm.zza);
        JSONObject jSONObjectZzd = zzbs.zzd(this.zzg, this.zzm.zza);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("asset_view_signal", jSONObjectZze);
        jSONObject.put("ad_view_signal", jSONObjectZzb);
        jSONObject.put("scroll_view_signal", jSONObjectZzc);
        jSONObject.put("lock_screen_signal", jSONObjectZzd);
        if ("google.afma.nativeAds.getPublisherCustomRenderedClickSignals".equals(str)) {
            jSONObject.put("click_signal", zzbs.zzf(null, this.zzg, this.zzo, this.zzn));
        }
        return zzdwiVar.zzc(str, jSONObject);
    }

    public final /* synthetic */ void zzu(zzdwi[] zzdwiVarArr) {
        zzdwi zzdwiVar = zzdwiVarArr[0];
        if (zzdwiVar != null) {
            this.zzj.zzc(zzheh.zza(zzdwiVar));
        }
    }

    public final /* synthetic */ void zzv(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (zzc((Uri) it.next())) {
                this.zzx.getAndIncrement();
                return;
            }
        }
    }

    public final /* synthetic */ Context zzy() {
        return this.zzg;
    }

    public final /* synthetic */ zzebb zzz() {
        return this.zzp;
    }
}
