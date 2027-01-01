package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.LeadingMarginSpan;
import defpackage.aaa;
import defpackage.ana;
import defpackage.cba;
import defpackage.dba;
import defpackage.dna;
import defpackage.hm;
import defpackage.i9a;
import defpackage.j2b;
import defpackage.jr0;
import defpackage.js7;
import defpackage.ju1;
import defpackage.kd1;
import defpackage.m9a;
import defpackage.mm9;
import defpackage.mv3;
import defpackage.ov3;
import defpackage.ox5;
import defpackage.pv3;
import defpackage.qs5;
import defpackage.qx5;
import defpackage.ro;
import defpackage.sk7;
import defpackage.te6;
import defpackage.tu3;
import defpackage.ug9;
import defpackage.uu3;
import defpackage.ux5;
import defpackage.vh0;
import defpackage.w44;
import defpackage.wq9;
import defpackage.xaa;
import defpackage.xe2;
import defpackage.z9a;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public final xaa a;
    public final List b;
    public final tu3 c;
    public final hm d;
    public final CharSequence e;
    public final androidx.compose.ui.text.android.a f;
    public final ArrayList g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f169h;

    /* JADX WARN: Code duplicated, block: B:8:0x004a  */
    public b(String str, xaa xaaVar, List list, ArrayList arrayList, tu3 tu3Var, xe2 xe2Var) {
        Locale locale;
        vh0 vh0Var;
        boolean zEquals;
        int i2;
        long j;
        float fC;
        CharSequence charSequence;
        tu3Var.getClass();
        xe2Var.getClass();
        this.a = xaaVar;
        this.b = list;
        this.c = tu3Var;
        float density = xe2Var.getDensity();
        hm hmVar = new hm(1);
        ((TextPaint) hmVar).density = density;
        hmVar.a = i9a.b;
        hmVar.b = ug9.d;
        this.d = hmVar;
        this.g = new ArrayList();
        sk7 sk7Var = xaaVar.b;
        m9a m9aVar = sk7Var.b;
        wq9 wq9Var = xaaVar.a;
        qx5 qx5Var = wq9Var.k;
        int i3 = 3;
        int i4 = m9aVar != null ? m9aVar.a : 3;
        if (i4 == 4) {
            i3 = 2;
        } else if (i4 != 5) {
            if (i4 == 1) {
                i3 = 0;
            } else if (i4 == 2) {
                i3 = 1;
            } else {
                if (i4 != 3) {
                    j2b.h("Invalid TextDirection.");
                    throw null;
                }
                int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((qx5Var == null || (locale = ((ox5) qx5Var.a.get(0)).a.a) == null) ? Locale.getDefault() : locale);
                if (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) {
                    i3 = 2;
                }
            }
        }
        this.f169h = i3;
        w44 w44Var = new w44() { // from class: androidx.compose.ui.text.platform.AndroidParagraphIntrinsics$resolveTypeface$1
            {
                super(4);
            }

            @Override // defpackage.w44
            public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return m112invokeDPcqOEQ((uu3) obj, (pv3) obj2, ((mv3) obj3).a, ((ov3) obj4).a);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke-DPcqOEQ, reason: not valid java name */
            public final Typeface m112invokeDPcqOEQ(@Nullable uu3 uu3Var, @NotNull pv3 pv3Var, int i5, int i6) {
                pv3Var.getClass();
                androidx.compose.ui.text.font.a aVar = (androidx.compose.ui.text.font.a) this.this$0.c;
                aVar.getClass();
                js7 js7Var = aVar.b;
                js7Var.getClass();
                pv3 pv3VarA = js7Var.a(pv3Var);
                aVar.a.getClass();
                ana anaVar = new ana(aVar.a(new dna(uu3Var, pv3VarA, i5, i6, null)));
                this.this$0.g.add(anaVar);
                return (Typeface) anaVar.b;
            }
        };
        long j2 = wq9Var.b;
        vh0 vh0Var2 = wq9Var.f4515i;
        long j3 = wq9Var.l;
        androidx.compose.ui.text.style.a aVar = wq9Var.a;
        String str2 = wq9Var.g;
        qx5 qx5Var2 = wq9Var.k;
        z9a z9aVar = wq9Var.j;
        long j4 = wq9Var.f4514h;
        long jB = cba.b(j2);
        int i5 = i3;
        if (dba.a(jB, 4294967296L)) {
            hmVar.setTextSize(xe2Var.C(j2));
        } else if (dba.a(jB, 8589934592L)) {
            hmVar.setTextSize(cba.c(j2) * hmVar.getTextSize());
        }
        if (jr0.A(wq9Var)) {
            uu3 uu3Var = wq9Var.f;
            pv3 pv3Var = wq9Var.c;
            pv3Var = pv3Var == null ? pv3.d : pv3Var;
            mv3 mv3Var = wq9Var.d;
            mv3 mv3Var2 = new mv3(mv3Var != null ? mv3Var.a : 0);
            ov3 ov3Var = wq9Var.e;
            hmVar.setTypeface((Typeface) w44Var.invoke(uu3Var, pv3Var, mv3Var2, new ov3(ov3Var != null ? ov3Var.a : 1)));
        }
        if (qx5Var2 != null && !qx5Var2.equals(te6.g0())) {
            ux5.a.b(hmVar, qx5Var2);
        }
        if (dba.a(cba.b(j4), 8589934592L)) {
            hmVar.setLetterSpacing(cba.c(j4));
        }
        if (str2 != null && !str2.equals("")) {
            hmVar.setFontFeatureSettings(str2);
        }
        if (z9aVar != null && !z9aVar.equals(z9a.c)) {
            hmVar.setTextScaleX(hmVar.getTextScaleX() * z9aVar.a);
            hmVar.setTextSkewX(hmVar.getTextSkewX() + z9aVar.b);
        }
        hmVar.a(aVar.a());
        int i6 = mm9.d;
        hmVar.setShader(null);
        hmVar.b(wq9Var.n);
        hmVar.c(wq9Var.m);
        long j5 = (!dba.a(cba.b(j4), 4294967296L) || cba.c(j4) == 0.0f) ? cba.c : j4;
        long j6 = kd1.b(j3, kd1.f3478h) ? kd1.f3479i : j3;
        if (vh0Var2 == null) {
            vh0Var = vh0Var2;
            zEquals = false;
        } else {
            vh0Var = vh0Var2;
            zEquals = Float.valueOf(vh0Var.a).equals(Float.valueOf(0.0f));
        }
        wq9 wq9Var2 = new wq9(0L, 0L, null, null, null, null, null, j5, zEquals ? null : vh0Var, null, null, j6, null, null, 13951);
        float textSize = hmVar.getTextSize();
        ArrayList arrayListB0 = CollectionsKt.b0(list, kotlin.collections.a.b(new ro(wq9Var2, 0, str.length())));
        if (arrayListB0.isEmpty() && arrayList.isEmpty() && Intrinsics.b(sk7Var.d, aaa.c) && ju1.E(sk7Var.c)) {
            charSequence = str;
        } else {
            SpannableString spannableString = new SpannableString(str);
            long j7 = sk7Var.c;
            long jB2 = cba.b(j7);
            float fC2 = dba.a(jB2, 4294967296L) ? xe2Var.C(j7) : dba.a(jB2, 8589934592L) ? cba.c(j7) * textSize : Float.NaN;
            if (Float.isNaN(fC2)) {
                i2 = 0;
            } else {
                i2 = 0;
                spannableString.setSpan(new qs5(fC2), 0, spannableString.length(), 33);
            }
            aaa aaaVar = sk7Var.d;
            if (aaaVar != null) {
                long j8 = aaaVar.b;
                long j9 = aaaVar.a;
                if ((!cba.a(j9, ju1.A(i2)) || !cba.a(j8, ju1.A(i2))) && !ju1.E(j9) && !ju1.E(j8)) {
                    long jB3 = cba.b(j9);
                    if (dba.a(jB3, 4294967296L)) {
                        fC = xe2Var.C(j9);
                        j = 8589934592L;
                    } else {
                        j = 8589934592L;
                        fC = dba.a(jB3, 8589934592L) ? cba.c(j9) * textSize : 0.0f;
                    }
                    long jB4 = cba.b(j8);
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(dba.a(jB4, 4294967296L) ? xe2Var.C(j8) : dba.a(jB4, j) ? cba.c(j8) * textSize : 0.0f)), 0, spannableString.length(), 33);
                }
            }
            androidx.compose.ui.text.platform.extensions.a.d(spannableString, xaaVar, arrayListB0, xe2Var, w44Var);
            charSequence = spannableString;
            if (arrayList.size() > 0) {
                if (((ro) arrayList.get(0)).a == null) {
                    throw null;
                }
                j2b.c();
                throw null;
            }
        }
        this.e = charSequence;
        this.f = new androidx.compose.ui.text.android.a(i5, charSequence, hmVar);
    }

    public final float a() {
        return ((Number) this.f.c.getValue()).floatValue();
    }

    public final float b() {
        return ((Number) this.f.b.getValue()).floatValue();
    }
}
