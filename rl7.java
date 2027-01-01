package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.location.LocationManager;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleService;
import coil.request.CachePolicy;
import coil.request.NullRequestDataException;
import coil.size.Scale;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.aliyun.sls.android.network_diagnosis.NetSpeedDiagnosis;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.interstitial.InterstitialAd;
import com.cms.ad.sdk.api.interstitial.InterstitialAdCallback;
import com.cms.ad.sdk.api.reward.RewardAd;
import com.cms.ad.sdk.api.reward.RewardAdCallback;
import com.explorestack.protobuf.Struct;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.encoders.EncodingException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.PurchaseFailReportInfo;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.c;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.config.ExtrasKt;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import com.newleaf.app.android.victor.webReward.WebProtocol;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import io.bidmachine.AdsType;
import io.bidmachine.TrackEventType;
import io.bidmachine.iab.mraid.MraidAdView;
import io.bidmachine.iab.mraid.MraidWebView;
import io.bidmachine.media3.common.b;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.rendering.internal.controller.d;
import io.bidmachine.rendering.model.EventType;
import io.bidmachine.s;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class rl7 implements y89, z89, ah2, tz6, InterstitialAdCallback, RewardAdCallback, sb6, nc8, c07, xo6, yz6, qf9, OnCompleteListener {
    public static rl7 e;
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;

    public rl7(String str, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                nx3 nx3Var = new nx3();
                nx3Var.k = str;
                this.b = new ox3(nx3Var);
                break;
            default:
                mx3 mx3Var = new mx3();
                mx3Var.l = rk6.p("video/mp2t");
                mx3Var.m = rk6.p(str);
                this.b = new b(mx3Var);
                break;
        }
    }

    public static final void P(rl7 rl7Var, Network network, boolean z) {
        Unit unit;
        boolean z2;
        boolean z3 = false;
        for (Network network2 : ((ConnectivityManager) rl7Var.b).getAllNetworks()) {
            if (Intrinsics.b(network2, network)) {
                z2 = z;
            } else {
                NetworkCapabilities networkCapabilities = ((ConnectivityManager) rl7Var.b).getNetworkCapabilities(network2);
                z2 = networkCapabilities != null && networkCapabilities.hasCapability(12);
            }
            if (z2) {
                z3 = true;
                break;
            }
        }
        f5a f5aVar = (f5a) rl7Var.c;
        if (((coil.b) f5aVar.b.get()) != null) {
            f5aVar.d = z3;
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            f5aVar.a();
        }
    }

    public static pb3 X(vt4 vt4Var, Throwable th) {
        if (th instanceof NullRequestDataException) {
            vt4Var.getClass();
            ma2 ma2Var = vt4Var.z;
            ma2Var.getClass();
            ma2 ma2Var2 = g.a;
            ma2Var.getClass();
        } else {
            vt4Var.z.getClass();
            ma2 ma2Var3 = g.a;
        }
        return new pb3(null, vt4Var, th);
    }

    public static rl7 Z(Context context) {
        if (e == null) {
            Context applicationContext = context.getApplicationContext();
            e = new rl7(applicationContext, (LocationManager) applicationContext.getSystemService(RequestParameters.SUBRESOURCE_LOCATION));
        }
        return e;
    }

    public static boolean a0(vt4 vt4Var, Bitmap.Config config) {
        if (!x20.B(config)) {
            return true;
        }
        if (!vt4Var.k) {
            return false;
        }
        r7a r7aVar = vt4Var.c;
        if (!(r7aVar instanceof qu4)) {
            return true;
        }
        ImageView imageView = ((qu4) r7aVar).b;
        return !imageView.isAttachedToWindow() || imageView.isHardwareAccelerated();
    }

    public static void e0() {
        if (Build.VERSION.SDK_INT >= 29) {
            throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
        }
    }

    @Override // defpackage.sb6
    public void A(int i2, boolean z) {
        ((MediaCodec) this.b).releaseOutputBuffer(i2, z);
    }

    @Override // defpackage.xo6
    public void B(MraidAdView mraidAdView, boolean z) {
        ((io.bidmachine.rendering.internal.event.b) this.d).b(EventType.OnUseCustomClose, Boolean.valueOf(z), a.b(Boolean.valueOf(z)));
    }

    @Override // defpackage.sb6
    public void C(int i2, vw1 vw1Var, long j) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i2, 0, vw1Var.f4426i, j, 0);
    }

    @Override // defpackage.sb6
    public void D(rc6 rc6Var, Handler handler) {
        ((MediaCodec) this.b).setOnFrameRenderedListener(new c10(this, rc6Var, 1), handler);
    }

    @Override // defpackage.xo6
    public void E(MraidAdView mraidAdView, String str, Point point) {
        mraidAdView.getClass();
        str.getClass();
        ((io.bidmachine.rendering.internal.event.b) this.d).b(EventType.OnNavigate, str, oz.v(new Object[]{str, point != null ? io.bidmachine.rendering.utils.a.b(mraidAdView, point) : null}));
    }

    @Override // defpackage.xo6
    public void F(MraidAdView mraidAdView) {
        q3c q3cVar = (q3c) this.c;
        syb sybVar = (syb) this.b;
        q3cVar.getClass();
        d dVar = q3cVar.b;
        mq5.b(dVar.b, "AdElement (" + sybVar + ") - onAdFormExpandLoadFailed", false, new Object[0]);
        u4c u4cVar = dVar.w;
        if (u4cVar != null) {
            u4cVar.e();
        }
    }

    @Override // defpackage.nc8
    public void G(WebPayConfig webPayConfig) {
        int i2 = this.a;
    }

    @Override // defpackage.xo6
    public void I(MraidAdView mraidAdView, yq4 yq4Var) {
        ((q3c) this.c).e((syb) this.b, new eb3(yq4Var.b));
    }

    @Override // defpackage.xo6
    public void J(MraidAdView mraidAdView, String str) {
        str.getClass();
    }

    @Override // defpackage.xo6
    public void K(MraidAdView mraidAdView) {
        ((io.bidmachine.rendering.internal.event.b) this.d).b(EventType.OnExpand, null, null);
    }

    @Override // defpackage.xo6
    public void L(MraidAdView mraidAdView, String str, WebView webView, boolean z) {
        str.getClass();
        webView.getClass();
        ((q3c) this.c).c((syb) this.b);
    }

    @Override // defpackage.xo6
    public void M(MraidAdView mraidAdView, String str) {
        mraidAdView.getClass();
        str.getClass();
        E(mraidAdView, str, null);
    }

    @Override // defpackage.nc8
    public void N(final int i2, final String str, final Integer num, final WebPayConfig webPayConfig) {
        final WebActivity webActivity;
        String pageName;
        String sceneName;
        String pageName2;
        String sceneName2;
        Context context;
        String sceneName3;
        String pageName3;
        switch (this.a) {
            case 21:
                WeakReference weakReference = ((vmb) this.d).a;
                if (weakReference != null && (webActivity = (WebActivity) weakReference.get()) != null) {
                    final WebActivity webActivity2 = (WebActivity) this.b;
                    webActivity.runOnUiThread(new Runnable() { // from class: umb
                        @Override // java.lang.Runnable
                        public final void run() {
                            WebActivity webActivity3 = webActivity;
                            Lazy lazy = webActivity3.J;
                            int i3 = i2;
                            WebActivity webActivity4 = webActivity2;
                            switch (i3) {
                                case 102:
                                    ((xw5) lazy.getValue()).dismiss();
                                    rea.h(webActivity3, R.string.pay_cancel);
                                    break;
                                case 103:
                                    ((xw5) lazy.getValue()).dismiss();
                                    na4.a.c = null;
                                    rea.h(webActivity3, R.string.google_pay_not_available);
                                    break;
                                case 104:
                                case 107:
                                default:
                                    ((xw5) lazy.getValue()).dismiss();
                                    PurchaseFailReportInfo purchaseFailReportInfo = new PurchaseFailReportInfo();
                                    purchaseFailReportInfo.setSceneName("main_scene");
                                    purchaseFailReportInfo.setPageName("store");
                                    purchaseFailReportInfo.setSkuPayType(11);
                                    new oc2(webActivity3, purchaseFailReportInfo, webPayConfig, num, (nc8) null).s();
                                    break;
                                case 105:
                                    new sc8(webActivity4, "main_scene", "store", (String) null, (String) null, (Integer) null, new smb(webActivity3, 5), 120).show();
                                    break;
                                case 106:
                                    ((xw5) lazy.getValue()).dismiss();
                                    break;
                                case 108:
                                    com.newleaf.app.android.victor.dialog.control.a.a(webActivity4, "main_scene", "store", null, null, null, str, null, null, new smb(webActivity3, 6), 440);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            default:
                WebProtocol webProtocol = (WebProtocol) this.d;
                WebFragment2 webFragment2 = (WebFragment2) this.c;
                if (i2 != 108 && i2 != 102) {
                    String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 2, str, webProtocol.getName(), new rc8("2")));
                    json.getClass();
                    EarnRewardWebView earnRewardWebView = webFragment2.g;
                    if (earnRewardWebView != null) {
                        earnRewardWebView.a(json);
                    }
                }
                if (i2 == 4) {
                    Context context2 = webFragment2.getContext();
                    if (context2 != null) {
                        rea.j(context2.getString(R.string.v_subscribe_restore_none));
                    }
                    break;
                } else if (i2 == 102) {
                    Context context3 = webFragment2.getContext();
                    if (context3 != null) {
                        rea.j(context3.getString(R.string.pay_cancel));
                    }
                    String json2 = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 2, str, webProtocol.getName(), new rc8(ExtrasKt.KISS_TYPE_COMIC_STR)));
                    json2.getClass();
                    EarnRewardWebView earnRewardWebView2 = webFragment2.g;
                    if (earnRewardWebView2 != null) {
                        earnRewardWebView2.a(json2);
                    }
                    break;
                } else if (i2 == 103) {
                    Context context4 = webFragment2.getContext();
                    if (context4 != null) {
                        rea.j(context4.getString(R.string.google_pay_not_available));
                    }
                    na4.a.c = null;
                    break;
                } else {
                    String str2 = "";
                    if (i2 == 105) {
                        Context context5 = webFragment2.getContext();
                        if (context5 != null) {
                            WebPageParams webPageParams = webFragment2.l;
                            String str3 = (webPageParams == null || (sceneName = webPageParams.getSceneName()) == null) ? "" : sceneName;
                            WebPageParams webPageParams2 = webFragment2.l;
                            new sc8(context5, str3, (webPageParams2 == null || (pageName = webPageParams2.getPageName()) == null) ? "" : pageName, (String) null, (String) null, (Integer) null, (Function0) null, 248).show();
                        }
                        break;
                    } else if (i2 != 106) {
                        if (i2 == 108) {
                            FragmentActivity activity = webFragment2.getActivity();
                            if (activity != null) {
                                VipSkuDetail vipSkuDetail = (VipSkuDetail) this.b;
                                WebPageParams webPageParams3 = webFragment2.l;
                                String str4 = (webPageParams3 == null || (sceneName2 = webPageParams3.getSceneName()) == null) ? "" : sceneName2;
                                WebPageParams webPageParams4 = webFragment2.l;
                                com.newleaf.app.android.victor.dialog.control.a.a(activity, str4, (webPageParams4 == null || (pageName2 = webPageParams4.getPageName()) == null) ? "" : pageName2, null, null, null, str, new ft6(vipSkuDetail, 27, webFragment2, webProtocol), new enb(webProtocol, webFragment2), null, 568);
                            }
                            break;
                        } else if (i2 != 109 && (context = webFragment2.getContext()) != null) {
                            PurchaseFailReportInfo purchaseFailReportInfo = new PurchaseFailReportInfo();
                            WebPageParams webPageParams5 = webFragment2.l;
                            if (webPageParams5 == null || (sceneName3 = webPageParams5.getSceneName()) == null) {
                                sceneName3 = "";
                            }
                            purchaseFailReportInfo.setSceneName(sceneName3);
                            WebPageParams webPageParams6 = webFragment2.l;
                            if (webPageParams6 != null && (pageName3 = webPageParams6.getPageName()) != null) {
                                str2 = pageName3;
                            }
                            purchaseFailReportInfo.setPageName(str2);
                            purchaseFailReportInfo.setSkuPayType(11);
                            new oc2(context, purchaseFailReportInfo, webPayConfig, num, this).s();
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // defpackage.xo6
    public void Q(MraidAdView mraidAdView) {
        ((syb) this.b).q();
    }

    @Override // defpackage.xo6
    public boolean R(MraidAdView mraidAdView, MraidWebView mraidWebView, hp6 hp6Var, boolean z) {
        mraidWebView.getClass();
        return true;
    }

    public String S(String str, long j, int i2, long j2) {
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.c;
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        while (true) {
            int size = arrayList2.size();
            ArrayList arrayList3 = (ArrayList) this.b;
            if (i3 >= size) {
                sb.append((String) arrayList3.get(arrayList2.size()));
                return sb.toString();
            }
            sb.append((String) arrayList3.get(i3));
            if (((Integer) arrayList2.get(i3)).intValue() == 1) {
                sb.append(str);
            } else if (((Integer) arrayList2.get(i3)).intValue() == 2) {
                sb.append(String.format(Locale.US, (String) arrayList.get(i3), Long.valueOf(j)));
            } else if (((Integer) arrayList2.get(i3)).intValue() == 3) {
                sb.append(String.format(Locale.US, (String) arrayList.get(i3), Integer.valueOf(i2)));
            } else if (((Integer) arrayList2.get(i3)).intValue() == 4) {
                sb.append(String.format(Locale.US, (String) arrayList.get(i3), Long.valueOf(j2)));
            }
            i3++;
        }
    }

    public void V(fi3 fi3Var, fla flaVar) {
        cha[] chaVarArr = (cha[]) this.c;
        for (int i2 = 0; i2 < chaVarArr.length; i2++) {
            flaVar.d();
            flaVar.e();
            cha chaVarTrack = fi3Var.track(flaVar.e, 3);
            b bVar = (b) ((List) this.b).get(i2);
            String str = bVar.n;
            bxb.g("Invalid closed caption MIME type provided: " + str, MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str));
            String str2 = bVar.a;
            if (str2 == null) {
                flaVar.e();
                str2 = (String) flaVar.f;
            }
            mx3 mx3Var = new mx3();
            mx3Var.a = str2;
            mx3Var.l = rk6.p("video/mp2t");
            mx3Var.m = rk6.p(str);
            mx3Var.e = bVar.e;
            mx3Var.d = bVar.d;
            mx3Var.H = bVar.I;
            mx3Var.p = bVar.q;
            dv9.t(mx3Var, chaVarTrack);
            chaVarArr[i2] = chaVarTrack;
        }
    }

    public void W(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap map = (HashMap) this.b;
        lb8 lb8Var = new lb8(byteArrayOutputStream, map, (HashMap) this.c, (qb7) this.d);
        if (obj == null) {
            return;
        }
        qb7 qb7Var = (qb7) map.get(obj.getClass());
        if (qb7Var != null) {
            qb7Var.a(obj, lb8Var);
            return;
        }
        throw new EncodingException("No encoder for " + obj.getClass());
    }

    public Object Y() {
        long id = Thread.currentThread().getId();
        if (id == androidx.compose.runtime.a.b) {
            return this.d;
        }
        aca acaVar = (aca) ((AtomicReference) this.b).get();
        int iA = acaVar.a(id);
        if (iA >= 0) {
            return acaVar.c[iA];
        }
        return null;
    }

    @Override // defpackage.z89
    public void a(hl7 hl7Var) {
        long jC;
        long j;
        jna.i((tda) this.c);
        int i2 = iya.a;
        tda tdaVar = (tda) this.c;
        synchronized (tdaVar) {
            try {
                long j2 = tdaVar.c;
                jC = j2 != C.TIME_UNSET ? j2 + tdaVar.b : tdaVar.c();
            } catch (Throwable th) {
                throw th;
            }
        }
        tda tdaVar2 = (tda) this.c;
        synchronized (tdaVar2) {
            j = tdaVar2.b;
        }
        if (jC == C.TIME_UNSET || j == C.TIME_UNSET) {
            return;
        }
        ox3 ox3Var = (ox3) this.b;
        if (j != ox3Var.p) {
            nx3 nx3VarA = ox3Var.a();
            nx3VarA.o = j;
            ox3 ox3Var2 = new ox3(nx3VarA);
            this.b = ox3Var2;
            ((dha) this.d).b(ox3Var2);
        }
        int iA = hl7Var.a();
        ((dha) this.d).d(iA, hl7Var);
        ((dha) this.d).c(jC, 1, iA, 0, null);
    }

    @Override // defpackage.sb6
    public void b(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    public void b0(Activity activity, qtb qtbVar) {
        WeakHashMap weakHashMap = (WeakHashMap) this.d;
        activity.getClass();
        ReentrantLock reentrantLock = (ReentrantLock) this.c;
        reentrantLock.lock();
        try {
            if (qtbVar.equals((qtb) weakHashMap.get(activity))) {
                reentrantLock.unlock();
                return;
            }
            reentrantLock.unlock();
            for (yk9 yk9Var : ((zk9) ((du4) this.b).a).b) {
                if (yk9Var.a.equals(activity)) {
                    yk9Var.c = qtbVar;
                    yk9Var.b.accept(qtbVar);
                }
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // defpackage.sb6
    public void c(int i2, long j) {
        ((MediaCodec) this.b).releaseOutputBuffer(i2, j);
    }

    public kh7 c0(vt4 vt4Var, jm9 jm9Var) {
        Bitmap.Config config = ((vt4Var.f.isEmpty() || oz.u(i.a, vt4Var.d)) && a0(vt4Var, vt4Var.d) && ((tv) this.d).d(jm9Var)) ? vt4Var.d : Bitmap.Config.ARGB_8888;
        CachePolicy cachePolicy = ((f5a) this.c).d ? vt4Var.p : CachePolicy.DISABLED;
        boolean z = vt4Var.l && vt4Var.f.isEmpty() && config != Bitmap.Config.ALPHA_8;
        d12 d12Var = jm9Var.a;
        un2 un2Var = un2.q;
        return new kh7(vt4Var.a, config, jm9Var, (d12Var.equals(un2Var) || jm9Var.b.equals(un2Var)) ? Scale.FIT : vt4Var.w, g.a(vt4Var), z, vt4Var.m, vt4Var.f4416h, vt4Var.f4417i, vt4Var.x, vt4Var.n, vt4Var.o, cachePolicy);
    }

    @Override // defpackage.sb6
    public int d(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        MediaCodec mediaCodec = (MediaCodec) this.b;
        do {
            iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && iya.a < 21) {
                this.d = mediaCodec.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    public void d0(Lifecycle$Event lifecycle$Event) {
        je9 je9Var = (je9) this.d;
        if (je9Var != null) {
            je9Var.run();
        }
        je9 je9Var2 = new je9((fs5) this.b, lifecycle$Event);
        this.d = je9Var2;
        ((Handler) this.c).postAtFrontOfQueue(je9Var2);
    }

    @Override // defpackage.sb6
    public void e(int i2, int i3, long j, int i4) {
        ((MediaCodec) this.b).queueInputBuffer(i2, 0, i3, j, i4);
    }

    @Override // defpackage.sb6
    public MediaFormat f() {
        return ((MediaCodec) this.b).getOutputFormat();
    }

    public void f0(Object obj) {
        long id = Thread.currentThread().getId();
        if (id == androidx.compose.runtime.a.b) {
            this.d = obj;
            return;
        }
        synchronized (this.c) {
            aca acaVar = (aca) ((AtomicReference) this.b).get();
            int iA = acaVar.a(id);
            if (iA >= 0) {
                acaVar.c[iA] = obj;
            } else {
                ((AtomicReference) this.b).set(acaVar.b(id, obj));
                Unit unit = Unit.a;
            }
        }
    }

    @Override // defpackage.sb6
    public void flush() {
        ((MediaCodec) this.b).flush();
    }

    @Override // defpackage.sb6
    public ByteBuffer g(int i2) {
        return iya.a >= 21 ? ((MediaCodec) this.b).getInputBuffer(i2) : ((ByteBuffer[]) this.c)[i2];
    }

    public void g0(int i2, int[] iArr, String[] strArr, int[] iArr2) {
        ((String[][]) this.b)[i2] = strArr;
        ((int[][]) this.c)[i2] = iArr;
        ((int[][]) this.d)[i2] = iArr2;
    }

    @Override // defpackage.sb6
    public void h(Surface surface) {
        ((MediaCodec) this.b).setOutputSurface(surface);
    }

    public void h0(uha uhaVar, TrackEventType trackEventType, sga sgaVar, AdsType adsType, eb0 eb0Var, ac3 ac3Var) {
        long jCurrentTimeMillis;
        long j;
        ac3 ac3Var2;
        String str;
        Double d;
        Struct structBuild;
        boolean z;
        ac3 ac3Var3;
        eb0 eb0Var2 = eb0Var;
        oz6 oz6Var = (oz6) this.b;
        trackEventType.getClass();
        if (eb0Var2 == null || eb0Var2.c) {
            if (sgaVar != null) {
                long j2 = sgaVar.a;
                jCurrentTimeMillis = sgaVar.b;
                j = j2;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
                j = jCurrentTimeMillis;
            }
            if (ac3Var != null) {
                z = ac3Var.a;
                String str2 = ac3Var.b;
                Double d2 = ac3Var.c;
                Struct.Builder builder = ac3Var.d;
                structBuild = builder != null ? builder.build() : null;
                d = d2;
                str = str2;
                ac3Var2 = null;
            } else {
                ac3Var2 = null;
                str = null;
                d = null;
                structBuild = null;
                z = false;
            }
            int actionValue = trackEventType.getActionValue();
            ac3Var3 = ac3Var2;
            if (oz6.K(uhaVar.getEventConfiguration(), actionValue, z, j, jCurrentTimeMillis, adsType, str, d, structBuild, eb0Var2)) {
                eb0Var2 = eb0Var;
            } else {
                eb0Var2 = eb0Var;
                oz6.K((AdExtension.EventConfiguration) oz6Var.b, actionValue, z, j, jCurrentTimeMillis, adsType, str, d, structBuild, eb0Var2);
            }
        } else {
            ac3Var3 = null;
        }
        ((s) this.d).getClass();
        if (eb0Var2 == null) {
            rf9 rf9Var = (rf9) uhaVar;
            ArrayList arrayListC = s.c(rf9Var, trackEventType);
            ArrayList arrayListC2 = s.c(rf9Var, TrackEventType.TrackingError);
            if (arrayListC == null) {
                return;
            }
            az5.a(new eya(trackEventType, 21));
            int size = arrayListC.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListC.get(i2);
                i2++;
                s.d(s.b((String) obj, sgaVar, trackEventType.getActionValue(), -1, ac3Var), new rl7(arrayListC2, 26, sgaVar, trackEventType));
            }
            return;
        }
        rf9 rf9Var2 = (rf9) uhaVar;
        ArrayList arrayListC3 = s.c(rf9Var2, TrackEventType.Error);
        ArrayList arrayListC4 = s.c(rf9Var2, TrackEventType.TrackingError);
        int actionValue2 = trackEventType.getActionValue();
        if (arrayListC3 != null && eb0Var2.c) {
            az5.a(new hd3(actionValue2, eb0Var2, 1));
            int size2 = arrayListC3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayListC3.get(i3);
                i3++;
                s.d(s.b((String) obj2, sgaVar, actionValue2, eb0Var2.a, ac3Var3), new ah6(28, arrayListC4, sgaVar));
            }
        }
    }

    @Override // defpackage.y89
    public void i(gl7 gl7Var) {
        long jD;
        long j;
        bxb.n((sda) this.c);
        int i2 = jya.a;
        sda sdaVar = (sda) this.c;
        synchronized (sdaVar) {
            try {
                long j2 = sdaVar.c;
                jD = j2 != C.TIME_UNSET ? j2 + sdaVar.b : sdaVar.d();
            } catch (Throwable th) {
                throw th;
            }
        }
        sda sdaVar2 = (sda) this.c;
        synchronized (sdaVar2) {
            j = sdaVar2.b;
        }
        if (jD == C.TIME_UNSET || j == C.TIME_UNSET) {
            return;
        }
        b bVar = (b) this.b;
        if (j != bVar.s) {
            mx3 mx3VarA = bVar.a();
            mx3VarA.r = j;
            b bVar2 = new b(mx3VarA);
            this.b = bVar2;
            ((cha) this.d).d(bVar2);
        }
        int iA = gl7Var.a();
        ((cha) this.d).a(gl7Var, iA, 0);
        ((cha) this.d).c(jD, 1, iA, 0, null);
    }

    public void i0() {
        LinkedHashMap linkedHashMap = ((d59) this.b).c;
        String str = (String) this.c;
        List list = (List) linkedHashMap.remove(str);
        if (list != null) {
            list.remove((Function0) this.d);
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        linkedHashMap.put(str, list);
    }

    @Override // defpackage.z89
    public void j(tda tdaVar, gi3 gi3Var, fla flaVar) {
        this.c = tdaVar;
        flaVar.d();
        flaVar.e();
        dha dhaVarMo564track = gi3Var.mo564track(flaVar.e, 5);
        this.d = dhaVarMo564track;
        dhaVarMo564track.b((ox3) this.b);
    }

    @Override // defpackage.y89
    public void k(sda sdaVar, fi3 fi3Var, fla flaVar) {
        this.c = sdaVar;
        flaVar.d();
        flaVar.e();
        cha chaVarTrack = fi3Var.track(flaVar.e, 5);
        this.d = chaVarTrack;
        chaVarTrack.d((b) this.b);
    }

    @Override // defpackage.sb6
    public int l() {
        return ((MediaCodec) this.b).dequeueInputBuffer(0L);
    }

    @Override // defpackage.sb6
    public ByteBuffer m(int i2) {
        return iya.a >= 21 ? ((MediaCodec) this.b).getOutputBuffer(i2) : ((ByteBuffer[]) this.d)[i2];
    }

    @Override // defpackage.xo6
    public void n(MraidAdView mraidAdView) {
        q3c q3cVar = (q3c) this.c;
        syb sybVar = (syb) this.b;
        q3cVar.getClass();
        d dVar = q3cVar.b;
        mq5.b(dVar.b, "AdElement (" + sybVar + ") - onAdFormExpandLoadStart", false, new Object[0]);
        u4c u4cVar = dVar.w;
        if (u4cVar != null) {
            u4cVar.a();
        }
    }

    @Override // defpackage.yz6
    public void o(Object obj) {
        eb0 eb0VarC = (eb0) obj;
        if (eb0VarC == null) {
            eb0VarC = eb0.c("Failed to track URL");
        }
        s.e((List) this.b, (sga) this.c, ((TrackEventType) this.d).getActionValue(), eb0VarC);
    }

    @Override // com.cms.ad.sdk.api.BaseAdCallback
    public void onClick() {
        switch (this.a) {
            case 7:
                InterstitialAd interstitialAd = (InterstitialAd) this.d;
                uc ucVar = (uc) this.c;
                if (ucVar != null) {
                    String adUnitId = interstitialAd.getAdUnitId();
                    AdFromChannel adFromChannel = c.a;
                    ucVar.d(adUnitId, interstitialAd.getAdChannel(), AdFormat.INTERSTITIAL);
                }
                break;
            default:
                RewardAd rewardAd = (RewardAd) this.d;
                uc ucVar2 = (uc) this.c;
                if (ucVar2 != null) {
                    String adUnitId2 = rewardAd.getAdUnitId();
                    AdFromChannel adFromChannel2 = c.a;
                    ucVar2.d(adUnitId2, rewardAd.getAdChannel(), AdFormat.REWARDED);
                }
                break;
        }
    }

    @Override // com.cms.ad.sdk.api.BaseAdCallback
    public void onClose() {
        switch (this.a) {
            case 7:
                InterstitialAd interstitialAd = (InterstitialAd) this.d;
                ((kc) this.b).b();
                uc ucVar = (uc) this.c;
                if (ucVar != null) {
                    String adUnitId = interstitialAd.getAdUnitId();
                    AdFromChannel adFromChannel = c.a;
                    ucVar.h(adUnitId, interstitialAd.getAdChannel(), AdFormat.INTERSTITIAL);
                }
                interstitialAd.destroy();
                break;
            default:
                RewardAd rewardAd = (RewardAd) this.d;
                ((kc) this.b).b();
                AdFromChannel adFromChannel2 = c.a;
                c.d();
                uc ucVar2 = (uc) this.c;
                if (ucVar2 != null) {
                    ucVar2.h(rewardAd.getAdUnitId(), rewardAd.getAdChannel(), AdFormat.REWARDED);
                }
                rewardAd.destroy();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        n19 n19Var = (n19) this.b;
        String str = (String) this.c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.d;
        synchronized (n19Var.a) {
            n19Var.a.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    @Override // com.cms.ad.sdk.api.BaseAdCallback
    public void onShowFail(AdError adError) {
        switch (this.a) {
            case 7:
                InterstitialAd interstitialAd = (InterstitialAd) this.d;
                adError.getClass();
                ((kc) this.b).b();
                uc ucVar = (uc) this.c;
                if (ucVar != null) {
                    uc.n(ucVar, new com.google.android.gms.ads.AdError(adError.getCode(), adError.getMessage(), ""), interstitialAd.getAdUnitId(), AdFormat.INTERSTITIAL, 4);
                }
                interstitialAd.destroy();
                break;
            default:
                RewardAd rewardAd = (RewardAd) this.d;
                adError.getClass();
                ((kc) this.b).b();
                AdFromChannel adFromChannel = c.a;
                c.d();
                uc ucVar2 = (uc) this.c;
                if (ucVar2 != null) {
                    uc.n(ucVar2, new com.google.android.gms.ads.AdError(adError.getCode(), adError.getMessage(), ""), rewardAd.getAdUnitId(), AdFormat.REWARDED, 4);
                }
                rewardAd.destroy();
                break;
        }
    }

    @Override // com.cms.ad.sdk.api.BaseAdCallback
    public void onShowSuccess() {
        switch (this.a) {
            case 7:
                ((kc) this.b).a();
                InterstitialAd interstitialAd = (InterstitialAd) this.d;
                uc ucVar = (uc) this.c;
                if (ucVar != null) {
                    String adUnitId = interstitialAd.getAdUnitId();
                    AdFromChannel adFromChannel = c.a;
                    ucVar.u(adUnitId, interstitialAd.getAdChannel(), AdFormat.INTERSTITIAL);
                }
                break;
            default:
                RewardAd rewardAd = (RewardAd) this.d;
                ((kc) this.b).a();
                AdFromChannel adFromChannel2 = c.a;
                c.d();
                uc ucVar2 = (uc) this.c;
                if (ucVar2 != null) {
                    ucVar2.u(rewardAd.getAdUnitId(), rewardAd.getAdChannel(), AdFormat.REWARDED);
                }
                break;
        }
    }

    @Override // defpackage.yz6
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
    }

    @Override // defpackage.nc8
    public void r(int i2, int i3, int i4, int i5, boolean z, Object obj, boolean z2, boolean z3) {
        WebActivity webActivity;
        String bookId;
        String chapId;
        Integer chapOrderId;
        FragmentActivity activity;
        switch (this.a) {
            case 21:
                ((WebActivity) this.b).M = true;
                HashMap map = new HashMap();
                map.put("trigger", (String) this.c);
                map.put(NotificationCompat.CATEGORY_STATUS, 1);
                String json = qc4.a.toJson(map);
                json.getClass();
                WeakReference weakReference = ((vmb) this.d).a;
                if (weakReference != null && (webActivity = (WebActivity) weakReference.get()) != null) {
                    webActivity.runOnUiThread(new mea(webActivity, i2, i3, json));
                    break;
                }
                break;
            default:
                WebProtocol webProtocol = (WebProtocol) this.d;
                WebFragment2 webFragment2 = (WebFragment2) this.c;
                VipSkuDetail vipSkuDetail = (VipSkuDetail) this.b;
                if (vipSkuDetail != null && vipSkuDetail.needShowToast() && (activity = webFragment2.getActivity()) != null) {
                    com.newleaf.app.android.victor.common.a.h(i2, activity, i3);
                }
                if ((vipSkuDetail != null ? vipSkuDetail.getVip_type() : 0) > 0) {
                    ix1 ix1Var = lt8.a.f2314i;
                    WebPageParams webPageParams = webFragment2.l;
                    Integer numValueOf = null;
                    if (webPageParams == null || (bookId = webPageParams.getBookId()) == null) {
                        bookId = ix1Var != null ? ix1Var.a : null;
                    }
                    WebPageParams webPageParams2 = webFragment2.l;
                    if (webPageParams2 == null || (chapId = webPageParams2.getChapId()) == null) {
                        chapId = ix1Var != null ? ix1Var.b : null;
                    }
                    WebPageParams webPageParams3 = webFragment2.l;
                    if (webPageParams3 != null && (chapOrderId = webPageParams3.getChapOrderId()) != null) {
                        numValueOf = chapOrderId;
                    } else if (ix1Var != null) {
                        numValueOf = Integer.valueOf(ix1Var.c);
                    }
                    WebFragment2.v(webFragment2, bookId, chapId, numValueOf);
                }
                EarnRewardWebView earnRewardWebView = webFragment2.g;
                if (earnRewardWebView != null) {
                    String json2 = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 0, null, webProtocol.getName(), new rc8("1"), 6, null));
                    json2.getClass();
                    earnRewardWebView.a(json2);
                }
                break;
        }
    }

    @Override // defpackage.sb6
    public void release() {
        this.c = null;
        this.d = null;
        ((MediaCodec) this.b).release();
    }

    @Override // defpackage.sb6
    public void setVideoScalingMode(int i2) {
        ((MediaCodec) this.b).setVideoScalingMode(i2);
    }

    @Override // defpackage.tz6
    public void shutdown() {
        ((ConnectivityManager) this.b).unregisterNetworkCallback((hi2) this.d);
    }

    @Override // defpackage.xo6
    public void t(MraidAdView mraidAdView) {
        ((io.bidmachine.rendering.internal.event.b) this.d).b(EventType.OnClose, null, null);
    }

    @Override // defpackage.xo6
    public void u(MraidAdView mraidAdView, yq4 yq4Var) {
        syb sybVar = (syb) this.b;
        sybVar.g.b(sybVar, new eb3(yq4Var.b));
    }

    @Override // defpackage.tz6
    public boolean v() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.b;
        for (Network network : connectivityManager.getAllNetworks()) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ah2
    public int w(Object obj, String str) {
        c7a c7aVar = (c7a) this.b;
        NetSpeedDiagnosis.lambda$startWithTag$0(((fz6) c7aVar).a, (String) this.c, this.d, str);
        return 0;
    }

    @Override // defpackage.xo6
    public void x(MraidAdView mraidAdView, String str) {
        mraidAdView.getClass();
        str.getClass();
        E(mraidAdView, str, null);
    }

    @Override // defpackage.xo6
    public void y(MraidAdView mraidAdView, yq4 yq4Var) {
        syb sybVar = (syb) this.b;
        sybVar.g.d(sybVar, new eb3(yq4Var.b));
    }

    @Override // defpackage.c07
    public void z(wj1 wj1Var) {
        Uri uriE;
        Context context = (Context) this.d;
        d2c d2cVar = (d2c) this.b;
        sxb sxbVar = (sxb) this.c;
        t78 t78Var = t78.d;
        if (wj1Var == null) {
            yna ynaVar = fra.a;
            fra.b(t78Var, sxbVar);
            return;
        }
        int i2 = wj1Var.b;
        if (i2 != 200 && i2 != 204) {
            yna ynaVar2 = fra.a;
            fra.b(t78Var, sxbVar);
            return;
        }
        String string = ((URL) wj1Var.c).toURI().toString();
        string.getClass();
        try {
            uriE = f94.E(string);
        } catch (Throwable unused) {
            uriE = null;
        }
        if (uriE == null) {
            yna ynaVar3 = fra.a;
            fra.b(t78Var, sxbVar);
        } else {
            if (!d2cVar.a(uriE)) {
                uwa.a(context, uriE, sxbVar);
                return;
            }
            WeakReference weakReference = f94.k;
            Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
            if (activity != null) {
                context = activity;
            }
            d2cVar.a(context, uriE, sxbVar);
        }
    }

    private final void T(WebPayConfig webPayConfig) {
    }

    private final void U(WebPayConfig webPayConfig) {
    }

    @Override // defpackage.xo6
    public void H(MraidAdView mraidAdView) {
    }

    @Override // defpackage.xo6
    public void q(MraidAdView mraidAdView) {
    }

    @Override // defpackage.xo6
    public void s(MraidAdView mraidAdView) {
    }

    @Override // defpackage.xo6
    public void O(MraidAdView mraidAdView, hp6 hp6Var) {
    }

    @Override // defpackage.xo6
    public void p(MraidAdView mraidAdView, h78 h78Var) {
    }

    public rl7(oz6 oz6Var) {
        this.a = 27;
        this.b = oz6Var;
        this.c = new ConcurrentHashMap();
        this.d = new s();
    }

    public rl7(syb sybVar, q3c q3cVar, io.bidmachine.rendering.internal.event.b bVar) {
        this.a = 25;
        q3cVar.getClass();
        this.b = sybVar;
        this.c = q3cVar;
        this.d = bVar;
    }

    public rl7(Context context, d2c d2cVar, sxb sxbVar) {
        this.a = 24;
        context.getClass();
        this.b = d2cVar;
        this.c = sxbVar;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.d = applicationContext;
    }

    public rl7(coil.b bVar, f5a f5aVar) {
        Object bv4Var;
        this.a = 6;
        this.b = bVar;
        this.c = f5aVar;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26) {
            boolean z = c.a;
        } else {
            if (!c.a) {
                if (i2 != 26 && i2 != 27) {
                    bv4Var = new bv4(true);
                } else {
                    bv4Var = new os5();
                }
            }
            this.d = bv4Var;
        }
        bv4Var = new bv4(false);
        this.d = bv4Var;
    }

    public rl7(LifecycleService lifecycleService) {
        this.a = 13;
        this.b = new fs5(lifecycleService);
        this.c = new Handler();
    }

    public rl7(List list) {
        this.a = 11;
        this.b = list;
        this.c = new cha[list.size()];
        this.d = new cy0(new da8(this, 17));
    }

    public /* synthetic */ rl7(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public rl7(Context context, LocationManager locationManager) {
        this.a = 18;
        this.d = new y1a();
        this.b = context;
        this.c = locationManager;
    }

    public rl7(ConnectivityManager connectivityManager, f5a f5aVar) {
        this.a = 5;
        this.b = connectivityManager;
        this.c = f5aVar;
        hi2 hi2Var = new hi2(this, 1);
        this.d = hi2Var;
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), hi2Var);
    }

    public rl7(int i2, String str, ArrayList arrayList, byte[] bArr) {
        List listUnmodifiableList;
        this.a = 17;
        this.b = str;
        if (arrayList == null) {
            listUnmodifiableList = Collections.EMPTY_LIST;
        } else {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        this.c = listUnmodifiableList;
        this.d = bArr;
    }

    public rl7(MediaCodec mediaCodec) {
        this.a = 16;
        this.b = mediaCodec;
        if (iya.a < 21) {
            this.c = mediaCodec.getInputBuffers();
            this.d = mediaCodec.getOutputBuffers();
        }
    }

    public rl7(u38 u38Var, ef efVar, razerdp.basepopup.a aVar) {
        this.a = 3;
        this.d = u38Var;
        this.b = efVar;
        this.c = aVar;
    }

    public rl7(byte b, int i2) {
        this.a = i2;
        switch (i2) {
            case 15:
                this.b = new AtomicReference(bxb.c);
                this.c = new Object();
                break;
            case 23:
                List list = Collections.EMPTY_LIST;
                this.b = list;
                this.c = list;
                break;
        }
    }

    public rl7(du4 du4Var) {
        this.a = 14;
        this.b = du4Var;
        this.c = new ReentrantLock();
        this.d = new WeakHashMap();
    }

    public rl7(int i2) {
        this.a = 20;
        this.b = new String[i2][];
        this.c = new int[i2][];
        this.d = new int[i2][];
    }
}
