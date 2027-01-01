package defpackage;

import android.graphics.BitmapFactory;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.g;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class et4 {
    public static Triple a(bt0 bt0Var) {
        bt0Var.getClass();
        if (bt0Var.b <= 0) {
            return new Triple(0, 0, null);
        }
        try {
            bt0 bt0VarClone = bt0Var.clone();
            byte[] byteArray = bt0VarClone.readByteArray(bt0VarClone.b);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
            return new Triple(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight), options.outMimeType);
        } catch (Throwable unused) {
            return new Triple(0, 0, null);
        }
    }

    public static String b(long j) {
        return j < 0 ? "unknown" : String.format(Locale.US, "%.0f", Arrays.copyOf(new Object[]{Float.valueOf(j / 1024.0f)}, 1));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String c(String str) {
        if (str == null || StringsKt.V(str)) {
            return "";
        }
        String string = StringsKt.x0(StringsKt.q0(';', str, str)).toString();
        Locale locale = Locale.US;
        String strJ = yz0.j(locale, string, locale);
        switch (strJ.hashCode()) {
            case -1487394660:
                if (strJ.equals("image/jpeg")) {
                    return "jpg";
                }
                break;
            case -1487018032:
                if (strJ.equals("image/webp")) {
                    return "webp";
                }
                break;
            case -879267568:
                if (strJ.equals("image/gif")) {
                    return "gif";
                }
                break;
            case -879258763:
                if (strJ.equals("image/png")) {
                    return "png";
                }
                break;
        }
        String strA0 = StringsKt.a0(strJ, "image/");
        if (strA0.equals(strJ)) {
            strA0 = null;
        }
        return strA0 == null ? strJ : strA0;
    }

    public static void d(String str, String str2, String str3, long j, long j2, long j3, String str4) {
        String strC = c(str2);
        if (StringsKt.V(strC)) {
            strC = c(str3);
        }
        b(j);
        c cVar = lt8.a;
        String strB = b(j2);
        String strValueOf = String.valueOf(j3);
        g gVar = g.a;
        boolean zBooleanValue = false;
        if (g.T()) {
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            zBooleanValue = g58Var.a("img_compression_switch", false).booleanValue();
        }
        cVar.getClass();
        aa4 aa4Var = tt8.a;
        LinkedHashMap linkedHashMapN = v10.n(TTEDPEventConstants.EDP_EVENT_PROPERTY_SOURCE_URL, str, "image_type", strC);
        linkedHashMapN.put(CampaignEx.JSON_KEY_IMAGE_SIZE, strB);
        linkedHashMapN.put("img_compression", Boolean.valueOf(zBooleanValue));
        linkedHashMapN.put("total_duration", strValueOf);
        linkedHashMapN.put("x_cdn_prov", str4);
        Unit unit = Unit.a;
        aa4Var.m("m_performance_event", "img_load_perf", linkedHashMapN);
    }
}
