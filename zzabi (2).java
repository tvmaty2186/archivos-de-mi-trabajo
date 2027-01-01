package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Display;
import android.view.WindowManager;
import android.view.accessibility.CaptioningManager;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzabi extends zzabo implements zznj {
    public static final /* synthetic */ int zzb = 0;
    private static final zzhav zzc = zzhav.zzc(zzaar.zza);

    @Nullable
    public final Context zza;
    private zzaaw zzd;
    private zzaaw zze;

    @Nullable
    private volatile Thread zzf;

    @Nullable
    private zzacx zzg;
    private zzd zzh;
    private Boolean zzi;
    private final zzaad zzj;

    public zzabi(Context context) {
        zzaad zzaadVar = new zzaad(10000, 25000, 25000, 0.7f);
        zzaaw zzaawVar = zzaaw.zzJ;
        byte[] bArr = null;
        this.zza = context != null ? context.getApplicationContext() : null;
        this.zzj = zzaadVar;
        if (zzaawVar == null) {
            zzaav zzaavVar = new zzaav(zzaawVar, bArr);
            zzaavVar.zzx((zzbl) zzaawVar);
            zzaawVar = new zzaaw(zzaavVar, bArr);
        }
        this.zzd = zzaawVar;
        this.zze = zzaawVar;
        this.zzh = zzd.zza;
        if (zzaawVar.zzU && context == null) {
            zzeh.zzc("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    private static void zzA(zzabn zzabnVar, zzaaw zzaawVar, zzabj[] zzabjVarArr) {
        for (int i2 = 0; i2 < 2; i2++) {
            int iZza = zzabnVar.zza(i2);
            if (zzaawVar.zza(i2) || zzaawVar.zzI.contains(Integer.valueOf(iZza))) {
                zzabjVarArr[i2] = null;
            }
        }
    }

    @Nullable
    private static Pair zzB(zzabj[] zzabjVarArr, int i2) {
        for (int i3 = 0; i3 < 2; i3++) {
            zzabj zzabjVar = zzabjVarArr[i3];
            if (zzabjVar != null && zzabjVar.zza.zzc == i2) {
                return Pair.create(zzabjVar, Integer.valueOf(i3));
            }
        }
        return null;
    }

    @Nullable
    private static final Pair zzC(int i2, zzabn zzabnVar, int[][][] iArr, zzaaz zzaazVar, Comparator comparator) {
        RandomAccess randomAccessZzj;
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < 2; i3++) {
            if (i2 == zzabnVar.zza(i3)) {
                zzzx zzzxVarZzb = zzabnVar.zzb(i3);
                for (int i4 = 0; i4 < zzzxVarZzb.zzb; i4++) {
                    zzbg zzbgVarZza = zzzxVarZzb.zza(i4);
                    List listZza = zzaazVar.zza(i3, zzbgVarZza, iArr[i3][i4]);
                    int i5 = zzbgVarZza.zza;
                    boolean[] zArr = new boolean[i5];
                    int i6 = 0;
                    while (i6 < i5) {
                        int i7 = i6 + 1;
                        zzaba zzabaVar = (zzaba) listZza.get(i6);
                        int iZza = zzabaVar.zza();
                        if (!zArr[i6] && iZza != 0) {
                            if (iZza == 1) {
                                randomAccessZzj = zzgzb.zzj(zzabaVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(zzabaVar);
                                for (int i8 = i7; i8 < i5; i8++) {
                                    zzaba zzabaVar2 = (zzaba) listZza.get(i8);
                                    if (zzabaVar2.zza() == 2 && zzabaVar.zzc(zzabaVar2)) {
                                        arrayList2.add(zzabaVar2);
                                        zArr[i8] = true;
                                    }
                                }
                                randomAccessZzj = arrayList2;
                            }
                            arrayList.add(randomAccessZzj);
                        }
                        i6 = i7;
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i9 = 0; i9 < list.size(); i9++) {
            iArr2[i9] = ((zzaba) list.get(i9)).zzc;
        }
        zzaba zzabaVar3 = (zzaba) list.get(0);
        return Pair.create(new zzabj(zzabaVar3.zzb, iArr2, 0), Integer.valueOf(zzabaVar3.zza));
    }

    @Nullable
    public static String zzk(@Nullable String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }

    public static int zzl(zzv zzvVar, @Nullable String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(zzvVar.zzd)) {
            return 4;
        }
        String strZzk = zzk(str);
        String strZzk2 = zzk(zzvVar.zzd);
        if (strZzk2 == null || strZzk == null) {
            return (z && strZzk2 == null) ? 1 : 0;
        }
        if (strZzk2.startsWith(strZzk) || strZzk.startsWith(strZzk2)) {
            return 3;
        }
        String str2 = zzfq.zza;
        return strZzk2.split("-", 2)[0].equals(strZzk.split("-", 2)[0]) ? 2 : 0;
    }

    public static /* synthetic */ int zzo(int i2, int i3) {
        if (i2 == 0 || i2 != i3) {
            return Integer.bitCount(i2 & i3);
        }
        return Integer.MAX_VALUE;
    }

    public static /* synthetic */ int zzp(zzv zzvVar, zzgzb zzgzbVar) {
        for (int i2 = 0; i2 < zzgzbVar.size(); i2++) {
            int i3 = 0;
            while (true) {
                List list = zzvVar.zzc;
                if (i3 < list.size()) {
                    if (((zzx) list.get(i3)).zzb.equals(zzgzbVar.get(i2))) {
                        return i2;
                    }
                    i3++;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    @Nullable
    public static final zzabj zzr(int i2, zzzx zzzxVar, int[][] iArr, zzaaw zzaawVar) throws zzjr {
        int i3 = zzaawVar.zzw.zzb;
        int i4 = 0;
        zzbg zzbgVar = null;
        zzaau zzaauVar = null;
        for (int i5 = 0; i5 < zzzxVar.zzb; i5++) {
            zzbg zzbgVarZza = zzzxVar.zza(i5);
            int[] iArr2 = iArr[i5];
            for (int i6 = 0; i6 < zzbgVarZza.zza; i6++) {
                if (zznk.zzad(iArr2[i6], zzaawVar.zzV)) {
                    zzaau zzaauVar2 = new zzaau(zzbgVarZza.zza(i6), iArr2[i6]);
                    if (zzaauVar == null || zzaauVar2.compareTo(zzaauVar) > 0) {
                        zzbgVar = zzbgVarZza;
                        i4 = i6;
                        zzaauVar = zzaauVar2;
                    }
                }
            }
        }
        if (zzbgVar == null) {
            return null;
        }
        return new zzabj(zzbgVar, new int[]{i4}, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzw, reason: merged with bridge method [inline-methods] */
    public final void zzm() {
        zzacx zzacxVar;
        if (!this.zze.zzU || Build.VERSION.SDK_INT < 32 || (zzacxVar = this.zzg) == null || !zzacxVar.zzb()) {
            return;
        }
        zzu(null);
    }

    private static void zzx(zzabn zzabnVar, zzbl zzblVar, zzabj[] zzabjVarArr) {
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < 2; i2++) {
            zzy(zzabnVar.zzb(i2), zzblVar, map);
        }
        zzy(zzabnVar.zze(), zzblVar, map);
        for (int i3 = 0; i3 < 2; i3++) {
            if (((zzbh) map.get(Integer.valueOf(zzabnVar.zza(i3)))) != null) {
                throw null;
            }
        }
    }

    private static void zzy(zzzx zzzxVar, zzbl zzblVar, Map map) {
        for (int i2 = 0; i2 < zzzxVar.zzb; i2++) {
            if (((zzbh) zzblVar.zzH.get(zzzxVar.zza(i2))) != null) {
                throw null;
            }
        }
    }

    private static void zzz(zzabn zzabnVar, zzaaw zzaawVar, zzabj[] zzabjVarArr) {
        for (int i2 = 0; i2 < 2; i2++) {
            zzzx zzzxVarZzb = zzabnVar.zzb(i2);
            if (zzaawVar.zzb(i2, zzzxVarZzb)) {
                if (zzaawVar.zzc(i2, zzzxVarZzb) != null) {
                    throw null;
                }
                zzabjVarArr[i2] = null;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zznj
    public final void zza(zzni zzniVar) {
        boolean z = this.zze.zzY;
    }

    @Override // com.google.android.gms.internal.ads.zzabr
    public final void zzb(zzabq zzabqVar, zzaca zzacaVar) {
        super.zzb(zzabqVar, zzacaVar);
        this.zze = this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzabr
    public final void zzc(@Nullable zzbl zzblVar) {
        if (zzblVar == null) {
            return;
        }
        if (zzblVar instanceof zzaaw) {
            this.zze = (zzaaw) zzblVar;
            return;
        }
        byte[] bArr = null;
        zzaav zzaavVar = new zzaav(this.zze, bArr);
        zzaavVar.zzx(zzblVar);
        this.zze = new zzaaw(zzaavVar, bArr);
    }

    @Override // com.google.android.gms.internal.ads.zzabr
    public final void zzd() {
        zzacx zzacxVar;
        if (this.zzf != null) {
            zzgvz.zzi(Thread.currentThread().equals(this.zzf), "DefaultTrackSelector is accessed on the wrong thread.");
        }
        if (Build.VERSION.SDK_INT >= 32 && (zzacxVar = this.zzg) != null) {
            zzacxVar.zzg();
            this.zzg = null;
        }
        super.zzd();
    }

    public final zzaaw zze() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzabr
    public final boolean zzf() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzabr
    public final void zzg(zzd zzdVar) {
        if (this.zzh.equals(zzdVar)) {
            return;
        }
        this.zzh = zzdVar;
        zzm();
    }

    public final void zzh(zzaav zzaavVar) {
        zzaaw zzaawVar = new zzaaw(zzaavVar, null);
        boolean zEquals = this.zzd.equals(zzaawVar);
        this.zzd = zzaawVar;
        if (zEquals) {
            return;
        }
        if (zzaawVar.zzU && this.zza == null) {
            zzeh.zzc("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        zzu(zzaawVar);
    }

    @Override // com.google.android.gms.internal.ads.zzabo
    public final Pair zzj(zzabn zzabnVar, int[][][] iArr, final int[] iArr2, zzxt zzxtVar, zzbf zzbfVar) throws zzjr {
        final String str;
        int i2;
        int[] iArr3;
        int length;
        int i3;
        final String languageTag;
        Context context;
        CaptioningManager captioningManager;
        Locale locale;
        final Point point;
        Pair pairZzC;
        Context context2;
        final boolean z;
        Context context3;
        this.zzf = Thread.currentThread();
        if (this.zzi == null && (context3 = this.zza) != null) {
            this.zzi = Boolean.valueOf(zzfq.zzR(context3));
        }
        if (this.zze.zzU && Build.VERSION.SDK_INT >= 32 && this.zzg == null) {
            this.zzg = new zzacx(this.zza, new Runnable() { // from class: com.google.android.gms.internal.ads.zzaas
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzm();
                }
            }, this.zzi);
        }
        zzabj[] zzabjVarArr = new zzabj[2];
        zzx(zzabnVar, this.zze, zzabjVarArr);
        zzz(zzabnVar, this.zze, zzabjVarArr);
        zzA(zzabnVar, this.zze, zzabjVarArr);
        final zzaaw zzaawVar = this.zze;
        Pair pairZzB = zzB(zzabjVarArr, 1);
        if (pairZzB == null) {
            int i4 = 0;
            while (true) {
                if (i4 >= 2) {
                    z = false;
                    break;
                }
                if (zzabnVar.zza(i4) == 2 && zzabnVar.zzb(i4).zzb > 0) {
                    z = true;
                    break;
                }
                i4++;
            }
            pairZzB = zzC(1, zzabnVar, iArr, new zzaaz() { // from class: com.google.android.gms.internal.ads.zzaan
                @Override // com.google.android.gms.internal.ads.zzaaz
                public final /* synthetic */ List zza(int i5, zzbg zzbgVar, int[] iArr4) {
                    final zzabi zzabiVar = this.zza;
                    final zzaaw zzaawVar2 = zzaawVar;
                    zzgwa zzgwaVar = new zzgwa() { // from class: com.google.android.gms.internal.ads.zzaaq
                        @Override // com.google.android.gms.internal.ads.zzgwa
                        public final /* synthetic */ boolean zza(Object obj) {
                            return zzabiVar.zzn(zzaawVar2, (zzv) obj);
                        }
                    };
                    int i6 = iArr2[i5];
                    int i7 = zzgzb.zzd;
                    zzgyy zzgyyVar = new zzgyy();
                    for (int i8 = 0; i8 < zzbgVar.zza; i8++) {
                        zzgyyVar.zzf(new zzaah(i5, zzbgVar, i8, zzaawVar2, iArr4[i8], z, zzgwaVar, i6));
                    }
                    return zzgyyVar.zzi();
                }
            }, zzaai.zza);
            if (pairZzB != null) {
                zzabjVarArr[((Integer) pairZzB.second).intValue()] = (zzabj) pairZzB.first;
            }
        }
        if (pairZzB == null) {
            str = null;
        } else {
            Object obj = pairZzB.first;
            str = ((zzabj) obj).zza.zza(((zzabj) obj).zzb[0]).zzd;
        }
        Pair pairZzB2 = zzB(zzabjVarArr, 2);
        Pair pairZzB3 = zzB(zzabjVarArr, 4);
        if (pairZzB2 == null && pairZzB3 == null) {
            int i5 = zzaawVar.zzw.zzb;
            if (!zzaawVar.zzk || (context2 = this.zza) == null) {
                i2 = 0;
                point = null;
            } else {
                String str2 = zzfq.zza;
                DisplayManager displayManager = (DisplayManager) context2.getSystemService("display");
                Display display = displayManager != null ? displayManager.getDisplay(0) : null;
                if (display == null) {
                    WindowManager windowManager = (WindowManager) context2.getSystemService("window");
                    windowManager.getClass();
                    display = windowManager.getDefaultDisplay();
                }
                if (display.getDisplayId() == 0 && zzfq.zzR(context2)) {
                    String strZzW = Build.VERSION.SDK_INT < 28 ? zzfq.zzW("sys.display-size") : zzfq.zzW("vendor.display-size");
                    if (TextUtils.isEmpty(strZzW)) {
                        i2 = 0;
                    } else {
                        try {
                            i2 = 0;
                            try {
                                String[] strArrSplit = strZzW.trim().split("x", -1);
                                if (strArrSplit.length == 2) {
                                    int i6 = Integer.parseInt(strArrSplit[0]);
                                    int i7 = Integer.parseInt(strArrSplit[1]);
                                    if (i6 > 0 && i7 > 0) {
                                        point = new Point(i6, i7);
                                    }
                                }
                            } catch (NumberFormatException unused) {
                            }
                        } catch (NumberFormatException unused2) {
                            i2 = 0;
                        }
                        zzeh.zze("Util", "Invalid display size: ".concat(String.valueOf(strZzW)));
                    }
                    if ("Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context2.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                        point = new Point(3840, 2160);
                    }
                } else {
                    i2 = 0;
                }
                point = new Point();
                Display.Mode mode = display.getMode();
                point.x = mode.getPhysicalWidth();
                point.y = mode.getPhysicalHeight();
            }
            Pair pairZzC2 = zzC(2, zzabnVar, iArr, new zzaaz() { // from class: com.google.android.gms.internal.ads.zzaam
                /* JADX WARN: Code duplicated, block: B:29:0x004d  */
                @Override // com.google.android.gms.internal.ads.zzaaz
                public final /* synthetic */ List zza(int i8, zzbg zzbgVar, int[] iArr4) {
                    int i9;
                    int i10;
                    int i11;
                    int i12;
                    int i13;
                    int i14;
                    Point point2;
                    zzbg zzbgVar2 = zzbgVar;
                    int i15 = zzabi.zzb;
                    Point point3 = point;
                    int i16 = iArr2[i8];
                    zzaaw zzaawVar2 = zzaawVar;
                    int i17 = point3 != null ? point3.x : zzaawVar2.zzi;
                    int i18 = point3 != null ? point3.y : zzaawVar2.zzj;
                    boolean z2 = zzaawVar2.zzl;
                    if (i17 == Integer.MAX_VALUE) {
                        i9 = -1;
                        i10 = Integer.MAX_VALUE;
                    } else if (i18 == Integer.MAX_VALUE) {
                        i10 = Integer.MAX_VALUE;
                        i9 = -1;
                    } else {
                        int i19 = Integer.MAX_VALUE;
                        for (int i20 = 0; i20 < zzbgVar2.zza; i20++) {
                            zzv zzvVarZza = zzbgVar2.zza(i20);
                            int i21 = zzvVarZza.zzw;
                            if (i21 > 0 && (i12 = zzvVarZza.zzx) > 0) {
                                if (!z2) {
                                    i13 = i18;
                                    i14 = i17;
                                } else if ((i21 > i12) != (i17 > i18)) {
                                    i14 = i18;
                                    i13 = i17;
                                } else {
                                    i13 = i18;
                                    i14 = i17;
                                }
                                int i22 = i21 * i13;
                                int i23 = i12 * i14;
                                if (i22 >= i23) {
                                    String str3 = zzfq.zza;
                                    point2 = new Point(i14, ((i23 + i21) - 1) / i21);
                                } else {
                                    String str4 = zzfq.zza;
                                    point2 = new Point(((i22 + i12) - 1) / i12, i13);
                                }
                                int i24 = i21 * i12;
                                if (i21 >= ((int) (point2.x * 0.98f)) && i12 >= ((int) (point2.y * 0.98f)) && i24 < i19) {
                                    i19 = i24;
                                }
                            }
                        }
                        i9 = -1;
                        i10 = i19;
                    }
                    int i25 = zzgzb.zzd;
                    zzgyy zzgyyVar = new zzgyy();
                    int i26 = 0;
                    while (i26 < zzbgVar2.zza) {
                        int iZzc = zzbgVar2.zza(i26).zzc();
                        if (i10 != Integer.MAX_VALUE) {
                            i11 = i9;
                            boolean z3 = iZzc != i11 && iZzc <= i10;
                            zzgyyVar.zzf(new zzabh(i8, zzbgVar2, i26, zzaawVar2, iArr4[i26], str, i16, z3));
                            i26++;
                            zzbgVar2 = zzbgVar;
                            i9 = i11;
                        } else {
                            i11 = i9;
                        }
                        zzgyyVar.zzf(new zzabh(i8, zzbgVar2, i26, zzaawVar2, iArr4[i26], str, i16, z3));
                        i26++;
                        zzbgVar2 = zzbgVar;
                        i9 = i11;
                    }
                    return zzgyyVar.zzi();
                }
            }, zzaal.zza);
            if (pairZzC2 == null) {
                int i8 = zzaawVar.zzw.zzb;
                pairZzC = zzC(4, zzabnVar, iArr, new zzaaz() { // from class: com.google.android.gms.internal.ads.zzaap
                    @Override // com.google.android.gms.internal.ads.zzaaz
                    public final /* synthetic */ List zza(int i9, zzbg zzbgVar, int[] iArr4) {
                        int i10 = zzabi.zzb;
                        int i11 = zzgzb.zzd;
                        zzgyy zzgyyVar = new zzgyy();
                        for (int i12 = 0; i12 < zzbgVar.zza; i12++) {
                            zzgyyVar.zzf(new zzaat(i9, zzbgVar, i12, zzaawVar, iArr4[i12]));
                        }
                        return zzgyyVar.zzi();
                    }
                }, zzaaj.zza);
            } else {
                pairZzC = null;
            }
            if (pairZzC != null) {
                zzabjVarArr[((Integer) pairZzC.second).intValue()] = (zzabj) pairZzC.first;
            } else if (pairZzC2 != null) {
                zzabjVarArr[((Integer) pairZzC2.second).intValue()] = (zzabj) pairZzC2.first;
            }
        } else {
            i2 = 0;
        }
        if (zzB(zzabjVarArr, 3) == null) {
            int i9 = zzaawVar.zzw.zzb;
            if (!zzaawVar.zzB || (context = this.zza) == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                languageTag = null;
            } else {
                String str3 = zzfq.zza;
                languageTag = locale.toLanguageTag();
            }
            Pair pairZzC3 = zzC(3, zzabnVar, iArr, new zzaaz() { // from class: com.google.android.gms.internal.ads.zzaao
                @Override // com.google.android.gms.internal.ads.zzaaz
                public final /* synthetic */ List zza(int i10, zzbg zzbgVar, int[] iArr4) {
                    int i11 = zzabi.zzb;
                    int i12 = zzgzb.zzd;
                    zzgyy zzgyyVar = new zzgyy();
                    for (int i13 = 0; i13 < zzbgVar.zza; i13++) {
                        zzgyyVar.zzf(new zzaay(i10, zzbgVar, i13, zzaawVar, iArr4[i13], str, languageTag));
                    }
                    return zzgyyVar.zzi();
                }
            }, zzaak.zza);
            if (pairZzC3 != null) {
                zzabjVarArr[((Integer) pairZzC3.second).intValue()] = (zzabj) pairZzC3.first;
            }
        }
        int i10 = zzaawVar.zzw.zzb;
        zzgzk zzgzkVar = new zzgzk();
        for (int i11 = i2; i11 < 2; i11++) {
            zzabj zzabjVar = zzabjVarArr[i11];
            if (zzabjVar != null && !zzaawVar.zza(i11)) {
                zzgzl zzgzlVar = zzaawVar.zzI;
                zzbg zzbgVar = zzabjVar.zza;
                if (!zzgzlVar.contains(Integer.valueOf(zzbgVar.zzc))) {
                    zzgzkVar.zzf(zzbgVar.zzb);
                    int i12 = i2;
                    while (true) {
                        int[] iArr4 = zzabjVar.zzb;
                        if (i12 < iArr4.length) {
                            String str4 = zzbgVar.zza(iArr4[i12]).zzn;
                            if (str4 != null) {
                                zzgzkVar.zzf(str4);
                            }
                            i12++;
                        }
                    }
                }
            }
        }
        zzgzl zzgzlVarZzh = zzgzkVar.zzh();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i13 = i2; i13 < 2; i13++) {
            if (zzabnVar.zza(i13) == 5) {
                zzzx zzzxVarZzb = zzabnVar.zzb(i13);
                for (int i14 = i2; i14 < zzzxVarZzb.zzb; i14++) {
                    zzbg zzbgVarZza = zzzxVarZzb.zza(i14);
                    arrayList.add(zzbgVarZza);
                    int[] iArr5 = (int[]) iArr[i13][i14].clone();
                    for (int i15 = i2; i15 < iArr5.length; i15++) {
                        String str5 = zzbgVarZza.zza(i15).zzn;
                        if (str5 != null && !zzgzlVarZzh.contains(str5)) {
                            iArr5[i15] = 128;
                        }
                    }
                    arrayList2.add(iArr5);
                }
            }
        }
        int i16 = 128;
        zzbg[] zzbgVarArr = new zzbg[arrayList.size()];
        zzfq.zzc(arrayList, zzbgVarArr);
        zzzx zzzxVar = new zzzx(zzbgVarArr);
        int[][] iArr6 = new int[arrayList2.size()][];
        zzfq.zzc(arrayList2, iArr6);
        int i17 = i2;
        while (i17 < 2) {
            if (zzabnVar.zza(i17) == 5) {
                zzabj zzabjVarZzr = zzr(5, zzzxVar, iArr6, zzaawVar);
                zzabjVarArr[i17] = zzabjVarZzr;
                if (zzabjVarZzr == null) {
                    break;
                }
                i3 = i16;
                Arrays.fill(iArr6[zzzxVar.zzb(zzabjVarZzr.zza)], i3);
            } else {
                i3 = i16;
            }
            i17++;
            i16 = i3;
        }
        for (int i18 = i2; i18 < 2; i18++) {
            int iZza = zzabnVar.zza(i18);
            if (iZza != 2 && iZza != 1) {
                if (iZza != 3 && iZza != 4 && iZza != 5 && zzabjVarArr[i18] == null) {
                    zzabjVarArr[i18] = zzr(iZza, zzabnVar.zzb(i18), iArr[i18], zzaawVar);
                }
            }
        }
        zzx(zzabnVar, this.zze, zzabjVarArr);
        zzz(zzabnVar, this.zze, zzabjVarArr);
        zzA(zzabnVar, this.zze, zzabjVarArr);
        zzaad zzaadVar = this.zzj;
        zzaca zzacaVarZzv = zzv();
        zzgzb zzgzbVarZzd = zzaae.zzd(zzabjVarArr);
        zzabk[] zzabkVarArr = new zzabk[2];
        for (int i19 = i2; i19 < 2; i19++) {
            zzabj zzabjVar2 = zzabjVarArr[i19];
            if (zzabjVar2 != null && (length = (iArr3 = zzabjVar2.zzb).length) != 0) {
                zzbg zzbgVar2 = zzabjVar2.zza;
                zzabkVarArr[i19] = length == 1 ? new zzabl(zzbgVar2, iArr3[i2], 0, 0, null) : zzaadVar.zza(zzbgVar2, iArr3, 0, zzacaVarZzv, (zzgzb) zzgzbVarZzd.get(i19));
            }
        }
        zznl[] zznlVarArr = new zznl[2];
        for (int i20 = i2; i20 < 2; i20++) {
            zznlVarArr[i20] = (this.zze.zza(i20) || this.zze.zzI.contains(Integer.valueOf(zzabnVar.zza(i20))) || (zzabnVar.zza(i20) != -2 && zzabkVarArr[i20] == null)) ? null : zznl.zza;
        }
        zzaaw zzaawVar2 = this.zze;
        boolean z2 = zzaawVar2.zzW;
        int i21 = zzaawVar2.zzw.zzb;
        return Pair.create(zznlVarArr, zzabkVarArr);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x004b  */
    /* JADX WARN: Code duplicated, block: B:33:0x004f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final /* synthetic */ boolean zzn(zzaaw zzaawVar, zzv zzvVar) {
        Boolean bool;
        int i2;
        zzacx zzacxVar;
        zzacx zzacxVar2;
        if (!zzaawVar.zzU || (((bool = this.zzi) != null && bool.booleanValue()) || (i2 = zzvVar.zzI) == -1 || i2 <= 2)) {
            return true;
        }
        String str = zzvVar.zzp;
        if (str != null) {
            switch (str.hashCode()) {
                case -2123537834:
                    if (str.equals(MimeTypes.AUDIO_E_AC3_JOC)) {
                        if (Build.VERSION.SDK_INT >= 32 || (zzacxVar2 = this.zzg) == null || !zzacxVar2.zzb()) {
                            return true;
                        }
                    }
                    break;
                case 187078296:
                    if (str.equals(MimeTypes.AUDIO_AC3)) {
                        if (Build.VERSION.SDK_INT >= 32) {
                            break;
                        }
                        return true;
                    }
                    break;
                case 187078297:
                    if (str.equals("audio/ac4")) {
                        if (Build.VERSION.SDK_INT >= 32) {
                            break;
                        }
                        return true;
                    }
                    break;
                case 1504578661:
                    if (str.equals(MimeTypes.AUDIO_E_AC3)) {
                        if (Build.VERSION.SDK_INT >= 32) {
                            break;
                        }
                        return true;
                    }
                    break;
            }
        }
        return Build.VERSION.SDK_INT >= 32 && (zzacxVar = this.zzg) != null && zzacxVar.zzb() && zzacxVar.zzc() && this.zzg.zzd() && this.zzg.zze(this.zzh, zzvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzabr
    @Nullable
    public final zznj zzi() {
        return this;
    }
}
