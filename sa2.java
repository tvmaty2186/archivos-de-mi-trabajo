package defpackage;

import android.R;
import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.Html;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.ui.node.e;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.ViewLayer;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.facebook.internal.g1;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.soloader.SoLoader;
import com.google.android.gms.ads.RequestConfiguration;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteActivity;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.paylib.a;
import com.tapjoy.TJAdUnitConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.UUID;
import java.util.logging.Logger;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class sa2 {
    public static final int[] a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
    public static final int[] b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
    public static final int[] c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
    public static final int[] d = {R.attr.name, R.attr.pathData, R.attr.fillType};
    public static final int[] e = {R.attr.drawable};
    public static final int[] f = {R.attr.name, R.attr.animation};
    public static final u g = new u(28);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ol4 f4106h = new ol4(15);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final mf9 f4107i = new mf9(18);
    public static Method j;
    public static Method k;
    public static boolean l;

    public static a A() {
        return a.l;
    }

    public static final ua9 B(e eVar) {
        ua9 ua9Var;
        eVar.getClass();
        f fVarU = eVar.C.f;
        while (fVarU != null && !lu0.I(fVarU.s, 2)) {
            fVarU = fVarU.U();
        }
        if (fVarU != null && (ua9Var = (ua9) fVarU.s[2]) != null) {
            f fVarU2 = ua9Var.a;
            while (fVarU2 != null) {
                while (ua9Var != null) {
                    if (((va9) ua9Var.b).b.b) {
                        return ua9Var;
                    }
                    ua9Var = (ua9) ua9Var.c;
                }
                fVarU2 = fVarU2.U();
                ua9Var = fVarU2 != null ? (ua9) fVarU2.s[2] : null;
            }
        }
        return null;
    }

    public static final ua9 C(e eVar) {
        ua9 ua9Var;
        eVar.getClass();
        f fVarU = eVar.C.f;
        while (fVarU != null && !lu0.I(fVarU.s, 2)) {
            fVarU = fVarU.U();
        }
        if (fVarU != null && (ua9Var = (ua9) fVarU.s[2]) != null) {
            f fVarU2 = ua9Var.a;
            while (fVarU2 != null) {
                if (ua9Var != null) {
                    return ua9Var;
                }
                fVarU2 = fVarU2.U();
                ua9Var = fVarU2 != null ? (ua9) fVarU2.s[2] : null;
            }
        }
        return null;
    }

    public static final boolean D(AssertionError assertionError) {
        Logger logger = qd7.a;
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? StringsKt.M(message, "getsockname failed", false) : false) {
                return true;
            }
        }
        return false;
    }

    public static boolean E(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str);
    }

    public static boolean F(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(str);
    }

    public static void G(Context context, Function1 function1) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) EpisodeVoteActivity.class);
        Arguments arguments = new Arguments(false, null, null, 0, null, false, false, 0, 0, false, null, 0, 4095, null);
        function1.invoke(arguments);
        Unit unit = Unit.a;
        intent.putExtra("argument_extra", arguments);
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null) {
            appCompatActivity.startActivityForResult(intent, 1);
        } else {
            context.startActivity(intent);
        }
    }

    public static float H(float f2, float f3, float f4) {
        return (f4 * f3) + ((1.0f - f4) * f2);
    }

    public static int I(int i2, RoundingMode roundingMode) {
        if (i2 <= 0) {
            zg0.p(ij6.k(i2, "x (", ") must be > 0"));
            return 0;
        }
        switch (b05.a[roundingMode.ordinal()]) {
            case 1:
                d12.l((i2 > 0) & (((i2 + (-1)) & i2) == 0));
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i2 - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i2);
                return (31 - iNumberOfLeadingZeros) + ((~(~(((-1257966797) >>> iNumberOfLeadingZeros) - i2))) >>> 31);
            default:
                l2c.o();
                return 0;
        }
        return 31 - Integer.numberOfLeadingZeros(i2);
    }

    public static final synchronized void J() {
        SoLoader.i("react_newarchdefaults");
        try {
            SoLoader.i("appmodules");
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    public static final lo K(lo loVar) {
        loVar.getClass();
        return loVar.c();
    }

    public static final long L(int i2, int i3, long j2) {
        int iG = po1.g(j2) + i2;
        if (iG < 0) {
            iG = 0;
        }
        int iE = po1.e(j2);
        if (iE != Integer.MAX_VALUE && (iE = iE + i2) < 0) {
            iE = 0;
        }
        int iF = po1.f(j2) + i3;
        if (iF < 0) {
            iF = 0;
        }
        int iD = po1.d(j2);
        return a(iG, iE, iF, (iD == Integer.MAX_VALUE || (iD = iD + i3) >= 0) ? iD : 0);
    }

    public static final int N(gq9 gq9Var, ByteBuffer byteBuffer) {
        gq9Var.getClass();
        byteBuffer.getClass();
        if (gq9Var.getBuffer().c == 0) {
            gq9Var.request(PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (gq9Var.getBuffer().c == 0) {
                return -1;
            }
        }
        at0 buffer = gq9Var.getBuffer();
        buffer.getClass();
        if (buffer.exhausted()) {
            return -1;
        }
        if (buffer.exhausted()) {
            zg0.p("Buffer is empty");
            return 0;
        }
        aa9 aa9Var = buffer.a;
        aa9Var.getClass();
        byte[] bArr = aa9Var.a;
        int i2 = aa9Var.b;
        int iMin = Math.min(byteBuffer.remaining(), aa9Var.c - i2);
        byteBuffer.put(bArr, i2, iMin);
        if (iMin == 0) {
            return iMin;
        }
        if (iMin < 0) {
            j2b.h("Returned negative read bytes count");
            return 0;
        }
        if (iMin <= aa9Var.b()) {
            buffer.skip(iMin);
            return iMin;
        }
        j2b.h("Returned too many bytes");
        return 0;
    }

    public static void O(TextView textView, CharSequence charSequence) {
        CharSequence text = textView.getText();
        if (charSequence != text) {
            if (charSequence == null && text.length() == 0) {
                return;
            }
            if (!(charSequence instanceof Spanned)) {
                if ((charSequence == null) == (text == null)) {
                    if (charSequence == null) {
                        return;
                    }
                    int length = charSequence.length();
                    if (length == text.length()) {
                        for (int i2 = 0; i2 < length; i2++) {
                            if (charSequence.charAt(i2) == text.charAt(i2)) {
                            }
                        }
                        return;
                    }
                }
            } else if (charSequence.equals(text)) {
                return;
            }
            textView.setText(charSequence);
        }
    }

    public static final y00 P(OutputStream outputStream) {
        Logger logger = qd7.a;
        outputStream.getClass();
        return new y00(outputStream, new pda());
    }

    public static final im9 Q(Socket socket) throws IOException {
        Logger logger = qd7.a;
        socket.getClass();
        np9 np9Var = new np9(socket);
        OutputStream outputStream = socket.getOutputStream();
        outputStream.getClass();
        return np9Var.sink(new y00(outputStream, np9Var));
    }

    public static y00 R(File file) {
        Logger logger = qd7.a;
        file.getClass();
        return P(new FileOutputStream(file, false));
    }

    public static final z00 S(File file) {
        Logger logger = qd7.a;
        file.getClass();
        return new z00(new FileInputStream(file), pda.NONE);
    }

    public static final z00 T(InputStream inputStream) {
        Logger logger = qd7.a;
        inputStream.getClass();
        return new z00(inputStream, new pda());
    }

    public static final fq9 U(Socket socket) throws IOException {
        Logger logger = qd7.a;
        socket.getClass();
        np9 np9Var = new np9(socket);
        InputStream inputStream = socket.getInputStream();
        inputStream.getClass();
        return np9Var.source(new z00(inputStream, np9Var));
    }

    public static float V(Context context, float f2) {
        return TypedValue.applyDimension(1, f2, context.getResources().getDisplayMetrics());
    }

    public static void W(View view) {
        try {
            if (!ViewLayer.q) {
                ViewLayer.q = true;
                if (Build.VERSION.SDK_INT < 28) {
                    ViewLayer.o = View.class.getDeclaredMethod("updateDisplayListIfDirty", null);
                    ViewLayer.p = View.class.getDeclaredField("mRecreateDisplayList");
                } else {
                    ViewLayer.o = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                    ViewLayer.p = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                }
                Method method = ViewLayer.o;
                if (method != null) {
                    method.setAccessible(true);
                }
                Field field = ViewLayer.p;
                if (field != null) {
                    field.setAccessible(true);
                }
            }
            Field field2 = ViewLayer.p;
            if (field2 != null) {
                field2.setBoolean(view, true);
            }
            Method method2 = ViewLayer.o;
            if (method2 != null) {
                method2.invoke(view, null);
            }
        } catch (Throwable unused) {
            ViewLayer.r = true;
        }
    }

    public static final long a(int i2, int i3, int i4, int i5) {
        if (i3 < i2) {
            qh1.e("maxWidth(", i3, i2, ") must be >= than minWidth(");
            return 0L;
        }
        if (i5 < i4) {
            qh1.e("maxHeight(", i5, i4, ") must be >= than minHeight(");
            return 0L;
        }
        if (i2 >= 0 && i4 >= 0) {
            return d12.o(i2, i3, i4, i5);
        }
        gha.i(ij6.j(i2, i4, "minWidth(", ") and minHeight(", ") must be >= 0"));
        return 0L;
    }

    public static /* synthetic */ long b(int i2, int i3, int i4) {
        if ((i4 & 2) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        if ((i4 & 8) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return a(0, i2, 0, i3);
    }

    public static final hn8 c(im9 im9Var) {
        im9Var.getClass();
        return new hn8(im9Var);
    }

    public static final in8 d(fq9 fq9Var) {
        fq9Var.getClass();
        return new in8(fq9Var);
    }

    public static final String e(RefreshScene refreshScene) {
        refreshScene.getClass();
        return (refreshScene == RefreshScene.SWITCH_TAB || refreshScene == RefreshScene.SWITCH_USER) ? RefreshScene.OTHER.getStr() : refreshScene.getStr();
    }

    public static int f(int i2, int i3) {
        long j2 = ((long) i2) + ((long) i3);
        int i4 = (int) j2;
        d12.h(i2, i3, "checkedAdd", j2 == ((long) i4));
        return i4;
    }

    public static final long g(long j2, long j3) {
        return w34.a(jg8.d((int) (j3 >> 32), po1.g(j2), po1.e(j2)), jg8.d((int) (j3 & 4294967295L), po1.f(j2), po1.d(j2)));
    }

    public static final int h(int i2, long j2) {
        return jg8.d(i2, po1.f(j2), po1.d(j2));
    }

    public static final int i(int i2, long j2) {
        return jg8.d(i2, po1.g(j2), po1.e(j2));
    }

    public static final lo j(lo loVar) {
        loVar.getClass();
        lo loVarC = loVar.c();
        int iB = loVarC.b();
        for (int i2 = 0; i2 < iB; i2++) {
            loVarC.e(loVar.a(i2), i2);
        }
        return loVarC;
    }

    public static final Bundle k(UUID uuid, ShareContent shareContent, boolean z) {
        uuid.getClass();
        shareContent.getClass();
        if (shareContent instanceof ShareLinkContent) {
            return l((ShareLinkContent) shareContent, z);
        }
        if (!(shareContent instanceof SharePhotoContent)) {
            return null;
        }
        SharePhotoContent sharePhotoContent = (SharePhotoContent) shareContent;
        Collection collectionA = ti9.a(sharePhotoContent, uuid);
        if (collectionA == null) {
            collectionA = EmptyList.INSTANCE;
        }
        Bundle bundleL = l(sharePhotoContent, z);
        bundleL.putStringArrayList("com.facebook.platform.extra.PHOTOS", new ArrayList<>(collectionA));
        return bundleL;
    }

    public static Bundle l(ShareContent shareContent, boolean z) {
        Bundle bundle = new Bundle();
        Uri contentUrl = shareContent.getContentUrl();
        if (contentUrl != null) {
            g1.G(bundle, "com.facebook.platform.extra.LINK", contentUrl.toString());
        }
        g1.G(bundle, "com.facebook.platform.extra.PLACE", shareContent.getPlaceId());
        g1.G(bundle, "com.facebook.platform.extra.REF", shareContent.getRef());
        bundle.putBoolean("com.facebook.platform.extra.DATA_FAILURES_FATAL", z);
        List<String> peopleIds = shareContent.getPeopleIds();
        if (peopleIds != null && !peopleIds.isEmpty()) {
            bundle.putStringArrayList("com.facebook.platform.extra.FRIENDS", new ArrayList<>(peopleIds));
        }
        return bundle;
    }

    public static final l38 n(dy0 dy0Var) {
        dy0Var.getClass();
        int i2 = ((x28) dy0Var.a).c.d;
        n38 n38Var = new n38(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            jm jmVar = u32.a;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16384);
            byteBufferAllocate.getClass();
            n38Var.d(byteBufferAllocate);
        }
        return n38Var;
    }

    public static float o(float f2, float f3, float f4, float f5) {
        return (float) Math.hypot(f4 - f2, f5 - f3);
    }

    public static float p(float f2, float f3, float f4, float f5) {
        float fO = o(f2, f3, 0.0f, 0.0f);
        float fO2 = o(f2, f3, f4, 0.0f);
        float fO3 = o(f2, f3, f4, f5);
        float fO4 = o(f2, f3, 0.0f, f5);
        if (fO > fO2 && fO > fO3 && fO > fO4) {
            return fO;
        }
        if (fO2 <= fO3 || fO2 <= fO4) {
            return fO3 > fO4 ? fO3 : fO4;
        }
        return fO2;
    }

    public static int q(int i2, int i3) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i3 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i4 = i2 / i3;
        int i5 = i2 - (i3 * i4);
        if (i5 == 0) {
            return i4;
        }
        int i6 = ((i2 ^ i3) >> 31) | 1;
        switch (b05.a[roundingMode.ordinal()]) {
            case 1:
                d12.l(i5 == 0);
                return i4;
            case 2:
                return i4;
            case 3:
                if (i6 >= 0) {
                    return i4;
                }
                break;
            case 4:
                break;
            case 5:
                if (i6 <= 0) {
                    return i4;
                }
                break;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i5);
                int iAbs2 = iAbs - (Math.abs(i3) - iAbs);
                if (iAbs2 == 0) {
                    RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                    RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                    return i4;
                }
                if (iAbs2 <= 0) {
                    return i4;
                }
                break;
            default:
                l2c.o();
                return 0;
        }
        return i4 + i6;
    }

    public static void r(Canvas canvas, boolean z) {
        Method method;
        canvas.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            h01.a.a(canvas, z);
            return;
        }
        if (!l) {
            try {
                if (i2 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    j = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    k = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    j = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    k = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = j;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = k;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            l = true;
        }
        if (z) {
            try {
                Method method4 = j;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z || (method = k) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    public static final void t(e eVar, ArrayList arrayList) {
        es6 es6VarK = eVar.k();
        int i2 = es6VarK.c;
        if (i2 > 0) {
            Object[] objArr = es6VarK.a;
            int i3 = 0;
            do {
                e eVar2 = (e) objArr[i3];
                ua9 ua9VarC = C(eVar2);
                if (ua9VarC != null) {
                    arrayList.add(ua9VarC);
                } else {
                    t(eVar2, arrayList);
                }
                i3++;
            } while (i3 < i2);
        }
    }

    public static final Object u(Object obj) {
        boolean zM813isSuccessimpl = Result.m813isSuccessimpl(obj);
        if (zM813isSuccessimpl) {
            b.b(obj);
            return ((Result) obj).getValue();
        }
        if (zM813isSuccessimpl) {
            l2c.g();
            return null;
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(obj);
        thM809exceptionOrNullimpl.getClass();
        return Result.m806constructorimpl(new Result.Failure(thM809exceptionOrNullimpl));
    }

    public static Spanned v(String str, float f2, boolean z) {
        com.crazymaple.reelshort.novel.htmltext.a aVar = new com.crazymaple.reelshort.novel.htmltext.a();
        aVar.a = new Stack();
        aVar.b = new Stack();
        aVar.c = new StringBuilder();
        com.crazymaple.reelshort.novel.htmltext.a.d = Math.round(f2);
        String strReplace = str == null ? null : "<HTML_TEXTVIEW_ESCAPED_PLACEHOLDER></HTML_TEXTVIEW_ESCAPED_PLACEHOLDER>".concat(str).replace("<ul", "<HTML_TEXTVIEW_ESCAPED_UL_TAG").replace("</ul>", "</HTML_TEXTVIEW_ESCAPED_UL_TAG>").replace("<ol", "<HTML_TEXTVIEW_ESCAPED_OL_TAG").replace("</ol>", "</HTML_TEXTVIEW_ESCAPED_OL_TAG>").replace("<li", "<HTML_TEXTVIEW_ESCAPED_LI_TAG").replace("</li>", "</HTML_TEXTVIEW_ESCAPED_LI_TAG>").replace("<a", "<HTML_TEXTVIEW_ESCAPED_A_TAG").replace("</a>", "</HTML_TEXTVIEW_ESCAPED_A_TAG>").replace("<span", "<HTML_TEXTVIEW_SPAN_TAG").replace("</span>", "</HTML_TEXTVIEW_SPAN_TAG>");
        if (!z) {
            return Html.fromHtml(strReplace, 0, null, new xvb(aVar));
        }
        Spanned spannedFromHtml = Html.fromHtml(strReplace, 0, null, new xvb(aVar));
        if (spannedFromHtml == null) {
            return null;
        }
        while (spannedFromHtml.length() > 0 && spannedFromHtml.charAt(spannedFromHtml.length() - 1) == '\n') {
            spannedFromHtml = (Spanned) spannedFromHtml.subSequence(0, spannedFromHtml.length() - 1);
        }
        return spannedFromHtml;
    }

    public static String w(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            if (xmlPullParser.getAttributeName(i2).equals(str)) {
                return xmlPullParser.getAttributeValue(i2);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    public static m10 y(Context context, oc2 oc2Var) throws PackageManager.NameNotFoundException {
        ?? Query;
        PackageManager packageManager = context.getPackageManager();
        Resources resources = context.getResources();
        String str = (String) oc2Var.b;
        String str2 = (String) oc2Var.c;
        int i2 = 0;
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException(jl5.h("No package found for authority: ", str));
        }
        if (!providerInfoResolveContentProvider.packageName.equals(str2)) {
            throw new PackageManager.NameNotFoundException(do3.j("Found content provider ", str, ", but package was not ", str2));
        }
        Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        u uVar = g;
        Collections.sort(arrayList, uVar);
        List listD = (List) oc2Var.e;
        if (listD == null) {
            listD = r34.D(resources, 0);
        }
        int i3 = 0;
        loop1: while (true) {
            Query = 0;
            Query = 0;
            Query = 0;
            if (i3 >= listD.size()) {
                providerInfoResolveContentProvider = null;
                break;
            }
            ArrayList arrayList2 = new ArrayList((Collection) listD.get(i3));
            Collections.sort(arrayList2, uVar);
            if (arrayList.size() == arrayList2.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        break loop1;
                    }
                    if (!Arrays.equals((byte[]) arrayList.get(i4), (byte[]) arrayList2.get(i4))) {
                        break;
                    }
                    i4++;
                }
            }
            i3++;
        }
        int i5 = 7;
        int i6 = 1;
        if (providerInfoResolveContentProvider == null) {
            return new m10((Object[]) Query, i6, i5);
        }
        String str3 = providerInfoResolveContentProvider.authority;
        ArrayList arrayList3 = new ArrayList();
        Uri uriBuild = new Uri.Builder().scheme("content").authority(str3).build();
        Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str3).appendPath("file").build();
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
        try {
            String[] strArr = {DynamicRoomEventStore.ID_COLUMN, "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            String[] strArr2 = {(String) oc2Var.d};
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                try {
                    Query = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, strArr, "query = ?", strArr2, null, null);
                } catch (RemoteException unused) {
                }
            }
            if (Query != 0 && Query.getCount() > 0) {
                int columnIndex = Query.getColumnIndex("result_code");
                arrayList3 = new ArrayList();
                int columnIndex2 = Query.getColumnIndex(DynamicRoomEventStore.ID_COLUMN);
                int columnIndex3 = Query.getColumnIndex("file_id");
                int columnIndex4 = Query.getColumnIndex("font_ttc_index");
                int columnIndex5 = Query.getColumnIndex("font_weight");
                int columnIndex6 = Query.getColumnIndex("font_italic");
                while (Query.moveToNext()) {
                    arrayList3.add(new qv3(columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, Query.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, Query.getLong(columnIndex3)), columnIndex4 != -1 ? Query.getInt(columnIndex4) : 0, columnIndex5 != -1 ? Query.getInt(columnIndex5) : 400, columnIndex6 != -1 && Query.getInt(columnIndex6) == 1, columnIndex != -1 ? Query.getInt(columnIndex) : 0));
                }
            }
            return new m10(arrayList3.toArray(new qv3[0]), i2, 7);
        } finally {
            if (Query != 0) {
                Query.close();
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
        }
    }

    public static final WritableArray z(CharSequence charSequence, Layout layout, Context context) {
        charSequence.getClass();
        layout.getClass();
        context.getClass();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        WritableArray writableArrayCreateArray = com.facebook.react.bridge.Arguments.createArray();
        TextPaint textPaint = new TextPaint(layout.getPaint());
        textPaint.setTextSize(textPaint.getTextSize() * 100.0f);
        Rect rect = new Rect();
        int i2 = 0;
        int i3 = 1;
        textPaint.getTextBounds(RequestConfiguration.MAX_AD_CONTENT_RATING_T, 0, 1, rect);
        float fHeight = (rect.height() / 100.0f) / displayMetrics.density;
        Rect rect2 = new Rect();
        textPaint.getTextBounds("x", 0, 1, rect2);
        float fHeight2 = (rect2.height() / 100.0f) / displayMetrics.density;
        int lineCount = layout.getLineCount();
        while (i2 < lineCount) {
            float lineWidth = (charSequence.length() <= 0 || charSequence.charAt(layout.getLineEnd(i2) - i3) != '\n') ? layout.getLineWidth(i2) : layout.getLineMax(i2);
            Rect rect3 = new Rect();
            layout.getLineBounds(i2, rect3);
            WritableMap writableMapCreateMap = com.facebook.react.bridge.Arguments.createMap();
            ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
            readableMapBuilder.put("x", layout.getLineLeft(i2) / displayMetrics.density);
            readableMapBuilder.put("y", rect3.top / displayMetrics.density);
            readableMapBuilder.put(TJAdUnitConstants.String.WIDTH, lineWidth / displayMetrics.density);
            readableMapBuilder.put(TJAdUnitConstants.String.HEIGHT, rect3.height() / displayMetrics.density);
            readableMapBuilder.put("descender", layout.getLineDescent(i2) / displayMetrics.density);
            readableMapBuilder.put("ascender", (-layout.getLineAscent(i2)) / displayMetrics.density);
            readableMapBuilder.put("baseline", layout.getLineBaseline(i2) / displayMetrics.density);
            readableMapBuilder.put("capHeight", fHeight);
            readableMapBuilder.put("xHeight", fHeight2);
            readableMapBuilder.put("text", charSequence.subSequence(layout.getLineStart(i2), layout.getLineEnd(i2)).toString());
            writableArrayCreateArray.pushMap(writableMapCreateMap);
            i2++;
            i3 = 1;
        }
        return writableArrayCreateArray;
    }

    public abstract void M(pk3 pk3Var);

    public abstract pk3 m(jd0 jd0Var, og0 og0Var);

    public abstract void s(pk3 pk3Var, ee6 ee6Var);

    public abstract Map x(pk3 pk3Var, int i2);
}
