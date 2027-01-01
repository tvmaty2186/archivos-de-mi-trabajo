package defpackage;

import android.app.Application;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.CountDownTimer;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.text.Layout;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.b;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.loader.content.ModernAsyncTask$Status;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.r;
import androidx.work.impl.constraints.c;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdListener;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.google.android.gms.measurement.internal.zzog;
import com.iab.omid.library.appodeal.adsession.AdSessionConfiguration;
import com.iab.omid.library.appodeal.adsession.AdSessionContext;
import com.iab.omid.library.appodeal.adsession.CreativeType;
import com.iab.omid.library.appodeal.adsession.ImpressionType;
import com.iab.omid.library.appodeal.adsession.Owner;
import com.iab.omid.library.appodeal.adsession.Partner;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.GuideHighlightView;
import com.newleaf.app.android.victor.dialog.TargetGuideDialog;
import com.newleaf.app.android.victor.dialog.j;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.opensource.svgaplayer.SVGACache$Type;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.d;
import io.bidmachine.ads.networks.adaptiverendering.measurer.OMHtmlMeasurer;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import razerdp.basepopup.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class s5 implements Runnable {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public s5(int i2, be beVar) {
        this.a = 13;
        this.b = beVar;
        this.c = new AtomicInteger(i2);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f2  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        fh6 fh6Var;
        Layout layout;
        int iMin;
        Rect rect;
        Object[] objArr;
        int i2 = 0;
        evb evbVar = null;
        switch (this.a) {
            case 0:
                q5 q5Var = (q5) this.b;
                b bVar = (b) this.c;
                hh6 hh6Var = bVar.c;
                if (hh6Var != null && (fh6Var = hh6Var.e) != null) {
                    fh6Var.v(hh6Var);
                }
                View view = (View) bVar.f433h;
                if (view != null && view.getWindowToken() != null) {
                    if (q5Var.b()) {
                        bVar.t = q5Var;
                    } else if (q5Var.e != null) {
                        q5Var.d(0, 0, false, false);
                        bVar.t = q5Var;
                    }
                }
                bVar.v = null;
                return;
            case 1:
                ((s9) this.b).a = this.c;
                return;
            case 2:
                ((Application) this.b).unregisterActivityLifecycleCallbacks((s9) this.c);
                return;
            case 3:
                Object obj = this.c;
                Object obj2 = this.b;
                try {
                    Method method = t9.d;
                    if (method != null) {
                        method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        t9.e.invoke(obj2, obj, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e) {
                    if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                        throw e;
                    }
                    return;
                } catch (Throwable th) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
                    return;
                }
            case 4:
                r00 r00Var = (r00) this.c;
                t00 t00Var = (t00) r00Var.f;
                if (t00Var.g == r00Var.b) {
                    List list = (List) r00Var.d;
                    on2 on2Var = (on2) this.b;
                    Runnable runnable = (Runnable) r00Var.e;
                    t00Var.e = list;
                    t00Var.f = Collections.unmodifiableList(list);
                    on2Var.a(t00Var.a);
                    t00Var.a(runnable);
                    return;
                }
                return;
            case 5:
                vb0 vb0Var = (vb0) this.c;
                Runnable runnable2 = (Runnable) this.b;
                try {
                    break;
                } catch (Throwable unused) {
                }
                runnable2.run();
                return;
            case 6:
                razerdp.basepopup.b bVar2 = (razerdp.basepopup.b) this.c;
                bVar2.j = null;
                View view2 = (View) this.b;
                bVar2.f4030h = view2;
                a aVar = bVar2.c;
                aVar.getClass();
                if (view2 != null) {
                    if (view2.getId() == -1) {
                        view2.setId(R.id.base_popup_content_root);
                    }
                    aVar.f4028h = view2.getId();
                }
                bVar2.f4031i = bVar2.f4030h;
                if (bVar2.g == null) {
                    y38 y38Var = new y38(bVar2.d);
                    y38Var.a = aVar;
                    z38 z38Var = new z38(y38Var);
                    z38Var.b = true;
                    z38Var.a = y38Var;
                    z38Var.setFocusable(true);
                    z38Var.setOutsideTouchable(true);
                    z38Var.setBackgroundDrawable(new ColorDrawable());
                    z38Var.setInputMethodMode(1);
                    bVar2.g = z38Var;
                }
                bVar2.g.setContentView(bVar2.f4030h);
                bVar2.g.setOnDismissListener(bVar2);
                return;
            case 7:
                try {
                    ((mx0) this.c).b.put((jz0) this.b);
                    return;
                } catch (InterruptedException unused2) {
                    Thread.currentThread().interrupt();
                    return;
                }
            case 8:
                ((pz2) this.b).o.e((pz2) this.b, (Map) this.c);
                return;
            case 9:
                ((pz2) this.b).o.d((pz2) this.b, (vr0) this.c);
                return;
            case 10:
                iy4 iy4Var = (iy4) this.b;
                Typeface typeface = (Typeface) this.c;
                lu0 lu0Var = (lu0) iy4Var.a;
                if (lu0Var != null) {
                    lu0Var.g0(typeface);
                    return;
                }
                return;
            case 11:
                t01 t01Var = (t01) this.b;
                ((ed0) t01Var.b).a = null;
                ((ng1) t01Var.e).invoke((Exception) this.c);
                return;
            case 12:
                t01 t01Var2 = (t01) this.b;
                ((ed0) t01Var2.b).a = null;
                ((ng1) t01Var2.e).invoke((Throwable) this.c);
                return;
            case 13:
                if (((AtomicInteger) this.c).decrementAndGet() > 0) {
                    return;
                }
                ((be) this.b).run();
                return;
            case 14:
                vy5 vy5VarC = vy5.c();
                int i3 = xc2.e;
                evb evbVar2 = (evb) this.b;
                vy5VarC.getClass();
                ((xc2) this.c).a.a(evbVar2);
                return;
            case 15:
                ((AdListener) this.b).onError((Ad) this.c, new AdError(-1, "Can't load Audience Network Dex. Please, check that audience_network folder is inside of assets folder."));
                return;
            case 16:
                AppCompatTextView appCompatTextView = (AppCompatTextView) this.c;
                CharSequence text = appCompatTextView.getText();
                if (text == null || text.length() == 0 || (layout = appCompatTextView.getLayout()) == null || (iMin = Math.min(layout.getLineCount(), appCompatTextView.getMaxLines())) <= 0) {
                    return;
                }
                int compoundPaddingBottom = appCompatTextView.getCompoundPaddingBottom() + appCompatTextView.getCompoundPaddingTop() + layout.getLineBottom(iMin - 1);
                if (compoundPaddingBottom <= 0 || appCompatTextView.getLayoutParams().height == compoundPaddingBottom) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
                layoutParams.height = compoundPaddingBottom;
                appCompatTextView.setLayoutParams(layoutParams);
                return;
            case 17:
                byb bybVar = (byb) this.c;
                try {
                    l55.B((zu5) this.b);
                    bfc bfcVar = (bfc) bybVar.b;
                    bfcVar.I();
                    bybVar.e();
                    bfcVar.j = false;
                    bfcVar.k = 1;
                    bfcVar.zzj().n.b("Successfully registered trigger URI", ((zzog) bybVar.a).zza);
                    bfcVar.i0();
                    return;
                } catch (ExecutionException e2) {
                    bybVar.c(e2.getCause());
                    return;
                } catch (Throwable th2) {
                    bybVar.c(th2);
                    return;
                }
            case 18:
                k94 k94Var = (k94) this.c;
                if (k94Var.d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    ((Runnable) this.b).run();
                    return;
                } catch (Throwable th3) {
                    k94Var.c.getClass();
                    if (Log.isLoggable("GlideExecutor", 6)) {
                        Log.e("GlideExecutor", "Request threw uncaught throwable", th3);
                        return;
                    }
                    return;
                }
            case 19:
                re5 re5Var = (re5) this.b;
                c0 c0Var = re5Var.e;
                we5 we5Var = (we5) this.c;
                RecyclerView recyclerView = we5Var.q;
                if (recyclerView == null || !recyclerView.isAttachedToWindow() || re5Var.k || c0Var.getAbsoluteAdapterPosition() == -1) {
                    return;
                }
                r itemAnimator = we5Var.q.getItemAnimator();
                if (itemAnimator == null || !itemAnimator.f()) {
                    ArrayList arrayList = we5Var.p;
                    int size = arrayList.size();
                    while (true) {
                        if (i2 >= size) {
                            we5Var.m.getClass();
                            c0Var.getClass();
                            return;
                        } else if (((re5) arrayList.get(i2)).l) {
                            i2++;
                        }
                    }
                }
                we5Var.q.post(this);
                return;
            case 20:
                v00 v00Var = (v00) this.c;
                Object obj3 = this.b;
                boolean z = v00Var.c.get();
                x8c x8cVar = v00Var.e;
                if (z) {
                    if (x8cVar.f4551i == v00Var) {
                        SystemClock.uptimeMillis();
                        x8cVar.f4551i = null;
                        x8cVar.b();
                    }
                } else if (x8cVar.f4550h != v00Var) {
                    if (x8cVar.f4551i == v00Var) {
                        SystemClock.uptimeMillis();
                        x8cVar.f4551i = null;
                        x8cVar.b();
                    }
                } else if (!x8cVar.d) {
                    SystemClock.uptimeMillis();
                    x8cVar.f4550h = null;
                    sw5 sw5Var = x8cVar.a;
                    if (sw5Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            sw5Var.setValue(obj3);
                        } else {
                            sw5Var.postValue(obj3);
                        }
                    }
                }
                v00Var.b = ModernAsyncTask$Status.FINISHED;
                return;
            case 21:
                OMHtmlMeasurer oMHtmlMeasurer = (OMHtmlMeasurer) this.b;
                try {
                    Partner partner = t6c.c;
                    if (partner != null && !oMHtmlMeasurer.isSessionPrepared()) {
                        CreativeType creativeType = CreativeType.HTML_DISPLAY;
                        ImpressionType impressionType = ImpressionType.BEGIN_TO_RENDER;
                        Owner owner = Owner.NATIVE;
                        AdSessionConfiguration adSessionConfigurationCreateAdSessionConfiguration = AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, owner, false);
                        adSessionConfigurationCreateAdSessionConfiguration.getClass();
                        AdSessionContext adSessionContextCreateHtmlAdSessionContext = AdSessionContext.createHtmlAdSessionContext(partner, (WebView) this.c, "", "");
                        adSessionContextCreateHtmlAdSessionContext.getClass();
                        oMHtmlMeasurer.prepareAdSession(adSessionConfigurationCreateAdSessionConfiguration, adSessionContextCreateHtmlAdSessionContext);
                        return;
                    }
                    return;
                } catch (Throwable th4) {
                    az5.i(th4);
                    return;
                }
            case 22:
                ((PlayerContainerView2) this.c).getMBinding().z.requestLayout();
                return;
            case 23:
                ((dv3) this.b).accept(this.c);
                return;
            case 24:
                ((zz0) this.c).H((ae3) this.b, Unit.a);
                return;
            case 25:
                d dVar = (d) this.c;
                SVGAImageView sVGAImageView = (SVGAImageView) this.b;
                dVar.a = sVGAImageView.g;
                sVGAImageView.setVideoItem(dVar);
                t29 sVGADrawable = sVGAImageView.getSVGADrawable();
                if (sVGADrawable != null) {
                    ImageView.ScaleType scaleType = sVGAImageView.getScaleType();
                    scaleType.getClass();
                    sVGADrawable.c = scaleType;
                }
                if (sVGAImageView.f2430h) {
                    sVGAImageView.d();
                    return;
                }
                return;
            case 26:
                SVGACache$Type sVGACache$Type = q29.a;
                File fileC = q29.c(((com.opensource.svgaplayer.a) this.c).c);
                try {
                    File file = fileC.exists() ? null : fileC;
                    if (file != null) {
                        file.createNewFile();
                    }
                    new FileOutputStream(fileC).write((byte[]) this.b);
                    Unit unit = Unit.a;
                    return;
                } catch (Exception unused3) {
                    fileC.delete();
                    return;
                }
            case 27:
                e3a e3aVar = (e3a) this.c;
                f3a f3aVar = (f3a) this.b;
                EventEmitterWrapper eventEmitterWrapper = f3aVar.g;
                if (eventEmitterWrapper == null) {
                    if (f3aVar.f2734h == null) {
                        f3aVar.f2734h = new LinkedList();
                    }
                    f3aVar.f2734h.add(e3aVar);
                    return;
                }
                WritableMap writableMap = e3aVar.d;
                boolean z2 = e3aVar.b;
                String str = e3aVar.a;
                if (z2) {
                    eventEmitterWrapper.dispatchUnique(str, writableMap);
                    return;
                } else {
                    eventEmitterWrapper.dispatch(str, writableMap, e3aVar.c);
                    return;
                }
            case 28:
                w78 w78Var = ((j5a) this.c).b.f;
                String str2 = (String) this.b;
                synchronized (w78Var.k) {
                    try {
                        androidx.work.impl.d dVarC = w78Var.c(str2);
                        if (dVarC != null) {
                            evbVar = dVarC.a;
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                if (evbVar == null || !evbVar.i()) {
                    return;
                }
                synchronized (((j5a) this.c).d) {
                    ((j5a) this.c).g.put(jr0.k(evbVar), evbVar);
                    j5a j5aVar = (j5a) this.c;
                    ((j5a) this.c).f3368h.put(jr0.k(evbVar), c.a(j5aVar.f3369i, evbVar, ((vub) j5aVar.c).b, j5aVar));
                    break;
                }
                return;
            default:
                TargetGuideDialog targetGuideDialog = (TargetGuideDialog) this.c;
                Rect rect2 = targetGuideDialog.g;
                if (rect2 == null) {
                    rect = null;
                } else {
                    if (rect2.isEmpty()) {
                        rect2 = null;
                    }
                    if (rect2 != null) {
                        rect = new Rect(rect2);
                    } else {
                        rect = null;
                    }
                }
                if (rect != null) {
                    int[] iArr = new int[2];
                    ((um2) targetGuideDialog.o()).d.getLocationOnScreen(iArr);
                    int i4 = rect.left;
                    int i5 = iArr[0];
                    int i6 = rect.top;
                    int i7 = iArr[1];
                    RectF rectF = new RectF(i4 - i5, i6 - i7, rect.right - i5, rect.bottom - i7);
                    if (!rectF.isEmpty()) {
                        GuideHighlightView guideHighlightView = ((um2) targetGuideDialog.o()).t;
                        float f = targetGuideDialog.n;
                        guideHighlightView.getClass();
                        guideHighlightView.a.set(rectF);
                        if (f < 0.0f) {
                            f = 0.0f;
                        }
                        guideHighlightView.b = f;
                        guideHighlightView.invalidate();
                        int measuredWidth = ((um2) targetGuideDialog.o()).s.getMeasuredWidth();
                        int measuredHeight = ((um2) targetGuideDialog.o()).s.getMeasuredHeight();
                        int measuredWidth2 = ((um2) targetGuideDialog.o()).q.getMeasuredWidth();
                        int measuredHeight2 = ((um2) targetGuideDialog.o()).q.getMeasuredHeight();
                        int iE = goa.e(12.0f);
                        int i8 = targetGuideDialog.l;
                        if (i8 < 0) {
                            i8 = 0;
                        }
                        int width = (((um2) targetGuideDialog.o()).d.getWidth() - measuredWidth) - iE;
                        if (width < iE) {
                            width = iE;
                        }
                        int iD = jg8.d((int) ((rectF.centerX() - (measuredWidth / 2.0f)) + 0.0f), iE, width);
                        int i9 = j.$EnumSwitchMapping$0[targetGuideDialog.j.ordinal()];
                        if (i9 == 1) {
                            objArr = true;
                        } else {
                            if (i9 != 2) {
                                if (i9 != 3) {
                                    l2c.g();
                                    return;
                                } else if (rectF.top >= measuredHeight + measuredHeight2 + i8) {
                                    objArr = true;
                                }
                            }
                            objArr = false;
                        }
                        int i10 = (int) ((objArr != false ? ((rectF.top - i8) - measuredHeight2) - measuredHeight : rectF.bottom + i8) + 0.0f);
                        int height = ((um2) targetGuideDialog.o()).d.getHeight() - (measuredHeight + measuredHeight2);
                        if (height < 0) {
                            height = 0;
                        }
                        int iD2 = jg8.d(i10, 0, height);
                        ((um2) targetGuideDialog.o()).s.setMinimumWidth(measuredWidth);
                        ConstraintLayout constraintLayout = ((um2) targetGuideDialog.o()).r;
                        constraintLayout.getClass();
                        ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
                        FrameLayout.LayoutParams layoutParams3 = layoutParams2 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams2 : null;
                        if (layoutParams3 != null) {
                            layoutParams3.width = measuredWidth;
                            layoutParams3.height = -2;
                            layoutParams3.gravity = 51;
                            layoutParams3.leftMargin = iD;
                            layoutParams3.topMargin = iD2;
                            constraintLayout.setLayoutParams(layoutParams3);
                        }
                        int iD3 = jg8.d((int) ((rectF.centerX() - iD) - (measuredWidth2 / 2.0f)), goa.e(12.0f), (measuredWidth - measuredWidth2) - goa.e(12.0f));
                        ViewGroup.LayoutParams layoutParams4 = ((um2) targetGuideDialog.o()).s.getLayoutParams();
                        ConstraintLayout.LayoutParams layoutParams5 = layoutParams4 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams4 : null;
                        if (layoutParams5 != null) {
                            layoutParams5.f198i = objArr != false ? 0 : -1;
                            layoutParams5.j = objArr != false ? -1 : R.id.guide_arrow;
                            ((um2) targetGuideDialog.o()).s.setLayoutParams(layoutParams5);
                        }
                        ViewGroup.LayoutParams layoutParams6 = ((um2) targetGuideDialog.o()).q.getLayoutParams();
                        ConstraintLayout.LayoutParams layoutParams7 = layoutParams6 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams6 : null;
                        if (layoutParams7 != null) {
                            layoutParams7.f198i = objArr != false ? -1 : 0;
                            layoutParams7.j = objArr == true ? R.id.guide_content : -1;
                            ((um2) targetGuideDialog.o()).q.setLayoutParams(layoutParams7);
                        }
                        ((um2) targetGuideDialog.o()).q.setRotation(objArr != false ? 180.0f : 0.0f);
                        ImageView imageView = ((um2) targetGuideDialog.o()).q;
                        imageView.getClass();
                        ViewGroup.LayoutParams layoutParams8 = imageView.getLayoutParams();
                        ConstraintLayout.LayoutParams layoutParams9 = layoutParams8 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams8 : null;
                        if (layoutParams9 != null) {
                            layoutParams9.e = 0;
                            ((ViewGroup.MarginLayoutParams) layoutParams9).leftMargin = iD3;
                            imageView.setLayoutParams(layoutParams9);
                        }
                        Function0 function0 = targetGuideDialog.o;
                        if (function0 != null && !((Boolean) function0.invoke()).booleanValue()) {
                            targetGuideDialog.dismissAllowingStateLoss();
                            return;
                        }
                        CountDownTimer countDownTimer = targetGuideDialog.p;
                        if (countDownTimer != null) {
                            countDownTimer.cancel();
                        }
                        int i11 = targetGuideDialog.f1962i;
                        int i12 = i11 >= 1 ? i11 : 1;
                        targetGuideDialog.F(i12);
                        targetGuideDialog.p = new mc1(targetGuideDialog, ((long) i12) * 1000).start();
                        return;
                    }
                }
                targetGuideDialog.dismissAllowingStateLoss();
                return;
        }
    }

    public String toString() {
        switch (this.a) {
            case 17:
                i93 i93VarI0 = tv.i0(this);
                byb bybVar = (byb) this.c;
                i93 i93Var = new i93(19);
                ((i93) i93VarI0.d).d = i93Var;
                i93VarI0.d = i93Var;
                i93Var.c = bybVar;
                return i93VarI0.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ s5(Object obj, int i2, Object obj2, boolean z) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ s5(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.c = obj;
        this.b = obj2;
    }

    public s5(we5 we5Var, re5 re5Var, int i2) {
        this.a = 19;
        this.c = we5Var;
        this.b = re5Var;
    }
}
