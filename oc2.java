package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.applovin.adview.AppLovinAdView;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.google.android.gms.ads.AdSize;
import com.google.firebase.installations.remote.InstallationResponse$ResponseCode;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.PurchaseFailReportInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import com.newleaf.app.android.victor.bean.UserTestGroupInfo;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.TreeSet;
import kotlin.collections.EmptyList;
import kotlin.collections.a;
import kotlin.ranges.IntRange;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class oc2 implements pw, l1a {
    public static oc2 g;
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public oc2(int i2) {
        this.a = i2;
        switch (i2) {
            case 7:
                this.d = new ArrayList();
                this.b = new ym7();
                this.c = new ym7();
                this.e = new ym7();
                this.f = new ym7();
                break;
            default:
                this.b = new Object();
                this.f = new c6(this, 15);
                this.d = new ArrayList();
                this.e = new ArrayList();
                this.c = new Handler(Looper.getMainLooper());
                break;
        }
    }

    public static void f(vl7 vl7Var, double d, double d2, double d3, double d4, double d5, double d6, double d7, boolean z, boolean z2) {
        double d8;
        double d9;
        double d10 = d5;
        double d11 = (d7 / 180.0d) * 3.141592653589793d;
        double dCos = Math.cos(d11);
        double dSin = Math.sin(d11);
        double d12 = ((d2 * dSin) + (d * dCos)) / d10;
        double d13 = ((d2 * dCos) + ((-d) * dSin)) / d6;
        double d14 = ((d4 * dSin) + (d3 * dCos)) / d10;
        double d15 = ((d4 * dCos) + ((-d3) * dSin)) / d6;
        double d16 = d12 - d14;
        double d17 = d13 - d15;
        double d18 = (d12 + d14) / 2.0d;
        double d19 = (d13 + d15) / 2.0d;
        double d20 = (d17 * d17) + (d16 * d16);
        if (d20 == 0.0d) {
            return;
        }
        double d21 = (1.0d / d20) - 0.25d;
        if (d21 < 0.0d) {
            double dSqrt = (float) (Math.sqrt(d20) / 1.99999d);
            f(vl7Var, d, d2, d3, d4, d10 * dSqrt, d6 * dSqrt, d7, z, z2);
            return;
        }
        double dSqrt2 = Math.sqrt(d21);
        double d22 = d16 * dSqrt2;
        double d23 = dSqrt2 * d17;
        if (z == z2) {
            d8 = d18 - d23;
            d9 = d19 + d22;
        } else {
            d8 = d18 + d23;
            d9 = d19 - d22;
        }
        double dAtan2 = Math.atan2(d13 - d9, d12 - d8);
        double dAtan3 = Math.atan2(d15 - d9, d14 - d8) - dAtan2;
        if (z2 != (dAtan3 >= 0.0d)) {
            dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d24 = d8 * d10;
        double d25 = d9 * d6;
        double d26 = (d24 * dCos) - (d25 * dSin);
        double d27 = (d25 * dCos) + (d24 * dSin);
        int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
        double dCos2 = Math.cos(d11);
        double dSin2 = Math.sin(d11);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d28 = -d10;
        double d29 = d28 * dCos2;
        double d30 = d6 * dSin2;
        double d31 = (d29 * dSin3) - (d30 * dCos3);
        double d32 = d28 * dSin2;
        double d33 = d6 * dCos2;
        double d34 = (dCos3 * d33) + (dSin3 * d32);
        double d35 = dAtan3 / ((double) iCeil);
        double d36 = d;
        double d37 = dAtan2;
        double d38 = d34;
        double d39 = d31;
        int i2 = 0;
        double d40 = d2;
        while (i2 < iCeil) {
            double d41 = d37 + d35;
            double dSin4 = Math.sin(d41);
            double dCos4 = Math.cos(d41);
            double dA = ij6.a(d10, dCos2, dCos4, d26) - (d30 * dSin4);
            double d42 = dSin2;
            double dA2 = (d33 * dSin4) + ij6.a(d5, d42, dCos4, d27);
            double d43 = (d29 * dSin4) - (d30 * dCos4);
            double d44 = (dCos4 * d33) + (dSin4 * d32);
            double d45 = d41 - d37;
            double dTan = Math.tan(d45 / 2.0d);
            double dSqrt3 = ((Math.sqrt(ij6.a(dTan, 3.0d, dTan, 4.0d)) - 1.0d) * Math.sin(d45)) / 3.0d;
            ((cm) vl7Var).a.cubicTo((float) ((d39 * dSqrt3) + d36), (float) ((d38 * dSqrt3) + d40), (float) (dA - (dSqrt3 * d43)), (float) (dA2 - (dSqrt3 * d44)), (float) dA, (float) dA2);
            i2++;
            iCeil = iCeil;
            d35 = d35;
            d26 = d26;
            d36 = dA;
            d40 = dA2;
            d37 = d41;
            dSin2 = d42;
            d39 = d43;
            d38 = d44;
            d10 = d5;
        }
    }

    public static void h(oc2 oc2Var, KClass kClass) {
        oc2Var.g(kClass, EmptyList.INSTANCE);
    }

    @Override // defpackage.pw
    public void a() {
        nw nwVar = (nw) this.f;
        qw qwVar = nwVar.d;
        Context context = (Context) this.b;
        nwVar.b = qwVar.a.a(context);
        nwVar.c = AppLovinUtils.retrieveZoneId((Bundle) this.c);
        AppLovinAdSize appLovinAdSize = (AppLovinAdSize) this.d;
        Objects.toString(appLovinAdSize);
        lw lwVar = nwVar.e;
        AppLovinSdk appLovinSdk = nwVar.b;
        AdSize adSize = (AdSize) this.e;
        lwVar.getClass();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(adSize.getWidthInPixels(context), adSize.getHeightInPixels(context));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(layoutParams);
        j8c j8cVar = new j8c();
        AppLovinAdView appLovinAdView = new AppLovinAdView(appLovinSdk, appLovinAdSize, context);
        j8cVar.a = appLovinAdView;
        j8cVar.b = frameLayout;
        frameLayout.addView(appLovinAdView);
        nwVar.a = j8cVar;
        ((AppLovinAdView) j8cVar.a).setAdDisplayListener(nwVar);
        ((AppLovinAdView) nwVar.a.a).setAdClickListener(nwVar);
        ((AppLovinAdView) nwVar.a.a).setAdViewEventListener(nwVar);
        boolean zIsEmpty = TextUtils.isEmpty(nwVar.c);
        AppLovinSdk appLovinSdk2 = nwVar.b;
        if (zIsEmpty) {
            appLovinSdk2.getAdService().loadNextAd(appLovinAdSize, nwVar);
        } else {
            appLovinSdk2.getAdService().loadNextAdForZoneId(nwVar.c, nwVar);
        }
    }

    public void b(char c, float[] fArr) {
        List listB;
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) this.d;
        if (c == 'z' || c == 'Z') {
            listB = a.b(em7.c);
        } else {
            if (c == 'm') {
                kotlin.ranges.a aVarI = jg8.i(new IntRange(0, fArr.length - 2, 1), 2);
                arrayList = new ArrayList(dd1.o(aVarI, 10));
                e05 it = aVarI.iterator();
                while (it.c) {
                    int iNextInt = it.nextInt();
                    float[] fArrK = lz.k(fArr, iNextInt, iNextInt + 2);
                    float f = fArrK[0];
                    float f2 = fArrK[1];
                    wm7 qm7Var = new qm7(f, f2);
                    if (iNextInt > 0) {
                        qm7Var = new pm7(f, f2);
                    }
                    arrayList.add(qm7Var);
                }
            } else if (c == 'M') {
                kotlin.ranges.a aVarI2 = jg8.i(new IntRange(0, fArr.length - 2, 1), 2);
                arrayList = new ArrayList(dd1.o(aVarI2, 10));
                e05 it2 = aVarI2.iterator();
                while (it2.c) {
                    int iNextInt2 = it2.nextInt();
                    float[] fArrK2 = lz.k(fArr, iNextInt2, iNextInt2 + 2);
                    float f3 = fArrK2[0];
                    float f4 = fArrK2[1];
                    wm7 im7Var = new im7(f3, f4);
                    if (iNextInt2 > 0) {
                        im7Var = new hm7(f3, f4);
                    }
                    arrayList.add(im7Var);
                }
            } else if (c == 'l') {
                kotlin.ranges.a aVarI3 = jg8.i(new IntRange(0, fArr.length - 2, 1), 2);
                arrayList = new ArrayList(dd1.o(aVarI3, 10));
                e05 it3 = aVarI3.iterator();
                while (it3.c) {
                    int iNextInt3 = it3.nextInt();
                    float[] fArrK3 = lz.k(fArr, iNextInt3, iNextInt3 + 2);
                    arrayList.add(new pm7(fArrK3[0], fArrK3[1]));
                }
            } else if (c == 'L') {
                kotlin.ranges.a aVarI4 = jg8.i(new IntRange(0, fArr.length - 2, 1), 2);
                arrayList = new ArrayList(dd1.o(aVarI4, 10));
                e05 it4 = aVarI4.iterator();
                while (it4.c) {
                    int iNextInt4 = it4.nextInt();
                    float[] fArrK4 = lz.k(fArr, iNextInt4, iNextInt4 + 2);
                    arrayList.add(new hm7(fArrK4[0], fArrK4[1]));
                }
            } else if (c == 'h') {
                kotlin.ranges.a aVarI5 = jg8.i(new IntRange(0, fArr.length - 1, 1), 1);
                arrayList = new ArrayList(dd1.o(aVarI5, 10));
                e05 it5 = aVarI5.iterator();
                while (it5.c) {
                    int iNextInt5 = it5.nextInt();
                    arrayList.add(new om7(lz.k(fArr, iNextInt5, iNextInt5 + 1)[0]));
                }
            } else if (c == 'H') {
                kotlin.ranges.a aVarI6 = jg8.i(new IntRange(0, fArr.length - 1, 1), 1);
                arrayList = new ArrayList(dd1.o(aVarI6, 10));
                e05 it6 = aVarI6.iterator();
                while (it6.c) {
                    int iNextInt6 = it6.nextInt();
                    arrayList.add(new gm7(lz.k(fArr, iNextInt6, iNextInt6 + 1)[0]));
                }
            } else if (c == 'v') {
                kotlin.ranges.a aVarI7 = jg8.i(new IntRange(0, fArr.length - 1, 1), 1);
                arrayList = new ArrayList(dd1.o(aVarI7, 10));
                e05 it7 = aVarI7.iterator();
                while (it7.c) {
                    int iNextInt7 = it7.nextInt();
                    arrayList.add(new um7(lz.k(fArr, iNextInt7, iNextInt7 + 1)[0]));
                }
            } else if (c == 'V') {
                kotlin.ranges.a aVarI8 = jg8.i(new IntRange(0, fArr.length - 1, 1), 1);
                arrayList = new ArrayList(dd1.o(aVarI8, 10));
                e05 it8 = aVarI8.iterator();
                while (it8.c) {
                    int iNextInt8 = it8.nextInt();
                    arrayList.add(new vm7(lz.k(fArr, iNextInt8, iNextInt8 + 1)[0]));
                }
            } else if (c == 'c') {
                kotlin.ranges.a aVarI9 = jg8.i(new IntRange(0, fArr.length - 6, 1), 6);
                arrayList = new ArrayList(dd1.o(aVarI9, 10));
                e05 it9 = aVarI9.iterator();
                while (it9.c) {
                    int iNextInt9 = it9.nextInt();
                    float[] fArrK5 = lz.k(fArr, iNextInt9, iNextInt9 + 6);
                    arrayList.add(new nm7(fArrK5[0], fArrK5[1], fArrK5[2], fArrK5[3], fArrK5[4], fArrK5[5]));
                }
            } else if (c == 'C') {
                kotlin.ranges.a aVarI10 = jg8.i(new IntRange(0, fArr.length - 6, 1), 6);
                arrayList = new ArrayList(dd1.o(aVarI10, 10));
                e05 it10 = aVarI10.iterator();
                while (it10.c) {
                    int iNextInt10 = it10.nextInt();
                    float[] fArrK6 = lz.k(fArr, iNextInt10, iNextInt10 + 6);
                    arrayList.add(new fm7(fArrK6[0], fArrK6[1], fArrK6[2], fArrK6[3], fArrK6[4], fArrK6[5]));
                }
            } else if (c == 's') {
                kotlin.ranges.a aVarI11 = jg8.i(new IntRange(0, fArr.length - 4, 1), 4);
                arrayList = new ArrayList(dd1.o(aVarI11, 10));
                e05 it11 = aVarI11.iterator();
                while (it11.c) {
                    int iNextInt11 = it11.nextInt();
                    float[] fArrK7 = lz.k(fArr, iNextInt11, iNextInt11 + 4);
                    arrayList.add(new sm7(fArrK7[0], fArrK7[1], fArrK7[2], fArrK7[3]));
                }
            } else if (c == 'S') {
                kotlin.ranges.a aVarI12 = jg8.i(new IntRange(0, fArr.length - 4, 1), 4);
                arrayList = new ArrayList(dd1.o(aVarI12, 10));
                e05 it12 = aVarI12.iterator();
                while (it12.c) {
                    int iNextInt12 = it12.nextInt();
                    float[] fArrK8 = lz.k(fArr, iNextInt12, iNextInt12 + 4);
                    arrayList.add(new km7(fArrK8[0], fArrK8[1], fArrK8[2], fArrK8[3]));
                }
            } else if (c == 'q') {
                kotlin.ranges.a aVarI13 = jg8.i(new IntRange(0, fArr.length - 4, 1), 4);
                arrayList = new ArrayList(dd1.o(aVarI13, 10));
                e05 it13 = aVarI13.iterator();
                while (it13.c) {
                    int iNextInt13 = it13.nextInt();
                    float[] fArrK9 = lz.k(fArr, iNextInt13, iNextInt13 + 4);
                    arrayList.add(new rm7(fArrK9[0], fArrK9[1], fArrK9[2], fArrK9[3]));
                }
            } else if (c == 'Q') {
                kotlin.ranges.a aVarI14 = jg8.i(new IntRange(0, fArr.length - 4, 1), 4);
                arrayList = new ArrayList(dd1.o(aVarI14, 10));
                e05 it14 = aVarI14.iterator();
                while (it14.c) {
                    int iNextInt14 = it14.nextInt();
                    float[] fArrK10 = lz.k(fArr, iNextInt14, iNextInt14 + 4);
                    arrayList.add(new jm7(fArrK10[0], fArrK10[1], fArrK10[2], fArrK10[3]));
                }
            } else if (c == 't') {
                kotlin.ranges.a aVarI15 = jg8.i(new IntRange(0, fArr.length - 2, 1), 2);
                arrayList = new ArrayList(dd1.o(aVarI15, 10));
                e05 it15 = aVarI15.iterator();
                while (it15.c) {
                    int iNextInt15 = it15.nextInt();
                    float[] fArrK11 = lz.k(fArr, iNextInt15, iNextInt15 + 2);
                    arrayList.add(new tm7(fArrK11[0], fArrK11[1]));
                }
            } else if (c == 'T') {
                kotlin.ranges.a aVarI16 = jg8.i(new IntRange(0, fArr.length - 2, 1), 2);
                arrayList = new ArrayList(dd1.o(aVarI16, 10));
                e05 it16 = aVarI16.iterator();
                while (it16.c) {
                    int iNextInt16 = it16.nextInt();
                    float[] fArrK12 = lz.k(fArr, iNextInt16, iNextInt16 + 2);
                    arrayList.add(new lm7(fArrK12[0], fArrK12[1]));
                }
            } else if (c == 'a') {
                kotlin.ranges.a aVarI17 = jg8.i(new IntRange(0, fArr.length - 7, 1), 7);
                arrayList = new ArrayList(dd1.o(aVarI17, 10));
                e05 it17 = aVarI17.iterator();
                while (it17.c) {
                    int iNextInt17 = it17.nextInt();
                    float[] fArrK13 = lz.k(fArr, iNextInt17, iNextInt17 + 7);
                    arrayList.add(new mm7(fArrK13[0], fArrK13[1], fArrK13[2], Float.compare(fArrK13[3], 0.0f) != 0, Float.compare(fArrK13[4], 0.0f) != 0, fArrK13[5], fArrK13[6]));
                }
            } else {
                if (c != 'A') {
                    zg0.p(ij6.n("Unknown command for: ", c));
                    return;
                }
                kotlin.ranges.a aVarI18 = jg8.i(new IntRange(0, fArr.length - 7, 1), 7);
                arrayList = new ArrayList(dd1.o(aVarI18, 10));
                e05 it18 = aVarI18.iterator();
                while (it18.c) {
                    int iNextInt18 = it18.nextInt();
                    float[] fArrK14 = lz.k(fArr, iNextInt18, iNextInt18 + 7);
                    arrayList.add(new dm7(fArrK14[0], fArrK14[1], fArrK14[2], Float.compare(fArrK14[3], 0.0f) != 0, Float.compare(fArrK14[4], 0.0f) != 0, fArrK14[5], fArrK14[6]));
                }
            }
            listB = arrayList;
        }
        arrayList2.addAll(listB);
    }

    public d90 c() {
        return new d90((String) this.b, (String) this.c, (String) this.d, (w90) this.e, (InstallationResponse$ResponseCode) this.f);
    }

    public void d(q0 q0Var) {
        synchronized (this.b) {
            ((ArrayList) this.d).remove(q0Var);
        }
    }

    public void e(Canvas canvas) {
        Canvas canvas2;
        Paint paint = (Paint) this.d;
        ViewGroup viewGroup = (ViewGroup) this.c;
        s71 s71Var = (s71) this.e;
        boolean z = s71Var == null || s71Var.c == Float.MAX_VALUE;
        t71 t71Var = (t71) this.b;
        if (z) {
            canvas2 = canvas;
            t71Var.d(canvas2);
            if (Color.alpha(paint.getColor()) != 0) {
                canvas2.drawRect(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight(), paint);
            }
        } else {
            t71Var.d(canvas);
            if (Color.alpha(paint.getColor()) != 0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight(), paint);
            } else {
                canvas2 = canvas;
            }
        }
        Drawable drawable = (Drawable) this.f;
        if (drawable == null || ((s71) this.e) == null) {
            return;
        }
        Rect bounds = drawable.getBounds();
        float fWidth = ((s71) this.e).a - (bounds.width() / 2.0f);
        float fHeight = ((s71) this.e).b - (bounds.height() / 2.0f);
        canvas2.translate(fWidth, fHeight);
        ((Drawable) this.f).draw(canvas2);
        canvas2.translate(-fWidth, -fHeight);
    }

    public void g(KClass kClass, List list) {
        list.getClass();
        if (((Map) this.b).get(kClass) == null) {
            return;
        }
        j2b.c();
    }

    @Override // defpackage.l1a
    public List getCues(long j) {
        kla klaVar = (kla) this.b;
        Map map = (Map) this.d;
        HashMap map2 = (HashMap) this.e;
        HashMap map3 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        klaVar.g(j, klaVar.f3506h, arrayList);
        TreeMap treeMap = new TreeMap();
        klaVar.i(j, false, klaVar.f3506h, treeMap);
        klaVar.h(j, map, map2, klaVar.f3506h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Pair pair = (Pair) obj;
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                nla nlaVar = (nla) map2.get(pair.first);
                nlaVar.getClass();
                arrayList2.add(new bx1(null, null, null, bitmapDecodeByteArray, nlaVar.c, 0, nlaVar.e, nlaVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, nlaVar.f, nlaVar.g, false, -16777216, nlaVar.j, 0.0f));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            nla nlaVar2 = (nla) map2.get(entry.getKey());
            nlaVar2.getClass();
            zw1 zw1Var = (zw1) entry.getValue();
            CharSequence charSequence = zw1Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (re2 re2Var : (re2[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), re2.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(re2Var), spannableStringBuilder.getSpanEnd(re2Var), (CharSequence) "");
            }
            for (int i3 = 0; i3 < spannableStringBuilder.length(); i3++) {
                if (spannableStringBuilder.charAt(i3) == ' ') {
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (i5 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i5) == ' ') {
                        i5++;
                    }
                    int i6 = i5 - i4;
                    if (i6 > 0) {
                        spannableStringBuilder.delete(i3, i6 + i3);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i7 = 0; i7 < spannableStringBuilder.length() - 1; i7++) {
                if (spannableStringBuilder.charAt(i7) == '\n') {
                    int i8 = i7 + 1;
                    if (spannableStringBuilder.charAt(i8) == ' ') {
                        spannableStringBuilder.delete(i8, i7 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i9 = 0; i9 < spannableStringBuilder.length() - 1; i9++) {
                if (spannableStringBuilder.charAt(i9) == ' ') {
                    int i10 = i9 + 1;
                    if (spannableStringBuilder.charAt(i10) == '\n') {
                        spannableStringBuilder.delete(i9, i10);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            float f = nlaVar2.c;
            int i11 = nlaVar2.d;
            zw1Var.e = f;
            zw1Var.f = i11;
            zw1Var.g = nlaVar2.e;
            zw1Var.f4779h = nlaVar2.b;
            zw1Var.l = nlaVar2.f;
            float f2 = nlaVar2.f3734i;
            int i12 = nlaVar2.f3733h;
            zw1Var.k = f2;
            zw1Var.j = i12;
            zw1Var.p = nlaVar2.j;
            arrayList2.add(zw1Var.a());
        }
        return arrayList2;
    }

    @Override // defpackage.l1a
    public long getEventTime(int i2) {
        return ((long[]) this.c)[i2];
    }

    @Override // defpackage.l1a
    public int getEventTimeCount() {
        return ((long[]) this.c).length;
    }

    @Override // defpackage.l1a
    public int getNextEventTimeIndex(long j) {
        long[] jArr = (long[]) this.c;
        int iB = iya.b(jArr, j, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    public s71 i() {
        s71 s71Var = (s71) this.e;
        if (s71Var == null) {
            return null;
        }
        s71 s71Var2 = new s71(s71Var);
        if (s71Var2.c == Float.MAX_VALUE) {
            float f = s71Var2.a;
            float f2 = s71Var2.b;
            ViewGroup viewGroup = (ViewGroup) this.c;
            s71Var2.c = sa2.p(f, f2, viewGroup.getWidth(), viewGroup.getHeight());
        }
        return s71Var2;
    }

    public boolean j() {
        if (((t71) this.b).f()) {
            s71 s71Var = (s71) this.e;
            if (s71Var == null || s71Var.c == Float.MAX_VALUE) {
                return true;
            }
        }
        return false;
    }

    public void k(w90 w90Var) {
        this.e = w90Var;
    }

    public void l(Drawable drawable) {
        this.f = drawable;
        ((ViewGroup) this.c).invalidate();
    }

    public void m(int i2) {
        ((Paint) this.d).setColor(i2);
        ((ViewGroup) this.c).invalidate();
    }

    public void n(String str) {
        this.c = str;
    }

    public void o(String str) {
        this.d = str;
    }

    public void p(InstallationResponse$ResponseCode installationResponse$ResponseCode) {
        this.f = installationResponse$ResponseCode;
    }

    public void q(s71 s71Var) {
        ViewGroup viewGroup = (ViewGroup) this.c;
        if (s71Var == null) {
            this.e = null;
        } else {
            s71 s71Var2 = (s71) this.e;
            if (s71Var2 == null) {
                this.e = new s71(s71Var);
            } else {
                float f = s71Var.a;
                float f2 = s71Var.b;
                float f3 = s71Var.c;
                s71Var2.a = f;
                s71Var2.b = f2;
                s71Var2.c = f3;
            }
            if (s71Var.c + 1.0E-4f >= sa2.p(s71Var.a, s71Var.b, viewGroup.getWidth(), viewGroup.getHeight())) {
                ((s71) this.e).c = Float.MAX_VALUE;
            }
        }
        viewGroup.invalidate();
    }

    public void r(String str) {
        this.b = str;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x015a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0160  */
    public void s() {
        UserTestGroupInfo userTestGroupInfo;
        String str;
        String strO;
        PurchaseFailReportInfo purchaseFailReportInfo;
        int skuPayType;
        Integer num;
        Integer num2;
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo2;
        UserInfo userInfoB = xxa.a.B();
        if (userInfoB == null || (test_group = userInfoB.getTest_group()) == null) {
            userTestGroupInfo = null;
        } else {
            int size = test_group.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    userTestGroupInfo2 = null;
                    break;
                } else {
                    userTestGroupInfo2 = test_group.get(i2);
                    i2++;
                }
            } while (!"app_pay_error_popup".equals(userTestGroupInfo2.getName()));
            userTestGroupInfo = userTestGroupInfo2;
        }
        if (TextUtils.equals(userTestGroupInfo != null ? userTestGroupInfo.getGroup() : null, "new") && (((num = (Integer) this.e) != null && num.intValue() == -3) || ((num != null && num.intValue() == -1) || ((num != null && num.intValue() == 6) || ((num != null && num.intValue() == 3) || ((num != null && num.intValue() == -2) || ((num != null && num.intValue() == 12) || ((num != null && num.intValue() == 2) || (num != null && num.intValue() == 4))))))))) {
            UserSysConfigInfo userSysConfigInfo = k.k.c;
            if (!(userSysConfigInfo != null ? userSysConfigInfo.is_third_pay_blocked() : false) && ((num2 = (Integer) this.e) == null || num2.intValue() != 30005)) {
                Context context = (Context) this.b;
                PurchaseFailReportInfo purchaseFailReportInfo2 = (PurchaseFailReportInfo) this.c;
                WebPayConfig webPayConfig = (WebPayConfig) this.d;
                Integer num3 = (Integer) this.e;
                new kc8(context, purchaseFailReportInfo2, webPayConfig, num3 != null ? num3.intValue() : ModuleConfig.THIRD_PAY_DO_NOTHING_BACK, (nc8) this.f).show();
                return;
            }
        }
        Context context2 = (Context) this.b;
        PurchaseFailReportInfo purchaseFailReportInfo3 = (PurchaseFailReportInfo) this.c;
        String sceneName = purchaseFailReportInfo3 != null ? purchaseFailReportInfo3.getSceneName() : null;
        PurchaseFailReportInfo purchaseFailReportInfo4 = (PurchaseFailReportInfo) this.c;
        String pageName = purchaseFailReportInfo4 != null ? purchaseFailReportInfo4.getPageName() : null;
        PurchaseFailReportInfo purchaseFailReportInfo5 = (PurchaseFailReportInfo) this.c;
        String bookId = purchaseFailReportInfo5 != null ? purchaseFailReportInfo5.getBookId() : null;
        PurchaseFailReportInfo purchaseFailReportInfo6 = (PurchaseFailReportInfo) this.c;
        String chapterId = purchaseFailReportInfo6 != null ? purchaseFailReportInfo6.getChapterId() : null;
        PurchaseFailReportInfo purchaseFailReportInfo7 = (PurchaseFailReportInfo) this.c;
        Integer chapterOrderId = purchaseFailReportInfo7 != null ? purchaseFailReportInfo7.getChapterOrderId() : null;
        Integer num4 = (Integer) this.e;
        if (num4 == null || num4.intValue() != 30005) {
            PurchaseFailReportInfo purchaseFailReportInfo8 = (PurchaseFailReportInfo) this.c;
            if (purchaseFailReportInfo8 == null || purchaseFailReportInfo8.getSkuPayType() != 13) {
                str = null;
            } else {
                strO = ji1.o(R.string.purchase_vip_fail_des);
            }
            purchaseFailReportInfo = (PurchaseFailReportInfo) this.c;
            if (purchaseFailReportInfo != null) {
                skuPayType = purchaseFailReportInfo.getSkuPayType();
            } else {
                skuPayType = 11;
            }
            ic8 ic8Var = new ic8(context2, sceneName, pageName, bookId, chapterId, chapterOrderId, str, skuPayType, 64);
            ic8Var.p = null;
            ic8Var.show();
        }
        strO = ji1.o(R.string.forter_update);
        str = strO;
        purchaseFailReportInfo = (PurchaseFailReportInfo) this.c;
        if (purchaseFailReportInfo != null) {
            skuPayType = purchaseFailReportInfo.getSkuPayType();
        } else {
            skuPayType = 11;
        }
        ic8 ic8Var2 = new ic8(context2, sceneName, pageName, bookId, chapterId, chapterOrderId, str, skuPayType, 64);
        ic8Var2.p = null;
        ic8Var2.show();
    }

    public void t(vl7 vl7Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        cm cmVar;
        Path path;
        ym7 ym7Var;
        ym7 ym7Var2;
        ym7 ym7Var3;
        ym7 ym7Var4;
        int i2;
        int i3;
        wm7 wm7Var;
        ym7 ym7Var5;
        vl7Var.getClass();
        cm cmVar2 = (cm) vl7Var;
        cmVar2.c();
        Path path2 = cmVar2.a;
        ym7 ym7Var6 = (ym7) this.b;
        ym7Var6.a();
        ym7 ym7Var7 = (ym7) this.c;
        ym7Var7.a();
        ym7 ym7Var8 = (ym7) this.e;
        ym7Var8.a();
        ym7 ym7Var9 = (ym7) this.f;
        ym7Var9.a();
        ArrayList arrayList3 = (ArrayList) this.d;
        int size = arrayList3.size();
        wm7 wm7Var2 = null;
        int i4 = 0;
        while (i4 < size) {
            wm7 wm7Var3 = (wm7) arrayList3.get(i4);
            if (wm7Var2 == null) {
                wm7Var2 = wm7Var3;
            }
            if (wm7Var3 instanceof em7) {
                ym7Var6.a = ym7Var8.a;
                ym7Var6.b = ym7Var8.b;
                ym7Var7.a = ym7Var8.a;
                ym7Var7.b = ym7Var8.b;
                path2.close();
                path2.moveTo(ym7Var6.a, ym7Var6.b);
            } else if (wm7Var3 instanceof qm7) {
                qm7 qm7Var = (qm7) wm7Var3;
                float f = ym7Var6.a;
                float f2 = qm7Var.c;
                ym7Var6.a = f + f2;
                float f3 = ym7Var6.b;
                float f4 = qm7Var.d;
                ym7Var6.b = f3 + f4;
                path2.rMoveTo(f2, f4);
                ym7Var8.a = ym7Var6.a;
                ym7Var8.b = ym7Var6.b;
            } else if (wm7Var3 instanceof im7) {
                im7 im7Var = (im7) wm7Var3;
                float f5 = im7Var.c;
                ym7Var6.a = f5;
                float f6 = im7Var.d;
                ym7Var6.b = f6;
                path2.moveTo(f5, f6);
                ym7Var8.a = ym7Var6.a;
                ym7Var8.b = ym7Var6.b;
            } else if (wm7Var3 instanceof pm7) {
                pm7 pm7Var = (pm7) wm7Var3;
                float f7 = pm7Var.c;
                float f8 = pm7Var.d;
                path2.rLineTo(f7, f8);
                ym7Var6.a += f7;
                ym7Var6.b += f8;
            } else if (wm7Var3 instanceof hm7) {
                hm7 hm7Var = (hm7) wm7Var3;
                float f9 = hm7Var.c;
                float f10 = hm7Var.d;
                path2.lineTo(f9, f10);
                ym7Var6.a = f9;
                ym7Var6.b = f10;
            } else if (wm7Var3 instanceof om7) {
                float f11 = ((om7) wm7Var3).c;
                path2.rLineTo(f11, 0.0f);
                ym7Var6.a += f11;
            } else if (wm7Var3 instanceof gm7) {
                float f12 = ((gm7) wm7Var3).c;
                path2.lineTo(f12, ym7Var6.b);
                ym7Var6.a = f12;
            } else if (wm7Var3 instanceof um7) {
                float f13 = ((um7) wm7Var3).c;
                path2.rLineTo(0.0f, f13);
                ym7Var6.b += f13;
            } else {
                if (wm7Var3 instanceof vm7) {
                    float f14 = ((vm7) wm7Var3).c;
                    path2.lineTo(ym7Var6.a, f14);
                    ym7Var6.b = f14;
                } else {
                    if (wm7Var3 instanceof nm7) {
                        nm7 nm7Var = (nm7) wm7Var3;
                        arrayList = arrayList3;
                        path2.rCubicTo(nm7Var.c, nm7Var.d, nm7Var.e, nm7Var.f, nm7Var.g, nm7Var.f3735h);
                        ym7Var7.a = ym7Var6.a + nm7Var.e;
                        ym7Var7.b = ym7Var6.b + nm7Var.f;
                        ym7Var6.a += nm7Var.g;
                        ym7Var6.b += nm7Var.f3735h;
                    } else {
                        arrayList = arrayList3;
                        if (wm7Var3 instanceof fm7) {
                            fm7 fm7Var = (fm7) wm7Var3;
                            path2.cubicTo(fm7Var.c, fm7Var.d, fm7Var.e, fm7Var.f, fm7Var.g, fm7Var.f2779h);
                            ym7Var7.a = fm7Var.e;
                            ym7Var7.b = fm7Var.f;
                            ym7Var6.a = fm7Var.g;
                            ym7Var6.b = fm7Var.f2779h;
                        } else if (wm7Var3 instanceof sm7) {
                            sm7 sm7Var = (sm7) wm7Var3;
                            wm7Var2.getClass();
                            if (wm7Var2.a) {
                                ym7Var9.a = ym7Var6.a - ym7Var7.a;
                                ym7Var9.b = ym7Var6.b - ym7Var7.b;
                            } else {
                                ym7Var9.a();
                            }
                            path2.rCubicTo(ym7Var9.a, ym7Var9.b, sm7Var.c, sm7Var.d, sm7Var.e, sm7Var.f);
                            ym7Var7.a = ym7Var6.a + sm7Var.c;
                            ym7Var7.b = ym7Var6.b + sm7Var.d;
                            ym7Var6.a += sm7Var.e;
                            ym7Var6.b += sm7Var.f;
                        } else if (wm7Var3 instanceof km7) {
                            km7 km7Var = (km7) wm7Var3;
                            wm7Var2.getClass();
                            boolean z = wm7Var2.a;
                            float f15 = ym7Var6.a;
                            if (z) {
                                ym7Var9.a = (f15 * 2.0f) - ym7Var7.a;
                                ym7Var9.b = (2.0f * ym7Var6.b) - ym7Var7.b;
                            } else {
                                ym7Var9.a = f15;
                                ym7Var9.b = ym7Var6.b;
                            }
                            path2.cubicTo(ym7Var9.a, ym7Var9.b, km7Var.c, km7Var.d, km7Var.e, km7Var.f);
                            ym7Var7.a = km7Var.c;
                            ym7Var7.b = km7Var.d;
                            ym7Var6.a = km7Var.e;
                            ym7Var6.b = km7Var.f;
                        } else if (wm7Var3 instanceof rm7) {
                            rm7 rm7Var = (rm7) wm7Var3;
                            float f16 = rm7Var.c;
                            float f17 = rm7Var.d;
                            float f18 = rm7Var.e;
                            float f19 = rm7Var.f;
                            path2.rQuadTo(f16, f17, f18, f19);
                            ym7Var7.a = ym7Var6.a + f16;
                            ym7Var7.b = ym7Var6.b + f17;
                            ym7Var6.a += f18;
                            ym7Var6.b += f19;
                        } else if (wm7Var3 instanceof jm7) {
                            jm7 jm7Var = (jm7) wm7Var3;
                            float f20 = jm7Var.c;
                            float f21 = jm7Var.d;
                            float f22 = jm7Var.e;
                            float f23 = jm7Var.f;
                            path2.quadTo(f20, f21, f22, f23);
                            ym7Var7.a = f20;
                            ym7Var7.b = f21;
                            ym7Var6.a = f22;
                            ym7Var6.b = f23;
                        } else if (wm7Var3 instanceof tm7) {
                            tm7 tm7Var = (tm7) wm7Var3;
                            float f24 = tm7Var.c;
                            wm7Var2.getClass();
                            if (wm7Var2.b) {
                                ym7Var9.a = ym7Var6.a - ym7Var7.a;
                                ym7Var9.b = ym7Var6.b - ym7Var7.b;
                            } else {
                                ym7Var9.a();
                            }
                            float f25 = ym7Var9.a;
                            float f26 = ym7Var9.b;
                            float f27 = tm7Var.d;
                            path2.rQuadTo(f25, f26, f24, f27);
                            ym7Var7.a = ym7Var6.a + ym7Var9.a;
                            ym7Var7.b = ym7Var6.b + ym7Var9.b;
                            ym7Var6.a += f24;
                            ym7Var6.b += f27;
                        } else if (wm7Var3 instanceof lm7) {
                            lm7 lm7Var = (lm7) wm7Var3;
                            float f28 = lm7Var.c;
                            wm7Var2.getClass();
                            boolean z2 = wm7Var2.b;
                            float f29 = ym7Var6.a;
                            if (z2) {
                                ym7Var9.a = (f29 * 2.0f) - ym7Var7.a;
                                ym7Var9.b = (2.0f * ym7Var6.b) - ym7Var7.b;
                            } else {
                                ym7Var9.a = f29;
                                ym7Var9.b = ym7Var6.b;
                            }
                            float f30 = ym7Var9.a;
                            float f31 = ym7Var9.b;
                            float f32 = lm7Var.d;
                            path2.quadTo(f30, f31, f28, f32);
                            ym7Var7.a = ym7Var9.a;
                            ym7Var7.b = ym7Var9.b;
                            ym7Var6.a = f28;
                            ym7Var6.b = f32;
                        } else {
                            if (wm7Var3 instanceof mm7) {
                                mm7 mm7Var = (mm7) wm7Var3;
                                float f33 = mm7Var.f3653h;
                                float f34 = ym7Var6.a;
                                float f35 = f33 + f34;
                                float f36 = mm7Var.f3654i;
                                float f37 = ym7Var6.b;
                                float f38 = f36 + f37;
                                cm cmVar3 = cmVar2;
                                double d = mm7Var.c;
                                double d2 = mm7Var.d;
                                double d3 = mm7Var.e;
                                boolean z3 = mm7Var.f;
                                boolean z4 = mm7Var.g;
                                wm7Var = wm7Var3;
                                ym7Var3 = ym7Var8;
                                ym7Var4 = ym7Var9;
                                i3 = i4;
                                arrayList2 = arrayList;
                                i2 = size;
                                cmVar = cmVar3;
                                path = path2;
                                f(cmVar, f34, f37, f35, f38, d, d2, d3, z3, z4);
                                ym7Var = ym7Var6;
                                ym7Var.a = f35;
                                ym7Var.b = f38;
                                ym7Var2 = ym7Var7;
                                ym7Var2.a = f35;
                                ym7Var2.b = f38;
                            } else {
                                arrayList2 = arrayList;
                                cmVar = cmVar2;
                                path = path2;
                                ym7Var = ym7Var6;
                                ym7Var2 = ym7Var7;
                                ym7Var3 = ym7Var8;
                                ym7Var4 = ym7Var9;
                                i2 = size;
                                i3 = i4;
                                if (wm7Var3 instanceof dm7) {
                                    dm7 dm7Var = (dm7) wm7Var3;
                                    float f39 = dm7Var.f2628h;
                                    float f40 = dm7Var.f2629i;
                                    wm7Var = wm7Var3;
                                    cmVar = cmVar;
                                    f(cmVar, ym7Var.a, ym7Var.b, f39, f40, dm7Var.c, dm7Var.d, dm7Var.e, dm7Var.f, dm7Var.g);
                                    ym7Var = ym7Var;
                                    ym7Var.a = f39;
                                    ym7Var.b = f40;
                                    ym7Var5 = ym7Var2;
                                    ym7Var5.a = f39;
                                    ym7Var5.b = f40;
                                } else {
                                    wm7Var = wm7Var3;
                                }
                            }
                            ym7Var5 = ym7Var2;
                        }
                    }
                    arrayList2 = arrayList;
                    cmVar = cmVar2;
                    path = path2;
                    ym7Var = ym7Var6;
                    ym7Var5 = ym7Var7;
                    ym7Var3 = ym7Var8;
                    ym7Var4 = ym7Var9;
                    i2 = size;
                    i3 = i4;
                    wm7Var = wm7Var3;
                }
                i4 = i3 + 1;
                ym7Var6 = ym7Var;
                ym7Var7 = ym7Var5;
                path2 = path;
                ym7Var8 = ym7Var3;
                ym7Var9 = ym7Var4;
                size = i2;
                wm7Var2 = wm7Var;
                cmVar2 = cmVar;
                arrayList3 = arrayList2;
            }
            arrayList2 = arrayList3;
            cmVar = cmVar2;
            path = path2;
            ym7Var = ym7Var6;
            ym7Var5 = ym7Var7;
            ym7Var3 = ym7Var8;
            ym7Var4 = ym7Var9;
            i2 = size;
            i3 = i4;
            wm7Var = wm7Var3;
            i4 = i3 + 1;
            ym7Var6 = ym7Var;
            ym7Var7 = ym7Var5;
            path2 = path;
            ym7Var8 = ym7Var3;
            ym7Var9 = ym7Var4;
            size = i2;
            wm7Var2 = wm7Var;
            cmVar2 = cmVar;
            arrayList3 = arrayList2;
        }
    }

    public String toString() {
        switch (this.a) {
            case 6:
                List list = (List) this.e;
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.b) + ", mProviderPackage: " + ((String) this.c) + ", mQuery: " + ((String) this.d) + ", mCertificates:");
                for (int i2 = 0; i2 < list.size(); i2++) {
                    sb.append(" [");
                    List list2 = (List) list.get(i2);
                    for (int i3 = 0; i3 < list2.size(); i3++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list2.get(i3), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                }
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public oc2(Context context, PurchaseFailReportInfo purchaseFailReportInfo, WebPayConfig webPayConfig, Integer num, nc8 nc8Var) {
        this.a = 8;
        context.getClass();
        this.b = context;
        this.c = purchaseFailReportInfo;
        this.d = webPayConfig;
        this.e = num;
        this.f = nc8Var;
    }

    public oc2(Map map, Map map2, Map map3, Map map4, Map map5) {
        this.a = 9;
        this.b = map;
        this.c = map2;
        this.d = map3;
        this.e = map4;
        this.f = map5;
    }

    public /* synthetic */ oc2(int i2, boolean z) {
        this.a = i2;
    }

    public oc2(kla klaVar, HashMap map, HashMap map2, HashMap map3) {
        this.a = 10;
        this.b = klaVar;
        this.e = map2;
        this.f = map3;
        this.d = Collections.unmodifiableMap(map);
        TreeSet treeSet = new TreeSet();
        int i2 = 0;
        klaVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i2] = ((Long) it.next()).longValue();
            i2++;
        }
        this.c = jArr;
    }

    public oc2(String str, String str2, String str3, List list) {
        this.a = 6;
        str.getClass();
        this.b = str;
        str2.getClass();
        this.c = str2;
        this.d = str3;
        list.getClass();
        this.e = list;
        this.f = do3.k(str, "-", str2, "-", str3);
    }

    public oc2(nw nwVar, Context context, Bundle bundle, AppLovinAdSize appLovinAdSize, AdSize adSize) {
        this.a = 1;
        this.f = nwVar;
        this.b = context;
        this.c = bundle;
        this.d = appLovinAdSize;
        this.e = adSize;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public oc2(t71 t71Var) {
        this.a = 3;
        this.b = t71Var;
        View view = (View) t71Var;
        this.c = (ViewGroup) view;
        view.setWillNotDraw(false);
        new Path();
        new Paint(7);
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setColor(0);
    }

    public oc2(b82 b82Var) {
        this.a = 5;
        this.b = b82Var;
        this.c = new HashMap();
        this.d = new HashSet();
        this.e = new HashMap();
    }
}
