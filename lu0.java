package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.compose.animation.core.a;
import androidx.compose.animation.core.f;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.LogicalEdge;
import com.facebook.react.uimanager.style.OutlineStyle;
import com.facebook.react.views.textinput.ReactEditText;
import com.facebook.react.views.view.ReactViewGroup;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.c2;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.search.SearchViewModel;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.media3.common.ParserException;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.StringReader;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.Set;
import java.util.SortedSet;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.d;
import kotlinx.serialization.KSerializer;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class lu0 implements v83 {
    public static final int[] a = {1, 2, 3, 6};
    public static final int[] b = {48000, 44100, 32000};
    public static final int[] c = {24000, 22050, 16000};
    public static final int[] d = {2, 1, 2, 3, 3, 4, 4, 5};
    public static final int[] e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 384, 448, 512, 576, 640};
    public static final int[] f = {69, 87, 104, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 139, 174, 208, 243, 278, 348, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, 487, 557, 696, 835, 975, 1114, 1253, 1393};
    public static final pcc g = new pcc(3);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final pcc f3599h = new pcc(4);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final lj5 f3600i = new lj5(2);
    public static final String[] j = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] k = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] l = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};
    public static boolean m = true;
    public static Method n;
    public static boolean o;

    public static ImmutableList A(ju0 ju0Var, ArrayList arrayList) {
        ev4 ev4VarBuilder = ImmutableList.builder();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Bundle bundle = (Bundle) arrayList.get(i2);
            bundle.getClass();
            ev4VarBuilder.d(ju0Var.b(bundle));
        }
        return ev4VarBuilder.b();
    }

    public static final k07 A0(byte[] bArr) throws IOException {
        bArr.getClass();
        if (Build.VERSION.SDK_INT < 28 || bArr.length == 0) {
            return new k07(null);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                int i2 = objectInputStream.readInt();
                int[] iArr = new int[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    iArr[i3] = objectInputStream.readInt();
                }
                int i4 = objectInputStream.readInt();
                int[] iArr2 = new int[i4];
                for (int i5 = 0; i5 < i4; i5++) {
                    iArr2[i5] = objectInputStream.readInt();
                }
                NetworkRequest.Builder builder = new NetworkRequest.Builder();
                for (int i6 = 0; i6 < i4; i6++) {
                    try {
                        builder.addCapability(iArr2[i6]);
                    } catch (IllegalArgumentException unused) {
                        vy5 vy5VarC = vy5.c();
                        int i7 = k07.b;
                        int i8 = k07.b;
                        vy5VarC.getClass();
                    }
                }
                for (int i9 = 0; i9 < i2; i9++) {
                    builder.addTransportType(iArr[i9]);
                }
                NetworkRequest networkRequestBuild = builder.build();
                networkRequestBuild.getClass();
                k07 k07Var = new k07(networkRequestBuild);
                objectInputStream.close();
                byteArrayInputStream.close();
                return k07Var;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(objectInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                l8c.b(byteArrayInputStream, th3);
                throw th4;
            }
        }
    }

    public static final byte[] B(k07 k07Var) throws IOException {
        int[] iArrP0;
        int[] iArrP1;
        k07Var.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 28) {
            return new byte[0];
        }
        NetworkRequest networkRequest = (NetworkRequest) k07Var.a;
        if (networkRequest == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                if (i2 >= 31) {
                    iArrP0 = tl.q(networkRequest);
                } else {
                    int[] iArr = {2, 0, 3, 6, 9, 8, 4, 1, 5};
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < 9; i3++) {
                        int i4 = iArr[i3];
                        if (fi.g(networkRequest, i4)) {
                            arrayList.add(Integer.valueOf(i4));
                        }
                    }
                    iArrP0 = CollectionsKt.p0(arrayList);
                }
                if (Build.VERSION.SDK_INT >= 31) {
                    iArrP1 = tl.c(networkRequest);
                } else {
                    int[] iArr2 = {17, 5, 2, 10, 29, 19, 3, 32, 7, 4, 12, 23, 0, 33, 20, 11, 13, 18, 21, 15, 35, 34, 8, 1, 25, 14, 16, 6, 9};
                    ArrayList arrayList2 = new ArrayList();
                    for (int i5 = 0; i5 < 29; i5++) {
                        int i6 = iArr2[i5];
                        if (fi.f(networkRequest, i6)) {
                            arrayList2.add(Integer.valueOf(i6));
                        }
                    }
                    iArrP1 = CollectionsKt.p0(arrayList2);
                }
                objectOutputStream.writeInt(iArrP0.length);
                for (int i7 : iArrP0) {
                    objectOutputStream.writeInt(i7);
                }
                objectOutputStream.writeInt(iArrP1.length);
                for (int i8 : iArrP1) {
                    objectOutputStream.writeInt(i8);
                }
                Unit unit = Unit.a;
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArray.getClass();
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(objectOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                l8c.b(byteArrayOutputStream, th3);
                throw th4;
            }
        }
    }

    public static int C(int i2, int i3) {
        int i4 = i3 / 2;
        if (i2 < 0 || i2 >= 3 || i3 < 0 || i4 >= 19) {
            return -1;
        }
        int i5 = b[i2];
        if (i5 == 44100) {
            return ((i3 % 2) + f[i4]) * 2;
        }
        int i6 = e[i4];
        return i5 == 32000 ? i6 * 6 : i6 * 4;
    }

    public static final Integer D(ReactEditText reactEditText) {
        Drawable background = reactEditText.getBackground();
        il1 il1Var = background instanceof il1 ? (il1) background : null;
        kb0 kb0Var = il1Var != null ? il1Var.d : null;
        if (kb0Var != null) {
            return Integer.valueOf(kb0Var.f3470h);
        }
        return null;
    }

    public static float F(Float f2, Float f3) {
        float fFloatValue = (f2 != null ? f2.floatValue() : 0.0f) - (f3 != null ? f3.floatValue() : 0.0f);
        if (fFloatValue < 0.0f) {
            return 0.0f;
        }
        return fFloatValue;
    }

    public static final boolean I(fp5[] fp5VarArr, int i2) {
        return fp5VarArr[i2] != null;
    }

    public static final boolean J(List list) {
        Object obj = null;
        if (list != null) {
            for (Object obj2 : list) {
                if (Intrinsics.b(((a79) obj2).a, "sclck")) {
                    obj = obj2;
                    break;
                }
            }
            obj = (a79) obj;
        }
        return obj != null;
    }

    public static boolean K(Iterable iterable, Comparator comparator) {
        Comparator comparator2;
        comparator.getClass();
        iterable.getClass();
        if (iterable instanceof SortedSet) {
            comparator2 = ((SortedSet) iterable).comparator();
            if (comparator2 == null) {
                comparator2 = c2.natural();
            }
        } else {
            if (!(iterable instanceof yp9)) {
                return false;
            }
            comparator2 = ((yp9) iterable).comparator();
        }
        return comparator.equals(comparator2);
    }

    public static void L(char c2) {
        String hexString = Integer.toHexString(c2);
        throw new IllegalArgumentException("Illegal character: " + c2 + " (0x" + "0000".substring(0, 4 - hexString.length()).concat(hexString) + ')');
    }

    public static final BackoffPolicy M(int i2) {
        if (i2 == 0) {
            return BackoffPolicy.EXPONENTIAL;
        }
        if (i2 == 1) {
            return BackoffPolicy.LINEAR;
        }
        zg0.p(ij6.k(i2, "Could not convert ", " to BackoffPolicy"));
        return null;
    }

    public static final NetworkType N(int i2) {
        if (i2 == 0) {
            return NetworkType.NOT_REQUIRED;
        }
        if (i2 == 1) {
            return NetworkType.CONNECTED;
        }
        if (i2 == 2) {
            return NetworkType.UNMETERED;
        }
        if (i2 == 3) {
            return NetworkType.NOT_ROAMING;
        }
        if (i2 == 4) {
            return NetworkType.METERED;
        }
        if (Build.VERSION.SDK_INT >= 30 && i2 == 5) {
            return NetworkType.TEMPORARILY_UNMETERED;
        }
        zg0.p(ij6.k(i2, "Could not convert ", " to NetworkType"));
        return null;
    }

    public static final OutOfQuotaPolicy O(int i2) {
        if (i2 == 0) {
            return OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (i2 == 1) {
            return OutOfQuotaPolicy.DROP_WORK_REQUEST;
        }
        zg0.p(ij6.k(i2, "Could not convert ", " to OutOfQuotaPolicy"));
        return null;
    }

    public static final WorkInfo$State P(int i2) {
        if (i2 == 0) {
            return WorkInfo$State.ENQUEUED;
        }
        if (i2 == 1) {
            return WorkInfo$State.RUNNING;
        }
        if (i2 == 2) {
            return WorkInfo$State.SUCCEEDED;
        }
        if (i2 == 3) {
            return WorkInfo$State.FAILED;
        }
        if (i2 == 4) {
            return WorkInfo$State.BLOCKED;
        }
        if (i2 == 5) {
            return WorkInfo$State.CANCELLED;
        }
        zg0.p(ij6.k(i2, "Could not convert ", " to State"));
        return null;
    }

    public static final LinkedHashMap Q(nab nabVar) {
        nabVar.getClass();
        return b.k(eoa.c, b.h(new Pair("ViewManagerNames", new ArrayList(((ve9) nabVar).K())), new Pair("LazyViewManagersEnabled", Boolean.TRUE)));
    }

    public static final LinkedHashMap R(List list, Map map, Map map2) {
        list.getClass();
        LinkedHashMap linkedHashMapR = b.r(eoa.c);
        Map map3 = eoa.a;
        Map map4 = eoa.b;
        if (map != null) {
            map.putAll(map3);
        }
        if (map2 != null) {
            map2.putAll(map4);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ViewManager viewManager = (ViewManager) it.next();
            String name = viewManager.getName();
            name.getClass();
            LinkedHashMap linkedHashMapS = S(viewManager, map, map2);
            if (!linkedHashMapS.isEmpty()) {
                linkedHashMapR.put(name, linkedHashMapS);
            }
        }
        linkedHashMapR.put("genericBubblingEventTypes", map3);
        linkedHashMapR.put("genericDirectEventTypes", map4);
        return linkedHashMapR;
    }

    public static final LinkedHashMap S(ViewManager viewManager, Map map, Map map2) {
        rj8 rj8Var = d12.c;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> exportedCustomBubblingEventTypeConstants = viewManager.getExportedCustomBubblingEventTypeConstants();
        if (exportedCustomBubblingEventTypeConstants != null) {
            if (rj8Var.enableFabricRenderer() && rj8Var.useFabricInterop()) {
                exportedCustomBubblingEventTypeConstants = e0(exportedCustomBubblingEventTypeConstants);
            }
            m0(map, exportedCustomBubblingEventTypeConstants);
            m0(exportedCustomBubblingEventTypeConstants, null);
            linkedHashMap.put("bubblingEventTypes", exportedCustomBubblingEventTypeConstants);
        }
        Map<String, Object> exportedCustomDirectEventTypeConstants = viewManager.getExportedCustomDirectEventTypeConstants();
        viewManager.getName().getClass();
        if (exportedCustomDirectEventTypeConstants != null) {
            if (rj8Var.enableFabricRenderer() && rj8Var.useFabricInterop()) {
                exportedCustomDirectEventTypeConstants = e0(exportedCustomDirectEventTypeConstants);
            }
            m0(map2, exportedCustomDirectEventTypeConstants);
            m0(exportedCustomDirectEventTypeConstants, null);
            linkedHashMap.put("directEventTypes", exportedCustomDirectEventTypeConstants);
        }
        Map<String, Object> exportedViewConstants = viewManager.getExportedViewConstants();
        if (exportedViewConstants != null) {
            linkedHashMap.put("Constants", exportedViewConstants);
        }
        Map<String, Integer> commandsMap = viewManager.getCommandsMap();
        if (commandsMap != null) {
            linkedHashMap.put("Commands", commandsMap);
        }
        Map<String, String> nativeProps = viewManager.getNativeProps();
        if (!nativeProps.isEmpty()) {
            linkedHashMap.put("NativeProps", nativeProps);
        }
        return linkedHashMap;
    }

    public static boolean T(int i2, Rect rect, Rect rect2) {
        if (i2 == 17) {
            int i3 = rect.right;
            int i4 = rect2.right;
            if ((i3 > i4 || rect.left >= i4) && rect.left > rect2.left) {
                return true;
            }
        } else if (i2 == 33) {
            int i5 = rect.bottom;
            int i6 = rect2.bottom;
            if ((i5 > i6 || rect.top >= i6) && rect.top > rect2.top) {
                return true;
            }
        } else if (i2 == 66) {
            int i7 = rect.left;
            int i8 = rect2.left;
            if ((i7 < i8 || rect.right <= i8) && rect.right < rect2.right) {
                return true;
            }
        } else {
            if (i2 != 130) {
                zg0.p("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return false;
            }
            int i9 = rect.top;
            int i10 = rect2.top;
            if ((i9 < i10 || rect.bottom <= i10) && rect.bottom < rect2.bottom) {
                return true;
            }
        }
        return false;
    }

    public static boolean U(char c2) {
        return c2 >= '0' && c2 <= '9';
    }

    public static boolean V(char c2) {
        return c2 >= 128 && c2 <= 255;
    }

    public static final boolean W(long j2) {
        float fB = vc7.b(j2);
        if (Float.isInfinite(fB) || Float.isNaN(fB)) {
            return false;
        }
        float fC = vc7.c(j2);
        return (Float.isInfinite(fC) || Float.isNaN(fC)) ? false : true;
    }

    public static boolean X(char c2) {
        if (c2 == '\r' || c2 == '*' || c2 == '>' || c2 == ' ') {
            return true;
        }
        if (c2 < '0' || c2 > '9') {
            return c2 >= 'A' && c2 <= 'Z';
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0196  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0117  */
    /* JADX WARN: Code duplicated, block: B:72:0x0123  */
    /* JADX WARN: Code duplicated, block: B:73:0x012a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0130  */
    /* JADX WARN: Code duplicated, block: B:76:0x0139  */
    /* JADX WARN: Code duplicated, block: B:81:0x014f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0155  */
    /* JADX WARN: Code duplicated, block: B:84:0x015d  */
    /* JADX WARN: Code duplicated, block: B:87:0x016c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0177 A[LOOP:1: B:88:0x0175->B:89:0x0177, LOOP_END] */
    public static int Y(CharSequence charSequence, int i2, int i3) {
        float[] fArr;
        int i4;
        int[] iArr;
        byte[] bArr;
        int i5;
        int i6;
        int i7;
        int i8;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        int i9;
        if (i2 >= charSequence.length()) {
            return i3;
        }
        float f2 = 2.0f;
        int i10 = 5;
        float f3 = 1.0f;
        int i11 = 2;
        if (i3 == 0) {
            fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            fArr = new float[6];
            fArr[0] = 1.0f;
            fArr[1] = 2.0f;
            fArr[2] = 2.0f;
            fArr[3] = 2.0f;
            fArr[4] = 2.0f;
            fArr[5] = 2.25f;
            fArr[i3] = 0.0f;
        }
        int i12 = 0;
        while (true) {
            int i13 = i2 + i12;
            if (i13 == charSequence.length()) {
                byte[] bArr2 = new byte[6];
                int[] iArr2 = new int[6];
                int iX = x(fArr, iArr2, bArr2);
                int i14 = 0;
                for (int i15 = 0; i15 < 6; i15++) {
                    i14 += bArr2[i15];
                }
                if (iArr2[0] == iX) {
                    break;
                }
                if (i14 == 1 && bArr2[i10] > 0) {
                    return i10;
                }
                if (i14 != 1 || bArr2[4] <= 0) {
                    if (i14 != 1 || bArr2[i11] <= 0) {
                        return (i14 != 1 || bArr2[3] <= 0) ? 1 : 3;
                    }
                    return i11;
                }
                return 4;
            }
            char cCharAt = charSequence.charAt(i13);
            i12++;
            if (U(cCharAt)) {
                fArr[0] = fArr[0] + 0.5f;
            } else if (V(cCharAt)) {
                float fCeil = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil;
                fArr[0] = fCeil + f2;
            } else {
                float fCeil2 = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil2;
                fArr[0] = fCeil2 + f3;
            }
            int i16 = i10;
            float f4 = f3;
            if (cCharAt == ' ' || (cCharAt >= '0' && cCharAt <= '9')) {
                i4 = i11;
            } else {
                i4 = i11;
                if (cCharAt < 'A' || cCharAt > 'Z') {
                    if (V(cCharAt)) {
                        fArr[1] = fArr[1] + 2.6666667f;
                    } else {
                        fArr[1] = fArr[1] + 1.3333334f;
                    }
                }
                if (cCharAt != ' ' || ((cCharAt >= '0' && cCharAt <= '9') || (cCharAt >= 'a' && cCharAt <= 'z'))) {
                    fArr[i4] = fArr[i4] + 0.6666667f;
                } else if (V(cCharAt)) {
                    fArr[i4] = fArr[i4] + 2.6666667f;
                } else {
                    fArr[i4] = fArr[i4] + 1.3333334f;
                }
                if (X(cCharAt)) {
                    fArr[3] = fArr[3] + 0.6666667f;
                } else if (V(cCharAt)) {
                    fArr[3] = fArr[3] + 4.3333335f;
                } else {
                    fArr[3] = fArr[3] + 3.3333333f;
                }
                if (cCharAt < ' ' && cCharAt <= '^') {
                    fArr[4] = fArr[4] + 0.75f;
                } else if (V(cCharAt)) {
                    fArr[4] = fArr[4] + 4.25f;
                } else {
                    fArr[4] = fArr[4] + 3.25f;
                }
                fArr[i16] = fArr[i16] + f4;
                if (i12 >= 4) {
                    iArr = new int[6];
                    bArr = new byte[6];
                    x(fArr, iArr, bArr);
                    i6 = 0;
                    for (i5 = 0; i5 < 6; i5++) {
                        i6 += bArr[i5];
                    }
                    i7 = iArr[0];
                    i8 = iArr[i16];
                    if (i7 >= i8 && i7 < iArr[1] && i7 < iArr[i4] && i7 < iArr[3] && i7 < iArr[4]) {
                        break;
                    }
                    if (i8 >= i7) {
                        return i16;
                    }
                    b2 = bArr[1];
                    b3 = bArr[i4];
                    b4 = bArr[3];
                    b5 = bArr[4];
                    if (b2 + b3 + b4 + b5 == 0) {
                        return i16;
                    }
                    if (i6 != 1 && b5 > 0) {
                        return 4;
                    }
                    if (i6 != 1 && b3 > 0) {
                        return i4;
                    }
                    if (i6 == 1 || b4 <= 0) {
                        int i17 = iArr[1];
                        i9 = i17 + 1;
                        if (i9 < i7 && i9 < i8 && i9 < iArr[4] && i9 < iArr[i4]) {
                            int i18 = iArr[3];
                            if (i17 >= i18) {
                                if (i17 == i18) {
                                    for (int i19 = i2 + i12 + 1; i19 < charSequence.length(); i19++) {
                                        char cCharAt2 = charSequence.charAt(i19);
                                        if (cCharAt2 == '\r' || cCharAt2 == '*' || cCharAt2 == '>') {
                                            return 3;
                                        }
                                        if (!X(cCharAt2)) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                i10 = i16;
                f3 = f4;
                i11 = i4;
                f2 = 2.0f;
            }
            fArr[1] = fArr[1] + 0.6666667f;
            if (cCharAt != ' ') {
                fArr[i4] = fArr[i4] + 0.6666667f;
            } else {
                fArr[i4] = fArr[i4] + 0.6666667f;
            }
            if (X(cCharAt)) {
                fArr[3] = fArr[3] + 0.6666667f;
            } else if (V(cCharAt)) {
                fArr[3] = fArr[3] + 4.3333335f;
            } else {
                fArr[3] = fArr[3] + 3.3333333f;
            }
            if (cCharAt < ' ') {
                if (V(cCharAt)) {
                    fArr[4] = fArr[4] + 4.25f;
                } else {
                    fArr[4] = fArr[4] + 3.25f;
                }
            } else if (V(cCharAt)) {
                fArr[4] = fArr[4] + 4.25f;
            } else {
                fArr[4] = fArr[4] + 3.25f;
            }
            fArr[i16] = fArr[i16] + f4;
            if (i12 >= 4) {
                iArr = new int[6];
                bArr = new byte[6];
                x(fArr, iArr, bArr);
                i6 = 0;
                while (i5 < 6) {
                    i6 += bArr[i5];
                }
                i7 = iArr[0];
                i8 = iArr[i16];
                if (i7 >= i8) {
                }
                if (i8 >= i7) {
                    return i16;
                }
                b2 = bArr[1];
                b3 = bArr[i4];
                b4 = bArr[3];
                b5 = bArr[4];
                if (b2 + b3 + b4 + b5 == 0) {
                    return i16;
                }
                if (i6 != 1) {
                }
                if (i6 != 1) {
                }
                if (i6 == 1) {
                }
                int i110 = iArr[1];
                i9 = i110 + 1;
                if (i9 < i7) {
                    continue;
                }
            }
            i10 = i16;
            f3 = f4;
            i11 = i4;
            f2 = 2.0f;
        }
        return 0;
    }

    public static int Z(int i2, Rect rect, Rect rect2) {
        int i3;
        int i4;
        if (i2 == 17) {
            i3 = rect.left;
            i4 = rect2.right;
        } else if (i2 == 33) {
            i3 = rect.top;
            i4 = rect2.bottom;
        } else if (i2 == 66) {
            i3 = rect2.left;
            i4 = rect.right;
        } else {
            if (i2 != 130) {
                zg0.p("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return 0;
            }
            i3 = rect2.top;
            i4 = rect.bottom;
        }
        return Math.max(0, i3 - i4);
    }

    public static a a(float f2) {
        Float fValueOf = Float.valueOf(f2);
        oq3 oq3Var = oq3.a;
        ah6 ah6Var = f.a;
        oq3Var.getClass();
        return new a(fValueOf, f.a, Float.valueOf(0.01f));
    }

    public static int a0(int i2, Rect rect, Rect rect2) {
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        zg0.p("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return 0;
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }

    public static final zx4 b(String str, KSerializer kSerializer) {
        return new zx4(str, new ay4(kSerializer));
    }

    public static final int b0(NetworkType networkType) {
        networkType.getClass();
        int i2 = pvb.$EnumSwitchMapping$2[networkType.ordinal()];
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        if (i2 == 3) {
            return 2;
        }
        if (i2 == 4) {
            return 3;
        }
        if (i2 == 5) {
            return 4;
        }
        if (Build.VERSION.SDK_INT >= 30 && networkType == NetworkType.TEMPORARILY_UNMETERED) {
            return 5;
        }
        my5.i("Could not convert ", networkType, " to int");
        return 0;
    }

    public static final long c(float f2, float f3) {
        long jFloatToIntBits = (((long) Float.floatToIntBits(f3)) & 4294967295L) | (Float.floatToIntBits(f2) << 32);
        int i2 = vc7.e;
        return jFloatToIntBits;
    }

    public static final androidx.room.coroutines.a c0(j8c j8cVar, String str, int i2) {
        str.getClass();
        return new androidx.room.coroutines.a(j8cVar, str, i2);
    }

    public static final long d(int i2, int i3) {
        if (i2 < 0) {
            gha.i(ij6.o("start cannot be negative. [start: ", i2, ']'));
            return 0L;
        }
        if (i3 < 0) {
            gha.i(ij6.o("end cannot negative. [end: ", i3, ']'));
            return 0L;
        }
        long j2 = (((long) i3) & 4294967295L) | (((long) i2) << 32);
        int i4 = saa.c;
        return j2;
    }

    public static final androidx.room.coroutines.a d0(j8c j8cVar) {
        return new androidx.room.coroutines.a(j8cVar);
    }

    public static final void e(fp5[] fp5VarArr, fp5 fp5Var, int i2) {
        fp5Var.c = fp5VarArr[i2];
        fp5VarArr[i2] = fp5Var;
    }

    public static Map e0(Map map) {
        String strConcat;
        HashSet<String> hashSet = new HashSet();
        for (String str : map.keySet()) {
            if (!d.y(str, "top", false)) {
                hashSet.add(str);
            }
        }
        if (!(map instanceof HashMap)) {
            map = new HashMap(map);
        }
        for (String str2 : hashSet) {
            Object obj = map.get(str2);
            if (obj == null) {
                j2b.h("Required value was null.");
                return null;
            }
            if (d.y(str2, TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_ON, false)) {
                strConcat = str2.substring(2);
            } else {
                String strSubstring = str2.substring(0, 1);
                Locale locale = Locale.getDefault();
                locale.getClass();
                String upperCase = strSubstring.toUpperCase(locale);
                upperCase.getClass();
                strConcat = upperCase.concat(str2.substring(1));
            }
            map.put("top".concat(strConcat), obj);
        }
        return map;
    }

    public static final int h(BackoffPolicy backoffPolicy) {
        backoffPolicy.getClass();
        int i2 = pvb.$EnumSwitchMapping$1[backoffPolicy.ordinal()];
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        l2c.g();
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:29:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:36:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    public static boolean i(int i2, Rect rect, Rect rect2, Rect rect3) {
        int iZ;
        int i3;
        int i4;
        boolean zJ = j(i2, rect, rect2);
        if (!j(i2, rect, rect3) && zJ) {
            if (i2 != 17) {
                if (i2 != 33) {
                    if (i2 != 66) {
                        if (i2 != 130) {
                            zg0.p("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                            return false;
                        }
                        if (rect.bottom <= rect3.top) {
                            if (i2 != 17 && i2 != 66) {
                                iZ = Z(i2, rect, rect2);
                                if (i2 != 17) {
                                    i3 = rect.left;
                                    i4 = rect3.left;
                                } else if (i2 != 33) {
                                    i3 = rect.top;
                                    i4 = rect3.top;
                                } else if (i2 != 66) {
                                    i3 = rect3.right;
                                    i4 = rect.right;
                                } else {
                                    if (i2 == 130) {
                                        zg0.p("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                                        return false;
                                    }
                                    i3 = rect3.bottom;
                                    i4 = rect.bottom;
                                }
                                if (iZ < Math.max(1, i3 - i4)) {
                                }
                            }
                        }
                    } else if (rect.right <= rect3.left) {
                        if (i2 != 17) {
                            iZ = Z(i2, rect, rect2);
                            if (i2 != 17) {
                                i3 = rect.left;
                                i4 = rect3.left;
                            } else if (i2 != 33) {
                                i3 = rect.top;
                                i4 = rect3.top;
                            } else if (i2 != 66) {
                                i3 = rect3.right;
                                i4 = rect.right;
                            } else {
                                if (i2 == 130) {
                                    zg0.p("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                                    return false;
                                }
                                i3 = rect3.bottom;
                                i4 = rect.bottom;
                            }
                            if (iZ < Math.max(1, i3 - i4)) {
                            }
                        }
                    }
                } else if (rect.top >= rect3.bottom) {
                    if (i2 != 17) {
                        iZ = Z(i2, rect, rect2);
                        if (i2 != 17) {
                            i3 = rect.left;
                            i4 = rect3.left;
                        } else if (i2 != 33) {
                            i3 = rect.top;
                            i4 = rect3.top;
                        } else if (i2 != 66) {
                            i3 = rect3.right;
                            i4 = rect.right;
                        } else {
                            if (i2 == 130) {
                                zg0.p("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                                return false;
                            }
                            i3 = rect3.bottom;
                            i4 = rect.bottom;
                        }
                        if (iZ < Math.max(1, i3 - i4)) {
                        }
                    }
                }
            } else if (rect.left >= rect3.right) {
                if (i2 != 17) {
                    iZ = Z(i2, rect, rect2);
                    if (i2 != 17) {
                        i3 = rect.left;
                        i4 = rect3.left;
                    } else if (i2 != 33) {
                        i3 = rect.top;
                        i4 = rect3.top;
                    } else if (i2 != 66) {
                        i3 = rect3.right;
                        i4 = rect.right;
                    } else {
                        if (i2 == 130) {
                            zg0.p("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                            return false;
                        }
                        i3 = rect3.bottom;
                        i4 = rect.bottom;
                    }
                    if (iZ < Math.max(1, i3 - i4)) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final int i0(OutOfQuotaPolicy outOfQuotaPolicy) {
        outOfQuotaPolicy.getClass();
        int i2 = pvb.$EnumSwitchMapping$3[outOfQuotaPolicy.ordinal()];
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        l2c.g();
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0025  */
    public static boolean j(int i2, Rect rect, Rect rect2) {
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        zg0.p("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return false;
                    }
                } else if (rect2.bottom < rect.top) {
                }
            }
            if (rect2.right >= rect.left && rect2.left <= rect.right) {
                return true;
            }
        } else if (rect2.bottom < rect.top && rect2.top <= rect.bottom) {
            return true;
        }
        return false;
    }

    public static hg3 j0(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!d12.L(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw ParserException.createForMalformedContainer("Couldn't find xmp metadata", null);
        }
        ImmutableList immutableListOf = ImmutableList.of();
        long j2 = -9223372036854775807L;
        loop0: do {
            xmlPullParserNewPullParser.next();
            if (d12.L(xmlPullParserNewPullParser, "rdf:Description")) {
                int i2 = 0;
                for (int i3 = 0; i3 < 4; i3++) {
                    String strA = d12.A(xmlPullParserNewPullParser, j[i3]);
                    if (strA != null) {
                        if (Integer.parseInt(strA) != 1) {
                            break loop0;
                        }
                        int i4 = 0;
                        while (true) {
                            if (i4 < 4) {
                                String strA2 = d12.A(xmlPullParserNewPullParser, k[i4]);
                                if (strA2 != null) {
                                    j2 = Long.parseLong(strA2);
                                    if (j2 != -1) {
                                        break;
                                    }
                                    break;
                                }
                                i4++;
                            }
                            j2 = -9223372036854775807L;
                            break;
                        }
                        while (true) {
                            if (i2 >= 2) {
                                immutableListOf = ImmutableList.of();
                                break;
                            }
                            String strA3 = d12.A(xmlPullParserNewPullParser, l[i2]);
                            if (strA3 != null) {
                                immutableListOf = ImmutableList.of(new rn6("image/jpeg", 0L, 0L), new rn6(MimeTypes.VIDEO_MP4, Long.parseLong(strA3), 0L));
                                break;
                            }
                            i2++;
                        }
                    }
                }
                return null;
            }
            if (d12.L(xmlPullParserNewPullParser, "Container:Directory")) {
                immutableListOf = k0(xmlPullParserNewPullParser, "Container", "Item");
            } else if (d12.L(xmlPullParserNewPullParser, "GContainer:Directory")) {
                immutableListOf = k0(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!d12.I(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (immutableListOf.isEmpty()) {
            break loop0;
        }
        return new hg3(j2, immutableListOf);
        return null;
    }

    public static final bp8 k(androidx.compose.ui.node.d dVar) {
        dVar.getClass();
        androidx.compose.ui.node.f fVarT = dVar.T();
        if (fVarT != null) {
            return fVarT.b0(dVar, true);
        }
        long j2 = dVar.c;
        return new bp8(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
    }

    public static ImmutableList k0(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        ev4 ev4VarBuilder = ImmutableList.builder();
        String strConcat = str.concat(":Item");
        String strConcat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (d12.L(xmlPullParser, strConcat)) {
                String strConcat3 = str2.concat(":Mime");
                String strConcat4 = str2.concat(":Semantic");
                String strConcat5 = str2.concat(":Length");
                String strConcat6 = str2.concat(":Padding");
                String strA = d12.A(xmlPullParser, strConcat3);
                String strA2 = d12.A(xmlPullParser, strConcat4);
                String strA3 = d12.A(xmlPullParser, strConcat5);
                String strA4 = d12.A(xmlPullParser, strConcat6);
                if (strA == null || strA2 == null) {
                    return ImmutableList.of();
                }
                ev4VarBuilder.d(new rn6(strA, strA3 != null ? Long.parseLong(strA3) : 0L, strA4 != null ? Long.parseLong(strA4) : 0L));
            }
        } while (!d12.I(xmlPullParser, strConcat2));
        return ev4VarBuilder.b();
    }

    public static final bp8 l(androidx.compose.ui.node.f fVar) {
        fVar.getClass();
        return y(fVar).b0(fVar, true);
    }

    public static final long l0(no5 no5Var) {
        no5Var.getClass();
        int i2 = vc7.e;
        return ((androidx.compose.ui.node.f) no5Var).d0(vc7.b);
    }

    public static final LinkedHashSet m(byte[] bArr) throws IOException {
        bArr.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bArr.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i2 = objectInputStream.readInt();
                    for (int i3 = 0; i3 < i2; i3++) {
                        Uri uri = Uri.parse(objectInputStream.readUTF());
                        boolean z = objectInputStream.readBoolean();
                        uri.getClass();
                        linkedHashSet.add(new no1(z, uri));
                    }
                    Unit unit = Unit.a;
                    objectInputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(objectInputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            Unit unit2 = Unit.a;
            byteArrayInputStream.close();
            return linkedHashSet;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                l8c.b(byteArrayInputStream, th3);
                throw th4;
            }
        }
    }

    public static void m0(Map map, Map map2) {
        if (map == null || map2 == null || map2.isEmpty()) {
            return;
        }
        for (Map.Entry entry : map2.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            Object obj = map.get(str);
            if (obj != null && xla.h(value) && xla.h(obj)) {
                if (!(obj instanceof HashMap)) {
                    HashMap map3 = new HashMap((Map) obj);
                    map.replace(str, xla.c(map3));
                    obj = map3;
                }
                Map mapC = xla.c(obj);
                value.getClass();
                m0(mapC, xla.c(value));
            } else {
                map.put(str, value);
            }
        }
    }

    public static final void n0(View view, Integer num) {
        view.getClass();
        if (num.intValue() != 0 || (view.getBackground() instanceof il1)) {
            kb0 kb0VarS = s(view);
            int iIntValue = num.intValue();
            if (kb0VarS.f3470h != iIntValue) {
                kb0VarS.f3470h = iIntValue;
                kb0VarS.k.setColor(iIntValue);
                kb0VarS.invalidateSelf();
            }
        }
    }

    public static void o() {
        try {
            SearchViewModel.A.clear();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static final void o0(View view, LogicalEdge logicalEdge, Integer num) {
        view.getClass();
        logicalEdge.getClass();
        oq0 oq0VarU = u(view);
        Integer[] numArr = oq0VarU.f;
        if (numArr == null) {
            numArr = new Integer[LogicalEdge.values().length];
        }
        oq0VarU.f = numArr;
        numArr[logicalEdge.ordinal()] = num;
        oq0VarU.m = true;
        oq0VarU.invalidateSelf();
    }

    public static final void p(View view, Canvas canvas) {
        RectF rectFQ;
        fm1 fm1VarC;
        canvas.getClass();
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        Drawable background = view.getBackground();
        il1 il1Var = background instanceof il1 ? (il1) background : null;
        if (il1Var == null) {
            canvas.clipRect(rect);
            return;
        }
        RectF rectF = new RectF();
        gz6 gz6Var = il1Var.j;
        if (gz6Var != null) {
            int layoutDirection = il1Var.getLayoutDirection();
            Context context = view.getContext();
            context.getClass();
            rectFQ = gz6Var.Q(layoutDirection, context);
        } else {
            rectFQ = null;
        }
        rectF.left = il1Var.getBounds().left + (rectFQ != null ? jr0.U(rectFQ.left) : 0.0f);
        rectF.top = il1Var.getBounds().top + (rectFQ != null ? jr0.U(rectFQ.top) : 0.0f);
        rectF.right = il1Var.getBounds().right - (rectFQ != null ? jr0.U(rectFQ.right) : 0.0f);
        rectF.bottom = il1Var.getBounds().bottom - (rectFQ != null ? jr0.U(rectFQ.bottom) : 0.0f);
        qq0 qq0Var = il1Var.k;
        if (qq0Var == null || !qq0Var.b()) {
            rectF.offset(rect.left, rect.top);
            canvas.clipRect(rectF);
            return;
        }
        qq0 qq0Var2 = il1Var.k;
        if (qq0Var2 != null) {
            int layoutDirection2 = il1Var.getLayoutDirection();
            Context context2 = view.getContext();
            context2.getClass();
            fm1VarC = qq0Var2.c(layoutDirection2, context2, jr0.S(il1Var.getBounds().width()), jr0.S(il1Var.getBounds().height()));
        } else {
            fm1VarC = null;
        }
        Path path = new Path();
        path.addRoundRect(rectF, new float[]{F(fm1VarC != null ? Float.valueOf(jr0.U(fm1VarC.a.a)) : null, rectFQ != null ? Float.valueOf(jr0.U(rectFQ.left)) : null), F(fm1VarC != null ? Float.valueOf(jr0.U(fm1VarC.a.b)) : null, rectFQ != null ? Float.valueOf(jr0.U(rectFQ.top)) : null), F(fm1VarC != null ? Float.valueOf(jr0.U(fm1VarC.b.a)) : null, rectFQ != null ? Float.valueOf(jr0.U(rectFQ.right)) : null), F(fm1VarC != null ? Float.valueOf(jr0.U(fm1VarC.b.b)) : null, rectFQ != null ? Float.valueOf(jr0.U(rectFQ.top)) : null), F(fm1VarC != null ? Float.valueOf(jr0.U(fm1VarC.d.a)) : null, rectFQ != null ? Float.valueOf(jr0.U(rectFQ.right)) : null), F(fm1VarC != null ? Float.valueOf(jr0.U(fm1VarC.d.b)) : null, rectFQ != null ? Float.valueOf(jr0.U(rectFQ.bottom)) : null), F(fm1VarC != null ? Float.valueOf(jr0.U(fm1VarC.c.a)) : null, rectFQ != null ? Float.valueOf(jr0.U(rectFQ.left)) : null), F(fm1VarC != null ? Float.valueOf(jr0.U(fm1VarC.c.b)) : null, rectFQ != null ? Float.valueOf(jr0.U(rectFQ.bottom)) : null)}, Path.Direction.CW);
        path.offset(rect.left, rect.top);
        canvas.clipPath(path);
    }

    public static final void p0(View view, BorderRadiusProp borderRadiusProp, vq5 vq5Var) {
        view.getClass();
        borderRadiusProp.getClass();
        il1 il1VarV = v(view);
        oq0 oq0Var = il1VarV.f;
        nb0 nb0Var = il1VarV.e;
        qq0 qq0Var = il1VarV.k;
        if (qq0Var == null) {
            qq0Var = new qq0();
            qq0Var.a = null;
            qq0Var.b = null;
            qq0Var.c = null;
            qq0Var.d = null;
            qq0Var.e = null;
            qq0Var.f = null;
            qq0Var.g = null;
            qq0Var.f3985h = null;
            qq0Var.f3986i = null;
            qq0Var.j = null;
            qq0Var.k = null;
            qq0Var.l = null;
            qq0Var.m = null;
        }
        il1VarV.k = qq0Var;
        switch (pq0.$EnumSwitchMapping$0[borderRadiusProp.ordinal()]) {
            case 1:
                qq0Var.a = vq5Var;
                break;
            case 2:
                qq0Var.b = vq5Var;
                break;
            case 3:
                qq0Var.c = vq5Var;
                break;
            case 4:
                qq0Var.d = vq5Var;
                break;
            case 5:
                qq0Var.e = vq5Var;
                break;
            case 6:
                qq0Var.f = vq5Var;
                break;
            case 7:
                qq0Var.g = vq5Var;
                break;
            case 8:
                qq0Var.f3985h = vq5Var;
                break;
            case 9:
                qq0Var.f3986i = vq5Var;
                break;
            case 10:
                qq0Var.j = vq5Var;
                break;
            case 11:
                qq0Var.k = vq5Var;
                break;
            case 12:
                qq0Var.l = vq5Var;
                break;
            case 13:
                qq0Var.m = vq5Var;
                break;
            default:
                l2c.g();
                return;
        }
        if (view instanceof ImageView) {
            s(view);
        }
        kb0 kb0Var = il1VarV.d;
        if (kb0Var != null) {
            kb0Var.b = il1VarV.k;
        }
        if (nb0Var != null) {
            nb0Var.b = il1VarV.k;
        }
        if (oq0Var != null) {
            oq0Var.c = il1VarV.k;
        }
        if (kb0Var != null) {
            kb0Var.invalidateSelf();
        }
        if (nb0Var != null) {
            nb0Var.invalidateSelf();
        }
        if (oq0Var != null) {
            oq0Var.invalidateSelf();
        }
        int i2 = 0;
        if (Build.VERSION.SDK_INT >= 28) {
            List list = il1VarV.c;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof ei7) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                ((ei7) obj2).f = il1VarV.k;
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            List list2 = il1VarV.f3029h;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : list2) {
                if (obj3 instanceof ty4) {
                    arrayList2.add(obj3);
                }
            }
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj4 = arrayList2.get(i2);
                i2++;
                ((ty4) obj4).f4241h = il1VarV.k;
            }
        }
        bi7 bi7Var = il1VarV.f3030i;
        if (bi7Var != null) {
            bi7Var.b = il1VarV.k;
        }
        il1VarV.invalidateSelf();
    }

    public static f94 q(int i2) {
        if (i2 != 0) {
            return i2 != 1 ? new x09() : new mz1();
        }
        return new x09();
    }

    public static final void q0(View view, BorderStyle borderStyle) {
        view.getClass();
        mq0 mq0Var = u(view).e;
        KProperty kProperty = oq0.z[0];
        mq0Var.getClass();
        kProperty.getClass();
        Object obj = mq0Var.b;
        mq0Var.b = borderStyle;
        if (Intrinsics.b(obj, borderStyle)) {
            return;
        }
        oq0 oq0Var = mq0Var.c;
        oq0Var.m = true;
        oq0Var.invalidateSelf();
    }

    public static Object r(Class cls) {
        try {
            return cls.asSubclass(iga.class).getConstructor(null).newInstance(null);
        } catch (Exception e2) {
            throw new ServiceConfigurationError("Provider " + cls.getName() + " could not be instantiated.", e2);
        }
    }

    public static final void r0(View view, LogicalEdge logicalEdge, Float f2) {
        view.getClass();
        logicalEdge.getClass();
        il1 il1VarV = v(view);
        oq0 oq0Var = il1VarV.f;
        nb0 nb0Var = il1VarV.e;
        gz6 gz6Var = il1VarV.j;
        if (gz6Var == null) {
            gz6Var = new gz6(8);
        }
        il1VarV.j = gz6Var;
        ((Float[]) gz6Var.b)[logicalEdge.ordinal()] = f2;
        oq0 oq0VarU = u(view);
        int spacingType = logicalEdge.toSpacingType();
        float fU = jr0.U(f2.floatValue());
        rq9 rq9Var = oq0VarU.b;
        Float fValueOf = rq9Var != null ? Float.valueOf(((float[]) rq9Var.c)[spacingType]) : null;
        int i2 = 0;
        if (!(fValueOf == null ? false : tv.o(fValueOf.floatValue(), fU))) {
            if (rq9Var != null) {
                rq9Var.d(fU, spacingType);
            }
            if (spacingType == 0 || spacingType == 1 || spacingType == 2 || spacingType == 3 || spacingType == 4 || spacingType == 5 || spacingType == 8) {
                oq0VarU.m = true;
            }
            oq0VarU.invalidateSelf();
        }
        kb0 kb0Var = il1VarV.d;
        if (kb0Var != null) {
            kb0Var.c = il1VarV.j;
        }
        if (nb0Var != null) {
            nb0Var.c = il1VarV.j;
        }
        if (oq0Var != null) {
            oq0Var.d = il1VarV.j;
        }
        if (kb0Var != null) {
            kb0Var.invalidateSelf();
        }
        if (nb0Var != null) {
            nb0Var.invalidateSelf();
        }
        if (oq0Var != null) {
            oq0Var.invalidateSelf();
        }
        gz6 gz6Var2 = il1VarV.j;
        if (gz6Var2 == null) {
            gz6Var2 = new gz6(8);
        }
        il1VarV.j = gz6Var2;
        ((Float[]) gz6Var2.b)[logicalEdge.ordinal()] = f2;
        if (Build.VERSION.SDK_INT >= 29) {
            List list = il1VarV.f3029h;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof ty4) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                ((ty4) obj2).g = il1VarV.j;
            }
        }
    }

    public static kb0 s(View view) {
        il1 il1VarV = v(view);
        kb0 kb0Var = il1VarV.d;
        if (kb0Var != null) {
            return kb0Var;
        }
        Context context = view.getContext();
        context.getClass();
        kb0 kb0Var2 = new kb0(context, il1VarV.k, il1VarV.j);
        view.setBackground(new il1(il1VarV.a, il1VarV.b, il1VarV.c, kb0Var2, il1VarV.e, il1VarV.f, il1VarV.g, il1VarV.f3029h, il1VarV.f3030i, il1VarV.j, il1VarV.k));
        return kb0Var2;
    }

    public static final void s0(View view, List list) {
        qq0 qq0Var;
        gz6 gz6Var;
        list.getClass();
        if (e94.x(view.getId()) != 2) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        il1 il1VarV = v(view);
        gz6 gz6Var2 = il1VarV.j;
        qq0 qq0Var2 = il1VarV.k;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rr0 rr0Var = (rr0) it.next();
            float f2 = rr0Var.a;
            float f3 = rr0Var.b;
            Integer num = rr0Var.c;
            int iIntValue = num != null ? num.intValue() : -16777216;
            Float f4 = rr0Var.d;
            float fFloatValue = f4 != null ? f4.floatValue() : 0.0f;
            Float f5 = rr0Var.e;
            float fFloatValue2 = f5 != null ? f5.floatValue() : 0.0f;
            Boolean bool = rr0Var.f;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            if (!zBooleanValue || Build.VERSION.SDK_INT < 29) {
                qq0Var = qq0Var2;
                gz6Var = gz6Var2;
                if (!zBooleanValue && Build.VERSION.SDK_INT >= 28) {
                    Context context = view.getContext();
                    context.getClass();
                    arrayList2.add(new ei7(context, iIntValue, f2, f3, fFloatValue, fFloatValue2, qq0Var));
                }
            } else {
                Context context2 = view.getContext();
                context2.getClass();
                qq0 qq0Var3 = qq0Var2;
                gz6 gz6Var3 = gz6Var2;
                ty4 ty4Var = new ty4(context2, iIntValue, f2, f3, fFloatValue, fFloatValue2, gz6Var3, qq0Var3);
                gz6Var = gz6Var3;
                qq0Var = qq0Var3;
                arrayList.add(ty4Var);
            }
            gz6Var2 = gz6Var;
            qq0Var2 = qq0Var;
        }
        il1 il1VarV2 = v(view);
        view.setBackground(new il1(il1VarV2.a, il1VarV2.b, arrayList2, il1VarV2.d, il1VarV2.e, il1VarV2.f, il1VarV2.g, arrayList, il1VarV2.f3030i, il1VarV2.j, il1VarV2.k));
    }

    public static nb0 t(View view) {
        il1 il1VarV = v(view);
        nb0 nb0Var = il1VarV.e;
        if (nb0Var != null) {
            return nb0Var;
        }
        Context context = view.getContext();
        context.getClass();
        nb0 nb0Var2 = new nb0(context, il1VarV.k, il1VarV.j);
        view.setBackground(new il1(il1VarV.a, il1VarV.b, il1VarV.c, il1VarV.d, nb0Var2, il1VarV.f, il1VarV.g, il1VarV.f3029h, il1VarV.f3030i, il1VarV.j, il1VarV.k));
        return nb0Var2;
    }

    public static void t0(ViewGroup viewGroup, float f2) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof g96) {
            ((g96) background).m(f2);
        }
    }

    public static oq0 u(View view) {
        il1 il1VarV = v(view);
        oq0 oq0Var = il1VarV.f;
        if (oq0Var != null) {
            return oq0Var;
        }
        Context context = view.getContext();
        context.getClass();
        qq0 qq0Var = il1VarV.k;
        oq0 oq0Var2 = new oq0(context, new rq9(), qq0Var, il1VarV.j, BorderStyle.SOLID);
        view.setBackground(new il1(il1VarV.a, il1VarV.b, il1VarV.c, il1VarV.d, il1VarV.e, oq0Var2, il1VarV.g, il1VarV.f3029h, il1VarV.f3030i, il1VarV.j, il1VarV.k));
        return oq0Var2;
    }

    public static final void u0(ReactViewGroup reactViewGroup, Drawable drawable) {
        reactViewGroup.getClass();
        il1 il1VarV = v(reactViewGroup);
        new il1(il1VarV.a, il1VarV.b, il1VarV.c, il1VarV.d, il1VarV.e, il1VarV.f, drawable, il1VarV.f3029h, il1VarV.f3030i, il1VarV.j, il1VarV.k);
    }

    public static il1 v(View view) {
        if (view.getBackground() instanceof il1) {
            Drawable background = view.getBackground();
            background.getClass();
            return (il1) background;
        }
        Context context = view.getContext();
        context.getClass();
        Drawable background2 = view.getBackground();
        EmptyList emptyList = EmptyList.INSTANCE;
        il1 il1Var = new il1(context, background2, emptyList, null, null, null, null, emptyList, null, null, null);
        view.setBackground(il1Var);
        return il1Var;
    }

    public static final byte[] v0(Set set) throws IOException {
        set.getClass();
        if (set.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(set.size());
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    no1 no1Var = (no1) it.next();
                    objectOutputStream.writeUTF(no1Var.a.toString());
                    objectOutputStream.writeBoolean(no1Var.b);
                }
                Unit unit = Unit.a;
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArray.getClass();
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(objectOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                l8c.b(byteArrayOutputStream, th3);
                throw th4;
            }
        }
    }

    public static bi7 w(View view) {
        il1 il1VarV = v(view);
        bi7 bi7Var = il1VarV.f3030i;
        if (bi7Var != null) {
            return bi7Var;
        }
        qq0 qq0Var = il1VarV.k;
        Context context = view.getContext();
        context.getClass();
        bi7 bi7Var2 = new bi7(context, qq0Var, OutlineStyle.SOLID);
        view.setBackground(new il1(il1VarV.a, il1VarV.b, il1VarV.c, il1VarV.d, il1VarV.e, il1VarV.f, il1VarV.g, il1VarV.f3029h, bi7Var2, il1VarV.j, il1VarV.k));
        return bi7Var2;
    }

    public static void w0(View view, g96 g96Var) {
        v53 v53Var = g96Var.a.b;
        if (v53Var == null || !v53Var.a) {
            return;
        }
        float fI = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            WeakHashMap weakHashMap = d7b.a;
            fI += r6b.i((View) parent);
        }
        f96 f96Var = g96Var.a;
        if (f96Var.l != fI) {
            f96Var.l = fI;
            g96Var.w();
        }
    }

    public static int x(float[] fArr, int[] iArr, byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < 6; i3++) {
            int iCeil = (int) Math.ceil(fArr[i3]);
            iArr[i3] = iCeil;
            if (i2 > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i2 = iCeil;
            }
            if (i2 == iCeil) {
                bArr[i3] = (byte) (bArr[i3] + 1);
            }
        }
        return i2;
    }

    public static void x0(ViewGroup viewGroup) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof g96) {
            w0(viewGroup, (g96) background);
        }
    }

    public static final androidx.compose.ui.node.f y(no5 no5Var) {
        androidx.compose.ui.node.f fVar;
        no5Var.getClass();
        androidx.compose.ui.node.f fVar2 = (androidx.compose.ui.node.f) no5Var;
        androidx.compose.ui.node.f fVarT = fVar2.T();
        while (true) {
            androidx.compose.ui.node.f fVar3 = fVarT;
            fVar = fVar2;
            fVar2 = fVar3;
            if (fVar2 == null) {
                break;
            }
            fVarT = fVar2.T();
        }
        androidx.compose.ui.node.f fVar4 = fVar.f;
        while (true) {
            androidx.compose.ui.node.f fVar5 = fVar;
            fVar = fVar4;
            if (fVar == null) {
                return fVar5;
            }
            fVar4 = fVar.f;
        }
    }

    public static final int y0(WorkInfo$State workInfo$State) {
        workInfo$State.getClass();
        switch (pvb.$EnumSwitchMapping$0[workInfo$State.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                l2c.g();
                return 0;
        }
    }

    public static dr7 z(HallBookBean hallBookBean) {
        SeriesCombineInfo playList;
        BookMarkInfo book_mark;
        hallBookBean.getClass();
        if (hallBookBean.getItem_type() != 4 || (playList = hallBookBean.getPlayList()) == null) {
            return null;
        }
        String id = playList.getId();
        String pic = playList.getPic();
        HallBannerInfo hallPic = hallBookBean.getHallPic();
        String pic2 = hallPic != null ? hallPic.getPic() : null;
        int viewStatus = playList.getViewStatus();
        List<SeriesCombineBookInfo> list = playList.getList();
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        List<SeriesCombineBookInfo> list2 = list;
        ArrayList arrayList = new ArrayList(dd1.o(list2, 10));
        for (SeriesCombineBookInfo seriesCombineBookInfo : list2) {
            seriesCombineBookInfo.getClass();
            String resolvedBookId = seriesCombineBookInfo.getResolvedBookId();
            int bookStatus = seriesCombineBookInfo.getBookStatus();
            boolean z = seriesCombineBookInfo.getBookInfo() != null;
            String bookPic = seriesCombineBookInfo.getBookPic();
            HallBookBean bookInfo = seriesCombineBookInfo.getBookInfo();
            Integer numValueOf = bookInfo != null ? Integer.valueOf(bookInfo.getBook_type()) : null;
            HallBookBean bookInfo2 = seriesCombineBookInfo.getBookInfo();
            Integer numValueOf2 = bookInfo2 != null ? Integer.valueOf(bookInfo2.is_preview()) : null;
            HallBookBean bookInfo3 = seriesCombineBookInfo.getBookInfo();
            Boolean boolValueOf = bookInfo3 != null ? Boolean.valueOf(bookInfo3.getHave_trailer()) : null;
            HallBookBean bookInfo4 = seriesCombineBookInfo.getBookInfo();
            StartPlay start_play = bookInfo4 != null ? bookInfo4.getStart_play() : null;
            HallBookBean bookInfo5 = seriesCombineBookInfo.getBookInfo();
            String report = bookInfo5 != null ? bookInfo5.getReport() : null;
            HallBookBean bookInfo6 = seriesCombineBookInfo.getBookInfo();
            String t_book_id = bookInfo6 != null ? bookInfo6.getT_book_id() : null;
            HallBookBean bookInfo7 = seriesCombineBookInfo.getBookInfo();
            arrayList.add(new cr7(resolvedBookId, bookStatus, z, bookPic, numValueOf, numValueOf2, boolValueOf, start_play, report, t_book_id, (bookInfo7 == null || (book_mark = bookInfo7.getBook_mark()) == null) ? null : Integer.valueOf(book_mark.getType())));
        }
        return new dr7(id, pic, pic2, viewStatus, arrayList);
    }

    public static void z0(ViewGroup viewGroup, boolean z) {
        if (Build.VERSION.SDK_INT >= 29) {
            j9b.b(viewGroup, z);
        } else if (m) {
            try {
                j9b.b(viewGroup, z);
            } catch (NoSuchMethodError unused) {
                m = false;
            }
        }
    }

    public abstract Object E(int i2, int i3);

    public abstract int G();

    public abstract int H();

    public abstract boolean f(int i2, int i3);

    public abstract void f0(int i2);

    public abstract boolean g(int i2, int i3);

    public abstract void g0(Typeface typeface);

    public abstract void h0(Object obj, int i2, Object obj2, Object obj3);

    public void n(int i2) {
        new Handler(Looper.getMainLooper()).post(new s20(this, i2, 21));
    }
}
