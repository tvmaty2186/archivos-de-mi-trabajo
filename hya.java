package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.runtime.d;
import androidx.compose.runtime.i;
import com.cms.ad.sdk.report.ReportManager;
import com.crazymaple.apm.transport.c;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.google.protobuf.ByteString;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.hall.bean.HallActorRankBean;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookSeries;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallRankDetail;
import com.newleaf.app.android.victor.hall.bean.PreferenceEntryInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.HallItemChange;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import io.bidmachine.media3.common.ParserException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.zip.Inflater;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class hya {
    public static volatile Handler c = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f2976i = true;
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final char[] b = new char[64];
    public static final int[] d = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    public static final int[] e = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    public static final bx2 f = new bx2();
    public static final KSerializer[] g = new KSerializer[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a4a f2975h = new a4a(0);

    public static int A(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getRowBytes() * bitmap.getHeight();
            }
        }
        StringBuilder sb = new StringBuilder("Cannot obtain size for recycled Bitmap: ");
        sb.append(bitmap);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = bitmap.getConfig();
        sb.append("[");
        sb.append(width);
        sb.append("x");
        sb.append(height);
        sb.append("] ");
        sb.append(config);
        throw new IllegalStateException(sb.toString());
    }

    public static int B(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i2 = fya.a[config.ordinal()];
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (i2 != 2 && i2 != 3) {
                return i2 != 4 ? 4 : 8;
            }
        }
        return i3;
    }

    public static final an6 D(CoroutineContext coroutineContext) {
        an6 an6Var = (an6) coroutineContext.get(ds8.f);
        if (an6Var != null) {
            return an6Var;
        }
        j2b.h("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
        return null;
    }

    public static final ArrayList E(px0 px0Var) {
        px0Var.getClass();
        try {
            if (!(px0Var instanceof tp6)) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(px0Var.b() ? px0Var.a() : j0(px0Var));
                return arrayList;
            }
            ArrayList arrayList2 = ((tp6) px0Var).a;
            ArrayList arrayList3 = new ArrayList(arrayList2.size());
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                Object obj = arrayList2.get(i2);
                obj.getClass();
                arrayList3.add(j0((px0) obj));
            }
            return arrayList3;
        } catch (UnsupportedEncodingException e2) {
            kd4.k(e2);
            return null;
        }
    }

    public static int F(b31 b31Var) throws ParserException {
        int i2 = b31Var.i(4);
        if (i2 == 15) {
            if (b31Var.b() >= 24) {
                return b31Var.i(24);
            }
            throw ParserException.createForMalformedContainer("AAC header insufficient data", null);
        }
        if (i2 < 13) {
            return d[i2];
        }
        throw ParserException.createForMalformedContainer("AAC header wrong Sampling Frequency Index", null);
    }

    public static ArrayList G(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static File H(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i2 = 0; i2 < 100; i2++) {
            File file = new File(cacheDir, str + i2);
            try {
                if (file.createNewFile()) {
                    return file;
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static Handler I() {
        if (c == null) {
            synchronized (hya.class) {
                try {
                    if (c == null) {
                        c = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public static final ya1 L(xab xabVar) {
        ya1 ya1Var;
        CoroutineContext coroutineContext;
        xabVar.getClass();
        synchronized (f2975h) {
            ya1Var = (ya1) xabVar.c("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (ya1Var == null) {
                try {
                    try {
                        pa2 pa2Var = ow2.a;
                        coroutineContext = b46.a.e;
                    } catch (NotImplementedError unused) {
                        coroutineContext = EmptyCoroutineContext.INSTANCE;
                    }
                } catch (IllegalStateException unused2) {
                    coroutineContext = EmptyCoroutineContext.INSTANCE;
                }
                ya1 ya1Var2 = new ya1(coroutineContext.plus(rv.b()));
                xabVar.a("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", ya1Var2);
                ya1Var = ya1Var2;
            }
        }
        return ya1Var;
    }

    public static final tp8 N(ObservableListMultiTypeAdapter observableListMultiTypeAdapter, Pair... pairArr) {
        tp8 tp8Var = new tp8();
        for (Pair pair : pairArr) {
            Class<?> cls = (Class) pair.component1();
            int iIntValue = ((Number) pair.component2()).intValue();
            int iFirstIndexOf = observableListMultiTypeAdapter.getTypes().firstIndexOf(cls);
            if (iFirstIndexOf >= 0) {
                tp8Var.c(iFirstIndexOf, iIntValue);
            }
        }
        return tp8Var;
    }

    public static final tp8 O(Pair... pairArr) {
        tp8 tp8Var = new tp8();
        for (Pair pair : pairArr) {
            tp8Var.c(((Number) pair.component1()).intValue(), ((Number) pair.component2()).intValue());
        }
        return tp8Var;
    }

    public static int P(int i2, int i3) {
        return (i3 * 31) + i2;
    }

    public static int Q(int i2, Object obj) {
        return P(obj == null ? 0 : obj.hashCode(), i2);
    }

    public static dx2 R(long j, qda qdaVar, CoroutineContext coroutineContext) {
        return w72.a.c(j, qdaVar, coroutineContext);
    }

    public static boolean T() {
        return !(Looper.myLooper() == Looper.getMainLooper());
    }

    public static boolean U(int i2, int i3) {
        if (i2 > 0 || i2 == Integer.MIN_VALUE) {
            return i3 > 0 || i3 == Integer.MIN_VALUE;
        }
        return false;
    }

    public static MappedByteBuffer V(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        } catch (IOException unused) {
        }
    }

    public static List W(on9 on9Var, int i2, on9 on9Var2, boolean z, boolean z2, boolean z3) {
        List list;
        boolean z4;
        ek ekVarG;
        int iQ = on9Var.q(i2);
        int i3 = i2 + iQ;
        int iF = on9Var.f(on9Var.p(i2), on9Var.b);
        int iF2 = on9Var.f(on9Var.p(i3), on9Var.b);
        int i4 = iF2 - iF;
        boolean z5 = i2 >= 0 && (on9Var.b[(on9Var.p(i2) * 5) + 1] & 201326592) != 0;
        on9Var2.r(iQ);
        on9Var2.s(i4, on9Var2.s);
        if (on9Var.g < i3) {
            on9Var.u(i3);
        }
        if (on9Var.k < iF2) {
            on9Var.v(iF2, i3);
        }
        int[] iArr = on9Var2.b;
        int i5 = on9Var2.s;
        int i6 = i5 * 5;
        lz.f(i6, i2 * 5, i3 * 5, on9Var.b, iArr);
        Object[] objArr = on9Var2.c;
        int i7 = on9Var2.f3824i;
        lz.g(on9Var.c, i7, objArr, iF, iF2);
        int i8 = on9Var2.u;
        iArr[i6 + 2] = i8;
        int i9 = i5 - i2;
        int i10 = i5 + iQ;
        int iF3 = i7 - on9Var2.f(i5, iArr);
        int i11 = on9Var2.m;
        int i12 = on9Var2.l;
        int length = objArr.length;
        boolean z6 = z5;
        int i13 = i11;
        int i14 = i5;
        while (i14 < i10) {
            if (i14 != i5) {
                int i15 = (i14 * 5) + 2;
                iArr[i15] = iArr[i15] + i9;
            }
            int i16 = i9;
            iArr[(i14 * 5) + 4] = on9.h(on9Var2.f(i14, iArr) + iF3, i13 < i14 ? 0 : on9Var2.k, i12, length);
            if (i14 == i13) {
                i13++;
            }
            i14++;
            i10 = i10;
            i9 = i16;
        }
        int i17 = i9;
        int i18 = i10;
        on9Var2.m = i13;
        int iG = qhc.g(on9Var.d, i2, on9Var.n());
        int iG2 = qhc.g(on9Var.d, i3, on9Var.n());
        if (iG < iG2) {
            ArrayList arrayList = on9Var.d;
            ArrayList arrayList2 = new ArrayList(iG2 - iG);
            for (int i19 = iG; i19 < iG2; i19++) {
                ek ekVar = (ek) arrayList.get(i19);
                ekVar.a += i17;
                arrayList2.add(ekVar);
            }
            on9Var2.d.addAll(qhc.g(on9Var2.d, on9Var2.s, on9Var2.n()), arrayList2);
            arrayList.subList(iG, iG2).clear();
            list = arrayList2;
        } else {
            list = EmptyList.INSTANCE;
        }
        if (!list.isEmpty()) {
            HashMap map = on9Var.e;
            HashMap map2 = on9Var2.e;
            if (map != null && map2 != null) {
                int size = list.size();
                for (int i20 = 0; i20 < size; i20++) {
                }
            }
        }
        int i21 = on9Var2.u;
        HashMap map3 = on9Var2.e;
        if (map3 != null && (ekVarG = on9Var2.G(i8)) != null) {
        }
        int iW = on9Var.w(i2, on9Var.b);
        if (!z3) {
            z4 = false;
        } else if (z) {
            boolean z7 = iW >= 0;
            if (z7) {
                on9Var.E();
                on9Var.a(iW - on9Var.s);
                on9Var.E();
            }
            on9Var.a(i2 - on9Var.s);
            boolean zY = on9Var.y();
            if (z7) {
                on9Var.B();
                on9Var.i();
                on9Var.B();
                on9Var.i();
            }
            z4 = zY;
        } else {
            boolean z8 = on9Var.z(i2, iQ);
            on9Var.A(iF, i4, i2 - 1);
            z4 = z8;
        }
        if (z4) {
            iw6.o("Unexpectedly removed anchors");
            throw null;
        }
        on9Var2.o += qhc.f(i5, iArr) ? 1 : qhc.h(i5, iArr);
        if (z2) {
            on9Var2.s = i18;
            on9Var2.f3824i = i7 + i4;
        }
        if (z6) {
            on9Var2.I(i8);
        }
        return list;
    }

    public static final boolean X(HallBookBean hallBookBean) {
        return hallBookBean.getItem_type() == 7 || hallBookBean.getItem_type() == 8 || hallBookBean.getItem_type() == 3;
    }

    public static final void a(Object obj, Object obj2, Function1 function1, al1 al1Var) {
        d dVar = (d) al1Var;
        boolean zE = dVar.e(obj) | dVar.e(obj2);
        Object objF = dVar.F();
        if (zE || objF == zk1.a) {
            objF = new zw2(function1);
            dVar.V(objF);
        }
    }

    public static final void b(Object obj, Function1 function1, al1 al1Var) {
        d dVar = (d) al1Var;
        boolean zE = dVar.e(obj);
        Object objF = dVar.F();
        if (zE || objF == zk1.a) {
            objF = new zw2(function1);
            dVar.V(objF);
        }
    }

    public static final void c(al1 al1Var, Object obj, Function2 function2) {
        CoroutineContext coroutineContextH = ((d) al1Var).b.h();
        d dVar = (d) al1Var;
        boolean zE = dVar.e(obj);
        Object objF = dVar.F();
        if (zE || objF == zk1.a) {
            objF = new i(coroutineContextH, function2);
            dVar.V(objF);
        }
    }

    public static final void d(Object obj, Object obj2, Object obj3, Function2 function2, al1 al1Var) {
        CoroutineContext coroutineContextH = ((d) al1Var).b.h();
        d dVar = (d) al1Var;
        boolean zE = dVar.e(obj) | dVar.e(obj2) | dVar.e(obj3);
        Object objF = dVar.F();
        if (zE || objF == zk1.a) {
            objF = new i(coroutineContextH, function2);
            dVar.V(objF);
        }
    }

    public static final void e(Object obj, Object obj2, Function2 function2, al1 al1Var) {
        CoroutineContext coroutineContextH = ((d) al1Var).b.h();
        d dVar = (d) al1Var;
        boolean zE = dVar.e(obj) | dVar.e(obj2);
        Object objF = dVar.F();
        if (zE || objF == zk1.a) {
            objF = new i(coroutineContextH, function2);
            dVar.V(objF);
        }
    }

    public static x e0(b31 b31Var, boolean z) throws ParserException {
        int i2 = b31Var.i(5);
        if (i2 == 31) {
            i2 = b31Var.i(6) + 32;
        }
        int iF = F(b31Var);
        int i3 = b31Var.i(4);
        String strH = dv9.h("mp4a.40.", i2);
        if (i2 == 5 || i2 == 29) {
            iF = F(b31Var);
            int i4 = b31Var.i(5);
            if (i4 == 31) {
                i4 = b31Var.i(6) + 32;
            }
            i2 = i4;
            if (i2 == 22) {
                i3 = b31Var.i(4);
            }
        }
        if (z) {
            if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4 && i2 != 6 && i2 != 7 && i2 != 17) {
                switch (i2) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw ParserException.createForUnsupportedContainerFeature("Unsupported audio object type: " + i2);
                }
            }
            if (b31Var.h()) {
                te6.J0("Unexpected frameLengthFlag = 1");
            }
            if (b31Var.h()) {
                b31Var.t(14);
            }
            boolean zH = b31Var.h();
            if (i3 == 0) {
                cp.g();
                return null;
            }
            if (i2 == 6 || i2 == 20) {
                b31Var.t(3);
            }
            if (zH) {
                if (i2 == 22) {
                    b31Var.t(16);
                }
                if (i2 == 17 || i2 == 19 || i2 == 20 || i2 == 23) {
                    b31Var.t(3);
                }
                b31Var.t(1);
            }
            switch (i2) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int i5 = b31Var.i(2);
                    if (i5 == 2 || i5 == 3) {
                        throw ParserException.createForUnsupportedContainerFeature("Unsupported epConfig: " + i5);
                    }
                    break;
            }
        }
        int i6 = e[i3];
        if (i6 != -1) {
            return new x(iF, i6, strH);
        }
        throw ParserException.createForMalformedContainer(null, null);
    }

    public static final void f(Function0 function0, al1 al1Var) {
        zg7 zg7Var = ((d) al1Var).L.b.f403i;
        qg7 qg7Var = qg7.c;
        int i2 = qg7Var.b;
        zg7Var.i0(qg7Var);
        f94.L(zg7Var, 0, function0);
        int i3 = zg7Var.o;
        int i4 = qg7Var.a;
        if (i3 == zg7.b0(zg7Var, i4) && zg7Var.p == zg7.b0(zg7Var, i2)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            if (((1 << i6) & zg7Var.o) != 0) {
                if (i5 > 0) {
                    sb.append(", ");
                }
                sb.append(qg7Var.b(i6));
                i5++;
            }
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        int i7 = 0;
        for (int i8 = 0; i8 < i2; i8++) {
            if (((1 << i8) & zg7Var.p) != 0) {
                if (i5 > 0) {
                    sb2.append(", ");
                }
                sb2.append(qg7Var.c(i8));
                i7++;
            }
        }
        String string2 = sb2.toString();
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(qg7Var);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i5);
        sb3.append(" int arguments (");
        yz0.l(i7, string, ") and ", " object arguments (", sb3);
        yz0.s(sb3, string2, ").");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    public static ArrayList f0(hl7 hl7Var) {
        char c2;
        ArrayList arrayList;
        boolean z;
        Object ja8Var;
        hl7 hl7Var2 = hl7Var;
        ArrayList arrayList2 = null;
        arrayList2 = null;
        arrayList2 = null;
        if (hl7Var2.q() == 0) {
            char c3 = 7;
            hl7Var2.B(7);
            int iD = hl7Var2.d();
            boolean z2 = true;
            if (iD == 1684433976) {
                hl7 hl7Var3 = new hl7();
                Inflater inflater = new Inflater(true);
                try {
                    if (!iya.v(hl7Var2, hl7Var3, inflater)) {
                        inflater.end();
                        return null;
                    }
                    inflater.end();
                    hl7Var2 = hl7Var3;
                } catch (Throwable th) {
                    inflater.end();
                    throw th;
                }
            } else if (iD == 1918990112) {
            }
            ArrayList arrayList3 = new ArrayList();
            int i2 = hl7Var2.b;
            int i3 = hl7Var2.c;
            while (i2 < i3) {
                int iD2 = hl7Var2.d() + i2;
                if (iD2 > i2 && iD2 <= i3) {
                    if (hl7Var2.d() == 1835365224) {
                        int iD3 = hl7Var2.d();
                        if (iD3 <= 10000) {
                            float[] fArr = new float[iD3];
                            byte b2 = 0;
                            for (int i4 = 0; i4 < iD3; i4++) {
                                fArr[i4] = Float.intBitsToFloat(hl7Var2.d());
                            }
                            int iD4 = hl7Var2.d();
                            if (iD4 <= 32000) {
                                double dLog = Math.log(2.0d);
                                c2 = c3;
                                ArrayList arrayList4 = arrayList2;
                                int iCeil = (int) Math.ceil(Math.log(((double) iD3) * 2.0d) / dLog);
                                z = z2;
                                byte[] bArr = hl7Var2.a;
                                b31 b31Var = new b31(bArr, bArr.length, 3, b2);
                                b31Var.q(hl7Var2.b * 8);
                                float[] fArr2 = new float[iD4 * 5];
                                int i5 = 5;
                                int[] iArr = new int[5];
                                ArrayList arrayList5 = arrayList4;
                                int i6 = 0;
                                int i7 = 0;
                                while (true) {
                                    if (i6 >= iD4) {
                                        b31Var.q((b31Var.g() + 7) & (-8));
                                        int i8 = 32;
                                        int i9 = b31Var.i(32);
                                        ka8[] ka8VarArr = new ka8[i9];
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= i9) {
                                                ja8Var = new ja8(ka8VarArr);
                                                arrayList = arrayList5;
                                                break;
                                            }
                                            int i11 = b31Var.i(8);
                                            int i12 = b31Var.i(8);
                                            int i13 = b31Var.i(i8);
                                            if (i13 <= 128000) {
                                                b31 b31Var2 = b31Var;
                                                int iCeil2 = (int) Math.ceil(Math.log(((double) iD4) * 2.0d) / dLog);
                                                float[] fArr3 = new float[i13 * 3];
                                                float[] fArr4 = new float[i13 * 2];
                                                int i14 = 0;
                                                int i15 = 0;
                                                while (true) {
                                                    if (i14 < i13) {
                                                        int i16 = b31Var2.i(iCeil2);
                                                        int i17 = iCeil2;
                                                        int i18 = ((i16 >> 1) ^ (-(i16 & 1))) + i15;
                                                        if (i18 >= 0 && i18 < iD4) {
                                                            int i19 = i14 * 3;
                                                            int i20 = i18 * 5;
                                                            fArr3[i19] = fArr2[i20];
                                                            fArr3[i19 + 1] = fArr2[i20 + 1];
                                                            fArr3[i19 + 2] = fArr2[i20 + 2];
                                                            int i21 = i14 * 2;
                                                            fArr4[i21] = fArr2[i20 + 3];
                                                            fArr4[i21 + 1] = fArr2[i20 + 4];
                                                            i14++;
                                                            i15 = i18;
                                                            iCeil2 = i17;
                                                        }
                                                    } else {
                                                        ka8VarArr[i10] = new ka8(fArr3, i11, fArr4, i12, 1);
                                                        i10++;
                                                        b31Var = b31Var2;
                                                        i8 = 32;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        int i22 = 0;
                                        while (true) {
                                            if (i22 < i5) {
                                                int i23 = iArr[i22];
                                                int i24 = b31Var.i(iCeil);
                                                int i25 = ((i24 >> 1) ^ (-(i24 & 1))) + i23;
                                                if (i25 < iD3 && i25 >= 0) {
                                                    fArr2[i7] = fArr[i25];
                                                    iArr[i22] = i25;
                                                    i22++;
                                                    i7++;
                                                    i5 = 5;
                                                }
                                            } else {
                                                i6++;
                                                i5 = 5;
                                            }
                                        }
                                    }
                                    ja8Var = arrayList5;
                                    arrayList = arrayList5;
                                    break;
                                }
                            } else {
                                c2 = c3;
                                ArrayList arrayList6 = arrayList2;
                                arrayList = arrayList6;
                                z = z2;
                                ja8Var = arrayList6;
                            }
                        } else {
                            c2 = c3;
                            ArrayList arrayList7 = arrayList2;
                            arrayList = arrayList7;
                            z = z2;
                            ja8Var = arrayList7;
                        }
                        if (ja8Var == null) {
                            return arrayList;
                        }
                        arrayList3.add(ja8Var);
                    } else {
                        c2 = c3;
                        arrayList = arrayList2;
                        z = z2;
                    }
                    hl7Var2.A(iD2);
                    i2 = iD2;
                    c3 = c2;
                    z2 = z;
                    arrayList2 = arrayList;
                }
            }
            return arrayList3;
        }
        return arrayList2;
    }

    public static void g(ImageView imageView, Matrix matrix) {
        if (Build.VERSION.SDK_INT >= 29) {
            tu4.a(imageView, matrix);
            return;
        }
        if (matrix == null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable != null) {
                drawable.setBounds(0, 0, (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight(), (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom());
                imageView.invalidate();
                return;
            }
            return;
        }
        if (f2976i) {
            try {
                tu4.a(imageView, matrix);
            } catch (NoSuchMethodError unused) {
                f2976i = false;
            }
        }
    }

    public static final ArrayList g0(List list) {
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(dd1.o(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String book_pic = ((HallBookBean) it.next()).getBook_pic();
            if (book_pic == null || book_pic.length() <= 0) {
                book_pic = null;
            }
            arrayList.add(book_pic);
        }
        return arrayList;
    }

    public static final void h(StringBuilder sb, Object obj) {
        String string = obj != null ? obj.toString() : null;
        if (string == null) {
            sb.append("-1|");
            return;
        }
        sb.append(string.length());
        sb.append(':');
        sb.append(string);
        sb.append('|');
    }

    public static final ArrayList h0(List list) {
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        List<HallBookBean> list2 = list;
        ArrayList arrayList = new ArrayList(dd1.o(list2, 10));
        for (HallBookBean hallBookBean : list2) {
            hallBookBean.getClass();
            arrayList.add(new ze4(hallBookBean.getBook_id(), hallBookBean.getBook_pic(), hallBookBean.getBook_title(), hallBookBean.getScore(), hallBookBean.getBook_type(), hallBookBean.getT_book_id(), hallBookBean.getBook_mark(), hallBookBean.getReport(), hallBookBean.getStart_play()));
        }
        return arrayList;
    }

    public static int i(ad7 ad7Var, boolean z) {
        int i2 = ad7Var.b;
        int i3 = ad7Var.c;
        int i4 = z ? i3 : i2;
        if (!z) {
            i2 = i3;
        }
        byte[][] bArr = (byte[][]) ad7Var.d;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            byte b2 = -1;
            int i7 = 0;
            for (int i8 = 0; i8 < i2; i8++) {
                byte b3 = z ? bArr[i6][i8] : bArr[i8][i6];
                if (b3 == b2) {
                    i7++;
                } else {
                    if (i7 >= 5) {
                        i5 += i7 - 2;
                    }
                    i7 = 1;
                    b2 = b3;
                }
            }
            if (i7 >= 5) {
                i5 = (i7 - 2) + i5;
            }
        }
        return i5;
    }

    public static ArrayList i0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        if (cursor != null && cursor.moveToFirst()) {
            do {
                ur8 ur8Var = new ur8();
                ur8Var.a = null;
                ur8Var.b = null;
                ur8Var.c = null;
                ur8Var.d = null;
                int columnIndex = cursor.getColumnIndex(DynamicRoomEventStore.ID_COLUMN);
                if (columnIndex != -1) {
                    ur8Var.a = Long.valueOf(cursor.getLong(columnIndex));
                }
                int columnIndex2 = cursor.getColumnIndex("event_id");
                if (columnIndex2 != -1) {
                    ur8Var.b = Long.valueOf(cursor.getLong(columnIndex2));
                }
                int columnIndex3 = cursor.getColumnIndex("minutes");
                if (columnIndex3 != -1) {
                    ur8Var.c = Long.valueOf(cursor.getLong(columnIndex3));
                }
                int columnIndex4 = cursor.getColumnIndex(TJAdUnitConstants.String.METHOD);
                if (columnIndex4 != -1) {
                    ur8Var.d = Integer.valueOf(cursor.getInt(columnIndex4));
                }
                arrayList.add(ur8Var);
            } while (cursor.moveToNext());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009c  */
    public static final boolean j(Object obj, Object obj2) {
        boolean zEquals;
        boolean zB;
        boolean z = true;
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return Intrinsics.b(obj, obj2);
        }
        boolean zEquals2 = false;
        if (!obj.getClass().equals(obj2.getClass())) {
            return false;
        }
        if ((obj instanceof od9) && (obj2 instanceof od9)) {
            return Intrinsics.b(((od9) obj).f3791h, ((od9) obj2).f3791h);
        }
        try {
            if ((obj instanceof HallBookBean) && (obj2 instanceof HallBookBean)) {
                zEquals2 = f6c.n((HallBookBean) obj).equals(f6c.n((HallBookBean) obj2));
            } else {
                if (!(obj instanceof BookDetailSeriesItem) || !(obj2 instanceof BookDetailSeriesItem)) {
                    if ((obj instanceof xf4) && (obj2 instanceof xf4)) {
                        xf4 xf4Var = (xf4) obj;
                        xf4 xf4Var2 = (xf4) obj2;
                        if (xf4Var.f4561h == xf4Var2.f4561h && Intrinsics.b(xf4Var.f4562i, xf4Var2.f4562i) && Intrinsics.b(xf4Var.j, xf4Var2.j) && xf4Var.k == xf4Var2.k) {
                            try {
                                zB = Intrinsics.b(xf4Var.g, xf4Var2.g);
                            } catch (Throwable unused) {
                                zB = false;
                            }
                            if (!zB) {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                    } else if ((obj instanceof cg4) && (obj2 instanceof cg4)) {
                        cg4 cg4Var = (cg4) obj;
                        cg4 cg4Var2 = (cg4) obj2;
                        if (cg4Var.a == cg4Var2.a && cg4Var.c == cg4Var2.c && cg4Var.d == cg4Var2.d && Intrinsics.b(cg4Var.e, cg4Var2.e) && Intrinsics.b(cg4Var.f, cg4Var2.f) && cg4Var.g == cg4Var2.g && cg4Var.f3480h == cg4Var2.f3480h && cg4Var.f3481i == cg4Var2.f3481i && cg4Var.j == cg4Var2.j && cg4Var.k == cg4Var2.k && cg4Var.l == cg4Var2.l) {
                            try {
                                zEquals = f6c.n(cg4Var.b).equals(f6c.n(cg4Var2.b));
                            } catch (Throwable unused2) {
                                zEquals = false;
                            }
                            if (!zEquals) {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                    } else {
                        zEquals2 = obj.equals(obj2);
                    }
                    return z;
                }
                zEquals2 = yzb.q((BookDetailSeriesItem) obj).equals(yzb.q((BookDetailSeriesItem) obj2));
            }
            return zEquals2;
        } catch (Throwable unused3) {
            return zEquals2;
        }
    }

    public static String j0(px0 px0Var) {
        String strA = px0Var.a();
        strA.getClass();
        Charset charsetForName = Charset.forName(C.UTF8_NAME);
        charsetForName.getClass();
        byte[] bytes = strA.getBytes(charsetForName);
        bytes.getClass();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
            messageDigest.update(bytes, 0, bytes.length);
            String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
            strEncodeToString.getClass();
            return strEncodeToString;
        } catch (NoSuchAlgorithmException e2) {
            kd4.k(e2);
            return null;
        }
    }

    public static void k() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        zg0.p("You must call this method on the main thread");
    }

    public static final ArrayList k0(HallBookSeries hallBookSeries) {
        String book_pic;
        List<BookDetailSeriesItem> list = hallBookSeries != null ? hallBookSeries.getList() : null;
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        List<BookDetailSeriesItem> list2 = list;
        ArrayList arrayList = new ArrayList(dd1.o(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            HallBookBean book_info = ((BookDetailSeriesItem) it.next()).getBook_info();
            if (book_info == null || (book_pic = book_info.getBook_pic()) == null || book_pic.length() <= 0) {
                book_pic = null;
            }
            arrayList.add(book_pic);
        }
        return arrayList;
    }

    public static final Object l(Collection collection, ContinuationImpl continuationImpl) {
        return collection.isEmpty() ? EmptyList.INSTANCE : new ya0((mc2[]) collection.toArray(new mc2[0])).a(continuationImpl);
    }

    public static final ArrayList l0(HallBookSeries hallBookSeries) {
        List<BookDetailSeriesItem> list = hallBookSeries != null ? hallBookSeries.getList() : null;
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        List<BookDetailSeriesItem> list2 = list;
        ArrayList arrayList = new ArrayList(dd1.o(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(yzb.q((BookDetailSeriesItem) it.next()));
        }
        return arrayList;
    }

    public static boolean m(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX WARN: Code duplicated, block: B:120:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:121:0x0200  */
    /* JADX WARN: Code duplicated, block: B:123:0x0206  */
    /* JADX WARN: Code duplicated, block: B:124:0x020b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0212  */
    /* JADX WARN: Code duplicated, block: B:128:0x0217  */
    /* JADX WARN: Code duplicated, block: B:131:0x021e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0220  */
    /* JADX WARN: Code duplicated, block: B:134:0x0226  */
    /* JADX WARN: Code duplicated, block: B:135:0x022b  */
    /* JADX WARN: Code duplicated, block: B:138:0x0232  */
    /* JADX WARN: Code duplicated, block: B:139:0x0237  */
    /* JADX WARN: Code duplicated, block: B:142:0x023e  */
    /* JADX WARN: Code duplicated, block: B:143:0x0240  */
    /* JADX WARN: Code duplicated, block: B:144:0x0242  */
    /* JADX WARN: Code duplicated, block: B:146:0x0248  */
    /* JADX WARN: Code duplicated, block: B:147:0x024d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0254  */
    /* JADX WARN: Code duplicated, block: B:151:0x0259  */
    /* JADX WARN: Code duplicated, block: B:154:0x0260  */
    /* JADX WARN: Code duplicated, block: B:155:0x0262  */
    /* JADX WARN: Code duplicated, block: B:157:0x0278 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:160:0x0290  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:86:0x0169  */
    public static final kf4 n(HallBookBean hallBookBean, HallBookBean hallBookBean2) {
        boolean z;
        HallBookSeries series;
        String sort_name;
        HallBookSeries series2;
        String sort_name2;
        HallBookSeries series3;
        List<String> list_gradient_list;
        HallBookSeries series4;
        List<String> list_gradient_list2;
        HallBookSeries series5;
        List<String> gradient_list;
        HallBookSeries series6;
        List<String> gradient_list2;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (!Intrinsics.b(n39.m(hallBookBean), n39.m(hallBookBean2))) {
            linkedHashSet.add(HallItemChange.FULL);
        }
        if (!Intrinsics.b(lu0.z(hallBookBean), lu0.z(hallBookBean2))) {
            linkedHashSet.add(HallItemChange.FULL);
        }
        if (!Intrinsics.b(hallBookBean.getBook_pic(), hallBookBean2.getBook_pic()) || !Intrinsics.b(hallBookBean.getStatic_pic(), hallBookBean2.getStatic_pic()) || !Intrinsics.b(hallBookBean.getGif_pic(), hallBookBean2.getGif_pic()) || !k0(hallBookBean.getSeries()).equals(k0(hallBookBean2.getSeries())) || !g0(hallBookBean.getRank_list()).equals(g0(hallBookBean2.getRank_list()))) {
            linkedHashSet.add(HallItemChange.IMAGE);
        }
        boolean z2 = hallBookBean.getItem_type() == 6 || hallBookBean2.getItem_type() == 6;
        boolean z3 = hallBookBean.getItem_type() == 6 || hallBookBean2.getItem_type() == 6;
        boolean z4 = X(hallBookBean) || X(hallBookBean2);
        if (hallBookBean.getItem_type() == 5 || hallBookBean2.getItem_type() == 5) {
            HallBookSeries series7 = hallBookBean.getSeries();
            String title = series7 != null ? series7.getTitle() : null;
            HallBookSeries series8 = hallBookBean2.getSeries();
            z = Intrinsics.b(title, series8 != null ? series8.getTitle() : null) ? false : true;
        }
        if (Intrinsics.b(hallBookBean.getBook_title(), hallBookBean2.getBook_title()) && Intrinsics.b(hallBookBean.getTitle(), hallBookBean2.getTitle()) && Intrinsics.b(hallBookBean.getSpecial_desc(), hallBookBean2.getSpecial_desc()) && Intrinsics.b(hallBookBean.getTheme(), hallBookBean2.getTheme()) && Intrinsics.b(hallBookBean.getCopywriting(), hallBookBean2.getCopywriting())) {
            HallBookSeries series9 = hallBookBean.getSeries();
            String title2 = series9 != null ? series9.getTitle() : null;
            HallBookSeries series10 = hallBookBean2.getSeries();
            if (Intrinsics.b(title2, series10 != null ? series10.getTitle() : null)) {
                HallBookSeries series11 = hallBookBean.getSeries();
                String name = series11 != null ? series11.getName() : null;
                HallBookSeries series12 = hallBookBean2.getSeries();
                if (!Intrinsics.b(name, series12 != null ? series12.getName() : null)) {
                    linkedHashSet.add(HallItemChange.TITLE);
                }
            } else {
                linkedHashSet.add(HallItemChange.TITLE);
            }
        } else {
            linkedHashSet.add(HallItemChange.TITLE);
        }
        if (hallBookBean.getItem_type() != hallBookBean2.getItem_type()) {
            linkedHashSet.add(HallItemChange.FULL);
        } else {
            PreferenceEntryInfo userPreference = hallBookBean.getUserPreference();
            zxa zxaVar = userPreference == null ? null : new zxa(userPreference.getScene(), userPreference.getTitle(), userPreference.getDesc(), userPreference.getTasteProfile(), userPreference.getSplitGroup());
            PreferenceEntryInfo userPreference2 = hallBookBean2.getUserPreference();
            if (Intrinsics.b(zxaVar, userPreference2 == null ? null : new zxa(userPreference2.getScene(), userPreference2.getTitle(), userPreference2.getDesc(), userPreference2.getTasteProfile(), userPreference2.getSplitGroup()))) {
                HallBookSeries series13 = hallBookBean.getSeries();
                String id = series13 != null ? series13.getId() : null;
                HallBookSeries series14 = hallBookBean2.getSeries();
                if (!Intrinsics.b(id, series14 != null ? series14.getId() : null)) {
                    linkedHashSet.add(HallItemChange.FULL);
                } else if (!z2) {
                    HallBookSeries series15 = hallBookBean.getSeries();
                    String bk_color = series15 != null ? series15.getBk_color() : null;
                    HallBookSeries series16 = hallBookBean2.getSeries();
                    if (!Intrinsics.b(bk_color, series16 != null ? series16.getBk_color() : null)) {
                        linkedHashSet.add(HallItemChange.FULL);
                    } else if (z2) {
                        series5 = hallBookBean.getSeries();
                        if (series5 != null) {
                            gradient_list = series5.getGradient_list();
                        } else {
                            gradient_list = null;
                        }
                        series6 = hallBookBean2.getSeries();
                        if (series6 != null) {
                            gradient_list2 = series6.getGradient_list();
                        } else {
                            gradient_list2 = null;
                        }
                        if (Intrinsics.b(gradient_list, gradient_list2)) {
                            linkedHashSet.add(HallItemChange.FULL);
                        } else if (!z2) {
                            series3 = hallBookBean.getSeries();
                            if (series3 != null) {
                                list_gradient_list = series3.getList_gradient_list();
                            } else {
                                list_gradient_list = null;
                            }
                            series4 = hallBookBean2.getSeries();
                            if (series4 != null) {
                                list_gradient_list2 = series4.getList_gradient_list();
                            } else {
                                list_gradient_list2 = null;
                            }
                            if (Intrinsics.b(list_gradient_list, list_gradient_list2)) {
                                linkedHashSet.add(HallItemChange.FULL);
                            } else if (z) {
                                linkedHashSet.add(HallItemChange.FULL);
                            } else if (!z3) {
                                series = hallBookBean.getSeries();
                                if (series != null) {
                                    sort_name = series.getSort_name();
                                } else {
                                    sort_name = null;
                                }
                                series2 = hallBookBean2.getSeries();
                                if (series2 != null) {
                                    sort_name2 = series2.getSort_name();
                                } else {
                                    sort_name2 = null;
                                }
                                if (Intrinsics.b(sort_name, sort_name2)) {
                                    linkedHashSet.add(HallItemChange.FULL);
                                } else if (z2) {
                                    linkedHashSet.add(HallItemChange.FULL);
                                } else {
                                    linkedHashSet.add(HallItemChange.FULL);
                                }
                            } else if (z2) {
                                linkedHashSet.add(HallItemChange.FULL);
                            } else {
                                linkedHashSet.add(HallItemChange.FULL);
                            }
                        } else if (z) {
                            linkedHashSet.add(HallItemChange.FULL);
                        } else if (!z3) {
                            series = hallBookBean.getSeries();
                            if (series != null) {
                                sort_name = series.getSort_name();
                            } else {
                                sort_name = null;
                            }
                            series2 = hallBookBean2.getSeries();
                            if (series2 != null) {
                                sort_name2 = series2.getSort_name();
                            } else {
                                sort_name2 = null;
                            }
                            if (Intrinsics.b(sort_name, sort_name2)) {
                                linkedHashSet.add(HallItemChange.FULL);
                            } else if (z2) {
                                linkedHashSet.add(HallItemChange.FULL);
                            } else {
                                linkedHashSet.add(HallItemChange.FULL);
                            }
                        } else if (z2) {
                            linkedHashSet.add(HallItemChange.FULL);
                        } else {
                            linkedHashSet.add(HallItemChange.FULL);
                        }
                    } else if (!z2) {
                        series3 = hallBookBean.getSeries();
                        if (series3 != null) {
                            list_gradient_list = series3.getList_gradient_list();
                        } else {
                            list_gradient_list = null;
                        }
                        series4 = hallBookBean2.getSeries();
                        if (series4 != null) {
                            list_gradient_list2 = series4.getList_gradient_list();
                        } else {
                            list_gradient_list2 = null;
                        }
                        if (Intrinsics.b(list_gradient_list, list_gradient_list2)) {
                            linkedHashSet.add(HallItemChange.FULL);
                        } else if (z) {
                            linkedHashSet.add(HallItemChange.FULL);
                        } else if (!z3) {
                            series = hallBookBean.getSeries();
                            if (series != null) {
                                sort_name = series.getSort_name();
                            } else {
                                sort_name = null;
                            }
                            series2 = hallBookBean2.getSeries();
                            if (series2 != null) {
                                sort_name2 = series2.getSort_name();
                            } else {
                                sort_name2 = null;
                            }
                            if (Intrinsics.b(sort_name, sort_name2)) {
                                linkedHashSet.add(HallItemChange.FULL);
                            } else if (z2) {
                                linkedHashSet.add(HallItemChange.FULL);
                            } else {
                                linkedHashSet.add(HallItemChange.FULL);
                            }
                        } else if (z2) {
                            linkedHashSet.add(HallItemChange.FULL);
                        } else {
                            linkedHashSet.add(HallItemChange.FULL);
                        }
                    } else if (z) {
                        linkedHashSet.add(HallItemChange.FULL);
                    } else if (!z3) {
                        series = hallBookBean.getSeries();
                        if (series != null) {
                            sort_name = series.getSort_name();
                        } else {
                            sort_name = null;
                        }
                        series2 = hallBookBean2.getSeries();
                        if (series2 != null) {
                            sort_name2 = series2.getSort_name();
                        } else {
                            sort_name2 = null;
                        }
                        if (Intrinsics.b(sort_name, sort_name2)) {
                            linkedHashSet.add(HallItemChange.FULL);
                        } else if (z2) {
                            linkedHashSet.add(HallItemChange.FULL);
                        } else {
                            linkedHashSet.add(HallItemChange.FULL);
                        }
                    } else if (z2) {
                        linkedHashSet.add(HallItemChange.FULL);
                    } else {
                        linkedHashSet.add(HallItemChange.FULL);
                    }
                } else if (z2) {
                    series5 = hallBookBean.getSeries();
                    if (series5 != null) {
                        gradient_list = series5.getGradient_list();
                    } else {
                        gradient_list = null;
                    }
                    series6 = hallBookBean2.getSeries();
                    if (series6 != null) {
                        gradient_list2 = series6.getGradient_list();
                    } else {
                        gradient_list2 = null;
                    }
                    if (Intrinsics.b(gradient_list, gradient_list2)) {
                        linkedHashSet.add(HallItemChange.FULL);
                    } else if (!z2) {
                        series3 = hallBookBean.getSeries();
                        if (series3 != null) {
                            list_gradient_list = series3.getList_gradient_list();
                        } else {
                            list_gradient_list = null;
                        }
                        series4 = hallBookBean2.getSeries();
                        if (series4 != null) {
                            list_gradient_list2 = series4.getList_gradient_list();
                        } else {
                            list_gradient_list2 = null;
                        }
                        if (Intrinsics.b(list_gradient_list, list_gradient_list2)) {
                            linkedHashSet.add(HallItemChange.FULL);
                        } else if (z) {
                            linkedHashSet.add(HallItemChange.FULL);
                        } else if (!z3) {
                            series = hallBookBean.getSeries();
                            if (series != null) {
                                sort_name = series.getSort_name();
                            } else {
                                sort_name = null;
                            }
                            series2 = hallBookBean2.getSeries();
                            if (series2 != null) {
                                sort_name2 = series2.getSort_name();
                            } else {
                                sort_name2 = null;
                            }
                            if (Intrinsics.b(sort_name, sort_name2)) {
                                linkedHashSet.add(HallItemChange.FULL);
                            } else if (z2) {
                                linkedHashSet.add(HallItemChange.FULL);
                            } else {
                                linkedHashSet.add(HallItemChange.FULL);
                            }
                        } else if (z2) {
                            linkedHashSet.add(HallItemChange.FULL);
                        } else {
                            linkedHashSet.add(HallItemChange.FULL);
                        }
                    } else if (z) {
                        linkedHashSet.add(HallItemChange.FULL);
                    } else if (!z3) {
                        series = hallBookBean.getSeries();
                        if (series != null) {
                            sort_name = series.getSort_name();
                        } else {
                            sort_name = null;
                        }
                        series2 = hallBookBean2.getSeries();
                        if (series2 != null) {
                            sort_name2 = series2.getSort_name();
                        } else {
                            sort_name2 = null;
                        }
                        if (Intrinsics.b(sort_name, sort_name2)) {
                            linkedHashSet.add(HallItemChange.FULL);
                        } else if (z2) {
                            linkedHashSet.add(HallItemChange.FULL);
                        } else {
                            linkedHashSet.add(HallItemChange.FULL);
                        }
                    } else if (z2) {
                        linkedHashSet.add(HallItemChange.FULL);
                    } else {
                        linkedHashSet.add(HallItemChange.FULL);
                    }
                } else if (!z2) {
                    series3 = hallBookBean.getSeries();
                    if (series3 != null) {
                        list_gradient_list = series3.getList_gradient_list();
                    } else {
                        list_gradient_list = null;
                    }
                    series4 = hallBookBean2.getSeries();
                    if (series4 != null) {
                        list_gradient_list2 = series4.getList_gradient_list();
                    } else {
                        list_gradient_list2 = null;
                    }
                    if (Intrinsics.b(list_gradient_list, list_gradient_list2)) {
                        linkedHashSet.add(HallItemChange.FULL);
                    } else if (z) {
                        linkedHashSet.add(HallItemChange.FULL);
                    } else if (!z3) {
                        series = hallBookBean.getSeries();
                        if (series != null) {
                            sort_name = series.getSort_name();
                        } else {
                            sort_name = null;
                        }
                        series2 = hallBookBean2.getSeries();
                        if (series2 != null) {
                            sort_name2 = series2.getSort_name();
                        } else {
                            sort_name2 = null;
                        }
                        if (Intrinsics.b(sort_name, sort_name2)) {
                            linkedHashSet.add(HallItemChange.FULL);
                        } else if (z2) {
                            linkedHashSet.add(HallItemChange.FULL);
                        } else {
                            linkedHashSet.add(HallItemChange.FULL);
                        }
                    } else if (z2) {
                        linkedHashSet.add(HallItemChange.FULL);
                    } else {
                        linkedHashSet.add(HallItemChange.FULL);
                    }
                } else if (z) {
                    linkedHashSet.add(HallItemChange.FULL);
                } else if (!z3) {
                    series = hallBookBean.getSeries();
                    if (series != null) {
                        sort_name = series.getSort_name();
                    } else {
                        sort_name = null;
                    }
                    series2 = hallBookBean2.getSeries();
                    if (series2 != null) {
                        sort_name2 = series2.getSort_name();
                    } else {
                        sort_name2 = null;
                    }
                    if (Intrinsics.b(sort_name, sort_name2)) {
                        linkedHashSet.add(HallItemChange.FULL);
                    } else if (z2) {
                        linkedHashSet.add(HallItemChange.FULL);
                    } else {
                        linkedHashSet.add(HallItemChange.FULL);
                    }
                } else if ((z2 && !l0(hallBookBean.getSeries()).equals(l0(hallBookBean2.getSeries()))) || (z4 && !h0(hallBookBean.getRank_list()).equals(h0(hallBookBean2.getRank_list())))) {
                    linkedHashSet.add(HallItemChange.FULL);
                }
            } else {
                linkedHashSet.add(HallItemChange.FULL);
            }
        }
        if (!Intrinsics.b(hallBookBean.getBook_mark(), hallBookBean2.getBook_mark())) {
            linkedHashSet.add(HallItemChange.BOOK_MARK);
        }
        if (hallBookBean.getRead_count() != hallBookBean2.getRead_count() || hallBookBean.getScore() != hallBookBean2.getScore() || hallBookBean.getBook_type() != hallBookBean2.getBook_type()) {
            linkedHashSet.add(HallItemChange.PLAY_COUNT);
        }
        if (hallBookBean.getChapter_index() != hallBookBean2.getChapter_index() || hallBookBean.getChapter_count() != hallBookBean2.getChapter_count() || hallBookBean.getReadEpisode() != hallBookBean2.getReadEpisode() || hallBookBean.getRead_progress() != hallBookBean2.getRead_progress() || hallBookBean.getRead_sec() != hallBookBean2.getRead_sec() || hallBookBean.getDuration() != hallBookBean2.getDuration() || hallBookBean.getDisplay_type() != hallBookBean2.getDisplay_type() || hallBookBean.getDisplay_continue() != hallBookBean2.getDisplay_continue() || hallBookBean.is_preview() != hallBookBean2.is_preview()) {
            linkedHashSet.add(HallItemChange.PROGRESS);
        }
        if (hallBookBean.getOnline_at() != hallBookBean2.getOnline_at() || !Intrinsics.b(hallBookBean.getOnline_at_timeline_text(), hallBookBean2.getOnline_at_timeline_text()) || hallBookBean.getSet_remind() != hallBookBean2.getSet_remind() || hallBookBean.getGet_coupon_status() != hallBookBean2.getGet_coupon_status() || !Intrinsics.b(hallBookBean.getTrailer_bookshelf_color(), hallBookBean2.getTrailer_bookshelf_color())) {
            linkedHashSet.add(HallItemChange.TRAILER);
        }
        if (hallBookBean.getFree_status() != hallBookBean2.getFree_status() || !Intrinsics.b(hallBookBean.getFree_date(), hallBookBean2.getFree_date())) {
            linkedHashSet.add(HallItemChange.FREE);
        }
        if (!Intrinsics.b(hallBookBean.getTag_list(), hallBookBean2.getTag_list()) || !Intrinsics.b(hallBookBean.getRank_tag(), hallBookBean2.getRank_tag())) {
            linkedHashSet.add(HallItemChange.TAG);
        }
        if (linkedHashSet.isEmpty()) {
            linkedHashSet = null;
        }
        if (linkedHashSet != null) {
            return new kf4(linkedHashSet);
        }
        return null;
    }

    public static final kf4 o(Object obj, Object obj2) {
        if (obj == null || obj2 == null || !obj.getClass().equals(obj2.getClass())) {
            return kf4.b;
        }
        if ((obj instanceof od9) && (obj2 instanceof od9)) {
            ud9 ud9Var = ((od9) obj).f3791h;
            ud9 ud9Var2 = ((od9) obj2).f3791h;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (!Intrinsics.b(ud9Var.b, ud9Var2.b)) {
                linkedHashSet.add(HallItemChange.IMAGE);
            }
            if (!ud9Var.a.equals(ud9Var2.a)) {
                linkedHashSet.add(HallItemChange.TITLE);
            }
            if (!Intrinsics.b(ud9Var.j, ud9Var2.j)) {
                linkedHashSet.add(HallItemChange.BOOK_MARK);
            }
            if (ud9Var.f != ud9Var2.f || !Intrinsics.b(ud9Var.g, ud9Var2.g) || !Intrinsics.b(ud9Var.f4285h, ud9Var2.f4285h) || !Intrinsics.b(ud9Var.f4286i, ud9Var2.f4286i) || ud9Var.k != ud9Var2.k) {
                linkedHashSet.add(HallItemChange.PLAY_COUNT);
            }
            if (ud9Var.c != ud9Var2.c || ud9Var.d != ud9Var2.d || ud9Var.e != ud9Var2.e) {
                linkedHashSet.add(HallItemChange.PROGRESS);
            }
            if (linkedHashSet.isEmpty()) {
                linkedHashSet = null;
            }
            if (linkedHashSet != null) {
                return new kf4(linkedHashSet);
            }
        } else {
            if ((obj instanceof HallBookBean) && (obj2 instanceof HallBookBean)) {
                return n((HallBookBean) obj, (HallBookBean) obj2);
            }
            if ((obj instanceof BookDetailSeriesItem) && (obj2 instanceof BookDetailSeriesItem)) {
                af4 af4VarQ = yzb.q((BookDetailSeriesItem) obj);
                af4 af4VarQ2 = yzb.q((BookDetailSeriesItem) obj2);
                if (!af4VarQ.equals(af4VarQ2)) {
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    if (!Intrinsics.b(af4VarQ.e, af4VarQ2.e)) {
                        linkedHashSet2.add(HallItemChange.IMAGE);
                    }
                    if (!Intrinsics.b(af4VarQ.c, af4VarQ2.c) || af4VarQ.b != af4VarQ2.b || !Intrinsics.b(af4VarQ.f, af4VarQ2.f)) {
                        linkedHashSet2.add(HallItemChange.TITLE);
                    }
                    if (af4VarQ.g != af4VarQ2.g || af4VarQ.f60h != af4VarQ2.f60h) {
                        linkedHashSet2.add(HallItemChange.PLAY_COUNT);
                    }
                    if (af4VarQ.f61i != af4VarQ2.f61i || af4VarQ.j != af4VarQ2.j || af4VarQ.k != af4VarQ2.k || !Intrinsics.b(af4VarQ.l, af4VarQ2.l) || !Intrinsics.b(af4VarQ.m, af4VarQ2.m) || !Intrinsics.b(af4VarQ.n, af4VarQ2.n) || !Intrinsics.b(af4VarQ.o, af4VarQ2.o)) {
                        linkedHashSet2.add(HallItemChange.FULL);
                    }
                    if (linkedHashSet2.isEmpty()) {
                        linkedHashSet2 = null;
                    }
                    if (linkedHashSet2 != null) {
                        return new kf4(linkedHashSet2);
                    }
                }
            } else {
                if (!(obj instanceof cg4) || !(obj2 instanceof cg4)) {
                    return kf4.b;
                }
                LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                cg4 cg4Var = (cg4) obj;
                cg4 cg4Var2 = (cg4) obj2;
                if (cg4Var.a != cg4Var2.a) {
                    linkedHashSet3.add(HallItemChange.RANK);
                }
                if (cg4Var.j != cg4Var2.j) {
                    linkedHashSet3.add(HallItemChange.PLAY_COUNT);
                }
                if (cg4Var.k != cg4Var2.k) {
                    linkedHashSet3.add(HallItemChange.PROGRESS);
                }
                if (cg4Var.c != cg4Var2.c || cg4Var.d != cg4Var2.d || !Intrinsics.b(cg4Var.e, cg4Var2.e) || !Intrinsics.b(cg4Var.f, cg4Var2.f) || cg4Var.g != cg4Var2.g || cg4Var.f3480h != cg4Var2.f3480h || cg4Var.f3481i != cg4Var2.f3481i || cg4Var.l != cg4Var2.l) {
                    linkedHashSet3.add(HallItemChange.FULL);
                }
                kf4 kf4VarN = n(cg4Var.b, cg4Var2.b);
                if (kf4VarN != null) {
                    linkedHashSet3.addAll(kf4VarN.a);
                }
                if (linkedHashSet3.isEmpty()) {
                    linkedHashSet3 = null;
                }
                if (linkedHashSet3 != null) {
                    return new kf4(linkedHashSet3);
                }
            }
        }
        return null;
    }

    public static final void o0(float[] fArr, Matrix matrix) {
        fArr.getClass();
        matrix.getClass();
        matrix.getValues(fArr);
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        float f10 = fArr[8];
        fArr[0] = f2;
        fArr[1] = f5;
        fArr[2] = 0.0f;
        fArr[3] = f8;
        fArr[4] = f3;
        fArr[5] = f6;
        fArr[6] = 0.0f;
        fArr[7] = f9;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f4;
        fArr[13] = f7;
        fArr[14] = 0.0f;
        fArr[15] = f10;
    }

    public static final String p(Object obj) {
        String string;
        String strConcat;
        String id;
        if (obj == null) {
            return "null";
        }
        if (obj instanceof od9) {
            od9 od9Var = (od9) obj;
            return jl5.h("season:", q0(obj, od9Var.b.getBook_id(), od9Var.c));
        }
        if (obj instanceof HallBookBean) {
            HallBookBean hallBookBean = (HallBookBean) obj;
            return jl5.h("book:", q0(obj, hallBookBean.getBook_id(), hallBookBean.getBook_pic()));
        }
        if (obj instanceof HallActorRankBean) {
            HallActorRankBean hallActorRankBean = (HallActorRankBean) obj;
            return jl5.h("actor_rank:", q0(obj, hallActorRankBean.getActor_id(), hallActorRankBean.getActor_pic()));
        }
        num = null;
        Integer num = null;
        if (obj instanceof BookDetailSeriesItem) {
            BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) obj;
            String book_id = bookDetailSeriesItem.getBook_id();
            if (book_id == null) {
                HallBookBean book_info = bookDetailSeriesItem.getBook_info();
                book_id = book_info != null ? book_info.getBook_id() : null;
            }
            HallBookBean book_info2 = bookDetailSeriesItem.getBook_info();
            return jl5.h("series_book:", q0(obj, book_id, book_info2 != null ? book_info2.getBook_pic() : null));
        }
        if (obj instanceof HallRankDetail) {
            HallRankDetail hallRankDetail = (HallRankDetail) obj;
            int shelfId = hallRankDetail.getShelfId();
            String title = hallRankDetail.getTitle();
            int timeFilter = hallRankDetail.getTimeFilter();
            StringBuilder sbN = dv9.n(shelfId, "rank_tab:", ":", title, ":");
            sbN.append(timeFilter);
            return sbN.toString();
        }
        if (obj instanceof xf4) {
            xf4 xf4Var = (xf4) obj;
            HallBookShelf hallBookShelf = xf4Var.g;
            return jl5.e(hallBookShelf != null ? hallBookShelf.getBs_id() : 0, xf4Var.f4561h, "see_all:", ":");
        }
        if (obj instanceof jg4) {
            jg4 jg4Var = (jg4) obj;
            int i2 = jg4Var.c;
            PreferenceEntryInfo userPreference = jg4Var.b.getUserPreference();
            return "staggered_preference:" + i2 + ":" + (userPreference != null ? Integer.valueOf(userPreference.getScene()) : null);
        }
        if (obj instanceof gg4) {
            gg4 gg4Var = (gg4) obj;
            HallBookBean hallBookBean2 = gg4Var.b;
            SeriesCombineInfo playList = hallBookBean2.getPlayList();
            if (playList == null || (id = playList.getId()) == null || (string = StringsKt.x0(id).toString()) == null || string.length() <= 0) {
                string = null;
            }
            HallBannerInfo hallPic = hallBookBean2.getHallPic();
            if (hallPic != null) {
                int id2 = hallPic.getId();
                Integer numValueOf = Integer.valueOf(id2);
                if (id2 > 0) {
                    num = numValueOf;
                }
            }
            if (string != null) {
                strConcat = "playlist:".concat(string);
            } else if (num != null) {
                strConcat = "banner:" + num;
            } else {
                strConcat = ReportManager.KEY_SLOT;
            }
            String name = obj.getClass().getName();
            int i3 = gg4Var.c;
            int i4 = gg4Var.a;
            StringBuilder sb = new StringBuilder();
            sb.append(name);
            sb.append(":");
            sb.append(i3);
            sb.append(":");
            sb.append(i4);
            return dv9.l(sb, ":", strConcat);
        }
        if (obj instanceof com.newleaf.app.android.victor.hall.discover.viewmodel.d) {
            com.newleaf.app.android.victor.hall.discover.viewmodel.d dVar = (com.newleaf.app.android.victor.hall.discover.viewmodel.d) obj;
            HallBookBean hallBookBean3 = dVar.b;
            String name2 = obj.getClass().getName();
            int i5 = dVar.c;
            int i6 = dVar.a;
            int content_type = hallBookBean3.getContent_type();
            int ranking_rule = hallBookBean3.getRanking_rule();
            Integer ranking_period = hallBookBean3.getRanking_period();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(name2);
            sb2.append(":");
            sb2.append(i5);
            sb2.append(":");
            sb2.append(i6);
            v10.p(content_type, ranking_rule, ":rank:", ":", sb2);
            sb2.append(":");
            sb2.append(ranking_period);
            return sb2.toString();
        }
        if (obj instanceof cg4) {
            cg4 cg4Var = (cg4) obj;
            HallBookBean hallBookBean4 = cg4Var.b;
            String book_id2 = hallBookBean4 != null ? hallBookBean4.getBook_id() : null;
            String book_pic = hallBookBean4 != null ? hallBookBean4.getBook_pic() : null;
            String name3 = obj.getClass().getName();
            int i7 = cg4Var.c;
            int i8 = cg4Var.a;
            String strQ0 = q0(obj, book_id2, book_pic);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(name3);
            sb3.append(":");
            sb3.append(i7);
            sb3.append(":");
            sb3.append(i8);
            return dv9.l(sb3, ":", strQ0);
        }
        if (obj instanceof ot2) {
            ot2 ot2Var = (ot2) obj;
            TagBean tagBean = ot2Var.a;
            int i9 = ot2Var.b;
            int i10 = ot2Var.e;
            String tagId = tagBean.getTagId();
            if (tagId == null && (tagId = tagBean.getTagName()) == null) {
                tagId = tagBean.getGenreListText();
            }
            StringBuilder sbM = jl5.m(i9, i10, "tag:", ":", ":");
            sbM.append(tagId);
            return sbM.toString();
        }
        if (!(obj instanceof lt2)) {
            return do3.e(System.identityHashCode(obj), obj.getClass().getName(), ":");
        }
        lt2 lt2Var = (lt2) obj;
        TagBean tagBean2 = lt2Var.a;
        int i11 = lt2Var.b;
        int i12 = lt2Var.d;
        String tagId2 = tagBean2.getTagId();
        if (tagId2 == null && (tagId2 = tagBean2.getTagName()) == null) {
            tagId2 = tagBean2.getGenreListText();
        }
        StringBuilder sbM2 = jl5.m(i11, i12, "tag_v2:", ":", ":");
        sbM2.append(tagId2);
        return sbM2.toString();
    }

    public static boolean q(JSONObject jSONObject, en5 en5Var, JSONArray jSONArray, kw4 kw4Var, boolean z) throws JSONException {
        en5Var.getClass();
        jSONArray.getClass();
        kw4Var.getClass();
        String str = en5Var.a;
        String string = jSONObject.getString("launch_id");
        string.getClass();
        gw4 gw4Var = new gw4(str, string, en5Var.b, jSONObject, en5Var, jSONArray, z);
        mw4.a(gw4Var);
        boolean zA = gw4Var.a();
        c cVar = kw4Var.g;
        if (!zA) {
            cVar.j(gw4Var.b(), gw4Var.e());
            return true;
        }
        String strB = gw4Var.b();
        JSONObject jSONObjectE = gw4Var.e();
        synchronized (cVar) {
            strB.getClass();
            jSONObjectE.getClass();
            if (!c.n.matches(strB)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            cVar.b();
            JSONObject jSONObject2 = (JSONObject) cVar.f.get(strB);
            if (jSONObject2 == null) {
                return false;
            }
            jSONObjectE.put("created_at_ms", jSONObject2.optLong("created_at_ms"));
            cVar.n(strB, jSONObjectE);
            return true;
        }
    }

    public static final String q0(Object obj, String str, String str2) {
        if (str == null || str.length() == 0) {
            return (str2 == null || str2.length() == 0) ? String.valueOf(System.identityHashCode(obj)) : str2;
        }
        return str;
    }

    public static int r(Context context, String str) {
        int iC;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) != -1) {
            String strD = zw.d(str);
            if (strD != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int iMyUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (iMyUid2 == iMyUid && Objects.equals(packageName2, packageName) && Build.VERSION.SDK_INT >= 29) {
                    AppOpsManager appOpsManagerC = ax.c(context);
                    iC = ax.a(appOpsManagerC, strD, Binder.getCallingUid(), packageName);
                    if (iC == 0) {
                        iC = ax.a(appOpsManagerC, strD, iMyUid, ax.b(context));
                    }
                } else {
                    iC = zw.c((AppOpsManager) zw.a(context, AppOpsManager.class), strD, packageName);
                }
                if (iC != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v8, types: [kotlin.ranges.IntRange, kotlin.ranges.a] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v13, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v28, types: [java.util.ArrayList] */
    public static boolean r0(ObservableListMultiTypeAdapter observableListMultiTypeAdapter, List list) {
        Object objH;
        ?? arrayList;
        list.getClass();
        List<Object> items = observableListMultiTypeAdapter.getItems();
        if (items != list) {
            if (items.isEmpty() && list.isEmpty()) {
                observableListMultiTypeAdapter.setItems(list);
                return false;
            }
            List<? extends Object> listQ0 = CollectionsKt.q0(list);
            List listQ1 = CollectionsKt.q0(items);
            if (listQ1.size() == listQ0.size() && listQ1.size() == listQ0.size()) {
                ?? G = cd1.g(listQ1);
                if (!(G instanceof Collection) || !((Collection) G).isEmpty()) {
                    e05 e05VarB = G.iterator();
                    while (true) {
                        if (e05VarB.c) {
                            int iNextInt = e05VarB.nextInt();
                            if (p(listQ1.get(iNextInt)).equals(p(listQ0.get(iNextInt))) && j(listQ1.get(iNextInt), listQ0.get(iNextInt))) {
                            }
                        }
                    }
                }
                observableListMultiTypeAdapter.setItems(listQ0);
                int i2 = 0;
                for (Object obj : listQ0) {
                    int i3 = i2 + 1;
                    HallBookBean hallBookBean = null;
                    if (i2 < 0) {
                        cd1.n();
                        throw null;
                    }
                    if (obj instanceof od9) {
                        List listJ = cd1.j(((od9) obj).c);
                        arrayList = new ArrayList();
                        for (Object obj2 : listJ) {
                            if (((String) obj2).length() > 0) {
                                arrayList.add(obj2);
                            }
                        }
                    } else if (obj instanceof HallActorRankBean) {
                        List listJ2 = cd1.j(((HallActorRankBean) obj).getActor_pic());
                        arrayList = new ArrayList();
                        for (Object obj3 : listJ2) {
                            if (((String) obj3).length() > 0) {
                                arrayList.add(obj3);
                            }
                        }
                    } else if (obj instanceof BookDetailSeriesItem) {
                        HallBookBean book_info = ((BookDetailSeriesItem) obj).getBook_info();
                        List listJ3 = cd1.j(book_info != null ? book_info.getBook_pic() : null);
                        arrayList = new ArrayList();
                        for (Object obj4 : listJ3) {
                            if (((String) obj4).length() > 0) {
                                arrayList.add(obj4);
                            }
                        }
                    } else {
                        if (obj instanceof HallBookBean) {
                            hallBookBean = (HallBookBean) obj;
                        } else if (obj instanceof cg4) {
                            hallBookBean = ((cg4) obj).b;
                        }
                        if (hallBookBean == null) {
                            arrayList = EmptyList.INSTANCE;
                        } else {
                            ListBuilder listBuilderA = a.a();
                            listBuilderA.add(hallBookBean.getBook_pic());
                            listBuilderA.add(hallBookBean.getStatic_pic());
                            listBuilderA.add(hallBookBean.getGif_pic());
                            listBuilderA.addAll(k0(hallBookBean.getSeries()));
                            listBuilderA.addAll(g0(hallBookBean.getRank_list()));
                            List<HallActorRankBean> actor_rank_list = hallBookBean.getActor_rank_list();
                            if (actor_rank_list == null) {
                                actor_rank_list = EmptyList.INSTANCE;
                            }
                            List<HallActorRankBean> list2 = actor_rank_list;
                            ArrayList arrayList2 = new ArrayList(dd1.o(list2, 10));
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(((HallActorRankBean) it.next()).getActor_pic());
                            }
                            listBuilderA.addAll(arrayList2);
                            ArrayList arrayListM = CollectionsKt.M(listBuilderA.build());
                            arrayList = new ArrayList();
                            int size = arrayListM.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj5 = arrayListM.get(i4);
                                i4++;
                                if (((String) obj5).length() > 0) {
                                    arrayList.add(obj5);
                                }
                            }
                        }
                    }
                    if (!((Collection) arrayList).isEmpty()) {
                        Iterable<String> iterable = (Iterable) arrayList;
                        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                            for (String str : iterable) {
                                Set set = x94.a;
                                if ((str == null || str.length() == 0) ? false : x94.a.contains(str)) {
                                    observableListMultiTypeAdapter.notifyItemChanged(i2);
                                    break;
                                }
                            }
                        }
                    }
                    i2 = i3;
                }
            }
            try {
                px8 px8Var = Result.Companion;
                objH = Result.m806constructorimpl(n39.c(new zf4(listQ1, listQ0), false));
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            observableListMultiTypeAdapter.setItems(listQ0);
            if (Result.m813isSuccessimpl(objH)) {
                on2 on2Var = (on2) objH;
                on2Var.getClass();
                on2Var.a(new oz6(observableListMultiTypeAdapter, 4));
            }
            if (Result.m809exceptionOrNullimpl(objH) == null) {
                return true;
            }
            observableListMultiTypeAdapter.notifyDataSetChanged();
            return true;
        }
        return false;
    }

    public static final void s0(ObservableListMultiTypeAdapter observableListMultiTypeAdapter, List list) {
        list.getClass();
        observableListMultiTypeAdapter.setItems(CollectionsKt.q0(list));
        observableListMultiTypeAdapter.notifyDataSetChanged();
    }

    public static final az4 t0(wy4 wy4Var) {
        wy4Var.getClass();
        return new az4(wy4Var.a, wy4Var.b, wy4Var.c, wy4Var.d);
    }

    public static int u(oi1 oi1Var, oi1 oi1Var2) {
        oi1Var2.getClass();
        long jC = oi1Var.c(oi1Var2);
        d33.b.getClass();
        return d33.d(jC, 0L);
    }

    public static boolean v(File file, Resources resources, int i2) throws Throwable {
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i2);
            try {
                boolean zW = w(file, inputStreamOpenRawResource);
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (IOException unused) {
                    }
                }
                return zW;
            } catch (Throwable th) {
                th = th;
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpenRawResource = null;
        }
    }

    public static final String v0(String str) {
        str.getClass();
        return "<script type='application/javascript'>" + str + "</script>";
    }

    public static boolean w(File file, InputStream inputStream) throws Throwable {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i2 = inputStream.read(bArr);
                        if (i2 != -1) {
                            fileOutputStream2.write(bArr, 0, i2);
                        } else {
                            try {
                                break;
                            } catch (IOException unused) {
                            }
                        }
                    }
                    fileOutputStream2.close();
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return true;
                } catch (IOException e2) {
                    e = e2;
                    fileOutputStream = fileOutputStream2;
                    Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static final uq1 x(CoroutineContext coroutineContext, al1 al1Var) {
        xj6 xj6Var = xj6.f4567h;
        if (coroutineContext.get(xj6Var) == null) {
            CoroutineContext coroutineContextH = ((d) al1Var).b.h();
            return abc.b(coroutineContextH.plus(new yh5((xh5) coroutineContextH.get(xj6Var))).plus(coroutineContext));
        }
        yh5 yh5VarA = kotlinx.coroutines.c.a();
        yh5VarA.e0(new sj1(new IllegalArgumentException("CoroutineContext supplied to rememberCoroutineScope may not include a parent job")));
        return abc.b(yh5VarA);
    }

    public static Intent x0(String str, String str2, Map map) {
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").authority("play.google.com").path("store/apps/details").appendQueryParameter("id", str).appendQueryParameter("referrer", str2);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                if (!str3.equals("id") && !str3.equals("referrer")) {
                    builderAppendQueryParameter.appendQueryParameter(str3, (String) entry.getValue());
                }
            }
        }
        Intent intent = new Intent("android.intent.action.VIEW", builderAppendQueryParameter.build());
        intent.setPackage("com.android.vending");
        return intent;
    }

    public static boolean y(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static Intent y0(String str, String str2, String str3, Map map) {
        Intent intent = new Intent("android.intent.action.VIEW", z0(str, str2, map));
        intent.setPackage("com.android.vending");
        intent.putExtra("overlay", true);
        intent.putExtra("callerId", str3);
        intent.putExtra("hsdp_caller_source", "hpoa");
        return intent;
    }

    public static String z(ByteString byteString) {
        StringBuilder sb = new StringBuilder(byteString.size());
        for (int i2 = 0; i2 < byteString.size(); i2++) {
            byte bByteAt = byteString.byteAt(i2);
            if (bByteAt == 34) {
                sb.append("\\\"");
            } else if (bByteAt == 39) {
                sb.append("\\'");
            } else if (bByteAt != 92) {
                switch (bByteAt) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bByteAt < 32 || bByteAt > 126) {
                            sb.append('\\');
                            sb.append((char) (((bByteAt >>> 6) & 3) + 48));
                            sb.append((char) (((bByteAt >>> 3) & 7) + 48));
                            sb.append((char) ((bByteAt & 7) + 48));
                        } else {
                            sb.append((char) bByteAt);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static Uri z0(String str, String str2, Map map) {
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").authority("play.google.com").path(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D).appendQueryParameter("id", str).appendQueryParameter("referrer", str2);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                if (!str3.equals("id") && !str3.equals("referrer")) {
                    builderAppendQueryParameter.appendQueryParameter(str3, (String) entry.getValue());
                }
            }
        }
        return builderAppendQueryParameter.build();
    }

    public abstract InputFilter[] C(InputFilter[] inputFilterArr);

    public abstract float J(dh2 dh2Var);

    public int K(View view) {
        return 0;
    }

    public int M() {
        return 0;
    }

    public abstract boolean S();

    public abstract void b0(int i2);

    public abstract void c0(View view, int i2, int i3);

    public abstract void d0(View view, float f2, float f3);

    public abstract void m0(boolean z);

    public abstract void n0(boolean z);

    public abstract void p0(dh2 dh2Var, float f2);

    public abstract int s(int i2, View view);

    public abstract int t(int i2, View view);

    public abstract boolean u0(int i2, View view);

    public abstract TransformationMethod w0(TransformationMethod transformationMethod);

    public void Z() {
    }

    public void Y(int i2, int i3) {
    }

    public void a0(int i2, View view) {
    }
}
