package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.util.Patterns;
import android.view.Surface;
import com.bumptech.glide.a;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.appevents.iap.j;
import com.facebook.soloader.b0;
import com.facebook.soloader.u;
import com.facebook.soloader.v;
import com.google.android.gms.internal.measurement.zznu;
import com.google.android.gms.internal.measurement.zzoy;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.config.ExtrasKt;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.b;
import kotlin.coroutines.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class mk3 implements nza, SuccessContinuation, oe0, sa1, x35, g34, ov8, g, pb6, yo8, ycc {
    public static Map c;
    public static Map d;
    public static Map e;
    public static JSONObject f;
    public static boolean g;
    public final /* synthetic */ int a;
    public static final mk3 b = new mk3(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final uj0 f3646h = new uj0(-1.0f, -1.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final uj0 f3647i = new uj0(0.0f, -1.0f);
    public static final uj0 j = new uj0(1.0f, -1.0f);
    public static final uj0 k = new uj0(-1.0f, 0.0f);
    public static final uj0 l = new uj0(0.0f, 0.0f);
    public static final uj0 m = new uj0(1.0f, 0.0f);
    public static final uj0 n = new uj0(-1.0f, 1.0f);
    public static final uj0 o = new uj0(0.0f, 1.0f);
    public static final uj0 p = new uj0(1.0f, 1.0f);
    public static final tj0 q = new tj0(-1.0f);
    public static final tj0 r = new tj0(0.0f);
    public static final sj0 s = new sj0(-1.0f);
    public static final sj0 t = new sj0(0.0f);
    public static final mk3 u = new mk3(2);
    public static final mk3 v = new mk3(3);
    public static final /* synthetic */ mk3 w = new mk3(4);

    public /* synthetic */ mk3(int i2) {
        this.a = i2;
    }

    public static MediaCodec h(p52 p52Var) throws IOException {
        String str = ((yb6) p52Var.c).a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return mediaCodecCreateByCodecName;
    }

    public static j j() {
        Class<?> clsA = InAppPurchaseUtils.a("com.android.billingclient.api.SkuDetailsParams");
        Class<?> clsA2 = InAppPurchaseUtils.a("com.android.billingclient.api.SkuDetailsParams$Builder");
        if (clsA == null || clsA2 == null) {
            return null;
        }
        Method methodD = InAppPurchaseUtils.d(clsA, "newBuilder", new Class[0]);
        Method methodD2 = InAppPurchaseUtils.d(clsA2, "setType", String.class);
        Method methodD3 = InAppPurchaseUtils.d(clsA2, "setSkusList", List.class);
        Method methodD4 = InAppPurchaseUtils.d(clsA2, "build", new Class[0]);
        if (methodD == null || methodD2 == null || methodD3 == null || methodD4 == null) {
            return null;
        }
        j jVar = new j(clsA, clsA2, methodD, methodD2, methodD3, methodD4);
        if (!st1.a.contains(j.class)) {
            try {
                j.f894h = jVar;
            } catch (Throwable th) {
                st1.a(j.class, th);
            }
        }
        if (st1.a.contains(j.class)) {
            return null;
        }
        try {
            return j.f894h;
        } catch (Throwable th2) {
            st1.a(j.class, th2);
            return null;
        }
    }

    public static final float[] l(String str, JSONObject jSONObject) {
        if (!st1.a.contains(mk3.class)) {
            try {
                str.getClass();
                if (g) {
                    float[] fArr = new float[30];
                    for (int i2 = 0; i2 < 30; i2++) {
                        fArr[i2] = 0.0f;
                    }
                    try {
                        String lowerCase = str.toLowerCase();
                        lowerCase.getClass();
                        JSONObject jSONObject2 = new JSONObject(jSONObject.optJSONObject(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW).toString());
                        String strOptString = jSONObject.optString("screenname");
                        JSONArray jSONArray = new JSONArray();
                        mk3 mk3Var = b;
                        mk3Var.t(jSONArray, jSONObject2);
                        mk3Var.w(fArr, mk3Var.s(jSONObject2));
                        JSONObject jSONObjectM = mk3Var.m(jSONObject2);
                        if (jSONObjectM != null) {
                            strOptString.getClass();
                            String string = jSONObject2.toString();
                            string.getClass();
                            mk3Var.w(fArr, mk3Var.r(jSONObjectM, jSONArray, strOptString, string, lowerCase));
                            return fArr;
                        }
                    } catch (JSONException unused) {
                    }
                }
            } catch (Throwable th) {
                st1.a(mk3.class, th);
                return null;
            }
        }
        return null;
    }

    public static final String n(String str, String str2, String str3) {
        if (st1.a.contains(mk3.class)) {
            return null;
        }
        try {
            str.getClass();
            str2.getClass();
            str3.getClass();
            String lowerCase = (str3 + " | " + str2 + ", " + str).toLowerCase();
            lowerCase.getClass();
            return lowerCase;
        } catch (Throwable th) {
            st1.a(mk3.class, th);
            return null;
        }
    }

    public static final void o(File file) {
        if (st1.a.contains(mk3.class)) {
            return;
        }
        try {
            try {
                f = new JSONObject();
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                f = new JSONObject(new String(bArr, Charsets.UTF_8));
                c = b.h(new Pair("ENGLISH", "1"), new Pair("GERMAN", "2"), new Pair("SPANISH", ExtrasKt.KISS_TYPE_COMIC_STR), new Pair("JAPANESE", "4"));
                d = b.h(new Pair("VIEW_CONTENT", MBridgeConstans.ENDCARD_URL_TYPE_PL), new Pair("SEARCH", "1"), new Pair("ADD_TO_CART", "2"), new Pair("ADD_TO_WISHLIST", ExtrasKt.KISS_TYPE_COMIC_STR), new Pair("INITIATE_CHECKOUT", "4"), new Pair("ADD_PAYMENT_INFO", "5"), new Pair("PURCHASE", "6"), new Pair("LEAD", "7"), new Pair("COMPLETE_REGISTRATION", "8"));
                e = b.h(new Pair("BUTTON_TEXT", "1"), new Pair("PAGE_TITLE", "2"), new Pair("RESOLVED_DOCUMENT_LINK", ExtrasKt.KISS_TYPE_COMIC_STR), new Pair("BUTTON_ID", "4"));
                g = true;
            } catch (Throwable th) {
                st1.a(mk3.class, th);
            }
        } catch (Exception unused) {
        }
    }

    public static final boolean p() {
        if (st1.a.contains(mk3.class)) {
            return false;
        }
        try {
            return g;
        } catch (Throwable th) {
            st1.a(mk3.class, th);
            return false;
        }
    }

    @Override // defpackage.oe0
    public hm5 a() {
        throw new IllegalStateException("not implemented");
    }

    @Override // defpackage.oe0
    public float b() {
        return 0.0f;
    }

    @Override // defpackage.yo8
    public boolean c(UnsatisfiedLinkError unsatisfiedLinkError, u[] uVarArr) {
        for (u uVar : uVarArr) {
            if (uVar instanceof b0) {
                b0 b0Var = (b0) uVar;
                Log.e("SoLoader", "Waiting on SoSource ".concat(uVar.b()));
                File file = b0Var.a;
                try {
                    v.d(file, new File(file, "dso_lock")).close();
                } catch (Exception e2) {
                    Log.e("fb-UnpackingSoSource", "Encountered exception during wait for unpacking trying to acquire file lock for " + b0Var.getClass().getName() + " (" + file + "): ", e2);
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    @Override // defpackage.pb6
    public rb6 d(p52 p52Var) throws Throwable {
        MediaCodec mediaCodecH = null;
        try {
            mediaCodecH = h(p52Var);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) p52Var.d;
            mediaCodecH.configure((MediaFormat) p52Var.a, surface, (MediaCrypto) p52Var.e, (surface == null && ((yb6) p52Var.c).f4618h && jya.a >= 35) ? 8 : 0);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodecH.start();
            Trace.endSection();
            return new e4a(mediaCodecH, (x26) p52Var.f);
        } catch (IOException e2) {
            e = e2;
            if (mediaCodecH != null) {
                mediaCodecH.release();
            }
            throw e;
        } catch (RuntimeException e3) {
            e = e3;
            if (mediaCodecH != null) {
                mediaCodecH.release();
            }
            throw e;
        }
    }

    @Override // defpackage.oe0
    public boolean e(float f2) {
        throw new IllegalStateException("not implemented");
    }

    @Override // defpackage.oe0
    public boolean f(float f2) {
        return false;
    }

    @Override // defpackage.oe0
    public float g() {
        return 1.0f;
    }

    @Override // defpackage.ov8
    public mv8 i(a aVar, pr5 pr5Var, qv8 qv8Var, Context context) {
        return new p94(aVar, pr5Var, qv8Var, context);
    }

    @Override // defpackage.oe0
    public boolean isEmpty() {
        return true;
    }

    @Override // defpackage.nza
    public Object k(com.airbnb.lottie.parser.moshi.a aVar, float f2) {
        return Integer.valueOf(Math.round(uk5.d(aVar) * f2));
    }

    public JSONObject m(JSONObject jSONObject) {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            if (jSONObject.optBoolean("is_interacted")) {
                return jSONObject;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                jSONObject2.getClass();
                JSONObject jSONObjectM = m(jSONObject2);
                if (jSONObjectM != null) {
                    return jSONObjectM;
                }
            }
        } catch (JSONException unused) {
        } catch (Throwable th) {
            st1.a(this, th);
        }
        return null;
    }

    public boolean q(String[] strArr, String[] strArr2) {
        if (!st1.a.contains(this)) {
            try {
                for (String str : strArr) {
                    for (String str2 : strArr2) {
                        if (StringsKt.M(str2, str, false)) {
                            return true;
                        }
                    }
                }
            } catch (Throwable th) {
                st1.a(this, th);
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:58:0x0104  */
    /* JADX WARN: Code duplicated, block: B:59:0x0106  */
    /* JADX WARN: Code duplicated, block: B:62:0x0113  */
    /* JADX WARN: Code duplicated, block: B:63:0x0115  */
    /* JADX WARN: Code duplicated, block: B:66:0x0120  */
    /* JADX WARN: Code duplicated, block: B:67:0x0122  */
    /* JADX WARN: Code duplicated, block: B:70:0x012d  */
    /* JADX WARN: Code duplicated, block: B:71:0x012f  */
    /* JADX WARN: Code duplicated, block: B:74:0x013c  */
    /* JADX WARN: Code duplicated, block: B:75:0x013e  */
    /* JADX WARN: Code duplicated, block: B:78:0x014b  */
    /* JADX WARN: Code duplicated, block: B:79:0x014d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0158  */
    /* JADX WARN: Code duplicated, block: B:83:0x015a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0165  */
    public float[] r(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, String str3) {
        float[] fArr;
        String str4;
        String string;
        String string2;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float[] fArr2 = null;
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            float[] fArr3 = new float[30];
            int i2 = 0;
            while (true) {
                if (i2 >= 30) {
                    break;
                }
                fArr3[i2] = 0.0f;
                i2++;
                st1.a(this, th);
                return fArr;
            }
            int length = jSONArray.length();
            boolean z = true;
            fArr3[3] = length > 1 ? length - 1.0f : 0.0f;
            try {
                int length2 = jSONArray.length();
                int i3 = 0;
                while (i3 < length2) {
                    fArr = fArr2;
                    try {
                        try {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                            jSONObject2.getClass();
                            boolean z2 = z;
                            if (!st1.a.contains(this)) {
                                try {
                                    if (((jSONObject2.optInt("classtypebitmask") & 1) << 5) > 0) {
                                        fArr3[9] = fArr3[9] + 1.0f;
                                    }
                                } catch (Throwable th) {
                                    st1.a(this, th);
                                }
                            }
                            i3++;
                            fArr2 = fArr;
                            z = z2;
                        } catch (JSONException unused) {
                            fArr3[13] = -1.0f;
                            fArr3[14] = -1.0f;
                            str4 = str + '|' + str3;
                            StringBuilder sb = new StringBuilder();
                            StringBuilder sb2 = new StringBuilder();
                            x(jSONObject, sb2, sb);
                            string = sb.toString();
                            string2 = sb2.toString();
                            if (v("COMPLETE_REGISTRATION", "BUTTON_TEXT", string2)) {
                                f2 = 1.0f;
                            } else {
                                f2 = 0.0f;
                            }
                            fArr3[15] = f2;
                            if (v("COMPLETE_REGISTRATION", "PAGE_TITLE", str4)) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            fArr3[16] = f3;
                            if (v("COMPLETE_REGISTRATION", "BUTTON_ID", string)) {
                                f4 = 1.0f;
                            } else {
                                f4 = 0.0f;
                            }
                            fArr3[17] = f4;
                            if (StringsKt.M(str2, "password", false)) {
                                f5 = 1.0f;
                            } else {
                                f5 = 0.0f;
                            }
                            fArr3[18] = f5;
                            if (u("(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)", str2)) {
                                f6 = 1.0f;
                            } else {
                                f6 = 0.0f;
                            }
                            fArr3[19] = f6;
                            if (u("(?i)(sign in)|login|signIn", str2)) {
                                f7 = 1.0f;
                            } else {
                                f7 = 0.0f;
                            }
                            fArr3[20] = f7;
                            if (u("(?i)(sign.*(up|now)|registration|register|(create|apply).*(profile|account)|open.*account|account.*(open|creation|application)|enroll|join.*now)", str2)) {
                                f8 = 1.0f;
                            } else {
                                f8 = 0.0f;
                            }
                            fArr3[21] = f8;
                            if (v("PURCHASE", "BUTTON_TEXT", string2)) {
                                f9 = 1.0f;
                            } else {
                                f9 = 0.0f;
                            }
                            fArr3[22] = f9;
                            if (v("PURCHASE", "PAGE_TITLE", str4)) {
                                f10 = 1.0f;
                            } else {
                                f10 = 0.0f;
                            }
                            fArr3[24] = f10;
                            if (u("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart", string2)) {
                                f11 = 1.0f;
                            } else {
                                f11 = 0.0f;
                            }
                            fArr3[25] = f11;
                            if (u("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart|shop|buy", str4)) {
                                f12 = 1.0f;
                            } else {
                                f12 = 0.0f;
                            }
                            fArr3[27] = f12;
                            if (v("LEAD", "BUTTON_TEXT", string2)) {
                                f13 = 1.0f;
                            } else {
                                f13 = 0.0f;
                            }
                            fArr3[28] = f13;
                            fArr3[29] = v("LEAD", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
                            return fArr3;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            } catch (JSONException unused2) {
            }
            fArr = fArr2;
            fArr3[13] = -1.0f;
            fArr3[14] = -1.0f;
            str4 = str + '|' + str3;
            StringBuilder sb3 = new StringBuilder();
            StringBuilder sb4 = new StringBuilder();
            x(jSONObject, sb4, sb3);
            string = sb3.toString();
            string2 = sb4.toString();
            if (v("COMPLETE_REGISTRATION", "BUTTON_TEXT", string2)) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            fArr3[15] = f2;
            if (v("COMPLETE_REGISTRATION", "PAGE_TITLE", str4)) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            fArr3[16] = f3;
            if (v("COMPLETE_REGISTRATION", "BUTTON_ID", string)) {
                f4 = 1.0f;
            } else {
                f4 = 0.0f;
            }
            fArr3[17] = f4;
            if (StringsKt.M(str2, "password", false)) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            fArr3[18] = f5;
            if (u("(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)", str2)) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            fArr3[19] = f6;
            if (u("(?i)(sign in)|login|signIn", str2)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            fArr3[20] = f7;
            if (u("(?i)(sign.*(up|now)|registration|register|(create|apply).*(profile|account)|open.*account|account.*(open|creation|application)|enroll|join.*now)", str2)) {
                f8 = 1.0f;
            } else {
                f8 = 0.0f;
            }
            fArr3[21] = f8;
            if (v("PURCHASE", "BUTTON_TEXT", string2)) {
                f9 = 1.0f;
            } else {
                f9 = 0.0f;
            }
            fArr3[22] = f9;
            if (v("PURCHASE", "PAGE_TITLE", str4)) {
                f10 = 1.0f;
            } else {
                f10 = 0.0f;
            }
            fArr3[24] = f10;
            if (u("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart", string2)) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            fArr3[25] = f11;
            if (u("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart|shop|buy", str4)) {
                f12 = 1.0f;
            } else {
                f12 = 0.0f;
            }
            fArr3[27] = f12;
            if (v("LEAD", "BUTTON_TEXT", string2)) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            fArr3[28] = f13;
            fArr3[29] = v("LEAD", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
            return fArr3;
        } catch (Throwable th3) {
            th = th3;
            fArr = null;
        }
    }

    public float[] s(JSONObject jSONObject) {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i2 = 0; i2 < 30; i2++) {
                fArr[i2] = 0.0f;
            }
            String strOptString = jSONObject.optString("text");
            strOptString.getClass();
            String lowerCase = strOptString.toLowerCase();
            lowerCase.getClass();
            String strOptString2 = jSONObject.optString("hint");
            strOptString2.getClass();
            String lowerCase2 = strOptString2.toLowerCase();
            lowerCase2.getClass();
            String strOptString3 = jSONObject.optString("classname");
            strOptString3.getClass();
            String lowerCase3 = strOptString3.toLowerCase();
            lowerCase3.getClass();
            int iOptInt = jSONObject.optInt("inputtype", -1);
            String[] strArr = {lowerCase, lowerCase2};
            if (q(new String[]{"$", "amount", "price", "total"}, strArr)) {
                fArr[0] = fArr[0] + 1.0f;
            }
            if (q(new String[]{"password", "pwd"}, strArr)) {
                fArr[1] = fArr[1] + 1.0f;
            }
            if (q(new String[]{"tel", "phone"}, strArr)) {
                fArr[2] = fArr[2] + 1.0f;
            }
            if (q(new String[]{"search"}, strArr)) {
                fArr[4] = fArr[4] + 1.0f;
            }
            if (iOptInt >= 0) {
                fArr[5] = fArr[5] + 1.0f;
            }
            if (iOptInt == 2 || iOptInt == 3) {
                fArr[6] = fArr[6] + 1.0f;
            }
            if (iOptInt == 32 || Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                fArr[7] = fArr[7] + 1.0f;
            }
            if (StringsKt.M(lowerCase3, "checkbox", false)) {
                fArr[8] = fArr[8] + 1.0f;
            }
            if (q(new String[]{CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, "confirm", "done", "submit"}, new String[]{lowerCase})) {
                fArr[10] = fArr[10] + 1.0f;
            }
            if (StringsKt.M(lowerCase3, "radio", false) && StringsKt.M(lowerCase3, "button", false)) {
                fArr[12] = fArr[12] + 1.0f;
            }
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
                int length = jSONArrayOptJSONArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i3);
                    jSONObject2.getClass();
                    w(fArr, s(jSONObject2));
                }
            } catch (JSONException unused) {
            }
            return fArr;
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }

    public boolean t(JSONArray jSONArray, JSONObject jSONObject) {
        boolean z;
        if (!st1.a.contains(this)) {
            try {
                if (jSONObject.optBoolean("is_interacted")) {
                    return true;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
                int length = jSONArrayOptJSONArray.length();
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = false;
                        break;
                    }
                    if (jSONArrayOptJSONArray.getJSONObject(i2).optBoolean("is_interacted")) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                boolean z2 = z;
                JSONArray jSONArray2 = new JSONArray();
                if (z) {
                    int length2 = jSONArrayOptJSONArray.length();
                    for (int i3 = 0; i3 < length2; i3++) {
                        jSONArray.put(jSONArrayOptJSONArray.getJSONObject(i3));
                    }
                    return z2;
                }
                int length3 = jSONArrayOptJSONArray.length();
                for (int i4 = 0; i4 < length3; i4++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i4);
                    jSONObject2.getClass();
                    if (t(jSONArray, jSONObject2)) {
                        jSONArray2.put(jSONObject2);
                        z2 = true;
                    }
                }
                jSONObject.put("childviews", jSONArray2);
                return z2;
            } catch (JSONException unused) {
            } catch (Throwable th) {
                st1.a(this, th);
            }
        }
        return false;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i2 = n19.f3692h;
        return (bundle == null || !bundle.containsKey("google.messenger")) ? Tasks.forResult(bundle) : Tasks.forResult(null);
    }

    public boolean u(String str, String str2) {
        if (st1.a.contains(this)) {
            return false;
        }
        try {
            return Pattern.compile(str).matcher(str2).find();
        } catch (Throwable th) {
            st1.a(this, th);
            return false;
        }
    }

    public boolean v(String str, String str2, String str3) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (!st1.a.contains(this)) {
            try {
                JSONObject jSONObject = f;
                String strOptString = null;
                if (jSONObject == null) {
                    Intrinsics.h("rules");
                    throw null;
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("rulesForLanguage");
                if (jSONObjectOptJSONObject3 != null) {
                    Map map = c;
                    if (map == null) {
                        Intrinsics.h("languageInfo");
                        throw null;
                    }
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject((String) map.get("ENGLISH"));
                    if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("rulesForEvent")) != null) {
                        Map map2 = d;
                        if (map2 == null) {
                            Intrinsics.h("eventInfo");
                            throw null;
                        }
                        JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject.optJSONObject((String) map2.get(str));
                        if (jSONObjectOptJSONObject5 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject5.optJSONObject("positiveRules")) != null) {
                            Map map3 = e;
                            if (map3 == null) {
                                Intrinsics.h("textTypeInfo");
                                throw null;
                            }
                            strOptString = jSONObjectOptJSONObject2.optString((String) map3.get(str2));
                        }
                    }
                }
                if (strOptString != null) {
                    return u(strOptString, str3);
                }
            } catch (Throwable th) {
                st1.a(this, th);
                return false;
            }
        }
        return false;
    }

    public void w(float[] fArr, float[] fArr2) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            int length = fArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                fArr[i2] = fArr[i2] + fArr2[i2];
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public void x(JSONObject jSONObject, StringBuilder sb, StringBuilder sb2) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            String strOptString = jSONObject.optString("text", "");
            strOptString.getClass();
            String lowerCase = strOptString.toLowerCase();
            lowerCase.getClass();
            String strOptString2 = jSONObject.optString("hint", "");
            strOptString2.getClass();
            String lowerCase2 = strOptString2.toLowerCase();
            lowerCase2.getClass();
            if (lowerCase.length() > 0) {
                sb.append(lowerCase);
                sb.append(" ");
            }
            if (lowerCase2.length() > 0) {
                sb2.append(lowerCase2);
                sb2.append(" ");
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                try {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                    jSONObject2.getClass();
                    x(jSONObject2, sb, sb2);
                } catch (JSONException unused) {
                }
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return Boolean.valueOf(zzoy.zze());
            case 20:
                return Long.valueOf(zznu.zzb());
            case 21:
                return Long.valueOf(zznu.zzd());
            case 22:
                return zznu.zzbb();
            default:
                return Integer.valueOf((int) zznu.zzax());
        }
    }
}
