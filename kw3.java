package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.FragmentActivity;
import com.android.billingclient.api.BillingProgramReportingDetails;
import com.android.billingclient.api.BillingProgramReportingDetailsListener;
import com.android.billingclient.api.BillingResult;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.appsflyer.AFAdRevenueData;
import com.appsflyer.AdRevenueScheme;
import com.appsflyer.AppsFlyerAdNetworkEventType;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.MediationNetwork;
import com.cms.ad.sdk.strategy.max.MaxBanner;
import com.cms.ad.sdk.strategy.max.MaxInterstitial;
import com.cms.ad.sdk.strategy.max.MaxReward;
import com.cms.ad.sdk.strategy.max.MaxSplash;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.AdapterResponseInfo;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.f;
import com.newleaf.app.android.victor.player.dialog.PlayerMoreDialog;
import com.newleaf.app.android.victor.player.statistics.c;
import com.newleaf.app.android.victor.player.statistics.e;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.profile.actor.MyFollowedActorActivity;
import com.newleaf.app.android.victor.profile.myprops.interactivelist.InteractiveListActivity;
import com.newleaf.app.android.victor.profile.myprops.props.MyPropsFragment;
import com.newleaf.app.android.victor.util.g;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdapter;
import io.bidmachine.media3.common.b;
import io.bidmachine.rendering.a;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Currency;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import net.premiumads.sdk.admob.PremiumNativeAd;
import net.premiumads.sdk.admob.PremiumRewardedAd;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class kw3 implements ne7, rs8, BillingProgramReportingDetailsListener, m48, OnPaidEventListener, ud7, qj8, MaxAdRevenueListener, lc6, mc6, ol3, q44, kq5, xl4, y9, u3a, NativeAd.OnNativeAdLoadedListener, OnUserEarnedRewardListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kw3(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.lc6, defpackage.mc6
    public int a(Object obj) {
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 15:
                b bVar = (b) obj2;
                yb6 yb6Var = (yb6) obj;
                String str = yb6Var.b;
                return ((str.equals(bVar.n) || str.equals(nc6.b(bVar))) && yb6Var.c(bVar, false) && yb6Var.d(bVar)) ? 1 : 0;
            default:
                try {
                    return ((xb6) obj).c((ox3) obj2) ? 1 : 0;
                } catch (MediaCodecUtil$DecoderQueryException unused) {
                    return -1;
                }
        }
    }

    @Override // defpackage.m48
    /* JADX INFO: renamed from: apply */
    public boolean mo804apply(Object obj) {
        Uri uri = (Uri) this.b;
        px0 px0Var = (px0) obj;
        uri.getClass();
        px0Var.getClass();
        return px0Var.c(uri);
    }

    @Override // defpackage.ol3
    public void b(File file) {
        HashMap map;
        HashMap map2;
        ll6 ll6Var;
        HashMap map3;
        ArrayList arrayList = (ArrayList) this.b;
        file.getClass();
        HashMap map4 = ll6.m;
        int i2 = 1;
        int i3 = 0;
        if (st1.a.contains(oya.class)) {
            map = null;
            break;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            int iAvailable = fileInputStream.available();
            DataInputStream dataInputStream = new DataInputStream(fileInputStream);
            byte[] bArr = new byte[iAvailable];
            dataInputStream.readFully(bArr);
            dataInputStream.close();
            if (iAvailable >= 4) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, 4);
                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                int i4 = byteBufferWrap.getInt();
                int i5 = i4 + 4;
                if (iAvailable >= i5) {
                    JSONObject jSONObject = new JSONObject(new String(bArr, 4, i4, Charsets.UTF_8));
                    JSONArray jSONArrayNames = jSONObject.names();
                    int length = jSONArrayNames.length();
                    String[] strArr = new String[length];
                    for (int i6 = 0; i6 < length; i6++) {
                        strArr[i6] = jSONArrayNames.getString(i6);
                    }
                    if (length > 1) {
                        Arrays.sort(strArr);
                    }
                    map = new HashMap();
                    int i7 = 0;
                    while (i7 < length) {
                        String str = strArr[i7];
                        if (str != null) {
                            JSONArray jSONArray = jSONObject.getJSONArray(str);
                            int length2 = jSONArray.length();
                            int[] iArr = new int[length2];
                            int i8 = i3;
                            int i9 = i2;
                            for (int i10 = i8; i10 < length2; i10++) {
                                int i11 = jSONArray.getInt(i10);
                                iArr[i10] = i11;
                                i9 *= i11;
                            }
                            int i12 = i9 * 4;
                            int i13 = i5 + i12;
                            if (i13 <= iAvailable) {
                                ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr, i5, i12);
                                byteBufferWrap2.order(ByteOrder.LITTLE_ENDIAN);
                                k36 k36Var = new k36(iArr);
                                byteBufferWrap2.asFloatBuffer().get(k36Var.c, 0, i9);
                                map.put(str, k36Var);
                                i5 = i13;
                            }
                        }
                        i7++;
                        i2 = 1;
                        i3 = 0;
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            st1.a(oya.class, th);
        }
        map = null;
        break;
        if (map == null) {
            map2 = null;
            break;
        }
        map2 = new HashMap();
        if (st1.a.contains(ll6.class)) {
            map3 = null;
        } else {
            try {
                map3 = ll6.m;
            } catch (Throwable th2) {
                st1.a(ll6.class, th2);
                map3 = null;
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            if (map3.containsKey(entry.getKey()) && (str2 = (String) map3.get(entry.getKey())) == null) {
                map2 = null;
                break;
            }
            map2.put(str2, entry.getValue());
        }
        if (map2 == null) {
            ll6Var = null;
        } else {
            try {
                ll6Var = new ll6(map2);
            } catch (Exception unused2) {
                ll6Var = null;
            }
        }
        if (ll6Var != null) {
            int size = arrayList.size();
            int i14 = 0;
            while (i14 < size) {
                Object obj = arrayList.get(i14);
                i14++;
                ul6 ul6Var = (ul6) obj;
                StringBuilder sb = new StringBuilder();
                sb.append(ul6Var.a);
                sb.append('_');
                String strK = js1.k(sb, "_rule", ul6Var.d);
                String str3 = ul6Var.c;
                hf6 hf6Var = new hf6(1, ul6Var, ll6Var);
                File file2 = new File(oya.k(), strK);
                if (str3 == null || file2.exists()) {
                    hf6Var.b(file2);
                } else {
                    new pl3(str3, file2, hf6Var).execute(new String[0]);
                }
            }
        }
    }

    @Override // defpackage.rs8
    public void c(long j, gl7 gl7Var) {
        d94.i(j, gl7Var, ((y24) this.b).J);
    }

    @Override // defpackage.u3a
    public void g(boolean z) {
        FragmentActivity activity;
        PlayerMoreDialog playerMoreDialog = (PlayerMoreDialog) this.b;
        if (z) {
            AtomicBoolean atomicBoolean = oq7.o;
            if (!bq7.d() && (activity = playerMoreDialog.getActivity()) != null) {
                PlayerContainerView2 playerContainerView2 = playerMoreDialog.m;
                if (playerContainerView2 != null) {
                    playerContainerView2.setUserPauseStatus(true);
                }
                PlayerContainerView2 playerContainerView3 = playerMoreDialog.m;
                if (playerContainerView3 != null) {
                    rp4.a(playerContainerView3, "PlayerMoreDialog.pipPermissionDialog", 6);
                }
                lb0.c0(activity, "switch", new ly7(playerMoreDialog, 7), new ly7(playerMoreDialog, 0));
            }
        }
        playerMoreDialog.z("panel_click", z);
        g58 g58Var = g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var.h(z ? 1 : 0, "user_switch_pip_key_" + xxa.a.z());
        if (z) {
            ((ol2) playerMoreDialog.o()).K.setContentDescription(ji1.o(R.string.description_autolock_switch_close));
        } else {
            ((ol2) playerMoreDialog.o()).K.setContentDescription(ji1.o(R.string.description_autolock_switch_open));
        }
    }

    @Override // defpackage.kq5
    public Object get() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 21:
                AtomicBoolean atomicBoolean = a.a;
                return a.a(io.bidmachine.internal.g.a(((ContextProvider) obj).getApplicationContext()));
            default:
                NetworkAdapter networkAdapter = (NetworkAdapter) obj;
                return do3.j("Initialization completed: ", networkAdapter.obtainNetworkSdkVersion(), ", ", networkAdapter.getAdapterVersion());
        }
    }

    public boolean i(iy4 iy4Var, int i2, Bundle bundle) {
        op1 np1Var;
        AppCompatEditText appCompatEditText = (AppCompatEditText) this.b;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 25 && (i2 & 1) != 0) {
            try {
                ((hy4) iy4Var.a).l();
                Parcelable parcelable = (Parcelable) ((hy4) iy4Var.a).f();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception unused) {
                return false;
            }
        }
        hy4 hy4Var = (hy4) iy4Var.a;
        ClipData clipData = new ClipData(hy4Var.getDescription(), new ClipData.Item(hy4Var.j()));
        if (i3 >= 31) {
            np1Var = new np1(clipData, 2);
        } else {
            pp1 pp1Var = new pp1();
            pp1Var.b = clipData;
            pp1Var.c = 2;
            np1Var = pp1Var;
        }
        np1Var.a(hy4Var.r());
        np1Var.setExtras(bundle);
        return d7b.k(appCompatEditText, np1Var.build()) == null;
    }

    @Override // defpackage.qj8
    public Map k() {
        return (LinkedHashMap) this.b;
    }

    @Override // defpackage.ne7
    public void o(fr8 fr8Var) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ForYouNewFragment forYouNewFragment = (ForYouNewFragment) obj;
                forYouNewFragment.l = true;
                ForYouChannelInfo forYouChannelInfo = forYouNewFragment.m;
                if (forYouChannelInfo != null) {
                    f.l((f) forYouNewFragment.l(), forYouChannelInfo, null, 22);
                }
                break;
            case 7:
                int i3 = InteractiveListActivity.G;
                ((com.newleaf.app.android.victor.profile.myprops.interactivelist.a) ((InteractiveListActivity) obj).D()).j(false);
                break;
            case 19:
                int i4 = MyFollowedActorActivity.G;
                ((com.newleaf.app.android.victor.profile.actor.a) ((MyFollowedActorActivity) obj).D()).j(false);
                break;
            default:
                ((com.newleaf.app.android.victor.profile.myprops.props.a) ((MyPropsFragment) obj).l()).j(false);
                break;
        }
    }

    @Override // defpackage.y9
    public void onActivityResult(Object obj) {
        c cVar = (c) this.b;
        ((ActivityResult) obj).getClass();
        h hVar = cVar.b;
        Pair pair = hVar.q;
        hVar.q = null;
        if (cVar.f2237i || !Intrinsics.b(pair, new Pair(xxa.a.A(), cVar.f2236h.a()))) {
            return;
        }
        e eVar = cVar.g;
        eVar.getClass();
        zy5.a.f("PlayStatistics", "[task] 主动刷新 book=" + eVar.q + ", hasCycle=" + (eVar.o != null));
        kt7 kt7Var = eVar.o;
        if (kt7Var == null || eVar.q(SystemClock.elapsedRealtime())) {
            return;
        }
        eVar.z(kt7Var);
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public void onAdRevenuePaid(MaxAd maxAd) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 11:
                MaxBanner._init_$lambda$0((MaxBanner) obj, maxAd);
                break;
            case 12:
                MaxInterstitial._init_$lambda$0((MaxInterstitial) obj, maxAd);
                break;
            case 13:
                MaxReward._init_$lambda$0((MaxReward) obj, maxAd);
                break;
            default:
                MaxSplash._init_$lambda$0((MaxSplash) obj, maxAd);
                break;
        }
    }

    @Override // com.android.billingclient.api.BillingProgramReportingDetailsListener
    public void onCreateBillingProgramReportingDetailsResponse(BillingResult billingResult, BillingProgramReportingDetails billingProgramReportingDetails) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 2:
                ma4 ma4Var = (ma4) obj;
                billingResult.getClass();
                if (billingResult.getResponseCode() != 0) {
                    ma4Var.invoke(null, Integer.valueOf(billingResult.getResponseCode()));
                } else {
                    ma4Var.invoke(billingProgramReportingDetails != null ? billingProgramReportingDetails.getExternalTransactionToken() : null, Integer.valueOf(billingResult.getResponseCode()));
                }
                break;
            default:
                com.newleaf.app.android.victor.paylib.iap.c cVar = (com.newleaf.app.android.victor.paylib.iap.c) obj;
                billingResult.getClass();
                rv.S("cms_pay", "US pay create token responseCode= " + billingResult.getResponseCode());
                if (billingResult.getResponseCode() != 0) {
                    com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                    String str = "3013 " + billingResult.getResponseCode();
                    cVar2.getClass();
                    com.newleaf.app.android.victor.report.kissreport.c.s(cVar2, str, "doGooglePay  --> createProgramToken error", "pay", "", "", 0, 0, "", "", null, 512);
                    cVar.invoke(null, Integer.valueOf(billingResult.getResponseCode()));
                } else {
                    String externalTransactionToken = billingProgramReportingDetails != null ? billingProgramReportingDetails.getExternalTransactionToken() : null;
                    rv.S("cms_pay", "create token = " + externalTransactionToken);
                    cVar.invoke(externalTransactionToken, Integer.valueOf(billingResult.getResponseCode()));
                }
                break;
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.OnNativeAdLoadedListener
    public void onNativeAdLoaded(NativeAd nativeAd) {
        ((PremiumNativeAd) this.b).lambda$loadNativeAdMapper$0(nativeAd);
    }

    @Override // com.google.android.gms.ads.OnPaidEventListener
    public void onPaidEvent(AdValue adValue) {
        ResponseInfo responseInfo;
        ResponseInfo responseInfo2;
        AdapterResponseInfo loadedAdapterResponseInfo;
        c55 c55Var = (c55) this.b;
        adValue.getClass();
        try {
            long valueMicros = adValue.getValueMicros();
            String currencyCode = adValue.getCurrencyCode();
            currencyCode.getClass();
            int precisionType = adValue.getPrecisionType();
            String str = c55Var.c;
            InterstitialAd interstitialAd = c55Var.b;
            ResponseInfo responseInfo3 = interstitialAd != null ? interstitialAd.getResponseInfo() : null;
            String adSourceName = (responseInfo3 == null || (loadedAdapterResponseInfo = responseInfo3.getLoadedAdapterResponseInfo()) == null) ? null : loadedAdapterResponseInfo.getAdSourceName();
            String mediationAdapterClassName = responseInfo3 != null ? responseInfo3.getMediationAdapterClassName() : null;
            if (adSourceName == null || adSourceName.length() == 0) {
                adSourceName = (mediationAdapterClassName == null || mediationAdapterClassName.length() == 0) ? "unknown" : mediationAdapterClassName;
            }
            rv.r(str, "Interstitial: " + yz0.h("adSource=", adSourceName, "  ") + "On Paid Event, adUnitId=" + c55Var.a + "   valueMicros=" + valueMicros + ", currencyCode=" + currencyCode + ", precision=" + precisionType + "  adListener = " + c55Var.d);
            InterstitialAd interstitialAd2 = c55Var.b;
            interstitialAd2.getClass();
            AdapterResponseInfo loadedAdapterResponseInfo2 = interstitialAd2.getResponseInfo().getLoadedAdapterResponseInfo();
            loadedAdapterResponseInfo2.getClass();
            String adSourceName2 = loadedAdapterResponseInfo2.getAdSourceName();
            adSourceName2.getClass();
            String adSourceId = loadedAdapterResponseInfo2.getAdSourceId();
            adSourceId.getClass();
            String adSourceInstanceName = loadedAdapterResponseInfo2.getAdSourceInstanceName();
            adSourceInstanceName.getClass();
            String adSourceInstanceId = loadedAdapterResponseInfo2.getAdSourceInstanceId();
            adSourceInstanceId.getClass();
            HashMap map = new HashMap();
            map.put("valueMicros", Long.valueOf(valueMicros));
            map.put(AppsFlyerProperties.CURRENCY_CODE, currencyCode);
            map.put("precision", Integer.valueOf(precisionType));
            map.put(HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, c55Var.a);
            map.put("adSourceName", adSourceName2);
            map.put("adSourceId", adSourceId);
            map.put("adSourceInstanceName", adSourceInstanceName);
            map.put("adSourceInstanceId", adSourceInstanceId);
            String string = map.toString();
            string.getClass();
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            String str2 = c55Var.a;
            InterstitialAd interstitialAd3 = c55Var.b;
            String mediationAdapterClassName2 = (interstitialAd3 == null || (responseInfo2 = interstitialAd3.getResponseInfo()) == null) ? null : responseInfo2.getMediationAdapterClassName();
            AdReportInfo adReportInfo = c55Var.e;
            String storyId = adReportInfo != null ? adReportInfo.getStoryId() : null;
            AdReportInfo adReportInfo2 = c55Var.e;
            String chapterId = adReportInfo2 != null ? adReportInfo2.getChapterId() : null;
            AdReportInfo adReportInfo3 = c55Var.e;
            Integer numValueOf = adReportInfo3 != null ? Integer.valueOf(adReportInfo3.getChapOrder()) : null;
            AdReportInfo adReportInfo4 = c55Var.e;
            String tBookId = adReportInfo4 != null ? adReportInfo4.getTBookId() : null;
            AdReportInfo adReportInfo5 = c55Var.e;
            String playTraceId = adReportInfo5 != null ? adReportInfo5.getPlayTraceId() : null;
            InterstitialAd interstitialAd4 = c55Var.b;
            com.newleaf.app.android.victor.report.kissreport.c.n1(cVar, "impression", 0, 20006, str2, mediationAdapterClassName2, string, storyId, chapterId, numValueOf, tBookId, null, null, null, null, 0, playTraceId, (interstitialAd4 == null || (responseInfo = interstitialAd4.getResponseInfo()) == null) ? null : responseInfo.getResponseId(), null, null, null, null, null, null, null, null, null, 67009536);
            Lazy lazy = lj3.a;
            double d = valueMicros / 1000000.0d;
            AdReportInfo adReportInfo6 = c55Var.e;
            lj3.a(adReportInfo6 != null ? adReportInfo6.getStoryId() : null, d);
            AdReportInfo adReportInfo7 = c55Var.e;
            com.newleaf.app.android.victor.report.kissreport.a.a(adReportInfo7 != null ? adReportInfo7.getStoryId() : null, d);
            HashMap map2 = new HashMap();
            map2.put(AdRevenueScheme.COUNTRY, "US");
            map2.put("ad_unit", c55Var.a);
            map2.put("ad_type", AppsFlyerAdNetworkEventType.INTERSTITIAL.toString());
            map2.put(AdRevenueScheme.PLACEMENT, "place");
            MediationNetwork mediationNetwork = MediationNetwork.GOOGLE_ADMOB;
            String currencyCode2 = Currency.getInstance(Locale.US).getCurrencyCode();
            currencyCode2.getClass();
            AppsFlyerLib.getInstance().logAdRevenue(new AFAdRevenueData(adSourceName2, mediationNetwork, currencyCode2, d), map2);
            jna.a0(adValue);
            uc ucVar = c55Var.d;
            if (ucVar != null) {
                ucVar.A(string, d, c55Var.a, AdFormat.REWARDED);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public void onUserEarnedReward(RewardItem rewardItem) {
        ((PremiumRewardedAd) this.b).lambda$showRewarded$0(rewardItem);
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        lm4 lm4Var = (lm4) this.b;
        view.getClass();
        return (ktb) lm4Var.invoke(view, ktbVar);
    }

    @Override // defpackage.q44
    public Object apply(Object obj) {
        return ((pq6) ((l76) this.b).d).d.get(obj);
    }
}
