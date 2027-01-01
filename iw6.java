package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.icu.util.ULocale;
import android.media.MediaFormat;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.compose.runtime.ComposeRuntimeError;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import androidx.fragment.app.FragmentActivity;
import com.appsflyer.AppsFlyerProperties;
import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.soloader.SoLoader;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.dialog.TestDialogActivity;
import com.newleaf.app.android.victor.dialog.g;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.login.rstvauth.RstvAuthActivity;
import com.newleaf.app.android.victor.manager.l;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.media3.common.ParserException;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.encoding.Encoder;
import okio.ByteString;
import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class iw6 {
    public static jw6 a;
    public static final kf7 b = new kf7("provider");
    public static final kf7 c = new kf7("provider");
    public static final kf7 d = new kf7("compositionLocalMap");
    public static final kf7 e = new kf7("providers");
    public static final kf7 f = new kf7("reference");
    public static final u g = new u(7);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final l92 f3331h = new l92("BidMachineUtil");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f3332i = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};
    public static volatile boolean j;
    public static String k;

    public static Drawable A(Context context, TypedArray typedArray, int i2) {
        int resourceId = typedArray.getResourceId(i2, 0);
        if (resourceId == 0) {
            return null;
        }
        return context.getDrawable(resourceId);
    }

    public static final NetworkCapabilities B(ConnectivityManager connectivityManager, Network network) {
        connectivityManager.getClass();
        return connectivityManager.getNetworkCapabilities(network);
    }

    public static g19 C(e74 e74Var) {
        if (e74Var.p == null) {
            e74Var.p = new g19();
        }
        return e74Var.p;
    }

    public static yzb D(TypedArray typedArray, int i2) {
        switch (typedArray.getInt(i2, -2)) {
            case -1:
                return null;
            case 0:
                return b69.C;
            case 1:
                return b69.B;
            case 2:
                return b69.z;
            case 3:
                return b69.A;
            case 4:
                return b69.v;
            case 5:
                return b69.x;
            case 6:
                return b69.w;
            case 7:
                return b69.D;
            case 8:
                return b69.y;
            default:
                my5.h("XML attribute not specified!");
                return null;
        }
    }

    public static final boolean E(NetworkCapabilities networkCapabilities) {
        return networkCapabilities.hasCapability(16);
    }

    public static void F(jw6 jw6Var) {
        boolean z;
        synchronized (iw6.class) {
            z = a != null;
        }
        if (z) {
            return;
        }
        synchronized (iw6.class) {
            try {
                if (a != null) {
                    throw new IllegalStateException("Cannot re-initialize NativeLoader.");
                }
                a = jw6Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void G(Function2 function2, Object obj, wq wqVar, xq xqVar) {
        obj.getClass();
        m91 m91Var = new m91(obj, wqVar, function2, xqVar, 9);
        if (Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
            m91Var.run();
        } else {
            if (new Handler(Looper.getMainLooper()).post(m91Var)) {
                return;
            }
            j2b.h("Main looper unavailable");
        }
    }

    public static boolean H(String str) {
        jw6 jw6Var;
        synchronized (iw6.class) {
            jw6Var = a;
            if (jw6Var == null) {
                throw new IllegalStateException("NativeLoader has not been initialized.  To use standard native library loading, call NativeLoader.init(new SystemDelegate()).");
            }
        }
        return jw6Var.f(str);
    }

    public static String[] I(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        String[] strArrZ = z();
        for (String str : strArr) {
            xx5 xx5VarL = jx6.l(str);
            xx5VarL.a();
            ULocale.Builder builder = new ULocale.Builder();
            builder.setLocale(xx5VarL.a);
            builder.clearExtensions();
            String strA = a(builder.build().toLanguageTag(), strArrZ);
            if (strA != null && !strA.isEmpty()) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static final String J(String str, String str2, String str3, String str4, String str5) {
        String string;
        str.getClass();
        str4.getClass();
        StringBuilder sb = new StringBuilder(yz0.h("https://feedback.crazymaplestudios.com/feedback/allfb/#/", str5, "?"));
        HashMap map = new HashMap();
        map.put(AppsFlyerProperties.APP_ID, AppConstants.APPID);
        l lVar = xxa.a;
        if (lVar.z() > 0) {
            long jZ = lVar.z();
            int iRandom = (int) (((Math.random() * 9.0d) + 1.0d) * 1000.0d);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(iRandom);
            sb2.append(jZ);
            string = sb2.toString();
        } else {
            long j2 = lVar.f;
            int iRandom2 = (int) (((Math.random() * 9.0d) + 1.0d) * 1000.0d);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(iRandom2);
            sb3.append(j2);
            string = sb3.toString();
        }
        map.put("uuid", string);
        map.put("did", gx.g());
        map.put("deviceName", gx.h());
        map.put("devicePlatform", "android" + Build.VERSION.RELEASE);
        map.put("version", gx.f());
        map.put(AppsFlyerProperties.CHANNEL, AppConstants.CHANNEL_ID);
        map.put("package-name", "V");
        map.put(Keys.Auth.LANGUAGE, r32.s());
        map.put("from", str);
        if (str2.length() > 0) {
            map.put("qus_id", str2);
        }
        if (str3.length() > 0) {
            map.put("question_id", str3);
        }
        if (str4.length() > 0) {
            map.put("key1", str4);
        }
        for (Map.Entry entry : map.entrySet()) {
            sb.append(entry.getKey() + "=" + entry.getValue() + "&");
        }
        return StringsKt.P(sb, "&") ? sb.substring(0, sb.lastIndexOf("&")) : sb.toString();
    }

    public static void L(MediaFormat mediaFormat, String str, int i2) {
        if (i2 != -1) {
            mediaFormat.setInteger(str, i2);
        }
    }

    public static void M(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static void N(FragmentActivity fragmentActivity) {
        String str = k;
        if (str == null) {
            return;
        }
        k = null;
        WeakReference weakReference = g.q;
        if (jna.I()) {
            return;
        }
        Intent intent = new Intent(fragmentActivity, (Class<?>) RstvAuthActivity.class);
        intent.addFlags(537001984);
        intent.putExtra("rstv_authorization_request", str);
        fragmentActivity.startActivity(intent);
    }

    public static final int O(String str) {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(Integer.valueOf(Color.parseColor(str)));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = 0;
        }
        return ((Number) objH).intValue();
    }

    public static final int P(String str) {
        if (Intrinsics.b(str, TtmlNode.ITALIC)) {
            return 2;
        }
        return Intrinsics.b(str, "normal") ? 0 : -1;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String Q(ReadableArray readableArray) {
        if (readableArray == null || readableArray.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = readableArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            String string = readableArray.getString(i2);
            if (string != null) {
                switch (string.hashCode()) {
                    case -1983120972:
                        if (string.equals("stylistic-thirteen")) {
                            arrayList.add("'ss13'");
                        }
                        break;
                    case -1933522176:
                        if (string.equals("stylistic-fifteen")) {
                            arrayList.add("'ss15'");
                        }
                        break;
                    case -1534462052:
                        if (string.equals("stylistic-eighteen")) {
                            arrayList.add("'ss18'");
                        }
                        break;
                    case -1195362251:
                        if (string.equals("proportional-nums")) {
                            arrayList.add("'pnum'");
                        }
                        break;
                    case -1061392823:
                        if (string.equals("lining-nums")) {
                            arrayList.add("'lnum'");
                        }
                        break;
                    case -899039099:
                        if (string.equals("historical-ligatures")) {
                            arrayList.add("'hlig'");
                        }
                        break;
                    case -771984547:
                        if (string.equals("tabular-nums")) {
                            arrayList.add("'tnum'");
                        }
                        break;
                    case -672279417:
                        if (string.equals("discretionary-ligatures")) {
                            arrayList.add("'dlig'");
                        }
                        break;
                    case -659678800:
                        if (string.equals("oldstyle-nums")) {
                            arrayList.add("'onum'");
                        }
                        break;
                    case 249095901:
                        if (string.equals("no-contextual")) {
                            arrayList.add("'calt' off");
                        }
                        break;
                    case 273808209:
                        if (string.equals("contextual")) {
                            arrayList.add("'calt'");
                        }
                        break;
                    case 289909490:
                        if (string.equals("no-common-ligatures")) {
                            arrayList.add("'liga' off");
                            arrayList.add("'clig' off");
                        }
                        break;
                    case 296506098:
                        if (string.equals("stylistic-eight")) {
                            arrayList.add("'ss08'");
                        }
                        break;
                    case 309330544:
                        if (string.equals("stylistic-seven")) {
                            arrayList.add("'ss07'");
                        }
                        break;
                    case 310339585:
                        if (string.equals("stylistic-three")) {
                            arrayList.add("'ss03'");
                        }
                        break;
                    case 604478526:
                        if (string.equals("stylistic-eleven")) {
                            arrayList.add("'ss11'");
                        }
                        break;
                    case 915975441:
                        if (string.equals("no-historical-ligatures")) {
                            arrayList.add("'hlig' off");
                        }
                        break;
                    case 979426287:
                        if (string.equals("stylistic-five")) {
                            arrayList.add("'ss05'");
                        }
                        break;
                    case 979432035:
                        if (string.equals("stylistic-four")) {
                            arrayList.add("'ss04'");
                        }
                        break;
                    case 979664367:
                        if (string.equals("stylistic-nine")) {
                            arrayList.add("'ss09'");
                        }
                        break;
                    case 1001434505:
                        if (string.equals("stylistic-one")) {
                            arrayList.add("'ss01'");
                        }
                        break;
                    case 1001438213:
                        if (string.equals("stylistic-six")) {
                            arrayList.add("'ss06'");
                        }
                        break;
                    case 1001439040:
                        if (string.equals("stylistic-ten")) {
                            arrayList.add("'ss10'");
                        }
                        break;
                    case 1001439599:
                        if (string.equals("stylistic-two")) {
                            arrayList.add("'ss02'");
                        }
                        break;
                    case 1030714463:
                        if (string.equals("stylistic-sixteen")) {
                            arrayList.add("'ss16'");
                        }
                        break;
                    case 1044065430:
                        if (string.equals("stylistic-twelve")) {
                            arrayList.add("'ss12'");
                        }
                        break;
                    case 1044067310:
                        if (string.equals("stylistic-twenty")) {
                            arrayList.add("'ss20'");
                        }
                        break;
                    case 1082592379:
                        if (string.equals("no-discretionary-ligatures")) {
                            arrayList.add("'dlig' off");
                        }
                        break;
                    case 1183323111:
                        if (string.equals("small-caps")) {
                            arrayList.add("'smcp'");
                        }
                        break;
                    case 1223989350:
                        if (string.equals("common-ligatures")) {
                            arrayList.add("'liga'");
                            arrayList.add("'clig'");
                        }
                        break;
                    case 1463562569:
                        if (string.equals("stylistic-nineteen")) {
                            arrayList.add("'ss19'");
                        }
                        break;
                    case 1648446397:
                        if (string.equals("stylistic-fourteen")) {
                            arrayList.add("'ss14'");
                        }
                        break;
                    case 2097122634:
                        if (string.equals("stylistic-seventeen")) {
                            arrayList.add("'ss17'");
                        }
                        break;
                }
            }
        }
        return TextUtils.join(", ", arrayList);
    }

    public static final int R(String str) {
        if (str == null) {
            return -1;
        }
        switch (str.hashCode()) {
            case -1039745817:
                return !str.equals("normal") ? -1 : 400;
            case 48625:
                return !str.equals(StatisticData.ERROR_CODE_NOT_FOUND) ? -1 : 100;
            case 49586:
                return !str.equals("200") ? -1 : 200;
            case 50547:
                return !str.equals("300") ? -1 : 300;
            case 51508:
                return !str.equals("400") ? -1 : 400;
            case 52469:
                return !str.equals("500") ? -1 : 500;
            case 53430:
                return !str.equals("600") ? -1 : 600;
            case 54391:
                if (str.equals("700")) {
                    return Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
                }
                return -1;
            case 55352:
                return !str.equals("800") ? -1 : 800;
            case 56313:
                if (str.equals("900")) {
                    return DescriptorProtos$Edition.EDITION_LEGACY_VALUE;
                }
                return -1;
            case 3029637:
                if (str.equals(TtmlNode.BOLD)) {
                    return Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
                }
                return -1;
            default:
                return -1;
        }
    }

    public static final String S(gq9 gq9Var) {
        gq9Var.getClass();
        gq9Var.request(Long.MAX_VALUE);
        return n(gq9Var.getBuffer(), gq9Var.getBuffer().c);
    }

    public static final void T(on9 on9Var, kfa kfaVar) {
        int iC;
        int iO;
        int[] iArr = on9Var.b;
        int i2 = on9Var.s;
        int iF = on9Var.f(on9Var.p(on9Var.q(i2) + i2), iArr);
        for (int iF2 = on9Var.f(on9Var.p(on9Var.s), on9Var.b); iF2 < iF; iF2++) {
            Object obj = on9Var.c[on9Var.g(iF2)];
            if (obj instanceof tr8) {
                int iO2 = on9Var.o() - iF2;
                tr8 tr8Var = (tr8) obj;
                ek ekVar = tr8Var.b;
                if (ekVar == null || !ekVar.a()) {
                    iC = -1;
                    iO = -1;
                } else {
                    iC = on9Var.c(ekVar);
                    iO = on9Var.o() - on9Var.f(on9Var.p(on9Var.q(iC) + iC), on9Var.b);
                }
                kfaVar.v(tr8Var.a, iO2, iC, iO);
            }
            if (obj instanceof to8) {
                ((to8) obj).c();
            }
        }
        on9Var.y();
    }

    public static final void U(boolean z) {
        if (z) {
            return;
        }
        o("Check failed");
        throw null;
    }

    public static void V(MediaFormat mediaFormat, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            mediaFormat.setByteBuffer(dv9.h("csd-", i2), ByteBuffer.wrap((byte[]) list.get(i2)));
        }
    }

    public static void W(TestDialogActivity testDialogActivity, x71 x71Var) {
        testDialogActivity.getClass();
        new w71(testDialogActivity, x71Var).show();
    }

    public static boolean X(ei3 ei3Var, boolean z, boolean z2) {
        boolean z3;
        int i2;
        long length = ei3Var.getLength();
        long j2 = -1;
        int i3 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j3 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        if (i3 != 0 && length <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j3 = length;
        }
        int i4 = (int) j3;
        hl7 hl7Var = new hl7(64);
        int i5 = 0;
        int i6 = 0;
        boolean z4 = false;
        while (true) {
            if (i6 < i4) {
                hl7Var.x(8);
                if (ei3Var.peekFully(hl7Var.a, i5, 8, true)) {
                    long jR = hl7Var.r();
                    int iD = hl7Var.d();
                    if (jR == 1) {
                        ei3Var.peekFully(hl7Var.a, 8, 8);
                        hl7Var.z(16);
                        i2 = 16;
                        jR = hl7Var.k();
                    } else {
                        if (jR == 0) {
                            long length2 = ei3Var.getLength();
                            if (length2 != j2) {
                                jR = (length2 - ei3Var.getPeekPosition()) + 8;
                            }
                        }
                        i2 = 8;
                    }
                    long j4 = i2;
                    if (jR < j4) {
                        return false;
                    }
                    int i7 = i6 + i2;
                    if (iD == 1836019574) {
                        i4 += (int) jR;
                        if (i3 != 0 && i4 > length) {
                            i4 = (int) length;
                        }
                        i6 = i7;
                    } else {
                        if (iD == 1836019558 || iD == 1836475768) {
                            z3 = true;
                            return z4 && z == z3;
                        }
                        int i8 = i3;
                        if ((((long) i7) + jR) - j4 < i4) {
                            int i9 = (int) (jR - j4);
                            i6 = i7 + i9;
                            if (iD == 1718909296) {
                                if (i9 < 8) {
                                    return false;
                                }
                                hl7Var.x(i9);
                                ei3Var.peekFully(hl7Var.a, 0, i9);
                                int i10 = i9 / 4;
                                for (int i11 = 0; i11 < i10; i11++) {
                                    if (i11 != 1) {
                                        int iD2 = hl7Var.d();
                                        if ((iD2 >>> 8) != 3368816 && (iD2 != 1751476579 || !z2)) {
                                            int i12 = 0;
                                            while (true) {
                                                if (i12 >= 29) {
                                                    continue;
                                                } else if (f3332i[i12] != iD2) {
                                                    i12++;
                                                }
                                            }
                                        }
                                        z4 = true;
                                        break;
                                    }
                                    hl7Var.B(4);
                                }
                                if (!z4) {
                                    return false;
                                }
                            } else if (i9 != 0) {
                                ei3Var.advancePeekPosition(i9);
                            }
                            i3 = i8;
                        }
                    }
                    j2 = -1;
                    i5 = 0;
                }
            }
            z3 = false;
            if (z4) {
                return false;
            }
        }
    }

    public static final void Y() {
        if (j) {
            return;
        }
        Trace.beginSection(rv.r0("FabricSoLoader"));
        ReactMarker.logMarker(ReactMarkerConstants.LOAD_REACT_NATIVE_SO_FILE_START);
        SoLoader.i("fabricjni");
        ReactMarker.logMarker(ReactMarkerConstants.LOAD_REACT_NATIVE_SO_FILE_END);
        Trace.endSection();
        j = true;
    }

    public static final String Z(byte b2) {
        if (b2 == 1) {
            return "quotation mark '\"'";
        }
        if (b2 == 2) {
            return "string escape sequence '\\'";
        }
        if (b2 == 4) {
            return "comma ','";
        }
        if (b2 == 5) {
            return "colon ':'";
        }
        if (b2 == 6) {
            return "start of the object '{'";
        }
        if (b2 == 7) {
            return "end of the object '}'";
        }
        if (b2 == 8) {
            return "start of the array '['";
        }
        if (b2 == 9) {
            return "end of the array ']'";
        }
        if (b2 == 10) {
            return "end of the input";
        }
        return b2 == 127 ? "invalid token" : "valid token";
    }

    public static String a(String str, String[] strArr) {
        while (Arrays.asList(strArr).indexOf(str) <= -1) {
            int iLastIndexOf = str.lastIndexOf("-");
            if (iLastIndexOf < 0) {
                return "";
            }
            if (iLastIndexOf >= 2 && str.charAt(iLastIndexOf - 2) == '-') {
                iLastIndexOf -= 2;
            }
            str = str.substring(0, iLastIndexOf);
        }
        return str;
    }

    public static final void a0(ConnectivityManager connectivityManager, ConnectivityManager.NetworkCallback networkCallback) {
        connectivityManager.getClass();
        networkCallback.getClass();
        connectivityManager.unregisterNetworkCallback(networkCallback);
    }

    public static final ArrayList b(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            e3c e3cVar = (e3c) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", e3cVar.a);
            bundle.putLong("event_timestamp", e3cVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }

    public static final jz2 b0(jz2 jz2Var, int i2) {
        if (jz2Var instanceof iz2) {
            File file = ((iz2) jz2Var).a;
            file.getClass();
            return new iz2(file, i2);
        }
        if (!(jz2Var instanceof hz2)) {
            l2c.g();
            return null;
        }
        hz2 hz2Var = (hz2) jz2Var;
        String str = hz2Var.a;
        Throwable th = hz2Var.b;
        str.getClass();
        return new hz2(str, th, i2);
    }

    public static final void c(ArrayList arrayList, int i2, int i3) {
        int iU = u(i2, arrayList);
        if (iU < 0) {
            iU = -(iU + 1);
        }
        while (iU < arrayList.size() && ((n55) arrayList.get(iU)).b < i3) {
            arrayList.remove(iU);
        }
    }

    public static final WritableMap d(Rect rect) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("x", jr0.S(rect.left));
        writableMapCreateMap.putDouble("y", jr0.S(rect.top));
        writableMapCreateMap.putDouble(TJAdUnitConstants.String.WIDTH, jr0.S(rect.width()));
        writableMapCreateMap.putDouble(TJAdUnitConstants.String.HEIGHT, jr0.S(rect.height()));
        return writableMapCreateMap;
    }

    public static void e(pz pzVar) {
        pzVar.D('-');
    }

    public static final Typeface f(Typeface typeface, int i2, int i3, String str, AssetManager assetManager) {
        assetManager.getClass();
        bi8 bi8Var = new bi8(i2, i3);
        if (str != null) {
            String[] strArr = ci8.c;
            return ci8.e.a(str, bi8Var, assetManager);
        }
        if (typeface == null) {
            typeface = Typeface.DEFAULT;
        }
        return bi8Var.a(typeface);
    }

    public static final void g(int i2, ArrayList arrayList) {
        arrayList.add(new e3c(i2, System.currentTimeMillis()));
    }

    public static final String h(String str, String str2, Charset charset) {
        str.getClass();
        charset.getClass();
        ByteString.Companion.getClass();
        byte[] bytes = (str + ':' + str2).getBytes(charset);
        bytes.getClass();
        return jl5.h("Basic ", new ByteString(bytes).base64());
    }

    public static void i(String str) {
        if (iya.a >= 18) {
            Trace.beginSection(str);
        }
    }

    public static j72 j(String[] strArr) {
        j72 j72Var = new j72(27);
        for (String str : strArr) {
            xx5 xx5VarL = jx6.l(str);
            ULocale[] availableLocales = ULocale.getAvailableLocales();
            xx5VarL.a();
            ULocale.Builder builder = new ULocale.Builder();
            builder.setLocale(xx5VarL.a);
            builder.clearExtensions();
            boolean[] zArr = new boolean[1];
            ULocale uLocaleAcceptLanguage = ULocale.acceptLanguage(new ULocale[]{builder.build()}, availableLocales, zArr);
            if (zArr[0] || uLocaleAcceptLanguage == null) {
                uLocaleAcceptLanguage = null;
            }
            if (uLocaleAcceptLanguage != null) {
                j72Var.b = new xx5(uLocaleAcceptLanguage);
                j72Var.c = xx5VarL.b();
                return j72Var;
            }
        }
        j72Var.b = new xx5(ULocale.getDefault(ULocale.Category.FORMAT));
        return j72Var;
    }

    public static String[] k(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            xx5 xx5VarL = jx6.l(str);
            ULocale[] availableLocales = ULocale.getAvailableLocales();
            xx5VarL.a();
            ULocale.Builder builder = new ULocale.Builder();
            builder.setLocale(xx5VarL.a);
            builder.clearExtensions();
            ULocale[] uLocaleArr = {builder.build()};
            boolean[] zArr = new boolean[1];
            ULocale uLocaleAcceptLanguage = ULocale.acceptLanguage(uLocaleArr, availableLocales, zArr);
            if (zArr[0] || uLocaleAcceptLanguage == null) {
                uLocaleAcceptLanguage = null;
            }
            if (uLocaleAcceptLanguage != null) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static ArrayList l(byte[] bArr) {
        long j2 = (((long) (((bArr[11] & 255) << 8) | (bArr[10] & 255))) * C.NANOS_PER_SECOND) / 48000;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j2).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static final byte m(char c2) {
        if (c2 < '~') {
            return h51.b[c2];
        }
        return (byte) 0;
    }

    public static final String n(at0 at0Var, long j2) {
        if (j2 == 0) {
            return "";
        }
        aa9 aa9Var = at0Var.a;
        if (aa9Var == null) {
            j2b.h("Unreacheable");
            return null;
        }
        if (aa9Var.b() < j2) {
            byte[] bArrB = r34.B(at0Var, (int) j2);
            return d94.g(bArrB, 0, bArrB.length);
        }
        byte[] bArr = aa9Var.a;
        int i2 = aa9Var.b;
        String strG = d94.g(bArr, i2, Math.min(aa9Var.c, ((int) j2) + i2));
        at0Var.skip(j2);
        return strG;
    }

    public static final void o(String str) {
        throw new ComposeRuntimeError(yz0.h("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final void p(String str) {
        throw new ComposeRuntimeError(yz0.h("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static boolean q(pz pzVar, HashSet hashSet, boolean z) {
        if (hashSet.remove(DateTimeFieldType.year())) {
            pzVar.r(fq4.a);
            if (hashSet.remove(DateTimeFieldType.monthOfYear())) {
                if (!hashSet.remove(DateTimeFieldType.dayOfMonth())) {
                    pzVar.D('-');
                    pzVar.y(DateTimeFieldType.monthOfYear(), 2, 2);
                    return true;
                }
                e(pzVar);
                pzVar.y(DateTimeFieldType.monthOfYear(), 2, 2);
                e(pzVar);
                pzVar.w(2);
                return false;
            }
            if (hashSet.remove(DateTimeFieldType.dayOfMonth())) {
                if (z) {
                    ho3.g(hashSet, "No valid ISO8601 format for fields: ");
                    return false;
                }
                pzVar.D('-');
                pzVar.D('-');
                pzVar.w(2);
                return false;
            }
        } else {
            if (!hashSet.remove(DateTimeFieldType.monthOfYear())) {
                if (hashSet.remove(DateTimeFieldType.dayOfMonth())) {
                    pzVar.D('-');
                    pzVar.D('-');
                    pzVar.D('-');
                    pzVar.w(2);
                }
                return false;
            }
            pzVar.D('-');
            pzVar.D('-');
            pzVar.y(DateTimeFieldType.monthOfYear(), 2, 2);
            if (hashSet.remove(DateTimeFieldType.dayOfMonth())) {
                e(pzVar);
                pzVar.w(2);
                return false;
            }
        }
        return true;
    }

    public static boolean r(pz pzVar, HashSet hashSet, boolean z) {
        if (hashSet.remove(DateTimeFieldType.weekyear())) {
            pzVar.r(fq4.d);
            if (hashSet.remove(DateTimeFieldType.weekOfWeekyear())) {
                e(pzVar);
                pzVar.D('W');
                pzVar.y(DateTimeFieldType.weekOfWeekyear(), 2, 2);
                if (hashSet.remove(DateTimeFieldType.dayOfWeek())) {
                    e(pzVar);
                    pzVar.x(1);
                    return false;
                }
            } else if (hashSet.remove(DateTimeFieldType.dayOfWeek())) {
                if (z) {
                    ho3.g(hashSet, "No valid ISO8601 format for fields: ");
                    return false;
                }
                e(pzVar);
                pzVar.D('W');
                pzVar.D('-');
                pzVar.x(1);
                return false;
            }
        } else {
            if (!hashSet.remove(DateTimeFieldType.weekOfWeekyear())) {
                if (hashSet.remove(DateTimeFieldType.dayOfWeek())) {
                    pzVar.D('-');
                    pzVar.D('W');
                    pzVar.D('-');
                    pzVar.x(1);
                }
                return false;
            }
            pzVar.D('-');
            pzVar.D('W');
            pzVar.y(DateTimeFieldType.weekOfWeekyear(), 2, 2);
            if (hashSet.remove(DateTimeFieldType.dayOfWeek())) {
                e(pzVar);
                pzVar.x(1);
                return false;
            }
        }
        return true;
    }

    public static Bitmap s(int i2, byte[] bArr) throws IOException {
        int i3 = 0;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i2, null);
        if (bitmapDecodeByteArray == null) {
            throw ParserException.createForMalformedContainer("Could not decode image data", new IllegalStateException());
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            je3 je3Var = new je3(byteArrayInputStream);
            byteArrayInputStream.close();
            switch (je3Var.c()) {
                case 3:
                case 4:
                    i3 = 180;
                    break;
                case 5:
                case 8:
                    i3 = 270;
                    break;
                case 6:
                case 7:
                    i3 = 90;
                    break;
            }
            if (i3 == 0) {
                return bitmapDecodeByteArray;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(i3);
            return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static void t() {
        if (iya.a >= 18) {
            Trace.endSection();
        }
    }

    public static final int u(int i2, List list) {
        int size = list.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int iC = Intrinsics.c(((n55) list.get(i4)).b, i2);
            if (iC < 0) {
                i3 = i4 + 1;
            } else {
                if (iC <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final KSerializer v(l2 l2Var, jl1 jl1Var, String str) {
        KSerializer kSerializer;
        l2Var.getClass();
        oc2 oc2VarA = jl1Var.a();
        KClass kClass = ((r28) l2Var).a;
        oc2VarA.getClass();
        kClass.getClass();
        Map map = (Map) ((Map) oc2VarA.e).get(kClass);
        KSerializer kSerializer2 = map != null ? (KSerializer) map.get(str) : null;
        if (!(kSerializer2 instanceof KSerializer)) {
            kSerializer2 = null;
        }
        if (kSerializer2 != null) {
            kSerializer = kSerializer2;
        } else {
            Object obj = ((Map) oc2VarA.f).get(kClass);
            Function1 function1 = xla.f(1, obj) ? (Function1) obj : null;
            kSerializer = function1 != null ? (KSerializer) function1.invoke(str) : null;
        }
        if (kSerializer != null) {
            return kSerializer;
        }
        bh7.Q(str, kClass);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    public static final KSerializer w(l2 l2Var, Encoder encoder, Object obj) {
        KSerializer kSerializer;
        l2Var.getClass();
        obj.getClass();
        oc2 oc2VarA = encoder.a();
        KClass kClass = ((r28) l2Var).a;
        oc2VarA.getClass();
        kClass.getClass();
        if (kClass.isInstance(obj)) {
            Map map = (Map) ((Map) oc2VarA.c).get(kClass);
            KSerializer kSerializer2 = map != null ? (KSerializer) map.get(wq8.a(obj.getClass())) : null;
            kSerializer = kSerializer2 instanceof KSerializer ? kSerializer2 : null;
            if (kSerializer == null) {
                Object obj2 = ((Map) oc2VarA.d).get(kClass);
                Function1 function1 = xla.f(1, obj2) ? (Function1) obj2 : null;
                if (function1 != null) {
                    kSerializer = (KSerializer) function1.invoke(obj);
                } else {
                    kSerializer = null;
                }
            }
        } else {
            kSerializer = null;
        }
        if (kSerializer != null) {
            return kSerializer;
        }
        c81 c81VarA = wq8.a(obj.getClass());
        String simpleName = c81VarA.getSimpleName();
        if (simpleName == null) {
            simpleName = String.valueOf(c81VarA);
        }
        bh7.Q(simpleName, kClass);
        throw null;
    }

    public static r22 x(ArrayList arrayList, boolean z) {
        boolean zR;
        if (arrayList.size() == 0) {
            zg0.p("The fields must not be null or empty");
            return null;
        }
        HashSet hashSet = new HashSet(arrayList);
        int size = hashSet.size();
        pz pzVar = new pz(28);
        if (hashSet.contains(DateTimeFieldType.monthOfYear())) {
            zR = q(pzVar, hashSet, z);
        } else if (hashSet.contains(DateTimeFieldType.dayOfYear())) {
            if (hashSet.remove(DateTimeFieldType.year())) {
                pzVar.r(fq4.a);
                if (hashSet.remove(DateTimeFieldType.dayOfYear())) {
                    e(pzVar);
                    pzVar.y(DateTimeFieldType.dayOfYear(), 3, 3);
                } else {
                    zR = true;
                }
            } else if (hashSet.remove(DateTimeFieldType.dayOfYear())) {
                pzVar.D('-');
                pzVar.y(DateTimeFieldType.dayOfYear(), 3, 3);
            }
            zR = false;
        } else if (hashSet.contains(DateTimeFieldType.weekOfWeekyear())) {
            zR = r(pzVar, hashSet, z);
        } else if (hashSet.contains(DateTimeFieldType.dayOfMonth())) {
            zR = q(pzVar, hashSet, z);
        } else if (hashSet.contains(DateTimeFieldType.dayOfWeek())) {
            zR = r(pzVar, hashSet, z);
        } else {
            if (hashSet.remove(DateTimeFieldType.year())) {
                pzVar.r(fq4.a);
            } else if (hashSet.remove(DateTimeFieldType.weekyear())) {
                pzVar.r(fq4.d);
            } else {
                zR = false;
            }
            zR = true;
        }
        boolean z2 = hashSet.size() < size;
        boolean zRemove = hashSet.remove(DateTimeFieldType.hourOfDay());
        boolean zRemove2 = hashSet.remove(DateTimeFieldType.minuteOfHour());
        boolean zRemove3 = hashSet.remove(DateTimeFieldType.secondOfMinute());
        boolean zRemove4 = hashSet.remove(DateTimeFieldType.millisOfSecond());
        if (zRemove || zRemove2 || zRemove3 || zRemove4) {
            if (zRemove || zRemove2 || zRemove3 || zRemove4) {
                if (z && zR) {
                    ho3.g(hashSet, "No valid ISO8601 format for fields because Date was reduced precision: ");
                    return null;
                }
                if (z2) {
                    pzVar.D('T');
                }
            }
            if ((!zRemove || !zRemove2 || !zRemove3) && (!zRemove || zRemove3 || zRemove4)) {
                if (z && z2) {
                    ho3.g(hashSet, "No valid ISO8601 format for fields because Time was truncated: ");
                    return null;
                }
                if ((zRemove || ((!zRemove2 || !zRemove3) && ((!zRemove2 || zRemove4) && !zRemove3))) && z) {
                    ho3.g(hashSet, "No valid ISO8601 format for fields: ");
                    return null;
                }
            }
            if (zRemove) {
                pzVar.y(DateTimeFieldType.hourOfDay(), 2, 2);
            } else if (zRemove2 || zRemove3 || zRemove4) {
                pzVar.D('-');
            }
            if (zRemove && zRemove2) {
                pzVar.D(':');
            }
            if (zRemove2) {
                pzVar.y(DateTimeFieldType.minuteOfHour(), 2, 2);
            } else if (zRemove3 || zRemove4) {
                pzVar.D('-');
            }
            if (zRemove2 && zRemove3) {
                pzVar.D(':');
            }
            if (zRemove3) {
                pzVar.y(DateTimeFieldType.secondOfMinute(), 2, 2);
            } else if (zRemove4) {
                pzVar.D('-');
            }
            if (zRemove4) {
                pzVar.D('.');
                pzVar.y(DateTimeFieldType.millisOfSecond(), 3, 3);
            }
        }
        Object objZ = pzVar.Z();
        if ((!(objZ instanceof t45) || ((objZ instanceof t22) && ((t22) objZ).a == null)) && !pz.c0(objZ)) {
            ho3.g(arrayList, "No valid format for fields: ");
            return null;
        }
        try {
            arrayList.retainAll(hashSet);
        } catch (UnsupportedOperationException unused) {
        }
        return pzVar.q0();
    }

    /* JADX WARN: Code duplicated, block: B:61:0x011e  */
    public static pd9 y(int i2, int i3, HallBookShelf hallBookShelf) {
        boolean z;
        boolean z2;
        boolean z3;
        hallBookShelf.getClass();
        Iterable books = hallBookShelf.getBooks();
        if (books == null) {
            books = EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : books) {
            String book_id = ((HallBookBean) obj).getBook_id();
            if (book_id != null && !StringsKt.V(book_id)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj2 = arrayList.get(i4);
                i4++;
                HallBookBean hallBookBean = (HallBookBean) obj2;
                if (hallBookBean.is_preview() == 0 && hallBookBean.getChapter_count() > 0) {
                    String str = i3 + ":" + hallBookShelf.getTabId() + ":" + hallBookShelf.getBs_id();
                    int bs_id = hallBookShelf.getBs_id();
                    int tabId = hallBookShelf.getTabId();
                    String bookshelf_name = hallBookShelf.getBookshelf_name();
                    String str2 = bookshelf_name == null ? "" : bookshelf_name;
                    List<TagBean> tagList = hallBookShelf.getTagList();
                    if (tagList == null) {
                        tagList = EmptyList.INSTANCE;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it = tagList.iterator();
                    while (it.hasNext()) {
                        String tagName = ((TagBean) it.next()).getTagName();
                        if (tagName == null || StringsKt.V(tagName)) {
                            tagName = null;
                        }
                        if (tagName != null) {
                            arrayList2.add(tagName);
                        }
                    }
                    List listL0 = CollectionsKt.l0(arrayList2, 2);
                    ArrayList arrayList3 = new ArrayList(dd1.o(arrayList, 10));
                    int size2 = arrayList.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj3 = arrayList.get(i5);
                        i5++;
                        HallBookBean hallBookBean2 = (HallBookBean) obj3;
                        if (hallBookBean2.is_preview() == 1) {
                            z2 = true;
                            z = true;
                        } else {
                            z = false;
                            z2 = true;
                        }
                        String seasonName = hallBookBean2.getSeasonName();
                        if (seasonName == null) {
                            seasonName = "";
                        }
                        String book_pic = hallBookBean2.getBook_pic();
                        if (hallBookBean2.getHave_trailer()) {
                            StartPlay start_play = hallBookBean2.getStart_play();
                            String chapter_id = start_play != null ? start_play.getChapter_id() : null;
                            if (chapter_id == null || StringsKt.V(chapter_id)) {
                                z3 = false;
                            } else {
                                z3 = z2;
                            }
                        } else {
                            z3 = false;
                        }
                        arrayList3.add(new od9(seasonName, hallBookBean2, book_pic, z, z3, z ? 0 : hallBookBean2.getReadEpisode(), hallBookBean2.getChapter_count()));
                    }
                    return new pd9(str, bs_id, tabId, i3, str2, listL0, arrayList3, i2);
                }
            }
        }
        return null;
    }

    public static String[] z() {
        ArrayList arrayList = new ArrayList();
        for (Locale locale : Locale.getAvailableLocales()) {
            arrayList.add(locale.toLanguageTag());
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }
}
