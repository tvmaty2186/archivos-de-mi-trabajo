package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a;
import androidx.fragment.app.w;
import androidx.viewpager2.widget.ViewPager2;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import com.crazymaple.reelshort.common.bean.CatalogOpenType;
import com.crazymaple.reelshort.novel.catalog.NovelCatalogDialog;
import com.crazymaple.reelshort.novel.read.fragment.NovelControlPanelFragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.out.strategy.component.NativeComponentStrategy;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.cmsrn.bridge.router.NativeRouterModule;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailActivity;
import com.newleaf.app.android.victor.library.fragment.NewMyListFragment;
import com.newleaf.app.android.victor.paylib.dialog.PayRetentionPopupHelper$Variant;
import com.newleaf.app.android.victor.paylib.dialog.PaymentProtectionDialog;
import com.newleaf.app.android.victor.player.ad.view.PlayerRecommendVideoCardView;
import com.newleaf.app.android.victor.player.dialog.PlayerAudioDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerSubtitleDialog;
import com.newleaf.app.android.victor.player.newunlock.NewRechargeDialog;
import com.newleaf.app.android.victor.player.statistics.PlayStatisticsFloatContainer;
import com.newleaf.app.android.victor.player.view.PlayerExitRecommendLayoutManager;
import com.newleaf.app.android.victor.profile.actor.MyFollowedActorActivity;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.newleaf.app.android.victor.view.NewDeleteHistoryView;
import com.newleaf.app.android.victor.view.RoundImageView;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TJPlacement;
import io.bidmachine.NetworkRegistry;
import io.bidmachine.NetworkRegistryCallback;
import io.bidmachine.iab.mraid.MraidView;
import io.bidmachine.iab.mraid.MraidWebView;
import io.bidmachine.iab.mraid.d;
import io.bidmachine.iab.mraid.h;
import io.bidmachine.media3.ui.PlayerControlView;
import io.bidmachine.media3.ui.PlayerView;
import io.bidmachine.util.e;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeoutException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class zo6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zo6(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:309:0x06cd A[Catch: all -> 0x0692, TryCatch #3 {, blocks: (B:281:0x0687, B:283:0x068b, B:290:0x0697, B:294:0x069e, B:300:0x06aa, B:302:0x06ae, B:304:0x06b4, B:306:0x06be, B:308:0x06c8, B:310:0x06d9, B:309:0x06cd, B:311:0x06db, B:313:0x06ee, B:315:0x06f6), top: B:365:0x0687 }] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        String strE0;
        TelephonyManager telephonyManager;
        float fG;
        TextView textView;
        MaxHeightRecyclerView maxHeightRecyclerView;
        MaxHeightRecyclerView maxHeightRecyclerView2;
        MaxHeightRecyclerView maxHeightRecyclerView3;
        RoundImageView roundImageView;
        TextView textView2;
        String vipOffDiscountText;
        FrameLayout frameLayout;
        View view;
        View view2;
        FrameLayout frameLayout2;
        Object objH;
        String pageName;
        String sceneName;
        Object objH2;
        FrameLayout frameLayout3;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        View view3;
        Fragment fragment = null;
        switch (this.a) {
            case 0:
                ap6 ap6Var = (ap6) this.b;
                try {
                    MraidView mraidView = ap6Var.b;
                    if (mraidView != null) {
                        mraidView.l();
                    }
                    break;
                } catch (Throwable th) {
                    az5.i(th);
                }
                ap6Var.b = null;
                return;
            case 1:
                cp6 cp6Var = (cp6) this.b;
                try {
                    d dVar = cp6Var.b;
                    if (dVar != null) {
                        dVar.d();
                    }
                    break;
                } catch (Throwable th2) {
                    az5.i(th2);
                }
                cp6Var.b = null;
                return;
            case 2:
                MraidWebView mraidWebView = ((h) this.b).d;
                e.h(mraidWebView);
                mraidWebView.destroy();
                return;
            case 3:
                MyFollowedActorActivity myFollowedActorActivity = (MyFollowedActorActivity) this.b;
                int i2 = MyFollowedActorActivity.G;
                ((n8) myFollowedActorActivity.C()).s.r(true);
                return;
            case 4:
                ((NativeComponentStrategy) this.b).lambda$loadInternal$0();
                return;
            case 5:
                NativeRouterModule.finishPage$lambda$0((NativeRouterModule) this.b);
                return;
            case 6:
                ((i93) this.b).S(true);
                return;
            case 7:
                ((qy6) this.b).s();
                return;
            case 8:
                NetworkRegistry.lambda$registerNetworks$0((NetworkRegistryCallback) this.b);
                return;
            case 9:
                ((i07) this.b).a(true, null, new mz6(new TimeoutException("NetworkRequest timeout reached")));
                return;
            case 10:
                t07.d((n07) this.b);
                return;
            case 11:
                z07 z07Var = (z07) this.b;
                k62 k62Var = (k62) z07Var.a.get();
                if (k62Var != null) {
                    int iK = z07Var.c.k();
                    m62 m62Var = k62Var.a;
                    synchronized (m62Var) {
                        int i3 = m62Var.n;
                        if (i3 == 0 || m62Var.e) {
                            if (i3 != iK || m62Var.o == null) {
                                m62Var.n = iK;
                                if (iK != 1 && iK != 0 && iK != 8) {
                                    if (m62Var.o == null) {
                                        Context context = m62Var.a;
                                        int i4 = jya.a;
                                        if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
                                            strE0 = ofa.e0(Locale.getDefault().getCountry());
                                        } else {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (TextUtils.isEmpty(networkCountryIso)) {
                                                strE0 = ofa.e0(Locale.getDefault().getCountry());
                                            } else {
                                                strE0 = ofa.e0(networkCountryIso);
                                            }
                                        }
                                        m62Var.o = strE0;
                                    }
                                    m62Var.l = m62Var.a(iK);
                                    m62Var.d.getClass();
                                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                                    m62Var.b(m62Var.g > 0 ? (int) (jElapsedRealtime - m62Var.f3616h) : 0, m62Var.f3617i, m62Var.l);
                                    m62Var.f3616h = jElapsedRealtime;
                                    m62Var.f3617i = 0L;
                                    m62Var.k = 0L;
                                    m62Var.j = 0L;
                                    jn9 jn9Var = m62Var.f;
                                    jn9Var.a.clear();
                                    jn9Var.c = -1;
                                    jn9Var.d = 0;
                                    jn9Var.e = 0;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 12:
                NewDeleteHistoryView.q((NewDeleteHistoryView) this.b);
                return;
            case 13:
                NewMyListFragment newMyListFragment = (NewMyListFragment) this.b;
                int height = ((((a14) newMyListFragment.k()).d.getHeight() - z69.b) - (newMyListFragment.f2110h ? z69.a(44.0f) : 0)) - z69.a(101.0f);
                int i5 = height < 0 ? 0 : height;
                ViewPager2 viewPager2 = ((a14) newMyListFragment.k()).x;
                viewPager2.getClass();
                u8b.a(viewPager2, -1, Integer.valueOf(i5));
                return;
            case 14:
                ((NewRechargeDialog) this.b).u();
                return;
            case 15:
                xk2 xk2Var = (xk2) this.b;
                View view4 = xk2Var.x;
                ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
                layoutParams.height = xk2Var.q.getHeight();
                view4.setLayoutParams(layoutParams);
                return;
            case 16:
                NovelCatalogDialog novelCatalogDialog = (NovelCatalogDialog) this.b;
                BookInfoEntity bookInfoEntity = novelCatalogDialog.k;
                int iE = (bookInfoEntity == null || (vipOffDiscountText = bookInfoEntity.getVipOffDiscountText()) == null || vipOffDiscountText.length() <= 0) ? 0 : goa.e(56.0f);
                Integer num = novelCatalogDialog.l;
                int value = CatalogOpenType.READ.getValue();
                if (num != null && num.intValue() == value) {
                    bl2 bl2Var = (bl2) novelCatalogDialog.c;
                    int height2 = (bl2Var == null || (textView2 = bl2Var.y) == null) ? 0 : textView2.getHeight();
                    bl2 bl2Var2 = (bl2) novelCatalogDialog.c;
                    fG = goa.g(16.0f) + goa.g(16.0f) + goa.g(16.0f) + height2 + ((bl2Var2 == null || (roundImageView = bl2Var2.r) == null) ? 0 : roundImageView.getHeight());
                } else {
                    bl2 bl2Var3 = (bl2) novelCatalogDialog.c;
                    fG = goa.g(16.0f) + ((bl2Var3 == null || (textView = bl2Var3.y) == null) ? 0 : textView.getHeight()) + goa.g(16.0f);
                }
                FragmentActivity activity = novelCatalogDialog.getActivity();
                if (activity == null || !u8b.n(activity)) {
                    bl2 bl2Var4 = (bl2) novelCatalogDialog.c;
                    if (bl2Var4 != null && (maxHeightRecyclerView = bl2Var4.v) != null) {
                        maxHeightRecyclerView.d(0.8f, ((int) fG) + iE);
                    }
                } else {
                    bl2 bl2Var5 = (bl2) novelCatalogDialog.c;
                    if (bl2Var5 != null && (maxHeightRecyclerView3 = bl2Var5.v) != null) {
                        maxHeightRecyclerView3.d(0.9f, ((int) fG) + iE);
                    }
                }
                bl2 bl2Var6 = (bl2) novelCatalogDialog.c;
                if (bl2Var6 == null || (maxHeightRecyclerView2 = bl2Var6.v) == null) {
                    return;
                }
                maxHeightRecyclerView2.requestLayout();
                return;
            case 17:
                ((e14) ((NovelControlPanelFragment) this.b).k()).x.q.setVisibility(8);
                return;
            case 18:
                ((TJPlacement) this.b).showContent();
                return;
            case 19:
                ((fy0) this.b).cancel();
                return;
            case 20:
                dn7 dn7Var = (dn7) this.b;
                if (dn7Var.t() != null) {
                    List listT = dn7Var.t();
                    listT.getClass();
                    if (!listT.isEmpty() && dn7Var.j.a == PayRetentionPopupHelper$Variant.FALLBACK && dn7Var.isShowing()) {
                        AnimatorSet animatorSet = dn7Var.r;
                        if (animatorSet != null) {
                            animatorSet.removeAllListeners();
                        }
                        AnimatorSet animatorSet2 = dn7Var.r;
                        if (animatorSet2 != null) {
                            animatorSet2.cancel();
                        }
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        animatorSet3.setInterpolator(zl7.b(0.0f, 0.7f, 0.3f, 1.0f));
                        LinearLayout linearLayout3 = dn7Var.u().A;
                        linearLayout3.getClass();
                        Property property = View.TRANSLATION_Y;
                        property.getClass();
                        Animator animatorS = dn7.s(linearLayout3, property, 0.0f, goa.e(-12.0f));
                        LinearLayout linearLayout4 = dn7Var.u().A;
                        linearLayout4.getClass();
                        Property property2 = View.SCALE_X;
                        property2.getClass();
                        Animator animatorS2 = dn7.s(linearLayout4, property2, 1.0f, 1.1f);
                        LinearLayout linearLayout5 = dn7Var.u().A;
                        linearLayout5.getClass();
                        Property property3 = View.SCALE_Y;
                        property3.getClass();
                        Animator animatorS3 = dn7.s(linearLayout5, property3, 1.0f, 1.1f);
                        LinearLayout linearLayout6 = dn7Var.u().z;
                        linearLayout6.getClass();
                        float f = dn7.t;
                        Animator animatorS4 = dn7.s(linearLayout6, property, f, 0.0f);
                        LinearLayout linearLayout7 = dn7Var.u().z;
                        linearLayout7.getClass();
                        Animator animatorS5 = dn7.s(linearLayout7, property2, 0.9f, 1.0f);
                        LinearLayout linearLayout8 = dn7Var.u().z;
                        linearLayout8.getClass();
                        Animator animatorS6 = dn7.s(linearLayout8, property3, 0.9f, 1.0f);
                        LinearLayout linearLayout9 = dn7Var.u().x;
                        linearLayout9.getClass();
                        float f2 = dn7.u;
                        Animator animatorS7 = dn7.s(linearLayout9, property, f2, f);
                        LinearLayout linearLayout10 = dn7Var.u().x;
                        linearLayout10.getClass();
                        Animator animatorS8 = dn7.s(linearLayout10, property2, 0.8f, 0.9f);
                        LinearLayout linearLayout11 = dn7Var.u().x;
                        linearLayout11.getClass();
                        Animator animatorS9 = dn7.s(linearLayout11, property3, 0.8f, 0.9f);
                        LinearLayout linearLayout12 = dn7Var.u().y;
                        linearLayout12.getClass();
                        Animator animatorS10 = dn7.s(linearLayout12, property, dn7.v, f2);
                        LinearLayout linearLayout13 = dn7Var.u().y;
                        linearLayout13.getClass();
                        Animator animatorS11 = dn7.s(linearLayout13, property2, 0.7f, 0.8f);
                        LinearLayout linearLayout14 = dn7Var.u().y;
                        linearLayout14.getClass();
                        Animator animatorS12 = dn7.s(linearLayout14, property3, 0.7f, 0.8f);
                        LinearLayout linearLayout15 = dn7Var.u().A;
                        linearLayout15.getClass();
                        Property property4 = View.ALPHA;
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout15, (Property<LinearLayout, Float>) property4, 1.0f, 0.0f);
                        objectAnimatorOfFloat.setDuration(250L);
                        LinearLayout linearLayout16 = dn7Var.u().x;
                        linearLayout16.getClass();
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(linearLayout16, (Property<LinearLayout, Float>) property4, 0.6f, 1.0f);
                        objectAnimatorOfFloat2.setDuration(250L);
                        LinearLayout linearLayout17 = dn7Var.u().y;
                        linearLayout17.getClass();
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(linearLayout17, (Property<LinearLayout, Float>) property4, 0.0f, 0.6f);
                        objectAnimatorOfFloat3.setDuration(250L);
                        animatorSet3.playTogether(animatorS, animatorS2, animatorS3, animatorS4, animatorS5, animatorS6, animatorS7, animatorS8, animatorS9, animatorS10, animatorS11, animatorS12, objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                        animatorSet3.addListener(new i5(dn7Var, 13));
                        animatorSet3.start();
                        dn7Var.r = animatorSet3;
                        return;
                    }
                    return;
                }
                return;
            case 21:
                PaymentProtectionDialog paymentProtectionDialog = (PaymentProtectionDialog) this.b;
                FragmentActivity activity2 = paymentProtectionDialog.getActivity();
                if (activity2 == null || !u8b.m(activity2)) {
                    il2 il2Var = (il2) paymentProtectionDialog.c;
                    if (il2Var != null && (view2 = il2Var.d) != null) {
                        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                        if (layoutParams2 == null) {
                            layoutParams2 = new ViewGroup.LayoutParams(-1, -1);
                        }
                        layoutParams2.width = -1;
                        layoutParams2.height = -1;
                        view2.setLayoutParams(layoutParams2);
                    }
                    il2 il2Var2 = (il2) paymentProtectionDialog.c;
                    if (il2Var2 != null && (view = il2Var2.d) != null) {
                        view.setBackgroundColor(0);
                    }
                    Dialog dialog = paymentProtectionDialog.getDialog();
                    if (dialog != null && (frameLayout = (FrameLayout) dialog.findViewById(R.id.design_bottom_sheet)) != null) {
                        frameLayout.setBackgroundColor(0);
                        ViewGroup.LayoutParams layoutParams3 = frameLayout.getLayoutParams();
                        layoutParams3.width = -1;
                        layoutParams3.height = -1;
                        frameLayout.setLayoutParams(layoutParams3);
                        BottomSheetBehavior bottomSheetBehaviorD = BottomSheetBehavior.D(frameLayout);
                        paymentProtectionDialog.b = bottomSheetBehaviorD;
                        bottomSheetBehaviorD.M(-1);
                        BottomSheetBehavior bottomSheetBehavior = paymentProtectionDialog.b;
                        if (bottomSheetBehavior != null) {
                            bottomSheetBehavior.N(3);
                        }
                        BottomSheetBehavior bottomSheetBehavior2 = paymentProtectionDialog.b;
                        if (bottomSheetBehavior2 != null) {
                            bottomSheetBehavior2.K = false;
                            bottomSheetBehavior2.L(false);
                            bottomSheetBehavior2.J = true;
                        }
                    }
                } else {
                    il2 il2Var3 = (il2) paymentProtectionDialog.c;
                    if (il2Var3 != null && (view3 = il2Var3.d) != null) {
                        view3.setBackgroundColor(0);
                    }
                    il2 il2Var4 = (il2) paymentProtectionDialog.c;
                    ViewGroup.LayoutParams layoutParams4 = (il2Var4 == null || (linearLayout2 = il2Var4.q) == null) ? null : linearLayout2.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams5 = layoutParams4 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams4 : null;
                    if (layoutParams5 != null) {
                        layoutParams5.gravity = 8388613;
                    }
                    il2 il2Var5 = (il2) paymentProtectionDialog.c;
                    if (il2Var5 != null && (linearLayout = il2Var5.q) != null) {
                        linearLayout.setLayoutParams(layoutParams5);
                    }
                    Dialog dialog2 = paymentProtectionDialog.getDialog();
                    if (dialog2 != null && (frameLayout3 = (FrameLayout) dialog2.findViewById(R.id.design_bottom_sheet)) != null) {
                        frameLayout3.setBackgroundColor(0);
                        ViewGroup.LayoutParams layoutParams6 = frameLayout3.getLayoutParams();
                        layoutParams6.width = -1;
                        layoutParams6.height = -1;
                        frameLayout3.setLayoutParams(layoutParams6);
                        BottomSheetBehavior bottomSheetBehaviorD2 = BottomSheetBehavior.D(frameLayout3);
                        paymentProtectionDialog.b = bottomSheetBehaviorD2;
                        bottomSheetBehaviorD2.M(-1);
                        BottomSheetBehavior bottomSheetBehavior3 = paymentProtectionDialog.b;
                        if (bottomSheetBehavior3 != null) {
                            bottomSheetBehavior3.N(3);
                        }
                        BottomSheetBehavior bottomSheetBehavior4 = paymentProtectionDialog.b;
                        if (bottomSheetBehavior4 != null) {
                            bottomSheetBehavior4.K = false;
                            bottomSheetBehavior4.L(false);
                            bottomSheetBehavior4.J = true;
                        }
                    }
                }
                FragmentActivity activity3 = paymentProtectionDialog.getActivity();
                if (activity3 == null || !u8b.m(activity3)) {
                    paymentProtectionDialog.m(false);
                }
                if (paymentProtectionDialog.isAdded() && !paymentProtectionDialog.isDetached() && paymentProtectionDialog.getContext() != null) {
                    String str = paymentProtectionDialog.f2157h;
                    if (str != null && str.length() != 0) {
                        FragmentActivity activity4 = paymentProtectionDialog.getActivity();
                        String str2 = (activity4 == null || !u8b.m(activity4)) ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "1";
                        try {
                            px8 px8Var = Result.Companion;
                            Uri uri = Uri.parse(str);
                            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                            Set<String> queryParameterNames = uri.getQueryParameterNames();
                            queryParameterNames.getClass();
                            for (String str3 : queryParameterNames) {
                                if (!Intrinsics.b(str3, TJAdUnitConstants.String.ORIENTATION)) {
                                    List<String> queryParameters = uri.getQueryParameters(str3);
                                    queryParameters.getClass();
                                    Iterator<T> it = queryParameters.iterator();
                                    while (it.hasNext()) {
                                        builderClearQuery.appendQueryParameter(str3, (String) it.next());
                                    }
                                }
                            }
                            objH2 = Result.m806constructorimpl(builderClearQuery.appendQueryParameter(TJAdUnitConstants.String.ORIENTATION, str2).build().toString());
                        } catch (Throwable th3) {
                            px8 px8Var2 = Result.Companion;
                            objH2 = y02.h(th3);
                        }
                        if (Result.m809exceptionOrNullimpl(objH2) != null) {
                            objH2 = dv9.k(str, StringsKt.M(str, "?", false) ? "&" : "?", "orientation=", str2);
                        }
                        str = (String) objH2;
                    }
                    String str4 = str;
                    if (str4 == null || str4.length() == 0) {
                        paymentProtectionDialog.dismissAllowingStateLoss();
                    } else {
                        try {
                            px8 px8Var3 = Result.Companion;
                            Regex regex = WebFragment2.M;
                            Object objNewInstance = WebFragment2.class.getDeclaredConstructor(null).newInstance(null);
                            objH = Result.m806constructorimpl(objNewInstance instanceof Fragment ? (Fragment) objNewInstance : null);
                        } catch (Throwable th4) {
                            px8 px8Var4 = Result.Companion;
                            objH = y02.h(th4);
                        }
                        if (Result.m812isFailureimpl(objH)) {
                            objH = null;
                        }
                        Fragment fragment2 = (Fragment) objH;
                        if (fragment2 != 0) {
                            Bundle bundle = new Bundle();
                            ReportBean reportBean = paymentProtectionDialog.f2158i;
                            if (reportBean == null || (pageName = reportBean.getPageName()) == null) {
                                pageName = "discover";
                            }
                            String str5 = pageName;
                            ReportBean reportBean2 = paymentProtectionDialog.f2158i;
                            if (reportBean2 == null || (sceneName = reportBean2.getSceneName()) == null) {
                                sceneName = "main_scene";
                            }
                            bundle.putParcelable(CommonWebViewConfigKt.WEBPAGE_CONFIG, new WebPageParams(null, str4, str5, sceneName, null, false, 0, "PaymentProtectionWebFragment", null, null, null, null, null, null, null, null, null, false, null, false, 1048369, null));
                            fragment2.setArguments(bundle);
                            zmb zmbVar = fragment2 instanceof zmb ? (zmb) fragment2 : null;
                            if (zmbVar != null) {
                                du4 du4Var = new du4(paymentProtectionDialog);
                                WebFragment2 webFragment2 = (WebFragment2) zmbVar;
                                webFragment2.r = new ehb(du4Var, 16);
                                webFragment2.s = new l7a(du4Var, 25);
                                webFragment2.u = new p2b(du4Var);
                                webFragment2.v = new ehb(du4Var, 17);
                                webFragment2.C = new pr9(du4Var, 29);
                                webFragment2.y = new ehb(du4Var, 18);
                            }
                            fragment = fragment2;
                        }
                        if (fragment == null) {
                            paymentProtectionDialog.dismissAllowingStateLoss();
                        } else {
                            w childFragmentManager = paymentProtectionDialog.getChildFragmentManager();
                            childFragmentManager.getClass();
                            a aVar = new a(childFragmentManager);
                            aVar.d(R.id.web_container, fragment, "PaymentProtectionWebFragment");
                            aVar.h();
                        }
                    }
                    break;
                }
                il2 il2Var6 = (il2) paymentProtectionDialog.c;
                if (il2Var6 == null || (frameLayout2 = il2Var6.s) == null) {
                    return;
                }
                frameLayout2.requestLayout();
                return;
            case 22:
                PlantGrassSeriesDetailActivity plantGrassSeriesDetailActivity = (PlantGrassSeriesDetailActivity) this.b;
                int i6 = PlantGrassSeriesDetailActivity.G;
                plantGrassSeriesDetailActivity.L();
                return;
            case 23:
                PlayStatisticsFloatContainer playStatisticsFloatContainer = (PlayStatisticsFloatContainer) this.b;
                int i7 = PlayStatisticsFloatContainer.I;
                playStatisticsFloatContainer.s();
                return;
            case 24:
                PlayerAudioDialog playerAudioDialog = (PlayerAudioDialog) this.b;
                int iH = z69.h();
                FragmentActivity activity5 = playerAudioDialog.getActivity();
                if (activity5 != null) {
                    u8b.n(activity5);
                }
                ((rl2) playerAudioDialog.o()).r.setMaxHeight(Math.max(0, (int) (((double) iH) * 0.7d)));
                ((rl2) playerAudioDialog.o()).r.requestLayout();
                return;
            case 25:
                PlayerControlView playerControlView = (PlayerControlView) this.b;
                float[] fArr = PlayerControlView.z0;
                playerControlView.o();
                return;
            case 26:
                df7 df7Var = ((PlayerExitRecommendLayoutManager) this.b).B;
                if (df7Var != null) {
                    df7Var.d();
                    return;
                }
                return;
            case 27:
                PlayerRecommendVideoCardView playerRecommendVideoCardView = (PlayerRecommendVideoCardView) this.b;
                int i8 = PlayerRecommendVideoCardView.A;
                playerRecommendVideoCardView.l();
                Function0<Unit> onError = playerRecommendVideoCardView.getOnError();
                if (onError != null) {
                    onError.invoke();
                    return;
                }
                return;
            case 28:
                PlayerSubtitleDialog playerSubtitleDialog = (PlayerSubtitleDialog) this.b;
                int iH2 = z69.h();
                FragmentActivity activity6 = playerSubtitleDialog.getActivity();
                if (activity6 != null) {
                    u8b.n(activity6);
                }
                ((rl2) playerSubtitleDialog.o()).r.setMaxHeight(Math.max(0, (int) (((double) iH2) * 0.7d)));
                ((rl2) playerSubtitleDialog.o()).r.requestLayout();
                return;
            default:
                ((PlayerView) this.b).invalidate();
                return;
        }
    }
}
