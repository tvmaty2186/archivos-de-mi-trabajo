package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.n5;
import com.facebook.hermes.intl.JSRangeErrorException;
import com.facebook.hermes.intl.OptionHelpers$OptionType;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.SoftAssertions;
import com.facebook.react.uimanager.events.TouchEventType;
import com.google.common.primitives.a;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.login.email.v2.BindEmailActivityV3;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.profile.points.VipPointsHistoryActivity;
import com.newleaf.app.android.victor.profile.store.ResumeSubscriptionModule;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;
import com.newleaf.app.android.victor.view.SLoadingIndicatorView2;
import io.bidmachine.AdsFormat;
import io.bidmachine.media3.common.ParserException;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.flow.internal.i;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class te6 implements Decoder, jl1 {
    public static final byte[] a = {0, 0, 0, 1};
    public static final String[] b = {"", INetworkDiagnosis.DNS_TYPE_IPv4, "B", "C"};
    public static final Object c = new Object();
    public static final Object d = new Object();

    public static Enum A0(Class cls, Object obj) {
        try {
            if (obj instanceof lh5) {
                return Enum.valueOf(cls, "UNDEFINED");
            }
            if (obj instanceof kh5) {
                return null;
            }
            String str = (String) obj;
            if (str.equals("2-digit")) {
                return Enum.valueOf(cls, "DIGIT2");
            }
            for (Enum r3 : (Enum[]) cls.getEnumConstants()) {
                if (r3.name().compareToIgnoreCase(str) == 0) {
                    return r3;
                }
            }
            return null;
        } catch (IllegalArgumentException unused) {
        }
    }

    public static final String B0(BookDetailSeriesItem bookDetailSeriesItem) {
        bookDetailSeriesItem.getClass();
        String book_id = bookDetailSeriesItem.getBook_id();
        if (book_id != null) {
            return book_id;
        }
        HallBookBean book_info = bookDetailSeriesItem.getBook_info();
        if (book_info != null) {
            return book_info.getBook_id();
        }
        return null;
    }

    public static final String C0(BookDetailSeriesItem bookDetailSeriesItem) {
        bookDetailSeriesItem.getClass();
        HallBookBean book_info = bookDetailSeriesItem.getBook_info();
        if (book_info != null) {
            return book_info.getReport();
        }
        return null;
    }

    public static final StartPlay D0(BookDetailSeriesItem bookDetailSeriesItem) {
        bookDetailSeriesItem.getClass();
        HallBookBean book_info = bookDetailSeriesItem.getBook_info();
        if (book_info != null) {
            return book_info.getStart_play();
        }
        return null;
    }

    public static final String E0(BookDetailSeriesItem bookDetailSeriesItem) {
        bookDetailSeriesItem.getClass();
        String name = bookDetailSeriesItem.getName();
        Lazy lazy = qy9.a;
        return name == null ? "" : name;
    }

    public static Object F(String str, Object obj, Object obj2, Double d2, Object obj3) throws JSRangeErrorException {
        if (obj instanceof lh5) {
            return obj3;
        }
        if (!(obj instanceof Double)) {
            throw new JSRangeErrorException(str.concat(" value is invalid."));
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        if (Double.isNaN(dDoubleValue) || dDoubleValue > d2.doubleValue() || dDoubleValue < ((Double) obj2).doubleValue()) {
            throw new JSRangeErrorException(str.concat(" value is invalid."));
        }
        return obj;
    }

    public static final int F0(BookDetailSeriesItem bookDetailSeriesItem) {
        bookDetailSeriesItem.getClass();
        HallBookBean book_info = bookDetailSeriesItem.getBook_info();
        if (book_info == null) {
            return 1;
        }
        Integer numValueOf = Integer.valueOf(book_info.getBook_type());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 1;
    }

    public static Object G(Map map, String str, OptionHelpers$OptionType optionHelpers$OptionType, Object obj, Object obj2) throws JSRangeErrorException {
        Object objA = f94.a(map, str);
        if (objA instanceof lh5) {
            return obj2;
        }
        if (objA instanceof kh5) {
            objA = "";
        }
        if (optionHelpers$OptionType == OptionHelpers$OptionType.BOOLEAN && !(objA instanceof Boolean)) {
            throw new JSRangeErrorException("Boolean option expected but not found");
        }
        if (optionHelpers$OptionType == OptionHelpers$OptionType.STRING && !(objA instanceof String)) {
            throw new JSRangeErrorException("String option expected but not found");
        }
        if ((obj instanceof lh5) || Arrays.asList((Object[]) obj).contains(objA)) {
            return objA;
        }
        throw new JSRangeErrorException("String option expected but not found");
    }

    public static int G0(Iterator it) {
        long j = 0;
        while (it.hasNext()) {
            it.next();
            j++;
        }
        return a.e(j);
    }

    public static String H(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String strI;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            length = objArr.length;
            if (i3 >= length) {
                break;
            }
            Object obj = objArr[i3];
            if (obj == null) {
                strI = "null";
            } else {
                try {
                    strI = obj.toString();
                } catch (Exception e) {
                    String strI2 = js1.i(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strI2), (Throwable) e);
                    strI = jl5.i("<", strI2, " threw ", e.getClass().getName(), ">");
                }
            }
            objArr[i3] = strI;
            i3++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i4 = 0;
        while (true) {
            length2 = objArr.length;
            if (i2 >= length2 || (iIndexOf = str.indexOf("%s", i4)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i4, iIndexOf);
            sb.append(objArr[i2]);
            i2++;
            i4 = iIndexOf + 2;
        }
        sb.append((CharSequence) str, i4, str.length());
        if (i2 < length2) {
            sb.append(" [");
            sb.append(objArr[i2]);
            for (int i5 = i2 + 1; i5 < objArr.length; i5++) {
                sb.append(", ");
                sb.append(objArr[i5]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static final void H0(v18 v18Var, long j, Function1 function1, boolean z) {
        hm9 hm9Var = v18Var.b;
        MotionEvent motionEvent = hm9Var != null ? (MotionEvent) ((ee6) hm9Var.d).c : null;
        if (motionEvent == null) {
            zg0.p("The PointerEvent receiver cannot have a null MotionEvent.");
            return;
        }
        int action = motionEvent.getAction();
        if (z) {
            motionEvent.setAction(3);
        }
        motionEvent.offsetLocation(-vc7.b(j), -vc7.c(j));
        function1.invoke(motionEvent);
        motionEvent.offsetLocation(vc7.b(j), vc7.c(j));
        motionEvent.setAction(action);
    }

    public static final byte[] I(FileInputStream fileInputStream) {
        int i2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (byteArrayOutputStream.size() <= 1048576 && (i2 = fileInputStream.read(bArr, 0, Math.min(8192, 1048577 - byteArrayOutputStream.size()))) >= 0) {
            byteArrayOutputStream.write(bArr, 0, i2);
        }
        int size = byteArrayOutputStream.size();
        if (1 > size || size > 1048576) {
            return null;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static Bundle I0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        f0(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public static final void J(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException("index (" + i2 + ") is out of bound of [0, " + i3 + ')');
        }
    }

    public static void J0(String str) {
        synchronized (c) {
            N(str, null);
        }
    }

    public static final ir3 K(ir3 ir3Var, CoroutineContext coroutineContext) {
        return ((ir3Var instanceof gb9) || (ir3Var instanceof d67)) ? ir3Var : new i(ir3Var, coroutineContext);
    }

    public static void K0(String str, Throwable th) {
        synchronized (c) {
            N(str, th);
        }
    }

    public static boolean L(Collection collection, Iterator it) {
        collection.getClass();
        it.getClass();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static final Object L0(CoroutineContext coroutineContext, Object obj, Object obj2, Function2 function2, Continuation continuation) {
        Object objInvoke;
        Object objC = tba.c(coroutineContext, obj2);
        try {
            qt9 qt9Var = new qt9(continuation, coroutineContext);
            if (function2 == null) {
                objInvoke = IntrinsicsKt__IntrinsicsJvmKt.wrapWithContinuationImpl(function2, obj, qt9Var);
            } else {
                xla.e(2, function2);
                objInvoke = function2.invoke(obj, qt9Var);
            }
            tba.a(coroutineContext, objC);
            if (objInvoke == m55.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objInvoke;
        } catch (Throwable th) {
            tba.a(coroutineContext, objC);
            throw th;
        }
    }

    public static final void M(List list, StoreVipOption storeVipOption, List list2) {
        list.getClass();
        if (list2 == null) {
            list2 = EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (((SubscriptionCouponInfo) obj).getType() == 2) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        if (arrayList != null) {
            list.add(new ResumeSubscriptionModule(arrayList));
        }
        list.add(storeVipOption);
    }

    public static String N(String str, Throwable th) {
        String strReplace;
        if (th != null) {
            synchronized (c) {
                Throwable cause = th;
                while (true) {
                    if (cause == null) {
                        strReplace = Log.getStackTraceString(th).trim().replace("\t", "    ");
                        break;
                    }
                    try {
                        if (cause instanceof UnknownHostException) {
                            strReplace = "UnknownHostException (no network)";
                            break;
                        }
                        cause = cause.getCause();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } else {
            strReplace = null;
        }
        if (TextUtils.isEmpty(strReplace)) {
            return str;
        }
        StringBuilder sbS = ij6.s(str, "\n  ");
        sbS.append(strReplace.replace("\n", "\n  "));
        sbS.append('\n');
        return sbS.toString();
    }

    public static final void O(View view, SLoadingIndicatorView2 sLoadingIndicatorView2, String str, String str2) {
        view.getClass();
        sLoadingIndicatorView2.getClass();
        if (str == null || str.length() == 0 || !Intrinsics.b(str2, str)) {
            sLoadingIndicatorView2.setPlayStatus(false);
            goa.i(view);
            sLoadingIndicatorView2.setVisibility(8);
        } else {
            goa.s(view);
            goa.s(sLoadingIndicatorView2);
            sLoadingIndicatorView2.setPlayStatus(true);
        }
    }

    public static final void P(TextView textView, BookDetailSeriesItem bookDetailSeriesItem) {
        textView.getClass();
        bookDetailSeriesItem.getClass();
        String str = null;
        if (!l0(bookDetailSeriesItem)) {
            int read_episode = bookDetailSeriesItem.getRead_episode();
            int chapter_count = bookDetailSeriesItem.getChapter_count();
            if (read_episode <= 0 && chapter_count <= 0) {
                textView.setText("");
                textView.setVisibility(8);
                return;
            }
            textView.setVisibility(0);
            textView.setTextColor(pq1.getColor(textView.getContext(), R.color.texticon_tertiary));
            if (read_episode <= 0) {
                Locale locale = Locale.ENGLISH;
                String strO = ji1.o(R.string.ep_d);
                strO.getClass();
                str = String.format(locale, strO, Arrays.copyOf(new Object[]{Integer.valueOf(chapter_count)}, 1));
            } else if (chapter_count <= 0) {
                Locale locale2 = Locale.ENGLISH;
                String strO2 = ji1.o(R.string.ep_d);
                strO2.getClass();
                str = String.format(locale2, strO2, Arrays.copyOf(new Object[]{Integer.valueOf(read_episode)}, 1));
            }
            if (str != null) {
                textView.setText(str);
                return;
            } else {
                w34.k(textView, new mu2(read_episode, chapter_count, 2));
                return;
            }
        }
        textView.setVisibility(0);
        if (xxa.a.T()) {
            HallBookBean book_info = bookDetailSeriesItem.getBook_info();
            String online_at_text = book_info != null ? book_info.getOnline_at_text() : null;
            if (online_at_text == null || online_at_text.length() == 0) {
                textView.setText(textView.getContext().getString(R.string.coming_soon));
            } else {
                v23 v23Var = new v23();
                String string = textView.getContext().getString(R.string.book_detail_coming_soon);
                string.getClass();
                v23Var.a(string, null);
                v23Var.a(" ".concat(online_at_text), null);
                Unit unit = Unit.a;
                textView.setText(v23Var.a);
            }
        } else {
            HallBookBean book_info2 = bookDetailSeriesItem.getBook_info();
            long online_at = book_info2 != null ? book_info2.getOnline_at() : 0L;
            if (online_at > 0) {
                Context context = textView.getContext();
                context.getClass();
                String strR = bh7.r(context, "yMMMd", online_at * 1000);
                if (ji1.x()) {
                    strR = yz0.h("\u202a", strR, "\u202c");
                }
                v23 v23Var2 = new v23();
                String string2 = textView.getContext().getString(R.string.book_detail_coming_soon);
                string2.getClass();
                v23Var2.a(string2, null);
                v23Var2.a(" ".concat(strR), null);
                Unit unit2 = Unit.a;
                textView.setText(v23Var2.a);
            } else {
                textView.setText(textView.getContext().getString(R.string.coming_soon));
            }
        }
        textView.setTextColor(pq1.getColor(textView.getContext(), R.color.texticon_yellow_normal));
    }

    public static String Q(int i2, boolean z, int i3, int i4, int[] iArr, int i5) {
        Object[] objArr = {b[i2], Integer.valueOf(i3), Integer.valueOf(i4), Character.valueOf(z ? 'H' : 'L'), Integer.valueOf(i5)};
        int i6 = iya.a;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i7 = 0; i7 < length; i7++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i7])));
        }
        return sb.toString();
    }

    public static void R(String str, boolean z) throws ParserException {
        if (!z) {
            throw ParserException.createForMalformedContainer(str, null);
        }
    }

    public static void S(Iterator it) {
        it.getClass();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    public static final int T(float f) {
        return ((int) (f >= 0.0f ? Math.ceil(f) : Math.floor(f))) * (-1);
    }

    public static boolean U(Iterator it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static c64 V(JSONObject jSONObject) {
        d64 d64Var;
        try {
            AdsFormat adsFormatByRemoteName = AdsFormat.byRemoteName(jSONObject.getString("format"));
            if (adsFormatByRemoteName != null) {
                String string = jSONObject.getString("ad_unit_id");
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArray = jSONObject.getJSONArray("units");
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    try {
                        HashMap mapM = rya.m(jSONArray.getJSONObject(i2));
                        if (!mapM.isEmpty()) {
                            String str = (String) mapM.get("score");
                            if (!TextUtils.isEmpty(str)) {
                                String str2 = (String) mapM.get("price");
                                if (!TextUtils.isEmpty(str2)) {
                                    d64Var = new d64(string, Float.parseFloat(str), Float.parseFloat(str2), mapM);
                                }
                                arrayList.add(d64Var);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    d64Var = null;
                    arrayList.add(d64Var);
                }
                if (!arrayList.isEmpty()) {
                    return new c64(adsFormatByRemoteName, arrayList, jSONObject.optInt("cache_size", 2));
                }
            }
        } catch (Throwable unused2) {
        }
        return null;
    }

    public static void W(String str) {
        synchronized (c) {
            N(str, null);
        }
    }

    public static String Y(ByteBuffer byteBuffer, int i2, int i3) throws InvalidProtocolBufferException {
        if ((i2 | i3 | ((byteBuffer.limit() - i2) - i3)) < 0) {
            gha.o("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i2), Integer.valueOf(i3)});
            return null;
        }
        int i4 = i2 + i3;
        char[] cArr = new char[i3];
        int i5 = 0;
        while (i2 < i4) {
            byte b2 = byteBuffer.get(i2);
            if (b2 < 0) {
                break;
            }
            i2++;
            cArr[i5] = (char) b2;
            i5++;
        }
        int i6 = i5;
        while (i2 < i4) {
            int i7 = i2 + 1;
            byte b3 = byteBuffer.get(i2);
            if (b3 >= 0) {
                int i8 = i6 + 1;
                cArr[i6] = (char) b3;
                int i9 = i7;
                while (i9 < i4) {
                    byte b4 = byteBuffer.get(i9);
                    if (b4 < 0) {
                        break;
                    }
                    i9++;
                    cArr[i8] = (char) b4;
                    i8++;
                }
                i6 = i8;
                i2 = i9;
            } else if (b3 < -32) {
                if (i7 >= i4) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                i2 += 2;
                l55.m(b3, byteBuffer.get(i7), cArr, i6);
                i6++;
            } else if (b3 < -16) {
                if (i7 >= i4 - 1) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                int i10 = i2 + 2;
                i2 += 3;
                l55.n(b3, byteBuffer.get(i7), byteBuffer.get(i10), cArr, i6);
                i6++;
            } else {
                if (i7 >= i4 - 2) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                byte b5 = byteBuffer.get(i7);
                int i11 = i2 + 3;
                byte b6 = byteBuffer.get(i2 + 2);
                i2 += 4;
                l55.l(b3, b5, b6, byteBuffer.get(i11), cArr, i6);
                i6 += 2;
            }
        }
        return new String(cArr, 0, i6);
    }

    public static void b0(String str, String str2) {
        synchronized (c) {
            Log.e(str, N(str2, null));
        }
    }

    public static void c0(String str, String str2, Throwable th) {
        synchronized (c) {
            Log.e(str, N(str2, th));
        }
    }

    public static boolean d0(Iterator it, Iterator it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !hya.y(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    public static void f0(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(te6.class.getClassLoader());
        }
    }

    public static qx5 g0() {
        LocaleList localeList = LocaleList.getDefault();
        localeList.getClass();
        ArrayList arrayList = new ArrayList();
        int size = localeList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Locale locale = localeList.get(i2);
            locale.getClass();
            arrayList.add(new zl(locale));
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            arrayList2.add(new ox5((zl) arrayList.get(i3)));
        }
        return new qx5(arrayList2);
    }

    public static wo4 h0() {
        return (wo4) wo4.r.getValue();
    }

    public static Object i0(Iterator it, String str) {
        return it.hasNext() ? it.next() : str;
    }

    public static final void j0(CoroutineContext coroutineContext, Throwable th) {
        if (th instanceof DispatchException) {
            th = ((DispatchException) th).getCause();
        }
        try {
            ps1 ps1Var = (ps1) coroutineContext.get(os1.a);
            if (ps1Var != null) {
                ps1Var.handleException(coroutineContext, th);
            } else {
                l55.L(coroutineContext, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                nd3.a(runtimeException, th);
                th = runtimeException;
            }
            l55.L(coroutineContext, th);
        }
    }

    public static void k0(String str, String str2) {
        synchronized (c) {
            Log.i(str, N(str2, null));
        }
    }

    public static final boolean l0(BookDetailSeriesItem bookDetailSeriesItem) {
        bookDetailSeriesItem.getClass();
        HallBookBean book_info = bookDetailSeriesItem.getBook_info();
        return book_info != null && book_info.is_preview() == 1;
    }

    public static final boolean m0(o09 o09Var) {
        o09Var.getClass();
        long j = o09Var.e;
        long j2 = o09Var.f3772h;
        long j3 = o09Var.g;
        long j4 = o09Var.f;
        float fB = gs1.b(j);
        long j5 = o09Var.e;
        return fB == gs1.c(j5) && gs1.b(j5) == gs1.b(j4) && gs1.b(j5) == gs1.c(j4) && gs1.b(j5) == gs1.b(j3) && gs1.b(j5) == gs1.c(j3) && gs1.b(j5) == gs1.b(j2) && gs1.b(j5) == gs1.c(j2);
    }

    public static void n0(Context context, String str) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) VipPointsHistoryActivity.class);
        intent.putExtra("_pre_page_name", str);
        context.startActivity(intent);
    }

    public static void o0(Context context, String str, String str2) {
        context.getClass();
        str.getClass();
        Intent intent = new Intent(context, (Class<?>) BindEmailActivityV3.class);
        intent.putExtra("fromPage", "from_bind_email");
        intent.putExtra("scene", str);
        intent.putExtra("userScene", str2);
        context.startActivity(intent);
    }

    public static zfa p0(int i2, int i3, TouchEventType touchEventType, MotionEvent motionEvent, long j, float f, float f2, si5 si5Var) {
        si5Var.getClass();
        SparseIntArray sparseIntArray = (SparseIntArray) si5Var.b;
        zfa zfaVar = (zfa) zfa.m.e();
        if (zfaVar == null) {
            zfaVar = new zfa();
        }
        yzb.f(motionEvent);
        long eventTime = motionEvent.getEventTime();
        zfaVar.b = i2;
        zfaVar.c = i3;
        zfaVar.d = eventTime;
        zfaVar.a = true;
        short s = 0;
        SoftAssertions.assertCondition(j != Long.MIN_VALUE, "Gesture start time must be initialized");
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            sparseIntArray.put((int) j, 0);
        } else if (action == 1) {
            sparseIntArray.delete((int) j);
        } else if (action == 2) {
            int i4 = sparseIntArray.get((int) j, -1);
            if (i4 == -1) {
                my5.h("Tried to get non-existent cookie");
                return null;
            }
            s = (short) (i4 & 65535);
        } else if (action == 3) {
            sparseIntArray.delete((int) j);
        } else if (action == 5 || action == 6) {
            int i5 = (int) j;
            int i6 = sparseIntArray.get(i5, -1);
            if (i6 == -1) {
                my5.h("Tried to increment non-existent cookie");
                return null;
            }
            sparseIntArray.put(i5, i6 + 1);
        }
        zfaVar.f4730h = MotionEvent.obtain(motionEvent);
        zfaVar.f4731i = touchEventType;
        zfaVar.j = s;
        zfaVar.k = f;
        zfaVar.l = f2;
        return zfaVar;
    }

    public static int s0(int i2, int i3, int i4, ByteBuffer byteBuffer) {
        byte b2;
        int i5;
        byte b3;
        int i6;
        int i7 = i3;
        if (i2 != 0) {
            if (i7 >= i4) {
                return i2;
            }
            byte b4 = (byte) i2;
            if (b4 < -32) {
                if (b4 < -62) {
                    return -1;
                }
                int i8 = i7 + 1;
                if (byteBuffer.get(i7) > -65) {
                    return -1;
                }
                i7 = i8;
            } else if (b4 < -16) {
                byte b5 = (byte) (~(i2 >> 8));
                if (b5 == 0) {
                    i6 = i7 + 1;
                    b3 = byteBuffer.get(i7);
                    if (i6 >= i4) {
                        return n5.e(b4, b3);
                    }
                } else {
                    b3 = b5;
                    i6 = i7;
                }
                if (b3 > -65) {
                    return -1;
                }
                if (b4 == -32 && b3 < -96) {
                    return -1;
                }
                if (b4 == -19 && b3 >= -96) {
                    return -1;
                }
                i7 = i6 + 1;
                if (byteBuffer.get(i6) > -65) {
                    return -1;
                }
            } else {
                byte b6 = (byte) (~(i2 >> 8));
                if (b6 == 0) {
                    i5 = i7 + 1;
                    b6 = byteBuffer.get(i7);
                    if (i5 >= i4) {
                        return n5.e(b4, b6);
                    }
                    b2 = 0;
                } else {
                    b2 = (byte) (i2 >> 16);
                    i5 = i7;
                }
                if (b2 == 0) {
                    int i9 = i5 + 1;
                    byte b7 = byteBuffer.get(i5);
                    if (i9 >= i4) {
                        return n5.f(b4, b6, b7);
                    }
                    b2 = b7;
                    i5 = i9;
                }
                if (b6 > -65) {
                    return -1;
                }
                if ((((b6 + 112) + (b4 << 28)) >> 30) != 0 || b2 > -65) {
                    return -1;
                }
                i7 = i5 + 1;
                if (byteBuffer.get(i5) > -65) {
                    return -1;
                }
            }
        }
        te6 te6Var = n5.a;
        int i10 = i4 - 7;
        int i11 = i7;
        while (i11 < i10 && (byteBuffer.getLong(i11) & (-9187201950435737472L)) == 0) {
            i11 += 8;
        }
        int i12 = (i11 - i7) + i7;
        while (i12 < i4) {
            int i13 = i12 + 1;
            byte b8 = byteBuffer.get(i12);
            if (b8 >= 0) {
                i12 = i13;
            } else if (b8 < -32) {
                if (i13 >= i4) {
                    return b8;
                }
                if (b8 < -62 || byteBuffer.get(i13) > -65) {
                    return -1;
                }
                i12 += 2;
            } else if (b8 < -16) {
                if (i13 >= i4 - 1) {
                    return n5.b(b8, i13, i4 - i13, byteBuffer);
                }
                int i14 = i12 + 2;
                byte b9 = byteBuffer.get(i13);
                if (b9 > -65) {
                    return -1;
                }
                if (b8 == -32 && b9 < -96) {
                    return -1;
                }
                if ((b8 == -19 && b9 >= -96) || byteBuffer.get(i14) > -65) {
                    return -1;
                }
                i12 += 3;
            } else {
                if (i13 >= i4 - 2) {
                    return n5.b(b8, i13, i4 - i13, byteBuffer);
                }
                int i15 = i12 + 2;
                byte b10 = byteBuffer.get(i13);
                if (b10 > -65) {
                    return -1;
                }
                if ((((b10 + 112) + (b8 << 28)) >> 30) != 0) {
                    return -1;
                }
                int i16 = i12 + 3;
                if (byteBuffer.get(i15) > -65) {
                    return -1;
                }
                i12 += 4;
                if (byteBuffer.get(i16) > -65) {
                    return -1;
                }
            }
        }
        return 0;
    }

    public static dh5 u0(Iterator it) {
        return it instanceof dh5 ? (dh5) it : new dh5(it);
    }

    public static Object v0(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        it.remove();
        return next;
    }

    public static void w0(kk8 kk8Var, FrameLayout frameLayout, int i2, ReadableArray readableArray) {
        if (frameLayout == null) {
            j2b.h("Required value was null.");
            return;
        }
        if (i2 == 1) {
            if (readableArray != null) {
                z0(kk8Var, frameLayout, readableArray);
                return;
            } else {
                j2b.h("Required value was null.");
                return;
            }
        }
        if (i2 == 2) {
            if (readableArray != null) {
                kk8Var.scrollToEnd(frameLayout, new mk8(readableArray.getBoolean(0)));
                return;
            } else {
                j2b.h("Required value was null.");
                return;
            }
        }
        if (i2 == 3) {
            kk8Var.flashScrollIndicators(frameLayout);
            return;
        }
        throw new IllegalArgumentException("Unsupported command " + i2 + " received by " + kk8Var.getClass().getSimpleName() + ".");
    }

    public static void x0(kk8 kk8Var, FrameLayout frameLayout, String str, ReadableArray readableArray) {
        str.getClass();
        if (frameLayout == null) {
            j2b.h("Required value was null.");
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -402165208) {
            if (iHashCode != 28425985) {
                if (iHashCode == 2055114131 && str.equals("scrollToEnd")) {
                    if (readableArray != null) {
                        kk8Var.scrollToEnd(frameLayout, new mk8(readableArray.getBoolean(0)));
                        return;
                    } else {
                        j2b.h("Required value was null.");
                        return;
                    }
                }
            } else if (str.equals("flashScrollIndicators")) {
                kk8Var.flashScrollIndicators(frameLayout);
                return;
            }
        } else if (str.equals("scrollTo")) {
            if (readableArray != null) {
                z0(kk8Var, frameLayout, readableArray);
                return;
            } else {
                j2b.h("Required value was null.");
                return;
            }
        }
        zg0.p(jl5.i("Unsupported command ", str, " received by ", kk8Var.getClass().getSimpleName(), "."));
    }

    public static boolean y0(Collection collection, Iterator it) {
        collection.getClass();
        boolean z = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static void z0(kk8 kk8Var, Object obj, ReadableArray readableArray) {
        kk8Var.scrollTo(obj, new lk8(Math.round(jr0.U((float) readableArray.getDouble(0))), Math.round(jr0.U((float) readableArray.getDouble(1))), readableArray.getBoolean(2)));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean A() {
        return true;
    }

    @Override // defpackage.jl1
    public Object B(SerialDescriptor serialDescriptor, int i2, KSerializer kSerializer, Object obj) {
        serialDescriptor.getClass();
        kSerializer.getClass();
        if (kSerializer.getDescriptor().b() || A()) {
            return z(kSerializer);
        }
        return null;
    }

    @Override // defpackage.jl1
    public double C(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return l();
    }

    public Object D(SerialDescriptor serialDescriptor, int i2, KSerializer kSerializer, Object obj) {
        serialDescriptor.getClass();
        kSerializer.getClass();
        return z(kSerializer);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public abstract byte E();

    public abstract String X(int i2, int i3, byte[] bArr);

    public abstract String Z(ByteBuffer byteBuffer, int i2, int i3);

    public void a0() {
        throw new SerializationException(wq8.a(getClass()) + " can't retrieve untyped values");
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public jl1 b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this;
    }

    public void c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
    }

    @Override // defpackage.jl1
    public Decoder e(j68 j68Var, int i2) {
        j68Var.getClass();
        return u(j68Var.d(i2));
    }

    public abstract int e0(int i2, int i3, String str, byte[] bArr);

    @Override // defpackage.jl1
    public long f(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return i();
    }

    @Override // defpackage.jl1
    public byte g(j68 j68Var, int i2) {
        j68Var.getClass();
        return E();
    }

    @Override // defpackage.jl1
    public int h(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return s();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public abstract long i();

    @Override // defpackage.jl1
    public String j(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return o();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public abstract short k();

    @Override // kotlinx.serialization.encoding.Decoder
    public double l() {
        a0();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public char m() {
        a0();
        throw null;
    }

    @Override // defpackage.jl1
    public short n(j68 j68Var, int i2) {
        j68Var.getClass();
        return k();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public String o() {
        a0();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public int p(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        a0();
        throw null;
    }

    @Override // defpackage.jl1
    public char q(j68 j68Var, int i2) {
        j68Var.getClass();
        return m();
    }

    public int q0(int i2, int i3, int i4, ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            return byteBuffer.isDirect() ? t0(i2, i3, i4, byteBuffer) : s0(i2, i3, i4, byteBuffer);
        }
        int iArrayOffset = byteBuffer.arrayOffset();
        return r0(i2, i3 + iArrayOffset, iArrayOffset + i4, byteBuffer.array());
    }

    public abstract int r0(int i2, int i3, int i4, byte[] bArr);

    @Override // kotlinx.serialization.encoding.Decoder
    public abstract int s();

    public abstract int t0(int i2, int i3, int i4, ByteBuffer byteBuffer);

    @Override // kotlinx.serialization.encoding.Decoder
    public Decoder u(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public float v() {
        a0();
        throw null;
    }

    @Override // defpackage.jl1
    public float w(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return v();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean x() {
        a0();
        throw null;
    }

    @Override // defpackage.jl1
    public boolean y(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return x();
    }
}
