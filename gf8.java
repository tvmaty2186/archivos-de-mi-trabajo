package defpackage;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.runtime.d;
import com.facebook.g0;
import com.fingerprintjs.android.fingerprint.tools.threading.safe.ExecutionTimeoutException;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AgeRestrictedTreatment;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.collect.ImmutableMap;
import com.google.gson.JsonObject;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.manager.j;
import com.newleaf.app.android.victor.profile.wallet.WalletActivity;
import com.newleaf.app.android.victor.view.PriceAnimTextView;
import java.net.HttpURLConnection;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class gf8 {
    public static final sx a = new sx(1);
    public static final String[] b = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};
    public static final int[] c = {44100, 48000, 32000};
    public static final int[] d = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    public static final int[] e = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};
    public static final int[] f = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
    public static final int[] g = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f2859h = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final j f2860i = new j();
    public static SharedPreferences j;

    public static int A(String str) {
        if (str == null) {
            return -1;
        }
        String strP = rk6.p(str);
        strP.getClass();
        switch (strP) {
            case "audio/eac3-joc":
            case "audio/ac3":
            case "audio/eac3":
                return 0;
            case "video/mp2p":
                return 10;
            case "video/mp2t":
                return 11;
            case "video/webm":
            case "audio/x-matroska":
            case "application/webm":
            case "audio/webm":
            case "video/x-matroska":
                return 6;
            case "audio/amr-wb":
            case "audio/amr":
            case "audio/3gpp":
                return 3;
            case "image/avif":
                return 21;
            case "image/heic":
            case "image/heif":
                return 20;
            case "image/jpeg":
                return 14;
            case "image/webp":
                return 18;
            case "application/mp4":
            case "audio/mp4":
            case "video/mp4":
                return 8;
            case "video/x-msvideo":
                return 16;
            case "text/vtt":
                return 13;
            case "image/bmp":
                return 19;
            case "image/png":
                return 17;
            case "video/x-flv":
                return 5;
            case "audio/ac4":
                return 1;
            case "audio/ogg":
                return 9;
            case "audio/wav":
                return 12;
            case "audio/flac":
                return 4;
            case "audio/midi":
                return 15;
            case "audio/mpeg":
                return 7;
            default:
                return -1;
        }
    }

    public static int B(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
            return 15;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
            return 14;
        }
        if (lastPathSegment.endsWith(".avi")) {
            return 16;
        }
        if (lastPathSegment.endsWith(".png")) {
            return 17;
        }
        if (lastPathSegment.endsWith(".webp")) {
            return 18;
        }
        if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
            return 19;
        }
        if (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) {
            return 20;
        }
        return lastPathSegment.endsWith(".avif") ? 21 : -1;
    }

    public static final void C(d dVar, Function2 function2) {
        function2.getClass();
        xla.e(2, function2);
        function2.invoke(dVar, 1);
    }

    public static boolean D() {
        RequestConfiguration requestConfiguration = MobileAds.getRequestConfiguration();
        return requestConfiguration.getTagForChildDirectedTreatment() == 1 || requestConfiguration.getTagForUnderAgeOfConsent() == 1 || (jna.b0() && requestConfiguration.getAgeRestrictedTreatment() == AgeRestrictedTreatment.CHILD);
    }

    public static void E(Context context, String str) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) WalletActivity.class);
        intent.putExtra("_pre_page_name", str);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    public static final int F(SharedPreferences sharedPreferences, String str, int i2) {
        sharedPreferences.getClass();
        try {
            if (sharedPreferences.contains(str)) {
                return sharedPreferences.getInt(str, i2);
            }
            Unit unit = Unit.a;
            return i2;
        } catch (Throwable unused) {
        }
    }

    public static final long G(SharedPreferences sharedPreferences, String str, long j2) {
        sharedPreferences.getClass();
        try {
            if (sharedPreferences.contains(str)) {
                return sharedPreferences.getLong(str, j2);
            }
            Unit unit = Unit.a;
            return j2;
        } catch (Throwable unused) {
        }
    }

    public static final String H(SharedPreferences sharedPreferences, String str) {
        String string;
        sharedPreferences.getClass();
        str.getClass();
        try {
            if (sharedPreferences.contains(str) && (string = sharedPreferences.getString(str, null)) != null) {
                return string;
            }
            Unit unit = Unit.a;
        } catch (Throwable unused) {
        }
        return null;
    }

    public static final void I(SharedPreferences sharedPreferences, String str, Integer num) {
        sharedPreferences.getClass();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.getClass();
        editorEdit.putInt(str, num.intValue());
        editorEdit.apply();
    }

    public static final void J(SharedPreferences.Editor editor, String str, Long l) {
        editor.getClass();
        if (l == null) {
            editor.remove(str);
        } else {
            editor.putLong(str, l.longValue());
        }
    }

    public static final void K(SharedPreferences sharedPreferences, String str, Long l) {
        sharedPreferences.getClass();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.getClass();
        editorEdit.putLong(str, l.longValue());
        editorEdit.apply();
    }

    public static final void L(SharedPreferences sharedPreferences, String str, String str2) {
        sharedPreferences.getClass();
        str.getClass();
        if (str2 == null) {
            O(sharedPreferences, str);
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.getClass();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public static Task M(Task task, Task task2) {
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        cd cdVar = new cd(taskCompletionSource, 3, new AtomicBoolean(false), cancellationTokenSource);
        sx sxVar = a;
        task.continueWithTask(sxVar, cdVar);
        task2.continueWithTask(sxVar, cdVar);
        return taskCompletionSource.getTask();
    }

    public static final Object N(fj5 fj5Var, String str, c cVar, KSerializer kSerializer) {
        fj5Var.getClass();
        str.getClass();
        return new pk5(fj5Var, cVar, str, kSerializer.getDescriptor()).z(kSerializer);
    }

    public static final void O(SharedPreferences sharedPreferences, String str) {
        sharedPreferences.getClass();
        str.getClass();
        sharedPreferences.edit().remove(str).apply();
    }

    public static void P(zw1 zw1Var) {
        zw1Var.k = -3.4028235E38f;
        zw1Var.j = Integer.MIN_VALUE;
        CharSequence charSequence = zw1Var.a;
        if (charSequence instanceof Spanned) {
            if (!(charSequence instanceof Spannable)) {
                zw1Var.a = SpannableString.valueOf(charSequence);
            }
            CharSequence charSequence2 = zw1Var.a;
            charSequence2.getClass();
            Spannable spannable = (Spannable) charSequence2;
            for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                if ((obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan)) {
                    spannable.removeSpan(obj);
                }
            }
        }
    }

    public static float Q(int i2, float f2, int i3, int i4) {
        float f3;
        if (f2 == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i2 == 0) {
            f3 = i4;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    return -3.4028235E38f;
                }
                return f2;
            }
            f3 = i3;
        }
        return f2 * f3;
    }

    public static final Object R(long j2, Function0 function0) {
        Object objH;
        Object objH2;
        StackTraceElement[] stackTrace;
        function0.getClass();
        ArrayList arrayListV = null;
        AtomicReference atomicReference = new AtomicReference(null);
        Boolean bool = (Boolean) k39.a.get();
        if (bool == null ? false : bool.booleanValue()) {
            Log.e("FingerprintJS", "Unexpected error occurred. Feel free to create an issue on Github repository of the fingerprintjs-android library.", new IllegalStateException());
        }
        try {
            px8 px8Var = Result.Companion;
            Future futureSubmit = qj9.a.submit(new ll(8, atomicReference, function0));
            futureSubmit.getClass();
            objH = Result.m806constructorimpl(futureSubmit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            return y02.h(thM809exceptionOrNullimpl);
        }
        Future future = (Future) objH;
        try {
            objH2 = Result.m806constructorimpl(future.get(j2, TimeUnit.MILLISECONDS));
        } catch (Throwable th2) {
            px8 px8Var3 = Result.Companion;
            objH2 = y02.h(th2);
        }
        Throwable thM809exceptionOrNullimpl2 = Result.m809exceptionOrNullimpl(objH2);
        if (thM809exceptionOrNullimpl2 != null) {
            try {
                if (!(thM809exceptionOrNullimpl2 instanceof TimeoutException)) {
                    throw thM809exceptionOrNullimpl2;
                }
                TimeoutException timeoutException = (TimeoutException) thM809exceptionOrNullimpl2;
                Thread thread = (Thread) atomicReference.get();
                if (thread != null && (stackTrace = thread.getStackTrace()) != null) {
                    arrayListV = oz.v(stackTrace);
                }
                throw new ExecutionTimeoutException(timeoutException, arrayListV);
            } catch (Throwable th3) {
                px8 px8Var4 = Result.Companion;
                objH2 = y02.h(th3);
            }
        }
        if (Result.m809exceptionOrNullimpl(objH2) != null) {
            try {
                Result.m806constructorimpl(Boolean.valueOf(future.cancel(true)));
            } catch (Throwable th4) {
                px8 px8Var5 = Result.Companion;
                js1.u(th4);
            }
        }
        return objH2;
    }

    public static void S(Drawable drawable, ColorStateList colorStateList) {
        n03.h(drawable, colorStateList);
    }

    public static void T(Drawable drawable, PorterDuff.Mode mode) {
        n03.i(drawable, mode);
    }

    public static String U(long j2) {
        if (t(j2, 12884901888L)) {
            return "Rgb";
        }
        if (t(j2, 12884901889L)) {
            return "Xyz";
        }
        if (t(j2, 12884901890L)) {
            return "Lab";
        }
        return t(j2, 17179869187L) ? "Cmyk" : "Unknown";
    }

    public static final void V(at0 at0Var, ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        while (iRemaining > 0) {
            aa9 aa9VarN = at0Var.n(1);
            byte[] bArr = aa9VarN.a;
            int i2 = aa9VarN.c;
            int iMin = Math.min(iRemaining, bArr.length - i2);
            byteBuffer.get(bArr, i2, iMin);
            iRemaining -= iMin;
            if (iMin == 1) {
                aa9VarN.c += iMin;
                at0Var.c += (long) iMin;
            } else if (iMin < 0 || iMin > aa9VarN.a()) {
                zg0.l(aa9VarN.a(), js1.m(iMin, "Invalid number of bytes written: ", ". Should be in 0.."));
                return;
            } else if (iMin != 0) {
                aa9VarN.c += iMin;
                at0Var.c += (long) iMin;
            } else if (d12.H(aa9VarN)) {
                at0Var.h();
            }
        }
    }

    public static SharedPreferences a(Context context) {
        if (j == null) {
            j = context.getSharedPreferences("BidMachinePref", 0);
        }
        return j;
    }

    public static final bp8 b(long j2, long j3) {
        return new bp8(vc7.b(j2), vc7.c(j2), mm9.d(j3) + vc7.b(j2), mm9.b(j3) + vc7.c(j2));
    }

    public static Long c(SharedPreferences sharedPreferences, String str) {
        long jG = G(sharedPreferences, str, -1L);
        if (jG != -1) {
            return Long.valueOf(jG);
        }
        return null;
    }

    public static final int d(int i2, int i3, int i4) {
        return Math.min(Math.max(0, i4 - i2), i3);
    }

    public static final void e(Animator animator, View view, int i2) {
        animator.getClass();
        if (view != null && i2 != 0) {
            Object tag = view.getTag(i2);
            Animator animator2 = tag instanceof Animator ? (Animator) tag : null;
            if (animator2 != null && !animator2.equals(animator) && animator2.isRunning()) {
                animator2.removeAllListeners();
                animator2.cancel();
            }
            view.setTag(i2, animator);
        }
        Map map = y94.a;
        y94.c(animator);
        animator.addListener(new r8b(view, i2, 2));
        animator.start();
    }

    public static /* synthetic */ void f(Animator animator, PriceAnimTextView priceAnimTextView, int i2) {
        if ((i2 & 1) != 0) {
            priceAnimTextView = null;
        }
        e(animator, priceAnimTextView, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static e22 g(ku8 ku8Var, String str, hg8 hg8Var, int i2, ImmutableMap immutableMap) {
        Map map = Collections.EMPTY_MAP;
        Uri uriK = e94.K(str, hg8Var.c);
        long j2 = hg8Var.a;
        long j3 = hg8Var.b;
        String strA = ku8Var.a();
        if (strA == null) {
            strA = e94.K(((nh0) ku8Var.b.get(0)).a, hg8Var.c).toString();
        }
        String str2 = strA;
        bxb.o(uriK, "The uri must be set.");
        return new e22(uriK, 1, null, immutableMap, j2, j3, str2, i2);
    }

    public static void h(Boolean bool) {
        if (bool.booleanValue()) {
            return;
        }
        gx8.c();
    }

    public static void i(String str, boolean z) {
        if (z) {
            return;
        }
        zg0.p(str);
    }

    public static void j(boolean z, String str, Object... objArr) {
        if (z) {
            return;
        }
        zg0.p(v(str, objArr));
    }

    public static final void k(int i2, int i3, int i4, int i5, int i6) {
        j(i5 >= 0, "count (%d) ! >= 0", Integer.valueOf(i5));
        j(i2 >= 0, "offset (%d) ! >= 0", Integer.valueOf(i2));
        j(i4 >= 0, "otherOffset (%d) ! >= 0", Integer.valueOf(i4));
        j(i2 + i5 <= i6, "offset (%d) + count (%d) ! <= %d", Integer.valueOf(i2), Integer.valueOf(i5), Integer.valueOf(i6));
        j(i4 + i5 <= i3, "otherOffset (%d) + count (%d) ! <= %d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i3));
    }

    public static void l(Object obj, String str) {
        if (obj != null) {
            return;
        }
        j2b.o(str);
    }

    public static void m(Object obj, String str) {
        if (obj != null) {
            return;
        }
        j2b.o(str);
    }

    public static void n(boolean z) {
        if (z) {
            return;
        }
        g0.e();
    }

    public static AdError o(int i2, String str) {
        return new AdError(i2, str, "com.google.ads.mediation.pangle");
    }

    public static AdError p() {
        return new AdError(103, "MobileAds.getRequestConfiguration() indicates the user is a child. Pangle SDK V71 or higher does not support child users.", "com.google.ads.mediation.pangle");
    }

    public static AdError q(int i2, String str) {
        return new AdError(i2, str, "com.pangle.ads");
    }

    public static final long r() {
        return Thread.currentThread().getId();
    }

    public static final void s(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            return;
        }
        try {
            httpURLConnection.disconnect();
            Unit unit = Unit.a;
        } catch (Throwable unused) {
        }
    }

    public static final boolean t(long j2, long j3) {
        return j2 == j3;
    }

    public static void u(Context context, ImageView imageView, Uri uri, Drawable drawable) {
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
            return;
        }
        t57 t57Var = new t57(11);
        if (uri == null || TextUtils.isEmpty(uri.getPath())) {
            az5.d("ImagePath is invalid");
        } else if (imageView == null) {
            az5.d("Target ImageView is null");
        } else {
            qo0.b().execute(new ns4(context, uri, imageView, t57Var));
        }
    }

    public static String v(String str, Object... objArr) {
        int iIndexOf;
        StringBuilder sb = new StringBuilder((objArr.length * 16) + str.length());
        int i2 = 0;
        int i3 = 0;
        while (i2 < objArr.length && (iIndexOf = str.indexOf("%s", i3)) != -1) {
            sb.append(str.substring(i3, iIndexOf));
            sb.append(objArr[i2]);
            i3 = iIndexOf + 2;
            i2++;
        }
        sb.append(str.substring(i3));
        if (i2 < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i2]);
            for (int i4 = i2 + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static int w(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if ((i2 & (-2097152)) != -2097152 || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return -1;
        }
        int i8 = c[i6];
        if (i3 == 2) {
            i8 /= 2;
        } else if (i3 == 0) {
            i8 /= 4;
        }
        int i9 = (i2 >>> 9) & 1;
        if (i4 == 3) {
            return ((((i3 == 3 ? d[i5 - 1] : e[i5 - 1]) * 12) / i8) + i9) * 4;
        }
        if (i3 == 3) {
            i7 = i4 == 2 ? f[i5 - 1] : g[i5 - 1];
        } else {
            i7 = f2859h[i5 - 1];
        }
        if (i3 == 3) {
            return v10.b(i7, 144, i8, i9);
        }
        return v10.b(i4 == 1 ? 72 : 144, i7, i8, i9);
    }

    public static final int x(JsonObject jsonObject) {
        jsonObject.getClass();
        if (!jsonObject.has("scene") || jsonObject.get("scene").isJsonNull()) {
            return 0;
        }
        try {
            return jsonObject.get("scene").getAsInt();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static final ff8 y(xb3 xb3Var, View view, View view2) {
        if (st1.a.contains(gf8.class)) {
            return null;
        }
        try {
            return new ff8(xb3Var, view, view2);
        } catch (Throwable th) {
            st1.a(gf8.class, th);
            return null;
        }
    }

    public static final Object z(int i2, List list) {
        list.getClass();
        try {
            return CollectionsKt.R(i2, list);
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }
}
