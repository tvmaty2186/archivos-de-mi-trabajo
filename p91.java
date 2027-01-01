package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.CancellationSignal;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.applovin.impl.l;
import com.applovin.impl.m0;
import com.applovin.impl.n;
import com.applovin.impl.n2;
import com.applovin.impl.o;
import com.applovin.impl.privacy.cmp.a;
import com.applovin.impl.sdk.d;
import com.applovin.impl.sdk.e;
import com.applovin.impl.u;
import com.applovin.impl.v2;
import com.applovin.impl.w2;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.client.Client;
import com.crazymaple.im.internal.protocol.Protocol;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import com.google.common.collect.ImmutableList;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.ad.c;
import com.newleaf.app.android.victor.player.bean.AdChapterFreeConfig;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.view.roundview.RoundFrameLayout;
import io.bidmachine.media3.common.b;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class p91 implements v44, OnFailureListener, wb2, NativeAd.OnNativeAdLoadedListener, UserMessagingPlatform.OnConsentFormLoadSuccessListener, d.c, w2.a, com.applovin.impl.d.b {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p91(pb2 pb2Var, String str, int[] iArr, Point point) {
        this.a = pb2Var;
        this.c = str;
        this.b = iArr;
        this.d = point;
    }

    @Override // com.applovin.impl.w2.a
    public void a(n2 n2Var, v2 v2Var) {
        ((l) this.a).a((com.applovin.impl.sdk.l) this.b, (n) this.c, (o) this.d, n2Var, v2Var);
    }

    @Override // defpackage.v44
    public void b(Throwable th) {
        Client client = (Client) this.a;
        Protocol.Command command = (Protocol.Command) this.b;
        String str = (String) this.c;
        ResultCallback resultCallback = (ResultCallback) this.d;
        Client.Companion companion = Client.INSTANCE;
        str.getClass();
        resultCallback.getClass();
        client.p.submit(new vc(client, command, th, str, resultCallback, 1));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    @Override // defpackage.wb2
    public ImmutableList c(int i2, uga ugaVar, int[] iArr) {
        int i3;
        int i4;
        int i5;
        int i6;
        uga ugaVar2 = ugaVar;
        pb2 pb2Var = (pb2) this.a;
        String str = (String) this.c;
        int[] iArr2 = (int[]) this.b;
        Point point = (Point) this.d;
        int i7 = iArr2[i2];
        int i8 = point != null ? point.x : pb2Var.e;
        int i9 = point != null ? point.y : pb2Var.f;
        boolean z = pb2Var.f3721h;
        if (i8 == Integer.MAX_VALUE || i9 == Integer.MAX_VALUE) {
            i3 = Integer.MAX_VALUE;
        } else {
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < ugaVar2.a; i11++) {
                b bVar = ugaVar2.d[i11];
                int i12 = bVar.u;
                int i13 = bVar.v;
                if (i12 > 0 && i13 > 0) {
                    if (!z) {
                        i5 = i9;
                        i6 = i8;
                    } else if ((i12 > i13) != (i8 > i9)) {
                        i6 = i9;
                        i5 = i8;
                    } else {
                        i5 = i9;
                        i6 = i8;
                    }
                    int i14 = i12 * i5;
                    int i15 = i13 * i6;
                    Point point2 = i14 >= i15 ? new Point(i6, jya.f(i15, i12)) : new Point(jya.f(i14, i13), i5);
                    int i16 = bVar.u;
                    int i17 = i16 * i13;
                    if (i16 >= ((int) (point2.x * 0.98f)) && i13 >= ((int) (point2.y * 0.98f)) && i17 < i10) {
                        i10 = i17;
                    }
                }
            }
            i3 = i10;
        }
        ev4 ev4VarBuilder = ImmutableList.builder();
        int i18 = 0;
        while (i18 < ugaVar2.a) {
            b bVar2 = ugaVar2.d[i18];
            int i19 = bVar2.u;
            int i20 = (i19 == -1 || (i4 = bVar2.v) == -1) ? -1 : i19 * i4;
            ev4VarBuilder.d(new ac2(i2, ugaVar2, i18, pb2Var, iArr[i18], str, i7, i3 == Integer.MAX_VALUE || (i20 != -1 && i20 <= i3)));
            i18++;
            ugaVar2 = ugaVar;
        }
        return ev4VarBuilder.b();
    }

    @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadSuccessListener
    public void onConsentFormLoadSuccess(ConsentForm consentForm) {
        ((a) this.a).a((a.InterfaceC0027a) this.b, (FormError) this.c, (m0) this.d, consentForm);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        CredentialProviderPlayServicesImpl.onClearCredential$lambda$2((CredentialProviderPlayServicesImpl) this.a, (CancellationSignal) this.b, (Executor) this.c, (iw1) this.d, exc);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00c5  */
    @Override // com.google.android.gms.ads.nativead.NativeAd.OnNativeAdLoadedListener
    public void onNativeAdLoaded(NativeAd nativeAd) {
        RoundFrameLayout roundFrameLayout;
        kbb kbbVar;
        TextView textView;
        NativeAd nativeAd2;
        ImageView imageView;
        String str;
        c cVar;
        String responseId;
        PlayletEntity playletEntity;
        String str2 = (String) this.c;
        c cVar2 = (c) this.a;
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.b;
        Activity activity = (Activity) this.d;
        nativeAd.getClass();
        ug.b("NativeAdManager", "native", str2, nativeAd.getResponseInfo());
        Map mapE = cVar2.e();
        h hVar = cVar2.a;
        bv6 bv6Var = (bv6) mapE.get(str2);
        if (bv6Var != null) {
            bv6Var.b = 3;
        }
        if (appCompatActivity.isFinishing() || appCompatActivity.isDestroyed()) {
            nativeAd.destroy();
            return;
        }
        kbb kbbVar2 = (kbb) z02.c(LayoutInflater.from(activity), R.layout.view_native_ad_item_layout, null, false);
        nativeAd.setOnPaidEventListener(new cd(nativeAd, str2, 14, cVar2));
        NativeAdView nativeAdView = new NativeAdView(activity);
        ConstraintLayout constraintLayout = kbbVar2.A;
        ImageView imageView2 = kbbVar2.q;
        AppCompatButton appCompatButton = kbbVar2.s;
        TextView textView2 = kbbVar2.r;
        TextView textView3 = kbbVar2.u;
        RoundFrameLayout roundFrameLayout2 = kbbVar2.z;
        LinearLayout linearLayout = kbbVar2.w;
        nativeAdView.addView(constraintLayout);
        zu6 zu6Var = (zu6) cVar2.d().get(str2);
        if (zu6Var != null) {
            Object obj = zu6Var.a;
            NativeAd nativeAd3 = obj instanceof NativeAd ? (NativeAd) obj : null;
            if (nativeAd3 != null) {
                nativeAd3.destroy();
            }
            NativeAdView nativeAdView2 = zu6Var.c;
            if (nativeAdView2 != null) {
                nativeAdView2.destroy();
            }
            if (zu6Var.e != null) {
                zu6Var.a = nativeAd;
                zu6Var.b = kbbVar2;
                zu6Var.d = SystemClock.elapsedRealtime();
                ViewGroup viewGroup = zu6Var.e;
                viewGroup.getClass();
                if (viewGroup.getChildCount() != 0) {
                    ViewGroup viewGroup2 = zu6Var.e;
                    viewGroup2.getClass();
                    viewGroup2.removeAllViews();
                    ViewGroup viewGroup3 = zu6Var.e;
                    viewGroup3.getClass();
                    viewGroup3.addView(nativeAdView);
                }
                nativeAd2 = nativeAd;
                roundFrameLayout = roundFrameLayout2;
                kbbVar = kbbVar2;
                textView = textView3;
            } else {
                roundFrameLayout = roundFrameLayout2;
                kbbVar = kbbVar2;
                textView = textView3;
                nativeAd2 = nativeAd;
                cVar2.d().put(str2, new zu6(nativeAd2, kbbVar, nativeAdView, SystemClock.elapsedRealtime()));
            }
        } else {
            roundFrameLayout = roundFrameLayout2;
            kbbVar = kbbVar2;
            textView = textView3;
            nativeAd2 = nativeAd;
            cVar2.d().put(str2, new zu6(nativeAd2, kbbVar, nativeAdView, SystemClock.elapsedRealtime()));
        }
        boolean z = ((AdChapterFreeConfig) hVar.I().getValue()) != null && ((playletEntity = hVar.E) == null || playletEntity.getIs_paid() != 0);
        linearLayout.getClass();
        linearLayout.setVisibility(z ? 0 : 8);
        if (z) {
            goa.n(new yu6(cVar2, str2, 2), kbbVar.y);
            goa.n(new yu6(cVar2, str2, 3), linearLayout);
        }
        MediaView mediaView = new MediaView(activity);
        mediaView.setMediaContent(nativeAd2.getMediaContent());
        nativeAdView.setMediaView(mediaView);
        roundFrameLayout.removeAllViews();
        roundFrameLayout.addView(mediaView, new FrameLayout.LayoutParams(-1, -1));
        String headline = nativeAd2.getHeadline();
        if (headline == null) {
            headline = "";
        }
        textView.setText(headline);
        nativeAdView.setHeadlineView(textView);
        String body = nativeAd2.getBody();
        if (body == null) {
            body = "";
        }
        textView2.setText(body);
        nativeAdView.setBodyView(textView2);
        String callToAction = nativeAd2.getCallToAction();
        appCompatButton.setText(callToAction != null ? callToAction : "");
        nativeAdView.setCallToActionView(appCompatButton);
        NativeAd.Image icon = nativeAd2.getIcon();
        Drawable drawable = icon != null ? icon.getDrawable() : null;
        if (drawable != null) {
            float fB = z69.b(4.0f);
            imageView = imageView2;
            str = null;
            ea1 ea1Var = new ea1(activity, 0, fB, fB, fB, fB);
            ea1Var.b = drawable;
            imageView.setImageDrawable(ea1Var);
        } else {
            imageView = imageView2;
            str = null;
            imageView.getClass();
            imageView.setVisibility(8);
        }
        nativeAdView.setIconView(imageView);
        nativeAdView.setNativeAd(nativeAd2);
        tg tgVarO = ofa.O(nativeAd2.getResponseInfo());
        Double d = tgVarO.a;
        String str3 = tgVarO.b;
        String str4 = tgVarO.c;
        EpisodeEntity episodeEntityK = hVar.K();
        ResponseInfo responseInfo = nativeAd2.getResponseInfo();
        if (responseInfo != null) {
            responseId = responseInfo.getResponseId();
            cVar = cVar2;
        } else {
            cVar = cVar2;
            responseId = str;
        }
        ResponseInfo responseInfo2 = nativeAd2.getResponseInfo();
        c.i(cVar, "preload", str2, episodeEntityK, responseId, null, null, d, str3, str4, responseInfo2 != null ? responseInfo2.getMediationAdapterClassName() : str, 48);
    }

    public /* synthetic */ p91(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ p91(String str, c cVar, AppCompatActivity appCompatActivity, Activity activity) {
        this.c = str;
        this.a = cVar;
        this.b = appCompatActivity;
        this.d = activity;
    }

    @Override // com.applovin.impl.d.b
    public void a(Activity activity) {
        l.a((v2) this.a, (n) this.b, (o) this.c, (com.applovin.impl.sdk.l) this.d, (MaxDebuggerAdUnitDetailActivity) activity);
    }

    @Override // com.applovin.impl.sdk.d.c
    public void a(com.applovin.impl.sdk.ad.b bVar, String str) {
        ((e) this.a).a((e.a) this.b, (d.a) this.c, (u) this.d, bVar, str);
    }
}
