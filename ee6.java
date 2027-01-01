package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsetsAnimation;
import androidx.compose.runtime.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.v;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import com.alibaba.sdk.android.oss.model.OSSResult;
import com.alibaba.sdk.android.oss.model.PutObjectRequest;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.nativeAd.NativeAd;
import com.cms.ad.sdk.api.nativeAd.NativeAdCallback;
import com.facebook.internal.a;
import com.facebook.internal.k;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.common.LifecycleState;
import com.facebook.share.model.ShareContent;
import com.google.android.gms.ads.AdFormat;
import com.google.common.collect.ImmutableList;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.c;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractCatalogBean;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewPlayerPanelView;
import com.newleaf.app.android.victor.upload.LocalMediaEx;
import com.newleaf.app.android.victor.upload.b;
import com.unity3d.ads.BuildConfig;
import io.bidmachine.iab.mraid.MraidAdView;
import io.bidmachine.iab.mraid.h;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.StringTokenizer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ee6 implements k, qx8, OSSCompletedCallback, df7, ol0, NativeAdCallback, t59, l1a, vz2, z89, ud7 {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public ee6(RecyclerView recyclerView) {
        this.a = 14;
        this.b = recyclerView;
        v layoutManager = recyclerView.getLayoutManager();
        boolean z = layoutManager instanceof LinearLayoutManager;
        if (!z && !(layoutManager instanceof StaggeredGridLayoutManager)) {
            zg0.p("Recycler views with custom layout managers are not supported by this adapter out of the box.Try implementing and providing an explicit 'impl' parameter to the other c'tors, or otherwise create a custom adapter subclass of your own.");
            throw null;
        }
        if ((z ? ((LinearLayoutManager) layoutManager).getOrientation() : ((StaggeredGridLayoutManager) layoutManager).e) == 0) {
            this.c = new fo4(this);
        } else {
            this.c = new si5(this, 16);
        }
    }

    public static void y(Path path, String str, StringTokenizer stringTokenizer) {
        int i2 = 0;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        while (stringTokenizer.hasMoreTokens()) {
            try {
                String strNextToken = stringTokenizer.nextToken();
                strNextToken.getClass();
                if (strNextToken.length() != 0) {
                    if (i2 == 0) {
                        f = Float.parseFloat(strNextToken);
                    }
                    if (i2 == 1) {
                        f2 = Float.parseFloat(strNextToken);
                    }
                    if (i2 == 2) {
                        f3 = Float.parseFloat(strNextToken);
                    }
                    if (i2 == 3) {
                        f4 = Float.parseFloat(strNextToken);
                    }
                    if (i2 == 4) {
                        f5 = Float.parseFloat(strNextToken);
                    }
                    if (i2 == 5) {
                        f6 = Float.parseFloat(strNextToken);
                    }
                    i2++;
                }
            } catch (Exception unused) {
            }
        }
        float f7 = f;
        float f8 = f2;
        float f9 = f3;
        float f10 = f4;
        float f11 = f5;
        d43 d43Var = new d43(0.0f, 0.0f);
        if (str.equals("M")) {
            path.moveTo(f7, f8);
            d43Var = new d43(f7, f8);
        } else if (str.equals("m")) {
            path.rMoveTo(f7, f8);
            d43Var = new d43(0.0f + f7, 0.0f + f8);
        }
        d43 d43Var2 = d43Var;
        if (str.equals("L")) {
            path.lineTo(f7, f8);
        } else if (str.equals("l")) {
            path.rLineTo(f7, f8);
        }
        if (str.equals("C")) {
            path.cubicTo(f7, f8, f9, f10, f11, f6);
        } else {
            float f12 = f6;
            if (str.equals("c")) {
                path.rCubicTo(f7, f8, f9, f10, f11, f12);
            }
        }
        if (str.equals("Q")) {
            path.quadTo(f7, f8, f9, f10);
        } else if (str.equals(CampaignEx.JSON_KEY_AD_Q)) {
            path.rQuadTo(f7, f8, f9, f10);
        }
        if (str.equals("H")) {
            path.lineTo(f7, d43Var2.b);
        } else if (str.equals("h")) {
            path.rLineTo(f7, 0.0f);
        }
        if (str.equals("V")) {
            path.lineTo(d43Var2.a, f7);
        } else if (str.equals("v")) {
            path.rLineTo(0.0f, f7);
        }
        if (str.equals("Z")) {
            path.close();
        } else if (str.equals("z")) {
            path.close();
        }
    }

    @Override // defpackage.z89
    public void a(hl7 hl7Var) {
        cla claVar = (cla) this.c;
        SparseArray sparseArray = claVar.g;
        b31 b31Var = (b31) this.b;
        if (hl7Var.q() == 0 && (hl7Var.q() & 128) != 0) {
            hl7Var.B(6);
            int iA = hl7Var.a() / 4;
            for (int i2 = 0; i2 < iA; i2++) {
                hl7Var.c(b31Var.d, 0, 4);
                b31Var.q(0);
                int i3 = b31Var.i(16);
                b31Var.t(3);
                if (i3 == 0) {
                    b31Var.t(13);
                } else {
                    int i4 = b31Var.i(13);
                    if (sparseArray.get(i4) == null) {
                        sparseArray.put(i4, new b99(new rha(claVar, i4)));
                        claVar.m++;
                    }
                }
            }
            if (claVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00e4  */
    @Override // defpackage.ol0
    public ml0 b(ei3 ei3Var, long j) {
        int iH;
        long position = ei3Var.getPosition();
        int iMin = (int) Math.min(Const.REPORT_TIME_INTERVAL, ei3Var.getLength() - position);
        hl7 hl7Var = (hl7) this.c;
        hl7Var.x(iMin);
        ei3Var.peekFully(hl7Var.a, 0, iMin);
        int i2 = -1;
        int i3 = -1;
        long j2 = -9223372036854775807L;
        while (hl7Var.a() >= 4) {
            if (pp3.H(hl7Var.b, hl7Var.a) != 442) {
                hl7Var.B(1);
            } else {
                hl7Var.B(4);
                long jC = xb8.c(hl7Var);
                if (jC != C.TIME_UNSET) {
                    long jB = ((tda) this.b).b(jC);
                    if (jB > j) {
                        return j2 == C.TIME_UNSET ? new ml0(-1, jB, position) : new ml0(0, C.TIME_UNSET, position + ((long) i3));
                    }
                    j2 = jB;
                    long j3 = 100000 + j2;
                    i3 = hl7Var.b;
                    if (j3 > j) {
                        return new ml0(0, C.TIME_UNSET, position + ((long) i3));
                    }
                }
                int i4 = hl7Var.c;
                if (hl7Var.a() >= 10) {
                    hl7Var.B(9);
                    int iQ = hl7Var.q() & 7;
                    if (hl7Var.a() >= iQ) {
                        hl7Var.B(iQ);
                        if (hl7Var.a() >= 4) {
                            if (pp3.H(hl7Var.b, hl7Var.a) != 443) {
                                while (hl7Var.a() >= 4) {
                                    iH = pp3.H(hl7Var.b, hl7Var.a);
                                    if (iH == 442) {
                                        break;
                                    }
                                    break;
                                }
                            }
                            hl7Var.B(4);
                            int iV = hl7Var.v();
                            if (hl7Var.a() < iV) {
                                hl7Var.A(i4);
                            } else {
                                hl7Var.B(iV);
                                while (hl7Var.a() >= 4) {
                                    iH = pp3.H(hl7Var.b, hl7Var.a);
                                    if (iH == 442 || iH == 441 || (iH >>> 8) != 1) {
                                        break;
                                    }
                                    hl7Var.B(4);
                                    if (hl7Var.a() < 2) {
                                        hl7Var.A(i4);
                                        break;
                                    }
                                    hl7Var.A(Math.min(hl7Var.c, hl7Var.b + hl7Var.v()));
                                }
                            }
                        } else {
                            hl7Var.A(i4);
                        }
                    } else {
                        hl7Var.A(i4);
                    }
                } else {
                    hl7Var.A(i4);
                }
                i2 = hl7Var.b;
            }
        }
        return j2 != C.TIME_UNSET ? new ml0(-2, j2, position + ((long) i2)) : ml0.e;
    }

    @Override // defpackage.ol0
    public void c() {
        hl7 hl7Var = (hl7) this.c;
        byte[] bArr = iya.f;
        hl7Var.getClass();
        hl7Var.y(bArr, bArr.length);
    }

    @Override // defpackage.df7
    public void d() {
        PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) this.b;
        if (((sx7) playerContainerFragment.l()).g && !playerContainerFragment.J().z && !playerContainerFragment.J().Q) {
            ((sx7) playerContainerFragment.l()).g = false;
            playerContainerFragment.X();
            InteractEntity interactEntity = playerContainerFragment.J().s;
            if (interactEntity != null) {
                playerContainerFragment.Y(interactEntity, playerContainerFragment.J().t);
                return;
            }
            return;
        }
        InteractEntity interactEntity2 = playerContainerFragment.J().s;
        playerContainerFragment.n0(interactEntity2 != null ? interactEntity2.isComplete() : false, true);
        int iFindFirstVisibleItemPosition = playerContainerFragment.K().findFirstVisibleItemPosition();
        if (iFindFirstVisibleItemPosition != -1) {
            playerContainerFragment.j = iFindFirstVisibleItemPosition;
        }
        playerContainerFragment.K().d = true;
        js1.q(playerContainerFragment.j, "onInitComplete curPosition = ", "PlayInteract");
        playerContainerFragment.A(playerContainerFragment.j);
        ((sx7) playerContainerFragment.l()).g = false;
        playerContainerFragment.J().V.d("PlayerContainerFragment_scrollToPosition");
    }

    @Override // defpackage.df7
    public void e(View view, int i2, boolean z) {
        int i3;
        PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) this.b;
        if (playerContainerFragment.j != i2 || playerContainerFragment.J().j.size() <= 0 || playerContainerFragment.J().j.size() <= i2) {
            return;
        }
        rv.C("PlayInteract", "onPageRelease position = " + i2);
        ps7 ps7Var = playerContainerFragment.J().V;
        ps7Var.getClass();
        ps7Var.f = System.currentTimeMillis();
        playerContainerFragment.K().d = false;
        ((InteractCatalogBean) playerContainerFragment.J().j.get(i2)).set_Playing(false);
        ((sx7) playerContainerFragment.l()).j = playerContainerFragment.M();
        InteractEntity interactEntity = playerContainerFragment.J().s;
        playerContainerFragment.n0(interactEntity != null ? interactEntity.isComplete() : false, true);
        c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(i2);
        if (c0VarFindViewHolderForLayoutPosition != null && (c0VarFindViewHolderForLayoutPosition instanceof y25)) {
            y25 y25Var = (y25) c0VarFindViewHolderForLayoutPosition;
            dz7 dz7Var = y25Var.c;
            dz7Var.w.setVisibility(0);
            dz7Var.w.setVisibility(0);
            dz7Var.C.f();
            InteractNewPlayerPanelView interactNewPlayerPanelView = y25Var.d;
            if (interactNewPlayerPanelView != null) {
                interactNewPlayerPanelView.setVisibility(8);
            }
        }
        int i4 = playerContainerFragment.j;
        if (z) {
            i3 = i4 + 1;
        } else {
            int i5 = i4 - 1;
            i3 = i5 >= 0 ? i5 : 0;
        }
        playerContainerFragment.j = i3;
    }

    @Override // com.facebook.internal.k
    public Bundle f() {
        return sa2.k(((a) this.b).a(), (ShareContent) this.c, false);
    }

    @Override // defpackage.df7
    public void g(int i2) {
        InteractEntity interactEntity;
        PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) this.b;
        InteractEntity interactEntity2 = playerContainerFragment.J().s;
        if (interactEntity2 == null || !interactEntity2.isRealServiceData() || (interactEntity = playerContainerFragment.J().s) == null || interactEntity.getIs_lock() != 1 || i2 <= 0 || !ji1.w((Context) this.c) || playerContainerFragment.J().I()) {
            return;
        }
        playerContainerFragment.i0(false);
    }

    @Override // defpackage.l1a
    public List getCues(long j) {
        int iC = iya.c((ArrayList) this.c, Long.valueOf(j), false);
        return iC == -1 ? Collections.EMPTY_LIST : (List) ((ArrayList) this.b).get(iC);
    }

    @Override // defpackage.l1a
    public long getEventTime(int i2) {
        ArrayList arrayList = (ArrayList) this.c;
        jna.d(i2 >= 0);
        jna.d(i2 < arrayList.size());
        return ((Long) arrayList.get(i2)).longValue();
    }

    @Override // defpackage.l1a
    public int getEventTimeCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // defpackage.l1a
    public int getNextEventTimeIndex(long j) {
        int i2;
        ArrayList arrayList = (ArrayList) this.c;
        Long lValueOf = Long.valueOf(j);
        int i3 = iya.a;
        int iBinarySearch = Collections.binarySearch(arrayList, lValueOf);
        if (iBinarySearch < 0) {
            i2 = ~iBinarySearch;
        } else {
            int size = arrayList.size();
            do {
                iBinarySearch++;
                if (iBinarySearch >= size) {
                    break;
                }
            } while (((Comparable) arrayList.get(iBinarySearch)).compareTo(lValueOf) == 0);
            i2 = iBinarySearch;
        }
        if (i2 < arrayList.size()) {
            return i2;
        }
        return -1;
    }

    @Override // com.facebook.internal.k
    public Bundle getParameters() {
        return d94.k(((a) this.b).a(), (ShareContent) this.c, false);
    }

    @Override // defpackage.vz2
    public void i() {
        com.bumptech.glide.load.resource.bitmap.a aVar = (com.bumptech.glide.load.resource.bitmap.a) this.b;
        synchronized (aVar) {
            aVar.c = aVar.a.length;
        }
    }

    @Override // defpackage.df7
    public void l(int i2) {
        rv.C("PlayInteract", "onPageReselected position = " + i2);
        PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) this.b;
        if (playerContainerFragment.P() || playerContainerFragment.J().P || playerContainerFragment.m) {
            return;
        }
        InteractEntity interactEntity = playerContainerFragment.J().s;
        if ((interactEntity == null || interactEntity.getIs_lock() != 1) && !playerContainerFragment.Q()) {
            playerContainerFragment.B(i2, true);
            playerContainerFragment.J().V.d("PagerLayoutManager_onPageReselected");
        }
    }

    @Override // defpackage.vz2
    public void m(mn0 mn0Var, Bitmap bitmap) throws IOException {
        IOException iOException = ((md3) this.c).b;
        if (iOException != null) {
            if (bitmap == null) {
                throw iOException;
            }
            mn0Var.c(bitmap);
            throw iOException;
        }
    }

    public void n(Path path) {
        path.getClass();
        Path path2 = (Path) this.b;
        if (path2 != null) {
            path.set(path2);
            return;
        }
        Path path3 = new Path();
        StringTokenizer stringTokenizer = new StringTokenizer((String) this.c, "MLHVCSQRAZmlhvcsqraz", true);
        String str = "";
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            strNextToken.getClass();
            if (strNextToken.length() != 0) {
                if (y29.a.contains(strNextToken)) {
                    if (strNextToken.equals("Z") || strNextToken.equals("z")) {
                        y(path3, strNextToken, new StringTokenizer("", ""));
                    }
                    str = strNextToken;
                } else {
                    y(path3, str, new StringTokenizer(strNextToken, " "));
                }
            }
        }
        this.b = path3;
        path.set(path3);
    }

    public void o(long j, gl7 gl7Var) {
        if (gl7Var.a() < 9) {
            return;
        }
        int iG = gl7Var.g();
        int iG2 = gl7Var.g();
        int iT = gl7Var.t();
        if (iG == 434 && iG2 == 1195456820 && iT == 3) {
            d94.j(j, gl7Var, (cha[]) this.c);
        }
    }

    @Override // com.cms.ad.sdk.api.BaseAdCallback
    public void onClick() {
        NativeAd nativeAd = (NativeAd) this.c;
        uc ucVar = (uc) this.b;
        if (ucVar != null) {
            String adUnitId = nativeAd.getAdUnitId();
            AdFromChannel adFromChannel = c.a;
            ucVar.d(adUnitId, nativeAd.getAdChannel(), AdFormat.NATIVE);
        }
    }

    @Override // com.cms.ad.sdk.api.BaseAdCallback
    public void onClose() {
        NativeAd nativeAd = (NativeAd) this.c;
        uc ucVar = (uc) this.b;
        if (ucVar != null) {
            String adUnitId = nativeAd.getAdUnitId();
            AdFromChannel adFromChannel = c.a;
            ucVar.h(adUnitId, nativeAd.getAdChannel(), AdFormat.NATIVE);
        }
    }

    @Override // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
    public void onFailure(OSSRequest oSSRequest, ClientException clientException, ServiceException serviceException) {
        if (clientException != null) {
            clientException.printStackTrace();
        }
        if (serviceException != null) {
            rv.S("OssService", serviceException.getErrorCode());
            rv.S("OssService", serviceException.getRequestId());
            rv.S("OssService", serviceException.getHostId());
            rv.S("OssService", serviceException.getRawMessage());
        }
        ve9 ve9Var = (ve9) this.b;
        if (ve9Var != null) {
            b.a((b) ve9Var.b, (AtomicBoolean) ve9Var.d, false, (Function1) ve9Var.e);
            return;
        }
        LocalMediaEx localMediaEx = ((b) ((i93) this.c).d).d;
        LocalMediaEx.Companion.getClass();
        localMediaEx.setStatus(LocalMediaEx.UPLOAD_FAIL);
        LiveEventBus.get(EventBusConfigKt.EVENT_UPLOAD_COMPLETE).post("");
    }

    @Override // defpackage.df7
    public void onPageSelected(int i2) {
        js1.q(i2, "onPageSelected position = ", "PlayInteract");
        PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) this.b;
        playerContainerFragment.B(i2, false);
        playerContainerFragment.J().V.d("PagerLayoutManager_onPageSelected");
    }

    @Override // com.cms.ad.sdk.api.BaseAdCallback
    public void onShowFail(AdError adError) {
        adError.getClass();
        uc ucVar = (uc) this.b;
        if (ucVar != null) {
            uc.n(ucVar, new com.google.android.gms.ads.AdError(adError.getCode(), adError.getMessage(), ""), ((NativeAd) this.c).getAdUnitId(), AdFormat.NATIVE, 4);
        }
    }

    @Override // com.cms.ad.sdk.api.BaseAdCallback
    public void onShowSuccess() {
        NativeAd nativeAd = (NativeAd) this.c;
        uc ucVar = (uc) this.b;
        if (ucVar != null) {
            String adUnitId = nativeAd.getAdUnitId();
            AdFromChannel adFromChannel = c.a;
            ucVar.u(adUnitId, nativeAd.getAdChannel(), AdFormat.NATIVE);
        }
    }

    @Override // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
    public void onSuccess(OSSRequest oSSRequest, OSSResult oSSResult) {
        rv.S("OssService", "UploadSuccess = " + ((PutObjectRequest) oSSRequest).getObjectKey());
        ve9 ve9Var = (ve9) this.b;
        if (ve9Var != null) {
            b.a((b) ve9Var.b, (AtomicBoolean) ve9Var.d, true, (Function1) ve9Var.e);
            return;
        }
        LocalMediaEx localMediaEx = ((b) ((i93) this.c).d).d;
        LocalMediaEx.Companion.getClass();
        localMediaEx.setStatus(LocalMediaEx.UPLOADED);
        LiveEventBus.get(EventBusConfigKt.EVENT_UPLOAD_COMPLETE).post("");
    }

    public void p(fi3 fi3Var, fla flaVar) {
        cha[] chaVarArr = (cha[]) this.c;
        for (int i2 = 0; i2 < chaVarArr.length; i2++) {
            flaVar.d();
            flaVar.e();
            cha chaVarTrack = fi3Var.track(flaVar.e, 3);
            io.bidmachine.media3.common.b bVar = (io.bidmachine.media3.common.b) ((List) this.b).get(i2);
            String str = bVar.n;
            bxb.g("Invalid closed caption MIME type provided: " + str, MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str));
            mx3 mx3Var = new mx3();
            flaVar.e();
            mx3Var.a = (String) flaVar.f;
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

    public String q(int i2, byte[] bArr) {
        byte[] bArr2 = (byte[]) this.c;
        if (bArr2 != null) {
            byte[] bArr3 = new byte[bArr2.length + i2];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
            System.arraycopy(bArr, 0, bArr3, bArr2.length, i2);
            i2 += bArr2.length;
            bArr = bArr3;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, i2);
        byte[] bArr4 = null;
        boolean z = false;
        int i3 = 0;
        CharBuffer charBufferDecode = null;
        while (!z && i3 < 4) {
            try {
                charBufferDecode = ((CharsetDecoder) this.b).decode(byteBufferWrap);
                z = true;
            } catch (CharacterCodingException unused) {
                i3++;
                byteBufferWrap = ByteBuffer.wrap(bArr, 0, i2 - i3);
            }
        }
        if (z && i3 > 0) {
            bArr4 = new byte[i3];
            System.arraycopy(bArr, i2 - i3, bArr4, 0, i3);
        }
        this.c = bArr4;
        if (!z) {
            xi3.o("ReactNative", "failed to decode string from byte array");
            return "";
        }
        if (charBufferDecode == null) {
            return "";
        }
        char[] cArrArray = charBufferDecode.array();
        cArrArray.getClass();
        return new String(cArrArray, 0, charBufferDecode.length());
    }

    public synchronized List r(String str) {
        List arrayList;
        try {
            if (!((ArrayList) this.b).contains(str)) {
                ((ArrayList) this.b).add(str);
            }
            arrayList = (List) ((HashMap) this.c).get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                ((HashMap) this.c).put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized ArrayList s(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) this.b;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            List<jw8> list = (List) ((HashMap) this.c).get((String) obj);
            if (list != null) {
                for (jw8 jw8Var : list) {
                    if ((jw8Var.a.isAssignableFrom(cls) && cls2.isAssignableFrom(jw8Var.b)) && !arrayList.contains(jw8Var.b)) {
                        arrayList.add(jw8Var.b);
                    }
                }
            }
        }
        return arrayList;
    }

    public boolean t() {
        File file = (File) this.b;
        return (file != null && file.exists()) || ((fu1) this.c) != null;
    }

    public String toString() {
        switch (this.a) {
            case 29:
                return "Bounds{lower=" + ((wy4) this.b) + " upper=" + ((wy4) this.c) + "}";
            default:
                return super.toString();
        }
    }

    public void u(ReactContext reactContext) {
        a0b a0bVar = (a0b) this.b;
        if (reactContext != null) {
            int i2 = ij8.$EnumSwitchMapping$0[((LifecycleState) this.c).ordinal()];
            if (i2 == 2) {
                a0bVar.e("ReactContext.onHostPause()", null);
                reactContext.onHostPause();
                a0bVar.e("ReactContext.onHostDestroy()", null);
                reactContext.onHostDestroy();
            } else if (i2 == 3) {
                a0bVar.e("ReactContext.onHostDestroy()", null);
                reactContext.onHostDestroy();
            }
        }
        this.c = LifecycleState.BEFORE_CREATE;
    }

    public void v(Exception exc) {
        pk3 pk3Var = (pk3) this.b;
        og0 og0Var = pk3Var.b;
        og0Var.c.b(og0Var, "NetworkFetchProducer", exc, null);
        og0 og0Var2 = pk3Var.b;
        og0Var2.c.d(og0Var2, "NetworkFetchProducer", false);
        og0Var2.j("network", BuildConfig.FLAVOR);
        pk3Var.a.e(exc);
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        ViewPager viewPager = (ViewPager) this.c;
        ktb ktbVarJ = d7b.j(view, ktbVar);
        if (ktbVarJ.a.n()) {
            return ktbVarJ;
        }
        Rect rect = (Rect) this.b;
        rect.left = ktbVarJ.b();
        rect.top = ktbVarJ.d();
        rect.right = ktbVarJ.c();
        rect.bottom = ktbVarJ.a();
        int childCount = viewPager.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ktb ktbVarB = d7b.b(viewPager.getChildAt(i2), ktbVarJ);
            rect.left = Math.min(ktbVarB.b(), rect.left);
            rect.top = Math.min(ktbVarB.d(), rect.top);
            rect.right = Math.min(ktbVarB.c(), rect.right);
            rect.bottom = Math.min(ktbVarB.a(), rect.bottom);
        }
        return ktbVarJ.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void x(int i2, InputStream inputStream) {
        bh6 bh6Var;
        w34.y();
        ov2 ov2Var = (ov2) this.c;
        pk3 pk3Var = (pk3) this.b;
        z64 z64Var = (z64) ov2Var.c;
        ah6 ah6Var = (ah6) ov2Var.b;
        if (i2 > 0) {
            ah6Var.getClass();
            bh6Var = new bh6((vg6) ah6Var.b, i2);
        } else {
            ah6Var.getClass();
            vg6 vg6Var = (vg6) ah6Var.b;
            bh6Var = new bh6(vg6Var, vg6Var.j[0]);
        }
        byte[] bArr = (byte[]) z64Var.get(16384);
        while (true) {
            try {
                int i3 = inputStream.read(bArr);
                if (i3 < 0) {
                    ((sa2) ov2Var.d).M(pk3Var);
                    ov2Var.d(bh6Var, pk3Var);
                    z64Var.d(bArr);
                    bh6Var.close();
                    w34.y();
                    return;
                }
                if (i3 > 0) {
                    bh6Var.write(bArr, 0, i3);
                    ov2Var.e(bh6Var, pk3Var);
                    int i4 = bh6Var.c;
                    pk3Var.a.i(i2 > 0 ? i4 / i2 : 1.0f - ((float) Math.exp(((double) (-i4)) / 50000.0d)));
                }
            } catch (Throwable th) {
                z64Var.d(bArr);
                bh6Var.close();
                throw th;
            }
        }
    }

    public /* synthetic */ ee6(Object obj, int i2, Object obj2, boolean z) {
        this.a = i2;
        this.c = obj;
        this.b = obj2;
    }

    public ee6(String str) {
        this.a = 17;
        this.c = StringsKt.M(str, ",", false) ? d.u(str, ",", " ", false) : str;
    }

    public ee6(ExecutorService executorService) {
        this.a = 24;
        executorService.getClass();
        this.b = executorService;
        this.c = new ArrayDeque();
    }

    public ee6(int i2) {
        this.a = i2;
        switch (i2) {
            case 23:
                break;
            case 28:
                this.b = new es6(new Reference[16]);
                this.c = new ReferenceQueue();
                break;
            default:
                this.b = new ArrayList();
                this.c = new HashMap();
                break;
        }
    }

    public ee6(a0b a0bVar) {
        this.a = 13;
        this.b = a0bVar;
        this.c = LifecycleState.BEFORE_CREATE;
    }

    public ee6(ArrayList arrayList, MotionEvent motionEvent) {
        this.a = 10;
        arrayList.getClass();
        motionEvent.getClass();
        this.b = arrayList;
        this.c = motionEvent;
    }

    public ee6(Charset charset) {
        this.a = 11;
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        charsetDecoderNewDecoder.getClass();
        this.b = charsetDecoderNewDecoder;
    }

    @Override // defpackage.qx8
    public void onSuccess(Object obj) {
        String str = (String) obj;
        MraidAdView mraidAdView = (MraidAdView) this.c;
        str.getClass();
        h hVar = (h) this.b;
        if (hVar.g.get()) {
            return;
        }
        hVar.h(mraidAdView.getBaseUrl(), str, mraidAdView.d);
    }

    public ee6(i93 i93Var) {
        this.a = 2;
        ve9 ve9Var = new ve9(i93Var);
        this.c = new v12(2);
        this.b = ve9Var;
    }

    public /* synthetic */ ee6(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    public ee6(List list) {
        this.a = 26;
        this.b = list;
        this.c = new cha[list.size()];
    }

    public ee6(tda tdaVar) {
        this.a = 12;
        this.b = tdaVar;
        this.c = new hl7();
    }

    public ee6(Object obj) {
        this.a = 5;
        ck6 ck6Var = ck6.e;
        this.b = e.f(obj, ck6Var);
        e.f(obj, ck6.e);
        this.c = e.f(Boolean.FALSE, ck6Var);
    }

    public ee6(WindowInsetsAnimation.Bounds bounds) {
        this.a = 29;
        this.b = vsb.f(bounds);
        this.c = vsb.e(bounds);
    }

    @Override // defpackage.z89
    public void j(tda tdaVar, gi3 gi3Var, fla flaVar) {
    }

    public ee6(ImmutableList immutableList, int[] iArr) {
        this.a = 6;
        this.b = ImmutableList.copyOf((Collection) immutableList);
        this.c = iArr;
    }

    public ee6(ViewPager viewPager) {
        this.a = 27;
        this.c = viewPager;
        this.b = new Rect();
    }

    public ee6(cla claVar) {
        this.a = 25;
        this.c = claVar;
        this.b = new b31(new byte[4], 4, 3, (byte) 0);
    }
}
