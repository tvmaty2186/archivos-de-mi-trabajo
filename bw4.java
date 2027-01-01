package defpackage;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Handler;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.applovin.impl.g3;
import com.applovin.impl.i;
import com.applovin.impl.mediation.ads.MaxAdViewImpl;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.cms.ad.sdk.api.ump.UmpManager;
import com.crazymaple.reelshort.novel.read.fragment.NovelControlPanelFragment;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.appevents.iap.d;
import com.facebook.appevents.iap.e;
import com.facebook.appevents.iap.f;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.common.collect.ImmutableList;
import com.iab.omid.library.appodeal.adsession.ErrorType;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.hall.MainFragment$updateMyListRedPoint$lambda$0$0$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.NewMyListFragment$updateMyListTabPoint$lambda$0$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.player.dialog.PlayerMultipleControlView2;
import com.newleaf.app.android.victor.view.roundview.RoundConstraintLayout;
import com.tiktok.appevents.TTAppEventLogger;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import io.bidmachine.ads.networks.adaptiverendering.measurer.OMMeasurer;
import java.lang.ref.WeakReference;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class bw4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bw4(MintegralMediationAdapter mintegralMediationAdapter, Map map, Context context, InitializationCompleteCallback initializationCompleteCallback) {
        this.a = 11;
        this.d = map;
        this.b = context;
        this.c = initializationCompleteCallback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        LottieAnimationView lottieAnimationView;
        int i2 = 2;
        boolean zBooleanValue = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                e eVar = (e) this.d;
                InAppPurchaseUtils.IAPProductType iAPProductType = (InAppPurchaseUtils.IAPProductType) this.b;
                Runnable runnable = (Runnable) this.c;
                if (st1.a.contains(e.class)) {
                    return;
                }
                try {
                    Class cls = eVar.f;
                    iAPProductType.getClass();
                    InAppPurchaseUtils.e(eVar.b, eVar.j, eVar.d(), iAPProductType.getType(), Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new d(eVar, iAPProductType, runnable)));
                    return;
                } catch (Throwable th) {
                    st1.a(e.class, th);
                    return;
                }
            case 1:
                f fVar = (f) this.d;
                InAppPurchaseUtils.IAPProductType iAPProductType2 = (InAppPurchaseUtils.IAPProductType) this.b;
                Runnable runnable2 = (Runnable) this.c;
                if (st1.a.contains(f.class)) {
                    return;
                }
                try {
                    Class cls2 = fVar.o;
                    iAPProductType2.getClass();
                    InAppPurchaseUtils.e(fVar.b, fVar.q, fVar.d(), fVar.g(iAPProductType2), Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new bp1(fVar, new Object[]{iAPProductType2, runnable2}, i2)));
                    return;
                } catch (Throwable th2) {
                    st1.a(f.class, th2);
                    return;
                }
            case 2:
                Context context = (Context) this.d;
                String str = (String) this.b;
                ud3 ud3Var = (ud3) this.c;
                context.getClass();
                String strK0 = in7.k0(str);
                yna ynaVar = fra.a;
                fra.b(c94.u(context, strK0), ud3Var);
                return;
            case 3:
                ds5 ds5Var = (ds5) this.d;
                View view = (View) this.b;
                h63 h63Var = (h63) this.c;
                WeakReference weakReference = u36.a;
                u36.d(ds5Var, view, h63Var);
                return;
            case 4:
                ds5 ds5Var2 = (ds5) this.d;
                View view2 = (View) this.b;
                MainFragment mainFragment = (MainFragment) this.c;
                LinkedHashSet linkedHashSet = MainFragment.L;
                ki1.C(b.a(ds5Var2), null, null, new MainFragment$updateMyListRedPoint$lambda$0$0$$inlined$withOnResumed$1(ds5Var2, null, view2, mainFragment), 3);
                return;
            case 5:
                ((MaxAdViewImpl) this.d).a((a.InterfaceC0023a) this.b, (i) this.c);
                return;
            case 6:
                ((MaxFullscreenAdImpl.b) this.d).a((g3) this.b, (MaxAd) this.c);
                return;
            case 7:
                ((MaxFullscreenAdImpl.b) this.d).a((String) this.b, (MaxError) this.c);
                return;
            case 8:
                qe6 qe6Var = (qe6) this.d;
                ev4 ev4Var = (ev4) this.b;
                xe6 xe6Var = (xe6) this.c;
                q52 q52Var = qe6Var.c;
                ImmutableList immutableListB = ev4Var.b();
                p52 p52Var = q52Var.d;
                uu7 uu7Var = q52Var.g;
                uu7Var.getClass();
                p52Var.getClass();
                p52Var.a = ImmutableList.copyOf((Collection) immutableListB);
                if (!immutableListB.isEmpty()) {
                    p52Var.e = (xe6) immutableListB.get(0);
                    xe6Var.getClass();
                    p52Var.f = xe6Var;
                }
                if (((xe6) p52Var.d) == null) {
                    p52Var.d = p52.d(uu7Var, (ImmutableList) p52Var.a, (xe6) p52Var.e, (gda) p52Var.c);
                }
                p52Var.j(((rf3) uu7Var).k());
                return;
            case 9:
                re6 re6Var = (re6) this.d;
                ev4 ev4Var2 = (ev4) this.b;
                ye6 ye6Var = (ye6) this.c;
                r52 r52Var = re6Var.c;
                ImmutableList immutableListB2 = ev4Var2.b();
                p52 p52Var2 = r52Var.d;
                tu7 tu7Var = r52Var.g;
                tu7Var.getClass();
                p52Var2.getClass();
                p52Var2.a = ImmutableList.copyOf((Collection) immutableListB2);
                if (!immutableListB2.isEmpty()) {
                    p52Var2.e = (ye6) immutableListB2.get(0);
                    ye6Var.getClass();
                    p52Var2.f = ye6Var;
                }
                if (((ye6) p52Var2.d) == null) {
                    p52Var2.d = p52.e(tu7Var, (ImmutableList) p52Var2.a, (ye6) p52Var2.e, (hda) p52Var2.c);
                }
                p52Var2.i(((sf3) tu7Var).m());
                return;
            case 10:
                v13 v13Var = (v13) this.d;
                ((lf6) this.b).d(v13Var.a, v13Var.b, (yd6) this.c);
                return;
            case 11:
                Map<String, String> map = (Map) this.d;
                Context context2 = (Context) this.b;
                MintegralMediationAdapter.d.init(map, context2, new ah6(1 == true ? 1 : 0, context2, (InitializationCompleteCallback) this.c));
                return;
            case 12:
                View view3 = (View) this.d;
                ws6 ws6Var = (ws6) this.b;
                QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) this.c;
                Object tag = view3.getTag(R.id.ll_tags);
                LibraryBookBean libraryBookBean = tag instanceof LibraryBookBean ? (LibraryBookBean) tag : null;
                if (libraryBookBean != null) {
                    ws6Var.a((db5) holder.getDataBinding(), libraryBookBean);
                    return;
                }
                return;
            case 13:
                ds5 ds5Var3 = (ds5) this.d;
                ki1.C(b.a(ds5Var3), null, null, new NewMyListFragment$updateMyListTabPoint$lambda$0$$inlined$withOnResumed$1(ds5Var3, null, (View) this.b, (String) this.c), 3);
                return;
            case 14:
                f6b f6bVar = (f6b) this.d;
                View view4 = (View) this.b;
                NovelControlPanelFragment novelControlPanelFragment = (NovelControlPanelFragment) this.c;
                if (f6bVar != null && (lottieAnimationView = f6bVar.q) != null) {
                    lottieAnimationView.d();
                }
                view4.setVisibility(8);
                novelControlPanelFragment.k = null;
                return;
            case 15:
                OMMeasurer.trackError$lambda$6((OMMeasurer) this.d, (ErrorType) this.b, (String) this.c);
                return;
            case 16:
                OMMeasurer.destroy$lambda$2((OMMeasurer) this.d, (Runnable) this.c, (Handler) this.b);
                return;
            case 17:
                kg5 kg5Var = (kg5) this.d;
                nn7 nn7Var = (nn7) this.b;
                ks6 ks6Var = (ks6) this.c;
                View view5 = kg5Var.C;
                ViewGroup.LayoutParams layoutParams = view5.getLayoutParams();
                RoundConstraintLayout roundConstraintLayout = kg5Var.r;
                layoutParams.height = roundConstraintLayout.getHeight();
                view5.setLayoutParams(layoutParams);
                nn7Var.d = true;
                view5.getClass();
                int width = roundConstraintLayout.getWidth();
                view5.setVisibility(0);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view5, "translationX", 0.0f, (goa.e(236.0f) + width) * 2);
                objectAnimatorOfFloat.setDuration(3000L);
                objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                objectAnimatorOfFloat.setRepeatCount(2);
                objectAnimatorOfFloat.addListener(new j57(1 == true ? 1 : 0, view5));
                objectAnimatorOfFloat.start();
                ks6Var.invoke(objectAnimatorOfFloat);
                return;
            case 18:
                PlayerMultipleControlView2 playerMultipleControlView2 = (PlayerMultipleControlView2) this.d;
                k5b k5bVar = (k5b) this.b;
                String str2 = (String) this.c;
                int i4 = PlayerMultipleControlView2.g;
                try {
                    Context context3 = playerMultipleControlView2.getContext();
                    context3.getClass();
                    if (((AppCompatActivity) context3).getLifecycle().b() == Lifecycle$State.RESUMED) {
                        k5bVar.l.r.D.setContentText(str2);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 19:
                iz7.a((iz7) this.d, (SurfaceView) this.b, (zo6) this.c);
                return;
            case 20:
                w78 w78Var = (w78) this.d;
                ry0 ry0Var = (ry0) this.b;
                androidx.work.impl.d dVar = (androidx.work.impl.d) this.c;
                try {
                    zBooleanValue = ((Boolean) ry0Var.b.get()).booleanValue();
                    break;
                } catch (InterruptedException | ExecutionException unused) {
                }
                synchronized (w78Var.k) {
                    try {
                        tub tubVarK = jr0.k(dVar.a);
                        String str3 = tubVarK.a;
                        if (w78Var.c(str3) == dVar) {
                            w78Var.b(str3);
                        }
                        vy5.c().getClass();
                        ArrayList arrayList = w78Var.j;
                        int size = arrayList.size();
                        while (i3 < size) {
                            Object obj = arrayList.get(i3);
                            i3++;
                            ((vd3) obj).c(tubVarK, zBooleanValue);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return;
            case 21:
                ((IUnityAdsInitializationListener) this.d).onInitializationFailed((UnityAds.UnityAdsInitializationError) this.b, (String) this.c);
                return;
            case 22:
                TTAppEventLogger.lambda$monitorMetric$8((String) this.d, (JSONObject) this.b, (JSONObject) this.c);
                return;
            case 23:
                TextView textView = (TextView) this.d;
                textView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, textView.getHeight(), (int[]) this.b, (float[]) this.c, Shader.TileMode.CLAMP));
                textView.invalidate();
                return;
            case 24:
                UmpManager.loadAndShowConsentFormIfRequired$lambda$1((Activity) this.d, (UmpManager) this.b, (UmpManager.OnConsentGatheringCompleteListener) this.c);
                return;
            case 25:
                UnityAds.show$lambda$16$lambda$15$lambda$14((IUnityAdsShowListener) this.d, (String) this.b, (Throwable) this.c);
                return;
            case 26:
                UnityAds.load$lambda$22$lambda$21$lambda$20((IUnityAdsLoadListener) this.d, (String) this.b, (Throwable) this.c);
                return;
            case 27:
                RecyclerView recyclerView = (RecyclerView) this.d;
                ConstraintLayout constraintLayout = ((jc5) this.b).B;
                vta vtaVar = (vta) this.c;
                if (recyclerView.getRootView().isAttachedToWindow()) {
                    int measuredHeight = constraintLayout.getMeasuredHeight();
                    MultiTypeAdapter adapter = vtaVar.getAdapter();
                    aua auaVar = adapter instanceof aua ? (aua) adapter : null;
                    if (auaVar != null) {
                        int i5 = auaVar.f298i;
                        if (measuredHeight > i5) {
                            auaVar.f298i = measuredHeight;
                            auaVar.notifyItemRangeChanged(0, auaVar.getItemCount(), Boolean.TRUE);
                            return;
                        } else {
                            if (i5 <= 0 || measuredHeight == i5) {
                                return;
                            }
                            constraintLayout.getClass();
                            u8b.a(constraintLayout, -1, Integer.valueOf(auaVar.f298i));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 28:
                RecyclerView recyclerView2 = (RecyclerView) this.d;
                ConstraintLayout constraintLayout2 = ((ze5) this.b).q;
                iua iuaVar = (iua) this.c;
                if (recyclerView2.getRootView().isAttachedToWindow()) {
                    int measuredHeight2 = constraintLayout2.getMeasuredHeight();
                    MultiTypeAdapter adapter2 = iuaVar.getAdapter();
                    aua auaVar2 = adapter2 instanceof aua ? (aua) adapter2 : null;
                    if (auaVar2 != null) {
                        int i6 = auaVar2.f298i;
                        if (measuredHeight2 > i6) {
                            auaVar2.f298i = measuredHeight2;
                            auaVar2.notifyItemRangeChanged(0, auaVar2.getItemCount(), Boolean.TRUE);
                            return;
                        } else {
                            if (i6 <= 0 || measuredHeight2 == i6) {
                                return;
                            }
                            constraintLayout2.getClass();
                            u8b.a(constraintLayout2, Integer.valueOf(goa.e(311.0f)), Integer.valueOf(auaVar2.f298i));
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                com.newleaf.app.android.victor.hall.foryou.adapterMul.a aVar = (com.newleaf.app.android.victor.hall.foryou.adapterMul.a) this.d;
                View view6 = (View) this.b;
                Float f = (Float) this.c;
                if (aVar.v(view6, f)) {
                    view6.setVisibility(0);
                    view6.getLayoutParams();
                    return;
                } else {
                    rv.C("PlayForYou", "ForYouLevelTag showWhenReady firstTryFailed");
                    ConstraintLayout constraintLayout3 = aVar.m.u;
                    constraintLayout3.getClass();
                    gf7.a(constraintLayout3, new t01(7, constraintLayout3, aVar, view6, f, false));
                    return;
                }
        }
    }

    public /* synthetic */ bw4(OMMeasurer oMMeasurer, Runnable runnable, Handler handler) {
        this.a = 16;
        this.d = oMMeasurer;
        this.c = runnable;
        this.b = handler;
    }

    public /* synthetic */ bw4(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
