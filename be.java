package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.c;
import androidx.fragment.app.d0;
import androidx.fragment.app.g;
import androidx.recyclerview.widget.ComicLayoutManager;
import com.airbnb.lottie.LottieAnimationView;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.cms.ad.sdk.lifecycle.AppLifecycleMonitor;
import com.crazymaple.im.callback.CompletionCallback;
import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.client.Client;
import com.crazymaple.im.client.ClientState;
import com.crazymaple.im.internal.protocol.Protocol;
import com.crazymaple.im.tracking.f;
import com.crazymaple.reelshort.comic.read.fragment.ComicControlPanelFragment;
import com.crazymaple.reelshort.common.dialog.ExitRecommendDialog;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.appevents.iap.b;
import com.facebook.react.bridge.Callback;
import com.facebook.react.modules.dialog.DialogModule;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.crashlytics.internal.common.a;
import com.google.firebase.messaging.EnhancedIntentService;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.dialog.beforeComplete.BeforeCompleteRecommendDialog;
import com.newleaf.app.android.victor.player.exitRecommend.ExitPlayRetainDialog;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRecommendV3Dialog;
import com.newleaf.app.android.victor.view.ExpandableFlowLayout;
import com.unity3d.services.core.di.ServiceProvider;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.s;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.AdRequest;
import io.bidmachine.AdsFormat;
import io.bidmachine.BidMachine;
import io.bidmachine.BidTokenCallback;
import io.bidmachine.internal.j;
import io.bidmachine.protobuf.sdk.MaskedSignals;
import io.bidmachine.rendering.ad.view.AdView;
import io.bidmachine.rendering.measurer.BaseCompositeMeasurer;
import io.bidmachine.t;
import io.bidmachine.util.SystemComponent;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class be implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ be(au1 au1Var, Throwable th) {
        this.a = 16;
        Map map = Collections.EMPTY_MAP;
        this.b = au1Var;
        this.c = th;
        this.d = map;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        List<String> listL0;
        LottieAnimationView lottieAnimationView;
        List<String> listL1;
        ExpandableFlowLayout expandableFlowLayout;
        ConstraintLayout constraintLayout;
        ExpandableFlowLayout expandableFlowLayout2;
        List<String> listL2;
        ExpandableFlowLayout expandableFlowLayout3;
        ConstraintLayout constraintLayout2;
        ExpandableFlowLayout expandableFlowLayout4;
        List<String> listL3;
        ExpandableFlowLayout expandableFlowLayout5;
        ConstraintLayout constraintLayout3;
        ExpandableFlowLayout expandableFlowLayout6;
        int i2 = 1;
        switch (this.a) {
            case 0:
                AdRequest.lambda$build$3((t) this.b, (MaskedSignals.Builder) this.c, (j) this.d);
                return;
            case 1:
                AdView adView = (AdView) this.b;
                m5 m5Var = (m5) this.c;
                eb3 eb3Var = (eb3) this.d;
                int i3 = AdView.q;
                m5Var.getClass();
                hf hfVar = adView.adViewListener;
                if (hfVar != null) {
                    hfVar.H(adView, m5Var, eb3Var);
                    return;
                }
                return;
            case 2:
                AdView adView2 = (AdView) this.b;
                SystemComponent systemComponent = (SystemComponent) this.c;
                a91 a91Var = (a91) this.d;
                int i4 = AdView.q;
                hf hfVar2 = adView2.adViewListener;
                if (hfVar2 != null) {
                    hfVar2.z(adView2, systemComponent, a91Var);
                    return;
                }
                return;
            case 3:
                AnalyticsClient.b((Sdk.SDKError.Reason) this.b, (String) this.c, (s) this.d);
                return;
            case 4:
                ((AppLifecycleMonitor) this.b).init((Application) this.c, (String) this.d);
                return;
            case 5:
                ((AppLovinAdServiceImpl) this.b).a((AppLovinAdLoadListener) this.c, (AppLovinAd) this.d);
                return;
            case 6:
                ((AppLovinAdServiceImpl) this.b).a((AppLovinError) this.c, (AppLovinAdLoadListener) this.d);
                return;
            case 7:
                BaseCompositeMeasurer.a((BaseCompositeMeasurer) this.b, (Handler) this.c, (Runnable) this.d);
                return;
            case 8:
                BeforeCompleteRecommendDialog beforeCompleteRecommendDialog = (BeforeCompleteRecommendDialog) this.b;
                List list = (List) this.c;
                Context context = (Context) this.d;
                if (beforeCompleteRecommendDialog.isAdded()) {
                    ((nl2) beforeCompleteRecommendDialog.o()).v.removeAllViews();
                    if (list == null || (listL0 = CollectionsKt.l0(list, 2)) == null) {
                        return;
                    }
                    for (String str : listL0) {
                        TextView textView = new TextView(context);
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setColor(context.getResources().getColor(R.color.tag_secondary_normal, null));
                        gradientDrawable.setCornerRadius(z69.a(4.0f));
                        textView.setBackground(gradientDrawable);
                        textView.setPadding(goa.e(6.0f), goa.e(4.0f), goa.e(6.0f), goa.e(4.0f));
                        textView.setTextColor(context.getResources().getColor(R.color.texticon_secondary, null));
                        textView.setTextSize(10.0f);
                        textView.setText(str);
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                        textView.setMaxLines(1);
                        textView.setMaxWidth(goa.e(224.0f));
                        textView.setIncludeFontPadding(false);
                        ((nl2) beforeCompleteRecommendDialog.o()).v.addView(textView);
                    }
                    return;
                }
                return;
            case 9:
                BidMachine.lambda$getBidToken$18((BidTokenCallback) this.b, (Context) this.c, (AdPlacementConfig) this.d);
                return;
            case 10:
                it0 it0Var = (it0) this.b;
                px0 px0Var = (px0) this.c;
                o83 o83Var = (o83) this.d;
                wt9 wt9Var = it0Var.g;
                px0Var.getClass();
                try {
                    it0Var.e(px0Var, o83Var);
                    o83Var.getClass();
                    wt9Var.S(px0Var, o83Var);
                    o83Var.close();
                    return;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        o83Var.getClass();
                        wt9Var.S(px0Var, o83Var);
                        o83Var.close();
                        throw th2;
                    }
                }
            case 11:
                Client client = (Client) this.b;
                final CompletionCallback completionCallback = (CompletionCallback) this.c;
                String str2 = (String) this.d;
                Client.Companion companion = Client.INSTANCE;
                str2.getClass();
                if (client.getJ() != ClientState.CONNECTED) {
                    IOException iOException = new IOException("WebSocket is not connected");
                    AtomicBoolean atomicBoolean = f.a;
                    f.a(null, ServiceProvider.NAMED_SDK, iOException.getMessage());
                    if (completionCallback != null) {
                        completionCallback.onFail(iOException);
                        return;
                    }
                    return;
                }
                if (str2.length() != 0) {
                    client.d = str2;
                    client.i(str2, new ResultCallback<Protocol.RefreshResult>() { // from class: com.crazymaple.im.client.Client$refreshConnectionToken$1$1
                        @Override // com.crazymaple.im.callback.ResultCallback
                        public void onFail(@NotNull Throwable error) {
                            error.getClass();
                            CompletionCallback completionCallback2 = completionCallback;
                            if (completionCallback2 != null) {
                                completionCallback2.onFail(error);
                            }
                        }

                        @Override // com.crazymaple.im.callback.ResultCallback
                        public void onSuccess(@NotNull Protocol.RefreshResult result) {
                            result.getClass();
                            CompletionCallback completionCallback2 = completionCallback;
                            if (completionCallback2 != null) {
                                completionCallback2.onSuccess();
                            }
                        }
                    });
                    return;
                }
                IOException iOException2 = new IOException("connection token is empty");
                AtomicBoolean atomicBoolean2 = f.a;
                f.a(null, ServiceProvider.NAMED_SDK, iOException2.getMessage());
                if (completionCallback != null) {
                    completionCallback.onFail(iOException2);
                    return;
                }
                return;
            case 12:
                f6b f6bVar = (f6b) this.b;
                View view = (View) this.c;
                ComicControlPanelFragment comicControlPanelFragment = (ComicControlPanelFragment) this.d;
                if (f6bVar != null && (lottieAnimationView = f6bVar.q) != null) {
                    lottieAnimationView.d();
                }
                view.setVisibility(8);
                comicControlPanelFragment.j = null;
                return;
            case 13:
                ((ComicLayoutManager) this.b).scrollToPositionWithOffset(((Ref$IntRef) this.c).element, ((Ref$IntRef) this.d).element);
                return;
            case 14:
                View view2 = (View) this.b;
                oc ocVar = (oc) this.c;
                oc ocVar2 = (oc) this.d;
                view2.setOnLongClickListener(new ii1(ocVar, 0));
                view2.setOnClickListener(new zo0(i2, new long[]{-1000}, ocVar2));
                return;
            case 15:
                au1 au1Var = (au1) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                a aVar = au1Var.f294h;
                aVar.getClass();
                try {
                    ((uo3) aVar.d.d).d(str3, str4);
                    return;
                } catch (IllegalArgumentException e) {
                    Context context2 = aVar.a;
                    if (context2 != null && (context2.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 16:
                au1 au1Var2 = (au1) this.b;
                Throwable th3 = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                a aVar2 = au1Var2.f294h;
                Thread threadCurrentThread = Thread.currentThread();
                aVar2.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                hv1 hv1Var = aVar2.n;
                if (hv1Var == null || !hv1Var.e.get()) {
                    long j = jCurrentTimeMillis / 1000;
                    String strE = aVar2.e();
                    if (strE == null) {
                        return;
                    }
                    xc3 xc3Var = new xc3(strE, j, map);
                    em3 em3Var = aVar2.m;
                    em3Var.getClass();
                    em3Var.h(th3, threadCurrentThread, "error", xc3Var, false);
                    return;
                }
                return;
            case 17:
                throw null;
            case 18:
                ViewGroup viewGroup = (ViewGroup) this.b;
                View view3 = (View) this.c;
                c cVar = (c) this.d;
                viewGroup.getClass();
                viewGroup.endViewTransition(view3);
                cVar.c.a.c(cVar);
                return;
            case 19:
                d0 d0Var = (d0) this.b;
                d0 d0Var2 = (d0) this.c;
                g gVar = (g) this.d;
                Fragment fragment = d0Var.c;
                Fragment fragment2 = d0Var2.c;
                boolean z = gVar.o;
                d24 d24Var = y14.a;
                fragment.getClass();
                fragment2.getClass();
                if (z) {
                    fragment2.getEnterTransitionCallback();
                    return;
                } else {
                    fragment.getEnterTransitionCallback();
                    return;
                }
            case 20:
                DialogModule.showAlert$lambda$0((tk2) this.b, (Bundle) this.c, (Callback) this.d);
                return;
            case 21:
                xz1 xz1Var = (xz1) this.b;
                f6c f6cVar = (f6c) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    bv3 bv3VarJ = f6c.j(xz1Var.a);
                    if (bv3VarJ == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    av3 av3Var = (av3) bv3VarJ.a;
                    synchronized (av3Var.d) {
                        av3Var.f = threadPoolExecutor;
                        break;
                    }
                    bv3VarJ.a.a(new p73(f6cVar, threadPoolExecutor));
                    return;
                } catch (Throwable th4) {
                    f6cVar.F(th4);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 22:
                EnhancedIntentService enhancedIntentService = (EnhancedIntentService) this.b;
                Intent intent = (Intent) this.c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
                int i5 = EnhancedIntentService.a;
                try {
                    enhancedIntentService.handleIntent(intent);
                    return;
                } finally {
                    taskCompletionSource.setResult(null);
                }
            case 23:
                ExitPlayRetainDialog exitPlayRetainDialog = (ExitPlayRetainDialog) this.b;
                List list2 = (List) this.c;
                Context context3 = (Context) this.d;
                po5 po5Var = (po5) exitPlayRetainDialog.c;
                if (po5Var != null && (expandableFlowLayout2 = po5Var.w) != null) {
                    expandableFlowLayout2.removeAllViews();
                }
                if (list2 == null || (listL1 = CollectionsKt.l0(list2, 2)) == null) {
                    return;
                }
                for (String str5 : listL1) {
                    TextView textView2 = new TextView(context3);
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setColor(pq1.getColor(context3, R.color.tag_secondary_normal));
                    gradientDrawable2.setCornerRadius(z69.a(4.0f));
                    textView2.setBackground(gradientDrawable2);
                    textView2.setPadding(goa.e(6.0f), goa.e(4.0f), goa.e(6.0f), goa.e(4.0f));
                    textView2.setTextColor(pq1.getColor(context3, R.color.texticon_secondary));
                    textView2.setTextAppearance(R.style.caption_regular);
                    textView2.setText(str5);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setMaxLines(1);
                    po5 po5Var2 = (po5) exitPlayRetainDialog.c;
                    textView2.setMaxWidth(((po5Var2 == null || (constraintLayout = po5Var2.t) == null) ? z69.i() : constraintLayout.getWidth()) - goa.e(40.0f));
                    textView2.setIncludeFontPadding(false);
                    po5 po5Var3 = (po5) exitPlayRetainDialog.c;
                    if (po5Var3 != null && (expandableFlowLayout = po5Var3.w) != null) {
                        expandableFlowLayout.addView(textView2);
                    }
                }
                return;
            case 24:
                ExitRecommendDialog exitRecommendDialog = (ExitRecommendDialog) this.b;
                List list3 = (List) this.c;
                Context context4 = (Context) this.d;
                qo5 qo5Var = (qo5) exitRecommendDialog.c;
                if (qo5Var != null && (expandableFlowLayout4 = qo5Var.w) != null) {
                    expandableFlowLayout4.removeAllViews();
                }
                if (list3 == null || (listL2 = CollectionsKt.l0(list3, 2)) == null) {
                    return;
                }
                for (String str6 : listL2) {
                    TextView textView3 = new TextView(context4);
                    GradientDrawable gradientDrawable3 = new GradientDrawable();
                    gradientDrawable3.setColor(pq1.getColor(context4, R.color.tag_secondary_normal));
                    gradientDrawable3.setCornerRadius(z69.a(4.0f));
                    textView3.setBackground(gradientDrawable3);
                    textView3.setPadding(goa.e(6.0f), goa.e(4.0f), goa.e(6.0f), goa.e(4.0f));
                    textView3.setTextColor(pq1.getColor(context4, R.color.texticon_secondary));
                    textView3.setTextAppearance(R.style.caption_regular);
                    textView3.setText(str6);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setMaxLines(1);
                    qo5 qo5Var2 = (qo5) exitRecommendDialog.c;
                    textView3.setMaxWidth(((qo5Var2 == null || (constraintLayout2 = qo5Var2.t) == null) ? z69.i() : constraintLayout2.getWidth()) - goa.e(40.0f));
                    textView3.setIncludeFontPadding(false);
                    qo5 qo5Var3 = (qo5) exitRecommendDialog.c;
                    if (qo5Var3 != null && (expandableFlowLayout3 = qo5Var3.w) != null) {
                        expandableFlowLayout3.addView(textView3);
                    }
                }
                return;
            case 25:
                ExitRecommendV3Dialog exitRecommendV3Dialog = (ExitRecommendV3Dialog) this.b;
                List list4 = (List) this.c;
                Context context5 = (Context) this.d;
                ro5 ro5Var = (ro5) exitRecommendV3Dialog.c;
                if (ro5Var != null && (expandableFlowLayout6 = ro5Var.w) != null) {
                    expandableFlowLayout6.removeAllViews();
                }
                if (list4 == null || (listL3 = CollectionsKt.l0(list4, 2)) == null) {
                    return;
                }
                for (String str7 : listL3) {
                    TextView textView4 = new TextView(context5);
                    GradientDrawable gradientDrawable4 = new GradientDrawable();
                    gradientDrawable4.setColor(pq1.getColor(context5, R.color.tag_secondary_normal));
                    gradientDrawable4.setCornerRadius(z69.a(4.0f));
                    textView4.setBackground(gradientDrawable4);
                    textView4.setPadding(goa.e(6.0f), goa.e(4.0f), goa.e(6.0f), goa.e(4.0f));
                    textView4.setTextColor(pq1.getColor(context5, R.color.texticon_secondary));
                    textView4.setTextAppearance(R.style.caption_regular);
                    textView4.setText(str7);
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setMaxLines(1);
                    ro5 ro5Var2 = (ro5) exitRecommendV3Dialog.c;
                    textView4.setMaxWidth(((ro5Var2 == null || (constraintLayout3 = ro5Var2.s) == null) ? z69.i() : constraintLayout3.getWidth()) - goa.e(40.0f));
                    textView4.setIncludeFontPadding(false);
                    ro5 ro5Var3 = (ro5) exitRecommendV3Dialog.c;
                    if (ro5Var3 != null && (expandableFlowLayout5 = ro5Var3.w) != null) {
                        expandableFlowLayout5.addView(textView4);
                    }
                }
                return;
            case 26:
                c44 c44Var = (c44) this.b;
                m5 m5Var2 = (m5) this.c;
                eb3 eb3Var2 = (eb3) this.d;
                m5Var2.getClass();
                pz pzVar = c44Var.c;
                if (pzVar != null) {
                    pzVar.H(c44Var, m5Var2, eb3Var2);
                    return;
                }
                return;
            case 27:
                y54 y54Var = (y54) this.b;
                io.bidmachine.ads.networks.gam.c cVar2 = (io.bidmachine.ads.networks.gam.c) this.c;
                AdsFormat adsFormat = (AdsFormat) this.d;
                y54Var.getClass();
                cVar2.run();
                String str8 = cVar2.a;
                synchronized (y54Var.c) {
                    try {
                        Map map2 = (Map) y54Var.b.get(adsFormat);
                        if (map2 != null) {
                            map2.remove(str8);
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                    break;
                }
                return;
            case 28:
                ImageViewUtils.a((l) this.b, (Bitmap) this.c, (ImageView) this.d);
                return;
            default:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.b;
                InAppPurchaseUtils.BillingClientVersion billingClientVersion = (InAppPurchaseUtils.BillingClientVersion) this.c;
                Context context6 = (Context) this.d;
                if (st1.a.contains(b.class)) {
                    return;
                }
                try {
                    ((com.facebook.appevents.iap.c) ref$ObjectRef.element).a(InAppPurchaseUtils.IAPProductType.SUBS, new aw4(billingClientVersion, context6, 1));
                    return;
                } catch (Throwable th6) {
                    st1.a(b.class, th6);
                    return;
                }
        }
    }

    public /* synthetic */ be(x3 x3Var, String str, Double d, Double d2) {
        this.a = 17;
        this.b = str;
        this.c = d;
        this.d = d2;
    }

    public /* synthetic */ be(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
