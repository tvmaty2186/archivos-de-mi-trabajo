package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.StatFs;
import android.util.Log;
import android.view.View;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.profileinstaller.ProfileInstallReceiver;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import androidx.work.impl.WorkDatabase;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.bytedance.sdk.openadsdk.api.init.PAGBidCallback;
import com.bytedance.sdk.openadsdk.api.init.PAGBidError;
import com.crazymaple.common.base.AppConfig;
import com.facebook.react.bridge.JSBundleLoaderDelegate;
import com.facebook.react.runtime.ReactInstance;
import com.google.ads.interactivemedia.v3.api.AdPodInfo;
import com.google.ads.interactivemedia.v3.api.player.AdMediaInfo;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.rtb.SignalCallbacks;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.viewmodel.e;
import com.newleaf.app.android.victor.library.widget.NewMyListEditView;
import com.newleaf.app.android.victor.lottery.LotteryFloatingView;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.webReward.FloatingBoxActionParams;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.d;
import io.bidmachine.InstallInfoProvider;
import io.bidmachine.nativead.tasks.b;
import io.bidmachine.nativead.view.MediaView;
import io.bidmachine.nativead.view.NativeState;
import java.io.File;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class fo4 implements bo4, InstallReferrerStateListener, ee0, sz2, z1a, w39, pp6, v27, jp4, PAGBidCallback, l1a, p88, JSBundleLoaderDelegate, aq4, bq8, w29, f12, m8a, y9a {
    public Object a;

    public fo4(int i2) {
        switch (i2) {
            case 16:
                this.a = new xp3(0);
                break;
            case 17:
                this.a = new LinkedHashMap();
                break;
            case 24:
                this.a = new p57(5);
                break;
            default:
                this.a = new gl7();
                break;
        }
    }

    public void A(int i2) {
        if (i2 == 0) {
            dfa dfaVar = (dfa) this.a;
            if (dfaVar.d) {
                return;
            }
            dfaVar.a.l = true;
            dfaVar.d = true;
        }
    }

    public hm9 B(ee6 ee6Var, AndroidComposeView androidComposeView) {
        long j;
        boolean z;
        long jR;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        List list = (List) ee6Var.b;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(list.size());
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            f28 f28Var = (f28) list.get(i2);
            long j2 = f28Var.a;
            d28 d28Var = (d28) linkedHashMap.get(new b28(j2));
            if (d28Var == null) {
                j = f28Var.b;
                jR = f28Var.d;
                z = false;
            } else {
                long j3 = d28Var.a;
                j = j3;
                z = d28Var.c;
                jR = androidComposeView.r(d28Var.b);
            }
            long j4 = f28Var.a;
            int i3 = i2;
            List list2 = list;
            int i4 = size;
            linkedHashMap2.put(new b28(j4), new c28(j4, f28Var.b, f28Var.d, f28Var.e, j, jR, z, f28Var.f, f28Var.f2730h, f28Var.f2731i));
            boolean z2 = f28Var.e;
            if (z2) {
                linkedHashMap.put(new b28(j2), new d28(f28Var.b, f28Var.c, z2));
            } else {
                linkedHashMap.remove(new b28(j2));
            }
            i2 = i3 + 1;
            list = list2;
            size = i4;
        }
        return new hm9(linkedHashMap2, ee6Var);
    }

    public Float C(Object obj) {
        p57 p57Var = (p57) this.a;
        if (obj != null) {
            Float fX = p57Var.x(obj);
            if (fX != null) {
                return fX;
            }
            Integer numI = p57Var.i(obj);
            if (numI != null) {
                return Float.valueOf(numI.floatValue());
            }
            String strD = D(obj);
            if (strD != null) {
                try {
                    return Float.valueOf(strD);
                } catch (Exception e) {
                    az5.i(e);
                }
            }
        }
        return null;
    }

    public String D(Object obj) {
        if (obj == null) {
            return null;
        }
        String strY = ((p57) this.a).y(obj);
        if (strY != null) {
            return strY;
        }
        try {
            return String.valueOf(obj);
        } catch (Exception e) {
            az5.i(e);
            return null;
        }
    }

    @Override // defpackage.w39
    public void P(t78 t78Var) {
        ((uq4) this.a).a();
    }

    @Override // defpackage.y9a
    public byte S(int i2) {
        return ((byte[]) this.a)[i2];
    }

    @Override // defpackage.aq4
    public void a(int i2, int i3) {
        lo8.c((lo8) this.a, i2, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.v27
    public void c(boolean z) {
        RecyclerView recyclerView;
        q adapter;
        NewMyListEditView newMyListEditView = (NewMyListEditView) this.a;
        e eVar = newMyListEditView.viewModel;
        if (eVar != null) {
            ObservableArrayList observableArrayList = eVar.v;
            ArrayList arrayList = eVar.f2124h;
            eVar.z = z;
            arrayList.clear();
            int size = observableArrayList.size();
            int i2 = 0;
            while (i2 < size) {
                T t = observableArrayList.get(i2);
                i2++;
                LibraryBookBean libraryBookBean = (LibraryBookBean) t;
                if (libraryBookBean != null) {
                    libraryBookBean.setCheck(z);
                    if (z) {
                        arrayList.add(libraryBookBean);
                    }
                }
            }
            newMyListEditView.s();
            tbb tbbVar = newMyListEditView.s;
            if (tbbVar == null || (recyclerView = tbbVar.q) == null || (adapter = recyclerView.getAdapter()) == null) {
                return;
            }
            adapter.notifyItemRangeChanged(0, observableArrayList.size());
        }
    }

    @Override // defpackage.bq8
    public boolean e() {
        return !((RecyclerView) ((ee6) this.a).b).canScrollHorizontally(1);
    }

    @Override // defpackage.bo4
    public void f(AdMediaInfo adMediaInfo, AdPodInfo adPodInfo) {
        go4 go4Var = (go4) this.a;
        Lazy lazy = go4Var.g;
        go4Var.f = System.currentTimeMillis();
        Application application = AppConfig.INSTANCE.getApplication();
        application.getClass();
        ex0.a(tv.x(application));
        pz2 pz2Var = go4Var.f2877h;
        if (pz2Var != null) {
            ((kl3) lazy.getValue()).getClass();
            kl3.a(pz2Var);
            go4Var.f2877h = null;
        }
        kl3 kl3Var = (kl3) lazy.getValue();
        String url = adMediaInfo.getUrl();
        url.getClass();
        String strX = tv.x(application);
        String url2 = adMediaInfo.getUrl();
        url2.getClass();
        pz2 pz2VarB = kl3.b(kl3Var, url, strX, tv.t(url2));
        go4Var.f2877h = pz2VarB;
        if (pz2VarB != null) {
            kl3 kl3Var2 = (kl3) lazy.getValue();
            c76 c76Var = new c76(2, go4Var, adMediaInfo);
            kl3Var2.getClass();
            pz2VarB.h(c76Var);
        }
    }

    @Override // defpackage.p88
    public void g(int i2, Object obj) {
        String str;
        switch (i2) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i2 == 6 || i2 == 7 || i2 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        }
        ((ProfileInstallReceiver) this.a).setResultCode(i2);
    }

    @Override // defpackage.l1a
    public List getCues(long j) {
        return (List) this.a;
    }

    @Override // defpackage.l1a
    public long getEventTime(int i2) {
        return 0L;
    }

    @Override // defpackage.l1a
    public int getEventTimeCount() {
        return 1;
    }

    @Override // defpackage.l1a
    public int getNextEventTimeIndex(long j) {
        return -1;
    }

    @Override // defpackage.bo4
    public void h(int i2) {
        ah6 ah6Var = ((go4) this.a).d;
        if (i2 == 1) {
            rp4.c((PlayerContainerView2) ah6Var.b, false, "iaa", false, 5);
        }
    }

    @Override // defpackage.f12
    public Integer i(Object obj) {
        p57 p57Var = (p57) this.a;
        if (obj != null) {
            Integer numI = p57Var.i(obj);
            if (numI != null) {
                return numI;
            }
            Double dV = p57Var.v(obj);
            if (dV != null) {
                return Integer.valueOf(dV.intValue());
            }
            Float fX = p57Var.x(obj);
            if (fX != null) {
                return Integer.valueOf(fX.intValue());
            }
            String strY = p57Var.y(obj);
            if (strY != null) {
                try {
                    return Integer.valueOf(strY);
                } catch (Exception e) {
                    az5.i(e);
                }
            }
        }
        return null;
    }

    @Override // defpackage.z1a
    public void j(byte[] bArr, int i2, int i3, y1a y1aVar, xo1 xo1Var) {
        ax1 ax1VarA;
        gl7 gl7Var = (gl7) this.a;
        gl7Var.D(bArr, i3 + i2);
        gl7Var.F(i2);
        ArrayList arrayList = new ArrayList();
        while (gl7Var.a() > 0) {
            bxb.g("Incomplete Mp4Webvtt Top Level box header found.", gl7Var.a() >= 8);
            int iG = gl7Var.g();
            if (gl7Var.g() == 1987343459) {
                int i4 = iG - 8;
                CharSequence charSequenceF = null;
                yw1 yw1VarA = null;
                while (i4 > 0) {
                    bxb.g("Incomplete vtt cue box header found.", i4 >= 8);
                    int iG2 = gl7Var.g();
                    int iG3 = gl7Var.g();
                    int i5 = iG2 - 8;
                    byte[] bArr2 = gl7Var.a;
                    int i6 = gl7Var.b;
                    int i7 = jya.a;
                    String str = new String(bArr2, i6, i5, StandardCharsets.UTF_8);
                    gl7Var.G(i5);
                    i4 = (i4 - 8) - i5;
                    if (iG3 == 1937011815) {
                        orb orbVar = new orb();
                        prb.e(str, orbVar);
                        yw1VarA = orbVar.a();
                    } else if (iG3 == 1885436268) {
                        charSequenceF = prb.f(null, str.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequenceF == null) {
                    charSequenceF = "";
                }
                if (yw1VarA != null) {
                    yw1VarA.a = charSequenceF;
                    ax1VarA = yw1VarA.a();
                } else {
                    Pattern pattern = prb.a;
                    orb orbVar2 = new orb();
                    orbVar2.c = charSequenceF;
                    ax1VarA = orbVar2.a().a();
                }
                arrayList.add(ax1VarA);
            } else {
                gl7Var.G(iG - 8);
            }
        }
        xo1Var.accept(new gx1(arrayList, C.TIME_UNSET, C.TIME_UNSET));
    }

    @Override // defpackage.bo4
    public void k(AdMediaInfo adMediaInfo, AdPodInfo adPodInfo) {
        go4 go4Var;
        to4 to4Var;
        adMediaInfo.getClass();
        ah6 ah6Var = ((go4) this.a).d;
        PlayerContainerView2 playerContainerView2 = (PlayerContainerView2) ah6Var.b;
        Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) ah6Var.c;
        if (ref$BooleanRef.element) {
            int timeOffset = (int) adPodInfo.getTimeOffset();
            int i2 = PlayerContainerView2.m0;
            if (timeOffset != -1) {
                EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                if ((episodeEntity != null ? episodeEntity.getStartPlayDuration() : 0) / 1000 > timeOffset && (go4Var = playerContainerView2.N) != null && (to4Var = go4Var.k) != null) {
                    to4Var.f();
                }
            }
        }
        ref$BooleanRef.element = false;
    }

    @Override // defpackage.bo4
    public boolean l() {
        return ((go4) this.a).d.D();
    }

    @Override // com.facebook.react.bridge.JSBundleLoaderDelegate
    public void loadScriptFromAssets(AssetManager assetManager, String str, boolean z) {
        assetManager.getClass();
        str.getClass();
        ReactInstance reactInstance = (ReactInstance) this.a;
        reactInstance.a.b.set(str);
        reactInstance.loadJSBundleFromAssets(assetManager, str);
    }

    @Override // com.facebook.react.bridge.JSBundleLoaderDelegate
    public void loadScriptFromFile(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        ReactInstance reactInstance = (ReactInstance) this.a;
        reactInstance.a.b.set(str2);
        reactInstance.loadJSBundleFromFile(str, str2);
    }

    @Override // com.facebook.react.bridge.JSBundleLoaderDelegate
    public void loadSplitBundleFromFile(String str, String str2) {
        str.getClass();
        str2.getClass();
        ((ReactInstance) this.a).loadJSBundleFromFile(str, str2);
    }

    @Override // defpackage.bq8
    public boolean n() {
        return !((RecyclerView) ((ee6) this.a).b).canScrollHorizontally(-1);
    }

    @Override // defpackage.sz2
    public void o(b bVar, Uri uri, yza yzaVar) {
        bVar.getClass();
        uri.getClass();
        yzaVar.getClass();
        az5.d("MediaView video is loaded");
        MediaView mediaView = (MediaView) this.a;
        lw6 nativeMediaData = mediaView.getNativeMediaData();
        if (nativeMediaData != null) {
            ((io.bidmachine.nativead.b) nativeMediaData).m = uri;
        }
        lw6 nativeMediaData2 = mediaView.getNativeMediaData();
        if (nativeMediaData2 != null) {
            ((io.bidmachine.nativead.b) nativeMediaData2).n = yzaVar;
        }
        mediaView.g();
    }

    @Override // com.bytedance.sdk.openadsdk.api.init.PAGBidCallback
    public void onBiddingTokenCollected(String str) {
        ((SignalCallbacks) this.a).onSuccess(str);
    }

    @Override // com.bytedance.sdk.openadsdk.api.init.PAGBidCallback
    public void onBiddingTokenFailed(PAGBidError pAGBidError) {
        ((SignalCallbacks) this.a).onFailure(new AdError(pAGBidError.getCode(), pAGBidError.getMessage(), "com.pangle.ads"));
    }

    @Override // defpackage.ee0
    public void onClick(View view) {
        WebFragment2 webFragment2;
        view.getClass();
        LotteryFloatingView lotteryFloatingView = (LotteryFloatingView) this.a;
        if (lotteryFloatingView.M || lotteryFloatingView.closeRequestSent || !lotteryFloatingView.S || (webFragment2 = lotteryFloatingView.G) == null) {
            return;
        }
        String str = null;
        String json = qc4.a.toJson(new NativeProtocol(null, 0, str, "floatingBoxAction", new FloatingBoxActionParams("click", str, null, 6, null), 7, null));
        json.getClass();
        webFragment2.w(json);
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public void onInstallReferrerSetupFinished(final int i2) {
        new Thread(new e6c() { // from class: gz4
            @Override // defpackage.e6c
            public final void p() {
                Long l;
                Long l2;
                Long l3;
                Long l4;
                i93 i93Var = (i93) this.a.a;
                InstallReferrerClient installReferrerClient = (InstallReferrerClient) i93Var.c;
                InstallInfoProvider installInfoProvider = (InstallInfoProvider) i93Var.d;
                if (i2 == 0) {
                    try {
                        ReferrerDetails installReferrer = installReferrerClient.getInstallReferrer();
                        installReferrer.getClass();
                        w5c installInfo = installInfoProvider.toInstallInfo(installReferrer);
                        if (installInfo.a != null || installInfo.b != null || (((l = installInfo.c) != null && l.longValue() != 0) || (((l2 = installInfo.d) != null && l2.longValue() != 0) || (((l3 = installInfo.e) != null && l3.longValue() != 0) || (((l4 = installInfo.f) != null && l4.longValue() != 0) || installInfo.g != null))))) {
                            installInfoProvider.installInfo = installInfo;
                            SharedPreferences sharedPreferencesA = gf8.a((Context) i93Var.b);
                            l7a l7aVar = new l7a(installInfo, 29);
                            sharedPreferencesA.getClass();
                            try {
                                SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
                                editorEdit.getClass();
                                l7aVar.invoke(editorEdit);
                                editorEdit.apply();
                                Unit unit = Unit.a;
                            } catch (Throwable unused) {
                            }
                        }
                    } catch (Throwable th) {
                        az5.i(th);
                    }
                }
                installReferrerClient.endConnection();
            }
        }).start();
    }

    @Override // defpackage.v27
    public void p() {
        NewMyListEditView newMyListEditView = (NewMyListEditView) this.a;
        e viewModel = newMyListEditView.getViewModel();
        ArrayList arrayList = viewModel != null ? viewModel.f2124h : null;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Context context = newMyListEditView.getContext();
        context.getClass();
        Activity activityB = a.b(context);
        if (activityB != null) {
            new w17(activityB, new ks6(newMyListEditView, 8)).show();
        }
    }

    @Override // defpackage.z1a
    public int q() {
        return 2;
    }

    @Override // defpackage.bo4
    public void r() {
        PlayerContainerView2 playerContainerView2 = (PlayerContainerView2) ((go4) this.a).d.b;
        rp4.a(playerContainerView2, "PlayerContainerView2.middleIma.adStartPlay", 2);
        PlayerContainerView2.D(playerContainerView2);
    }

    @Override // defpackage.w29
    public void s(d dVar) {
        dVar.getClass();
        SVGAImageView sVGAImageView = (SVGAImageView) ((WeakReference) this.a).get();
        if (sVGAImageView != null) {
            int i2 = SVGAImageView.m;
            sVGAImageView.post(new s5(sVGAImageView, 25, dVar, false));
        }
    }

    @Override // com.facebook.react.bridge.JSBundleLoaderDelegate
    public void setSourceURLs(String str, String str2) {
        str.getClass();
        str2.getClass();
        ((ReactInstance) this.a).a.b.set(str);
    }

    @Override // defpackage.y9a
    public int size() {
        return ((byte[]) this.a).length;
    }

    @Override // defpackage.bo4
    public void skip() {
        to4 to4Var = ((go4) this.a).k;
        if (to4Var != null) {
            to4Var.f();
        }
    }

    @Override // defpackage.sz2
    public void t(b bVar) {
        bVar.getClass();
        az5.d("MediaView video is not loaded");
        MediaView mediaView = (MediaView) this.a;
        NativeState nativeState = NativeState.Image;
        int i2 = MediaView.C;
        mediaView.l(nativeState);
        mediaView.s = false;
    }

    public void v(int i2, boolean z) {
        xp3 xp3Var = (xp3) this.a;
        if (z) {
            xp3Var.a(i2);
        } else {
            xp3Var.getClass();
        }
    }

    public void w() {
        Thread threadCurrentThread = Thread.currentThread();
        if (((Thread) this.a) == null) {
            this.a = threadCurrentThread;
        }
        yzb.d(Intrinsics.b((Thread) this.a, threadCurrentThread));
    }

    public yw9 x() {
        try {
            StatFs statFs = new StatFs(((File) this.a).getAbsolutePath());
            return new yw9(statFs.getTotalBytes(), statFs.getAvailableBytes());
        } catch (Throwable unused) {
            return null;
        }
    }

    public int y(int i2) {
        Object objRunInTransaction = ((WorkDatabase) this.a).runInTransaction(new tr4(this, i2, 0));
        objRunInTransaction.getClass();
        return ((Number) objRunInTransaction).intValue();
    }

    public View z(int i2) {
        if (i2 == 0) {
            return new View(((dfa) this.a).a.a.getContext());
        }
        return null;
    }

    @Override // defpackage.w29
    public void onError() {
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public void onInstallReferrerServiceDisconnected() {
    }

    @Override // defpackage.bo4
    public void u() {
    }

    public fo4(WorkDatabase workDatabase) {
        workDatabase.getClass();
        this.a = workDatabase;
    }

    public /* synthetic */ fo4(Object obj) {
        this.a = obj;
    }
}
