package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import com.applovin.mediation.MaxAdFormat;
import com.bytedance.sdk.component.adexpress.dynamic.dj.fby;
import com.google.ads.interactivemedia.v3.internal.zzabz;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.internal.ads.zzear;
import com.google.android.gms.internal.ads.zzeh;
import com.google.android.gms.internal.pal.zzach;
import com.google.android.gms.internal.play_billing.zzfc;
import com.google.android.gms.measurement.internal.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class k5c {
    public static int A(int i2, int i3, int i4) {
        return zzach.zzA(i2) + i3 + i4;
    }

    public static int B(int i2, int i3, int i4, int i5) {
        return ((i2 + i3) - i4) + i5;
    }

    public static int C(int i2, int i3, int i4) {
        return zzfc.zzy(i2) + i3 + i4;
    }

    public static int D(int i2, int i3, int i4, int i5) {
        return zzfc.zzy(i2) + i3 + i4 + i5;
    }

    public static int a(int i2, int i3, int i4) {
        return zzabz.zzv(i2) + i3 + i4;
    }

    public static int b(int i2, int i3, int i4, int i5) {
        return ((i2 * i3) + i4) * i5;
    }

    public static int c(int i2, int i3, int i4, int i5, int i6) {
        return Math.max(((i2 * i3) / i4) + i5, i6);
    }

    public static int d(int i2, String str) {
        return String.valueOf(str).length() + i2;
    }

    public static lp4 e(Parcel parcel) {
        lp4 lp4VarF = vb7.F(parcel.readStrongBinder());
        parcel.recycle();
        return lp4VarF;
    }

    public static Bundle f(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(str, str2);
        return bundle;
    }

    public static String g(int i2, int i3, String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
        sb.append(i3);
        return sb.toString();
    }

    public static String h(int i2, String str, String str2, String str3, String str4) {
        return str + str2 + str3 + i2 + str4;
    }

    public static String i(long j, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(j);
        return sb.toString();
    }

    public static /* synthetic */ String j(ArrayList arrayList) {
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            while (true) {
                sb.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb.append((CharSequence) ".");
            }
        }
        return sb.toString();
    }

    public static /* synthetic */ String k(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            while (true) {
                sb.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb.append((CharSequence) ".");
            }
        }
        return sb.toString();
    }

    public static /* synthetic */ String l(CharSequence[] charSequenceArr) {
        StringBuilder sb = new StringBuilder();
        if (charSequenceArr.length > 0) {
            sb.append(charSequenceArr[0]);
            for (int i2 = 1; i2 < charSequenceArr.length; i2++) {
                sb.append((CharSequence) ".");
                sb.append(charSequenceArr[i2]);
            }
        }
        return sb.toString();
    }

    public static HashMap m(String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        map.put(str, str2);
        map.put(str3, str4);
        return map;
    }

    public static void n(int i2, int i3, String str, String str2) {
        StringBuilder sb = new StringBuilder(i2);
        sb.append(str);
        sb.append(i3);
        zzeh.zzc(str2, sb.toString());
    }

    public static void o(int i2, SpannableStringBuilder spannableStringBuilder, int i3, int i4, int i5) {
        spannableStringBuilder.setSpan(new StyleSpan(i2), i3, i4, i5);
    }

    public static void p(int i2, HashMap map, String str, int i3, String str2) {
        map.put(str, Integer.valueOf(i2));
        map.put(str2, Integer.valueOf(i3));
    }

    public static void q(MaxAdFormat maxAdFormat, StringBuilder sb, String str) {
        sb.append(maxAdFormat.getLabel());
        sb.append(str);
    }

    public static void r(b bVar) {
        bVar.zzl().I();
        bVar.f0();
    }

    public static void s(String str, zzear zzearVar) {
        zzearVar.zzf(str, zzt.zzk().currentTimeMillis());
    }

    public static void t(String str, String str2, String str3) {
        zzeh.zzc(str3, str2.concat(String.valueOf(str)));
    }

    public static void u(StringBuilder sb, Integer num, String str, Integer num2, String str2) {
        sb.append(num);
        sb.append(str);
        sb.append(num2);
        sb.append(str2);
    }

    public static void v(StringBuilder sb, String str, int i2, String str2) {
        sb.append(str);
        sb.append(i2);
        zzeh.zzc(str2, sb.toString());
    }

    public static boolean w(fby fbyVar, String str) {
        return TextUtils.equals(fbyVar.jc().zb(), str);
    }

    public static int x(int i2, int i3, int i4) {
        int i5 = i2 / i3;
        return i5 + i5 + i4;
    }

    public static int y(int i2, int i3, int i4, int i5) {
        return zzach.zzA(i2) + i3 + i4 + i5;
    }

    public static void z(int i2, HashMap map, String str, int i3, String str2) {
        map.put(str, Integer.valueOf(i2));
        map.put(str2, Integer.valueOf(i3));
    }
}
