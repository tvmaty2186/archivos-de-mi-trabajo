package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.layout.LayoutOrientation;
import androidx.compose.foundation.layout.SizeMode;
import androidx.compose.foundation.layout.k;
import androidx.compose.runtime.d;
import androidx.fragment.app.w;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.applovin.shadow.okio.Utf8;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.uimanager.events.TouchEventType;
import com.google.ads.interactivemedia.v3.api.player.AdMediaInfo;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.google.android.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.ima.IMAPlayerAdapterWithPreload$PlayerState;
import com.newleaf.app.android.victor.appchannel.AppChannelActivity;
import com.newleaf.app.android.victor.dialog.BindEmailDialog;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.RoundImageView;
import io.bidmachine.rendering.internal.adform.a;
import io.bidmachine.rendering.internal.view.e;
import io.bidmachine.rendering.model.SideType;
import java.lang.annotation.Annotation;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import jp.wasabeef.glide.transformations.BlurTransformation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.internal.JsonEncodingException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class hw6 implements Encoder, kl1, VideoAdPlayer {
    public static boolean a;
    public static final Object b = new Object();
    public static final Object c = new Object();
    public static final Object d = new Object();
    public static Boolean e;
    public static boolean f;
    public static n07 g;

    public static float G(float f2) {
        return f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static float H(float f2) {
        return f2 <= 0.0031308f ? f2 * 12.92f : (float) ((Math.pow(f2, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static final void I(p53 p53Var, v0c v0cVar, View view, List list) {
        List list2;
        p53Var.getClass();
        v0cVar.getClass();
        view.getClass();
        list.getClass();
        ((a) v0cVar).w = p53Var;
        Context applicationContext = view.getContext().getApplicationContext();
        applicationContext.getClass();
        int iJ = x20.j(applicationContext, p53Var.a);
        int iJ2 = x20.j(applicationContext, p53Var.b);
        if (iJ <= 0) {
            iJ = -1;
        }
        if (iJ2 <= 0) {
            iJ2 = -1;
        }
        c3c c3cVar = new c3c(iJ, iJ2);
        c3cVar.c = p53Var.c;
        c3cVar.d = p53Var.d;
        c3cVar.setMargins(x20.j(applicationContext, p53Var.k), x20.j(applicationContext, p53Var.l), -x20.j(applicationContext, p53Var.m), -x20.j(applicationContext, p53Var.n));
        qk9 qk9Var = p53Var.f;
        qk9 qk9Var2 = p53Var.f3857h;
        qk9 qk9Var3 = p53Var.j;
        if (x20.j(applicationContext, p53Var.a) < 0 || qk9Var3 == null) {
            list2 = list;
            c3cVar.a(qk9Var, SideType.Top, 6, 3, 10, list2);
            c3cVar.a(qk9Var2, SideType.Bottom, 8, 2, 12, list2);
        } else {
            c3cVar.addRule(15);
            list2 = list;
        }
        qk9 qk9Var4 = p53Var.e;
        qk9 qk9Var5 = p53Var.g;
        qk9 qk9Var6 = p53Var.f3858i;
        if (x20.j(applicationContext, p53Var.b) < 0 || qk9Var6 == null) {
            c3cVar.a(qk9Var4, SideType.Left, 5, 1, 9, list2);
            c3cVar.a(qk9Var5, SideType.Right, 7, 0, 11, list2);
        } else {
            c3cVar.addRule(14);
        }
        int[] rules = c3cVar.getRules();
        rules.getClass();
        if ((c3cVar.c > 0.0f || c3cVar.a > 0) && rules[9] == -1 && rules[11] == -1) {
            c3cVar.removeRule(9);
            c3cVar.removeRule(11);
            c3cVar.addRule(14);
        }
        if ((c3cVar.d > 0.0f || c3cVar.b > 0) && rules[10] == -1 && rules[12] == -1) {
            c3cVar.removeRule(10);
            c3cVar.removeRule(12);
            c3cVar.addRule(15);
        }
        fra.a(new lfb(view, c3cVar));
    }

    public static final void J(e eVar, ViewGroup viewGroup, CopyOnWriteArrayList copyOnWriteArrayList, v0c v0cVar) {
        copyOnWriteArrayList.getClass();
        v0cVar.getClass();
        a aVar = (a) v0cVar;
        View viewB = aVar.B();
        if (viewB == null) {
            return;
        }
        I(aVar.f.e, aVar, viewB, copyOnWriteArrayList);
        io.bidmachine.util.e.c(6, viewB, null, eVar);
        try {
            aVar.a(viewGroup);
        } catch (Throwable th) {
            mq5.h(th);
        }
    }

    public static String K(String str, Throwable th) {
        String strReplace;
        synchronized (c) {
            try {
                if (th != null) {
                    Throwable cause = th;
                    while (true) {
                        if (cause == null) {
                            strReplace = Log.getStackTraceString(th).trim().replace("\t", "    ");
                            break;
                        }
                        if (cause instanceof UnknownHostException) {
                            strReplace = "UnknownHostException (no network)";
                            break;
                        }
                        cause = cause.getCause();
                    }
                } else {
                    strReplace = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (TextUtils.isEmpty(strReplace)) {
            return str;
        }
        StringBuilder sbS = ij6.s(str, "\n  ");
        sbS.append(strReplace.replace("\n", "\n  "));
        sbS.append('\n');
        return sbS.toString();
    }

    public static final void L(m85 m85Var, String str) {
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        m85Var.getClass();
        View view = m85Var.w;
        boolean zBooleanValue = r32.z().booleanValue();
        RoundImageView roundImageView = m85Var.r;
        if (zBooleanValue) {
            roundImageView.getClass();
            roundImageView.setVisibility(8);
            view.setBackgroundColor(Color.parseColor("#291C1C"));
            return;
        }
        roundImageView.getClass();
        roundImageView.setVisibility(0);
        view.setBackgroundColor(pq1.getColor(view.getContext(), R.color.mask_mask));
        Set set = x94.a;
        roundImageView.getClass();
        x94.m(str, roundImageView, 0, numValueOf, numValueOf, null, new BlurTransformation(25, 15), null, false, false, false, new ImageProcessOptions(Integer.valueOf(z69.i() / 3), null, null, 6, null), 8096);
    }

    public static final int M(int i2, int i3) {
        return i2 << (((i3 % 10) * 3) + 1);
    }

    public static ArrayList N(byte[] bArr) {
        long j = (((long) (((bArr[11] & 255) << 8) | (bArr[10] & 255))) * C.NANOS_PER_SECOND) / 48000;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static void O(String str, boolean z) throws ParserException {
        if (!z) {
            throw ParserException.createForMalformedContainer(str, null);
        }
    }

    public static final void P(c94 c94Var) {
        c94Var.getClass();
        if (c94Var instanceof cc9) {
            j2b.h("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        } else if (c94Var instanceof l68) {
            j2b.h("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        } else if (c94Var instanceof p28) {
            j2b.h("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    public static final String Q(fj5 fj5Var, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        fj5Var.getClass();
        for (Annotation annotation : serialDescriptor.getAnnotations()) {
            if (annotation instanceof jj5) {
                return ((jj5) annotation).discriminator();
            }
        }
        return fj5Var.a.f3503h;
    }

    public static void R(ByteBuffer byteBuffer) {
        byteBuffer.clear();
    }

    public static final androidx.compose.runtime.internal.a S(al1 al1Var, int i2, x44 x44Var) {
        androidx.compose.runtime.internal.a aVar;
        d dVar = (d) al1Var;
        dVar.K(Integer.rotateLeft(i2, 1), b, 0, null);
        Object objF = dVar.F();
        if (objF == zk1.a) {
            aVar = new androidx.compose.runtime.internal.a(i2, true, x44Var);
            dVar.V(aVar);
        } else {
            objF.getClass();
            aVar = (androidx.compose.runtime.internal.a) objF;
            if (!Intrinsics.b(aVar.c, x44Var)) {
                boolean z = aVar.c == null;
                aVar.c = x44Var;
                if (!z && aVar.b) {
                    to8 to8Var = aVar.d;
                    if (to8Var != null) {
                        am1 am1Var = to8Var.b;
                        if (am1Var != null) {
                            am1Var.o(to8Var, null);
                        }
                        aVar.d = null;
                    }
                    ArrayList arrayList = aVar.e;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            to8 to8Var2 = (to8) arrayList.get(i3);
                            am1 am1Var2 = to8Var2.b;
                            if (am1Var2 != null) {
                                am1Var2.o(to8Var2, null);
                            }
                        }
                        arrayList.clear();
                    }
                }
            }
        }
        dVar.p(false);
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AnimatorSet T(t71 t71Var, float f2, float f3, float f4) {
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(t71Var, q71.a, p71.b, new s71(f2, f3, f4));
        s71 revealInfo = t71Var.getRevealInfo();
        if (revealInfo == null) {
            j2b.h("Caller must set a non-null RevealInfo before calling this.");
            return null;
        }
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal((View) t71Var, (int) f2, (int) f3, revealInfo.c, f4);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfObject, animatorCreateCircularReveal);
        return animatorSet;
    }

    public static WritableMap[] U(zfa zfaVar) {
        MotionEvent motionEvent = zfaVar.f4730h;
        yzb.f(motionEvent);
        WritableMap[] writableMapArr = new WritableMap[motionEvent.getPointerCount()];
        float x = motionEvent.getX() - zfaVar.k;
        float y = motionEvent.getY() - zfaVar.l;
        int pointerCount = motionEvent.getPointerCount();
        for (int i2 = 0; i2 < pointerCount; i2++) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putDouble("pageX", jr0.S(motionEvent.getX(i2)));
            writableMapCreateMap.putDouble("pageY", jr0.S(motionEvent.getY(i2)));
            float x2 = motionEvent.getX(i2) - x;
            float y2 = motionEvent.getY(i2) - y;
            writableMapCreateMap.putDouble("locationX", jr0.S(x2));
            writableMapCreateMap.putDouble("locationY", jr0.S(y2));
            writableMapCreateMap.putInt("targetSurface", zfaVar.b);
            writableMapCreateMap.putInt("target", zfaVar.c);
            writableMapCreateMap.putDouble("timestamp", zfaVar.d);
            writableMapCreateMap.putDouble("identifier", motionEvent.getPointerId(i2));
            writableMapArr[i2] = writableMapCreateMap;
        }
        return writableMapArr;
    }

    public static void V() {
        synchronized (c) {
        }
    }

    public static void W(String str, String str2) {
        synchronized (c) {
            Log.e(str, str2);
        }
    }

    public static void X(String str, String str2, Throwable th) {
        W(str, K(str2, th));
    }

    public static synchronized void a0() {
        if (!a) {
            iw6.H("native-imagetranscoder");
            a = true;
        }
    }

    public static int b0(float f2, int i2, int i3) {
        if (i2 == i3 || f2 <= 0.0f) {
            return i2;
        }
        if (f2 >= 1.0f) {
            return i3;
        }
        float f3 = ((i2 >> 24) & 255) / 255.0f;
        float f4 = ((i3 >> 24) & 255) / 255.0f;
        float fG = G(((i2 >> 16) & 255) / 255.0f);
        float fG2 = G(((i2 >> 8) & 255) / 255.0f);
        float fG3 = G((i2 & 255) / 255.0f);
        float fG4 = G(((i3 >> 16) & 255) / 255.0f);
        float fG5 = G(((i3 >> 8) & 255) / 255.0f);
        float fG6 = G((i3 & 255) / 255.0f);
        float fA = y02.a(f4, f3, f2, f3);
        float fA2 = y02.a(fG4, fG, f2, fG);
        float fA3 = y02.a(fG5, fG2, f2, fG2);
        float fA4 = y02.a(fG6, fG3, f2, fG3);
        float fH = H(fA2) * 255.0f;
        float fH2 = H(fA3) * 255.0f;
        return Math.round(H(fA4) * 255.0f) | (Math.round(fH) << 16) | (Math.round(fA * 255.0f) << 24) | (Math.round(fH2) << 8);
    }

    public static bt1 c0() {
        return d0(1000);
    }

    public static bt1 d0(int i2) {
        ab6 ab6Var = ct1.a;
        if (ab6Var.B().containsKey(Integer.valueOf(i2))) {
            return (bt1) js1.g(i2, ab6Var.B());
        }
        bt1 bt1Var = new bt1(i2);
        ab6Var.B().put(Integer.valueOf(i2), bt1Var);
        return bt1Var;
    }

    public static tx5 e0(Context context) {
        if (Build.VERSION.SDK_INT < 33) {
            return tx5.a(w34.G(context));
        }
        Object systemService = context.getSystemService("locale");
        return systemService != null ? new tx5(new vx5(wx5.a(systemService))) : tx5.b;
    }

    public static long f0(byte b2, byte b3) {
        int i2;
        int i3;
        int i4 = b2 & 255;
        int i5 = b2 & 3;
        if (i5 != 0) {
            i2 = 2;
            if (i5 != 1 && i5 != 2) {
                i2 = b3 & Utf8.REPLACEMENT_BYTE;
            }
        } else {
            i2 = 1;
        }
        int i6 = i4 >> 3;
        int i7 = i6 & 3;
        if (i6 >= 16) {
            i3 = 2500 << i7;
        } else if (i6 >= 12) {
            i3 = 10000 << (i6 & 1);
        } else {
            i3 = i7 == 3 ? 60000 : 10000 << i7;
        }
        return ((long) i2) * ((long) i3);
    }

    public static WritableArray g0(boolean z, WritableMap[] writableMapArr) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (WritableMap writableMapCopy : writableMapArr) {
            if (writableMapCopy != null) {
                if (z) {
                    writableMapCopy = writableMapCopy.copy();
                }
                writableArrayCreateArray.pushMap(writableMapCopy);
            }
        }
        return writableArrayCreateArray;
    }

    public static void h0(String str, String str2) {
        synchronized (c) {
            Log.i(str, str2);
        }
    }

    public static void i0(int i2, ByteBuffer byteBuffer) {
        byteBuffer.position(i2);
    }

    public static final boolean j0(Rect rect, Rect rect2) {
        rect.getClass();
        rect2.getClass();
        return rect.top < rect2.bottom && rect2.top < rect.bottom && rect.left < rect2.right && rect2.left < rect.right;
    }

    public static final boolean k0(to8 to8Var, to8 to8Var2) {
        if (to8Var == null) {
            return true;
        }
        if (to8Var instanceof to8) {
            return !to8Var.a() || to8Var == to8Var2 || Intrinsics.b(to8Var.c, to8Var2.c);
        }
        return false;
    }

    public static final k l0(float f2, uw1 uw1Var, y44 y44Var, LayoutOrientation layoutOrientation, SizeMode sizeMode) {
        layoutOrientation.getClass();
        y44Var.getClass();
        sizeMode.getClass();
        return new k(f2, uw1Var, y44Var, layoutOrientation, sizeMode);
    }

    public static final void m0(RCTEventEmitter rCTEventEmitter, zfa zfaVar) {
        rCTEventEmitter.getClass();
        TouchEventType touchEventType = zfaVar.f4731i;
        yzb.f(touchEventType);
        WritableArray writableArrayG0 = g0(false, U(zfaVar));
        MotionEvent motionEvent = zfaVar.f4730h;
        yzb.f(motionEvent);
        WritableArray writableArrayCreateArray = Arguments.createArray();
        if (touchEventType == TouchEventType.MOVE || touchEventType == TouchEventType.CANCEL) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i2 = 0; i2 < pointerCount; i2++) {
                writableArrayCreateArray.pushInt(i2);
            }
        } else {
            if (touchEventType != TouchEventType.START && touchEventType != TouchEventType.END) {
                j2b.n(touchEventType, "Unknown touch type: ");
                return;
            }
            writableArrayCreateArray.pushInt(motionEvent.getActionIndex());
        }
        TouchEventType.Companion.getClass();
        rCTEventEmitter.receiveTouches(touchEventType.getJsName(), writableArrayG0, writableArrayCreateArray);
    }

    public static void n0(View view, int i2, boolean z) {
        view.getClass();
        if (d7b.d(view) != null) {
            return;
        }
        if (view.getTag(R.id.accessibility_role) == null && view.getTag(R.id.accessibility_state) == null && view.getTag(R.id.accessibility_actions) == null && view.getTag(R.id.react_test_id) == null && view.getTag(R.id.accessibility_collection_item) == null && view.getTag(R.id.accessibility_links) == null && view.getTag(R.id.role) == null) {
            return;
        }
        d7b.o(view, new vl8(view, i2, z));
    }

    public static void o0(AppCompatActivity appCompatActivity, String str, String str2, String str3, Function0 function0) {
        appCompatActivity.getClass();
        try {
            BindEmailDialog bindEmailDialog = new BindEmailDialog();
            Bundle bundle = new Bundle();
            bundle.putString("_scene_name", str);
            bundle.putString("_page_name", str2);
            bindEmailDialog.setArguments(bundle);
            bindEmailDialog.f1948h = function0;
            w supportFragmentManager = appCompatActivity.getSupportFragmentManager();
            supportFragmentManager.getClass();
            BindEmailDialog.F(bindEmailDialog, supportFragmentManager);
            g gVar = g.a;
            g.a0(System.currentTimeMillis(), str3);
            long jCurrentTimeMillis = System.currentTimeMillis();
            g58 g58Var = g.b;
            if (g58Var != null) {
                g58Var.i(jCurrentTimeMillis, dv9.k(xxa.a.A(), SubSlotAdStatusManager.SPLIT_S, str3, "#bind_email_dialog_timestamp"));
            } else {
                Intrinsics.h("preferences");
                throw null;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            function0.invoke();
        }
    }

    public static long p0(String str) {
        long j;
        int length = str.length();
        long j2 = 0;
        if (length < 0) {
            gha.i(jl5.e(length, 0, "endIndex < beginIndex: ", " < "));
            return 0L;
        }
        if (length > str.length()) {
            gha.g(str.length(), js1.m(length, "endIndex > string.length: ", " > "));
            return 0L;
        }
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                j2++;
            } else {
                if (cCharAt < 2048) {
                    j = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    j = 3;
                } else {
                    int i3 = i2 + 1;
                    char cCharAt2 = i3 < length ? str.charAt(i3) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j2++;
                        i2 = i3;
                    } else {
                        j2 += 4;
                        i2 += 2;
                    }
                }
                j2 += j;
            }
            i2++;
        }
        return j2;
    }

    public static void q0(b38 b38Var, long j) {
        gf8.h(Boolean.valueOf(j >= 0));
        while (j > 0) {
            long jSkip = b38Var.skip(j);
            if (jSkip <= 0) {
                if (b38Var.read() == -1) {
                    return;
                } else {
                    jSkip = 1;
                }
            }
            j -= jSkip;
        }
    }

    public static void r0(Context context, String str, int i2, String str2) {
        context.getClass();
        str.getClass();
        str2.getClass();
        Intent intent = new Intent(context, (Class<?>) AppChannelActivity.class);
        intent.putExtra("appId", str);
        intent.putExtra("fromPage", str2);
        intent.putExtra(RequestParameters.POSITION, i2);
        context.startActivity(intent);
    }

    public static final void s0(String str, b bVar) {
        bVar.getClass();
        StringBuilder sbO = js1.o("Class with serial name ", str, " cannot be serialized polymorphically because it is represented as ");
        sbO.append(wq8.a(bVar.getClass()).getSimpleName());
        sbO.append(". Make sure that its JsonTransformingSerializer returns JsonObject, so class discriminator can be added to it.");
        throw new JsonEncodingException(sbO.toString());
    }

    public static final void t0() {
        throw new UnsupportedOperationException();
    }

    public static void u0() {
        synchronized (c) {
        }
    }

    public static void v0(String str, Exception exc) {
        K(str, exc);
        u0();
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void A() {
        throw new SerializationException("'null' is not supported by default");
    }

    @Override // defpackage.kl1
    public void B(SerialDescriptor serialDescriptor, int i2, float f2) {
        serialDescriptor.getClass();
        Y(serialDescriptor, i2);
        m(f2);
    }

    @Override // defpackage.kl1
    public void C(int i2, int i3, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        Y(serialDescriptor, i2);
        q(i3);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void D(char c2) {
        Z(Character.valueOf(c2));
    }

    @Override // defpackage.kl1
    public void E(j68 j68Var, int i2, char c2) {
        j68Var.getClass();
        Y(j68Var, i2);
        D(c2);
    }

    @Override // defpackage.kl1
    public void F(SerialDescriptor serialDescriptor, int i2, double d2) {
        serialDescriptor.getClass();
        Y(serialDescriptor, i2);
        u(d2);
    }

    public void Y(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
    }

    public void Z(Object obj) {
        obj.getClass();
        throw new SerializationException("Non-serializable " + wq8.a(obj.getClass()) + " is not supported by " + wq8.a(getClass()) + " encoder");
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public kl1 b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this;
    }

    @Override // defpackage.kl1
    public void c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
    }

    @Override // defpackage.kl1
    public void e(SerialDescriptor serialDescriptor, int i2, KSerializer kSerializer, Object obj) {
        serialDescriptor.getClass();
        kSerializer.getClass();
        Y(serialDescriptor, i2);
        w(kSerializer, obj);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void f(byte b2) {
        Z(Byte.valueOf(b2));
    }

    @Override // defpackage.kl1
    public void g(j68 j68Var, int i2, byte b2) {
        j68Var.getClass();
        Y(j68Var, i2);
        f(b2);
    }

    @Override // defpackage.kl1
    public void h(SerialDescriptor serialDescriptor, int i2, KSerializer kSerializer, Object obj) {
        serialDescriptor.getClass();
        kSerializer.getClass();
        Y(serialDescriptor, i2);
        if (kSerializer.getDescriptor().b()) {
            w(kSerializer, obj);
        } else if (obj == null) {
            A();
        } else {
            w(kSerializer, obj);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void i(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        Z(Integer.valueOf(i2));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public Encoder j(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void k(short s) {
        Z(Short.valueOf(s));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void l(boolean z) {
        Z(Boolean.valueOf(z));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void m(float f2) {
        Z(Float.valueOf(f2));
    }

    @Override // defpackage.kl1
    public void n(SerialDescriptor serialDescriptor, int i2, boolean z) {
        serialDescriptor.getClass();
        Y(serialDescriptor, i2);
        l(z);
    }

    @Override // defpackage.kl1
    public void o(SerialDescriptor serialDescriptor, int i2, String str) {
        serialDescriptor.getClass();
        str.getClass();
        Y(serialDescriptor, i2);
        t(str);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void pauseAd(AdMediaInfo adMediaInfo) {
        no4 no4Var = (no4) this;
        no4Var.v = IMAPlayerAdapterWithPreload$PlayerState.PAUSED;
        try {
            MediaPlayer mediaPlayer = no4Var.f3738h;
            if (mediaPlayer != null) {
                mediaPlayer.pause();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        AdMediaInfo adMediaInfo2 = no4Var.r;
        if (adMediaInfo2 != null) {
            ArrayList arrayList = no4Var.m;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((VideoAdPlayer.VideoAdPlayerCallback) obj).onPause(adMediaInfo2);
            }
        }
        no4Var.D0();
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void q(int i2) {
        Z(Integer.valueOf(i2));
    }

    @Override // defpackage.kl1
    public void s(SerialDescriptor serialDescriptor, int i2, long j) {
        serialDescriptor.getClass();
        Y(serialDescriptor, i2);
        x(j);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void t(String str) {
        str.getClass();
        Z(str);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void u(double d2) {
        Z(Double.valueOf(d2));
    }

    @Override // defpackage.kl1
    public void v(j68 j68Var, int i2, short s) {
        j68Var.getClass();
        Y(j68Var, i2);
        k(s);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void x(long j) {
        Z(Long.valueOf(j));
    }

    @Override // defpackage.kl1
    public Encoder y(j68 j68Var, int i2) {
        j68Var.getClass();
        Y(j68Var, i2);
        return j(j68Var.d(i2));
    }
}
