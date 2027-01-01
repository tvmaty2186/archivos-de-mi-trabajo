package defpackage;

import android.net.Uri;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class s34 extends mp5 {
    public final Object A;
    public Uri B;
    public ReadableMap C;
    public String E;
    public int G;
    public final t0 z;
    public float D = Float.NaN;
    public float F = Float.NaN;

    static {
        LegacyArchitectureLogLevel.ERROR.getClass();
    }

    public s34(t0 t0Var, Object obj) {
        this.z = t0Var;
        this.A = obj;
    }

    @dk8(name = "headers")
    public final void setHeaders(@Nullable ReadableMap readableMap) {
        this.C = readableMap;
    }

    @Override // defpackage.mp5
    public final void setHeight(Dynamic dynamic) {
        dynamic.getClass();
        if (dynamic.getType() == ReadableType.Number) {
            this.F = (float) dynamic.asDouble();
        } else {
            xi3.o("ReactNative", "Inline images must not have percentage based height");
            this.F = Float.NaN;
        }
    }

    @dk8(name = "resizeMode")
    public final void setResizeMode(@Nullable String str) {
        this.E = str;
    }

    @dk8(name = "src")
    public final void setSource(@Nullable ReadableArray readableArray) {
        String string;
        Uri uri;
        Uri uriBuild = null;
        if (readableArray == null || readableArray.size() == 0 || readableArray.getType(0) != ReadableType.Map) {
            string = null;
        } else {
            ReadableMap map = readableArray.getMap(0);
            if (map == null) {
                j2b.h("Required value was null.");
                return;
            }
            string = map.getString("uri");
        }
        if (string != null) {
            try {
                uri = Uri.parse(string);
                try {
                    if (uri.getScheme() == null) {
                        uri = null;
                    }
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
            }
            if (uri == null) {
                qba qbaVar = this.d;
                yzb.f(qbaVar);
                if (string.length() != 0) {
                    Locale locale = Locale.getDefault();
                    locale.getClass();
                    String lowerCase = string.toLowerCase(locale);
                    lowerCase.getClass();
                    uriBuild = new Uri.Builder().scheme("res").path(String.valueOf(qbaVar.getResources().getIdentifier(d.u(lowerCase, "-", "_", false), "drawable", qbaVar.getPackageName()))).build();
                }
            } else {
                uriBuild = uri;
            }
        }
        if (!Intrinsics.b(uriBuild, this.B)) {
            r();
        }
        this.B = uriBuild;
    }

    @dk8(customType = "Color", name = "tintColor")
    public final void setTintColor(int i2) {
        this.G = i2;
    }

    @Override // defpackage.mp5
    public final void setWidth(Dynamic dynamic) {
        dynamic.getClass();
        if (dynamic.getType() == ReadableType.Number) {
            this.D = (float) dynamic.asDouble();
        } else {
            xi3.o("ReactNative", "Inline images must not have percentage based width");
            this.D = Float.NaN;
        }
    }
}
