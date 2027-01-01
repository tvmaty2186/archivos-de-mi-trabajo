package defpackage;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.net.NetworkRequest;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.view.View;
import androidx.work.impl.background.systemjob.SystemJobService;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class tl {
    public static final sl a(Context context) {
        context.getClass();
        return new sl(Build.VERSION.SDK_INT >= 31 ? context.getResources().getConfiguration().fontWeightAdjustment : 0);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:41:0x0101  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void b(View view, ReadableArray readableArray, Boolean bool) {
        Paint paint;
        String str;
        String str2;
        String str3;
        String str4;
        RenderEffect renderEffectD;
        RenderEffect renderEffectCreateOffsetEffect;
        RenderEffect renderEffectCreateOffsetEffect2;
        ColorMatrix colorMatrix;
        ColorMatrix colorMatrixH;
        ReadableArray readableArray2 = readableArray;
        if (Build.VERSION.SDK_INT >= 31) {
            view.setRenderEffect(null);
        }
        if (readableArray2 != null) {
            String str5 = "Required value was null.";
            String str6 = "saturate";
            String str7 = "dropShadow";
            if (readableArray2.size() != 0) {
                int size = readableArray2.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        ReadableMap map = readableArray2.getMap(i2);
                        map.getClass();
                        String key = map.getEntryIterator().next().getKey();
                        if (!Intrinsics.b(key, "blur") && !Intrinsics.b(key, "dropShadow")) {
                            i2++;
                        }
                    } else {
                        paint = new Paint();
                        ColorMatrix colorMatrix2 = new ColorMatrix();
                        int size2 = readableArray.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            ReadableMap map2 = readableArray.getMap(i3);
                            if (map2 == null) {
                                j2b.h("Required value was null.");
                                return;
                            }
                            Map.Entry<String, Object> next = map2.getEntryIterator().next();
                            String key2 = next.getKey();
                            Object value = next.getValue();
                            value.getClass();
                            int i4 = size2;
                            int i5 = i3;
                            float fDoubleValue = (float) ((Double) value).doubleValue();
                            switch (key2.hashCode()) {
                                case -2114203985:
                                    if (!key2.equals("saturate")) {
                                        zg0.p("Invalid color matrix filter: ".concat(key2));
                                    } else {
                                        colorMatrix = new ColorMatrix();
                                        colorMatrix.setSaturation(fDoubleValue);
                                        colorMatrixH = colorMatrix;
                                        colorMatrix2.preConcat(colorMatrixH);
                                        i3 = i5 + 1;
                                        size2 = i4;
                                    }
                                    break;
                                case -1267206133:
                                    if (!key2.equals("opacity")) {
                                        zg0.p("Invalid color matrix filter: ".concat(key2));
                                    } else {
                                        colorMatrix = new ColorMatrix();
                                        colorMatrix.setScale(1.0f, 1.0f, 1.0f, fDoubleValue);
                                        colorMatrixH = colorMatrix;
                                        colorMatrix2.preConcat(colorMatrixH);
                                        i3 = i5 + 1;
                                        size2 = i4;
                                    }
                                    break;
                                case -1183703082:
                                    if (!key2.equals("invert")) {
                                        zg0.p("Invalid color matrix filter: ".concat(key2));
                                    } else {
                                        colorMatrixH = h(fDoubleValue);
                                        colorMatrix2.preConcat(colorMatrixH);
                                        i3 = i5 + 1;
                                        size2 = i4;
                                    }
                                    break;
                                case -905411385:
                                    if (!key2.equals("grayscale")) {
                                        zg0.p("Invalid color matrix filter: ".concat(key2));
                                    } else {
                                        colorMatrixH = f(fDoubleValue);
                                        colorMatrix2.preConcat(colorMatrixH);
                                        i3 = i5 + 1;
                                        size2 = i4;
                                    }
                                    break;
                                case -566947070:
                                    if (!key2.equals("contrast")) {
                                        zg0.p("Invalid color matrix filter: ".concat(key2));
                                    } else {
                                        colorMatrixH = e(fDoubleValue);
                                        colorMatrix2.preConcat(colorMatrixH);
                                        i3 = i5 + 1;
                                        size2 = i4;
                                    }
                                    break;
                                case 109324790:
                                    if (!key2.equals("sepia")) {
                                        zg0.p("Invalid color matrix filter: ".concat(key2));
                                    } else {
                                        colorMatrixH = i(fDoubleValue);
                                        colorMatrix2.preConcat(colorMatrixH);
                                        i3 = i5 + 1;
                                        size2 = i4;
                                    }
                                    break;
                                case 648162385:
                                    if (!key2.equals("brightness")) {
                                        zg0.p("Invalid color matrix filter: ".concat(key2));
                                    } else {
                                        colorMatrix = new ColorMatrix();
                                        colorMatrix.setScale(fDoubleValue, fDoubleValue, fDoubleValue, 1.0f);
                                        colorMatrixH = colorMatrix;
                                        colorMatrix2.preConcat(colorMatrixH);
                                        i3 = i5 + 1;
                                        size2 = i4;
                                    }
                                    break;
                                case 650888307:
                                    if (!key2.equals("hueRotate")) {
                                        zg0.p("Invalid color matrix filter: ".concat(key2));
                                    } else {
                                        colorMatrixH = g(fDoubleValue);
                                        colorMatrix2.preConcat(colorMatrixH);
                                        i3 = i5 + 1;
                                        size2 = i4;
                                    }
                                    break;
                                default:
                                    zg0.p("Invalid color matrix filter: ".concat(key2));
                                    break;
                            }
                            return;
                        }
                        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
                    }
                }
            }
            if (Build.VERSION.SDK_INT >= 31) {
                int size3 = readableArray2.size();
                int i6 = 0;
                RenderEffect renderEffectD2 = null;
                while (i6 < size3) {
                    ReadableMap map3 = readableArray2.getMap(i6);
                    if (map3 == null) {
                        j2b.h(str5);
                        return;
                    }
                    Map.Entry<String, Object> next2 = map3.getEntryIterator().next();
                    int i7 = size3;
                    String key3 = next2.getKey();
                    int i8 = i6;
                    switch (key3.hashCode()) {
                        case -2114203985:
                            str = str7;
                            str2 = str5;
                            str3 = str6;
                            if (!key3.equals(str3)) {
                                zg0.p("Invalid filter name: ".concat(key3));
                                return;
                            }
                            Object value2 = next2.getValue();
                            value2.getClass();
                            float fDoubleValue2 = (float) ((Double) value2).doubleValue();
                            ColorMatrix colorMatrix3 = new ColorMatrix();
                            colorMatrix3.setSaturation(fDoubleValue2);
                            renderEffectD2 = d(colorMatrix3, renderEffectD2);
                            continue;
                            i6 = i8 + 1;
                            str6 = str3;
                            size3 = i7;
                            str7 = str;
                            str5 = str2;
                            readableArray2 = readableArray;
                            break;
                            break;
                        case -1267206133:
                            str = str7;
                            str2 = str5;
                            str4 = str6;
                            if (!key3.equals("opacity")) {
                                zg0.p("Invalid filter name: ".concat(key3));
                                return;
                            }
                            Object value3 = next2.getValue();
                            value3.getClass();
                            float fDoubleValue3 = (float) ((Double) value3).doubleValue();
                            ColorMatrix colorMatrix4 = new ColorMatrix();
                            colorMatrix4.setScale(1.0f, 1.0f, 1.0f, fDoubleValue3);
                            renderEffectD = d(colorMatrix4, renderEffectD2);
                            break;
                            break;
                        case -1183703082:
                            str = str7;
                            str2 = str5;
                            str4 = str6;
                            if (!key3.equals("invert")) {
                                zg0.p("Invalid filter name: ".concat(key3));
                                return;
                            }
                            Object value4 = next2.getValue();
                            value4.getClass();
                            renderEffectD = d(h((float) ((Double) value4).doubleValue()), renderEffectD2);
                            break;
                            break;
                        case -905411385:
                            str = str7;
                            str2 = str5;
                            str4 = str6;
                            if (!key3.equals("grayscale")) {
                                zg0.p("Invalid filter name: ".concat(key3));
                                return;
                            }
                            Object value5 = next2.getValue();
                            value5.getClass();
                            renderEffectD = d(f((float) ((Double) value5).doubleValue()), renderEffectD2);
                            break;
                            break;
                        case -566947070:
                            str = str7;
                            str2 = str5;
                            str4 = str6;
                            if (!key3.equals("contrast")) {
                                zg0.p("Invalid filter name: ".concat(key3));
                                return;
                            }
                            Object value6 = next2.getValue();
                            value6.getClass();
                            renderEffectD = d(e((float) ((Double) value6).doubleValue()), renderEffectD2);
                            break;
                            break;
                        case 3027047:
                            str = str7;
                            str2 = str5;
                            str4 = str6;
                            if (!key3.equals("blur")) {
                                zg0.p("Invalid filter name: ".concat(key3));
                                return;
                            }
                            Object value7 = next2.getValue();
                            value7.getClass();
                            float fDoubleValue4 = (float) ((Double) value7).doubleValue();
                            if (fDoubleValue4 > 0.5d) {
                                float fU = jr0.U(fDoubleValue4);
                                float f = fU > 0.5f ? (fU - 0.5f) / 0.57735f : 0.0f;
                                renderEffectD = renderEffectD2 != null ? RenderEffect.createBlurEffect(f, f, renderEffectD2, Shader.TileMode.DECAL) : RenderEffect.createBlurEffect(f, f, Shader.TileMode.DECAL);
                            } else {
                                renderEffectD = null;
                            }
                            break;
                            break;
                        case 109324790:
                            str = str7;
                            str2 = str5;
                            str4 = str6;
                            if (!key3.equals("sepia")) {
                                zg0.p("Invalid filter name: ".concat(key3));
                                return;
                            }
                            Object value8 = next2.getValue();
                            value8.getClass();
                            renderEffectD = d(i((float) ((Double) value8).doubleValue()), renderEffectD2);
                            break;
                            break;
                        case 648162385:
                            str = str7;
                            str2 = str5;
                            str4 = str6;
                            if (!key3.equals("brightness")) {
                                zg0.p("Invalid filter name: ".concat(key3));
                                return;
                            }
                            Object value9 = next2.getValue();
                            value9.getClass();
                            float fDoubleValue5 = (float) ((Double) value9).doubleValue();
                            ColorMatrix colorMatrix5 = new ColorMatrix();
                            colorMatrix5.setScale(fDoubleValue5, fDoubleValue5, fDoubleValue5, 1.0f);
                            renderEffectD = d(colorMatrix5, renderEffectD2);
                            break;
                            break;
                        case 650888307:
                            str = str7;
                            str2 = str5;
                            str4 = str6;
                            if (!key3.equals("hueRotate")) {
                                zg0.p("Invalid filter name: ".concat(key3));
                                return;
                            }
                            Object value10 = next2.getValue();
                            value10.getClass();
                            renderEffectD = d(g((float) ((Double) value10).doubleValue()), renderEffectD2);
                            break;
                            break;
                        case 906978543:
                            if (!key3.equals(str7)) {
                                zg0.p("Invalid filter name: ".concat(key3));
                                return;
                            }
                            Object value11 = next2.getValue();
                            value11.getClass();
                            ReadableMap readableMap = (ReadableMap) value11;
                            str = str7;
                            float fU2 = jr0.U((float) readableMap.getDouble("offsetX"));
                            String str8 = str5;
                            str4 = str6;
                            float fU3 = jr0.U((float) readableMap.getDouble("offsetY"));
                            int i9 = readableMap.hasKey(TtmlNode.ATTR_TTS_COLOR) ? readableMap.getInt(TtmlNode.ATTR_TTS_COLOR) : -16777216;
                            if (readableMap.hasKey("standardDeviation")) {
                                str2 = str8;
                                float fU4 = jr0.U((float) readableMap.getDouble("standardDeviation"));
                                float f2 = fU4 > 0.5f ? (fU4 - 0.5f) / 0.57735f : 0.0f;
                                if (renderEffectD2 == null) {
                                    renderEffectCreateOffsetEffect = RenderEffect.createOffsetEffect(0.0f, 0.0f);
                                    renderEffectCreateOffsetEffect.getClass();
                                    renderEffectCreateOffsetEffect2 = RenderEffect.createOffsetEffect(fU2, fU3);
                                    renderEffectCreateOffsetEffect2.getClass();
                                } else {
                                    renderEffectCreateOffsetEffect = RenderEffect.createOffsetEffect(0.0f, 0.0f, renderEffectD2);
                                    renderEffectCreateOffsetEffect.getClass();
                                    renderEffectCreateOffsetEffect2 = RenderEffect.createOffsetEffect(fU2, fU3, renderEffectD2);
                                    renderEffectCreateOffsetEffect2.getClass();
                                }
                                RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new BlendModeColorFilter(i9, BlendMode.SRC_IN), renderEffectCreateOffsetEffect2);
                                renderEffectCreateColorFilterEffect.getClass();
                                RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(f2, f2, renderEffectCreateColorFilterEffect, Shader.TileMode.DECAL);
                                renderEffectCreateBlurEffect.getClass();
                                renderEffectD = RenderEffect.createBlendModeEffect(renderEffectCreateBlurEffect, renderEffectCreateOffsetEffect, BlendMode.SRC_OVER);
                                renderEffectD.getClass();
                            } else {
                                str2 = str8;
                            }
                            if (renderEffectD2 == null) {
                                renderEffectCreateOffsetEffect = RenderEffect.createOffsetEffect(0.0f, 0.0f);
                                renderEffectCreateOffsetEffect.getClass();
                                renderEffectCreateOffsetEffect2 = RenderEffect.createOffsetEffect(fU2, fU3);
                                renderEffectCreateOffsetEffect2.getClass();
                            } else {
                                renderEffectCreateOffsetEffect = RenderEffect.createOffsetEffect(0.0f, 0.0f, renderEffectD2);
                                renderEffectCreateOffsetEffect.getClass();
                                renderEffectCreateOffsetEffect2 = RenderEffect.createOffsetEffect(fU2, fU3, renderEffectD2);
                                renderEffectCreateOffsetEffect2.getClass();
                            }
                            RenderEffect renderEffectCreateColorFilterEffect2 = RenderEffect.createColorFilterEffect(new BlendModeColorFilter(i9, BlendMode.SRC_IN), renderEffectCreateOffsetEffect2);
                            renderEffectCreateColorFilterEffect2.getClass();
                            RenderEffect renderEffectCreateBlurEffect2 = RenderEffect.createBlurEffect(f2, f2, renderEffectCreateColorFilterEffect2, Shader.TileMode.DECAL);
                            renderEffectCreateBlurEffect2.getClass();
                            renderEffectD = RenderEffect.createBlendModeEffect(renderEffectCreateBlurEffect2, renderEffectCreateOffsetEffect, BlendMode.SRC_OVER);
                            renderEffectD.getClass();
                            break;
                            break;
                        default:
                            zg0.p("Invalid filter name: ".concat(key3));
                            return;
                    }
                    renderEffectD2 = renderEffectD;
                    str3 = str4;
                    i6 = i8 + 1;
                    str6 = str3;
                    size3 = i7;
                    str7 = str;
                    str5 = str2;
                    readableArray2 = readableArray;
                }
                view.setRenderEffect(renderEffectD2);
            }
            paint = null;
        } else {
            paint = null;
        }
        if (paint == null) {
            view.setLayerType((bool == null || !bool.booleanValue()) ? 0 : 2, null);
        } else {
            view.setLayerType(2, paint);
        }
    }

    public static int[] c(NetworkRequest networkRequest) {
        networkRequest.getClass();
        int[] capabilities = networkRequest.getCapabilities();
        capabilities.getClass();
        return capabilities;
    }

    public static RenderEffect d(ColorMatrix colorMatrix, RenderEffect renderEffect) {
        if (renderEffect == null) {
            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix));
            renderEffectCreateColorFilterEffect.getClass();
            return renderEffectCreateColorFilterEffect;
        }
        RenderEffect renderEffectCreateColorFilterEffect2 = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix), renderEffect);
        renderEffectCreateColorFilterEffect2.getClass();
        return renderEffectCreateColorFilterEffect2;
    }

    public static ColorMatrix e(float f) {
        float f2 = ((-(f / 2.0f)) + 0.5f) * 255.0f;
        return new ColorMatrix(new float[]{f, 0.0f, 0.0f, 0.0f, f2, 0.0f, f, 0.0f, 0.0f, f2, 0.0f, 0.0f, f, 0.0f, f2, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static ColorMatrix f(float f) {
        float f2 = 1.0f - f;
        float f3 = 0.7152f - (f2 * 0.7152f);
        float f4 = 0.0722f - (f2 * 0.0722f);
        float f5 = 0.2126f - (f2 * 0.2126f);
        return new ColorMatrix(new float[]{(0.7874f * f2) + 0.2126f, f3, f4, 0.0f, 0.0f, f5, (0.2848f * f2) + 0.7152f, f4, 0.0f, 0.0f, f5, f3, (f2 * 0.9278f) + 0.0722f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static ColorMatrix g(float f) {
        double radians = Math.toRadians(f);
        float fCos = (float) Math.cos(radians);
        float fSin = (float) Math.sin(radians);
        float f2 = 0.715f - (fCos * 0.715f);
        float f3 = fSin * 0.715f;
        float f4 = 0.072f - (fCos * 0.072f);
        float f5 = 0.213f - (fCos * 0.213f);
        return new ColorMatrix(new float[]{((fCos * 0.787f) + 0.213f) - (fSin * 0.213f), f2 - f3, (fSin * 0.928f) + f4, 0.0f, 0.0f, (0.143f * fSin) + f5, (0.14f * fSin) + (0.285f * fCos) + 0.715f, f4 - (0.283f * fSin), 0.0f, 0.0f, f5 - (0.787f * fSin), f2 + f3, (fSin * 0.072f) + (fCos * 0.928f) + 0.072f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static ColorMatrix h(float f) {
        float f2 = 1.0f - (2.0f * f);
        float f3 = f * 255.0f;
        return new ColorMatrix(new float[]{f2, 0.0f, 0.0f, 0.0f, f3, 0.0f, f2, 0.0f, 0.0f, f3, 0.0f, 0.0f, f2, 0.0f, f3, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static ColorMatrix i(float f) {
        float f2 = 1.0f - f;
        return new ColorMatrix(new float[]{(0.607f * f2) + 0.393f, 0.769f - (f2 * 0.769f), 0.189f - (f2 * 0.189f), 0.0f, 0.0f, 0.349f - (f2 * 0.349f), (0.314f * f2) + 0.686f, 0.168f - (f2 * 0.168f), 0.0f, 0.0f, 0.272f - (f2 * 0.272f), 0.534f - (f2 * 0.534f), (f2 * 0.869f) + 0.131f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static void j(Context context, a17 a17Var) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            telephonyManager.getClass();
            y07 y07Var = new y07(a17Var, 0);
            telephonyManager.registerTelephonyCallback((Executor) a17Var.c, y07Var);
            telephonyManager.unregisterTelephonyCallback(y07Var);
        } catch (RuntimeException unused) {
            a17Var.n(5);
        }
    }

    public static void k(Context context, b17 b17Var) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            telephonyManager.getClass();
            y07 y07Var = new y07(b17Var, 1);
            telephonyManager.registerTelephonyCallback(context.getMainExecutor(), y07Var);
            telephonyManager.unregisterTelephonyCallback(y07Var);
        } catch (RuntimeException unused) {
            b17.a(5, b17Var);
        }
    }

    public static z20 l(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z) {
        int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        if (playbackOffloadSupport == 0) {
            return z20.d;
        }
        y20 y20Var = new y20();
        boolean z2 = jya.a > 32 && playbackOffloadSupport == 2;
        y20Var.a = true;
        y20Var.b = z2;
        y20Var.c = z;
        return y20Var.a();
    }

    public static int m(JobParameters jobParameters) {
        int stopReason = jobParameters.getStopReason();
        String str = SystemJobService.e;
        switch (stopReason) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return stopReason;
            default:
                return -512;
        }
    }

    public static Typeface n(Configuration configuration, Typeface typeface) {
        int i2;
        if (Build.VERSION.SDK_INT < 31 || (i2 = configuration.fontWeightAdjustment) == Integer.MAX_VALUE || i2 == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, w34.o(typeface.getWeight() + configuration.fontWeightAdjustment, 1, 1000), typeface.isItalic());
    }

    public static void o(AudioTrack audioTrack, zx7 zx7Var) {
        LogSessionId logSessionIdA = zx7Var.a();
        if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        audioTrack.setLogSessionId(logSessionIdA);
    }

    public static void p(p52 p52Var, zx7 zx7Var) {
        LogSessionId logSessionIdA = zx7Var.a();
        if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        ((MediaFormat) p52Var.a).setString("log-session-id", logSessionIdA.getStringId());
    }

    public static int[] q(NetworkRequest networkRequest) {
        networkRequest.getClass();
        int[] transportTypes = networkRequest.getTransportTypes();
        transportTypes.getClass();
        return transportTypes;
    }
}
