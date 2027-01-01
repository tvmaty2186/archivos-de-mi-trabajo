package defpackage;

import android.app.Activity;
import android.content.ClipDescription;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ConsumeResponseListener;
import com.android.billingclient.api.Purchase;
import com.android.installreferrer.api.InstallReferrerClient;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.engine.c;
import com.bumptech.glide.load.resource.bitmap.a;
import com.crazymaple.common.base.AppConfig;
import com.facebook.FacebookException;
import com.facebook.imagepipeline.backends.okhttp3.OkHttpNetworkFetcherException;
import com.facebook.z;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.download.ActiveSource;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.InstallInfoProvider;
import io.bidmachine.iab.mraid.MraidView;
import io.bidmachine.iab.mraid.d;
import io.bidmachine.internal.q;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class i93 implements ch3, z, l38, lx8, ConsumeResponseListener, hy4, a6b, d3a, dp6, iy0 {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;

    public i93() {
        Object objH;
        this.a = 26;
        this.b = new j8c(3, false);
        this.c = new ph6(12);
        this.d = new kz2(new hd7(1, this));
        try {
            px8 px8Var = Result.Companion;
            Context context = l8c.f3547i;
            fd7 fd7Var = new fd7(context == null ? AppConfig.INSTANCE.getApplication().getApplicationContext() : context);
            fd7Var.d = new zy2();
            fd7.b(fd7Var.a());
            zy5.a.f("CMSRN-DownloadEngine", "init okdownload singleton success");
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            zy5.a.f("CMSRN-DownloadEngine", "init okdownload singleton exception=" + thM809exceptionOrNullimpl);
        }
    }

    public static String C(String str, HashMap map) {
        StringBuilder sb = new StringBuilder();
        Iterator it = map.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it.next();
        sb.append((String) entry.getKey());
        sb.append("=");
        sb.append(entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), C.UTF8_NAME) : "");
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb.append("&");
            sb.append((String) entry2.getKey());
            sb.append("=");
            sb.append(entry2.getValue() != null ? URLEncoder.encode((String) entry2.getValue(), C.UTF8_NAME) : "");
        }
        String string = sb.toString();
        if (string.isEmpty()) {
            return str;
        }
        if (!str.contains("?")) {
            return js1.i(str, "?", string);
        }
        if (!str.endsWith("&")) {
            string = "&".concat(string);
        }
        return str.concat(string);
    }

    public static String M(gz2 gz2Var) {
        String str = gz2Var.a;
        String absolutePath = gz2Var.c().getAbsolutePath();
        int i2 = gz2Var.d;
        Object obj = gz2Var.e;
        if (obj == null) {
            obj = "";
        }
        StringBuilder sbO = dv9.o("url=", str, " file=", absolutePath, " priority=");
        sbO.append(i2);
        sbO.append(" tag=");
        sbO.append(obj);
        return sbO.toString();
    }

    public static void O(gz2 gz2Var, String str, String str2, String str3, Throwable th, String str4, Integer num, Map map) {
        String message;
        LinkedHashMap linkedHashMapG = b.g(new Pair("android_stage", str4), new Pair("okdownload_task_id", num));
        linkedHashMapG.putAll(map);
        s62.D(gz2Var, str, str2, null, str3, (th == null || (message = th.getMessage()) == null) ? str3 : message, th, null, null, null, null, linkedHashMapG, 16146);
    }

    public static /* synthetic */ void P(i93 i93Var, gz2 gz2Var, String str, String str2, Throwable th, String str3, Integer num, int i2) {
        if ((i2 & 64) != 0) {
            num = null;
        }
        Map mapD = b.d();
        i93Var.getClass();
        O(gz2Var, str, str2, "engine_error", th, str3, num, mapD);
    }

    public static pz2 V(gz2 gz2Var) {
        gz2Var.b.mkdirs();
        nz2 nz2Var = new nz2(gz2Var.a, gz2Var.b.getAbsolutePath(), gz2Var.c);
        nz2Var.f3771i = 1500;
        nz2Var.c = gz2Var.d;
        nz2Var.k = true;
        nz2Var.f3770h = true;
        nz2Var.m = 1;
        return nz2Var.a();
    }

    public void A(String str, String str2) {
        cn6 cn6Var = new cn6(19);
        ((i93) this.d).d = cn6Var;
        this.d = cn6Var;
        cn6Var.c = str2;
        cn6Var.b = str;
    }

    public void B(e6 e6Var) {
        j8c j8cVar = (j8c) this.b;
        j8cVar.getClass();
        ((ConcurrentHashMap) j8cVar.a).remove(e6Var.a.b(), e6Var);
        ((ConcurrentHashMap) j8cVar.b).remove(Integer.valueOf(e6Var.c), e6Var);
    }

    public Bitmap D(BitmapFactory.Options options) {
        switch (this.a) {
            case 8:
                return BitmapFactory.decodeStream(new gv0(hv0.c((ByteBuffer) this.b)), null, options);
            case 9:
                a aVar = (a) ((gz6) this.b).b;
                aVar.reset();
                return BitmapFactory.decodeStream(aVar, null, options);
            default:
                return BitmapFactory.decodeFileDescriptor(((com.bumptech.glide.load.data.a) this.d).a().getFileDescriptor(), null, options);
        }
    }

    public void E(gz2 gz2Var, dz2 dz2Var) throws Throwable {
        Throwable th;
        gz2Var.getClass();
        e6 e6Var = null;
        try {
            pz2 pz2VarV = V(gz2Var);
            e6 e6Var2 = new e6(gz2Var, pz2VarV, dz2Var, ActiveSource.QUEUED);
            try {
                ((j8c) this.b).A(e6Var2);
                zy5.a.f("CMSRN-DownloadEngine", "enqueue taskId=" + pz2VarV.b + " " + M(gz2Var));
                kz2 kz2Var = (kz2) this.d;
                synchronized (kz2Var) {
                    kz2Var.d.add(pz2VarV);
                    Collections.sort(kz2Var.d);
                    if (!kz2Var.b && !kz2Var.a) {
                        kz2Var.a = true;
                        kz2.f.execute(kz2Var);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                e6Var = e6Var2;
                if (e6Var != null) {
                    B(e6Var);
                }
                zy5.a.f("CMSRN-DownloadEngine", "enqueue exception " + M(gz2Var) + " error=" + th);
                P(this, gz2Var, "queue", "enqueue", th, "engine_enqueue_exception", null, 192);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public pm4 F() throws Throwable {
        HttpsURLConnection httpsURLConnection;
        com.google.firebase.crashlytics.internal.concurrency.a.b();
        InputStream inputStream = null;
        String string = null;
        inputStream = null;
        try {
            httpsURLConnection = (HttpsURLConnection) new URL(C((String) this.b, (HashMap) this.c)).openConnection();
            try {
                httpsURLConnection.setReadTimeout(10000);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setRequestMethod("GET");
                for (Map.Entry entry : ((HashMap) this.d).entrySet()) {
                    httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                InputStream inputStream2 = httpsURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, C.UTF8_NAME));
                        char[] cArr = new char[8192];
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            int i2 = bufferedReader.read(cArr);
                            if (i2 == -1) {
                                break;
                            }
                            sb.append(cArr, 0, i2);
                        }
                        string = sb.toString();
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpsURLConnection.disconnect();
                return new pm4(responseCode, string);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    public void G(pz2 pz2Var, Function1 function1) {
        String string;
        String message;
        j8c j8cVar = (j8c) this.b;
        e6 e6Var = (e6) ((ConcurrentHashMap) j8cVar.b).remove(Integer.valueOf(pz2Var.b));
        if (e6Var == null) {
            e6Var = null;
        } else {
            ((ConcurrentHashMap) j8cVar.a).remove(e6Var.a.b(), e6Var);
        }
        if (e6Var == null) {
            return;
        }
        gz2 gz2Var = e6Var.a;
        nl3 nl3Var = (nl3) function1.invoke(e6Var);
        zy5 zy5Var = zy5.a;
        int i2 = pz2Var.b;
        String strM = M(gz2Var);
        if (nl3Var instanceof ml3) {
            string = jl5.h("success file=", ((ml3) nl3Var).a.getAbsolutePath());
        } else {
            if (!(nl3Var instanceof ll3)) {
                l2c.g();
                return;
            }
            ll3 ll3Var = (ll3) nl3Var;
            Throwable th = ll3Var.b;
            String str = ll3Var.a;
            String str2 = "";
            String simpleName = th != null ? th.getClass().getSimpleName() : "";
            if (th != null && (message = th.getMessage()) != null) {
                str2 = message;
            }
            StringBuilder sbO = dv9.o("failure code=", str, " cause=", simpleName, ":");
            sbO.append(str2);
            string = sbO.toString();
        }
        StringBuilder sbN = dv9.n(i2, "finishTask taskId=", " ", strM, " result=");
        sbN.append(string);
        zy5Var.f("CMSRN-DownloadEngine", sbN.toString());
        e6Var.d.b(gz2Var, nl3Var);
    }

    public ImageHeaderParser$ImageType H() throws Throwable {
        switch (this.a) {
            case 8:
                return in7.s0((List) this.c, hv0.c((ByteBuffer) this.b));
            case 9:
                List list = (List) this.d;
                a aVar = (a) ((gz6) this.b).b;
                aVar.reset();
                return in7.r0(list, aVar, (a36) this.c);
            default:
                List list2 = (List) this.c;
                com.bumptech.glide.load.data.a aVar2 = (com.bumptech.glide.load.data.a) this.d;
                a36 a36Var = (a36) this.b;
                int size = list2.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        return ImageHeaderParser$ImageType.UNKNOWN;
                    }
                    ms4 ms4Var = (ms4) list2.get(i2);
                    a aVar3 = null;
                    try {
                        a aVar4 = new a(new FileInputStream(aVar2.a().getFileDescriptor()), a36Var);
                        try {
                            ImageHeaderParser$ImageType imageHeaderParser$ImageTypeC = ms4Var.c(aVar4);
                            aVar4.release();
                            aVar2.a();
                            if (imageHeaderParser$ImageTypeC != ImageHeaderParser$ImageType.UNKNOWN) {
                                return imageHeaderParser$ImageTypeC;
                            }
                            i2++;
                        } catch (Throwable th) {
                            th = th;
                            aVar3 = aVar4;
                            if (aVar3 != null) {
                                aVar3.release();
                            }
                            aVar2.a();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                break;
        }
    }

    public double I(double d) {
        if (d < 0.0d) {
            d = 0.0d;
        } else if (d > 1.0d) {
            d = 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch((double[]) this.c, d);
        if (iBinarySearch > 0) {
            return 1.0d;
        }
        if (iBinarySearch == 0) {
            return 0.0d;
        }
        int i2 = -iBinarySearch;
        int i3 = i2 - 1;
        float[] fArr = (float[]) this.b;
        float f = fArr[i3];
        int i4 = i2 - 2;
        float f2 = fArr[i4];
        double[] dArr = (double[]) this.c;
        double d2 = dArr[i3];
        double d3 = dArr[i4];
        double d4 = ((double) (f - f2)) / (d2 - d3);
        return ((((d * d) - (d3 * d3)) * d4) / 2.0d) + ((d - d3) * (((double) f2) - (d4 * d3))) + ((double[]) this.d)[i4];
    }

    public double J(double d, double d2) {
        return Math.sin((I(d) + d2) * 6.283185307179586d);
    }

    public boolean K() throws IOException {
        String strTrim;
        ArrayDeque arrayDeque = (ArrayDeque) this.c;
        if (((String) this.d) == null) {
            if (!arrayDeque.isEmpty()) {
                String str = (String) arrayDeque.poll();
                str.getClass();
                this.d = str;
                return true;
            }
            do {
                String line = ((BufferedReader) this.b).readLine();
                this.d = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.d = strTrim;
            } while (strTrim.isEmpty());
        }
        return true;
    }

    public void L(String str, String str2) {
        ((HashMap) this.d).put(str, str2);
    }

    public String N() {
        if (!K()) {
            gha.e();
            return null;
        }
        String str = (String) this.d;
        this.d = null;
        return str;
    }

    public void Q(pz2 pz2Var, String str, Exception exc, String str2) {
        e6 e6VarP = ((j8c) this.b).p(pz2Var.b);
        if (e6VarP == null) {
            return;
        }
        O(e6VarP.a, "transfer", "callback", str, exc, str2, Integer.valueOf(pz2Var.b), b.g(new Pair("running", Boolean.valueOf(e6VarP.f))));
    }

    public void R(gz2 gz2Var, dz2 dz2Var) throws Throwable {
        Throwable th;
        gz2Var.getClass();
        e6 e6Var = null;
        try {
            pz2 pz2VarV = V(gz2Var);
            e6 e6Var2 = new e6(gz2Var, pz2VarV, dz2Var, ActiveSource.IMMEDIATE);
            try {
                ((j8c) this.b).A(e6Var2);
                zy5.a.f("CMSRN-DownloadEngine", "runNow taskId=" + pz2VarV.b + " " + M(gz2Var));
                pz2VarV.h(new hd7(0, this));
            } catch (Throwable th2) {
                th = th2;
                e6Var = e6Var2;
                if (e6Var != null) {
                    B(e6Var);
                }
                zy5.a.f("CMSRN-DownloadEngine", "runNow exception " + M(gz2Var) + " error=" + th);
                P(this, gz2Var, "start", "start_now", th, "engine_run_now_exception", null, 192);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public void S(boolean z) {
        p86 p86Var = (p86) this.b;
        if (p86Var != null) {
            p86Var.b((o86) this.c, (View) this.d, z);
        }
    }

    @Override // defpackage.d3a
    public boolean a() {
        return ((View) this.c) != null;
    }

    @Override // defpackage.lx8
    public Object b(HttpURLConnection httpURLConnection) {
        File file = (File) this.b;
        File cacheDir = (File) this.c;
        if (cacheDir == null) {
            cacheDir = ((Context) this.d).getCacheDir();
        }
        if (cacheDir == null) {
            j2b.h("Can't create temp file, temp dir is null");
            return null;
        }
        cacheDir.mkdirs();
        if (!cacheDir.exists()) {
            l57.q(cacheDir.getPath(), "Can't create temp dir ");
            return null;
        }
        File file2 = new File(cacheDir, "temp" + System.nanoTime());
        long contentLength = (long) httpURLConnection.getContentLength();
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            inputStream.getClass();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    long jQ = bxb.q(inputStream, fileOutputStream);
                    fileOutputStream.close();
                    inputStream.close();
                    if (jQ != contentLength) {
                        throw new IllegalStateException("The downloaded file size does not match the stated size");
                    }
                    File parentFile = file.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    File parentFile2 = file.getParentFile();
                    if (parentFile2 != null) {
                        boolean z = true;
                        if (parentFile2.exists()) {
                            if (!file2.renameTo(file)) {
                                if (!ofa.k(file) || file.length() <= 0) {
                                    z = false;
                                }
                                if (!z) {
                                    throw new IllegalStateException("Can't rename temp file");
                                }
                            }
                            return file;
                        }
                    }
                    StringBuilder sb = new StringBuilder("Can't create target file dir ");
                    File parentFile3 = file.getParentFile();
                    sb.append(parentFile3 != null ? parentFile3.getPath() : null);
                    throw new IllegalStateException(sb.toString().toString());
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    l8c.b(inputStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            ofa.i(file2);
            throw th5;
        }
    }

    @Override // defpackage.dp6
    public void c(d dVar) {
        ((AdProcessCallback) ((d44) ((tra) this.c)).b).processLoadSuccess();
    }

    @Override // defpackage.l38
    public boolean d(Object obj) {
        if (obj instanceof vj3) {
            ((vj3) obj).f().a = true;
        }
        ((wj3) this.c).c(obj);
        return ((n38) this.d).d(obj);
    }

    @Override // defpackage.l38
    public Object e() {
        Object objE = ((n38) this.d).e();
        if (objE == null) {
            objE = ((uj3) this.b).create();
            if (Log.isLoggable("FactoryPools", 2)) {
                objE.getClass().toString();
            }
        }
        if (objE instanceof vj3) {
            ((vj3) objE).f().a = false;
        }
        return objE;
    }

    @Override // defpackage.hy4
    public Object f() {
        return null;
    }

    @Override // defpackage.d3a
    public void g(String str) {
        View viewN = ((jh2) this.b).n();
        this.c = viewN;
        if (viewN == null) {
            xi3.f("ReactNative", "Unable to launch logbox because react was unable to create the root view");
        }
    }

    @Override // defpackage.hy4
    public ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override // defpackage.ch3
    public int getHeight() {
        int i2 = ((ExtendedFloatingActionButton) this.d).H;
        if (i2 == -1) {
            return ((j72) this.b).getHeight();
        }
        return (i2 == 0 || i2 == -2) ? ((ExtendedFloatingActionButton) ((ab6) this.c).b).getMeasuredHeight() : i2;
    }

    @Override // defpackage.ch3
    public ViewGroup.LayoutParams getLayoutParams() {
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.d;
        int i2 = extendedFloatingActionButton.G;
        if (i2 == 0) {
            i2 = -2;
        }
        int i3 = extendedFloatingActionButton.H;
        return new ViewGroup.LayoutParams(i2, i3 != 0 ? i3 : -2);
    }

    @Override // defpackage.ch3
    public int getPaddingEnd() {
        return ((ExtendedFloatingActionButton) this.d).A;
    }

    @Override // defpackage.ch3
    public int getPaddingStart() {
        return ((ExtendedFloatingActionButton) this.d).z;
    }

    @Override // defpackage.ch3
    public int getWidth() {
        int i2 = ((ExtendedFloatingActionButton) this.d).G;
        if (i2 == -1) {
            return ((j72) this.b).getWidth();
        }
        return (i2 == 0 || i2 == -2) ? ((ab6) this.c).getWidth() : i2;
    }

    @Override // defpackage.dp6
    public void h(d dVar, String str, uq4 uq4Var) {
        str.getClass();
        ((tra) this.c).onAdClicked();
        Context context = (Context) this.b;
        fo4 fo4Var = new fo4(uq4Var);
        e1b e1bVar = uwa.a;
        context.getClass();
        d2c d2cVar = uwa.c;
        d2cVar.getClass();
        d2cVar.a(context, f94.E(str), fo4Var);
    }

    @Override // defpackage.d3a
    public void hide() {
        jy5 jy5Var;
        jy5 jy5Var2 = (jy5) this.d;
        if ((jy5Var2 != null ? jy5Var2.isShowing() : false) && (jy5Var = (jy5) this.d) != null) {
            jy5Var.dismiss();
        }
        View view = (View) this.c;
        ViewGroup viewGroup = (ViewGroup) (view != null ? view.getParent() : null);
        if (viewGroup != null) {
            viewGroup.removeView((View) this.c);
        }
        this.d = null;
    }

    @Override // defpackage.dp6
    public void i(d dVar, String str, uq4 uq4Var) {
        str.getClass();
        uwa.b((Context) this.b, str, new d91((tra) this.c, uq4Var));
    }

    @Override // defpackage.hy4
    public Uri j() {
        return (Uri) this.b;
    }

    @Override // defpackage.dp6
    public void k(d dVar) {
        ((AdProcessCallback) ((ve) ((tra) this.c)).b).processShown();
    }

    @Override // defpackage.dp6
    public void m(d dVar) {
        tra traVar = (tra) this.c;
        dVar.getClass();
        if (dVar.b.get()) {
            q qVar = (q) this.d;
            if (qVar != null) {
                qVar.a();
            }
            if (dVar.c.get()) {
                ((AdProcessCallback) ((d44) traVar).b).processFinished();
            }
        }
        ((AdProcessCallback) ((d44) traVar).b).processClosed();
    }

    @Override // defpackage.dp6
    public void n(d dVar, yq4 yq4Var) {
        ((ve) ((tra) this.c)).y();
    }

    @Override // defpackage.dp6
    public void o(d dVar, yq4 yq4Var) {
        Object obj = (tra) this.c;
        eb0 eb0VarJ = jx6.J(yq4Var);
        ve veVar = (ve) obj;
        veVar.getClass();
        ((AdProcessCallback) veVar.b).processShowFail(eb0VarJ);
    }

    @Override // com.facebook.z
    public void onCancel() {
        zy5 zy5Var = zy5.a;
        zy5.a.f("reelshort", "Facebook share onCancel");
        b72.g((b72) this.b, 3);
        ((Function1) this.c).invoke(Boolean.FALSE);
    }

    @Override // com.android.billingclient.api.ConsumeResponseListener
    public void onConsumeResponse(BillingResult billingResult, String str) {
        qa4 qa4Var = (qa4) this.d;
        Purchase purchase = (Purchase) this.c;
        Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.b;
        billingResult.getClass();
        str.getClass();
        if (billingResult.getResponseCode() == 0) {
            zy5.a.f("cms_pay", "Billing Point  su " + ref$ObjectRef.element);
            BillingClient billingClient = com.newleaf.app.android.victor.paylib.iap.a.a;
            com.newleaf.app.android.victor.paylib.iap.a.k(false, null);
            if (qa4Var.f3947h) {
                qa4Var.f3948i.h(107, ji1.o(R.string.purchase_failed), Integer.valueOf(ModuleConfig.THIRD_PAY_DO_NOTHING_BACK));
                return;
            }
            return;
        }
        zy5.a.f("cms_pay", "Billing Point  fail " + ref$ObjectRef.element + ",code:" + billingResult.getResponseCode() + ",info:" + billingResult.getDebugMessage());
        BillingClient billingClient2 = com.newleaf.app.android.victor.paylib.iap.a.a;
        int responseCode = billingResult.getResponseCode();
        String debugMessage = billingResult.getDebugMessage();
        debugMessage.getClass();
        com.newleaf.app.android.victor.paylib.iap.a.h(purchase, responseCode, debugMessage, qa4Var);
    }

    @Override // defpackage.iy0
    public void onFailure(fy0 fy0Var, IOException iOException) {
        fy0Var.getClass();
        md7.X((md7) this.c, fy0Var, iOException, (ee6) this.d);
    }

    @Override // defpackage.iy0
    public void onResponse(fy0 fy0Var, fx8 fx8Var) throws IOException {
        ee6 ee6Var = (ee6) this.d;
        fy0Var.getClass();
        fx8Var.getClass();
        fx8 fx8Var2 = fx8Var.f2806h;
        ld7 ld7Var = (ld7) this.b;
        ld7Var.g = SystemClock.elapsedRealtime();
        kx8 kx8Var = fx8Var.g;
        md7 md7Var = (md7) this.c;
        String str = null;
        try {
            if (kx8Var == null) {
                String str2 = "Response body null: " + fx8Var;
                OkHttpNetworkFetcherException.Companion.getClass();
                md7.X(md7Var, fy0Var, new IOException(str2, new OkHttpNetworkFetcherException(fx8Var2 != null ? Integer.valueOf(fx8Var2.d) : null, fx8Var2 != null ? fx8Var2.f : null)), ee6Var);
                return;
            }
            try {
                if (fx8Var.s()) {
                    Lazy lazy = dw0.c;
                    String strC = fx8Var.f.c("Content-Range");
                    if (strC != null) {
                        str = strC;
                    }
                    dw0 dw0VarY = ol4.y(str);
                    if (dw0VarY != null && (dw0VarY.a != 0 || dw0VarY.b != Integer.MAX_VALUE)) {
                        ld7Var.e = dw0VarY;
                        ld7Var.d = 8;
                    }
                    ee6Var.x(kx8Var.getContentLength() < 0 ? 0 : (int) kx8Var.getContentLength(), kx8Var.byteStream());
                } else {
                    String str3 = "Unexpected HTTP code " + fx8Var;
                    OkHttpNetworkFetcherException.Companion.getClass();
                    md7.X(md7Var, fy0Var, new IOException(str3, new OkHttpNetworkFetcherException(fx8Var2 != null ? Integer.valueOf(fx8Var2.d) : null, fx8Var2 != null ? fx8Var2.f : null)), ee6Var);
                }
            } catch (Exception e) {
                md7.X(md7Var, fy0Var, e, ee6Var);
            }
            Unit unit = Unit.a;
            kx8Var.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(kx8Var, th);
                throw th2;
            }
        }
    }

    @Override // com.facebook.z
    public void onSuccess(Object obj) {
        zy5 zy5Var = zy5.a;
        zy5.a.f("reelshort", "Facebook share onSuccess==>" + ((com.facebook.share.a) obj));
        b72.g((b72) this.b, 1);
        rea.j(((Activity) this.d).getString(R.string.share_success));
        ((Function1) this.c).invoke(Boolean.TRUE);
    }

    @Override // defpackage.dp6
    public void p(d dVar, yq4 yq4Var) {
        Object obj = (tra) this.c;
        eb0 eb0VarJ = jx6.J(yq4Var);
        ve veVar = (ve) obj;
        veVar.getClass();
        ((AdProcessCallback) veVar.b).processLoadFail(eb0VarJ);
    }

    @Override // defpackage.dp6
    public void q(d dVar, String str, uq4 uq4Var) {
        str.getClass();
        ((tra) this.c).onAdClicked();
        Context context = (Context) this.b;
        gb6 gb6Var = new gb6(uq4Var);
        e1b e1bVar = uwa.a;
        context.getClass();
        yyb yybVar = uwa.b;
        yybVar.getClass();
        yybVar.a(context, f94.E(str), gb6Var);
    }

    @Override // defpackage.hy4
    public Uri r() {
        return (Uri) this.d;
    }

    @Override // com.facebook.z
    public void s(FacebookException facebookException) {
        zy5 zy5Var = zy5.a;
        zy5.a.f("reelshort", "Facebook share onError==>" + facebookException);
        rea.j(((Activity) this.d).getString(R.string.share_failed));
        b72.g((b72) this.b, 2);
        ((Function1) this.c).invoke(Boolean.FALSE);
    }

    @Override // defpackage.d3a
    public void show() {
        jy5 jy5Var = (jy5) this.d;
        if ((jy5Var != null ? jy5Var.isShowing() : false) || !a()) {
            return;
        }
        Activity currentActivity = ((jh2) this.b).getCurrentActivity();
        if (currentActivity == null || currentActivity.isFinishing()) {
            xi3.f("ReactNative", "Unable to launch logbox because react activity is not available, here is the error that logbox would've displayed: ");
            return;
        }
        jy5 jy5Var2 = new jy5(currentActivity, (View) this.c);
        this.d = jy5Var2;
        jy5Var2.setCancelable(false);
        jy5Var2.show();
    }

    @Override // defpackage.d3a
    public void t() {
        View view = (View) this.c;
        if (view != null) {
            ((jh2) this.b).k(view);
            this.c = null;
        }
    }

    public String toString() {
        String str = "";
        switch (this.a) {
            case 20:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                i93 i93Var = (i93) ((i93) this.c).d;
                while (i93Var != null) {
                    Object obj = i93Var.c;
                    sb.append(str);
                    String str2 = (String) i93Var.b;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    i93Var = (i93) i93Var.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 24:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                i93 i93Var2 = (i93) ((i93) this.c).d;
                while (i93Var2 != null) {
                    sb2.append(str);
                    String str3 = (String) i93Var2.b;
                    if (str3 != null) {
                        sb2.append(str3);
                        sb2.append('=');
                    }
                    sb2.append(i93Var2.c);
                    i93Var2 = (i93) i93Var2.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            case 25:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.b);
                sb3.append('{');
                i93 i93Var3 = (i93) ((i93) this.c).d;
                while (i93Var3 != null) {
                    Object obj2 = i93Var3.c;
                    sb3.append(str);
                    String str4 = (String) i93Var3.b;
                    if (str4 != null) {
                        sb3.append(str4);
                        sb3.append('=');
                    }
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb3.append(obj2);
                    } else {
                        String strDeepToString2 = Arrays.deepToString(new Object[]{obj2});
                        sb3.append((CharSequence) strDeepToString2, 1, strDeepToString2.length() - 1);
                    }
                    i93Var3 = (i93) i93Var3.d;
                    str = ", ";
                }
                sb3.append('}');
                return sb3.toString();
            case 28:
                return "pos =" + Arrays.toString((double[]) this.c) + " period=" + Arrays.toString((float[]) this.b);
            default:
                return super.toString();
        }
    }

    @Override // defpackage.dp6
    public void u(d dVar, h78 h78Var) {
        Context contextQ;
        WeakReference weakReference = io.bidmachine.rendering.view.a.c;
        MraidView mraidView = dVar.e;
        if (mraidView == null) {
            contextQ = null;
        } else {
            contextQ = mraidView.q();
            if (contextQ == null) {
                contextQ = mraidView.getContext();
            }
        }
        if (contextQ == null) {
            contextQ = (Context) this.b;
        }
        Context contextC = rya.c(contextQ, null);
        contextC.getClass();
        yzb.K(contextC, h78Var);
    }

    @Override // defpackage.dp6
    public void v(d dVar, String str) {
        str.getClass();
    }

    public void w(Object obj, String str) {
        switch (this.a) {
            case 20:
                i93 i93Var = new i93(19);
                ((i93) this.d).d = i93Var;
                this.d = i93Var;
                i93Var.c = obj;
                i93Var.b = str;
                break;
            default:
                i93 i93Var2 = new i93(22);
                ((i93) this.d).d = i93Var2;
                this.d = i93Var2;
                i93Var2.c = obj;
                i93Var2.b = str;
                break;
        }
    }

    public void x(String str, boolean z) {
        y(String.valueOf(z), str);
    }

    public void y(Object obj, String str) {
        i93 i93Var = new i93(23);
        ((i93) this.d).d = i93Var;
        this.d = i93Var;
        i93Var.c = obj;
        i93Var.b = str;
    }

    public void z(double d, float f) {
        int length = ((float[]) this.b).length + 1;
        int iBinarySearch = Arrays.binarySearch((double[]) this.c, d);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.c = Arrays.copyOf((double[]) this.c, length);
        this.b = Arrays.copyOf((float[]) this.b, length);
        this.d = new double[length];
        double[] dArr = (double[]) this.c;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        ((double[]) this.c)[iBinarySearch] = d;
        ((float[]) this.b)[iBinarySearch] = f;
    }

    private final void T() {
    }

    private final void U() {
    }

    @Override // defpackage.hy4
    public void l() {
    }

    public /* synthetic */ i93(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ i93(Object obj, Object obj2, Object obj3, boolean z, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public i93(Context context, tra traVar, q qVar) {
        this.a = 21;
        context.getClass();
        traVar.getClass();
        this.b = context;
        this.c = traVar;
        this.d = qVar;
    }

    public i93(InstallInfoProvider installInfoProvider, Context context) {
        this.a = 12;
        context.getClass();
        this.d = installInfoProvider;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.b = applicationContext;
        InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(applicationContext).build();
        installReferrerClientBuild.getClass();
        this.c = installReferrerClientBuild;
    }

    public i93(Context context, File file, File file2) {
        this.a = 4;
        context.getClass();
        file.getClass();
        this.b = file;
        this.c = file2;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.d = applicationContext;
    }

    public i93(List list) {
        this.a = 16;
        this.d = list;
        this.b = new ArrayList(list.size());
        this.c = new ArrayList(list.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((ArrayList) this.b).add(new kh9((List) ((b86) list.get(i2)).b.b));
            ((ArrayList) this.c).add(((b86) list.get(i2)).c.c());
        }
    }

    public i93(jh2 jh2Var) {
        this.a = 15;
        this.b = jh2Var;
    }

    public i93(String str, HashMap map) {
        this.a = 7;
        this.b = str;
        this.c = map;
        this.d = new HashMap();
    }

    public i93(o86 o86Var, View view) {
        Object p86Var;
        this.a = 17;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            p86Var = new r86();
        } else {
            p86Var = i2 >= 33 ? new p86() : null;
        }
        this.b = p86Var;
        this.c = o86Var;
        this.d = view;
    }

    public /* synthetic */ i93(int i2) {
        this.a = i2;
    }

    public i93(String str, int i2) {
        this.a = i2;
        switch (i2) {
            case 24:
                i93 i93Var = new i93(22);
                this.c = i93Var;
                this.d = i93Var;
                this.b = str;
                break;
            case 25:
                i93 i93Var2 = new i93(23);
                this.c = i93Var2;
                this.d = i93Var2;
                this.b = str;
                break;
            default:
                i93 i93Var3 = new i93(19);
                this.c = i93Var3;
                this.d = i93Var3;
                this.b = str;
                break;
        }
    }

    public i93(t1 t1Var, ArrayList arrayList, a36 a36Var) {
        this.a = 9;
        in7.q(a36Var, "Argument must not be null");
        this.c = a36Var;
        in7.q(arrayList, "Argument must not be null");
        this.d = arrayList;
        this.b = new gz6(t1Var, a36Var);
    }

    public i93(ParcelFileDescriptor parcelFileDescriptor, ArrayList arrayList, a36 a36Var) {
        this.a = 10;
        in7.q(a36Var, "Argument must not be null");
        this.b = a36Var;
        in7.q(arrayList, "Argument must not be null");
        this.c = arrayList;
        this.d = new com.bumptech.glide.load.data.a(parcelFileDescriptor);
    }

    public i93(c cVar, com.bumptech.glide.request.a aVar, m93 m93Var) {
        this.a = 0;
        this.d = cVar;
        this.c = aVar;
        this.b = m93Var;
    }

    public i93(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.a = 6;
        this.c = arrayDeque;
        this.b = bufferedReader;
    }
}
