package defpackage;

import android.R;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.Base64;
import android.util.Log;
import android.util.Xml;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.b;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.node.e;
import androidx.compose.ui.node.f;
import androidx.compose.ui.semantics.NodeLocationHolder$ComparisonStrategy;
import androidx.compose.ui.semantics.a;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.Lifecycle$State;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import com.facebook.appevents.codeless.internal.EventBinding$ActionType;
import com.facebook.appevents.codeless.internal.EventBinding$MappingMethod;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.util.RCTLog;
import com.google.firebase.encoders.EncodingException;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookSeries;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.GridSeriesCombineCoverView;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.RoundImageView;
import com.tapjoy.TJAdUnitConstants;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlin.text.d;
import kotlinx.coroutines.c;
import kotlinx.serialization.KSerializer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class r34 implements jdb {
    public static sq7 a = null;
    public static volatile boolean b = false;
    public static Method j;
    public static boolean k;
    public static final int[] c = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
    public static final int[] d = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
    public static final int[] e = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
    public static final int[] f = {R.attr.name, R.attr.pathData};
    public static final ii2 g = new ii2(4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final gc1 f4008h = new gc1(11);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f4009i = new Object();
    public static final u57 l = new u57(18);

    public static final byte[] A(gq9 gq9Var) {
        gq9Var.getClass();
        return C(gq9Var, -1);
    }

    public static final byte[] B(gq9 gq9Var, int i2) {
        gq9Var.getClass();
        long j2 = i2;
        if (j2 >= 0) {
            return C(gq9Var, i2);
        }
        gha.i(ij6.l(j2, "byteCount (", ") < 0"));
        return null;
    }

    public static final byte[] C(gq9 gq9Var, int i2) throws EOFException {
        if (i2 == -1) {
            for (long j2 = 2147483647L; gq9Var.getBuffer().c < 2147483647L && gq9Var.request(j2); j2 *= 2) {
            }
            if (gq9Var.getBuffer().c >= 2147483647L) {
                zg0.n(gq9Var.getBuffer().c, "Can't create an array of size ");
                return null;
            }
            i2 = (int) gq9Var.getBuffer().c;
        } else {
            gq9Var.require(i2);
        }
        byte[] bArr = new byte[i2];
        E(gq9Var.getBuffer(), bArr, 0, i2);
        return bArr;
    }

    public static List D(Resources resources, int i2) {
        if (i2 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i2);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (gv3.a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i3 = 0; i3 < typedArrayObtainTypedArray.length(); i3++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i3, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i2);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    public static final void E(gq9 gq9Var, byte[] bArr, int i2, int i3) throws EOFException {
        gq9Var.getClass();
        bArr.getClass();
        d12.g(bArr.length, i2, i3);
        int i4 = i2;
        while (i4 < i3) {
            int iP = gq9Var.P(i4, i3, bArr);
            if (iP == -1) {
                throw new EOFException("Source exhausted before reading " + (i3 - i2) + " bytes. Only " + iP + " bytes were read.");
            }
            i4 += iP;
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01d4 A[EDGE_INSN: B:115:0x01d4->B:94:0x01d4 BREAK  A[LOOP:0: B:3:0x0006->B:117:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:90:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:92:0x01cf  */
    public static n21 F(mna mnaVar, zc zcVar, zg0 zg0Var) throws IOException {
        mna mnaVar2;
        n21 n21Var;
        n21 n21Var2;
        URL url;
        mna mnaVar3 = mnaVar;
        int i2 = 5;
        do {
            o21 o21Var = (o21) zcVar.b;
            URL url2 = (URL) mnaVar3.c;
            String strW = r32.w("CctTransportBackend");
            if (Log.isLoggable(strW, 4)) {
                Log.i(strW, String.format("Making request to: %s", url2));
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) url2.openConnection();
            httpURLConnection.setConnectTimeout(30000);
            httpURLConnection.setReadTimeout(o21Var.g);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.3.0 android/");
            httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_ENCODING, "gzip");
            httpURLConnection.setRequestProperty("Content-Type", ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
            httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
            String str = (String) mnaVar3.b;
            if (str != null) {
                httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
            }
            try {
                OutputStream outputStream = httpURLConnection.getOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                    try {
                        aa4 aa4Var = o21Var.a;
                        w60 w60Var = (w60) mnaVar3.d;
                        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                        oj5 oj5Var = (oj5) aa4Var.b;
                        vk5 vk5Var = new vk5(bufferedWriter, oj5Var.a, oj5Var.b, oj5Var.c, oj5Var.d);
                        vk5Var.h(w60Var);
                        vk5Var.j();
                        vk5Var.b.flush();
                        gZIPOutputStream.close();
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        int responseCode = httpURLConnection.getResponseCode();
                        Integer numValueOf = Integer.valueOf(responseCode);
                        String strW2 = r32.w("CctTransportBackend");
                        if (Log.isLoggable(strW2, 4)) {
                            Log.i(strW2, String.format("Status Code: %d", numValueOf));
                        }
                        r32.g(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                        r32.g(httpURLConnection.getHeaderField(HttpHeaders.CONTENT_ENCODING), "CctTransportBackend", "Content-Encoding: %s");
                        if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                            if (responseCode != 200) {
                                mnaVar2 = null;
                                n21Var2 = new n21(responseCode, null, 0L);
                            } else {
                                InputStream inputStream = httpURLConnection.getInputStream();
                                try {
                                    InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField(HttpHeaders.CONTENT_ENCODING)) ? new GZIPInputStream(inputStream) : inputStream;
                                    try {
                                        n21 n21Var3 = new n21(responseCode, null, j90.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).a);
                                        if (gZIPInputStream != null) {
                                            gZIPInputStream.close();
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        n21Var2 = n21Var3;
                                    } catch (Throwable th) {
                                        if (gZIPInputStream == null) {
                                            throw th;
                                        }
                                        try {
                                            gZIPInputStream.close();
                                            throw th;
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    if (inputStream == null) {
                                        throw th3;
                                    }
                                    try {
                                        inputStream.close();
                                        throw th3;
                                    } catch (Throwable th4) {
                                        th3.addSuppressed(th4);
                                        throw th3;
                                    }
                                }
                            }
                            url = (URL) n21Var2.c;
                            if (url != null) {
                                r32.g(url, "CctTransportBackend", "Following redirect to: %s");
                                mnaVar3 = new mna(url, (w60) mnaVar3.d, (String) mnaVar3.b);
                            } else {
                                mnaVar3 = mnaVar2;
                            }
                            if (mnaVar3 != null) {
                                break;
                            }
                            i2--;
                        } else {
                            n21Var2 = new n21(responseCode, new URL(httpURLConnection.getHeaderField(HttpHeaders.LOCATION)), 0L);
                        }
                        mnaVar2 = null;
                    } catch (Throwable th5) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                } catch (Throwable th7) {
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Throwable th8) {
                            th7.addSuppressed(th8);
                        }
                    }
                    throw th7;
                }
            } catch (EncodingException e2) {
                e = e2;
                r32.i(e, "CctTransportBackend", "Couldn't encode request, returning with 400");
                mnaVar2 = null;
                n21Var = new n21(400, null, 0L);
                n21Var2 = n21Var;
            } catch (ConnectException e3) {
                e = e3;
                mnaVar2 = null;
                r32.i(e, "CctTransportBackend", "Couldn't open connection, returning with 500");
                n21Var = new n21(500, null, 0L);
                n21Var2 = n21Var;
            } catch (UnknownHostException e4) {
                e = e4;
                mnaVar2 = null;
                r32.i(e, "CctTransportBackend", "Couldn't open connection, returning with 500");
                n21Var = new n21(500, null, 0L);
                n21Var2 = n21Var;
            } catch (IOException e5) {
                e = e5;
                r32.i(e, "CctTransportBackend", "Couldn't encode request, returning with 400");
                mnaVar2 = null;
                n21Var = new n21(400, null, 0L);
                n21Var2 = n21Var;
            }
            url = (URL) n21Var2.c;
            if (url != null) {
                r32.g(url, "CctTransportBackend", "Following redirect to: %s");
                mnaVar3 = new mna(url, (w60) mnaVar3.d, (String) mnaVar3.b);
            } else {
                mnaVar3 = mnaVar2;
            }
            if (mnaVar3 != null) {
                break;
                break;
            }
            i2--;
        } while (i2 >= 1);
        return n21Var2;
    }

    public static gq2 G(HallBookBean hallBookBean) {
        List listE = id9.e(hallBookBean);
        return new gq2(n(0, listE), n(1, listE), n(2, listE));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void H(TextView textView, int i2, int i3) {
        if (Build.VERSION.SDK_INT >= 27) {
            gba.f(textView, i2, i3, 1, 0);
        } else if (textView instanceof n60) {
            ((n60) textView).setAutoSizeTextTypeUniformWithConfiguration(i2, i3, 1, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void I(TextView textView, int i2) {
        if (Build.VERSION.SDK_INT >= 27) {
            gba.h(textView, i2);
        } else if (textView instanceof n60) {
            ((n60) textView).setAutoSizeTextTypeWithDefaults(i2);
        }
    }

    public static void J(TextView textView, int i2) {
        abc.o(i2);
        if (Build.VERSION.SDK_INT >= 28) {
            hba.d(textView, i2);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), i2 + i3, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void K(TextView textView, int i2) {
        abc.o(i2);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i2 - i3);
        }
    }

    public static void L(TextView textView, int i2) {
        abc.o(i2);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i2 != fontMetricsInt) {
            textView.setLineSpacing(i2 - fontMetricsInt, 1.0f);
        }
    }

    public static void M(j8c j8cVar, float f2) {
        p09 p09Var = (p09) j8cVar.a;
        CardView cardView = (CardView) j8cVar.b;
        boolean useCompatPadding = cardView.getUseCompatPadding();
        boolean preventCornerOverlap = cardView.getPreventCornerOverlap();
        if (f2 != p09Var.e || p09Var.f != useCompatPadding || p09Var.g != preventCornerOverlap) {
            p09Var.e = f2;
            p09Var.f = useCompatPadding;
            p09Var.g = preventCornerOverlap;
            p09Var.b(null);
            p09Var.invalidateSelf();
        }
        if (!cardView.getUseCompatPadding()) {
            j8cVar.I(0, 0, 0, 0);
            return;
        }
        p09 p09Var2 = (p09) j8cVar.a;
        float f3 = p09Var2.e;
        float f4 = p09Var2.a;
        int iCeil = (int) Math.ceil(q09.a(f3, f4, cardView.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(q09.b(f3, f4, cardView.getPreventCornerOverlap()));
        j8cVar.I(iCeil, iCeil2, iCeil, iCeil2);
    }

    public static void N(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i2 = 1;
        while (i2 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i2++;
            } else if (next == 3) {
                i2--;
            }
        }
    }

    public static String O(int i2) {
        Object[] objArr = {Integer.valueOf(Color.red(i2)), Integer.valueOf(Color.green(i2)), Integer.valueOf(Color.blue(i2)), Double.valueOf(((double) Color.alpha(i2)) / 255.0d)};
        int i3 = jya.a;
        return String.format(Locale.US, "rgba(%d,%d,%d,%.3f)", objArr);
    }

    public static ActionMode.Callback P(ActionMode.Callback callback) {
        return (!(callback instanceof jba) || Build.VERSION.SDK_INT < 26) ? callback : ((jba) callback).a;
    }

    public static void Q(int i2, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null || layoutParams.height == i2) {
            return;
        }
        layoutParams.height = i2;
        view.setLayoutParams(layoutParams);
        view.requestLayout();
    }

    public static final void R(ReactContext reactContext, String str) {
        if (reactContext != null && reactContext.hasActiveReactInstance()) {
            ((RCTLog) reactContext.getJSModule(RCTLog.class)).logIfNoNativeHook("warn", str);
        }
        xi3.o("ReactNative", str);
    }

    public static ActionMode.Callback S(ActionMode.Callback callback, TextView textView) {
        int i2 = Build.VERSION.SDK_INT;
        return (i2 < 26 || i2 > 27 || (callback instanceof jba) || callback == null) ? callback : new jba(callback, textView);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object T(ContinuationImpl continuationImpl) {
        Object coroutine_suspended;
        CoroutineContext context = continuationImpl.getContext();
        c.e(context);
        Continuation continuationIntercepted = IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl);
        kw2 kw2Var = continuationIntercepted instanceof kw2 ? (kw2) continuationIntercepted : null;
        if (kw2Var == null) {
            coroutine_suspended = Unit.a;
        } else {
            ns1 ns1Var = kw2Var.d;
            if (xz8.L(ns1Var, context)) {
                kw2Var.f = Unit.a;
                kw2Var.c = 1;
                ns1Var.n(context, kw2Var);
            } else {
                rwb rwbVar = new rwb(rwb.b);
                CoroutineContext coroutineContextPlus = context.plus(rwbVar);
                Unit unit = Unit.a;
                kw2Var.f = unit;
                kw2Var.c = 1;
                ns1Var.n(coroutineContextPlus, kw2Var);
                if (rwbVar.a) {
                    pc3 pc3VarA = xba.a();
                    iy iyVar = pc3VarA.d;
                    if (iyVar != null ? iyVar.isEmpty() : true) {
                        coroutine_suspended = Unit.a;
                    } else if (pc3VarA.b >= 4294967296L) {
                        kw2Var.f = unit;
                        kw2Var.c = 1;
                        pc3VarA.u0(kw2Var);
                        coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                    } else {
                        pc3VarA.v0(true);
                        try {
                            kw2Var.run();
                            do {
                            } while (pc3VarA.A0());
                        } catch (Throwable th) {
                            try {
                                kw2Var.h(th);
                            } catch (Throwable th2) {
                                pc3VarA.n0(true);
                                throw th2;
                            }
                        }
                        pc3VarA.n0(true);
                        coroutine_suspended = Unit.a;
                    }
                }
            }
            coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        }
        if (coroutine_suspended == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return coroutine_suspended == m55.getCOROUTINE_SUSPENDED() ? coroutine_suspended : Unit.a;
    }

    public static final long d(int i2, int i3) {
        long j2 = (((long) i3) & 4294967295L) | (((long) i2) << 32);
        int i4 = c05.c;
        return j2;
    }

    public static final void e(int i2, List list) {
        int size = list.size();
        if (i2 < 0 || i2 >= size) {
            l2c.i(ij6.j(i2, size, "Index ", " is out of bounds. The list has ", " elements."));
        }
    }

    public static final void f(int i2, int i3, List list) {
        int size = list.size();
        if (i2 > i3) {
            zg0.p(ij6.j(i2, i3, "Indices are out of order. fromIndex (", ") is greater than toIndex (", ")."));
            return;
        }
        if (i2 < 0) {
            l2c.i(ij6.k(i2, "fromIndex (", ") is less than 0."));
            return;
        }
        if (i3 <= size) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is more than than the list size (" + size + ')');
    }

    public static sd0 g(b bVar, ds5 ds5Var, Function1 function1) {
        bVar.getClass();
        sd0 sd0Var = new sd0(function1, 7);
        if (ds5Var != null) {
            bVar.a(ds5Var, sd0Var);
            return sd0Var;
        }
        bVar.b(sd0Var);
        return sd0Var;
    }

    public static final void h(LinearLayout linearLayout, float[] fArr, Function0 function0) {
        linearLayout.getClass();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, "translationX", Arrays.copyOf(fArr, fArr.length));
        objectAnimatorOfFloat.setDuration(320L);
        objectAnimatorOfFloat.addListener(new oo(0, function0));
        gf8.e(objectAnimatorOfFloat, linearLayout, com.newleaf.app.android.victor.R.id.tag_view_common_animator);
    }

    public static final void i(View view, long j2, float[] fArr, Function0 function0) {
        view.getClass();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", Arrays.copyOf(fArr, fArr.length));
        objectAnimatorOfFloat.setDuration(j2);
        objectAnimatorOfFloat.addListener(new oo(1, function0));
        gf8.e(objectAnimatorOfFloat, view, com.newleaf.app.android.victor.R.id.tag_view_common_animator);
    }

    public static void j(i95 i95Var, Pair pair) {
        int iE = goa.e(54.0f);
        View view = i95Var.d;
        view.setMinimumHeight(goa.e(4.0f) + ((Number) pair.getSecond()).intValue() + iE);
        view.getClass();
        Q(-2, view);
        ConstraintLayout constraintLayout = i95Var.t;
        constraintLayout.setMinimumHeight(iE);
        Q(-2, constraintLayout);
        RoundImageView roundImageView = i95Var.u;
        roundImageView.getClass();
        Q(((Number) pair.getSecond()).intValue(), roundImageView);
        ViewStub viewStub = (ViewStub) i95Var.B.a;
        if (viewStub != null) {
            Q(((Number) pair.getSecond()).intValue(), viewStub);
        }
        GridSeriesCombineCoverView gridSeriesCombineCoverView = (GridSeriesCombineCoverView) view.findViewById(com.newleaf.app.android.victor.R.id.grid_series_cover_view);
        if (gridSeriesCombineCoverView != null) {
            Q(((Number) pair.getSecond()).intValue(), gridSeriesCombineCoverView);
        }
        view.requestLayout();
    }

    public static final void k(xab xabVar, n59 n59Var, qr5 qr5Var) {
        n59Var.getClass();
        qr5Var.getClass();
        f59 f59Var = (f59) xabVar.c("androidx.lifecycle.savedstate.vm.tag");
        if (f59Var == null || f59Var.c) {
            return;
        }
        f59Var.a(n59Var, qr5Var);
        Lifecycle$State lifecycle$StateB = qr5Var.b();
        if (lifecycle$StateB == Lifecycle$State.INITIALIZED || lifecycle$StateB.isAtLeast(Lifecycle$State.STARTED)) {
            n59Var.d();
        } else {
            qr5Var.a(new qw3(3, qr5Var, n59Var));
        }
    }

    public static byte l(long j2) {
        xz8.h(j2, "out of range: %s", (j2 >> 8) == 0);
        return (byte) j2;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00bb  */
    public static final KSerializer m(KClass kClass, KSerializer... kSerializerArr) throws IllegalAccessException, InvocationTargetException {
        Object obj;
        KSerializer kSerializer;
        Class<?> cls;
        Object obj2;
        KSerializer kSerializerU;
        Field field;
        gc9 gc9Var;
        kClass.getClass();
        Class clsH = rv.H(kClass);
        KSerializer[] kSerializerArr2 = (KSerializer[]) Arrays.copyOf(kSerializerArr, kSerializerArr.length);
        if (clsH.isEnum() && clsH.getAnnotation(gc9.class) == null && clsH.getAnnotation(o28.class) == null) {
            Object[] enumConstants = clsH.getEnumConstants();
            String canonicalName = clsH.getCanonicalName();
            canonicalName.getClass();
            enumConstants.getClass();
            return new zq1(canonicalName, (Enum[]) enumConstants);
        }
        KSerializer[] kSerializerArr3 = (KSerializer[]) Arrays.copyOf(kSerializerArr2, kSerializerArr2.length);
        r28 r28Var = null;
        try {
            Field declaredField = clsH.getDeclaredField("Companion");
            declaredField.setAccessible(true);
            obj = declaredField.get(null);
        } catch (Throwable unused) {
            obj = null;
        }
        KSerializer kSerializerU2 = obj == null ? null : u(obj, (KSerializer[]) Arrays.copyOf(kSerializerArr3, kSerializerArr3.length));
        if (kSerializerU2 != null) {
            return kSerializerU2;
        }
        String canonicalName2 = clsH.getCanonicalName();
        if (canonicalName2 == null || d.y(canonicalName2, "java.", false) || d.y(canonicalName2, "kotlin.", false)) {
            kSerializer = null;
        } else {
            Field[] declaredFields = clsH.getDeclaredFields();
            declaredFields.getClass();
            int length = declaredFields.length;
            Field field2 = null;
            int i2 = 0;
            boolean z = false;
            while (true) {
                if (i2 >= length) {
                    if (!z) {
                        break;
                    }
                    break;
                }
                Field field3 = declaredFields[i2];
                if (Intrinsics.b(field3.getName(), "INSTANCE") && Intrinsics.b(field3.getType(), clsH) && Modifier.isStatic(field3.getModifiers())) {
                    if (!z) {
                        z = true;
                        field2 = field3;
                    }
                }
                i2++;
                field2 = null;
                break;
            }
            if (field2 == null) {
                kSerializer = null;
            } else {
                Object obj3 = field2.get(null);
                Method[] methods = clsH.getMethods();
                methods.getClass();
                int length2 = methods.length;
                Method method = null;
                int i3 = 0;
                boolean z2 = false;
                while (true) {
                    if (i3 >= length2) {
                        if (!z2) {
                            break;
                        }
                        break;
                    }
                    Method method2 = methods[i3];
                    if (Intrinsics.b(method2.getName(), "serializer")) {
                        Class<?>[] parameterTypes = method2.getParameterTypes();
                        parameterTypes.getClass();
                        if (parameterTypes.length == 0 && Intrinsics.b(method2.getReturnType(), KSerializer.class)) {
                            if (!z2) {
                                z2 = true;
                                method = method2;
                            }
                        }
                    }
                    i3++;
                    method = null;
                    break;
                }
                if (method == null) {
                    kSerializer = null;
                } else {
                    Object objInvoke = method.invoke(obj3, null);
                    if (objInvoke instanceof KSerializer) {
                        kSerializer = (KSerializer) objInvoke;
                    } else {
                        kSerializer = null;
                    }
                }
            }
        }
        if (kSerializer != null) {
            return kSerializer;
        }
        KSerializer[] kSerializerArr4 = (KSerializer[]) Arrays.copyOf(kSerializerArr2, kSerializerArr2.length);
        Class<?>[] declaredClasses = clsH.getDeclaredClasses();
        declaredClasses.getClass();
        int length3 = declaredClasses.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length3) {
                cls = null;
                break;
            }
            cls = declaredClasses[i4];
            if (cls.getAnnotation(tu6.class) != null) {
                break;
            }
            i4++;
        }
        if (cls == null) {
            obj2 = null;
        } else {
            try {
                Field declaredField2 = clsH.getDeclaredField(cls.getSimpleName());
                declaredField2.setAccessible(true);
                obj2 = declaredField2.get(null);
            } catch (Throwable unused2) {
                obj2 = null;
            }
        }
        if (obj2 == null || (kSerializerU = u(obj2, (KSerializer[]) Arrays.copyOf(kSerializerArr4, kSerializerArr4.length))) == null) {
            try {
                Class<?>[] declaredClasses2 = clsH.getDeclaredClasses();
                declaredClasses2.getClass();
                int length4 = declaredClasses2.length;
                Class<?> cls2 = null;
                int i5 = 0;
                boolean z3 = false;
                while (true) {
                    if (i5 < length4) {
                        Class<?> cls3 = declaredClasses2[i5];
                        if (cls3.getSimpleName().equals("$serializer")) {
                            if (!z3) {
                                z3 = true;
                                cls2 = cls3;
                            }
                        }
                        i5++;
                    } else if (!z3) {
                    }
                    cls2 = null;
                    break;
                }
                Object obj4 = (cls2 == null || (field = cls2.getField("INSTANCE")) == null) ? null : field.get(null);
                kSerializerU = obj4 instanceof KSerializer ? (KSerializer) obj4 : null;
            } catch (NoSuchFieldException unused3) {
            }
        }
        if (kSerializerU != null) {
            return kSerializerU;
        }
        if (clsH.getAnnotation(o28.class) != null || ((gc9Var = (gc9) clsH.getAnnotation(gc9.class)) != null && wq8.a(gc9Var.with()).equals(wq8.a(r28.class)))) {
            r28Var = new r28(wq8.a(clsH));
        }
        return r28Var;
    }

    public static String n(int i2, List list) {
        HallBookBean book_info;
        String book_pic;
        BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) CollectionsKt.R(i2, list);
        if (bookDetailSeriesItem == null || (book_info = bookDetailSeriesItem.getBook_info()) == null || (book_pic = book_info.getBook_pic()) == null || book_pic.length() <= 0) {
            return null;
        }
        return book_pic;
    }

    public static final e o(e eVar, Function1 function1) {
        eVar.getClass();
        if (((Boolean) function1.invoke(eVar)).booleanValue()) {
            return eVar;
        }
        bs6 bs6VarI = eVar.i();
        int i2 = bs6VarI.a.c;
        for (int i3 = 0; i3 < i2; i3++) {
            e eVarO = o((e) bs6VarI.get(i3), function1);
            if (eVarO != null) {
                return eVarO;
            }
        }
        return null;
    }

    public static final void p(e eVar, ArrayList arrayList) {
        ArrayList arrayList2;
        eVar.getClass();
        if (eVar.q()) {
            ArrayList arrayList3 = new ArrayList();
            bs6 bs6VarI = eVar.i();
            int i2 = bs6VarI.a.c;
            for (int i3 = 0; i3 < i2; i3++) {
                e eVar2 = (e) bs6VarI.get(i3);
                if (eVar2.q()) {
                    arrayList3.add(new a(eVar, eVar2));
                }
            }
            try {
                NodeLocationHolder$ComparisonStrategy nodeLocationHolder$ComparisonStrategy = a.e;
                NodeLocationHolder$ComparisonStrategy nodeLocationHolder$ComparisonStrategy2 = NodeLocationHolder$ComparisonStrategy.Stripe;
                nodeLocationHolder$ComparisonStrategy2.getClass();
                a.e = nodeLocationHolder$ComparisonStrategy2;
                arrayList2 = new ArrayList(arrayList3);
                gd1.q(arrayList2);
            } catch (IllegalArgumentException unused) {
                NodeLocationHolder$ComparisonStrategy nodeLocationHolder$ComparisonStrategy3 = a.e;
                NodeLocationHolder$ComparisonStrategy nodeLocationHolder$ComparisonStrategy4 = NodeLocationHolder$ComparisonStrategy.Location;
                nodeLocationHolder$ComparisonStrategy4.getClass();
                a.e = nodeLocationHolder$ComparisonStrategy4;
                arrayList2 = new ArrayList(arrayList3);
                gd1.q(arrayList2);
            }
            ArrayList arrayList4 = new ArrayList(arrayList2.size());
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                arrayList4.add(((a) arrayList2.get(i4)).b);
            }
            int size2 = arrayList4.size();
            for (int i5 = 0; i5 < size2; i5++) {
                e eVar3 = (e) arrayList4.get(i5);
                ua9 ua9VarC = sa2.C(eVar3);
                if (ua9VarC != null) {
                    arrayList.add(ua9VarC);
                } else {
                    p(eVar3, arrayList);
                }
            }
        }
    }

    public static final f q(e eVar) {
        f fVar;
        eVar.getClass();
        ua9 ua9VarB = sa2.B(eVar);
        if (ua9VarB == null) {
            ua9VarB = sa2.C(eVar);
        }
        return (ua9VarB == null || (fVar = ua9VarB.a) == null) ? eVar.B : fVar;
    }

    public static float r(al1 al1Var) {
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(621183615);
        dVar.O(-1528360391);
        long j2 = ((kd1) dVar.j(androidx.compose.material.d.a)).a;
        if (((de1) dVar.j(androidx.compose.material.b.a)).d()) {
            in7.x0(j2);
        } else {
            in7.x0(j2);
        }
        dVar.p(false);
        dVar.p(false);
        return 0.38f;
    }

    public static xb3 s(JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        String string = jSONObject.getString("event_name");
        String string2 = jSONObject.getString(TJAdUnitConstants.String.METHOD);
        string2.getClass();
        Locale locale = Locale.ENGLISH;
        locale.getClass();
        String upperCase = string2.toUpperCase(locale);
        upperCase.getClass();
        EventBinding$MappingMethod eventBinding$MappingMethodValueOf = EventBinding$MappingMethod.valueOf(upperCase);
        String string3 = jSONObject.getString("event_type");
        string3.getClass();
        String upperCase2 = string3.toUpperCase(locale);
        upperCase2.getClass();
        EventBinding$ActionType eventBinding$ActionTypeValueOf = EventBinding$ActionType.valueOf(upperCase2);
        String string4 = jSONObject.getString("app_version");
        JSONArray jSONArray = jSONObject.getJSONArray(MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
            jSONObject2.getClass();
            arrayList.add(new wl7(jSONObject2));
        }
        String strOptString = jSONObject.optString("path_type", "absolute");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("parameters");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            int length2 = jSONArrayOptJSONArray.length();
            for (int i3 = 0; i3 < length2; i3++) {
                JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i3);
                jSONObject3.getClass();
                arrayList2.add(new uk7(jSONObject3));
            }
        }
        String strOptString2 = jSONObject.optString("component_id");
        String strOptString3 = jSONObject.optString("activity_name");
        string.getClass();
        string4.getClass();
        strOptString2.getClass();
        strOptString.getClass();
        strOptString3.getClass();
        return new xb3(string, eventBinding$MappingMethodValueOf, eventBinding$ActionTypeValueOf, string4, arrayList, arrayList2, strOptString2, strOptString, strOptString3);
    }

    public static i48 t(AppCompatTextView appCompatTextView) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            return new i48(hba.c(appCompatTextView));
        }
        TextPaint textPaint = new TextPaint(appCompatTextView.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int iA = eba.a(appCompatTextView);
        int iD = eba.d(appCompatTextView);
        if (appCompatTextView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i2 < 28 || (appCompatTextView.getInputType() & 15) != 3) {
            boolean z = appCompatTextView.getLayoutDirection() == 1;
            switch (appCompatTextView.getTextDirection()) {
                case 2:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case 3:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case 4:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case 5:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case 6:
                    break;
                case 7:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    if (z) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    }
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(hba.b(fba.a(appCompatTextView.getTextLocale()))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        return new i48(textPaint, textDirectionHeuristic, iA, iD);
    }

    public static final KSerializer u(Object obj, KSerializer... kSerializerArr) throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        try {
            if (kSerializerArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = kSerializerArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i2 = 0; i2 < length; i2++) {
                    clsArr2[i2] = KSerializer.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(kSerializerArr, kSerializerArr.length));
            if (objInvoke instanceof KSerializer) {
                return (KSerializer) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause == null) {
                throw e2;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e2.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    public static final float v(float f2, float f3, float f4) {
        return y02.a(f3, f2, f4, f2);
    }

    public static void w(i95 i95Var, HallBookBean hallBookBean, boolean z, boolean z2, boolean z3, Pair pair) {
        int i2;
        String strO;
        List<TagBean> tag_list;
        TagBean tagBean;
        String tagName;
        String tagName2;
        List<TagBean> tag_list2;
        TagBean tagBean2;
        String tagName3;
        FrameLayout frameLayout = i95Var.r;
        TextView textView = i95Var.y;
        View view = i95Var.v;
        Group group = i95Var.s;
        BookMarkView bookMarkView = i95Var.q;
        TextView textView2 = i95Var.A;
        TextView textView3 = i95Var.w;
        RoundImageView roundImageView = i95Var.u;
        View view2 = i95Var.d;
        TextView textView4 = i95Var.z;
        hallBookBean.getClass();
        if (hallBookBean.getItem_type() != 5) {
            GridSeriesCombineCoverView gridSeriesCombineCoverView = (GridSeriesCombineCoverView) view2.findViewById(com.newleaf.app.android.victor.R.id.grid_series_cover_view);
            if (gridSeriesCombineCoverView != null) {
                gridSeriesCombineCoverView.c();
                gridSeriesCombineCoverView.b = EmptyList.INSTANCE;
                gridSeriesCombineCoverView.g();
                gridSeriesCombineCoverView.setVisibility(8);
            }
            roundImageView.getClass();
            roundImageView.setVisibility(0);
            bookMarkView.getClass();
            bookMarkView.setVisibility(0);
            group.getClass();
            group.setVisibility(0);
            view.getClass();
            view.setVisibility(0);
            textView.getClass();
            textView.setVisibility(0);
            textView4.getClass();
            textView4.setVisibility(0);
            frameLayout.getClass();
            frameLayout.setVisibility(0);
            f6c.A(i95Var.u, hallBookBean.getBook_pic(), Integer.valueOf(com.newleaf.app.android.victor.R.drawable.icon_poster_default), null, null, pair, hallBookBean.needLoadImageForARGB8888(), (Integer) pair.getFirst(), 5304);
            bookMarkView.h(hallBookBean.getBook_mark());
            String book_title = hallBookBean.getBook_title();
            if (book_title == null) {
                book_title = "";
            }
            textView3.setText(book_title);
            if (hallBookBean.getDisplay_continue() == 1) {
                group.setVisibility(8);
                view.setVisibility(8);
                textView.setVisibility(8);
                textView4.setVisibility(8);
                i2 = 0;
                frameLayout.setVisibility(0);
            } else {
                group.setVisibility(0);
                view.setVisibility(0);
                frameLayout.setVisibility(8);
                if (z2) {
                    if (hallBookBean.is_preview() == 1) {
                        w34.L(textView, com.newleaf.app.android.victor.R.drawable.icon_hall_chapter, 5);
                        strO = ji1.o(com.newleaf.app.android.victor.R.string.trailer);
                    } else {
                        w34.L(textView, com.newleaf.app.android.victor.R.drawable.icon_hall_chapter, ji1.x() ? 3 : 1);
                        Locale locale = Locale.ENGLISH;
                        String strO2 = ji1.o(com.newleaf.app.android.victor.R.string.ep_d);
                        strO2.getClass();
                        strO = String.format(locale, strO2, Arrays.copyOf(new Object[]{Integer.valueOf(hallBookBean.getChapter_count())}, 1));
                    }
                    textView.setText(strO);
                    i2 = 0;
                    textView.setVisibility(0);
                } else {
                    i2 = 0;
                    textView.setVisibility(8);
                }
                if (z) {
                    textView4.getClass();
                    lb0.a0(textView4, hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
                } else {
                    textView4.getClass();
                    textView4.setVisibility(8);
                }
            }
            if (!z3 || (tag_list = hallBookBean.getTag_list()) == null || (tagBean = (TagBean) CollectionsKt.firstOrNull(tag_list)) == null || (tagName = tagBean.getTagName()) == null || tagName.length() <= 0) {
                textView2.getClass();
                textView2.setVisibility(4);
            } else {
                TagBean tagBean3 = (TagBean) CollectionsKt.firstOrNull(hallBookBean.getTag_list());
                if (tagBean3 == null || (tagName2 = tagBean3.getTagName()) == null) {
                    tagName2 = "";
                }
                textView2.setText(tagName2);
                textView2.setVisibility(i2);
            }
            hallBookBean.getBook_title();
            return;
        }
        roundImageView.getClass();
        roundImageView.setVisibility(4);
        bookMarkView.getClass();
        bookMarkView.setVisibility(8);
        group.getClass();
        group.setVisibility(8);
        view.getClass();
        view.setVisibility(8);
        textView.getClass();
        textView.setVisibility(8);
        textView4.getClass();
        textView4.setVisibility(8);
        frameLayout.getClass();
        frameLayout.setVisibility(8);
        HallBookSeries series = hallBookBean.getSeries();
        List<String> gradient_list = series != null ? series.getGradient_list() : null;
        if (gradient_list == null) {
            gradient_list = EmptyList.INSTANCE;
        }
        int length = com.newleaf.app.android.victor.hall.discover.viewmodel.b.d.length;
        int[] iArr = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            int[] iArr2 = com.newleaf.app.android.victor.hall.discover.viewmodel.b.d;
            iArr[i3] = z(com.newleaf.app.android.victor.hall.discover.viewmodel.b.d[i3], (String) CollectionsKt.R(i3, gradient_list));
        }
        GridSeriesCombineCoverView gridSeriesCombineCoverView2 = (GridSeriesCombineCoverView) view2.findViewById(com.newleaf.app.android.victor.R.id.grid_series_cover_view);
        if (gridSeriesCombineCoverView2 == null) {
            ViewStub viewStub = (ViewStub) i95Var.B.a;
            if (viewStub != null) {
                viewStub.inflate();
            }
            gridSeriesCombineCoverView2 = (GridSeriesCombineCoverView) view2.findViewById(com.newleaf.app.android.victor.R.id.grid_series_cover_view);
        }
        if (gridSeriesCombineCoverView2 != null) {
            gridSeriesCombineCoverView2.setVisibility(0);
            int[] iArr3 = com.newleaf.app.android.victor.hall.discover.viewmodel.b.d;
            String str = G(hallBookBean).a;
            String str2 = G(hallBookBean).b;
            String str3 = G(hallBookBean).c;
            HallBookSeries series2 = hallBookBean.getSeries();
            String title = series2 != null ? series2.getTitle() : null;
            String str4 = title == null ? "" : title;
            int i4 = iArr[0];
            int i5 = iArr[1];
            int i6 = iArr[2];
            HallBookSeries series3 = hallBookBean.getSeries();
            String bk_color = series3 != null ? series3.getBk_color() : null;
            Integer numA = oz.A(1, iArr);
            int iZ = z(numA != null ? numA.intValue() : com.newleaf.app.android.victor.hall.discover.viewmodel.b.d[1], bk_color);
            HallBookSeries series4 = hallBookBean.getSeries();
            List<String> gradient_list2 = series4 != null ? series4.getGradient_list() : null;
            if (gradient_list2 == null) {
                gradient_list2 = EmptyList.INSTANCE;
            }
            gridSeriesCombineCoverView2.f(str, str2, str3, str4, i4, i5, i6, iZ, z(oz.G(com.newleaf.app.android.victor.hall.discover.viewmodel.b.d), (String) CollectionsKt.W(gradient_list2)));
        }
        HallBookSeries series5 = hallBookBean.getSeries();
        String name = series5 != null ? series5.getName() : null;
        if (name == null) {
            name = "";
        }
        textView3.setText(name);
        if (!z3 || (tag_list2 = hallBookBean.getTag_list()) == null || (tagBean2 = (TagBean) CollectionsKt.firstOrNull(tag_list2)) == null || (tagName3 = tagBean2.getTagName()) == null || tagName3.length() <= 0) {
            textView2.getClass();
            textView2.setVisibility(4);
            return;
        }
        TagBean tagBean4 = (TagBean) CollectionsKt.firstOrNull(hallBookBean.getTag_list());
        String tagName4 = tagBean4 != null ? tagBean4.getTagName() : null;
        if (tagName4 == null) {
            tagName4 = "";
        }
        textView2.setText(tagName4);
        textView2.setVisibility(0);
    }

    public static hv3 x(XmlResourceParser xmlResourceParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser.require(2, null, "font-family");
        if (!xmlResourceParser.getName().equals("font-family")) {
            N(xmlResourceParser);
            return null;
        }
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), ye8.b);
        String string = typedArrayObtainAttributes.getString(0);
        String string2 = typedArrayObtainAttributes.getString(4);
        String string3 = typedArrayObtainAttributes.getString(5);
        int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
        int integer = typedArrayObtainAttributes.getInteger(2, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(3, 500);
        String string4 = typedArrayObtainAttributes.getString(6);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlResourceParser.next() != 3) {
                N(xmlResourceParser);
            }
            return new kv3(new oc2(string, string2, string3, D(resources, resourceId)), integer, integer2, string4);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlResourceParser.next() != 3) {
            if (xmlResourceParser.getEventType() == 2) {
                if (xmlResourceParser.getName().equals("font")) {
                    TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), ye8.c);
                    int i2 = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(8) ? 8 : 1, 400);
                    boolean z = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(6) ? 6 : 2, 0);
                    int i3 = typedArrayObtainAttributes2.hasValue(9) ? 9 : 3;
                    String string5 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(7) ? 7 : 4);
                    int i4 = typedArrayObtainAttributes2.getInt(i3, 0);
                    int i5 = typedArrayObtainAttributes2.hasValue(5) ? 5 : 0;
                    int resourceId2 = typedArrayObtainAttributes2.getResourceId(i5, 0);
                    String string6 = typedArrayObtainAttributes2.getString(i5);
                    typedArrayObtainAttributes2.recycle();
                    while (xmlResourceParser.next() != 3) {
                        N(xmlResourceParser);
                    }
                    arrayList.add(new jv3(string6, i2, string5, i4, resourceId2, z));
                } else {
                    N(xmlResourceParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new iv3((jv3[]) arrayList.toArray(new jv3[0]));
    }

    public static ArrayList y(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            try {
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    jSONObject.getClass();
                    arrayList.add(s(jSONObject));
                }
            } catch (IllegalArgumentException | JSONException unused) {
            }
        }
        return arrayList;
    }

    public static int z(int i2, String str) {
        String string;
        Object objH;
        if (str == null || (string = StringsKt.x0(str).toString()) == null) {
            return i2;
        }
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null) {
            return i2;
        }
        if (!d.y(string, SubSlotAdStatusManager.SPLIT_S, false)) {
            string = SubSlotAdStatusManager.SPLIT_S.concat(string);
        }
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(Integer.valueOf(Color.parseColor(string)));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (Result.m812isFailureimpl(objH)) {
            objH = numValueOf;
        }
        return ((Number) objH).intValue();
    }

    @Override // defpackage.jdb
    public void a() {
    }

    @Override // defpackage.jdb
    public void b() {
    }
}
