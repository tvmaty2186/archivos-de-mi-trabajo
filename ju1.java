package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.focus.d;
import androidx.compose.ui.node.e;
import androidx.compose.ui.node.f;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.facebook.internal.instrument.InstrumentData$Type;
import com.facebook.j0;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.library.activity.HistoryViewAllActivity;
import com.newleaf.app.android.victor.library.activity.NewHistoryViewAllActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import io.bidmachine.media3.common.ParserException;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.reflect.KClass;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.internal.WriteMode;
import org.json.JSONArray;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ju1 implements ku0 {
    public static final int[] a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, VttCssStyle.STYLE_HAS_SHADOW_WIDTH};
    public static final oya b = new oya(10);
    public static final l57 c = new l57(21);
    public static final String[] d = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] e = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] f = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static final long A(int i2) {
        return I(4294967296L, i2);
    }

    public static final void B(d dVar) {
        FocusStateImpl focusStateImpl;
        switch (hu3.$EnumSwitchMapping$0[dVar.e.ordinal()]) {
            case 1:
            case 5:
            case 6:
                focusStateImpl = FocusStateImpl.Active;
                break;
            case 2:
                focusStateImpl = FocusStateImpl.Captured;
                break;
            case 3:
            case 4:
                j2b.h("Granting focus to a deactivated node.");
                return;
            default:
                l2c.g();
                return;
        }
        dVar.J(focusStateImpl);
    }

    public static boolean C(ConnectivityManager connectivityManager) {
        return connectivityManager.isActiveNetworkMetered();
    }

    public static final boolean D(Context context) {
        context.getClass();
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static final boolean E(long j) {
        dba[] dbaVarArr = cba.b;
        return (j & 1095216660480L) == 0;
    }

    public static void F(Context context, String str) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) (xxa.a.a0() ? NewHistoryViewAllActivity.class : HistoryViewAllActivity.class));
        intent.putExtra("_pre_page_name", str);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    public static final rz4 G(File file) {
        InstrumentData$Type instrumentData$Type;
        file.getClass();
        rz4 rz4Var = new rz4();
        String name = file.getName();
        name.getClass();
        rz4Var.a = name;
        if (kotlin.text.d.y(name, "crash_log_", false)) {
            instrumentData$Type = InstrumentData$Type.CrashReport;
        } else if (kotlin.text.d.y(name, "shield_log_", false)) {
            instrumentData$Type = InstrumentData$Type.CrashShield;
        } else if (kotlin.text.d.y(name, "thread_check_log_", false)) {
            instrumentData$Type = InstrumentData$Type.ThreadCheck;
        } else if (kotlin.text.d.y(name, "analysis_log_", false)) {
            instrumentData$Type = InstrumentData$Type.Analysis;
        } else {
            instrumentData$Type = kotlin.text.d.y(name, "anr_log_", false) ? InstrumentData$Type.AnrReport : InstrumentData$Type.Unknown;
        }
        rz4Var.b = instrumentData$Type;
        JSONObject jSONObjectP = d12.P(name);
        if (jSONObjectP != null) {
            rz4Var.g = Long.valueOf(jSONObjectP.optLong("timestamp", 0L));
            rz4Var.d = jSONObjectP.optString("app_version", null);
            rz4Var.e = jSONObjectP.optString("reason", null);
            rz4Var.f = jSONObjectP.optString("callstack", null);
            rz4Var.c = jSONObjectP.optJSONArray("feature_names");
        }
        return rz4Var;
    }

    public static void H(Context context, cg4 cg4Var, String str, int i2, String str2) {
        String resolvedBookId;
        List<SeriesCombineBookInfo> list;
        context.getClass();
        str.getClass();
        SeriesCombineInfo playList = cg4Var.b.getPlayList();
        SeriesCombineBookInfo seriesCombineBookInfo = (playList == null || (list = playList.getList()) == null) ? null : (SeriesCombineBookInfo) CollectionsKt.firstOrNull(list);
        HallBookBean bookInfo = seriesCombineBookInfo != null ? seriesCombineBookInfo.getBookInfo() : null;
        String string = (seriesCombineBookInfo == null || (resolvedBookId = seriesCombineBookInfo.getResolvedBookId()) == null) ? null : StringsKt.x0(resolvedBookId).toString();
        if (StringsKt.V(str) || ((playList != null && playList.getViewStatus() == 1) || ((seriesCombineBookInfo != null && seriesCombineBookInfo.getBookStatus() == 2) || bookInfo == null || string == null || string.length() == 0 || bookInfo.getBook_type() != 1 || (bookInfo.is_preview() == 1 && !bookInfo.getHave_trailer())))) {
            rea.g(R.string.ugc_playlist_temporarily_unavailable);
            return;
        }
        String strL = ji1.l(String.valueOf(i2), "-1", "-1", cg4Var.d + 1, str, false, 50022, 1);
        c cVar = lt8.a;
        String t_book_id = bookInfo.getT_book_id();
        BookMarkInfo book_mark = bookInfo.getBook_mark();
        Integer numValueOf = book_mark != null ? Integer.valueOf(book_mark.getType()) : null;
        String report = bookInfo.getReport();
        String book_pic = bookInfo.getBook_pic();
        if (book_pic == null) {
            book_pic = "";
        }
        String str3 = string;
        c.j(cVar, "discover", str3, "discover", null, 50022, 0, t_book_id, null, strL, false, numValueOf, report, null, book_pic, cg4Var.l, i2, str2, 4232);
        a.f(context, str3, bookInfo.getBook_type(), "", null, "discover", false, 50022, strL, bookInfo.getStart_play(), null, null, bookInfo.getReport(), false, cg4Var.l, i2, str2, null, null, null, str, false, false, 467908952);
    }

    public static final long I(long j, float f2) {
        long jFloatToIntBits = j | (((long) Float.floatToIntBits(f2)) & 4294967295L);
        dba[] dbaVarArr = cba.b;
        return jFloatToIntBits;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    public static n3 J(b31 b31Var) {
        int i2;
        int i3;
        int i4 = b31Var.i(16);
        int i5 = b31Var.i(16);
        if (i5 == 65535) {
            i5 = b31Var.i(24);
            i2 = 7;
        } else {
            i2 = 4;
        }
        int i6 = i5 + i2;
        if (i4 == 44097) {
            i6 += 2;
        }
        if (b31Var.i(2) == 3) {
            do {
                b31Var.i(2);
            } while (b31Var.h());
        }
        int i7 = b31Var.i(10);
        if (b31Var.h() && b31Var.i(3) > 0) {
            b31Var.t(2);
        }
        int i8 = b31Var.h() ? 48000 : 44100;
        int i9 = b31Var.i(4);
        int[] iArr = a;
        int i10 = 0;
        if (i8 == 44100 && i9 == 13) {
            i3 = iArr[i9];
        } else if (i8 != 48000 || i9 >= 14) {
            i3 = 0;
        } else {
            int i11 = iArr[i9];
            int i12 = i7 % 5;
            if (i12 == 1) {
                if (i9 != 3 || i9 == 8) {
                    i3 = i11 + 1;
                } else {
                    i3 = i11;
                }
            } else if (i12 != 2) {
                if (i12 == 3) {
                    if (i9 != 3) {
                    }
                    i3 = i11 + 1;
                } else if (i12 == 4 && (i9 == 3 || i9 == 8 || i9 == 11)) {
                    i3 = i11 + 1;
                } else {
                    i3 = i11;
                }
            } else if (i9 == 8 || i9 == 11) {
                i3 = i11 + 1;
            } else {
                i3 = i11;
            }
        }
        return new n3(i8, i6, i3, i10);
    }

    public static wm K(com.airbnb.lottie.parser.moshi.c cVar, v16 v16Var) {
        return new wm(km5.a(cVar, v16Var, 1.0f, ib9.c, false), 0);
    }

    public static void L(b31 b31Var, m3 m3Var) throws ParserException {
        int i2 = b31Var.i(5);
        b31Var.t(2);
        if (b31Var.h()) {
            b31Var.t(5);
        }
        if (i2 >= 7 && i2 <= 10) {
            b31Var.s();
        }
        if (b31Var.h()) {
            int i3 = b31Var.i(3);
            if (m3Var.a == -1 && i2 >= 0 && i2 <= 15 && (i3 == 0 || i3 == 1)) {
                m3Var.a = i2;
            }
            if (b31Var.h()) {
                Y(b31Var);
            }
        }
    }

    public static void M(b31 b31Var, m3 m3Var) throws ParserException {
        b31Var.t(2);
        boolean zH = b31Var.h();
        int i2 = b31Var.i(8);
        for (int i3 = 0; i3 < i2; i3++) {
            b31Var.t(2);
            if (b31Var.h()) {
                b31Var.t(5);
            }
            if (zH) {
                b31Var.t(24);
            } else {
                if (b31Var.h()) {
                    if (!b31Var.h()) {
                        b31Var.t(4);
                    }
                    m3Var.b = b31Var.i(6) + 1;
                }
                b31Var.t(4);
            }
        }
        if (b31Var.h()) {
            b31Var.t(3);
            if (b31Var.h()) {
                Y(b31Var);
            }
        }
    }

    public static xm N(com.airbnb.lottie.parser.moshi.a aVar, v16 v16Var, boolean z) {
        return new xm(km5.a(aVar, v16Var, z ? tya.c() : 1.0f, s57.c, false), 1);
    }

    public static wm O(com.airbnb.lottie.parser.moshi.c cVar, v16 v16Var, int i2) {
        a0b a0bVar = new a0b(2);
        a0bVar.b = i2;
        ArrayList arrayListA = km5.a(cVar, v16Var, 1.0f, a0bVar, false);
        for (int i3 = 0; i3 < arrayListA.size(); i3++) {
            hm5 hm5Var = (hm5) arrayListA.get(i3);
            ab4 ab4Var = (ab4) hm5Var.b;
            ab4 ab4Var2 = (ab4) hm5Var.c;
            if (ab4Var != null && ab4Var2 != null) {
                float[] fArr = ab4Var.a;
                int length = fArr.length;
                float[] fArr2 = ab4Var2.a;
                if (length != fArr2.length) {
                    int length2 = fArr.length + fArr2.length;
                    float[] fArr3 = new float[length2];
                    System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
                    System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
                    Arrays.sort(fArr3);
                    float f2 = Float.NaN;
                    int i4 = 0;
                    for (int i5 = 0; i5 < length2; i5++) {
                        float f3 = fArr3[i5];
                        if (f3 != f2) {
                            fArr3[i4] = f3;
                            i4++;
                            f2 = fArr3[i5];
                        }
                    }
                    float[] fArrCopyOfRange = Arrays.copyOfRange(fArr3, 0, i4);
                    hm5Var = new hm5(ab4Var.b(fArrCopyOfRange), ab4Var2.b(fArrCopyOfRange));
                }
            }
            arrayListA.set(i3, hm5Var);
        }
        return new wm(arrayListA, 1);
    }

    public static wm P(com.airbnb.lottie.parser.moshi.a aVar, v16 v16Var) {
        return new wm(km5.a(aVar, v16Var, 1.0f, mk3.u, false), 2);
    }

    public static hg3 Q(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!sa2.F(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw com.google.android.exoplayer2.ParserException.createForMalformedContainer("Couldn't find xmp metadata", null);
        }
        ImmutableList immutableListOf = ImmutableList.of();
        long j = -9223372036854775807L;
        loop0: do {
            xmlPullParserNewPullParser.next();
            if (sa2.F(xmlPullParserNewPullParser, "rdf:Description")) {
                int i2 = 0;
                for (int i3 = 0; i3 < 4; i3++) {
                    String strW = sa2.w(xmlPullParserNewPullParser, d[i3]);
                    if (strW != null) {
                        if (Integer.parseInt(strW) != 1) {
                            break loop0;
                        }
                        int i4 = 0;
                        while (true) {
                            if (i4 < 4) {
                                String strW2 = sa2.w(xmlPullParserNewPullParser, e[i4]);
                                if (strW2 != null) {
                                    j = Long.parseLong(strW2);
                                    if (j != -1) {
                                        break;
                                    }
                                    break;
                                }
                                i4++;
                            }
                            j = -9223372036854775807L;
                            break;
                        }
                        while (true) {
                            if (i2 >= 2) {
                                immutableListOf = ImmutableList.of();
                                break;
                            }
                            String strW3 = sa2.w(xmlPullParserNewPullParser, f[i2]);
                            if (strW3 != null) {
                                immutableListOf = ImmutableList.of(new sn6("image/jpeg", 0L, 0L), new sn6(MimeTypes.VIDEO_MP4, Long.parseLong(strW3), 0L));
                                break;
                            }
                            i2++;
                        }
                    }
                }
                return null;
            }
            if (sa2.F(xmlPullParserNewPullParser, "Container:Directory")) {
                immutableListOf = R(xmlPullParserNewPullParser, "Container", "Item");
            } else if (sa2.F(xmlPullParserNewPullParser, "GContainer:Directory")) {
                immutableListOf = R(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!sa2.E(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (immutableListOf.isEmpty()) {
            break loop0;
        }
        return new hg3(j, immutableListOf);
        return null;
    }

    public static ImmutableList R(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        ev4 ev4VarBuilder = ImmutableList.builder();
        String strConcat = str.concat(":Item");
        String strConcat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (sa2.F(xmlPullParser, strConcat)) {
                String strConcat3 = str2.concat(":Mime");
                String strConcat4 = str2.concat(":Semantic");
                String strConcat5 = str2.concat(":Length");
                String strConcat6 = str2.concat(":Padding");
                String strW = sa2.w(xmlPullParser, strConcat3);
                String strW2 = sa2.w(xmlPullParser, strConcat4);
                String strW3 = sa2.w(xmlPullParser, strConcat5);
                String strW4 = sa2.w(xmlPullParser, strConcat6);
                if (strW == null || strW2 == null) {
                    return ImmutableList.of();
                }
                ev4VarBuilder.d(new sn6(strW, strW3 != null ? Long.parseLong(strW3) : 0L, strW4 != null ? Long.parseLong(strW4) : 0L));
            }
        } while (!sa2.E(xmlPullParser, strConcat2));
        return ev4VarBuilder.b();
    }

    public static wm S(com.airbnb.lottie.parser.moshi.c cVar, v16 v16Var) {
        return new wm(km5.a(cVar, v16Var, tya.c(), q57.d, true), 3);
    }

    public static si5 T(byte[] bArr) {
        UUID[] uuidArr;
        gl7 gl7Var = new gl7(bArr);
        if (gl7Var.c < 32) {
            return null;
        }
        gl7Var.F(0);
        int iA = gl7Var.a();
        int iG = gl7Var.g();
        if (iG != iA) {
            te6.J0("Advertised atom size (" + iG + ") does not match buffer size: " + iA);
            return null;
        }
        int iG2 = gl7Var.g();
        if (iG2 != 1886614376) {
            ij6.t(iG2, "Atom type is not pssh: ");
            return null;
        }
        int iC = or0.c(gl7Var.g());
        if (iC > 1) {
            ij6.t(iC, "Unsupported pssh version: ");
            return null;
        }
        UUID uuid = new UUID(gl7Var.n(), gl7Var.n());
        if (iC == 1) {
            int iX = gl7Var.x();
            uuidArr = new UUID[iX];
            for (int i2 = 0; i2 < iX; i2++) {
                uuidArr[i2] = new UUID(gl7Var.n(), gl7Var.n());
            }
        } else {
            uuidArr = null;
        }
        int iX2 = gl7Var.x();
        int iA2 = gl7Var.a();
        if (iX2 == iA2) {
            byte[] bArr2 = new byte[iX2];
            gl7Var.e(bArr2, 0, iX2);
            return new si5(uuid, iC, bArr2, uuidArr);
        }
        te6.J0("Atom data size (" + iX2 + ") does not match the bytes left: " + iA2);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0031 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void U(Resources.Theme theme) {
        Method method;
        if (Build.VERSION.SDK_INT >= 29) {
            bx8.a(theme);
            return;
        }
        synchronized (r34.f4009i) {
            if (r34.k) {
                method = r34.j;
                if (method != null) {
                    method.invoke(theme, null);
                }
            } else {
                try {
                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                    r34.j = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (NoSuchMethodException e2) {
                    Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e2);
                }
                r34.k = true;
                method = r34.j;
                if (method != null) {
                    try {
                        method.invoke(theme, null);
                    } catch (IllegalAccessException | InvocationTargetException e3) {
                        Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e3);
                        r34.j = null;
                    }
                }
            }
            throw th;
        }
    }

    public static final void V(d dVar) {
        e eVar;
        mi7 mi7Var;
        e eVar2;
        f fVar = dVar.l;
        if (((fVar == null || (eVar2 = fVar.e) == null) ? null : eVar2.g) == null) {
            dVar.m = true;
        }
        switch (hu3.$EnumSwitchMapping$0[dVar.e.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                nt3 nt3Var = dVar.g;
                if (nt3Var != null) {
                    nt3Var.f();
                }
                break;
            case 5:
                if (o(dVar)) {
                    B(dVar);
                }
                break;
            case 6:
                d dVar2 = dVar.c;
                if (dVar2 == null) {
                    f fVar2 = dVar.l;
                    if (fVar2 == null || (eVar = fVar2.e) == null || (mi7Var = eVar.g) == null) {
                        j2b.h("Owner not initialized.");
                    } else if (mi7Var.requestFocus()) {
                        B(dVar);
                    }
                } else {
                    W(dVar2, dVar);
                }
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final boolean W(d dVar, d dVar2) {
        e eVar;
        mi7 mi7Var;
        if (!dVar.d.f(dVar2)) {
            j2b.h("Non child node cannot request focus.");
            return false;
        }
        switch (hu3.$EnumSwitchMapping$0[dVar.e.ordinal()]) {
            case 1:
                dVar.J(FocusStateImpl.ActiveParent);
                dVar.f = dVar2;
                B(dVar2);
                return true;
            case 2:
                return false;
            case 3:
                b(dVar);
                boolean zW = W(dVar, dVar2);
                r(dVar);
                return zW;
            case 4:
                if (dVar.f == null) {
                    dVar.f = dVar2;
                    B(dVar2);
                    return true;
                }
                if (o(dVar)) {
                    dVar.f = dVar2;
                    B(dVar2);
                    return true;
                }
                return false;
            case 5:
                if (o(dVar)) {
                    dVar.f = dVar2;
                    B(dVar2);
                    return true;
                }
                return false;
            case 6:
                d dVar3 = dVar.c;
                if (dVar3 == null) {
                    f fVar = dVar.l;
                    if (fVar == null || (eVar = fVar.e) == null || (mi7Var = eVar.g) == null) {
                        j2b.h("Owner not initialized.");
                        return false;
                    }
                    if (mi7Var.requestFocus()) {
                        dVar.J(FocusStateImpl.Active);
                        return W(dVar, dVar2);
                    }
                }
                if (dVar3 != null && W(dVar3, dVar)) {
                    return W(dVar, dVar2);
                }
                return false;
            default:
                l2c.g();
                return false;
        }
    }

    public static final mi7 X(e eVar) {
        eVar.getClass();
        mi7 mi7Var = eVar.g;
        if (mi7Var != null) {
            return mi7Var;
        }
        j2b.h("LayoutNode should be attached to an owner");
        return null;
    }

    public static void Y(b31 b31Var) throws ParserException {
        int i2 = b31Var.i(6);
        if (i2 < 2 || i2 > 42) {
            throw ParserException.createForUnsupportedContainerFeature(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(i2)));
        }
        b31Var.t(i2 * 8);
    }

    public static final WriteMode Z(fj5 fj5Var, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        c94 kind = serialDescriptor.getKind();
        if (kind instanceof p28) {
            return WriteMode.POLY_OBJ;
        }
        if (Intrinsics.b(kind, pz9.s)) {
            return WriteMode.LIST;
        }
        if (!Intrinsics.b(kind, pz9.t)) {
            return WriteMode.OBJ;
        }
        SerialDescriptor serialDescriptorM = m(serialDescriptor.d(0), fj5Var.b);
        c94 kind2 = serialDescriptorM.getKind();
        if ((kind2 instanceof l68) || Intrinsics.b(kind2, cc9.r)) {
            return WriteMode.MAP;
        }
        if (fj5Var.a.d) {
            return WriteMode.LIST;
        }
        throw in7.e(serialDescriptorM);
    }

    public static Object a(wq6 wq6Var) {
        if (wq6Var == null) {
            return null;
        }
        return wq6Var.getElement();
    }

    public static i93 a0(int i2, uj3 uj3Var) {
        return new i93(new n38(i2), 3, uj3Var, b);
    }

    public static final void b(d dVar) {
        dVar.getClass();
        int i2 = hu3.$EnumSwitchMapping$0[dVar.e.ordinal()];
        if (i2 == 3) {
            dVar.J(FocusStateImpl.Inactive);
        } else {
            if (i2 != 4) {
                return;
            }
            dVar.J(FocusStateImpl.ActiveParent);
        }
    }

    public static X509Certificate b0(Signature signature, X509TrustManager x509TrustManager, List list, byte[] bArr, byte[] bArr2) throws SignatureException, InvalidKeyException {
        boolean zVerify;
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
            X509Certificate[] x509CertificateArr = new X509Certificate[list.size()];
            Iterator it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(new ByteArrayInputStream(d12.q((String) it.next())));
                if (!(certificateGenerateCertificate instanceof X509Certificate)) {
                    return null;
                }
                x509CertificateArr[i2] = (X509Certificate) certificateGenerateCertificate;
                i2++;
            }
            x509TrustManager.checkServerTrusted(x509CertificateArr, "RSA");
            signature.initVerify(x509CertificateArr[0].getPublicKey());
            signature.update(bArr2);
            try {
                zVerify = signature.verify(bArr);
            } catch (SignatureException unused) {
                zVerify = false;
            }
            if (zVerify) {
                return x509CertificateArr[0];
            }
            return null;
        } catch (CertificateException unused2) {
            return null;
        }
    }

    public static void c(AtomicLong atomicLong, long j) {
        long j2;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MAX_VALUE) {
                return;
            }
        } while (!atomicLong.compareAndSet(j2, d(j2, j)));
    }

    public static final boolean c0(PublicKey publicKey, String str, String str2) {
        publicKey.getClass();
        str2.getClass();
        try {
            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initVerify(publicKey);
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            bytes.getClass();
            signature.update(bytes);
            byte[] bArrDecode = Base64.decode(str2, 8);
            bArrDecode.getClass();
            return signature.verify(bArrDecode);
        } catch (Exception unused) {
            return false;
        }
    }

    public static long d(long j, long j2) {
        long j3 = j + j2;
        if (j3 < 0) {
            return Long.MAX_VALUE;
        }
        return j3;
    }

    public static boolean g(ViewGroup viewGroup, View view) {
        ViewParent parent = view.getParent();
        if (!(parent instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup2 = (ViewGroup) parent;
        return viewGroup2.equals(viewGroup) || g(viewGroup, viewGroup2);
    }

    public static final rz4 h(String str, String str2) {
        rz4 rz4Var = new rz4();
        rz4Var.b = InstrumentData$Type.AnrReport;
        Context contextA = j0.a();
        String str3 = null;
        try {
            PackageInfo packageInfo = contextA.getPackageManager().getPackageInfo(contextA.getPackageName(), 0);
            if (packageInfo != null) {
                str3 = packageInfo.versionName;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        rz4Var.d = str3;
        rz4Var.e = str;
        rz4Var.f = str2;
        Long lValueOf = Long.valueOf(System.currentTimeMillis() / 1000);
        rz4Var.g = lValueOf;
        StringBuffer stringBuffer = new StringBuffer("anr_log_");
        stringBuffer.append(String.valueOf(lValueOf));
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        string.getClass();
        rz4Var.a = string;
        return rz4Var;
    }

    public static final rz4 i(Throwable th, InstrumentData$Type instrumentData$Type) {
        String str;
        instrumentData$Type.getClass();
        rz4 rz4Var = new rz4();
        rz4Var.b = instrumentData$Type;
        Context contextA = j0.a();
        String string = null;
        Throwable th2 = null;
        try {
            PackageInfo packageInfo = contextA.getPackageManager().getPackageInfo(contextA.getPackageName(), 0);
            str = packageInfo == null ? null : packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        rz4Var.d = str;
        rz4Var.e = th == null ? null : th.getCause() == null ? th.toString() : String.valueOf(th.getCause());
        if (th != null) {
            JSONArray jSONArray = new JSONArray();
            while (th != null && th != th2) {
                StackTraceElement[] stackTrace = th.getStackTrace();
                stackTrace.getClass();
                for (StackTraceElement stackTraceElement : stackTrace) {
                    jSONArray.put(stackTraceElement.toString());
                }
                th2 = th;
                th = th.getCause();
            }
            string = jSONArray.toString();
        }
        rz4Var.f = string;
        Long lValueOf = Long.valueOf(System.currentTimeMillis() / 1000);
        rz4Var.g = lValueOf;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(instrumentData$Type.getLogPrefix());
        stringBuffer.append(String.valueOf(lValueOf));
        stringBuffer.append(".json");
        String string2 = stringBuffer.toString();
        string2.getClass();
        rz4Var.a = string2;
        return rz4Var;
    }

    public static byte[] j(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            byteBufferAllocate.putInt(0);
        } else {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    public static final float k(long j, long j2, long j3, float f2) {
        long jR = in7.r(kd1.a(j, f2), j3);
        float fX0 = in7.x0(in7.r(j2, jR)) + 0.05f;
        float fX1 = in7.x0(jR) + 0.05f;
        return Math.max(fX0, fX1) / Math.min(fX0, fX1);
    }

    public static final SerialDescriptor m(SerialDescriptor serialDescriptor, oc2 oc2Var) {
        serialDescriptor.getClass();
        oc2Var.getClass();
        if (!Intrinsics.b(serialDescriptor.getKind(), bc9.r)) {
            return serialDescriptor.isInline() ? m(serialDescriptor.d(0), oc2Var) : serialDescriptor;
        }
        KClass kClassU = w34.u(serialDescriptor);
        if (kClassU == null) {
            return serialDescriptor;
        }
        oc2.h(oc2Var, kClassU);
        return serialDescriptor;
    }

    public static final void n(long j) {
        if (E(j)) {
            zg0.p("Cannot perform operation for Unspecified type.");
        }
    }

    public static final boolean o(d dVar) {
        d dVar2 = dVar.f;
        if (dVar2 == null) {
            zg0.p("Required value was null.");
            return false;
        }
        if (!p(dVar2, false)) {
            return false;
        }
        dVar.f = null;
        return true;
    }

    public static final boolean p(d dVar, boolean z) {
        dVar.getClass();
        switch (hu3.$EnumSwitchMapping$0[dVar.e.ordinal()]) {
            case 1:
                dVar.J(FocusStateImpl.Inactive);
                return true;
            case 2:
                if (z) {
                    dVar.J(FocusStateImpl.Inactive);
                }
                return z;
            case 3:
            case 6:
                return true;
            case 4:
                if (o(dVar)) {
                    dVar.J(FocusStateImpl.Deactivated);
                    return true;
                }
                return false;
            case 5:
                if (o(dVar)) {
                    dVar.J(FocusStateImpl.Inactive);
                    return true;
                }
                return false;
            default:
                l2c.g();
                return false;
        }
    }

    public static final zq1 q(String str, Enum[] enumArr, String[] strArr, Annotation[][] annotationArr) {
        enumArr.getClass();
        ca3 ca3Var = new ca3(str, enumArr.length);
        int length = enumArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            Enum r5 = enumArr[i2];
            int i4 = i3 + 1;
            String strName = (String) oz.B(i3, strArr);
            if (strName == null) {
                strName = r5.name();
            }
            ca3Var.j(strName, false);
            Annotation[] annotationArr2 = (Annotation[]) oz.B(i3, annotationArr);
            if (annotationArr2 != null) {
                for (Annotation annotation : annotationArr2) {
                    annotation.getClass();
                    int i5 = ca3Var.d;
                    List[] listArr = ca3Var.f;
                    List arrayList = listArr[i5];
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                        listArr[ca3Var.d] = arrayList;
                    }
                    arrayList.add(annotation);
                }
            }
            i2++;
            i3 = i4;
        }
        zq1 zq1Var = new zq1(str, enumArr);
        zq1Var.c = ca3Var;
        return zq1Var;
    }

    public static final void r(d dVar) {
        e eVar;
        mi7 mi7Var;
        rt3 focusManager;
        dVar.getClass();
        int i2 = hu3.$EnumSwitchMapping$0[dVar.e.ordinal()];
        if (i2 != 1 && i2 != 2) {
            if (i2 == 5) {
                dVar.J(FocusStateImpl.DeactivatedParent);
                return;
            } else {
                if (i2 != 6) {
                    return;
                }
                dVar.J(FocusStateImpl.Deactivated);
                return;
            }
        }
        f fVar = dVar.l;
        if (fVar != null && (eVar = fVar.e) != null && (mi7Var = eVar.g) != null && (focusManager = mi7Var.getFocusManager()) != null) {
            ((androidx.compose.ui.focus.c) focusManager).a(true);
        }
        dVar.J(FocusStateImpl.Deactivated);
    }

    public static final int s(int i2, ArrayList arrayList) {
        byte b2;
        arrayList.getClass();
        int size = arrayList.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            qk7 qk7Var = (qk7) arrayList.get(i4);
            if (qk7Var.b > i2) {
                b2 = 1;
            } else {
                b2 = qk7Var.c <= i2 ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i3 = i4 + 1;
            } else {
                if (b2 <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final int t(int i2, ArrayList arrayList) {
        byte b2;
        arrayList.getClass();
        int size = arrayList.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            qk7 qk7Var = (qk7) arrayList.get(i4);
            if (qk7Var.d > i2) {
                b2 = 1;
            } else {
                b2 = qk7Var.e <= i2 ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i3 = i4 + 1;
            } else {
                if (b2 <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final int u(ArrayList arrayList, float f2) {
        byte b2;
        arrayList.getClass();
        int size = arrayList.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            qk7 qk7Var = (qk7) arrayList.get(i3);
            if (qk7Var.f > f2) {
                b2 = 1;
            } else {
                b2 = qk7Var.g <= f2 ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i2 = i3 + 1;
            } else {
                if (b2 <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static void v(int i2, gl7 gl7Var) {
        gl7Var.C(7);
        byte[] bArr = gl7Var.a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i2 >> 16) & 255);
        bArr[5] = (byte) ((i2 >> 8) & 255);
        bArr[6] = (byte) (i2 & 255);
    }

    public static final PublicKey x(String str) throws InvalidKeySpecException {
        byte[] bArrDecode = Base64.decode(kotlin.text.d.u(kotlin.text.d.u(kotlin.text.d.u(str, "\n", "", false), "-----BEGIN PUBLIC KEY-----", "", false), "-----END PUBLIC KEY-----", "", false), 0);
        bArrDecode.getClass();
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArrDecode));
        publicKeyGeneratePublic.getClass();
        return publicKeyGeneratePublic;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String y(String str) {
        str.getClass();
        URL url = new URL("https", "www." + j0.r, "/.well-known/oauth/openid/keys/");
        ReentrantLock reentrantLock = new ReentrantLock();
        Condition conditionNewCondition = reentrantLock.newCondition();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        j0.d().execute(new vc(url, ref$ObjectRef, str, reentrantLock, conditionNewCondition, 6));
        reentrantLock.lock();
        try {
            conditionNewCondition.await(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, TimeUnit.MILLISECONDS);
            return (String) ref$ObjectRef.element;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final long z(double d2) {
        return I(4294967296L, (float) d2);
    }

    public abstract boolean e(Object obj, Object obj2);

    public abstract boolean f(Object obj, Object obj2);

    public abstract Object w(Object obj, Object obj2);
}
