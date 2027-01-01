package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.Point;
import android.os.Build;
import android.os.Trace;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.Window;
import com.applovin.mediation.adapters.GoogleAdManagerMediationAdapter;
import com.applovin.mediation.adapters.GoogleMediationAdapter;
import com.explorestack.protobuf.MessageOrBuilder;
import com.facebook.internal.a0;
import com.facebook.j0;
import com.facebook.y0;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.FormError;
import com.google.common.collect.ImmutableList;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.messaging.EnhancedIntentService;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouPlaylistFragment;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.e;
import com.newleaf.app.android.victor.manager.h;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.tiktok.util.TTConst;
import io.bidmachine.AdRequest;
import io.bidmachine.AdResponse;
import io.bidmachine.AdResponseAdProcessCallback;
import io.bidmachine.ApiRequest;
import io.bidmachine.BidMachine;
import io.bidmachine.BidMachineAd;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.NetworkConfig;
import io.bidmachine.ads.networks.gam.f;
import io.bidmachine.media3.common.b;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URLConnection;
import java.util.List;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j implements kq5, ConsentInformation.OnConsentInfoUpdateSuccessListener, iv2, sk1, mv5, jv5, kv5, lv5, xb2, OnCompleteListener, ud7, ne7, OnUserEarnedRewardListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j(ZipFile zipFile, ZipEntry zipEntry, String str) {
        this.a = 29;
        this.b = zipFile;
        this.c = zipEntry;
    }

    @Override // defpackage.lv5
    public void a(Object obj, yp3 yp3Var) {
        q52 q52Var = (q52) this.b;
        uu7 uu7Var = (uu7) this.c;
        ck ckVar = (ck) obj;
        SparseArray sparseArray = q52Var.e;
        j8c j8cVar = new j8c();
        j8cVar.a = yp3Var;
        SparseBooleanArray sparseBooleanArray = yp3Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i2 = 0; i2 < sparseBooleanArray.size(); i2++) {
            int iA = yp3Var.a(i2);
            ak akVar = (ak) sparseArray.get(iA);
            akVar.getClass();
            sparseArray2.append(iA, akVar);
        }
        j8cVar.b = sparseArray2;
        ((fe6) ckVar).k(uu7Var, j8cVar);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    @Override // defpackage.xb2
    public ImmutableList b(int i2, vga vgaVar, int[] iArr) {
        int i3;
        int i4;
        int i5;
        int i6;
        vga vgaVar2 = vgaVar;
        int i7 = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i7) {
            case 20:
                qb2 qb2Var = (qb2) obj;
                int i8 = ((int[]) obj2)[i2];
                int i9 = qb2Var.f3640i;
                int i10 = qb2Var.j;
                boolean z = qb2Var.k;
                if (i9 == Integer.MAX_VALUE || i10 == Integer.MAX_VALUE) {
                    i3 = Integer.MAX_VALUE;
                } else {
                    int i11 = Integer.MAX_VALUE;
                    for (int i12 = 0; i12 < vgaVar2.a; i12++) {
                        ox3 ox3Var = vgaVar2.d[i12];
                        int i13 = ox3Var.q;
                        int i14 = ox3Var.r;
                        if (i13 > 0 && i14 > 0) {
                            if (!z) {
                                i5 = i9;
                                i6 = i10;
                            } else if ((i13 > i14) != (i9 > i10)) {
                                i6 = i9;
                                i5 = i10;
                            } else {
                                i5 = i9;
                                i6 = i10;
                            }
                            int i15 = i13 * i6;
                            int i16 = i14 * i5;
                            Point point = i15 >= i16 ? new Point(i5, iya.f(i16, i13)) : new Point(iya.f(i15, i14), i6);
                            int i17 = ox3Var.q;
                            int i18 = i17 * i14;
                            if (i17 >= ((int) (point.x * 0.98f)) && i14 >= ((int) (point.y * 0.98f)) && i18 < i11) {
                                i11 = i18;
                            }
                        }
                    }
                    i3 = i11;
                }
                ev4 ev4VarBuilder = ImmutableList.builder();
                int i19 = 0;
                while (i19 < vgaVar2.a) {
                    ox3 ox3Var2 = vgaVar2.d[i19];
                    int i20 = ox3Var2.q;
                    int i21 = (i20 == -1 || (i4 = ox3Var2.r) == -1) ? -1 : i20 * i4;
                    ev4VarBuilder.d(new bc2(i2, vgaVar2, i19, qb2Var, iArr[i19], i8, i3 == Integer.MAX_VALUE || (i21 != -1 && i21 <= i3)));
                    i19++;
                    vgaVar2 = vgaVar;
                }
                return ev4VarBuilder.b();
            default:
                qb2 qb2Var2 = (qb2) obj2;
                String str = (String) obj;
                ev4 ev4VarBuilder2 = ImmutableList.builder();
                for (int i22 = 0; i22 < vgaVar2.a; i22++) {
                    ev4VarBuilder2.d(new vb2(i2, vgaVar2, i22, qb2Var2, iArr[i22], str));
                }
                return ev4VarBuilder2.b();
        }
    }

    @Override // defpackage.sk1
    public Object c(tr trVar) {
        int i2 = this.a;
        Object obj = this.c;
        String str = (String) this.b;
        switch (i2) {
            case 15:
                bk1 bk1Var = (bk1) obj;
                try {
                    Trace.beginSection(str);
                    return bk1Var.f.c(trVar);
                } finally {
                    Trace.endSection();
                }
            default:
                Context context = (Context) trVar.a(Context.class);
                int i3 = ((m53) obj).a;
                String strValueOf = "";
                switch (i3) {
                    case 26:
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        if (applicationInfo != null) {
                            strValueOf = String.valueOf(applicationInfo.targetSdkVersion);
                        }
                        break;
                    case 27:
                        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                        if (applicationInfo2 != null) {
                            strValueOf = String.valueOf(applicationInfo2.minSdkVersion);
                        }
                        break;
                    case 28:
                        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                            strValueOf = "tv";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                            strValueOf = "watch";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            strValueOf = TTConst.TRACK_TYPE_AUTO;
                        } else if (Build.VERSION.SDK_INT >= 26 && context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                            strValueOf = "embedded";
                        }
                        break;
                    default:
                        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                        if (installerPackageName != null) {
                            strValueOf = FirebaseCommonRegistrar.a(installerPackageName);
                        }
                        break;
                }
                return new f90(str, strValueOf);
        }
    }

    @Override // defpackage.mv5
    public void g(Object obj, zp3 zp3Var) {
        r52 r52Var = (r52) this.b;
        tu7 tu7Var = (tu7) this.c;
        dk dkVar = (dk) obj;
        SparseArray sparseArray = r52Var.e;
        pz pzVar = new pz();
        pzVar.a = zp3Var;
        SparseBooleanArray sparseBooleanArray = zp3Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i2 = 0; i2 < sparseBooleanArray.size(); i2++) {
            int iA = zp3Var.a(i2);
            bk bkVar = (bk) sparseArray.get(iA);
            bkVar.getClass();
            sparseArray2.append(iA, bkVar);
        }
        pzVar.b = sparseArray2;
        ((ge6) dkVar).d(tu7Var, pzVar);
    }

    @Override // defpackage.kq5
    public Object get() {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                return String.format("[%s] %s", (String) obj2, p.b((MessageOrBuilder) obj));
            case 1:
                return AdRequest.lambda$collectNetworkConfig$5((NetworkConfig) obj, (String) obj2);
            case 2:
                return AdRequest.lambda$notifyMediationLoss$7((String) obj2, (Double) obj);
            case 3:
                return AdResponseAdProcessCallback.processViewabilityEvent$lambda$26((m5) obj2, (eb0) obj);
            case 4:
                return AdResponseAdProcessCallback.processViewabilityEvent$lambda$27((m5) obj2, (AdResponse) obj);
            case 5:
                return AdResponseAdProcessCallback.processClosed$lambda$16$lambda$15((AdResponseAdProcessCallback) obj2, (AdResponse) obj);
            case 6:
            case 7:
            case 8:
            case 10:
            default:
                return String.format("reserveGAMAd (networkAdUnitId - %s, %s)", ((NetworkAdUnit) obj2).getId(), (f) obj);
            case 9:
                return ApiRequest.lambda$obtainError$0((Throwable) obj2, (URLConnection) obj);
            case 11:
                return BidMachine.lambda$setGPP$13((String) obj2, (List) obj);
            case 12:
                return ((BidMachineAd) obj).lambda$log$0((String) obj2);
        }
    }

    @Override // defpackage.iv2
    public boolean i(File file) {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 10:
                String str = (String) obj2;
                file.getClass();
                q21 q21Var = q21.a;
                String strD = q21.d(str);
                mu8 mu8Var = new mu8();
                strD.getClass();
                mu8Var.h(strD);
                mu8Var.d();
                ou8 ou8VarB = mu8Var.b();
                jd7 jd7Var = ow8.a;
                return ((Boolean) ow8.b(ou8VarB, null, new hb(file, (nj0) obj, str, strD), 6)).booleanValue();
            default:
                try {
                    ex0.i(new FileOutputStream(file), ((ZipFile) obj2).getInputStream((ZipEntry) obj));
                    Lazy lazy = h.a;
                    return true;
                } catch (Exception e) {
                    Lazy lazy2 = h.a;
                    yz0.n(e, "unZip error ", "LottieResourceManager");
                    return false;
                }
        }
    }

    @Override // defpackage.jv5
    public void invoke(Object obj) {
        int i2 = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i2) {
            case 17:
                ak akVar = (ak) obj3;
                xd6 xd6Var = (xd6) obj2;
                fe6 fe6Var = (fe6) ((ck) obj);
                fe6Var.getClass();
                xe6 xe6Var = akVar.d;
                if (xe6Var != null) {
                    b bVar = xd6Var.c;
                    bVar.getClass();
                    int i3 = xd6Var.d;
                    ga2 ga2Var = fe6Var.c;
                    lda ldaVar = akVar.b;
                    xe6Var.getClass();
                    wj1 wj1Var = new wj1(bVar, i3, ga2Var.c(ldaVar, xe6Var));
                    int i4 = xd6Var.b;
                    if (i4 != 0) {
                        if (i4 == 1) {
                            fe6Var.q = wj1Var;
                            break;
                        } else if (i4 != 2) {
                            if (i4 == 3) {
                                fe6Var.r = wj1Var;
                                break;
                            }
                        }
                    }
                    fe6Var.p = wj1Var;
                    break;
                }
                break;
            default:
                bk bkVar = (bk) obj3;
                yd6 yd6Var = (yd6) obj2;
                ge6 ge6Var = (ge6) ((dk) obj);
                ge6Var.getClass();
                ye6 ye6Var = bkVar.d;
                if (ye6Var != null) {
                    ox3 ox3Var = yd6Var.b;
                    ox3Var.getClass();
                    ha2 ha2Var = ge6Var.b;
                    kda kdaVar = bkVar.b;
                    ye6Var.getClass();
                    ee6 ee6Var = new ee6(0, ox3Var, ha2Var.b(kdaVar, ye6Var));
                    int i5 = yd6Var.a;
                    if (i5 != 0) {
                        if (i5 == 1) {
                            ge6Var.p = ee6Var;
                            break;
                        } else if (i5 != 2) {
                            if (i5 == 3) {
                                ge6Var.q = ee6Var;
                                break;
                            }
                        }
                    }
                    ge6Var.o = ee6Var;
                    break;
                }
                break;
        }
    }

    public void k(FormError formError) {
        int i2 = this.a;
        Object obj = this.c;
        wg wgVar = (wg) this.b;
        switch (i2) {
            case 6:
                Function0 function0 = (Function0) obj;
                zy5.a.f("Admob GDPR", "result-->" + (formError != null ? Integer.valueOf(formError.getErrorCode()) : null) + ": " + (formError != null ? formError.getMessage() : null));
                xw5 xw5Var = wgVar.b;
                if (xw5Var != null) {
                    xw5Var.dismiss();
                }
                wgVar.b = null;
                function0.invoke();
                break;
            default:
                ai3 ai3Var = (ai3) obj;
                zy5.a.f("Admob GDPR", "result-->" + (formError != null ? Integer.valueOf(formError.getErrorCode()) : null) + ": " + (formError != null ? formError.getMessage() : null));
                xw5 xw5Var2 = wgVar.b;
                if (xw5Var2 != null) {
                    xw5Var2.dismiss();
                }
                wgVar.b = null;
                ai3Var.invoke();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    public void l() {
        boolean z;
        a0 a0Var = (a0) this.c;
        String str = (String) this.b;
        Set set = st1.a;
        if (set.contains(hc1.class)) {
            return;
        }
        boolean zA = false;
        if (a0Var != null) {
            try {
                if (a0Var.j) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                st1.a(hc1.class, th);
            }
        } else {
            z = false;
        }
        j0 j0Var = j0.a;
        y0 y0Var = y0.a;
        if (!set.contains(y0.class)) {
            try {
                y0.a.e();
                zA = y0.g.a();
            } catch (Throwable th2) {
                st1.a(y0.class, th2);
            }
        }
        if (z && zA) {
            hc1 hc1Var = hc1.a;
            if (st1.a.contains(hc1Var)) {
                return;
            }
            try {
                if (hc1.f2929h) {
                    return;
                }
                hc1.f2929h = true;
                j0.d().execute(new e0(str, 2));
                return;
            } catch (Throwable th3) {
                st1.a(hc1Var, th3);
                return;
            }
            st1.a(hc1.class, th);
        }
    }

    @Override // defpackage.ne7
    public void o(fr8 fr8Var) {
        ForYouPlaylistFragment forYouPlaylistFragment = (ForYouPlaylistFragment) this.b;
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) this.c;
        if (((e) forYouPlaylistFragment.l()).m || !((e) forYouPlaylistFragment.l()).o) {
            smartRefreshLayout.r(true);
        } else {
            ((e) forYouPlaylistFragment.l()).k(false);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        EnhancedIntentService enhancedIntentService = (EnhancedIntentService) this.b;
        Intent intent = (Intent) this.c;
        int i2 = EnhancedIntentService.a;
        enhancedIntentService.a(intent);
    }

    @Override // com.google.android.ump.ConsentInformation.OnConsentInfoUpdateSuccessListener
    public void onConsentInfoUpdateSuccess() {
        wg wgVar = (wg) this.b;
        rz7 rz7Var = (rz7) this.c;
        zy5 zy5Var = zy5.a;
        ConsentInformation consentInformation = wgVar.a;
        zy5Var.f("Admob GDPR update info", "canRequestAds = " + consentInformation.canRequestAds());
        rz7Var.invoke(Boolean.valueOf(consentInformation.canRequestAds()));
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public void onUserEarnedReward(RewardItem rewardItem) {
        int i2 = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i2) {
            case 26:
                ((GoogleAdManagerMediationAdapter) obj2).lambda$showRewardedAd$0((String) obj, rewardItem);
                break;
            default:
                ((GoogleMediationAdapter) obj2).lambda$showRewardedAd$1((String) obj, rewardItem);
                break;
        }
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        EpisodePlayerActivity episodePlayerActivity = (EpisodePlayerActivity) this.b;
        Window window = (Window) this.c;
        Regex regex = EpisodePlayerActivity.c0;
        view.getClass();
        itb itbVar = ktbVar.a;
        boolean zP = itbVar.p(1);
        wy4 wy4VarF = itbVar.f(7);
        wy4VarF.getClass();
        if (((com.newleaf.app.android.victor.player.view.h) episodePlayerActivity.D()).F1 != 2) {
            view.setPadding(wy4VarF.a, 0, wy4VarF.c, wy4VarF.d);
            return ktbVar;
        }
        if (zP) {
            u8b.j(window, false);
        }
        view.setPadding(0, 0, 0, 0);
        return ktbVar;
    }

    public /* synthetic */ j(int i2, Object obj, String str) {
        this.a = i2;
        this.c = obj;
        this.b = str;
    }

    public /* synthetic */ j(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }
}
