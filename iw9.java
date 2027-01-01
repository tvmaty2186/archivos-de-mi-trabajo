package defpackage;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.Layout;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.aliyun.sls.android.producer.utils.TimeUtils;
import com.facebook.AccessToken;
import com.facebook.e;
import com.facebook.j0;
import com.facebook.react.modules.statusbar.StatusBarModule;
import com.mbridge.msdk.config.component.style.StyleCpt;
import com.mbridge.msdk.config.component.wei.WeiCpt;
import com.mbridge.msdk.config.component.wei.model.a;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.player.dialog.VipUpgradeDialog;
import com.newleaf.app.android.victor.profile.store.ResumeSubscriptionModule;
import com.newleaf.app.android.victor.profile.ugcPlayList.edit.UgcPlaylistEditFragment;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectedPanelView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.newleaf.app.android.victor.view.VerifyCodeView;
import com.tapjoy.TJCorePlacement;
import com.tapjoy.TJCurrency;
import com.tapjoy.TJGetCurrencyBalanceListener;
import com.tapjoy.TJOfferwallDiscoverView;
import com.tapjoy.TJPlacement;
import com.tapjoy.TapjoyPluginAPI;
import com.tiktok.appevents.TTAppEventLogger;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.services.ads.UnityAdsImplementation;
import io.bidmachine.AdsFormat;
import io.bidmachine.TrackEventType;
import io.bidmachine.ads.networks.gam_dynamic.d;
import io.bidmachine.ads.networks.gam_dynamic.f;
import io.bidmachine.protobuf.Waterfall;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class iw9 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ iw9(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        int i2 = -1;
        int i3 = 3;
        int i4 = 0;
        int i5 = 1;
        String string = null;
        switch (this.a) {
            case 0:
                StatusBarModule.setStyle$lambda$2((Activity) this.b, (String) this.c);
                return;
            case 1:
                ((StyleCpt) this.b).e((View) this.c);
                return;
            case 2:
                ((TJCorePlacement) this.b).b((TJPlacement) this.c);
                return;
            case 3:
                ((TJCorePlacement) this.b).a((Intent) this.c);
                return;
            case 4:
                ((TJCurrency) this.b).a((TJGetCurrencyBalanceListener) this.c);
                return;
            case 5:
                ((TJOfferwallDiscoverView) this.b).a((String) this.c);
                return;
            case 6:
                ((TTAppEventLogger) this.b).lambda$flushWithReason$6((TTAppEventLogger.FlushReason) this.c);
                return;
            case 7:
                TapjoyPluginAPI.a((Activity) this.b, (DisplayMetrics) this.c);
                return;
            case 8:
                Callable callable = (Callable) this.b;
                ph6 ph6Var = (ph6) this.c;
                z7a z7aVar = new z7a(ph6Var, i4);
                try {
                    b8a b8aVar = (b8a) callable.call();
                    synchronized (b8aVar.a) {
                        try {
                            synchronized (b8aVar.a) {
                                z = b8aVar.b;
                            }
                            if (z) {
                                z7aVar.a(b8aVar);
                            } else {
                                b8aVar.f.add(z7aVar);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (CancellationException unused) {
                    ph6Var.k();
                    return;
                } catch (Exception e) {
                    ph6Var.l(e);
                    return;
                }
            case 9:
                TextView textView = (TextView) this.b;
                String[] strArr = (String[]) this.c;
                CharSequence text = textView.getText();
                if (text == null || text.length() == 0) {
                    textView.getPaint().setShader(null);
                    textView.invalidate();
                    return;
                }
                Layout layout = textView.getLayout();
                if (layout == null) {
                    textView.getPaint().setShader(null);
                    textView.invalidate();
                    return;
                }
                int lineCount = layout.getLineCount();
                float fMax = Float.MIN_VALUE;
                float fMin = Float.MAX_VALUE;
                for (int i6 = 0; i6 < lineCount; i6++) {
                    fMin = Math.min(fMin, layout.getLineLeft(i6));
                    fMax = Math.max(fMax, layout.getLineRight(i6));
                }
                float f = 1.0f + fMin;
                float f2 = fMax < f ? f : fMax;
                ArrayList arrayList = new ArrayList(strArr.length);
                int length = strArr.length;
                while (i4 < length) {
                    arrayList.add(Integer.valueOf(Color.parseColor(strArr[i4])));
                    i4++;
                }
                textView.getPaint().setShader(new LinearGradient(fMin, 0.0f, f2, 0.0f, CollectionsKt.p0(arrayList), (float[]) null, Shader.TileMode.CLAMP));
                textView.invalidate();
                return;
            case 10:
                ((py5) ((pq) this.b).b).L((mu9) this.c, 3);
                return;
            case 11:
                TimeUtils.lambda$startUpdateServerTime$0((String) this.c, (String[]) this.b);
                return;
            case 12:
                Runnable runnable = (Runnable) this.b;
                zb9 zb9Var = (zb9) this.c;
                try {
                    runnable.run();
                    return;
                } finally {
                    zb9Var.a();
                }
            case 13:
                UgcPlaylistEditFragment ugcPlaylistEditFragment = (UgcPlaylistEditFragment) this.b;
                EditText editText = ((bf5) this.c).v;
                if (ugcPlaylistEditFragment.isAdded()) {
                    editText.requestFocus();
                    Context context = ugcPlaylistEditFragment.getContext();
                    Object systemService = context != null ? context.getSystemService("input_method") : null;
                    InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                    if (inputMethodManager != null) {
                        inputMethodManager.showSoftInput(editText, 1);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                UgcSelectedPanelView ugcSelectedPanelView = (UgcSelectedPanelView) this.b;
                if (ugcSelectedPanelView.z != ((Animator) this.c)) {
                    return;
                }
                ugcSelectedPanelView.z = null;
                if (ugcSelectedPanelView.x && ugcSelectedPanelView.isAttachedToWindow()) {
                    ugcSelectedPanelView.y = false;
                    Function1<Integer, Unit> onPanelHeightChanged = ugcSelectedPanelView.getOnPanelHeightChanged();
                    if (onPanelHeightChanged != null) {
                        onPanelHeightChanged.invoke(Integer.valueOf(ugcSelectedPanelView.getHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 15:
                try {
                    ((ud3) this.b).d((t78) this.c);
                    Unit unit = Unit.a;
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 16:
                UnityAdsImplementation.lambda$load$1((IUnityAdsLoadListener) this.b, (String) this.c);
                return;
            case 17:
                QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) this.b;
                vta vtaVar = (vta) this.c;
                if (holder.itemView.isAttachedToWindow()) {
                    int measuredHeight = ((jc5) holder.getDataBinding()).r.getMeasuredHeight();
                    MultiTypeAdapter adapter = vtaVar.getAdapter();
                    aua auaVar = adapter instanceof aua ? (aua) adapter : null;
                    if (auaVar != null && measuredHeight > auaVar.j) {
                        auaVar.j = measuredHeight;
                        Iterator<Object> it = auaVar.getItems().iterator();
                        while (it.hasNext()) {
                            if (it.next() instanceof ResumeSubscriptionModule) {
                                i2 = i4;
                                break;
                            }
                            i4++;
                        }
                        if (i2 >= 0) {
                            auaVar.notifyItemChanged(i2, Integer.valueOf(measuredHeight));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                AppCompatEditText appCompatEditText = (AppCompatEditText) this.b;
                Context context2 = (Context) this.c;
                int i7 = VerifyCodeView.g;
                appCompatEditText.requestFocus();
                Object systemService2 = context2.getSystemService("input_method");
                InputMethodManager inputMethodManager2 = systemService2 instanceof InputMethodManager ? (InputMethodManager) systemService2 : null;
                if (inputMethodManager2 != null) {
                    inputMethodManager2.showSoftInput(appCompatEditText, 1);
                    return;
                }
                return;
            case 19:
                k30 k30Var = (k30) this.b;
                p5b p5bVar = (p5b) this.c;
                mf3 mf3Var = k30Var.b;
                int i8 = iya.a;
                sf3 sf3Var = mf3Var.a;
                sf3Var.h0 = p5bVar;
                sf3Var.l.d(25, new m52(p5bVar));
                return;
            case 20:
                j30 j30Var = (j30) this.b;
                q5b q5bVar = (q5b) this.c;
                lf3 lf3Var = j30Var.b;
                int i9 = jya.a;
                rf3 rf3Var = lf3Var.a;
                rf3Var.f0 = q5bVar;
                rf3Var.m.e(25, new k52(q5bVar));
                return;
            case 21:
                k30 k30Var2 = (k30) this.b;
                i42 i42Var = (i42) this.c;
                synchronized (i42Var) {
                }
                mf3 mf3Var2 = k30Var2.b;
                int i10 = iya.a;
                r52 r52Var = mf3Var2.a.r;
                bk bkVarE = r52Var.E((ye6) r52Var.d.e);
                r52Var.I(bkVarE, 1020, new zc(27, bkVarE, i42Var));
                return;
            case 22:
                j30 j30Var2 = (j30) this.b;
                i42 i42Var2 = (i42) this.c;
                synchronized (i42Var2) {
                }
                lf3 lf3Var2 = j30Var2.b;
                int i11 = jya.a;
                q52 q52Var = lf3Var2.a.s;
                ak akVarE = q52Var.E((xe6) q52Var.d.e);
                q52Var.I(akVarE, 1020, new l52(akVarE, i42Var2));
                return;
            case 23:
                o9b o9bVar = (o9b) this.b;
                at1 at1Var = (at1) this.c;
                if (st1.a.contains(o9b.class)) {
                    return;
                }
                try {
                    try {
                        Timer timer = o9bVar.c;
                        if (timer != null) {
                            timer.cancel();
                        }
                        o9bVar.d = null;
                        Timer timer2 = new Timer();
                        timer2.scheduleAtFixedRate(at1Var, 0L, 1000L);
                        o9bVar.c = timer2;
                        return;
                    } catch (Exception e2) {
                        Log.e(o9b.e, "Error scheduling indexing job", e2);
                        return;
                    }
                } catch (Throwable th2) {
                    st1.a(o9b.class, th2);
                    return;
                }
            case 24:
                String str = (String) this.c;
                o9b o9bVar2 = (o9b) this.b;
                if (st1.a.contains(o9b.class)) {
                    return;
                }
                try {
                    str.getClass();
                    byte[] bytes = str.getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
                        messageDigest.getClass();
                        messageDigest.update(bytes);
                        byte[] bArrDigest = messageDigest.digest();
                        StringBuilder sb = new StringBuilder();
                        bArrDigest.getClass();
                        int length2 = bArrDigest.length;
                        while (i4 < length2) {
                            byte b = bArrDigest[i4];
                            sb.append(Integer.toHexString((b >> 4) & 15));
                            sb.append(Integer.toHexString(b & 15));
                            i4++;
                        }
                        string = sb.toString();
                    } catch (NoSuchAlgorithmException unused3) {
                    }
                    AccessToken.Companion.getClass();
                    AccessToken accessTokenD = e.d();
                    if (string == null || !string.equals(o9bVar2.d)) {
                        String str2 = o9b.e;
                        o9bVar2.b(d12.f(str, accessTokenD, j0.b()), string);
                        return;
                    }
                    return;
                } catch (Throwable th3) {
                    st1.a(o9b.class, th3);
                    return;
                }
            case 25:
                teb tebVar = (teb) this.b;
                View[] viewArr = (View[]) this.c;
                if (tebVar.p != -1) {
                    for (View view : viewArr) {
                        view.setTag(tebVar.p, Long.valueOf(System.nanoTime()));
                    }
                }
                if (tebVar.q != -1) {
                    int length3 = viewArr.length;
                    while (i4 < length3) {
                        viewArr[i4].setTag(tebVar.q, null);
                        i4++;
                    }
                    return;
                }
                return;
            case 26:
                VipUpgradeDialog vipUpgradeDialog = (VipUpgradeDialog) this.b;
                MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) this.c;
                maxHeightRecyclerView.getClass();
                vipUpgradeDialog.A(maxHeightRecyclerView);
                return;
            case 27:
                VipUpgradeDialog vipUpgradeDialog2 = (VipUpgradeDialog) this.b;
                MaxHeightRecyclerView maxHeightRecyclerView2 = ((ti2) this.c).s;
                maxHeightRecyclerView2.getClass();
                vipUpgradeDialog2.A(maxHeightRecyclerView2);
                return;
            case 28:
                ylb ylbVar = (ylb) this.b;
                Waterfall.Configuration.AdUnit adUnit = (Waterfall.Configuration.AdUnit) this.c;
                String str3 = ylbVar.j;
                b7a b7aVar = ylbVar.a;
                m54 m54Var = ylbVar.f;
                AdsFormat adsFormat = ylbVar.d;
                io.bidmachine.ads.networks.gam_dynamic.e eVarA = m54Var.a(adsFormat);
                if (eVarA != null && adUnit.getPrice() <= eVarA.d.getPrice() && m54Var.b(adsFormat) >= ylbVar.m) {
                    az5.b(b7aVar, new xlb(ylbVar, 2));
                    ylbVar.a(adUnit, Waterfall.Result.AdUnit.Status.STATUS_SKIPPED, null, null);
                    Iterator it2 = ylbVar.k.iterator();
                    while (it2.hasNext()) {
                        ylbVar.a((Waterfall.Configuration.AdUnit) it2.next(), Waterfall.Result.AdUnit.Status.STATUS_SKIPPED, null, null);
                    }
                    ylbVar.d();
                    return;
                }
                try {
                    io.bidmachine.ads.networks.gam_dynamic.e eVarA2 = ylbVar.e.a(ylbVar.c, ylbVar.f4645i, ylbVar.d, adUnit, new gb6(ylbVar));
                    if (eVarA2 == null) {
                        az5.b(b7aVar, new xlb(ylbVar, i3));
                        ylbVar.a(adUnit, Waterfall.Result.AdUnit.Status.STATUS_SKIPPED, null, eb0.c("Can't create InternalAd"));
                        ylbVar.c(null);
                        return;
                    }
                    ConcurrentHashMap concurrentHashMap = eVarA2.g;
                    if (!TextUtils.isEmpty(str3)) {
                        concurrentHashMap.put("gam_waterfall_id", str3);
                        concurrentHashMap.put("gam_ad_unit_id", adUnit.getAdUnitId());
                    }
                    Context context3 = ylbVar.b;
                    f fVar = new f(ylbVar);
                    az5.b(eVarA2.a, new l54(eVarA2, i5));
                    rya.l(new d(eVarA2, context3.getApplicationContext(), fVar, i4));
                    ylbVar.e(TrackEventType.AdUnitLoadStart, eVarA2.d, eVarA2, null);
                    return;
                } catch (Throwable th4) {
                    az5.i(th4);
                    ylbVar.a(adUnit, Waterfall.Result.AdUnit.Status.STATUS_SKIPPED, null, eb0.e("Exception loading InternalAd object", th4));
                    ylbVar.c(null);
                    return;
                }
            default:
                ((WeiCpt) this.b).a((a) this.c);
                return;
        }
    }

    public /* synthetic */ iw9(String str, Object obj, int i2) {
        this.a = i2;
        this.c = str;
        this.b = obj;
    }
}
