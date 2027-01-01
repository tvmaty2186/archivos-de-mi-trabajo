package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.bumptech.glide.a;
import com.bumptech.glide.load.DecodeFormat;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.opensource.svgaplayer.c;
import java.io.FileInputStream;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class x94 {
    public static final Set a;
    public static final w94 b;

    static {
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        setNewSetFromMap.getClass();
        a = setNewSetFromMap;
        b = new w94();
    }

    public static rv8 a(boolean z, boolean z2) {
        Boolean boolZ = r32.z();
        wg0 wg0VarK = ((rv8) ((rv8) ((rv8) new rv8().x(uz2.f4327h, uz2.b)).h(boolZ.booleanValue() ? pv2.d : pv2.e)).i()).k();
        wg0VarK.getClass();
        rv8 rv8Var = (rv8) wg0VarK;
        if (z) {
            wg0 wg0VarC = rv8Var.c();
            wg0VarC.getClass();
            rv8Var = (rv8) wg0VarC;
        }
        if (boolZ.booleanValue()) {
            rv8Var.g();
            wg0 wg0VarM = rv8Var.m(DecodeFormat.PREFER_RGB_565);
            wg0VarM.getClass();
            return (rv8) wg0VarM;
        }
        if (z2) {
            wg0 wg0VarM2 = rv8Var.m(DecodeFormat.PREFER_ARGB_8888);
            wg0VarM2.getClass();
            return (rv8) wg0VarM2;
        }
        wg0 wg0VarM3 = rv8Var.m(DecodeFormat.PREFER_RGB_565);
        wg0VarM3.getClass();
        return (rv8) wg0VarM3;
    }

    public static void b() {
        a.clear();
    }

    public static void c(String str, ImageView imageView, Integer num, Integer num2, Pair pair, boolean z, boolean z2, boolean z3, ImageProcessOptions imageProcessOptions, int i2) {
        Integer num3 = (i2 & 4) != 0 ? null : num;
        Integer num4 = (i2 & 8) != 0 ? null : num2;
        Pair pair2 = (i2 & 64) != 0 ? null : pair;
        boolean z4 = (i2 & 512) != 0 ? false : z;
        boolean z5 = (i2 & 1024) != 0 ? false : z2;
        boolean z6 = (i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? false : z3;
        ImageProcessOptions imageProcessOptions2 = (i2 & 4096) != 0 ? null : imageProcessOptions;
        imageView.getClass();
        h(null, new a71(), imageView, imageProcessOptions2, null, num3, num4, str, pair2, false, false, z4, z5, z6);
    }

    public static void d(String str, LottieAnimationView lottieAnimationView, qf1 qf1Var) {
        lottieAnimationView.getClass();
        lottieAnimationView.j();
        if (qf1Var != null) {
            lottieAnimationView.c(qf1Var);
        } else {
            lottieAnimationView.c(new fe0(2));
        }
        lottieAnimationView.setAnimation(str);
        t94 t94Var = new t94(lottieAnimationView);
        v16 composition = lottieAnimationView.getComposition();
        if (composition != null) {
            t94Var.a(composition);
        }
        lottieAnimationView.l.add(t94Var);
    }

    public static void e(Context context, FileInputStream fileInputStream, String str, w29 w29Var, String str2) {
        context.getClass();
        k3a.a(context);
        c.d.f(fileInputStream, str, w29Var, true, str2);
    }

    public static void f(Integer num, ImageView imageView, Pair pair, ImageProcessOptions imageProcessOptions, int i2) {
        boolean z = (i2 & 64) == 0;
        boolean z2 = (i2 & 512) == 0;
        ImageProcessOptions imageProcessOptions2 = (i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : imageProcessOptions;
        imageView.getClass();
        i(num, imageView, null, null, pair, z, false, z2, imageProcessOptions2, 4096);
    }

    public static void g(String str, ImageView imageView, Integer num, Integer num2, iv8 iv8Var, Pair pair, boolean z, boolean z2, boolean z3, ImageProcessOptions imageProcessOptions, int i2) {
        Integer num3 = (i2 & 4) != 0 ? null : num;
        Integer num4 = (i2 & 8) != 0 ? null : num2;
        iv8 iv8Var2 = (i2 & 16) != 0 ? null : iv8Var;
        Pair pair2 = (i2 & 32) != 0 ? null : pair;
        boolean z4 = (i2 & 64) == 0;
        boolean z5 = (i2 & 128) == 0;
        boolean z6 = (i2 & 256) != 0 ? false : z;
        boolean z7 = (i2 & 512) != 0 ? false : z2;
        boolean z8 = (i2 & 1024) != 0 ? false : z3;
        ImageProcessOptions imageProcessOptions2 = (i2 & 4096) != 0 ? null : imageProcessOptions;
        imageView.getClass();
        h(iv8Var2, null, imageView, imageProcessOptions2, null, num3, num4, str, pair2, z4, z5, z6, z7, z8);
    }

    public static void h(iv8 iv8Var, via viaVar, ImageView imageView, ImageProcessOptions imageProcessOptions, Integer num, Integer num2, Integer num3, String str, Pair pair, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        if (pair != null) {
            o(iv8Var, viaVar, imageView, imageProcessOptions, num, num2, num3, str, pair, z, z2, z3, z4, z5);
        } else {
            imageView.getViewTreeObserver().addOnPreDrawListener(new u94(iv8Var, viaVar, imageView, imageProcessOptions, num, num2, num3, str, pair, z, z2, z3, z4, z5));
        }
    }

    public static /* synthetic */ void i(Integer num, ImageView imageView, Integer num2, via viaVar, Pair pair, boolean z, boolean z2, boolean z3, ImageProcessOptions imageProcessOptions, int i2) {
        h(null, viaVar, imageView, (i2 & 8192) != 0 ? null : imageProcessOptions, num, num2, null, null, pair, z, z2, false, z3, false);
    }

    public static void j(String str, ImageView imageView, Integer num, Integer num2, Pair pair, int i2) {
        mv8 mv8VarE;
        if ((i2 & 4) != 0) {
            num = null;
        }
        if ((i2 & 8) != 0) {
            num2 = null;
        }
        imageView.getClass();
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        rv8 rv8VarA = a(false, false);
        if (iIntValue > 0 && iIntValue2 > 0) {
            rv8VarA.t(iIntValue, iIntValue2);
        }
        rv8VarA.z(false);
        try {
            mv8VarE = a.e(imageView);
        } catch (Exception unused) {
            mv8VarE = null;
        }
        if (mv8VarE == null) {
            return;
        }
        if (num != null) {
            rv8VarA.u(num.intValue());
        }
        if (num2 != null) {
            rv8VarA.l(num2.intValue());
        }
        wu8 wu8VarN = mv8VarE.r(qt4.a(str, null)).a(rv8VarA).N(b);
        wu8VarN.getClass();
        wu8VarN.M(imageView);
    }

    public static void k(String str, ImageView imageView, int i2, int i3, Pair pair) {
        mv8 mv8VarE;
        imageView.getClass();
        try {
            mv8VarE = a.e(imageView);
        } catch (Exception unused) {
            mv8VarE = null;
        }
        if (mv8VarE == null) {
            return;
        }
        if (pair != null) {
            ((wu8) ((wu8) ((wu8) ((wu8) mv8VarE.k().S(str).u(i2)).l(i3)).z(false)).t(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue())).M(imageView);
        } else {
            ((wu8) ((wu8) ((wu8) mv8VarE.k().S(str).u(i2)).z(false)).l(i3)).M(imageView);
        }
    }

    public static void l(Integer num, ImageView imageView, int i2, Integer num2, Pair pair, int i3) {
        Pair pair2 = (i3 & 32) != 0 ? null : pair;
        boolean z = (i3 & 256) == 0;
        imageView.getClass();
        i(num, imageView, num2, i2 > 0 ? new y09(i2) : null, pair2, z, true, false, null, 12288);
    }

    public static void m(String str, ImageView imageView, int i2, Integer num, Integer num2, rg1 rg1Var, via viaVar, Pair pair, boolean z, boolean z2, boolean z3, ImageProcessOptions imageProcessOptions, int i3) {
        via y09Var;
        Integer num3 = (i3 & 8) != 0 ? null : num;
        Integer num4 = (i3 & 16) != 0 ? null : num2;
        rg1 rg1Var2 = (i3 & 32) != 0 ? null : rg1Var;
        via viaVar2 = (i3 & 64) != 0 ? null : viaVar;
        Pair pair2 = (i3 & 128) != 0 ? null : pair;
        boolean z4 = (i3 & 256) == 0;
        boolean z5 = (i3 & 1024) != 0 ? false : z;
        boolean z6 = (i3 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? false : z2;
        boolean z7 = (i3 & 4096) != 0 ? false : z3;
        ImageProcessOptions imageProcessOptions2 = (i3 & 8192) != 0 ? null : imageProcessOptions;
        imageView.getClass();
        if (viaVar2 == null) {
            y09Var = i2 > 0 ? new y09(i2) : null;
        } else {
            y09Var = viaVar2;
        }
        h(rg1Var2, y09Var, imageView, imageProcessOptions2, null, num3, num4, str, pair2, z4, true, z5, z6, z7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.app.Activity] */
    public static void n(Context context, String str, iv8 iv8Var, int i2) {
        Context applicationContext;
        if ((i2 & 4) != 0) {
            iv8Var = null;
        }
        context.getClass();
        rv8 rv8VarA = a(false, false);
        Context baseContext = context;
        while (true) {
            if (!(baseContext instanceof ContextWrapper)) {
                applicationContext = 0;
                break;
            }
            if (baseContext instanceof Activity) {
                applicationContext = (Activity) baseContext;
                if (!applicationContext.isFinishing() && !applicationContext.isDestroyed()) {
                    break;
                }
            }
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
        }
        String strA = qt4.a(str, null);
        if (iv8Var == null) {
            iv8Var = b;
        }
        if (applicationContext == 0) {
            applicationContext = context.getApplicationContext();
        }
        wu8 wu8VarN = a.d(applicationContext).r(strA).a(rv8VarA).N(iv8Var);
        wu8VarN.L(new y58(wu8VarN.t), null, wu8VarN, lu0.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [mv8] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static void o(iv8 iv8Var, via viaVar, ImageView imageView, ImageProcessOptions imageProcessOptions, Integer num, Integer num2, Integer num3, String str, Pair pair, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        Pair pair2;
        ?? E;
        Pair pair3;
        Pair pairP = pair == null ? p(imageView) : pair;
        int iIntValue = ((Number) pairP.component1()).intValue();
        int iIntValue2 = ((Number) pairP.component2()).intValue();
        if (iIntValue <= 0 || iIntValue2 <= 0) {
            pair2 = new Pair(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        } else {
            int i2 = z69.i();
            int iH = z69.h();
            if (z3) {
                pair3 = new Pair(Integer.valueOf(i2), Integer.valueOf((i2 * 9) / 16));
            } else if (z4) {
                int i3 = i2 / 2;
                pair3 = new Pair(Integer.valueOf(i3), Integer.valueOf((i3 * 3) / 2));
            } else {
                pair3 = new Pair(Integer.valueOf(i2), Integer.valueOf(iH));
            }
            int iIntValue3 = ((Number) pair3.component1()).intValue();
            int iIntValue4 = ((Number) pair3.component2()).intValue();
            if (iIntValue > iIntValue3 || iIntValue2 > iIntValue4) {
                float f = iIntValue;
                float f2 = iIntValue2;
                float fMin = Math.min(iIntValue3 / f, iIntValue4 / f2);
                pair2 = new Pair(Integer.valueOf((int) ((f * fMin) + 0.5f)), Integer.valueOf((int) ((f2 * fMin) + 0.5f)));
            } else {
                pair2 = new Pair(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
            }
        }
        int iIntValue5 = ((Number) pair2.component1()).intValue();
        int iIntValue6 = ((Number) pair2.component2()).intValue();
        rv8 rv8VarA = a(z2, z5);
        if (viaVar != null) {
        }
        if (iIntValue5 > 0 && iIntValue6 > 0) {
            rv8VarA.t(iIntValue5, iIntValue6);
        }
        rv8VarA.z(z);
        try {
            E = a.e(imageView);
        } catch (Exception unused) {
            E = 0;
        }
        if (E == 0) {
            return;
        }
        if (num2 != null) {
            rv8VarA.u(num2.intValue());
        }
        if (num3 != null) {
            rv8VarA.l(num3.intValue());
        }
        String strA = imageProcessOptions != null ? qt4.a(str, imageProcessOptions) : str;
        if ((strA == null || StringsKt.V(strA)) && num == 0) {
            if (num3 != null) {
                num2 = num3;
            }
            if (num2 != null) {
                imageView.setImageResource(num2.intValue());
                return;
            }
            return;
        }
        if (iv8Var == null) {
            iv8Var = b;
        }
        if (strA != null) {
            num = strA;
        }
        wu8 wu8VarN = E.q(num).a(rv8VarA).N(iv8Var);
        wu8VarN.getClass();
        if (str != null && !StringsKt.V(str) && !Intrinsics.b(strA, str)) {
            wu8VarN.K(E.r(str).a(rv8VarA.clone()));
        }
        wu8VarN.M(imageView);
    }

    public static Pair p(View view) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (measuredWidth > 0 && measuredHeight > 0) {
            return new Pair(Integer.valueOf(measuredWidth), Integer.valueOf(measuredHeight));
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i2 = layoutParams != null ? layoutParams.width : 0;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        int i3 = layoutParams2 != null ? layoutParams2.height : 0;
        if (i2 > 0 && i3 > 0) {
            return new Pair(Integer.valueOf(i2), Integer.valueOf(i3));
        }
        int i4 = (int) (view.getResources().getDisplayMetrics().widthPixels * 0.5f);
        return new Pair(Integer.valueOf(i4), Integer.valueOf((int) (i4 * 0.75f)));
    }

    public static Pair q(int i2, int i3) {
        return new Pair(Integer.valueOf(z69.a(i2)), Integer.valueOf(z69.a(i3)));
    }
}
