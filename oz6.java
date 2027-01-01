package defpackage;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.b;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.network.FileExtension;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$Reader$EndOfFileException;
import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import com.explorestack.protobuf.Struct;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.material.appbar.AppBarLayout;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragmentV2;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSecondChannelFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSeriesCombineFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.g;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouChannelFragment;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.f;
import com.newleaf.app.android.victor.paylib.iap.BillingMode;
import com.newleaf.app.android.victor.paylib.iap.a;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import io.bidmachine.AdObjectImpl;
import io.bidmachine.AdsType;
import io.bidmachine.ApiRequest;
import io.bidmachine.core.NetworkRequest$Method;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.datasource.DataSourceException;
import io.bidmachine.media3.datasource.HttpDataSource$CleartextNotPermittedException;
import io.bidmachine.media3.exoplayer.dash.DashManifestStaleException;
import io.bidmachine.media3.exoplayer.upstream.Loader$UnexpectedLoaderException;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.protobuf.analytics.events.SDKEvent;
import io.bidmachine.protobuf.sdk.Error;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class oz6 implements lca, bi6, wfb, wu5, ud7, bq4, vl4, oh6, m61, SuccessContinuation, kw5, r82, oq4, uj3, nq4, BillingClientStateListener {
    public static final String[] c = {"_data"};
    public final /* synthetic */ int a;
    public Object b;

    public oz6(d20 d20Var) {
        this.a = 6;
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(d20Var.a).setFlags(0).setUsage(1);
        int i2 = jya.a;
        if (i2 >= 29) {
            nk.o(usage);
        }
        if (i2 >= 32) {
            a20.a(usage);
        }
        this.b = usage.build();
    }

    public static boolean K(AdExtension.EventConfiguration eventConfiguration, int i2, boolean z, long j, long j2, AdsType adsType, String str, Double d, Struct struct, eb0 eb0Var) {
        String url;
        int i3 = 0;
        if (eventConfiguration != null) {
            try {
                if (eventConfiguration.getActionsList().contains(Integer.valueOf(i2)) && (url = eventConfiguration.getUrl()) != null && url.length() != 0) {
                    if (eb0Var == null) {
                        az5.a(new g52(i2, 2));
                    } else {
                        az5.a(new hd3(i2, eb0Var, i3));
                    }
                    SDKEvent.Builder finishTime = SDKEvent.newBuilder().setAction(i2).setBillable(z).setContext(eventConfiguration.getContext()).setStartTime(lb0.M(j)).setFinishTime(lb0.M(j2));
                    if (adsType != null) {
                        finishTime.setAdType(jr0.Y(adsType.name()));
                    }
                    if (str != null && str.length() != 0) {
                        finishTime.setNetwork(jr0.Y(str));
                    }
                    if (d != null) {
                        finishTime.setPrice(d.doubleValue());
                    }
                    if (struct != null) {
                        finishTime.setCustomParams(struct);
                    }
                    if (eb0Var != null) {
                        Error.Builder builderNewBuilder = Error.newBuilder();
                        Error.Data dataBuild = Error.Data.newBuilder().setCode(eb0Var.a).setDescription(eb0Var.b).build();
                        dataBuild.getClass();
                        Error.Builder error = builderNewBuilder.setError(dataBuild);
                        error.getClass();
                        eb0 eb0Var2 = eb0Var.d;
                        if (eb0Var2 != null) {
                            Error.Data dataBuild2 = Error.Data.newBuilder().setCode(eb0Var2.a).setDescription(eb0Var2.b).build();
                            dataBuild2.getClass();
                            error.setReason(dataBuild2);
                        }
                        finishTime.setError(error);
                    }
                    new ApiRequest.Builder().url(url).setMethod(NetworkRequest$Method.Post).setDataBinder(new ApiRequest.ApiEventDataBinder()).setRequestData(finishTime.build()).request();
                    return true;
                }
            } catch (Throwable th) {
                az5.i(th);
            }
        }
        return false;
    }

    public z80 A() {
        return new z80((Integer) this.b);
    }

    public cp1 B(Object obj, c81 c81Var, Activity activity, Function1 function1) throws IllegalAccessException, ClassNotFoundException, InvocationTargetException {
        activity.getClass();
        bp1 bp1Var = new bp1(c81Var, function1);
        ClassLoader classLoader = (ClassLoader) this.b;
        Class<?> clsLoadClass = classLoader.loadClass("java.util.function.Consumer");
        clsLoadClass.getClass();
        Object objNewProxyInstance = Proxy.newProxyInstance(classLoader, new Class[]{clsLoadClass}, bp1Var);
        objNewProxyInstance.getClass();
        Class<?> cls = obj.getClass();
        Class<?> clsLoadClass2 = classLoader.loadClass("java.util.function.Consumer");
        clsLoadClass2.getClass();
        cls.getMethod("addWindowLayoutInfoListener", Activity.class, clsLoadClass2).invoke(obj, activity, objNewProxyInstance);
        Class<?> cls2 = obj.getClass();
        Class<?> clsLoadClass3 = classLoader.loadClass("java.util.function.Consumer");
        clsLoadClass3.getClass();
        return new cp1(cls2.getMethod("removeWindowLayoutInfoListener", clsLoadClass3), obj, objNewProxyInstance);
    }

    public r26 C(Context context, String str, InputStream inputStream, String str2, String str3) {
        r26 r26VarH;
        FileExtension fileExtension;
        gz6 gz6Var = (gz6) this.b;
        if (str2 == null) {
            str2 = ApmOkHttpEventUploader.CONTENT_TYPE_JSON;
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            dz5.a();
            FileExtension fileExtension2 = FileExtension.ZIP;
            r26VarH = str3 != null ? a26.h(context, new ZipInputStream(new FileInputStream(gz6Var.R(str, inputStream, fileExtension2))), str) : a26.h(context, new ZipInputStream(inputStream), null);
            fileExtension = fileExtension2;
        } else if (str2.contains("application/gzip") || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            dz5.a();
            fileExtension = FileExtension.GZIP;
            r26VarH = str3 != null ? a26.e(new GZIPInputStream(new FileInputStream(gz6Var.R(str, inputStream, fileExtension))), str) : a26.e(new GZIPInputStream(inputStream), null);
        } else {
            dz5.a();
            fileExtension = FileExtension.JSON;
            r26VarH = str3 != null ? a26.e(new FileInputStream(gz6Var.R(str, inputStream, fileExtension).getAbsolutePath()), str) : a26.e(inputStream, null);
        }
        if (str3 != null && r26VarH.a != null) {
            File file = new File(gz6Var.L(), gz6.s(str, fileExtension, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean zRenameTo = file.renameTo(file2);
            file2.toString();
            dz5.a();
            if (!zRenameTo) {
                dz5.b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return r26VarH;
    }

    public synchronized void D(y84 y84Var) {
        y84Var.b = null;
        y84Var.c = null;
        ((ArrayDeque) this.b).offer(y84Var);
    }

    @Override // defpackage.nq4
    public ImageView E() {
        ForYouChannelFragment forYouChannelFragmentX = ((ForYouNewFragment) this.b).x();
        if (forYouChannelFragmentX == null) {
            return null;
        }
        ImageView imageView = ((b04) forYouChannelFragmentX.k()).q;
        imageView.getClass();
        return imageView;
    }

    public void F(Object obj) {
        ((gd2) this.b).j(obj);
    }

    @Override // defpackage.nq4
    public XSlidingTabLayout2 G() {
        ForYouChannelFragment forYouChannelFragmentX = ((ForYouNewFragment) this.b).x();
        if (forYouChannelFragmentX == null) {
            return null;
        }
        XSlidingTabLayout2 xSlidingTabLayout2 = ((b04) forYouChannelFragmentX.k()).s;
        xSlidingTabLayout2.getClass();
        return xSlidingTabLayout2;
    }

    public void H(Exception exc) {
        ((gd2) this.b).k(exc);
    }

    @Override // defpackage.bi6
    public boolean I(hh6 hh6Var) {
        b bVar = (b) this.b;
        if (hh6Var == bVar.c) {
            return false;
        }
        bVar.y = ((k0a) hh6Var).A.a;
        bi6 bi6Var = bVar.e;
        if (bi6Var != null) {
            return bi6Var.I(hh6Var);
        }
        return false;
    }

    public void J(Integer num) {
        this.b = num;
    }

    @Override // defpackage.oq4
    public ConstraintLayout L() {
        switch (this.a) {
            case 22:
                DiscoverFirstChannelFragment discoverFirstChannelFragmentW = ((DiscoverCategoryFragmentV2) this.b).w();
                if (discoverFirstChannelFragmentW != null) {
                    return discoverFirstChannelFragmentW.M();
                }
                return null;
            default:
                DiscoverFirstChannelFragment discoverFirstChannelFragmentW2 = ((DiscoverSeriesCombineFragment) this.b).w();
                if (discoverFirstChannelFragmentW2 != null) {
                    return discoverFirstChannelFragmentW2.M();
                }
                return null;
        }
    }

    @Override // defpackage.wfb
    public void a(boolean z) {
        ((AdObjectImpl) this.b).getUnifiedAd().e(z);
    }

    @Override // defpackage.bi6
    public void b(hh6 hh6Var, boolean z) {
        if (hh6Var instanceof k0a) {
            ((k0a) hh6Var).z.l().d(false);
        }
        bi6 bi6Var = ((b) this.b).e;
        if (bi6Var != null) {
            bi6Var.b(hh6Var, z);
        }
    }

    @Override // defpackage.oq4
    public View c() {
        switch (this.a) {
            case 22:
                DiscoverFirstChannelFragment discoverFirstChannelFragmentW = ((DiscoverCategoryFragmentV2) this.b).w();
                if (discoverFirstChannelFragmentW != null) {
                    return discoverFirstChannelFragmentW.P();
                }
                return null;
            case 23:
                DiscoverFirstChannelFragment discoverFirstChannelFragmentW2 = ((DiscoverSeriesCombineFragment) this.b).w();
                if (discoverFirstChannelFragmentW2 != null) {
                    return discoverFirstChannelFragmentW2.P();
                }
                return null;
            default:
                return ((c04) ((ForYouNewFragment) this.b).k()).z;
        }
    }

    @Override // defpackage.uj3
    public Object create() {
        wj1 wj1Var = (wj1) this.b;
        return new com.bumptech.glide.load.engine.b((h93) wj1Var.c, (i93) wj1Var.d);
    }

    @Override // defpackage.oh6
    public void d(hh6 hh6Var, MenuItem menuItem) {
        ((v01) this.b).f.removeCallbacksAndMessages(hh6Var);
    }

    @Override // defpackage.oq4
    public void e() {
        ForYouChannelInfo forYouChannelInfo;
        switch (this.a) {
            case 22:
                DiscoverCategoryFragmentV2 discoverCategoryFragmentV2 = (DiscoverCategoryFragmentV2) this.b;
                if (!((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) discoverCategoryFragmentV2.l()).I) {
                    RefreshScene refreshScene = discoverCategoryFragmentV2.f2020i ? RefreshScene.CLICK_TAB : RefreshScene.DROP_DOWN;
                    discoverCategoryFragmentV2.f2020i = false;
                    DiscoverCategoryFragmentV2.Q(discoverCategoryFragmentV2, refreshScene, 2);
                } else {
                    ((wz3) discoverCategoryFragmentV2.k()).y.b();
                }
                break;
            case 23:
                DiscoverSeriesCombineFragment discoverSeriesCombineFragment = (DiscoverSeriesCombineFragment) this.b;
                if (!((g) discoverSeriesCombineFragment.l()).D) {
                    RefreshScene refreshScene2 = discoverSeriesCombineFragment.f2020i ? RefreshScene.CLICK_TAB : RefreshScene.DROP_DOWN;
                    discoverSeriesCombineFragment.f2020i = false;
                    discoverSeriesCombineFragment.J(refreshScene2);
                } else {
                    ((a04) discoverSeriesCombineFragment.k()).r.b();
                }
                break;
            default:
                ForYouNewFragment forYouNewFragment = (ForYouNewFragment) this.b;
                if (!((f) forYouNewFragment.l()).k && (forYouChannelInfo = forYouNewFragment.m) != null) {
                    f.l((f) forYouNewFragment.l(), forYouChannelInfo, null, 21);
                }
                break;
        }
    }

    @Override // defpackage.oq4
    public boolean f() {
        GridLayoutManager gridLayoutManager;
        View viewFindViewByPosition;
        LinearLayoutManager linearLayoutManager;
        View viewFindViewByPosition2;
        switch (this.a) {
            case 22:
                DiscoverCategoryFragmentV2 discoverCategoryFragmentV2 = (DiscoverCategoryFragmentV2) this.b;
                return ((wz3) discoverCategoryFragmentV2.k()).x.getScrollY() == 0 && (((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) discoverCategoryFragmentV2.l()).f2035i.size() == 0 || !((gridLayoutManager = discoverCategoryFragmentV2.j) == null || (viewFindViewByPosition = gridLayoutManager.findViewByPosition(0)) == null || viewFindViewByPosition.getTop() != 0)) && !((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) discoverCategoryFragmentV2.l()).I;
            case 23:
                DiscoverSeriesCombineFragment discoverSeriesCombineFragment = (DiscoverSeriesCombineFragment) this.b;
                return (((g) discoverSeriesCombineFragment.l()).f2035i.isEmpty() || !((linearLayoutManager = discoverSeriesCombineFragment.j) == null || (viewFindViewByPosition2 = linearLayoutManager.findViewByPosition(0)) == null || viewFindViewByPosition2.getTop() != 0)) && !((g) discoverSeriesCombineFragment.l()).D;
            default:
                ForYouNewFragment forYouNewFragment = (ForYouNewFragment) this.b;
                if (!((f) forYouNewFragment.l()).k && ((f) forYouNewFragment.l()).f2054i.size() > 0) {
                    v layoutManager = ((c04) forYouNewFragment.k()).u.getLayoutManager();
                    LinearLayoutManager linearLayoutManager2 = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                    if (linearLayoutManager2 != null && linearLayoutManager2.findFirstCompletelyVisibleItemPosition() == 0) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // defpackage.oq4
    public LottieAnimationView g() {
        switch (this.a) {
            case 22:
                DiscoverFirstChannelFragment discoverFirstChannelFragmentW = ((DiscoverCategoryFragmentV2) this.b).w();
                if (discoverFirstChannelFragmentW != null) {
                    return discoverFirstChannelFragmentW.D();
                }
                return null;
            case 23:
                DiscoverFirstChannelFragment discoverFirstChannelFragmentW2 = ((DiscoverSeriesCombineFragment) this.b).w();
                if (discoverFirstChannelFragmentW2 != null) {
                    return discoverFirstChannelFragmentW2.D();
                }
                return null;
            default:
                return ((c04) ((ForYouNewFragment) this.b).k()).s;
        }
    }

    @Override // defpackage.kw5
    public void h(nw5 nw5Var, long j, long j2, boolean z) {
        ((j02) this.b).v((ll7) nw5Var, j2);
    }

    @Override // defpackage.r82
    public int i(int i2, byte[] bArr) throws DefaultImageHeaderParser$Reader$EndOfFileException {
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2 && (i4 = ((InputStream) this.b).read(bArr, i3, i2 - i3)) != -1) {
            i3 += i4;
        }
        if (i3 == 0 && i4 == -1) {
            throw new DefaultImageHeaderParser$Reader$EndOfFileException();
        }
        return i3;
    }

    @Override // defpackage.nq4
    public View j() {
        return ((c04) ((ForYouNewFragment) this.b).k()).q;
    }

    @Override // defpackage.wu5
    public void k(int i2, int i3, Object obj) {
        ((q) this.b).notifyItemRangeChanged(i2, i3, obj);
    }

    @Override // defpackage.kw5
    public void l(nw5 nw5Var, long j, long j2, int i2) {
        ew5 ew5Var;
        ll7 ll7Var = (ll7) nw5Var;
        j02 j02Var = (j02) this.b;
        if (i2 == 0) {
            long j3 = ll7Var.a;
            ew5Var = new ew5(ll7Var.b);
        } else {
            long j4 = ll7Var.a;
            fw9 fw9Var = ll7Var.d;
            Uri uri = fw9Var.c;
            ew5Var = new ew5(j2, fw9Var.d);
        }
        j02Var.q.g(ew5Var, ll7Var.c, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.kw5
    public dw5 m(nw5 nw5Var, long j, long j2, IOException iOException, int i2) {
        ll7 ll7Var = (ll7) nw5Var;
        j02 j02Var = (j02) this.b;
        long j3 = ll7Var.a;
        fw9 fw9Var = ll7Var.d;
        Uri uri = fw9Var.c;
        ew5 ew5Var = new ew5(j2, fw9Var.d);
        int i3 = ll7Var.c;
        j02Var.m.getClass();
        long jMin = ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource$CleartextNotPermittedException) || (iOException instanceof Loader$UnexpectedLoaderException) || DataSourceException.isCausedByPositionOutOfRange(iOException)) ? -9223372036854775807L : Math.min((i2 - 1) * 1000, 5000);
        dw5 dw5Var = jMin == C.TIME_UNSET ? mna.j : new dw5(0, jMin, 0 == true ? 1 : 0);
        j02Var.q.f(ew5Var, i3, iOException, !dw5Var.a());
        return dw5Var;
    }

    @Override // defpackage.r82
    public int n() {
        return v() | (v() << 8);
    }

    @Override // defpackage.lca
    public Cursor o(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        return ((ContentResolver) this.b).query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, c, "kind = 1 AND image_id = ?", new String[]{lastPathSegment}, null);
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public void onBillingServiceDisconnected() {
        zy5.a.f("cms_pay", "pay init fail disconnect  666");
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public void onBillingSetupFinished(BillingResult billingResult) {
        BillingClient billingClient;
        jna jnaVar = (jna) this.b;
        billingResult.getClass();
        if (billingResult.getResponseCode() != 0) {
            if (jnaVar != null) {
                jnaVar.O();
            }
            zy5.a.f("cms_pay", jl5.f(billingResult.getResponseCode(), "与Google Play connect  fail 555 code:", ",info:", billingResult.getDebugMessage()));
            return;
        }
        zy5.a.f("cms_pay", "与Google Play connect success 444");
        if (a.e != BillingMode.US_CONTENT_PAY) {
            if (jnaVar != null) {
                jnaVar.N();
            }
            BillingClient billingClient2 = a.a;
            a.k(false, null);
            a.k(true, null);
        }
        if (a.e != BillingMode.JP_EXTERNAL_PAY || (billingClient = a.a) == null) {
            return;
        }
        billingClient.isBillingProgramAvailableAsync(4, new ho3(25));
    }

    @Override // defpackage.bq4
    public void onVideoSizeChanged(int i2, int i3) {
        switch (this.a) {
            case 8:
                hd0 hd0Var = (hd0) this.b;
                ((k5b) hd0Var).C();
                hd0Var.f();
                break;
            default:
                rv.S("PlayForYou", ij6.j(i2, i3, "onVideoSizeChanged ", " ", " ***"));
                je0 je0Var = (je0) this.b;
                wi wiVar = je0Var.e;
                if (wiVar != null && wiVar.y) {
                    je0Var.c(i2, i3);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.wu5
    public void p(int i2, int i3) {
        ((q) this.b).notifyItemRangeInserted(i2, i3);
    }

    @Override // defpackage.oq4
    public FrameLayout q() {
        switch (this.a) {
            case 22:
                DiscoverSecondChannelFragment discoverSecondChannelFragmentZ = ((DiscoverCategoryFragmentV2) this.b).z();
                if (discoverSecondChannelFragmentZ != null) {
                    return discoverSecondChannelFragmentZ.H();
                }
                return null;
            default:
                DiscoverSecondChannelFragment discoverSecondChannelFragmentZ2 = ((DiscoverSeriesCombineFragment) this.b).z();
                if (discoverSecondChannelFragmentZ2 != null) {
                    return discoverSecondChannelFragmentZ2.H();
                }
                return null;
        }
    }

    @Override // defpackage.wu5
    public void r(int i2, int i3) {
        ((q) this.b).notifyItemRangeRemoved(i2, i3);
    }

    @Override // defpackage.oh6
    public void s(hh6 hh6Var, qh6 qh6Var) {
        v01 v01Var = (v01) this.b;
        Handler handler = v01Var.f;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = v01Var.f4329h;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (hh6Var == ((u01) arrayList.get(i2)).b) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1) {
            return;
        }
        int i3 = i2 + 1;
        handler.postAtTime(new t01(this, i3 < arrayList.size() ? (u01) arrayList.get(i3) : null, qh6Var, hh6Var, 0), hh6Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // defpackage.r82
    public long skip(long j) throws IOException {
        InputStream inputStream = (InputStream) this.b;
        if (j < 0) {
            return 0L;
        }
        long j2 = j;
        while (j2 > 0) {
            long jSkip = inputStream.skip(j2);
            if (jSkip <= 0) {
                if (inputStream.read() == -1) {
                    break;
                }
                jSkip = 1;
            }
            j2 -= jSkip;
        }
        return j - j2;
    }

    @Override // defpackage.wu5
    public void t(int i2, int i3) {
        ((q) this.b).notifyItemMoved(i2, i3);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        ng9 ng9Var = (ng9) obj;
        pz pzVar = (pz) this.b;
        if (ng9Var == null) {
            return Tasks.forResult(null);
        }
        com.google.firebase.crashlytics.internal.common.a aVar = (com.google.firebase.crashlytics.internal.common.a) pzVar.b;
        com.google.firebase.crashlytics.internal.common.a.a(aVar);
        aVar.m.l(null, aVar.e.a);
        aVar.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    public String toString() {
        switch (this.a) {
            case 10:
                return ((ConcurrentHashMap) this.b).toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.kw5
    public void u(nw5 nw5Var, long j, long j2) {
        ll7 ll7Var = (ll7) nw5Var;
        j02 j02Var = (j02) this.b;
        long j3 = ll7Var.a;
        fw9 fw9Var = ll7Var.d;
        Uri uri = fw9Var.c;
        ew5 ew5Var = new ew5(j2, fw9Var.d);
        j02Var.m.getClass();
        j02Var.q.d(ew5Var, ll7Var.c, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
        a02 a02Var = (a02) ll7Var.f;
        a02 a02Var2 = j02Var.H;
        int size = a02Var2 == null ? 0 : a02Var2.m.size();
        long j4 = a02Var.a(0).b;
        int i2 = 0;
        while (i2 < size && j02Var.H.a(i2).b < j4) {
            i2++;
        }
        if (a02Var.d) {
            if (size - i2 > a02Var.m.size()) {
                te6.J0("Loaded out of sync manifest");
            } else {
                long j5 = j02Var.N;
                if (j5 == C.TIME_UNSET || a02Var.f12h * 1000 > j5) {
                    j02Var.M = 0;
                } else {
                    te6.J0("Loaded stale dynamic manifest: " + a02Var.f12h + ", " + j02Var.N);
                }
            }
            int i3 = j02Var.M;
            j02Var.M = i3 + 1;
            if (i3 < j02Var.m.f(ll7Var.c)) {
                j02Var.D.postDelayed(j02Var.v, Math.min((j02Var.M - 1) * 1000, 5000));
                return;
            } else {
                j02Var.C = new DashManifestStaleException();
                return;
            }
        }
        j02Var.H = a02Var;
        j02Var.I = a02Var.d & j02Var.I;
        j02Var.J = j - j2;
        j02Var.K = j;
        j02Var.O += i2;
        synchronized (j02Var.t) {
            try {
                if (ll7Var.b.a == j02Var.F) {
                    Uri uri2 = j02Var.H.k;
                    if (uri2 == null) {
                        uri2 = ll7Var.d.c;
                    }
                    j02Var.F = uri2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        a02 a02Var3 = j02Var.H;
        if (!a02Var3.d || j02Var.L != -9223372036854775807) {
            j02Var.x(true);
            return;
        }
        f70 f70Var = a02Var3.f13i;
        if (f70Var == null) {
            j02Var.u();
            return;
        }
        String str = f70Var.b;
        if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
            try {
                j02Var.L = jya.R(f70Var.c) - j02Var.K;
                j02Var.x(true);
                return;
            } catch (ParserException e) {
                j02Var.w(e);
                return;
            }
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            j02Var.y(f70Var, new h02());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            j02Var.y(f70Var, new u57(6));
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            j02Var.u();
        } else {
            j02Var.w(new IOException("Unsupported UTC timing scheme"));
        }
    }

    @Override // defpackage.r82
    public short v() throws IOException {
        int i2 = ((InputStream) this.b).read();
        if (i2 != -1) {
            return (short) i2;
        }
        throw new DefaultImageHeaderParser$Reader$EndOfFileException();
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        AppBarLayout appBarLayout = (AppBarLayout) this.b;
        WeakHashMap weakHashMap = d7b.a;
        ktb ktbVar2 = appBarLayout.getFitsSystemWindows() ? ktbVar : null;
        if (!Objects.equals(appBarLayout.g, ktbVar2)) {
            appBarLayout.g = ktbVar2;
            appBarLayout.setWillNotDraw(!(appBarLayout.v != null && appBarLayout.getTopInset() > 0));
            appBarLayout.requestLayout();
        }
        return ktbVar;
    }

    @Override // defpackage.wfb
    public void x(m5 m5Var, eb3 eb3Var) {
        ((AdObjectImpl) this.b).getAdProcessCallback().onVisibilityTrackerViewabilityEvent(m5Var, new eb0(108, eb3Var.a));
    }

    @Override // defpackage.wfb
    public void y(m5 m5Var) {
        ((AdObjectImpl) this.b).getAdProcessCallback().onVisibilityTrackerViewabilityEvent(m5Var, null);
    }

    @Override // defpackage.wfb
    public void z() {
    }

    public oz6(AdExtension.EventConfiguration eventConfiguration) {
        this.a = 26;
        this.b = eventConfiguration == AdExtension.EventConfiguration.getDefaultInstance() ? null : eventConfiguration;
    }

    public oz6(gz6 gz6Var, kl4 kl4Var) {
        this.a = 0;
        this.b = gz6Var;
    }

    public oz6(ClassLoader classLoader) {
        this.a = 16;
        classLoader.getClass();
        this.b = classLoader;
    }

    public /* synthetic */ oz6(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    public oz6(EditText editText) {
        this.a = 24;
        this.b = new b72(editText);
    }

    public oz6(int i2) {
        this.a = i2;
        switch (i2) {
            case 10:
                this.b = new ConcurrentHashMap();
                break;
            case 12:
                this.b = new ArrayDeque(0);
                break;
        }
    }
}
