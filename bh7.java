package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.format.DateFormat;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.facebook.imageformat.b;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.rendering.Rendering;
import io.bidmachine.rendering.model.EventTaskType;
import io.bidmachine.rendering.model.ExecutionMode;
import io.bidmachine.rendering.model.animation.effect.AnimationBase;
import io.bidmachine.rendering.model.animation.effect.AnimationDirection;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.exceptions.UndeliverableException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.IntRange;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.time.DurationUnit;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.d;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class bh7 {
    public static final String[] a = {"best fit", "lookup"};
    public static final String[] b = {"base", "accent", "case", "variant"};
    public static final String[] c = {"upper", "lower", TJAdUnitConstants.String.FALSE};
    public static final String[] d = {"sort", "search"};
    public static final char[] e = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final Object f = new Object();
    public static final Object g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f351h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static long f352i;

    public static String A(FileInputStream fileInputStream) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i2 = fileInputStream.read(bArr);
                    if (i2 <= 0) {
                        byte[] bArrDigest = messageDigest.digest();
                        fileInputStream.close();
                        bArrDigest.getClass();
                        return g(bArrDigest);
                    }
                    messageDigest.update(bArr, 0, i2);
                    e.printStackTrace();
                    return null;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(fileInputStream, th);
                    throw th2;
                }
            }
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
            return null;
        } catch (IOException e3) {
            e3.printStackTrace();
            return null;
        } catch (NoSuchAlgorithmException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public static final k36 B(k36 k36Var, k36 k36Var2) {
        if (st1.a.contains(bh7.class)) {
            return null;
        }
        try {
            k36Var.getClass();
            k36Var2.getClass();
            int i2 = k36Var.a[0];
            int[] iArr = k36Var2.a;
            int i3 = iArr[0];
            int i4 = iArr[1];
            k36 k36Var3 = new k36(new int[]{i2, i4});
            float[] fArr = k36Var.c;
            float[] fArr2 = k36Var2.c;
            float[] fArr3 = k36Var3.c;
            for (int i5 = 0; i5 < i2; i5++) {
                for (int i6 = 0; i6 < i4; i6++) {
                    int i7 = (i5 * i4) + i6;
                    fArr3[i7] = 0.0f;
                    for (int i8 = 0; i8 < i3; i8++) {
                        fArr3[i7] = (fArr[(i5 * i3) + i8] * fArr2[(i8 * i4) + i6]) + fArr3[i7];
                    }
                }
            }
            return k36Var3;
        } catch (Throwable th) {
            st1.a(bh7.class, th);
            return null;
        }
    }

    public static void C(Throwable th) {
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!(th instanceof OnErrorNotImplementedException) && !(th instanceof MissingBackpressureException) && !(th instanceof IllegalStateException) && !(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException) && !(th instanceof CompositeException)) {
            th = new UndeliverableException(th);
        }
        th.printStackTrace();
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }

    public static final void D(l02 l02Var, String str, Boolean bool) {
        d dVarA = rj5.a(bool);
        dVarA.getClass();
    }

    public static final void E(l02 l02Var, String str, String str2) {
        d dVarC = rj5.c(str2);
        dVarC.getClass();
    }

    public static long F(int i2, byte[] bArr) {
        int i3 = bArr[i2];
        int i4 = bArr[i2 + 1];
        int i5 = bArr[i2 + 2];
        int i6 = bArr[i2 + 3];
        if ((i3 & 128) == 128) {
            i3 = (i3 & 127) + 128;
        }
        if ((i4 & 128) == 128) {
            i4 = (i4 & 127) + 128;
        }
        if ((i5 & 128) == 128) {
            i5 = (i5 & 127) + 128;
        }
        if ((i6 & 128) == 128) {
            i6 = (i6 & 127) + 128;
        }
        return (((long) i3) << 24) + (((long) i4) << 16) + (((long) i5) << 8) + ((long) i6);
    }

    public static long G(int i2, byte[] bArr) {
        long jF = F(i2, bArr);
        long jF2 = F(i2 + 4, bArr);
        if (jF == 0 && jF2 == 0) {
            return 0L;
        }
        return ((jF2 * 1000) / 4294967296L) + ((jF - 2208988800L) * 1000);
    }

    public static void H(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = drawable.mutate();
        n03.h(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public static final void I(ConnectivityManager connectivityManager, ConnectivityManager.NetworkCallback networkCallback) {
        connectivityManager.getClass();
        networkCallback.getClass();
        connectivityManager.registerDefaultNetworkCallback(networkCallback);
    }

    public static final void J(k36 k36Var) {
        if (st1.a.contains(bh7.class)) {
            return;
        }
        try {
            k36Var.getClass();
            float[] fArr = k36Var.c;
            int length = fArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (fArr[i2] < 0.0f) {
                    fArr[i2] = 0.0f;
                }
            }
        } catch (Throwable th) {
            st1.a(bh7.class, th);
        }
    }

    public static final void K() {
        System.err.getClass();
    }

    public static final void L(Throwable th) {
        System.err.getClass();
        System.err.getClass();
        th.printStackTrace();
    }

    public static void M(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = d7b.a;
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z = onLongClickListener != null;
        boolean z2 = zHasOnClickListeners || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        checkableImageButton.setLongClickable(z);
        checkableImageButton.setImportantForAccessibility(z2 ? 1 : 2);
    }

    public static final void N(TextView textView, int i2) {
        String[] strArr;
        textView.getClass();
        textView.setTextColor(-1);
        if (i2 == 1) {
            strArr = new String[]{"#FFEAC1", "#FFB629"};
        } else if (i2 != 2) {
            strArr = i2 != 3 ? new String[]{"#FFFFFF", "#6C6C6C"} : new String[]{"#FFFFFF", "#BB8F67"};
        } else {
            strArr = new String[]{"#FFFFFF", "#99ADC4"};
        }
        w34.J(textView, strArr, 1);
        textView.setText(String.valueOf(i2));
    }

    public static uk4 O(RecyclerView recyclerView) {
        return new uk4(new ee6(recyclerView));
    }

    public static final void P(k36 k36Var) {
        if (st1.a.contains(bh7.class)) {
            return;
        }
        try {
            k36Var.getClass();
            int[] iArr = k36Var.a;
            int i2 = iArr[0];
            int i3 = iArr[1];
            float[] fArr = k36Var.c;
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = i4 * i3;
                int i6 = i5 + i3;
                float f2 = Float.MIN_VALUE;
                for (int i7 = i5; i7 < i6; i7++) {
                    float f3 = fArr[i7];
                    if (f3 > f2) {
                        f2 = f3;
                    }
                }
                float f4 = 0.0f;
                for (int i8 = i5; i8 < i6; i8++) {
                    float fExp = (float) Math.exp(fArr[i8] - f2);
                    fArr[i8] = fExp;
                    f4 += fExp;
                }
                while (i5 < i6) {
                    fArr[i5] = fArr[i5] / f4;
                    i5++;
                }
            }
        } catch (Throwable th) {
            st1.a(bh7.class, th);
        }
    }

    public static final void Q(String str, KClass kClass) {
        String string;
        kClass.getClass();
        String str2 = "in the polymorphic scope of '" + kClass.getSimpleName() + '\'';
        if (str == null) {
            string = ij6.h('.', "Class discriminator was missing and no default serializers were registered ", str2);
        } else {
            StringBuilder sbO = dv9.o("Serializer for subclass '", str, "' is not found ", str2, ".\nCheck if class with serial name '");
            dv9.x(sbO, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            sbO.append(kClass.getSimpleName());
            sbO.append("' has to be sealed and '@Serializable'.");
            string = sbO.toString();
        }
        throw new SerializationException(string);
    }

    public static final k36 R(k36 k36Var) {
        if (st1.a.contains(bh7.class)) {
            return null;
        }
        try {
            int[] iArr = k36Var.a;
            int i2 = iArr[0];
            int i3 = iArr[1];
            k36 k36Var2 = new k36(new int[]{i3, i2});
            float[] fArr = k36Var.c;
            float[] fArr2 = k36Var2.c;
            for (int i4 = 0; i4 < i2; i4++) {
                for (int i5 = 0; i5 < i3; i5++) {
                    fArr2[(i5 * i2) + i4] = fArr[(i4 * i3) + i5];
                }
            }
            return k36Var2;
        } catch (Throwable th) {
            st1.a(bh7.class, th);
            return null;
        }
    }

    public static final k36 S(k36 k36Var) {
        if (st1.a.contains(bh7.class)) {
            return null;
        }
        try {
            int[] iArr = k36Var.a;
            int i2 = iArr[0];
            int i3 = iArr[1];
            int i4 = iArr[2];
            k36 k36Var2 = new k36(new int[]{i4, i3, i2});
            float[] fArr = k36Var.c;
            float[] fArr2 = k36Var2.c;
            for (int i5 = 0; i5 < i2; i5++) {
                for (int i6 = 0; i6 < i3; i6++) {
                    for (int i7 = 0; i7 < i4; i7++) {
                        fArr2[(i6 * i2) + (i7 * i2 * i3) + i5] = fArr[(i6 * i4) + (i5 * i3 * i4) + i7];
                    }
                }
            }
            return k36Var2;
        } catch (Throwable th) {
            st1.a(bh7.class, th);
            return null;
        }
    }

    public static final int T(int i2) {
        int i3 = 306783378 & i2;
        int i4 = 613566756 & i2;
        return (i2 & (-920350135)) | (i4 >> 1) | i3 | ((i3 << 1) & i4);
    }

    public static final void U(ViewGroup viewGroup) {
        viewGroup.getClass();
        ArrayList arrayListK = cd1.k(new qx1(Color.parseColor("#211313"), 1.0f));
        CustomBackgroundLinearDrawable$Angle customBackgroundLinearDrawable$Angle = CustomBackgroundLinearDrawable$Angle.TOP_BOTTOM;
        viewGroup.setBackground(new xx1(cd1.k(new rx1(arrayListK, customBackgroundLinearDrawable$Angle)), z69.a(10.0f), new rx1(cd1.k(new qx1(Color.parseColor("#FFC195"), 0.0f), new qx1(Color.parseColor("#00997459"), 1.0f)), customBackgroundLinearDrawable$Angle), z69.a(0.5f), z69.a(8.0f), new rx1(cd1.k(new qx1(Color.parseColor("#33FFC195"), 0.0f), new qx1(Color.parseColor("#00997459"), 1.0f)), customBackgroundLinearDrawable$Angle), z69.a(0.5f), goa.e(2.0f), 16));
    }

    public static final CharSequence V(TextPaint textPaint, String str) {
        textPaint.getClass();
        if (ji1.x() && StringsKt.N(str, '#')) {
            String string = StringsKt.x0(kotlin.text.d.u(str, SubSlotAdStatusManager.SPLIT_S, "", false)).toString();
            int iCharCount = 0;
            boolean z = false;
            while (iCharCount < string.length()) {
                int iCodePointAt = string.codePointAt(iCharCount);
                if (Character.getDirectionality(iCodePointAt) == 2) {
                    z = true;
                } else if (Character.isLetter(iCodePointAt)) {
                    z = false;
                    break;
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            if (z) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                textPaint.getTextBounds(SubSlotAdStatusManager.SPLIT_S, 0, 1, rect);
                textPaint.getTextBounds(string, 0, string.length(), rect2);
                int i2 = rect.top - rect2.top;
                if (i2 != 0) {
                    SpannableString spannableString = new SpannableString(str);
                    int length = spannableString.length();
                    if (length >= 0) {
                        int i3 = -1;
                        int i4 = 0;
                        while (true) {
                            boolean z2 = i4 < spannableString.length() && spannableString.charAt(i4) != '#';
                            if (z2 && i3 < 0) {
                                i3 = i4;
                            } else if (!z2 && i3 >= 0) {
                                spannableString.setSpan(new px(i2), i3, i4, 33);
                                i3 = -1;
                            }
                            if (i4 == length) {
                                break;
                            }
                            i4++;
                        }
                    }
                    return spannableString;
                }
            }
        }
        return str;
    }

    public static final Bundle W(String str) {
        Bundle bundleC = yz0.c("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_SERVER_CLIENT_ID", str, "com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_NONCE", null);
        bundleC.putString("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_HOSTED_DOMAIN_FILTER", null);
        bundleC.putBoolean("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_AUTO_SELECT_ENABLED", true);
        bundleC.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GOOGLE_ID_TOKEN_SUBTYPE", "com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_SIWG_CREDENTIAL");
        return bundleC;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b4  */
    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0039. Please report as an issue. */
    public static final ArrayList a(List list, go goVar) {
        EventTaskType eventTaskType;
        EventTaskType eventTaskType2;
        ao aoVar;
        go5 go5Var;
        zj3 zj3Var;
        cn9 cn9Var;
        Object obj;
        fd3 fd3Var;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Rendering.Phase.Event.Task task = (Rendering.Phase.Event.Task) it.next();
            task.getClass();
            if (task != Rendering.Phase.Event.Task.getDefaultInstance()) {
                Rendering.Phase.Event.Task.TaskName name = task.getName();
                if (name != null) {
                    switch (wf.$EnumSwitchMapping$6[name.ordinal()]) {
                        case 1:
                            eventTaskType = EventTaskType.Start;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 2:
                            eventTaskType = EventTaskType.Mute;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 3:
                            eventTaskType = EventTaskType.UnMute;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 4:
                            eventTaskType = EventTaskType.Track;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 5:
                            eventTaskType = EventTaskType.Close;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 6:
                            eventTaskType = EventTaskType.Skip;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 7:
                            eventTaskType = EventTaskType.Open;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 8:
                            eventTaskType = EventTaskType.Show;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 9:
                            eventTaskType = EventTaskType.Hide;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 10:
                            eventTaskType = EventTaskType.Progress;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 11:
                            eventTaskType = EventTaskType.Schedule;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 12:
                            eventTaskType = EventTaskType.LockVisibility;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 13:
                            eventTaskType = EventTaskType.UnlockVisibility;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 14:
                            eventTaskType = EventTaskType.NotifyOpen;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 15:
                            eventTaskType = EventTaskType.SimulateClick;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 16:
                            eventTaskType = EventTaskType.OpenPrivacySheet;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 17:
                            eventTaskType = EventTaskType.Repeat;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 18:
                            eventTaskType = EventTaskType.ToggleStateGroups;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 19:
                            eventTaskType = EventTaskType.Expand;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 20:
                            eventTaskType = EventTaskType.Collapse;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 21:
                            eventTaskType = EventTaskType.RequestPermission;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 22:
                            eventTaskType = EventTaskType.ReportClick;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 23:
                            eventTaskType = EventTaskType.Play;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 24:
                            eventTaskType = EventTaskType.Pause;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 25:
                            eventTaskType = EventTaskType.ChangeLayout;
                            eventTaskType2 = eventTaskType;
                            break;
                        case 26:
                            eventTaskType = EventTaskType.ChangeActivity;
                            eventTaskType2 = eventTaskType;
                            break;
                        default:
                            az5.e(new zc(name, 4));
                            eventTaskType2 = null;
                            break;
                    }
                } else {
                    eventTaskType2 = null;
                }
                if (eventTaskType2 == null) {
                    fd3Var = null;
                } else {
                    String target = task.getTarget();
                    target.getClass();
                    String value = task.getValue();
                    if (goVar == null) {
                        aoVar = null;
                    } else {
                        String animationEffect = task.getAnimationEffect();
                        animationEffect.getClass();
                        String lowerCase = animationEffect.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        int i2 = 0;
                        int i3 = 6;
                        List<String> listSplit$default = StringsKt__StringsKt.split$default(lowerCase, new String[]{Marker.ANY_NON_NULL_MARKER}, false, 0, 6, null);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : listSplit$default) {
                            str.getClass();
                            String lowerCase2 = str.toLowerCase(Locale.ROOT);
                            lowerCase2.getClass();
                            List listSplit$default2 = StringsKt__StringsKt.split$default(lowerCase2, new String[]{":"}, false, i2, i3, null);
                            if (listSplit$default2.isEmpty()) {
                                az5.e(new qf(lowerCase2, 16));
                            } else {
                                String str2 = (String) listSplit$default2.get(i2);
                                int iHashCode = str2.hashCode();
                                if (iHashCode != -1109722326) {
                                    if (iHashCode != 3135100) {
                                        if (iHashCode == 109526449 && str2.equals("slide")) {
                                            int i4 = 1;
                                            int i5 = 3;
                                            if (listSplit$default2.size() < 3) {
                                                az5.e(new zpb(str2, lowerCase2, i4));
                                            } else {
                                                String str3 = (String) listSplit$default2.get(1);
                                                AnimationDirection.Companion.getClass();
                                                AnimationDirection animationDirection = (AnimationDirection) x20.l(AnimationDirection.values(), str3);
                                                int i6 = 2;
                                                if (animationDirection == null) {
                                                    az5.e(new zpb(str3, lowerCase2, i6));
                                                } else {
                                                    String str4 = (String) listSplit$default2.get(2);
                                                    AnimationBase.Companion.getClass();
                                                    AnimationBase animationBase = (AnimationBase) x20.l(AnimationBase.values(), str4);
                                                    if (animationBase == null) {
                                                        az5.e(new zpb(str4, lowerCase2, i5));
                                                    } else {
                                                        cn9Var = new cn9(animationDirection, animationBase);
                                                    }
                                                }
                                            }
                                        } else {
                                            az5.e(new qf(str2, 17));
                                        }
                                    } else if (str2.equals("fade")) {
                                        zj3Var = new zj3();
                                        zj3Var.a = 1.0f;
                                    } else {
                                        az5.e(new qf(str2, 17));
                                    }
                                } else if (str2.equals(TtmlNode.TAG_LAYOUT)) {
                                    go5Var = new go5();
                                } else {
                                    az5.e(new qf(str2, 17));
                                }
                                if (obj != null) {
                                    obj = go5Var;
                                    obj = zj3Var;
                                    obj = cn9Var;
                                    arrayList2.add(obj);
                                } else {
                                    obj = go5Var;
                                    obj = zj3Var;
                                    obj = cn9Var;
                                }
                                i2 = 0;
                                i3 = 6;
                            }
                            obj = null;
                            if (obj != null) {
                                obj = go5Var;
                                obj = zj3Var;
                                obj = cn9Var;
                                arrayList2.add(obj);
                            } else {
                                obj = go5Var;
                                obj = zj3Var;
                                obj = cn9Var;
                            }
                            i2 = 0;
                            i3 = 6;
                        }
                        if (arrayList2.isEmpty()) {
                            arrayList2 = null;
                        }
                        if (arrayList2 == null) {
                            aoVar = null;
                        } else {
                            aoVar = new ao(goVar, arrayList2);
                        }
                    }
                    fd3Var = new fd3(eventTaskType2, target, value, aoVar, 16);
                }
            } else {
                fd3Var = null;
            }
            if (fd3Var != null) {
                arrayList.add(fd3Var);
            }
        }
        return arrayList;
    }

    public static long b() {
        byte[] bArr;
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            Object obj = g;
            synchronized (obj) {
            }
            datagramSocket.setSoTimeout(1000);
            synchronized (obj) {
            }
            InetAddress[] allByName = InetAddress.getAllByName("time.android.com");
            int length = allByName.length;
            byte b2 = 0;
            SocketTimeoutException socketTimeoutException = null;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                byte[] bArr2 = new byte[48];
                DatagramPacket datagramPacket = new DatagramPacket(bArr2, 48, allByName[i2], Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
                bArr2[b2] = 27;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jCurrentTimeMillis == 0) {
                    Arrays.fill(bArr2, 40, 48, b2);
                    bArr = bArr2;
                } else {
                    long j = jCurrentTimeMillis / 1000;
                    long j2 = jCurrentTimeMillis - (j * 1000);
                    long j3 = j + 2208988800L;
                    bArr = bArr2;
                    bArr[40] = (byte) (j3 >> 24);
                    bArr[41] = (byte) (j3 >> 16);
                    bArr[42] = (byte) (j3 >> 8);
                    bArr[43] = (byte) j3;
                    long j4 = (j2 * 4294967296L) / 1000;
                    bArr[44] = (byte) (j4 >> 24);
                    bArr[45] = (byte) (j4 >> 16);
                    bArr[46] = (byte) (j4 >> 8);
                    bArr[47] = (byte) (Math.random() * 255.0d);
                }
                datagramSocket.send(datagramPacket);
                byte[] bArr3 = bArr;
                try {
                    datagramSocket.receive(new DatagramPacket(bArr3, 48));
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j5 = (jElapsedRealtime2 - jElapsedRealtime) + jCurrentTimeMillis;
                    byte b3 = bArr3[b2];
                    byte b4 = (byte) ((b3 >> 6) & 3);
                    byte b5 = (byte) (b3 & 7);
                    int i4 = bArr3[1] & 255;
                    long jG = G(24, bArr3);
                    long jG2 = G(32, bArr3);
                    long jG3 = G(40, bArr3);
                    if (b4 == 3) {
                        ho3.h("SNTP: Unsynchronized server");
                    } else if (b5 != 4 && b5 != 5) {
                        ho3.h(dv9.h("SNTP: Untrusted mode: ", b5));
                    } else if (i4 == 0 || i4 > 15) {
                        ho3.h(dv9.h("SNTP: Untrusted stratum: ", i4));
                    } else if (jG3 == 0) {
                        ho3.h("SNTP: Zero transmitTime");
                    }
                    long j6 = (j5 + (((jG3 - j5) + (jG2 - jG)) / 2)) - jElapsedRealtime2;
                    datagramSocket.close();
                    return j6;
                } catch (SocketTimeoutException e2) {
                    if (socketTimeoutException == null) {
                        socketTimeoutException = e2;
                    } else {
                        SocketTimeoutException socketTimeoutException2 = socketTimeoutException;
                        socketTimeoutException2.addSuppressed(e2);
                        socketTimeoutException = socketTimeoutException2;
                    }
                    int i5 = i3 + 1;
                    if (i3 >= 10) {
                        socketTimeoutException.getClass();
                        throw socketTimeoutException;
                    }
                    i2++;
                    i3 = i5;
                    b2 = b2;
                }
            }
            socketTimeoutException.getClass();
            throw socketTimeoutException;
        } catch (Throwable th) {
            try {
                datagramSocket.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static final void c(k36 k36Var, k36 k36Var2) {
        if (st1.a.contains(bh7.class)) {
            return;
        }
        try {
            k36Var.getClass();
            k36Var2.getClass();
            int[] iArr = k36Var.a;
            int i2 = iArr[0];
            int i3 = iArr[1];
            int i4 = iArr[2];
            float[] fArr = k36Var.c;
            float[] fArr2 = k36Var2.c;
            for (int i5 = 0; i5 < i2; i5++) {
                for (int i6 = 0; i6 < i3; i6++) {
                    for (int i7 = 0; i7 < i4; i7++) {
                        int i8 = (i6 * i4) + (i5 * i3 * i4) + i7;
                        fArr[i8] = fArr[i8] + fArr2[i7];
                    }
                }
            }
        } catch (Throwable th) {
            st1.a(bh7.class, th);
        }
    }

    public static final void d(int i2, StringBuilder sb) {
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append("?");
            if (i3 < i2 - 1) {
                sb.append(",");
            }
        }
    }

    public static void e(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                n03.h(drawable, colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
                n03.h(drawable, ColorStateList.valueOf(colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                n03.i(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0144  */
    /* JADX WARN: Code duplicated, block: B:58:0x0156  */
    public static final ArrayList f(List list) {
        d33 d33Var;
        go goVar;
        vn k53Var;
        String string;
        String string2;
        Long lV;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Rendering.Phase.Event.TaskBucket taskBucket = (Rendering.Phase.Event.TaskBucket) it.next();
            taskBucket.getClass();
            ed3 ed3Var = null;
            if (taskBucket != Rendering.Phase.Event.TaskBucket.getDefaultInstance()) {
                wd3 wd3Var = ExecutionMode.Companion;
                String mode = taskBucket.getMode();
                mode.getClass();
                Locale locale = Locale.ROOT;
                String lowerCase = mode.toLowerCase(locale);
                lowerCase.getClass();
                wd3Var.getClass();
                ExecutionMode executionMode = (ExecutionMode) x20.l(ExecutionMode.values(), lowerCase);
                if (executionMode == null) {
                    executionMode = ExecutionMode.Parallel;
                }
                ExecutionMode executionMode2 = executionMode;
                ob8 stateGroupsList = taskBucket.getStateGroupsList();
                stateGroupsList.getClass();
                List listQ0 = CollectionsKt.q0(stateGroupsList);
                List<Rendering.Phase.Event.Task> beforeTasksList = taskBucket.getBeforeTasksList();
                beforeTasksList.getClass();
                ArrayList arrayListA = a(beforeTasksList, null);
                List<Rendering.Phase.Event.Task> tasksList = taskBucket.getTasksList();
                tasksList.getClass();
                String animationTiming = taskBucket.getAnimationTiming();
                animationTiming.getClass();
                if (animationTiming.length() == 0) {
                    goVar = null;
                } else {
                    List listSplit$default = StringsKt__StringsKt.split$default(animationTiming, new String[]{":"}, false, 0, 6, null);
                    String str = (String) CollectionsKt.R(0, listSplit$default);
                    if (str == null || (string2 = StringsKt.x0(str).toString()) == null || (lV = x20.V(string2)) == null) {
                        d33Var = null;
                    } else {
                        c33 c33Var = d33.b;
                        d33Var = new d33(rv.q0(lV.longValue(), DurationUnit.MILLISECONDS));
                    }
                    if (d33Var == null) {
                        az5.e(new qf(animationTiming, 15));
                        goVar = null;
                    } else {
                        String str2 = (String) CollectionsKt.R(1, listSplit$default);
                        int i2 = 9;
                        if (str2 == null || (string = StringsKt.x0(str2).toString()) == null) {
                            k53Var = new k53(i2);
                        } else {
                            String lowerCase2 = string.toLowerCase(locale);
                            lowerCase2.getClass();
                            int iT = StringsKt.T(lowerCase2, "(", 0, false, 6);
                            String string3 = iT == -1 ? lowerCase2 : StringsKt.x0(lowerCase2.substring(0, iT)).toString();
                            int iHashCode = string3.hashCode();
                            if (iHashCode != -1965120668) {
                                if (iHashCode != -1102672091) {
                                    if (iHashCode != -789192465) {
                                        if (iHashCode == -361990811 && string3.equals("ease-in-out")) {
                                            k53Var = new s62(i2);
                                        } else {
                                            az5.e(new zpb(string3, lowerCase2, 4));
                                            k53Var = null;
                                        }
                                    } else if (string3.equals("ease-out")) {
                                        k53Var = new k53(i2);
                                    } else {
                                        az5.e(new zpb(string3, lowerCase2, 4));
                                        k53Var = null;
                                    }
                                } else if (string3.equals("linear")) {
                                    k53Var = new k53(12);
                                } else {
                                    az5.e(new zpb(string3, lowerCase2, 4));
                                    k53Var = null;
                                }
                            } else if (string3.equals("ease-in")) {
                                k53Var = new oya(i2);
                            } else {
                                az5.e(new zpb(string3, lowerCase2, 4));
                                k53Var = null;
                            }
                            if (k53Var == null) {
                                k53Var = new k53(i2);
                            }
                        }
                        goVar = new go(k53Var, d33Var.a);
                    }
                }
                ArrayList arrayListA2 = a(tasksList, goVar);
                List<Rendering.Phase.Event.Task> afterTasksList = taskBucket.getAfterTasksList();
                afterTasksList.getClass();
                ArrayList arrayListA3 = a(afterTasksList, null);
                String animationTiming2 = taskBucket.getAnimationTiming();
                animationTiming2.getClass();
                ed3Var = new ed3(executionMode2, listQ0, arrayListA, arrayListA2, arrayListA3, animationTiming2);
            }
            if (ed3Var != null) {
                arrayList.add(ed3Var);
            }
        }
        return arrayList;
    }

    public static String g(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        int i2 = 0;
        for (byte b2 : bArr) {
            int i3 = i2 + 1;
            char[] cArr2 = e;
            cArr[i2] = cArr2[(b2 >>> 4) & 15];
            i2 += 2;
            cArr[i3] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }

    public static final ArrayList h(List list) {
        Rendering.Phase.Event.Task.TaskName taskName;
        list.getClass();
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fd3 fd3Var = (fd3) it.next();
            fd3Var.getClass();
            Rendering.Phase.Event.Task.Builder builderNewBuilder = Rendering.Phase.Event.Task.newBuilder();
            EventTaskType eventTaskType = fd3Var.a;
            eventTaskType.getClass();
            switch (r4c.b[eventTaskType.ordinal()]) {
                case 1:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_TRACK;
                    break;
                case 2:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_OPEN;
                    break;
                case 3:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_NOTIFY_OPEN;
                    break;
                case 4:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_SKIP;
                    break;
                case 5:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_CLOSE;
                    break;
                case 6:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_MUTE;
                    break;
                case 7:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_UNMUTE;
                    break;
                case 8:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_REPEAT;
                    break;
                case 9:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_SHOW;
                    break;
                case 10:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_HIDE;
                    break;
                case 11:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_PROGRESS;
                    break;
                case 12:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_SCHEDULE;
                    break;
                case 13:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_START;
                    break;
                case 14:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_LOCK_VISIBILITY;
                    break;
                case 15:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_UNLOCK_VISIBILITY;
                    break;
                case 16:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_SIMULATE_CLICK;
                    break;
                case 17:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_PRIVACY_SHEET;
                    break;
                case 18:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_TOGGLE_STATE_GROUPS;
                    break;
                case 19:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_EXPAND;
                    break;
                case 20:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_COLLAPSE;
                    break;
                case 21:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_REQUEST_PERMISSION;
                    break;
                case 22:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_REPORT_CLICK;
                    break;
                case 23:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_PLAY;
                    break;
                case 24:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_PAUSE;
                    break;
                case 25:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_CHANGE_LAYOUT;
                    break;
                case 26:
                    taskName = Rendering.Phase.Event.Task.TaskName.TASK_NAME_CHANGE_ACTIVITY;
                    break;
                default:
                    l2c.g();
                    return null;
            }
            Rendering.Phase.Event.Task.Builder target = builderNewBuilder.setName(taskName).setTarget(fd3Var.b);
            target.getClass();
            String str = fd3Var.c;
            if (str != null) {
                target.setValue(str.toString());
            }
            Rendering.Phase.Event.Task taskBuild = target.build();
            taskBuild.getClass();
            arrayList.add(taskBuild);
        }
        return arrayList;
    }

    public static tx5 i(tx5 tx5Var, tx5 tx5Var2) {
        if (tx5Var != null) {
            vx5 vx5Var = tx5Var.a;
            if (!vx5Var.a.isEmpty()) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (int i2 = 0; i2 < tx5Var2.a.a.size() + vx5Var.a.size(); i2++) {
                    Locale locale = i2 < vx5Var.a.size() ? vx5Var.a.get(i2) : tx5Var2.a.a.get(i2 - vx5Var.a.size());
                    if (locale != null) {
                        linkedHashSet.add(locale);
                    }
                }
                return new tx5(new vx5(sx5.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
            }
        }
        return tx5.b;
    }

    public static final k36 j(k36[] k36VarArr) {
        if (st1.a.contains(bh7.class)) {
            return null;
        }
        try {
            int i2 = k36VarArr[0].a[0];
            int i3 = 0;
            for (k36 k36Var : k36VarArr) {
                i3 += k36Var.a[1];
            }
            k36 k36Var2 = new k36(new int[]{i2, i3});
            float[] fArr = k36Var2.c;
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = i4 * i3;
                for (k36 k36Var3 : k36VarArr) {
                    float[] fArr2 = k36Var3.c;
                    int i6 = k36Var3.a[1];
                    System.arraycopy(fArr2, i4 * i6, fArr, i5, i6);
                    i5 += i6;
                }
            }
            return k36Var2;
        } catch (Throwable th) {
            st1.a(bh7.class, th);
            return null;
        }
    }

    public static boolean k(Collection collection, Collection collection2) {
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static final k36 l(k36 k36Var, k36 k36Var2) {
        k36 k36Var3;
        k36 k36Var4 = null;
        if (st1.a.contains(bh7.class)) {
            return null;
        }
        try {
            k36Var.getClass();
            k36Var2.getClass();
            int[] iArr = k36Var.a;
            int i2 = 0;
            int i3 = iArr[0];
            int i4 = iArr[1];
            int i5 = iArr[2];
            int[] iArr2 = k36Var2.a;
            int i6 = iArr2[0];
            int i7 = (i4 - i6) + 1;
            int i8 = iArr2[2];
            k36 k36Var5 = new k36(new int[]{i3, i7, i8});
            float[] fArr = k36Var.c;
            float[] fArr2 = k36Var5.c;
            float[] fArr3 = k36Var2.c;
            int i9 = 0;
            while (i9 < i3) {
                int i10 = i2;
                while (i10 < i8) {
                    int i11 = i2;
                    while (i11 < i7) {
                        float f2 = 0.0f;
                        k36Var3 = k36Var4;
                        int i12 = i2;
                        while (i12 < i6) {
                            while (i2 < i5) {
                                try {
                                    f2 = (fArr[((i12 + i11) * i5) + (i4 * i5 * i9) + i2] * fArr3[(((i12 * i5) + i2) * i8) + i10]) + f2;
                                    i2++;
                                } catch (Throwable th) {
                                    th = th;
                                    st1.a(bh7.class, th);
                                    return k36Var3;
                                }
                            }
                            i12++;
                            i2 = 0;
                        }
                        fArr2[(i11 * i8) + (i7 * i8 * i9) + i10] = f2;
                        i11++;
                        k36Var4 = k36Var3;
                        i2 = 0;
                    }
                    i10++;
                    i2 = 0;
                }
                i9++;
                i2 = 0;
            }
            return k36Var5;
        } catch (Throwable th2) {
            th = th2;
            k36Var3 = null;
        }
    }

    public static ImageView.ScaleType m(int i2) {
        if (i2 == 0) {
            return ImageView.ScaleType.FIT_XY;
        }
        if (i2 == 1) {
            return ImageView.ScaleType.FIT_START;
        }
        if (i2 == 2) {
            return ImageView.ScaleType.FIT_CENTER;
        }
        if (i2 == 3) {
            return ImageView.ScaleType.FIT_END;
        }
        if (i2 != 5) {
            return i2 != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE;
        }
        return ImageView.ScaleType.CENTER_CROP;
    }

    public static final k36 n(k36 k36Var, k36 k36Var2, k36 k36Var3) {
        if (st1.a.contains(bh7.class)) {
            return null;
        }
        try {
            k36Var.getClass();
            k36Var2.getClass();
            k36Var3.getClass();
            int i2 = k36Var.a[0];
            int i3 = k36Var3.a[0];
            k36 k36VarB = B(k36Var, k36Var2);
            float[] fArr = k36Var3.c;
            float[] fArr2 = k36VarB.c;
            for (int i4 = 0; i4 < i2; i4++) {
                for (int i5 = 0; i5 < i3; i5++) {
                    int i6 = (i4 * i3) + i5;
                    fArr2[i6] = fArr2[i6] + fArr[i5];
                }
            }
            return k36VarB;
        } catch (Throwable th) {
            st1.a(bh7.class, th);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ba  */
    public static final int o(l09 l09Var, dw8 dw8Var, o83 o83Var, int i2) {
        float f2;
        double d2;
        int i3;
        int i4;
        int i5;
        l09Var.getClass();
        o83Var.getClass();
        int i6 = 1;
        if (!o83.m(o83Var)) {
            return 1;
        }
        if (!o83.m(o83Var)) {
            j2b.h("Check failed.");
            return 0;
        }
        int i7 = 2;
        if (dw8Var != null) {
            int i8 = dw8Var.a;
            int i9 = dw8Var.b;
            if (i9 <= 0 || i8 <= 0) {
                f2 = 1.0f;
            } else {
                o83Var.s();
                if (o83Var.e != 0) {
                    o83Var.s();
                    if (o83Var.f == 0) {
                        f2 = 1.0f;
                    } else {
                        if (l09Var.a == -1) {
                            o83Var.s();
                            i3 = o83Var.c;
                            if (i3 != 0 && i3 != 90 && i3 != 180 && i3 != 270) {
                                j2b.h("Check failed.");
                                return 0;
                            }
                        } else {
                            i3 = 0;
                        }
                        boolean z = i3 == 90 || i3 == 270;
                        if (z) {
                            o83Var.s();
                            i4 = o83Var.f;
                        } else {
                            o83Var.s();
                            i4 = o83Var.e;
                        }
                        if (z) {
                            o83Var.s();
                            i5 = o83Var.e;
                        } else {
                            o83Var.s();
                            i5 = o83Var.f;
                        }
                        float f3 = i8 / i4;
                        float f4 = i9 / i5;
                        f2 = f3 < f4 ? f4 : f3;
                        Object[] objArr = {Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i4), Integer.valueOf(i5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f2)};
                        xi3.a.getClass();
                        if (nl4.z(2)) {
                            nl4.C(2, "DownsampleUtil", String.format(null, "Downsample - Specified size: %dx%d, image size: %dx%d ratio: %.1f x %.1f, ratio: %.3f", objArr));
                        }
                    }
                } else {
                    f2 = 1.0f;
                }
            }
        } else {
            f2 = 1.0f;
        }
        o83Var.s();
        if (o83Var.b == b.a) {
            if (f2 <= 0.6666667f) {
                do {
                    i6 = i7;
                    i7 = i6 * 2;
                    d2 = 1.0d / ((double) i7);
                } while ((d2 * 0.3333333432674408d) + d2 > f2);
            }
        } else if (f2 <= 0.6666667f) {
            while (true) {
                double d3 = i7;
                if (((1.0d / (Math.pow(d3, 2.0d) - d3)) * 0.3333333432674408d) + (1.0d / d3) <= f2) {
                    break;
                }
                i7++;
            }
            i6 = i7 - 1;
        }
        o83Var.s();
        int i10 = o83Var.f;
        o83Var.s();
        int iMax = Math.max(i10, o83Var.e);
        float f5 = dw8Var != null ? 2048.0f : i2;
        while (iMax / i6 > f5) {
            o83Var.s();
            i6 = o83Var.b == b.a ? i6 * 2 : i6 + 1;
        }
        return i6;
    }

    public static final k36 p(String[] strArr, k36 k36Var) {
        if (st1.a.contains(bh7.class)) {
            return null;
        }
        try {
            k36Var.getClass();
            int length = strArr.length;
            int i2 = k36Var.a[1];
            k36 k36Var2 = new k36(new int[]{length, 128, i2});
            float[] fArr = k36Var2.c;
            float[] fArr2 = k36Var.c;
            for (int i3 = 0; i3 < length; i3++) {
                int[] iArrT = oya.b.t(strArr[i3]);
                for (int i4 = 0; i4 < 128; i4++) {
                    System.arraycopy(fArr2, iArrT[i4] * i2, fArr, (i2 * i4) + (i2 * 128 * i3), i2);
                }
            }
            return k36Var2;
        } catch (Throwable th) {
            st1.a(bh7.class, th);
            return null;
        }
    }

    public static final void q(k36 k36Var) {
        if (st1.a.contains(bh7.class)) {
            return;
        }
        try {
            k36Var.getClass();
            int[] iArr = k36Var.a;
            if (1 >= iArr.length) {
                return;
            }
            int length = iArr.length;
            int i2 = 1;
            for (int i3 = 1; i3 < length; i3++) {
                i2 *= k36Var.a[i3];
            }
            int i4 = k36Var.a[0];
            int[] iArr2 = {i4, i2};
            k36Var.a = iArr2;
            e05 it = new IntRange(1, 1, 1).iterator();
            while (it.c) {
                i4 *= iArr2[it.nextInt()];
            }
            float[] fArr = new float[i4];
            System.arraycopy(k36Var.c, 0, fArr, 0, Math.min(k36Var.b, i4));
            k36Var.c = fArr;
            k36Var.b = i4;
        } catch (Throwable th) {
            st1.a(bh7.class, th);
        }
    }

    public static final String r(Context context, String str, long j) {
        context.getClass();
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        locale.getClass();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateFormat.getBestDateTimePattern(locale, str), locale);
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        String str2 = simpleDateFormat.format(new Date(j));
        str2.getClass();
        return str2;
    }

    public static Activity s(Context context, boolean z) {
        WeakReference weakReference;
        if (context instanceof Activity) {
            return (Activity) context;
        }
        int i2 = 0;
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (i2 > 20) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
            i2++;
        }
        if (!z || (weakReference = (WeakReference) fg0.a.b) == null) {
            return null;
        }
        return (Activity) weakReference.get();
    }

    public static gy1 t() {
        if (gy1.b == null) {
            gy1.b = new gy1(0);
        }
        return gy1.b;
    }

    public static bia u() {
        return (bia) bia.b.getValue();
    }

    public static com.newleaf.app.android.victor.skin.b v() {
        return (com.newleaf.app.android.victor.skin.b) com.newleaf.app.android.victor.skin.b.d.getValue();
    }

    public static String w(int i2, Object... objArr) {
        if (i2 == 0) {
            return null;
        }
        try {
            return py5.e.getResources().getString(i2, objArr);
        } catch (Exception unused) {
            return "";
        }
    }

    public static final boolean x(float f2, float f3, long j, float f4, float f5) {
        float f6 = f2 - f4;
        float f7 = f3 - f5;
        float fB = gs1.b(j);
        float fC = gs1.c(j);
        return ((f7 * f7) / (fC * fC)) + ((f6 * f6) / (fB * fB)) <= 1.0f;
    }

    public static final k36 y(k36 k36Var, int i2) {
        k36 k36Var2;
        k36 k36Var3 = null;
        if (st1.a.contains(bh7.class)) {
            return null;
        }
        try {
            k36Var.getClass();
            int[] iArr = k36Var.a;
            int i3 = 0;
            int i4 = iArr[0];
            int i5 = iArr[1];
            int i6 = iArr[2];
            int i7 = (i5 - i2) + 1;
            k36 k36Var4 = new k36(new int[]{i4, i7, i6});
            float[] fArr = k36Var.c;
            float[] fArr2 = k36Var4.c;
            int i8 = 0;
            while (i8 < i4) {
                int i9 = i3;
                while (i9 < i6) {
                    int i10 = i3;
                    while (i10 < i7) {
                        int i11 = i10 * i6;
                        int i12 = (i8 * i7 * i6) + i11 + i9;
                        int i13 = (i8 * i5 * i6) + i11 + i9;
                        fArr2[i12] = Float.MIN_VALUE;
                        int i14 = i3;
                        while (i14 < i2) {
                            k36Var2 = k36Var3;
                            try {
                                fArr2[i12] = Math.max(fArr2[i12], fArr[(i14 * i6) + i13]);
                                i14++;
                                k36Var3 = k36Var2;
                            } catch (Throwable th) {
                                th = th;
                                st1.a(bh7.class, th);
                                return k36Var2;
                            }
                        }
                        i10++;
                        i3 = 0;
                    }
                    i9++;
                    i3 = 0;
                }
                i8++;
                i3 = 0;
            }
            return k36Var4;
        } catch (Throwable th2) {
            th = th2;
            k36Var2 = k36Var3;
        }
    }

    public static String z(File file) {
        file.getClass();
        String strA = null;
        try {
            if (!file.isFile()) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            strA = A(fileInputStream);
            fileInputStream.close();
            return strA;
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
            return strA;
        } catch (IOException e3) {
            e3.printStackTrace();
            return strA;
        }
    }
}
