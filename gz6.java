package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.network.FileExtension;
import com.android.billingclient.api.AcknowledgePurchaseResponseListener;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$Reader$EndOfFileException;
import com.bumptech.glide.load.resource.bitmap.a;
import com.facebook.react.uimanager.style.LogicalEdge;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.ad.f;
import com.newleaf.app.android.victor.cmsrn.engine.LoadState;
import com.newleaf.app.android.victor.hall.bean.RankingPageFilterTag;
import com.newleaf.app.android.victor.hall.discover.floating.BaseWebFloatingView;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragment;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouChannelFragment;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewBookFragment;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.d;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import com.newleaf.app.android.victor.view.floatview.EarnRewardGuideFloatView;
import io.adjoe.sdk.PlaytimeOptionsListener;
import io.bidmachine.rendering.ad.view.AdView;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class gz6 implements PlaytimeOptionsListener, wfb, yp4, ee0, ud7, SuccessContinuation, r82, f79, af7, zn6, nq4, AcknowledgePurchaseResponseListener, ob9, u12 {
    public static final Object c = new Object();
    public static gz6 d;
    public static int e;
    public final /* synthetic */ int a;
    public Object b;

    public gz6(int i2) {
        this.a = i2;
        switch (i2) {
            case 2:
                if (Build.VERSION.SDK_INT < 26) {
                    this.b = new n4(this);
                } else {
                    this.b = new o4(this);
                }
                break;
            case 8:
                this.b = new Float[LogicalEdge.values().length];
                break;
            case 9:
                this.b = new ConcurrentHashMap();
                break;
            case 10:
                this.b = new qk();
                break;
            case 17:
                this.b = ImmutableList.of();
                break;
            case 26:
                this.b = new hl7(10);
                break;
        }
    }

    public static gz6 J() {
        synchronized (c) {
            try {
                gz6 gz6Var = d;
                if (gz6Var == null) {
                    return new gz6(1);
                }
                d = (gz6) gz6Var.b;
                gz6Var.b = null;
                e--;
                return gz6Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String s(String str, FileExtension fileExtension, boolean z) {
        String strTempExtension = z ? fileExtension.tempExtension() : fileExtension.extension;
        String strReplaceAll = str.replaceAll("\\W+", "");
        int length = 242 - strTempExtension.length();
        if (strReplaceAll.length() > length) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance(SameMD5.TAG).digest(strReplaceAll.getBytes());
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    sb.append(String.format("%02x", Byte.valueOf(b)));
                }
                strReplaceAll = sb.toString();
            } catch (NoSuchAlgorithmException unused) {
                strReplaceAll = strReplaceAll.substring(0, length);
            }
        }
        return yz0.h("lottie_cache_", strReplaceAll, strTempExtension);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    public List A(rl7 rl7Var) {
        String str;
        int i2;
        ImmutableList immutableList = (ImmutableList) this.b;
        hl7 hl7Var = new hl7((byte[]) rl7Var.d);
        ArrayList arrayList = immutableList;
        while (hl7Var.a() > 0) {
            int iQ = hl7Var.q();
            int iQ2 = hl7Var.b + hl7Var.q();
            if (iQ == 134) {
                arrayList = new ArrayList();
                int iQ3 = hl7Var.q() & 31;
                for (int i3 = 0; i3 < iQ3; i3++) {
                    String strO = hl7Var.o(3, w51.c);
                    int iQ4 = hl7Var.q();
                    boolean z = (iQ4 & 128) != 0;
                    if (z) {
                        i2 = iQ4 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i2 = 1;
                    }
                    byte bQ = (byte) hl7Var.q();
                    hl7Var.B(1);
                    List listSingletonList = z ? Collections.singletonList((bQ & 64) != 0 ? new byte[]{1} : new byte[]{0}) : null;
                    nx3 nx3Var = new nx3();
                    nx3Var.k = str;
                    nx3Var.c = strO;
                    nx3Var.C = i2;
                    nx3Var.m = listSingletonList;
                    arrayList.add(new ox3(nx3Var));
                }
            }
            hl7Var.A(iQ2);
            arrayList = arrayList;
        }
        return arrayList;
    }

    public i34 B() {
        return null;
    }

    public DrmSession$DrmSessionException C() {
        return (DrmSession$DrmSessionException) this.b;
    }

    @Override // defpackage.f79
    public boolean D(View view) {
        view.getClass();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // defpackage.nq4
    public ImageView E() {
        ForYouChannelFragment forYouChannelFragment;
        ForYouNewBookFragment forYouNewBookFragment = (ForYouNewBookFragment) this.b;
        if (forYouNewBookFragment.getParentFragment() instanceof ForYouChannelFragment) {
            Fragment parentFragment = forYouNewBookFragment.getParentFragment();
            if (parentFragment instanceof ForYouChannelFragment) {
                forYouChannelFragment = (ForYouChannelFragment) parentFragment;
            } else {
                forYouChannelFragment = null;
            }
        } else {
            forYouChannelFragment = null;
        }
        if (forYouChannelFragment == null) {
            return null;
        }
        ImageView imageView = ((b04) forYouChannelFragment.k()).q;
        imageView.getClass();
        return imageView;
    }

    public UUID F() {
        return gw0.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // defpackage.nq4
    public XSlidingTabLayout2 G() {
        ForYouChannelFragment forYouChannelFragment;
        ForYouNewBookFragment forYouNewBookFragment = (ForYouNewBookFragment) this.b;
        if (forYouNewBookFragment.getParentFragment() instanceof ForYouChannelFragment) {
            Fragment parentFragment = forYouNewBookFragment.getParentFragment();
            if (parentFragment instanceof ForYouChannelFragment) {
                forYouChannelFragment = (ForYouChannelFragment) parentFragment;
            } else {
                forYouChannelFragment = null;
            }
        } else {
            forYouChannelFragment = null;
        }
        if (forYouChannelFragment == null) {
            return null;
        }
        XSlidingTabLayout2 xSlidingTabLayout2 = ((b04) forYouChannelFragment.k()).s;
        xSlidingTabLayout2.getClass();
        return xSlidingTabLayout2;
    }

    public int H() {
        return 1;
    }

    public boolean I(au0 au0Var, String str) {
        au0Var.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b;
        LoadState loadState = LoadState.LOADING;
        loadState.getClass();
        gu0 gu0Var = new gu0();
        gu0Var.a = loadState;
        return ((gu0) concurrentHashMap.putIfAbsent(str, gu0Var)) == null;
    }

    public void K() {
        sj4 sj4Var = (sj4) this.b;
        int i2 = sj4Var.r - 1;
        sj4Var.r = i2;
        if (i2 > 0) {
            return;
        }
        int i3 = 0;
        for (nk4 nk4Var : sj4Var.t) {
            nk4Var.e();
            i3 += nk4Var.I.a;
        }
        uga[] ugaVarArr = new uga[i3];
        int i4 = 0;
        for (nk4 nk4Var2 : sj4Var.t) {
            nk4Var2.e();
            int i5 = nk4Var2.I.a;
            int i6 = 0;
            while (i6 < i5) {
                nk4Var2.e();
                ugaVarArr[i4] = nk4Var2.I.a(i6);
                i6++;
                i4++;
            }
        }
        sj4Var.s = new wga(ugaVarArr);
        sj4Var.q.l(sj4Var);
    }

    public File L() {
        File file = new File(((st0) this.b).a.getCacheDir(), "lottie_network_cache");
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public boolean M(int i2, int i3, Bundle bundle) {
        return false;
    }

    public void N() {
        synchronized (c) {
            try {
                int i2 = e;
                if (i2 < 5) {
                    e = i2 + 1;
                    gz6 gz6Var = d;
                    if (gz6Var != null) {
                        this.b = gz6Var;
                    }
                    d = this;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean P(String str) {
        return false;
    }

    public RectF Q(int i2, Context context) {
        Float[] fArr = (Float[]) this.b;
        context.getClass();
        float fFloatValue = 0.0f;
        if (i2 == 0) {
            Float f = fArr[LogicalEdge.START.ordinal()];
            float fFloatValue2 = (f == null && (f = fArr[LogicalEdge.LEFT.ordinal()]) == null && (f = fArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (f = fArr[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f.floatValue();
            Float f2 = fArr[LogicalEdge.BLOCK_START.ordinal()];
            float fFloatValue3 = (f2 == null && (f2 = fArr[LogicalEdge.TOP.ordinal()]) == null && (f2 = fArr[LogicalEdge.BLOCK.ordinal()]) == null && (f2 = fArr[LogicalEdge.VERTICAL.ordinal()]) == null && (f2 = fArr[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f2.floatValue();
            Float f3 = fArr[LogicalEdge.END.ordinal()];
            float fFloatValue4 = (f3 == null && (f3 = fArr[LogicalEdge.RIGHT.ordinal()]) == null && (f3 = fArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (f3 = fArr[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f3.floatValue();
            Float f4 = fArr[LogicalEdge.BLOCK_END.ordinal()];
            if (f4 == null && (f4 = fArr[LogicalEdge.BOTTOM.ordinal()]) == null && (f4 = fArr[LogicalEdge.BLOCK.ordinal()]) == null && (f4 = fArr[LogicalEdge.VERTICAL.ordinal()]) == null) {
                Float f5 = fArr[LogicalEdge.ALL.ordinal()];
                if (f5 != null) {
                    fFloatValue = f5.floatValue();
                }
            } else {
                fFloatValue = f4.floatValue();
            }
            return new RectF(fFloatValue2, fFloatValue3, fFloatValue4, fFloatValue);
        }
        if (i2 != 1) {
            zg0.p("Expected resolved layout direction");
            return null;
        }
        context.getClass();
        if (context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true)) {
            Float f6 = fArr[LogicalEdge.END.ordinal()];
            float fFloatValue5 = (f6 == null && (f6 = fArr[LogicalEdge.RIGHT.ordinal()]) == null && (f6 = fArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (f6 = fArr[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f6.floatValue();
            Float f7 = fArr[LogicalEdge.BLOCK_START.ordinal()];
            float fFloatValue6 = (f7 == null && (f7 = fArr[LogicalEdge.TOP.ordinal()]) == null && (f7 = fArr[LogicalEdge.BLOCK.ordinal()]) == null && (f7 = fArr[LogicalEdge.VERTICAL.ordinal()]) == null && (f7 = fArr[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f7.floatValue();
            Float f8 = fArr[LogicalEdge.START.ordinal()];
            float fFloatValue7 = (f8 == null && (f8 = fArr[LogicalEdge.LEFT.ordinal()]) == null && (f8 = fArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (f8 = fArr[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f8.floatValue();
            Float f9 = fArr[LogicalEdge.BLOCK_END.ordinal()];
            if (f9 == null && (f9 = fArr[LogicalEdge.BOTTOM.ordinal()]) == null && (f9 = fArr[LogicalEdge.BLOCK.ordinal()]) == null && (f9 = fArr[LogicalEdge.VERTICAL.ordinal()]) == null) {
                Float f10 = fArr[LogicalEdge.ALL.ordinal()];
                if (f10 != null) {
                    fFloatValue = f10.floatValue();
                }
            } else {
                fFloatValue = f9.floatValue();
            }
            return new RectF(fFloatValue5, fFloatValue6, fFloatValue7, fFloatValue);
        }
        Float f11 = fArr[LogicalEdge.END.ordinal()];
        float fFloatValue8 = (f11 == null && (f11 = fArr[LogicalEdge.LEFT.ordinal()]) == null && (f11 = fArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (f11 = fArr[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f11.floatValue();
        Float f12 = fArr[LogicalEdge.BLOCK_START.ordinal()];
        float fFloatValue9 = (f12 == null && (f12 = fArr[LogicalEdge.TOP.ordinal()]) == null && (f12 = fArr[LogicalEdge.BLOCK.ordinal()]) == null && (f12 = fArr[LogicalEdge.VERTICAL.ordinal()]) == null && (f12 = fArr[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f12.floatValue();
        Float f13 = fArr[LogicalEdge.START.ordinal()];
        float fFloatValue10 = (f13 == null && (f13 = fArr[LogicalEdge.RIGHT.ordinal()]) == null && (f13 = fArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (f13 = fArr[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f13.floatValue();
        Float f14 = fArr[LogicalEdge.BLOCK_END.ordinal()];
        if (f14 == null && (f14 = fArr[LogicalEdge.BOTTOM.ordinal()]) == null && (f14 = fArr[LogicalEdge.BLOCK.ordinal()]) == null && (f14 = fArr[LogicalEdge.VERTICAL.ordinal()]) == null) {
            Float f15 = fArr[LogicalEdge.ALL.ordinal()];
            if (f15 != null) {
                fFloatValue = f15.floatValue();
            }
        } else {
            fFloatValue = f14.floatValue();
        }
        return new RectF(fFloatValue8, fFloatValue9, fFloatValue10, fFloatValue);
    }

    public File R(String str, InputStream inputStream, FileExtension fileExtension) throws IOException {
        File file = new File(L(), s(str, fileExtension, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i2 = inputStream.read(bArr);
                    if (i2 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i2);
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            inputStream.close();
            throw th2;
        }
    }

    @Override // defpackage.wfb
    public void a(boolean z) {
        AdView adView = (AdView) ((WeakReference) this.b).get();
        if (adView != null) {
            if (z) {
                int i2 = AdView.q;
                adView.b(false);
            } else {
                mq5.b(adView.b, "onViewOutOfScreen", false, new Object[0]);
                adView.i();
            }
        }
    }

    @Override // defpackage.u12
    public void b() {
        ((a) this.b).release();
    }

    @Override // defpackage.nq4
    public View c() {
        return null;
    }

    @Override // defpackage.u12
    public Object d() {
        a aVar = (a) this.b;
        aVar.reset();
        return aVar;
    }

    @Override // defpackage.nq4
    public void e() {
        ForYouNewBookFragment forYouNewBookFragment = (ForYouNewBookFragment) this.b;
        ForYouChannelInfo forYouChannelInfo = ((d) forYouNewBookFragment.l()).f2050i;
        if (forYouChannelInfo != null) {
            ((d) forYouNewBookFragment.l()).k(forYouChannelInfo, true);
        }
    }

    @Override // defpackage.nq4
    public boolean f() {
        ForYouNewBookFragment forYouNewBookFragment = (ForYouNewBookFragment) this.b;
        return (((d) forYouNewBookFragment.l()).l || ((d) forYouNewBookFragment.l()).k.size() <= 0 || ((sz3) forYouNewBookFragment.k()).u.canScrollVertically(-1)) ? false : true;
    }

    @Override // defpackage.nq4
    public LottieAnimationView g() {
        return ((sz3) ((ForYouNewBookFragment) this.b).k()).s;
    }

    @Override // defpackage.ob9
    public void h(pb9 pb9Var) {
        sj4 sj4Var = (sj4) this.b;
        sj4Var.q.h(sj4Var);
    }

    @Override // defpackage.r82
    public int i(int i2, byte[] bArr) {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        int iMin = Math.min(i2, byteBuffer.remaining());
        if (iMin == 0) {
            return -1;
        }
        byteBuffer.get(bArr, 0, iMin);
        return iMin;
    }

    @Override // defpackage.nq4
    public View j() {
        return null;
    }

    @Override // defpackage.yp4
    public void k(int i2, int i3) {
        switch (this.a) {
            case 5:
                NewPlayerPanelView newPlayerPanelView = ((k5b) ((hd0) this.b)).o;
                if (newPlayerPanelView != null) {
                    newPlayerPanelView.setVisibility(8);
                }
                break;
            default:
                ((je0) this.b).c(i2, i3);
                break;
        }
    }

    @Override // defpackage.r82
    public int n() {
        return v() | (v() << 8);
    }

    public l4 o(int i2) {
        return null;
    }

    @Override // com.android.billingclient.api.AcknowledgePurchaseResponseListener
    public void onAcknowledgePurchaseResponse(BillingResult billingResult) {
        Purchase purchase = (Purchase) this.b;
        billingResult.getClass();
        if (billingResult.getResponseCode() == 0) {
            BillingClient billingClient = com.newleaf.app.android.victor.paylib.iap.a.a;
            opb.e().g("onAcknowledgeSucessBack", new b17(300, purchase, "Acknowledge success"));
        } else {
            BillingClient billingClient2 = com.newleaf.app.android.victor.paylib.iap.a.a;
            int responseCode = billingResult.getResponseCode();
            String debugMessage = billingResult.getDebugMessage();
            debugMessage.getClass();
            com.newleaf.app.android.victor.paylib.iap.a.g(responseCode, purchase, debugMessage);
        }
    }

    @Override // defpackage.ee0
    public void onClick(View view) {
        int i2 = this.a;
        view.getClass();
        switch (i2) {
            case 7:
                ((BaseWebFloatingView) this.b).n(view);
                break;
            default:
                Function0<Unit> jumpClick = ((EarnRewardGuideFloatView) this.b).getJumpClick();
                if (jumpClick != null) {
                    jumpClick.invoke();
                }
                break;
        }
    }

    @Override // io.adjoe.sdk.PlaytimeOptionsListener
    public void onError(String str) {
        str.getClass();
        LinkedHashSet linkedHashSet = f.a;
        f.k(new c0(3, (pc) this.b, str));
    }

    @Override // io.adjoe.sdk.PlaytimeOptionsListener
    public void onSuccess() {
        LinkedHashSet linkedHashSet = f.a;
        f.k(new db((pc) this.b, 4));
    }

    @Override // defpackage.f79
    public boolean p(View view) {
        view.getClass();
        return !((vz3) ((DiscoverCategoryFragment) this.b).k()).t.canScrollVertically(1);
    }

    @Override // defpackage.af7
    public void q(int i2) {
        RankingPageFilterTag rankingPageFilterTag = (RankingPageFilterTag) CollectionsKt.R(i2, (List) this.b);
        if (rankingPageFilterTag != null) {
            String strH = dv9.h("rank_tab_", rankingPageFilterTag.getType());
            LinkedHashMap linkedHashMapN = v10.n("_scene_name", "main_scene", "_page_name", "rank");
            linkedHashMapN.put("_element_name", strH);
            c cVar = lt8.a;
            cVar.getClass();
            cVar.I("m_widget_click", "", linkedHashMapN);
        }
    }

    public hla r(int i2, rl7 rl7Var) {
        String str = (String) rl7Var.b;
        if (i2 != 2) {
            if (i2 == 3 || i2 == 4) {
                return new up7(new ro6(str));
            }
            if (i2 == 21) {
                return new up7(new a43(3));
            }
            if (i2 == 27) {
                return new up7(new hd4(new na9(A(rl7Var), 0), false, false));
            }
            if (i2 == 36) {
                return new up7(new jd4(new na9(A(rl7Var), 0)));
            }
            if (i2 == 89) {
                return new up7(new a43((List) rl7Var.c, 1));
            }
            if (i2 == 138) {
                return new up7(new x23(str));
            }
            if (i2 == 172) {
                return new up7(new j3(str, 1));
            }
            if (i2 == 257) {
                return new b99(new rl7("application/vnd.dvb.ait", 1));
            }
            if (i2 == 134) {
                return new b99(new rl7(MimeTypes.APPLICATION_SCTE35, 1));
            }
            if (i2 != 135) {
                switch (i2) {
                    case 15:
                        return new up7(new dh(false, str));
                    case 16:
                        return new up7(new dd4(new na9(A(rl7Var), 1)));
                    case 17:
                        return new up7(new bo5(str));
                    default:
                        switch (i2) {
                            case 128:
                                break;
                            case 129:
                                break;
                            case 130:
                            default:
                                return null;
                        }
                        break;
                }
            }
            return new up7(new j3(str, 0));
        }
        return new up7(new ad4(new na9(A(rl7Var), 1)));
    }

    @Override // defpackage.r82
    public long skip(long j) {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        int iMin = (int) Math.min(byteBuffer.remaining(), j);
        byteBuffer.position(byteBuffer.position() + iMin);
        return iMin;
    }

    public l4 t(int i2) {
        return null;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        ng9 ng9Var = (ng9) obj;
        com.google.firebase.crashlytics.internal.common.a aVar = ((vt1) this.b).e;
        return ng9Var == null ? Tasks.forResult(null) : Tasks.whenAll((Task<?>[]) new Task[]{com.google.firebase.crashlytics.internal.common.a.a(aVar), aVar.m.l(null, aVar.e.a)});
    }

    public File u(String str) {
        File file = new File(L(), s(str, FileExtension.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(L(), s(str, FileExtension.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        File file3 = new File(L(), s(str, FileExtension.GZIP, false));
        if (file3.exists()) {
            return file3;
        }
        return null;
    }

    @Override // defpackage.r82
    public short v() throws DefaultImageHeaderParser$Reader$EndOfFileException {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.remaining() >= 1) {
            return (short) (byteBuffer.get() & 255);
        }
        throw new DefaultImageHeaderParser$Reader$EndOfFileException();
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) this.b;
        WeakHashMap weakHashMap = d7b.a;
        ktb ktbVar2 = collapsingToolbarLayout.getFitsSystemWindows() ? ktbVar : null;
        if (!Objects.equals(collapsingToolbarLayout.A, ktbVar2)) {
            collapsingToolbarLayout.A = ktbVar2;
            collapsingToolbarLayout.requestLayout();
        }
        return ktbVar.a.c();
    }

    @Override // defpackage.wfb
    public void x(m5 m5Var, eb3 eb3Var) {
        AdView adView = (AdView) ((WeakReference) this.b).get();
        if (adView != null) {
            int i2 = AdView.q;
            adView.a(m5Var, eb3Var);
        }
    }

    @Override // defpackage.wfb
    public void y(m5 m5Var) {
        AdView adView = (AdView) ((WeakReference) this.b).get();
        if (adView != null) {
            mq5.b(adView.b, "onViewabilityEvent (%s)", false, m5Var);
            if (adView.f.e.get() || !m5Var.b) {
                adView.a(m5Var, null);
            } else {
                adView.l.add(new Pair(m5Var, null));
            }
        }
    }

    @Override // defpackage.wfb
    public void z() {
        AdView adView = (AdView) ((WeakReference) this.b).get();
        if (adView != null) {
            int i2 = AdView.q;
            mq5.b(adView.b, "onViewabilityShown", false, new Object[0]);
            adView.b(true);
        }
    }

    public void O(v13 v13Var) {
    }

    public void m(v13 v13Var) {
    }

    public /* synthetic */ gz6(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    public gz6(AdView adView) {
        this.a = 4;
        this.b = new WeakReference(adView);
    }

    public gz6(InputStream inputStream, a36 a36Var) {
        this.a = 27;
        a aVar = new a(inputStream, a36Var);
        this.b = aVar;
        aVar.mark(5242880);
    }

    public /* synthetic */ gz6(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
    }

    public gz6(ByteBuffer byteBuffer) {
        this.a = 16;
        this.b = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }
}
