package defpackage;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.RemoteException;
import android.os.Trace;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.Menu;
import android.view.MenuItem;
import android.view.Surface;
import android.view.ViewGroup;
import android.widget.AbsSeekBar;
import android.widget.ImageView;
import com.applovin.shadow.okio.Utf8;
import com.bumptech.glide.load.EncodeStrategy;
import com.facebook.imageutils.BitmapUtil;
import com.google.android.datatransport.cct.internal.ComplianceData$ProductIdOrigin;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo$MobileSubtype;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo$NetworkType;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.internal.measurement.zzdw;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.ads.networks.adaptiverendering.a;
import io.bidmachine.nativead.tasks.c;
import io.bidmachine.util.SystemComponent;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.serialization.KSerializer;
import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class pz implements tc, w5, yec, tz2, pb6, mw8, rn4, xk7, SuccessContinuation {
    public static kub e;
    public Object a;
    public Object b;
    public static final int[] c = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final Object d = new Object();
    public static final String[] f = {"IABConsent_SubjectToGDPR", "IABTCF_gdprApplies", "IABConsent_ConsentString", AndroidTcfDataSource.TCF_TCSTRING_KEY, "IABUSPrivacy_String", "IABGPP_HDR_GppString", "IABGPP_GppSID"};

    public pz(int i2) {
        switch (i2) {
            case 20:
                Handler handler = new Handler(Looper.getMainLooper());
                this.b = handler;
                this.a = new ny0(handler, 0);
                break;
            case 28:
                this.a = new ArrayList();
                break;
            default:
                this.a = new r6c(this);
                break;
        }
    }

    public static void L(Appendable appendable, int i2) throws IOException {
        while (true) {
            i2--;
            if (i2 < 0) {
                return;
            } else {
                appendable.append(Utf8.REPLACEMENT_CHARACTER);
            }
        }
    }

    public static Task M(Context context, Intent intent, boolean z) {
        kub kubVar;
        synchronized (d) {
            try {
                if (e == null) {
                    e = new kub(context);
                }
                kubVar = e;
            } catch (Throwable th) {
                throw th;
            }
        }
        int i2 = 1;
        if (!z) {
            return kubVar.b(intent).continueWith(new sx(i2), new m53(22));
        }
        if (ve9.F().M(context)) {
            synchronized (jr0.p) {
                try {
                    jr0.f(context);
                    boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                    if (!booleanExtra) {
                        jr0.q.a();
                    }
                    kubVar.b(intent).addOnCompleteListener(new eya(intent, 7));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            kubVar.b(intent);
        }
        return Tasks.forResult(-1);
    }

    public static boolean V(String str, CharSequence charSequence, int i2) {
        int length = str.length();
        if (charSequence.length() - i2 < length) {
            return false;
        }
        for (int i3 = 0; i3 < length; i3++) {
            if (charSequence.charAt(i2 + i3) != str.charAt(i3)) {
                return false;
            }
        }
        return true;
    }

    public static boolean W(String str, CharSequence charSequence, int i2) {
        char upperCase;
        char upperCase2;
        int length = str.length();
        if (charSequence.length() - i2 < length) {
            return false;
        }
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = charSequence.charAt(i2 + i3);
            char cCharAt2 = str.charAt(i3);
            if (cCharAt != cCharAt2 && (upperCase = Character.toUpperCase(cCharAt)) != (upperCase2 = Character.toUpperCase(cCharAt2)) && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean c0(Object obj) {
        if (obj instanceof r45) {
            return ((obj instanceof t22) && ((t22) obj).b == null) ? false : true;
        }
        return false;
    }

    public static boolean q(pz pzVar, jz0 jz0Var) {
        synchronized (pzVar) {
            try {
                String strD = jz0Var.d();
                boolean zContainsKey = ((HashMap) pzVar.a).containsKey(strD);
                HashMap map = (HashMap) pzVar.a;
                if (!zContainsKey) {
                    map.put(strD, null);
                    synchronized (jz0Var.e) {
                        jz0Var.n = pzVar;
                    }
                    if (vib.a) {
                        vib.a("new request, sending to network %s", strD);
                    }
                    return false;
                }
                List arrayList = (List) map.get(strD);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                jz0Var.a("waiting-for-response");
                arrayList.add(jz0Var);
                ((HashMap) pzVar.a).put(strD, arrayList);
                if (vib.a) {
                    vib.a("Request for cacheKey=%s is in flight, putting on hold.", strD);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.tc
    public void A(Object obj, ps0 ps0Var) {
        Object obj2 = (tra) this.a;
        ((AdProcessCallback) ((ve) obj2).b).onBrokenCreativeEvent(a.b(ps0Var));
    }

    public void B(DateTimeFieldType dateTimeFieldType, int i2) {
        if (dateTimeFieldType == null) {
            zg0.p("Field type must not be null");
        } else if (i2 > 0) {
            v(new u22(dateTimeFieldType, i2, false, i2));
        } else {
            zg0.p(dv9.h("Illegal number of digits: ", i2));
        }
    }

    public void C(DateTimeFieldType dateTimeFieldType, int i2, int i3) {
        if (dateTimeFieldType == null) {
            zg0.p("Field type must not be null");
            return;
        }
        if (i3 < i2) {
            i3 = i2;
        }
        if (i2 < 0 || i3 <= 0) {
            gx8.c();
        } else {
            v(new v22(dateTimeFieldType, i2, i3));
        }
    }

    public void D(char c2) {
        v(new s22(c2));
    }

    public void E(String str) {
        int length = str.length();
        if (length != 0) {
            if (length != 1) {
                v(new z22(str));
            } else {
                v(new s22(str.charAt(0)));
            }
        }
    }

    @Override // defpackage.tc
    public void F(Object obj) {
        tra traVar = (tra) this.a;
        if (((c44) obj).b.f.o.get()) {
            ((AdProcessCallback) ((d44) traVar).b).processFinished();
        }
        ((AdProcessCallback) ((d44) traVar).b).processClosed();
    }

    public void G(s45 s45Var) {
        if (s45Var != null) {
            t(null, new w22(new r45[]{s45Var, null}));
        } else {
            zg0.p("No parser supplied");
        }
    }

    @Override // defpackage.tc
    public void H(Object obj, m5 m5Var, eb3 eb3Var) {
        m5Var.getClass();
        Object obj2 = (tra) this.a;
        eb0 eb0Var = eb3Var != null ? new eb0(108, eb3Var.a) : null;
        ve veVar = (ve) obj2;
        veVar.getClass();
        ((AdProcessCallback) veVar.b).onNetworkViewabilityEvent(m5Var, eb0Var);
    }

    public void I(DateTimeFieldType dateTimeFieldType, int i2, int i3) {
        if (dateTimeFieldType == null) {
            zg0.p("Field type must not be null");
            return;
        }
        if (i3 < i2) {
            i3 = i2;
        }
        if (i2 < 0 || i3 <= 0) {
            gx8.c();
        } else if (i2 <= 1) {
            v(new e32(dateTimeFieldType, i3, true));
        } else {
            v(new y22(dateTimeFieldType, i3, true, i2));
        }
    }

    @Override // defpackage.tc
    public void J(Object obj, eb3 eb3Var) {
        eb3Var.getClass();
        Object obj2 = (tra) this.a;
        eb0 eb0Var = eb0.p;
        eb0Var.getClass();
        eb0 eb0VarA = a.a(eb3Var, eb0Var);
        ve veVar = (ve) obj2;
        veVar.getClass();
        ((AdProcessCallback) veVar.b).processLoadFail(eb0VarA);
    }

    public void K(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType != null) {
            v(new a32(dateTimeFieldType, false));
        } else {
            zg0.p("Field type must not be null");
        }
    }

    @Override // defpackage.tz2
    public void N(c cVar) {
        cVar.getClass();
        io.bidmachine.nativead.a aVar = (io.bidmachine.nativead.a) this.a;
        aVar.g.remove(cVar);
        aVar.b();
    }

    public u60 O() {
        String str = ((ArrayList) this.a) == null ? " events" : "";
        if (str.isEmpty()) {
            return new u60((ArrayList) this.a, (byte[]) this.b);
        }
        j2b.h("Missing required properties:".concat(str));
        return null;
    }

    public y60 P() {
        return new y60((a90) this.a, (ComplianceData$ProductIdOrigin) this.b);
    }

    public h70 Q() {
        List list = (List) this.a;
        if (list != null) {
            return new h70(list, (String) this.b);
        }
        j2b.h("Missing required properties: files");
        return null;
    }

    public k90 R() {
        return new k90((NetworkConnectionInfo$NetworkType) this.a, (NetworkConnectionInfo$MobileSubtype) this.b);
    }

    public boolean S(int i2) {
        return ((zp3) this.a).a.get(i2);
    }

    @Override // defpackage.pb6
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public e10 d(p52 p52Var) throws Exception {
        MediaCodec mediaCodecCreateByCodecName;
        String str = ((yb6) p52Var.c).a;
        e10 e10Var = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                e10 e10Var2 = new e10(mediaCodecCreateByCodecName, (HandlerThread) ((d10) this.a).get(), new h10(mediaCodecCreateByCodecName, (HandlerThread) ((d10) this.b).get()), (x26) p52Var.f);
                try {
                    Trace.endSection();
                    Surface surface = (Surface) p52Var.d;
                    e10.a(e10Var2, (MediaFormat) p52Var.a, surface, (MediaCrypto) p52Var.e, (surface == null && ((yb6) p52Var.c).f4618h && jya.a >= 35) ? 8 : 0);
                    return e10Var2;
                } catch (Exception e2) {
                    e = e2;
                    e10Var = e10Var2;
                    if (e10Var != null) {
                        e10Var.release();
                    } else if (mediaCodecCreateByCodecName != null) {
                        mediaCodecCreateByCodecName.release();
                    }
                    throw e;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e4) {
            e = e4;
            mediaCodecCreateByCodecName = null;
        }
    }

    public u62 U(int i2, int i3, Bitmap.Config config) {
        config.getClass();
        int sizeInByteForBitmap = BitmapUtil.getSizeInByteForBitmap(i2, i3, config);
        ln0 ln0Var = (ln0) this.a;
        Bitmap bitmap = (Bitmap) ln0Var.get(sizeInByteForBitmap);
        if (bitmap.getAllocationByteCount() < BitmapUtil.getPixelSizeForBitmapConfig(config) * i2 * i3) {
            j2b.h("Check failed.");
            return null;
        }
        bitmap.reconfigure(i2, i3, config);
        u62 u62VarZ = u62.Z(bitmap, ln0Var, (wt9) ((opb) this.b).b);
        u62VarZ.getClass();
        return u62VarZ;
    }

    public void X(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.size();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            pz2 pz2Var = (pz2) it.next();
            if (!pz2Var.m) {
                pz2Var.o.c(pz2Var, EndCause.CANCELED, null);
                it.remove();
            }
        }
        ((Handler) this.b).post(new c6(arrayList, 8));
    }

    public d01 Y() {
        return ((f01) this.b).a.c;
    }

    public Object Z() {
        ArrayList arrayList = (ArrayList) this.a;
        Object t22Var = this.b;
        if (t22Var == null) {
            if (arrayList.size() == 2) {
                Object obj = arrayList.get(0);
                Object obj2 = arrayList.get(1);
                if (obj == null) {
                    t22Var = obj2;
                } else if (obj == obj2 || obj2 == null) {
                    t22Var = obj;
                }
            }
            if (t22Var == null) {
                t22Var = new t22(arrayList);
            }
            this.b = t22Var;
        }
        return t22Var;
    }

    @Override // defpackage.rn4
    public void a() {
        fh1.b((ag1) this.b, (ImageView) this.a);
    }

    public long a0() {
        return ((f01) this.b).a.d;
    }

    @Override // defpackage.rn4
    public void b() {
        fh1.e((ImageView) this.a);
    }

    public void b0(Bundle bundle, String str, String str2, long j) {
        try {
            ((zzdw) this.a).zza(str, str2, bundle, j);
        } catch (RemoteException e2) {
            oec oecVar = ((AppMeasurementDynamiteService) this.b).a;
            if (oecVar != null) {
                odc odcVar = oecVar.f3800i;
                oec.e(odcVar);
                odcVar.j.b("Event interceptor threw exception", e2);
            }
        }
    }

    @Override // defpackage.xk7
    public Object c(KClass kClass, ArrayList arrayList) {
        Object objH;
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b;
        Class clsH = rv.H(kClass);
        Object wk7Var = concurrentHashMap.get(clsH);
        if (wk7Var == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(clsH, (wk7Var = new wk7()))) != null) {
            wk7Var = objPutIfAbsent;
        }
        wk7 wk7Var2 = (wk7) wk7Var;
        ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList2.add(new hl5((KType) obj));
        }
        ConcurrentHashMap concurrentHashMap2 = wk7Var2.a;
        Object obj2 = concurrentHashMap2.get(arrayList2);
        if (obj2 == null) {
            try {
                px8 px8Var = Result.Companion;
                objH = Result.m806constructorimpl((KSerializer) ((Function2) this.a).invoke(kClass, arrayList));
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Result resultM805boximpl = Result.m805boximpl(objH);
            Object objPutIfAbsent2 = concurrentHashMap2.putIfAbsent(arrayList2, resultM805boximpl);
            obj2 = objPutIfAbsent2 == null ? resultM805boximpl : objPutIfAbsent2;
        }
        obj2.getClass();
        return ((Result) obj2).getValue();
    }

    public void d0(AttributeSet attributeSet, int i2) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.a;
        jw jwVarQ = jw.q(absSeekBar.getContext(), attributeSet, c, i2);
        Drawable drawableI = jwVarQ.i(0);
        if (drawableI != null) {
            if (drawableI instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) drawableI;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i3 = 0; i3 < numberOfFrames; i3++) {
                    Drawable drawableP0 = p0(animationDrawable.getFrame(i3), true);
                    drawableP0.setLevel(10000);
                    animationDrawable2.addFrame(drawableP0, animationDrawable.getDuration(i3));
                }
                animationDrawable2.setLevel(10000);
                drawableI = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(drawableI);
        }
        Drawable drawableI2 = jwVarQ.i(1);
        if (drawableI2 != null) {
            absSeekBar.setProgressDrawable(p0(drawableI2, false));
        }
        jwVarQ.r();
    }

    @Override // defpackage.w5
    public boolean e(x5 x5Var, MenuItem menuItem) {
        return ((w5) this.a).e(x5Var, menuItem);
    }

    public synchronized void e0(jz0 jz0Var) {
        try {
            String strD = jz0Var.d();
            List list = (List) ((HashMap) this.a).remove(strD);
            if (list != null && !list.isEmpty()) {
                if (vib.a) {
                    vib.c("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(list.size()), strD);
                }
                jz0 jz0Var2 = (jz0) list.remove(0);
                ((HashMap) this.a).put(strD, list);
                synchronized (jz0Var2.e) {
                    jz0Var2.n = this;
                }
                try {
                    ((mx0) this.b).b.put(jz0Var2);
                } catch (InterruptedException e2) {
                    vib.b("Couldn't add request to queue. %s", e2.toString());
                    Thread.currentThread().interrupt();
                    mx0 mx0Var = (mx0) this.b;
                    mx0Var.e = true;
                    mx0Var.interrupt();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.w5
    public void f(x5 x5Var) {
        ((w5) this.a).f(x5Var);
        du duVar = (du) this.b;
        if (duVar.w != null) {
            duVar.l.getDecorView().removeCallbacks(duVar.x);
        }
        if (duVar.v != null) {
            hdb hdbVar = duVar.y;
            if (hdbVar != null) {
                hdbVar.b();
            }
            hdb hdbVarA = d7b.a(duVar.v);
            hdbVarA.a(0.0f);
            duVar.y = hdbVarA;
            hdbVarA.d(new ut(this, 2));
        }
        duVar.n.onSupportActionModeFinished(duVar.u);
        duVar.u = null;
        ViewGroup viewGroup = duVar.A;
        WeakHashMap weakHashMap = d7b.a;
        p6b.c(viewGroup);
        duVar.J();
    }

    public Task f0(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.a;
        sx sxVar = (sx) this.b;
        boolean z = PlatformVersion.isAtLeastO() && context.getApplicationInfo().targetSdkVersion >= 26;
        boolean z2 = (intent.getFlags() & 268435456) != 0;
        return (!z || z2) ? Tasks.call(sxVar, new ll(3, context, intent)).continueWithTask(sxVar, new fb2(context, intent, z2)) : M(context, intent, z2);
    }

    @Override // defpackage.mw8
    public EncodeStrategy g(ih7 ih7Var) {
        return EncodeStrategy.TRANSFORMED;
    }

    public void g0(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // defpackage.tc
    public void h(Object obj, eb3 eb3Var) {
        eb3Var.getClass();
        Object obj2 = (tra) this.a;
        eb0 eb0Var = eb0.q;
        eb0Var.getClass();
        eb0 eb0VarA = a.a(eb3Var, eb0Var);
        ve veVar = (ve) obj2;
        veVar.getClass();
        ((AdProcessCallback) veVar.b).processShowFail(eb0VarA);
    }

    public void h0(byte[] bArr) {
        this.b = bArr;
    }

    @Override // defpackage.tc
    public void i(Object obj) {
        throw null;
    }

    public void i0(List list) {
        if (list != null) {
            this.a = list;
        } else {
            j2b.o("Null files");
        }
    }

    @Override // defpackage.tz2
    public void j(c cVar, Uri uri) {
        cVar.getClass();
        uri.getClass();
        io.bidmachine.nativead.a aVar = (io.bidmachine.nativead.a) this.a;
        aVar.e.m = uri;
        io.bidmachine.nativead.a.a(aVar, (Context) this.b, uri);
        aVar.g.remove(cVar);
        aVar.b();
    }

    public void j0(NetworkConnectionInfo$MobileSubtype networkConnectionInfo$MobileSubtype) {
        this.b = networkConnectionInfo$MobileSubtype;
    }

    @Override // defpackage.tc
    public void k(Object obj) {
        throw null;
    }

    public void k0(NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType) {
        this.a = networkConnectionInfo$NetworkType;
    }

    @Override // defpackage.tc
    public void l(Object obj) {
        throw null;
    }

    public void l0(String str) {
        this.b = str;
    }

    public void m(SharedPreferences sharedPreferences, String str) {
        Integer numValueOf;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.getClass();
        switch (str) {
            case "IABTCF_gdprApplies":
                gf8.F(sharedPreferences, "IABTCF_gdprApplies", -1);
                break;
            case "IABGPP_GppSID":
                String strH = gf8.H(sharedPreferences, "IABGPP_GppSID");
                if (TextUtils.isEmpty(strH)) {
                    this.b = null;
                    break;
                } else {
                    try {
                        String[] strArrSplit = strH.split("_");
                        if (strArrSplit.length == 0) {
                            this.b = null;
                            break;
                        } else {
                            this.b = new ArrayList();
                            for (String str2 : strArrSplit) {
                                Handler handler = rya.a;
                                if (TextUtils.isEmpty(str2)) {
                                    numValueOf = null;
                                } else {
                                    try {
                                        numValueOf = Integer.valueOf(Integer.parseInt(str2));
                                        break;
                                    } catch (Throwable unused) {
                                        numValueOf = null;
                                    }
                                }
                                if (numValueOf != null) {
                                    ((ArrayList) this.b).add(numValueOf);
                                }
                            }
                            break;
                        }
                    } catch (Throwable th) {
                        az5.i(th);
                        this.b = null;
                        return;
                    }
                }
                break;
            case "IABUSPrivacy_String":
                gf8.H(sharedPreferences, "IABUSPrivacy_String");
                break;
            case "IABConsent_ConsentString":
                gf8.H(sharedPreferences, "IABConsent_ConsentString");
                break;
            case "IABTCF_TCString":
                gf8.H(sharedPreferences, AndroidTcfDataSource.TCF_TCSTRING_KEY);
                break;
            case "IABConsent_SubjectToGDPR":
                String strH2 = gf8.H(sharedPreferences, "IABConsent_SubjectToGDPR");
                if (strH2 != null) {
                    strH2.equals("1");
                    break;
                }
                break;
            case "IABGPP_HDR_GppString":
                gf8.H(sharedPreferences, "IABGPP_HDR_GppString");
                break;
        }
    }

    public void m0(a90 a90Var) {
        this.a = a90Var;
    }

    @Override // defpackage.w5
    public boolean n(x5 x5Var, Menu menu) {
        return ((w5) this.a).n(x5Var, menu);
    }

    public void n0(ComplianceData$ProductIdOrigin complianceData$ProductIdOrigin) {
        this.b = complianceData$ProductIdOrigin;
    }

    @Override // defpackage.u83
    public boolean o(Object obj, File file, ih7 ih7Var) {
        return ((ym0) this.b).o(new nn0((mn0) this.a, ((BitmapDrawable) ((fw8) obj).get()).getBitmap()), file, ih7Var);
    }

    public void o0(long j) {
        ((f01) this.b).a.d = j;
    }

    @Override // defpackage.tc
    public void onAdExpired(Object obj) {
        ((ve) ((tra) this.a)).y();
    }

    @Override // defpackage.tc
    public void onAdLoaded(Object obj) {
        ((AdProcessCallback) ((d44) ((tra) this.a)).b).processLoadSuccess();
    }

    @Override // defpackage.rn4
    public void onError(Throwable th) {
        ag1 ag1Var = (ag1) this.b;
        yz0.q("loadImage onError ", ag1Var.d, " e:", th != null ? th.getMessage() : null, "RS_COMIC");
        fh1.b(ag1Var, (ImageView) this.a);
    }

    @Override // defpackage.rn4
    public void onSuccess() {
        fh1.b((ag1) this.b, (ImageView) this.a);
    }

    @Override // defpackage.w5
    public boolean p(x5 x5Var, Menu menu) {
        ViewGroup viewGroup = ((du) this.b).A;
        WeakHashMap weakHashMap = d7b.a;
        p6b.c(viewGroup);
        return ((w5) this.a).p(x5Var, menu);
    }

    public Drawable p0(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.b) == null) {
                this.b = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            int id = layerDrawable.getId(i2);
            drawableArr[i2] = p0(layerDrawable.getDrawable(i2), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i3 = 0; i3 < numberOfLayers; i3++) {
            layerDrawable2.setId(i3, layerDrawable.getId(i3));
            layerDrawable2.setLayerGravity(i3, layerDrawable.getLayerGravity(i3));
            layerDrawable2.setLayerWidth(i3, layerDrawable.getLayerWidth(i3));
            layerDrawable2.setLayerHeight(i3, layerDrawable.getLayerHeight(i3));
            layerDrawable2.setLayerInsetLeft(i3, layerDrawable.getLayerInsetLeft(i3));
            layerDrawable2.setLayerInsetRight(i3, layerDrawable.getLayerInsetRight(i3));
            layerDrawable2.setLayerInsetTop(i3, layerDrawable.getLayerInsetTop(i3));
            layerDrawable2.setLayerInsetBottom(i3, layerDrawable.getLayerInsetBottom(i3));
            layerDrawable2.setLayerInsetStart(i3, layerDrawable.getLayerInsetStart(i3));
            layerDrawable2.setLayerInsetEnd(i3, layerDrawable.getLayerInsetEnd(i3));
        }
        return layerDrawable2;
    }

    public r22 q0() {
        Object objZ = Z();
        t45 t45Var = (!(objZ instanceof t45) || ((objZ instanceof t22) && ((t22) objZ).a == null)) ? null : (t45) objZ;
        r45 r45Var = c0(objZ) ? (r45) objZ : null;
        if (t45Var != null || r45Var != null) {
            return new r22(t45Var, r45Var);
        }
        zg0.v("Both printing and parsing not supported");
        return null;
    }

    public void r(r22 r22Var) {
        if (r22Var != null) {
            t(r22Var.a, r22Var.b);
        } else {
            zg0.p("No formatter supplied");
        }
    }

    public s45 r0() {
        Object objZ = Z();
        if (c0(objZ)) {
            return s45.a((r45) objZ);
        }
        zg0.v("Parsing is not supported");
        return null;
    }

    public void s(s45[] s45VarArr) {
        r45 i32Var;
        int length = s45VarArr.length;
        int i2 = 0;
        if (length == 1) {
            s45 s45Var = s45VarArr[0];
            if (s45Var != null) {
                t(null, s45Var);
                return;
            } else {
                zg0.p("No parser supplied");
                return;
            }
        }
        r45[] r45VarArr = new r45[length];
        while (i2 < length - 1) {
            s45 s45Var2 = s45VarArr[i2];
            if (s45Var2 == null) {
                i32Var = s45Var2 == null ? null : new i32(s45Var2);
            }
            i32Var = s45Var2;
            r45VarArr[i2] = i32Var;
            if (i32Var == null) {
                zg0.p("Incomplete parser array");
                return;
            }
            i2++;
        }
        s45 s45Var3 = s45VarArr[i2];
        r45 i32Var2 = s45Var3;
        if (s45Var3 == null) {
            i32Var2 = s45Var3 == null ? null : new i32(s45Var3);
        }
        r45VarArr[i2] = i32Var2;
        t(null, new w22(r45VarArr));
    }

    public cha s0(int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = (int[]) this.a;
            if (i3 >= iArr.length) {
                te6.b0("BaseMediaChunkOutput", "Unmatched track of type: " + i2);
                return new yn2();
            }
            if (i2 == iArr[i3]) {
                return ((u49[]) this.b)[i3];
            }
            i3++;
        }
    }

    public void t(t45 t45Var, r45 r45Var) {
        this.b = null;
        ArrayList arrayList = (ArrayList) this.a;
        arrayList.add(t45Var);
        arrayList.add(r45Var);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        boolean zBooleanValue = bool.booleanValue();
        com.google.firebase.crashlytics.internal.common.a aVar = (com.google.firebase.crashlytics.internal.common.a) this.b;
        if (zBooleanValue) {
            boolean zBooleanValue2 = bool.booleanValue();
            ir irVar = aVar.b;
            if (zBooleanValue2) {
                ((TaskCompletionSource) irVar.g).trySetResult(null);
                return ((Task) this.a).onSuccessTask(aVar.e.a, new oz6(this, 17));
            }
            irVar.getClass();
            j2b.h("An invalid data collection token was used.");
            return null;
        }
        Iterator it = em3.k(((File) aVar.g.c).listFiles(com.google.firebase.crashlytics.internal.common.a.s)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        em3 em3Var = ((gv1) aVar.m.b).b;
        gv1.a(em3.k(((File) em3Var.e).listFiles()));
        gv1.a(em3.k(((File) em3Var.f).listFiles()));
        gv1.a(em3.k(((File) em3Var.g).listFiles()));
        aVar.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override // defpackage.tc
    public void u(Object obj, h78 h78Var) {
        WeakReference weakReference = io.bidmachine.rendering.view.a.c;
        Context contextC = rya.c((Context) this.b, null);
        contextC.getClass();
        yzb.K(contextC, h78Var);
    }

    public void v(Object obj) {
        this.b = null;
        ArrayList arrayList = (ArrayList) this.a;
        arrayList.add(obj);
        arrayList.add(obj);
    }

    public void w(int i2) {
        y(DateTimeFieldType.dayOfMonth(), i2, 2);
    }

    public void x(int i2) {
        y(DateTimeFieldType.dayOfWeek(), i2, 1);
    }

    public void y(DateTimeFieldType dateTimeFieldType, int i2, int i3) {
        if (dateTimeFieldType == null) {
            zg0.p("Field type must not be null");
            return;
        }
        if (i3 < i2) {
            i3 = i2;
        }
        if (i2 < 0 || i3 <= 0) {
            gx8.c();
        } else if (i2 <= 1) {
            v(new e32(dateTimeFieldType, i3, false));
        } else {
            v(new y22(dateTimeFieldType, i3, false, i2));
        }
    }

    @Override // defpackage.tc
    public void z(Object obj, SystemComponent systemComponent, a91 a91Var) {
        ((AdProcessCallback) ((ve) ((tra) this.a)).b).processClicked(systemComponent, a91Var);
    }

    public /* synthetic */ pz(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public /* synthetic */ pz(Object obj, Object obj2, boolean z) {
        this.b = obj;
        this.a = obj2;
    }

    public /* synthetic */ pz(Object obj) {
        this.a = obj;
    }

    public pz(Context context) {
        this.a = context;
        this.b = new sx(1);
    }

    public pz(Function2 function2) {
        this.a = function2;
        this.b = new ConcurrentHashMap();
    }
}
