package defpackage;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.content.LocusId;
import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.ColorStateListDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.work.impl.foreground.SystemForegroundService;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.R;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class nk {
    public static Method a;
    public static Method b;
    public static boolean c;

    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    public static int a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i2, int i3, double d) {
        boolean z;
        int i4;
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints != null && !supportedPerformancePoints.isEmpty()) {
            MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(i2, i3, (int) d);
            int i5 = 0;
            while (true) {
                z = true;
                if (i5 >= supportedPerformancePoints.size()) {
                    i4 = 1;
                    break;
                }
                if (my5.f(supportedPerformancePoints.get(i5)).covers(performancePoint)) {
                    i4 = 2;
                    break;
                }
                i5++;
            }
            if (i4 == 1 && hw6.e == null) {
                if (jya.a >= 35) {
                    z = false;
                } else {
                    int iF = f(false);
                    int iF2 = f(true);
                    if (iF != 0 && (iF2 != 0 ? !(iF != 2 || iF2 != 2) : iF == 2)) {
                        z = false;
                    }
                }
                hw6.e = Boolean.valueOf(z);
                if (z) {
                }
            }
            return i4;
        }
        return 0;
    }

    public static Drawable b(Drawable drawable, Drawable drawable2, int i2, int i3) {
        if (drawable == null) {
            return drawable2;
        }
        if (drawable2 == null) {
            return drawable;
        }
        if (i2 == -1 && (i2 = drawable2.getIntrinsicWidth()) == -1) {
            i2 = drawable.getIntrinsicWidth();
        }
        if (i3 == -1 && (i3 = drawable2.getIntrinsicHeight()) == -1) {
            i3 = drawable.getIntrinsicHeight();
        }
        if (i2 > drawable.getIntrinsicWidth() || i3 > drawable.getIntrinsicHeight()) {
            float f = i2 / i3;
            if (f >= drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                i3 = (int) (intrinsicWidth / f);
                i2 = intrinsicWidth;
            } else {
                i3 = drawable.getIntrinsicHeight();
                i2 = (int) (f * i3);
            }
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable, drawable2});
        layerDrawable.setLayerSize(1, i2, i3);
        layerDrawable.setLayerGravity(1, 17);
        return layerDrawable;
    }

    public static LocusId c(String str) {
        return new LocusId(str);
    }

    public static Drawable d(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (drawable == null) {
            return null;
        }
        if (colorStateList != null) {
            drawable = drawable.mutate();
            if (mode != null) {
                n03.i(drawable, mode);
            }
        }
        return drawable;
    }

    public static final void e(Canvas canvas, boolean z) {
        Method method;
        canvas.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            if (z) {
                canvas.enableZ();
                return;
            } else {
                canvas.disableZ();
                return;
            }
        }
        if (!c) {
            try {
                if (i2 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Object[].class);
                    Object objInvoke = declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    objInvoke.getClass();
                    a = (Method) objInvoke;
                    Object objInvoke2 = declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                    objInvoke2.getClass();
                    b = (Method) objInvoke2;
                } else {
                    a = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    b = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = a;
                if (method2 != null && b != null) {
                    method2.setAccessible(true);
                    Method method3 = b;
                    if (method3 != null) {
                        method3.setAccessible(true);
                    }
                    c = true;
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        }
        if (z) {
            try {
                Method method4 = a;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z || (method = b) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int f(boolean z) {
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints;
        try {
            mx3 mx3Var = new mx3();
            mx3Var.m = rk6.p("video/avc");
            b bVar = new b(mx3Var);
            String str = bVar.n;
            if (str != null) {
                List listE = nc6.e(str, z, false);
                String strB = nc6.b(bVar);
                Iterable iterableOf = strB == null ? ImmutableList.of() : nc6.e(strB, z, false);
                ev4 ev4VarBuilder = ImmutableList.builder();
                ev4VarBuilder.f(listE);
                ev4VarBuilder.f(iterableOf);
                ImmutableList immutableListB = ev4VarBuilder.b();
                for (int i2 = 0; i2 < immutableListB.size(); i2++) {
                    if (((yb6) immutableListB.get(i2)).d != null && ((yb6) immutableListB.get(i2)).d.getVideoCapabilities() != null && (supportedPerformancePoints = ((yb6) immutableListB.get(i2)).d.getVideoCapabilities().getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                        MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, 720, 60);
                        for (int i3 = 0; i3 < supportedPerformancePoints.size(); i3++) {
                            if (my5.f(supportedPerformancePoints.get(i3)).covers(performancePoint)) {
                                return 2;
                            }
                        }
                        return 1;
                    }
                }
            }
        } catch (MediaCodecUtil$DecoderQueryException unused) {
        }
        return 0;
    }

    public static int[] g(int[] iArr) {
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int i3 = iArr[i2];
            if (i3 == 16842912) {
                return iArr;
            }
            if (i3 == 0) {
                int[] iArr2 = (int[]) iArr.clone();
                iArr2[i2] = 16842912;
                return iArr2;
            }
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length + 1);
        iArrCopyOf[iArr.length] = 16842912;
        return iArrCopyOf;
    }

    public static ColorStateList h(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !(drawable instanceof ColorStateListDrawable)) {
            return null;
        }
        return ((ColorStateListDrawable) drawable).getColorStateList();
    }

    public static ImmutableList i(d20 d20Var) {
        ev4 ev4VarBuilder = ImmutableList.builder();
        cva it = k20.e.keySet().iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int iIntValue = num.intValue();
            if (jya.a >= jya.q(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), (AudioAttributes) d20Var.a().b)) {
                ev4VarBuilder.d(num);
            }
        }
        ev4VarBuilder.d(2);
        return ev4VarBuilder.b();
    }

    public static String j(LocusId locusId) {
        return locusId.getId();
    }

    public static int k(int i2, int i3, d20 d20Var) {
        for (int i4 = 10; i4 > 0; i4--) {
            int iS = jya.s(i4);
            if (iS != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i2).setSampleRate(i3).setChannelMask(iS).build(), (AudioAttributes) d20Var.a().b)) {
                return i4;
            }
        }
        return 0;
    }

    public static z20 l(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z) {
        if (!AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes)) {
            return z20.d;
        }
        y20 y20Var = new y20();
        y20Var.a = true;
        y20Var.c = z;
        return y20Var.a();
    }

    public static final boolean m(ViewGroup viewGroup) {
        h9b h9bVar;
        Iterator it = new g9b(viewGroup).iterator();
        do {
            h9bVar = (h9b) it;
            if (!h9bVar.hasNext()) {
                return false;
            }
        } while (((View) h9bVar.next()).getTag(R.id.mix_blend_mode) == null);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final BlendMode n(String str) {
        if (str != null && Build.VERSION.SDK_INT >= 29) {
            switch (str.hashCode()) {
                case -2120744511:
                    if (str.equals("luminosity")) {
                        return BlendMode.LUMINOSITY;
                    }
                    zg0.p("Invalid mix-blend-mode name: ".concat(str));
                    break;
                case -1427739212:
                    if (str.equals("hard-light")) {
                        return BlendMode.HARD_LIGHT;
                    }
                    zg0.p("Invalid mix-blend-mode name: ".concat(str));
                    break;
                case -1338968417:
                    if (str.equals("darken")) {
                        return BlendMode.DARKEN;
                    }
                    zg0.p("Invalid mix-blend-mode name: ".concat(str));
                    break;
                case -1247677005:
                    if (str.equals("soft-light")) {
                        return BlendMode.SOFT_LIGHT;
                    }
                    zg0.p("Invalid mix-blend-mode name: ".concat(str));
                    break;
                case -1091287984:
                    if (str.equals("overlay")) {
                        return BlendMode.OVERLAY;
                    }
                    zg0.p("Invalid mix-blend-mode name: ".concat(str));
                    break;
                case -1039745817:
                    if (str.equals("normal")) {
                        return null;
                    }
                    zg0.p("Invalid mix-blend-mode name: ".concat(str));
                    break;
                case -907689876:
                    if (str.equals("screen")) {
                        return BlendMode.SCREEN;
                    }
                    zg0.p("Invalid mix-blend-mode name: ".concat(str));
                    break;
                case -230491182:
                    if (str.equals("saturation")) {
                        return BlendMode.SATURATION;
                    }
                    zg0.p("Invalid mix-blend-mode name: ".concat(str));
                    break;
                case -120580883:
                    if (str.equals("color-dodge")) {
                        return BlendMode.COLOR_DODGE;
                    }
                    zg0.p("Invalid mix-blend-mode name: ".concat(str));
                    break;
                case 103672:
                    if (str.equals("hue")) {
                        return BlendMode.HUE;
                    }
                    zg0.p("Invalid mix-blend-mode name: ".concat(str));
                    break;
                case 94842723:
                    if (str.equals(TtmlNode.ATTR_TTS_COLOR)) {
                        return BlendMode.COLOR;
                    }
                    zg0.p("Invalid mix-blend-mode name: ".concat(str));
                    break;
                case 170546239:
                    if (str.equals("lighten")) {
                        return BlendMode.LIGHTEN;
                    }
                    zg0.p("Invalid mix-blend-mode name: ".concat(str));
                    break;
                case 653829668:
                    if (str.equals("multiply")) {
                        return BlendMode.MULTIPLY;
                    }
                    zg0.p("Invalid mix-blend-mode name: ".concat(str));
                    break;
                case 1242982905:
                    if (str.equals("color-burn")) {
                        return BlendMode.COLOR_BURN;
                    }
                    zg0.p("Invalid mix-blend-mode name: ".concat(str));
                    break;
                case 1686617550:
                    if (str.equals("exclusion")) {
                        return BlendMode.EXCLUSION;
                    }
                    zg0.p("Invalid mix-blend-mode name: ".concat(str));
                    break;
                case 1728361789:
                    if (str.equals("difference")) {
                        return BlendMode.DIFFERENCE;
                    }
                    zg0.p("Invalid mix-blend-mode name: ".concat(str));
                    break;
                default:
                    zg0.p("Invalid mix-blend-mode name: ".concat(str));
                    break;
            }
        }
        return null;
    }

    public static void o(AudioAttributes.Builder builder) {
        builder.setAllowedCapturePolicy(1);
    }

    public static void p(Outline outline, Path path) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            z03.a(outline, path);
            return;
        }
        if (i2 >= 29) {
            try {
                y03.a(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            y03.a(outline, path);
        }
    }

    public static void q(SystemForegroundService systemForegroundService, int i2, Notification notification, int i3) {
        systemForegroundService.startForeground(i2, notification, i3);
    }

    public static void r(SystemForegroundService systemForegroundService, int i2, Notification notification, int i3) {
        try {
            systemForegroundService.startForeground(i2, notification, i3);
        } catch (ForegroundServiceStartNotAllowedException unused) {
            vy5 vy5VarC = vy5.c();
            String str = SystemForegroundService.e;
            vy5VarC.getClass();
        } catch (SecurityException unused2) {
            vy5 vy5VarC2 = vy5.c();
            String str2 = SystemForegroundService.e;
            vy5VarC2.getClass();
        }
    }

    public static final BlendMode s(int i2) {
        if (i2 == 0) {
            return BlendMode.CLEAR;
        }
        if (i2 == 1) {
            return BlendMode.SRC;
        }
        if (i2 == 2) {
            return BlendMode.DST;
        }
        if (i2 == 3) {
            return BlendMode.SRC_OVER;
        }
        if (i2 == 4) {
            return BlendMode.DST_OVER;
        }
        if (i2 == 5) {
            return BlendMode.SRC_IN;
        }
        if (i2 == 6) {
            return BlendMode.DST_IN;
        }
        if (i2 == 7) {
            return BlendMode.SRC_OUT;
        }
        if (i2 == 8) {
            return BlendMode.DST_OUT;
        }
        if (i2 == 9) {
            return BlendMode.SRC_ATOP;
        }
        if (i2 == 10) {
            return BlendMode.DST_ATOP;
        }
        if (i2 == 11) {
            return BlendMode.XOR;
        }
        if (i2 == 12) {
            return BlendMode.PLUS;
        }
        if (i2 == 13) {
            return BlendMode.MODULATE;
        }
        if (i2 == 14) {
            return BlendMode.SCREEN;
        }
        if (i2 == 15) {
            return BlendMode.OVERLAY;
        }
        if (i2 == 16) {
            return BlendMode.DARKEN;
        }
        if (i2 == 17) {
            return BlendMode.LIGHTEN;
        }
        if (i2 == 18) {
            return BlendMode.COLOR_DODGE;
        }
        if (i2 == 19) {
            return BlendMode.COLOR_BURN;
        }
        if (i2 == 20) {
            return BlendMode.HARD_LIGHT;
        }
        if (i2 == 21) {
            return BlendMode.SOFT_LIGHT;
        }
        if (i2 == 22) {
            return BlendMode.DIFFERENCE;
        }
        if (i2 == 23) {
            return BlendMode.EXCLUSION;
        }
        if (i2 == 24) {
            return BlendMode.MULTIPLY;
        }
        if (i2 == 25) {
            return BlendMode.HUE;
        }
        if (i2 == 26) {
            return BlendMode.SATURATION;
        }
        if (i2 == 27) {
            return BlendMode.COLOR;
        }
        return i2 == 28 ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    public static final PorterDuff.Mode t(int i2) {
        if (i2 == 0) {
            return PorterDuff.Mode.CLEAR;
        }
        if (i2 == 1) {
            return PorterDuff.Mode.SRC;
        }
        if (i2 == 2) {
            return PorterDuff.Mode.DST;
        }
        if (i2 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i2 == 4) {
            return PorterDuff.Mode.DST_OVER;
        }
        if (i2 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i2 == 6) {
            return PorterDuff.Mode.DST_IN;
        }
        if (i2 == 7) {
            return PorterDuff.Mode.SRC_OUT;
        }
        if (i2 == 8) {
            return PorterDuff.Mode.DST_OUT;
        }
        if (i2 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        if (i2 == 10) {
            return PorterDuff.Mode.DST_ATOP;
        }
        if (i2 == 11) {
            return PorterDuff.Mode.XOR;
        }
        if (i2 == 12) {
            return PorterDuff.Mode.ADD;
        }
        if (i2 == 14) {
            return PorterDuff.Mode.SCREEN;
        }
        if (i2 == 15) {
            return PorterDuff.Mode.OVERLAY;
        }
        if (i2 == 16) {
            return PorterDuff.Mode.DARKEN;
        }
        if (i2 == 17) {
            return PorterDuff.Mode.LIGHTEN;
        }
        return i2 == 13 ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }
}
