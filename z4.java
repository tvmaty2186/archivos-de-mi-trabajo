package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.compose.ui.platform.AndroidComposeView;
import com.aliyun.player.AliPlayer;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.cicada.player.utils.webVtt.VttSubtitleView;
import com.crazymaple.apm.runtime.capability.a;
import com.crazymaple.reelshort.common.pay.BookRechargeDialog;
import com.fingerprintjs.android.fingerprint.Fingerprinter$getFingerprint$$inlined$runFingerprinterImplOnAnotherThread$2;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.mbridge.msdk.config.component.asy.AsyCpt;
import com.newleaf.app.android.victor.base.mvvm.BaseToastVMDialogFragment;
import com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment;
import com.newleaf.app.android.victor.dialog.BindEmailDialog;
import com.newleaf.app.android.victor.hall.category.CategoryFilterActivity;
import com.newleaf.app.android.victor.hall.category.b;
import com.newleaf.app.android.victor.hall.discover.dialog.BookDetailDialog;
import com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity;
import com.newleaf.app.android.victor.util.e;
import com.newleaf.app.android.victor.view.MaxHeightNestedScrollView;
import io.adjoe.sdk.internal.AdjoeActivity;
import io.adjoe.utils.widget.notification.AdjoeNotification;
import io.adjoe.utils.widget.notification.AdjoeNotificationView;
import io.bidmachine.AdCridThreadHandler;
import java.lang.reflect.Method;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class z4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z4(AliPlayer aliPlayer, String str) {
        this.a = 6;
        this.b = aliPlayer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.app.Application] */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.app.Application$ActivityLifecycleCallbacks, java.lang.Object, s9] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        ?? r5;
        ?? r4;
        Object objH;
        int i2 = this.a;
        int i3 = 1;
        boolean z = false;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                si2 si2Var = (si2) ((b5) obj2).m.getValue();
                if (si2Var != null) {
                    int height = si2Var.r.getHeight();
                    int iE = goa.e(256.0f);
                    View view = si2Var.v;
                    if (height < iE) {
                        view.getClass();
                        view.setVisibility(8);
                        return;
                    } else {
                        view.getClass();
                        view.setVisibility(0);
                        return;
                    }
                }
                return;
            case 1:
                Activity activity = (Activity) obj2;
                if (activity.isFinishing()) {
                    return;
                }
                Handler handler = t9.g;
                Method method = t9.f;
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 28) {
                    activity.recreate();
                    return;
                }
                ?? application = 27;
                ?? s9Var = 26;
                if (((i4 != 26 && i4 != 27) || method != null) && (t9.e != null || t9.d != null)) {
                    try {
                        Object obj3 = t9.c.get(activity);
                        if (obj3 != null && (obj = t9.b.get(activity)) != null) {
                            application = activity.getApplication();
                            s9Var = new s9(activity);
                            application.registerActivityLifecycleCallbacks(s9Var);
                            handler.post(new s5(s9Var, i3, obj3, z));
                            if (i4 != 26 && i4 != 27) {
                                i3 = 0;
                            }
                            int i5 = 2;
                            try {
                                if (i3 != 0) {
                                    try {
                                        Boolean bool = Boolean.FALSE;
                                        method.invoke(obj, obj3, null, null, 0, bool, null, null, bool, bool);
                                    } catch (Throwable th) {
                                        th = th;
                                        r4 = application;
                                        r5 = s9Var;
                                        handler.post(new s5(r4, i5, r5, z));
                                        throw th;
                                    }
                                } else {
                                    activity.recreate();
                                }
                                handler.post(new s5(application, i5, s9Var, z));
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                r4 = application;
                                r5 = s9Var;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                activity.recreate();
                return;
            case 2:
                pb pbVar = (pb) obj2;
                pbVar.f3869h = false;
                pbVar.b();
                return;
            case 3:
                AdCridThreadHandler.runnable$lambda$0((AdCridThreadHandler) obj2);
                return;
            case 4:
                ((AdjoeActivity) obj2).e();
                return;
            case 5:
                AdjoeNotification.a((AdjoeNotificationView) obj2, true);
                return;
            case 6:
                AliPlayer aliPlayer = (AliPlayer) obj2;
                aliPlayer.setSurface(null);
                aliPlayer.stop();
                aliPlayer.releaseAsync();
                return;
            case 7:
                AndroidComposeView androidComposeView = (AndroidComposeView) obj2;
                Class cls = AndroidComposeView.o0;
                androidComposeView.k0 = false;
                MotionEvent motionEvent = androidComposeView.e0;
                motionEvent.getClass();
                if (motionEvent.getActionMasked() == 10) {
                    androidComposeView.s(motionEvent);
                    return;
                } else {
                    j2b.h("The ACTION_HOVER_EXIT event was not cleared.");
                    return;
                }
            case 8:
                ((Fingerprinter$getFingerprint$$inlined$runFingerprinterImplOnAnotherThread$2) obj2).invoke();
                return;
            case 9:
                ((a) obj2).a.d();
                return;
            case 10:
                com.crazymaple.apm.runtime.internal.a aVar = (com.crazymaple.apm.runtime.internal.a) obj2;
                try {
                    px8 px8Var = Result.Companion;
                    aVar.b();
                    objH = Result.m806constructorimpl(Unit.a);
                    break;
                } catch (Throwable th3) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th3);
                }
                Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                if (thM809exceptionOrNullimpl != null) {
                    Log.e("CmsApm", "Startup completion failed", thM809exceptionOrNullimpl);
                    return;
                }
                return;
            case 11:
                fi4 fi4Var = os.r;
                ((os) obj2).d(null);
                return;
            case 12:
                ws wsVar = (ws) obj2;
                if (wsVar.e) {
                    return;
                }
                wsVar.e = true;
                wsVar.b.invoke();
                return;
            case 13:
                ((AppLovinFullscreenActivity) obj2).c();
                return;
            case 14:
                ((AppLovinNativeAdImpl) obj2).lambda$unregisterViewsForInteraction$0();
                return;
            case 15:
                ((AsyCpt) obj2).f();
                return;
            case 16:
                j10 j10Var = (j10) obj2;
                synchronized (j10Var.a) {
                    try {
                        if (j10Var.m) {
                            return;
                        }
                        long j = j10Var.l - 1;
                        j10Var.l = j;
                        if (j > 0) {
                            return;
                        }
                        if (j >= 0) {
                            j10Var.a();
                            return;
                        }
                        IllegalStateException illegalStateException = new IllegalStateException();
                        synchronized (j10Var.a) {
                            j10Var.n = illegalStateException;
                            break;
                        }
                        return;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            case 17:
                k10 k10Var = (k10) obj2;
                synchronized (k10Var.a) {
                    try {
                        if (k10Var.l) {
                            return;
                        }
                        long j2 = k10Var.k - 1;
                        k10Var.k = j2;
                        if (j2 > 0) {
                            return;
                        }
                        if (j2 >= 0) {
                            k10Var.a();
                            return;
                        }
                        IllegalStateException illegalStateException2 = new IllegalStateException();
                        synchronized (k10Var.a) {
                            k10Var.m = illegalStateException2;
                            break;
                        }
                        return;
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
            case 18:
                h20 h20Var = (h20) obj2;
                ((Context) h20Var.b).unregisterReceiver((f20) h20Var.c);
                return;
            case 19:
                f20 f20Var = (f20) obj2;
                if (f20Var.c.a) {
                    f20Var.a.a.P(3, false);
                    return;
                }
                return;
            case 20:
                VttSubtitleView vttSubtitleView = ((hd0) obj2).f2930h;
                if (vttSubtitleView != null) {
                    vttSubtitleView.requestLayout();
                    return;
                }
                return;
            case 21:
                td0.f((td0) obj2);
                return;
            case 22:
                BasePhoneLoginActivity basePhoneLoginActivity = (BasePhoneLoginActivity) obj2;
                int i6 = BasePhoneLoginActivity.G;
                AppCompatEditText appCompatEditTextY = basePhoneLoginActivity.Y();
                if (appCompatEditTextY != null) {
                    basePhoneLoginActivity.b0(appCompatEditTextY);
                    return;
                }
                return;
            case 23:
                BaseToastVMDialogFragment baseToastVMDialogFragment = (BaseToastVMDialogFragment) obj2;
                try {
                    baseToastVMDialogFragment.H();
                    baseToastVMDialogFragment.dismissAllowingStateLoss();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 24:
                e.c(((zi2) ((BindEmailDialog) obj2).o()).r);
                return;
            case 25:
                BookDetailDialog bookDetailDialog = (BookDetailDialog) obj2;
                MaxHeightNestedScrollView maxHeightNestedScrollView = ((cj2) bookDetailDialog.o()).A;
                ViewGroup.LayoutParams layoutParams = ((cj2) bookDetailDialog.o()).A.getLayoutParams();
                layoutParams.height = ((cj2) bookDetailDialog.o()).E.getMeasuredHeight();
                maxHeightNestedScrollView.setLayoutParams(layoutParams);
                return;
            case 26:
                ((BookRechargeDialog) obj2).u();
                return;
            case 27:
                BottomSheetVMDialogFragment bottomSheetVMDialogFragment = (BottomSheetVMDialogFragment) obj2;
                BottomSheetBehavior bottomSheetBehavior = bottomSheetVMDialogFragment.d;
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.N(bottomSheetVMDialogFragment.n());
                    return;
                }
                return;
            case 28:
                ((CarouselLayoutManager) obj2).F();
                return;
            default:
                int i7 = CategoryFilterActivity.J;
                ((b) ((CategoryFilterActivity) obj2).D()).n(true);
                return;
        }
    }

    public /* synthetic */ z4(AdjoeNotification adjoeNotification, AdjoeNotificationView adjoeNotificationView) {
        this.a = 5;
        this.b = adjoeNotificationView;
    }

    public /* synthetic */ z4(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
