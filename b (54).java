package io.bidmachine.media3.common;

import android.text.TextUtils;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.android.gms.ads.AdError;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.f1;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.tiktok.util.TTConst;
import com.unity3d.ads.BuildConfig;
import defpackage.a53;
import defpackage.bxb;
import defpackage.cy2;
import defpackage.do3;
import defpackage.ho3;
import defpackage.hw0;
import defpackage.j2b;
import defpackage.js1;
import defpackage.jya;
import defpackage.mx3;
import defpackage.pd1;
import defpackage.rk6;
import defpackage.uj6;
import defpackage.v10;
import defpackage.xm5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class b {
    public final int A;
    public final pd1 B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public int N;
    public final String a;
    public final String b;
    public final ImmutableList c;
    public final String d;
    public final int e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3204h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3205i;
    public final int j;
    public final String k;
    public final uj6 l;
    public final String m;
    public final String n;
    public final int o;
    public final int p;
    public final List q;
    public final DrmInitData r;
    public final long s;
    public final boolean t;
    public final int u;
    public final int v;
    public final float w;
    public final int x;
    public final float y;
    public final byte[] z;

    static {
        new mx3().a();
        jya.J(0);
        jya.J(1);
        jya.J(2);
        jya.J(3);
        jya.J(4);
        js1.p(5, 6, 7, 8, 9);
        js1.p(10, 11, 12, 13, 14);
        js1.p(15, 16, 17, 18, 19);
        js1.p(20, 21, 22, 23, 24);
        js1.p(25, 26, 27, 28, 29);
        js1.p(30, 31, 32, 33, 34);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(mx3 mx3Var) {
        boolean z;
        String str;
        this.a = mx3Var.a;
        String strP = jya.P(mx3Var.d);
        this.d = strP;
        if (mx3Var.c.isEmpty() && mx3Var.b != null) {
            this.c = ImmutableList.of(new xm5(strP, mx3Var.b));
            this.b = mx3Var.b;
        } else if (mx3Var.c.isEmpty() || mx3Var.b != null) {
            if (!mx3Var.c.isEmpty() || mx3Var.b != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= mx3Var.c.size()) {
                        z = false;
                        break;
                    } else {
                        if (((xm5) mx3Var.c.get(i2)).b.equals(mx3Var.b)) {
                            z = true;
                            break;
                        }
                        i2++;
                    }
                }
            } else {
                z = true;
                break;
            }
            bxb.m(z);
            this.c = mx3Var.c;
            this.b = mx3Var.b;
        } else {
            ImmutableList immutableList = mx3Var.c;
            this.c = immutableList;
            int size = immutableList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    str = ((xm5) immutableList.get(0)).b;
                    break;
                }
                E e = immutableList.get(i3);
                i3++;
                xm5 xm5Var = (xm5) e;
                if (TextUtils.equals(xm5Var.a, strP)) {
                    str = xm5Var.b;
                    break;
                }
            }
            this.b = str;
        }
        this.e = mx3Var.e;
        bxb.l("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", mx3Var.g == 0 || (mx3Var.f & 32768) != 0);
        this.f = mx3Var.f;
        this.g = mx3Var.g;
        int i4 = mx3Var.f3678h;
        this.f3204h = i4;
        int i5 = mx3Var.f3679i;
        this.f3205i = i5;
        this.j = i5 != -1 ? i5 : i4;
        this.k = mx3Var.j;
        this.l = mx3Var.k;
        this.m = mx3Var.l;
        this.n = mx3Var.m;
        this.o = mx3Var.n;
        this.p = mx3Var.o;
        List list = mx3Var.p;
        this.q = list == null ? Collections.EMPTY_LIST : list;
        DrmInitData drmInitData = mx3Var.q;
        this.r = drmInitData;
        this.s = mx3Var.r;
        this.t = mx3Var.s;
        this.u = mx3Var.t;
        this.v = mx3Var.u;
        this.w = mx3Var.v;
        int i6 = mx3Var.w;
        this.x = i6 == -1 ? 0 : i6;
        float f = mx3Var.x;
        this.y = f == -1.0f ? 1.0f : f;
        this.z = mx3Var.y;
        this.A = mx3Var.z;
        this.B = mx3Var.A;
        this.C = mx3Var.B;
        this.D = mx3Var.C;
        this.E = mx3Var.D;
        this.F = mx3Var.E;
        int i7 = mx3Var.F;
        this.G = i7 == -1 ? 0 : i7;
        int i8 = mx3Var.G;
        this.H = i8 != -1 ? i8 : 0;
        this.I = mx3Var.H;
        this.J = mx3Var.I;
        this.K = mx3Var.J;
        this.L = mx3Var.K;
        int i9 = mx3Var.L;
        if (i9 != 0 || drmInitData == null) {
            this.M = i9;
        } else {
            this.M = 1;
        }
    }

    public static String c(b bVar) {
        int i2;
        String str;
        String strK;
        String str2;
        if (bVar == null) {
            return "null";
        }
        int i3 = bVar.e;
        ImmutableList immutableList = bVar.c;
        String str3 = bVar.d;
        int i4 = bVar.E;
        int i5 = bVar.D;
        int i6 = bVar.C;
        float f = bVar.w;
        pd1 pd1Var = bVar.B;
        float f2 = bVar.y;
        int i7 = bVar.v;
        int i8 = bVar.u;
        DrmInitData drmInitData = bVar.r;
        String str4 = bVar.k;
        int i9 = bVar.j;
        String str5 = bVar.m;
        int i10 = bVar.f;
        a53 a53Var = new a53(String.valueOf(','), 2);
        StringBuilder sbN = js1.n("id=");
        sbN.append(bVar.a);
        sbN.append(", mimeType=");
        sbN.append(bVar.n);
        if (str5 != null) {
            sbN.append(", container=");
            sbN.append(str5);
        }
        int i11 = -1;
        if (i9 != -1) {
            sbN.append(", bitrate=");
            sbN.append(i9);
        }
        if (str4 != null) {
            sbN.append(", codecs=");
            sbN.append(str4);
        }
        if (drmInitData != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i12 = 0;
            while (i12 < drmInitData.schemeDataCount) {
                UUID uuid = drmInitData.get(i12).uuid;
                if (uuid.equals(hw0.b)) {
                    linkedHashSet.add(C.CENC_TYPE_cenc);
                } else if (uuid.equals(hw0.c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(hw0.e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(hw0.d)) {
                    linkedHashSet.add("widevine");
                } else {
                    if (uuid.equals(hw0.a)) {
                        linkedHashSet.add("universal");
                    } else {
                        linkedHashSet.add("unknown (" + uuid + ")");
                    }
                    i12++;
                    drmInitData = drmInitData;
                }
                i12++;
                drmInitData = drmInitData;
            }
            sbN.append(", drm=[");
            a53Var.c(sbN, linkedHashSet.iterator());
            sbN.append(']');
            i11 = -1;
        }
        if (i8 != i11 && i7 != i11) {
            v10.p(i8, i7, ", res=", "x", sbN);
        }
        double d = f2;
        int i13 = cy2.a;
        if (Math.copySign(d - 1.0d, 1.0d) > 0.001d && d != 1.0d && (!Double.isNaN(d) || !Double.isNaN(1.0d))) {
            sbN.append(", par=");
            Object[] objArr = {Float.valueOf(f2)};
            int i14 = jya.a;
            sbN.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (pd1Var != null) {
            int i15 = pd1Var.f;
            int i16 = pd1Var.e;
            if ((i16 != -1 && i15 != -1) || pd1Var.d()) {
                sbN.append(", color=");
                if (pd1Var.d()) {
                    String strB = pd1.b(pd1Var.a);
                    String strA = pd1.a(pd1Var.b);
                    String strC = pd1.c(pd1Var.c);
                    Locale locale = Locale.US;
                    strK = do3.k(strB, "/", strA, "/", strC);
                } else {
                    strK = "NA/NA/NA";
                }
                if (i16 == -1 || i15 == -1) {
                    str2 = "NA/NA";
                } else {
                    str2 = i16 + "/" + i15;
                }
                sbN.append(strK + "/" + str2);
            }
        }
        if (f != -1.0f) {
            sbN.append(", fps=");
            sbN.append(f);
        }
        if (i6 != -1) {
            sbN.append(", maxSubLayers=");
            sbN.append(i6);
        }
        if (i5 != -1) {
            sbN.append(", channels=");
            sbN.append(i5);
        }
        if (i4 != -1) {
            sbN.append(", sample_rate=");
            sbN.append(i4);
        }
        if (str3 != null) {
            sbN.append(", language=");
            sbN.append(str3);
        }
        if (!immutableList.isEmpty()) {
            sbN.append(", labels=[");
            a53Var.c(sbN, f1.c(immutableList, new ho3(15)).iterator());
            sbN.append("]");
        }
        if (i3 != 0) {
            sbN.append(", selectionFlags=[");
            int i17 = jya.a;
            ArrayList arrayList = new ArrayList();
            if ((i3 & 4) != 0) {
                arrayList.add(TTConst.TRACK_TYPE_AUTO);
            }
            if ((i3 & 1) != 0) {
                arrayList.add(BuildConfig.FLAVOR);
            }
            if ((i3 & 2) != 0) {
                arrayList.add("forced");
            }
            a53Var.c(sbN, arrayList.iterator());
            sbN.append("]");
        }
        if (i10 != 0) {
            sbN.append(", roleFlags=[");
            int i18 = jya.a;
            ArrayList arrayList2 = new ArrayList();
            if ((i10 & 1) != 0) {
                arrayList2.add("main");
            }
            if ((i10 & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((i10 & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((i10 & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((i10 & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((i10 & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((i10 & 64) != 0) {
                arrayList2.add("caption");
            }
            i2 = i10;
            if ((i2 & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((i2 & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((i2 & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((i2 & 1024) != 0) {
                arrayList2.add("describes-music");
            }
            if ((i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((i2 & 4096) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((i2 & 8192) != 0) {
                arrayList2.add("easy-read");
            }
            if ((i2 & 16384) != 0) {
                arrayList2.add("trick-play");
            }
            if ((i2 & 32768) != 0) {
                arrayList2.add("auxiliary");
            }
            a53Var.c(sbN, arrayList2.iterator());
            sbN.append("]");
        } else {
            i2 = i10;
        }
        if ((i2 & 32768) != 0) {
            sbN.append(", auxiliaryTrackType=");
            int i19 = bVar.g;
            int i20 = jya.a;
            if (i19 == 0) {
                str = AdError.UNDEFINED_DOMAIN;
            } else if (i19 == 1) {
                str = "original";
            } else if (i19 == 2) {
                str = "depth-linear";
            } else if (i19 == 3) {
                str = "depth-inverse";
            } else {
                if (i19 != 4) {
                    j2b.h("Unsupported auxiliary track type");
                    return null;
                }
                str = "depth metadata";
            }
            sbN.append(str);
        }
        return sbN.toString();
    }

    public final mx3 a() {
        mx3 mx3Var = new mx3();
        mx3Var.a = this.a;
        mx3Var.b = this.b;
        mx3Var.c = this.c;
        mx3Var.d = this.d;
        mx3Var.e = this.e;
        mx3Var.f = this.f;
        mx3Var.f3678h = this.f3204h;
        mx3Var.f3679i = this.f3205i;
        mx3Var.j = this.k;
        mx3Var.k = this.l;
        mx3Var.l = this.m;
        mx3Var.m = this.n;
        mx3Var.n = this.o;
        mx3Var.o = this.p;
        mx3Var.p = this.q;
        mx3Var.q = this.r;
        mx3Var.r = this.s;
        mx3Var.s = this.t;
        mx3Var.t = this.u;
        mx3Var.u = this.v;
        mx3Var.v = this.w;
        mx3Var.w = this.x;
        mx3Var.x = this.y;
        mx3Var.y = this.z;
        mx3Var.z = this.A;
        mx3Var.A = this.B;
        mx3Var.B = this.C;
        mx3Var.C = this.D;
        mx3Var.D = this.E;
        mx3Var.E = this.F;
        mx3Var.F = this.G;
        mx3Var.G = this.H;
        mx3Var.H = this.I;
        mx3Var.I = this.J;
        mx3Var.J = this.K;
        mx3Var.K = this.L;
        mx3Var.L = this.M;
        return mx3Var;
    }

    public final boolean b(b bVar) {
        List list = this.q;
        if (list.size() != bVar.q.size()) {
            return false;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (!Arrays.equals((byte[]) list.get(i2), (byte[]) bVar.q.get(i2))) {
                return false;
            }
        }
        return true;
    }

    public final b d(b bVar) {
        String str;
        if (this == bVar) {
            return this;
        }
        int i2 = rk6.i(this.n);
        String str2 = bVar.a;
        ImmutableList immutableList = bVar.c;
        int i3 = bVar.K;
        int i4 = bVar.L;
        String str3 = bVar.b;
        if (str3 == null) {
            str3 = this.b;
        }
        if (immutableList.isEmpty()) {
            immutableList = this.c;
        }
        if ((i2 != 3 && i2 != 1) || (str = bVar.d) == null) {
            str = this.d;
        }
        int i5 = this.f3204h;
        if (i5 == -1) {
            i5 = bVar.f3204h;
        }
        int i6 = this.f3205i;
        if (i6 == -1) {
            i6 = bVar.f3205i;
        }
        String str4 = this.k;
        if (str4 == null) {
            String strV = jya.v(bVar.k, i2);
            if (jya.Z(strV).length == 1) {
                str4 = strV;
            }
        }
        uj6 uj6VarB = bVar.l;
        uj6 uj6Var = this.l;
        if (uj6Var != null) {
            uj6VarB = uj6Var.b(uj6VarB);
        }
        float f = this.w;
        if (f == -1.0f && i2 == 2) {
            f = bVar.w;
        }
        int i7 = this.e | bVar.e;
        int i8 = this.f | bVar.f;
        DrmInitData drmInitDataCreateSessionCreationData = DrmInitData.createSessionCreationData(bVar.r, this.r);
        mx3 mx3VarA = a();
        mx3VarA.a = str2;
        mx3VarA.b = str3;
        mx3VarA.c = ImmutableList.copyOf((Collection) immutableList);
        mx3VarA.d = str;
        mx3VarA.e = i7;
        mx3VarA.f = i8;
        mx3VarA.f3678h = i5;
        mx3VarA.f3679i = i6;
        mx3VarA.j = str4;
        mx3VarA.k = uj6VarB;
        mx3VarA.q = drmInitDataCreateSessionCreationData;
        mx3VarA.v = f;
        mx3VarA.J = i3;
        mx3VarA.K = i4;
        return new b(mx3VarA);
    }

    public final boolean equals(Object obj) {
        int i2;
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        int i3 = this.N;
        return (i3 == 0 || (i2 = bVar.N) == 0 || i3 == i2) && this.e == bVar.e && this.f == bVar.f && this.g == bVar.g && this.f3204h == bVar.f3204h && this.f3205i == bVar.f3205i && this.o == bVar.o && this.s == bVar.s && this.u == bVar.u && this.v == bVar.v && this.x == bVar.x && this.A == bVar.A && this.C == bVar.C && this.D == bVar.D && this.E == bVar.E && this.F == bVar.F && this.G == bVar.G && this.H == bVar.H && this.I == bVar.I && this.K == bVar.K && this.L == bVar.L && this.M == bVar.M && Float.compare(this.w, bVar.w) == 0 && Float.compare(this.y, bVar.y) == 0 && Objects.equals(this.a, bVar.a) && Objects.equals(this.b, bVar.b) && this.c.equals(bVar.c) && Objects.equals(this.k, bVar.k) && Objects.equals(this.m, bVar.m) && Objects.equals(this.n, bVar.n) && Objects.equals(this.d, bVar.d) && Arrays.equals(this.z, bVar.z) && Objects.equals(this.l, bVar.l) && Objects.equals(this.B, bVar.B) && Objects.equals(this.r, bVar.r) && b(bVar);
    }

    public final int hashCode() {
        if (this.N == 0) {
            String str = this.a;
            int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.b;
            int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
            String str3 = this.d;
            int iHashCode3 = (((((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.f3204h) * 31) + this.f3205i) * 31;
            String str4 = this.k;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            uj6 uj6Var = this.l;
            int iHashCode5 = (iHashCode4 + (uj6Var == null ? 0 : uj6Var.hashCode())) * 961;
            String str5 = this.m;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.n;
            this.N = ((((((((((((((((((((((Float.floatToIntBits(this.y) + ((((Float.floatToIntBits(this.w) + ((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.o) * 31) + ((int) this.s)) * 31) + this.u) * 31) + this.v) * 31)) * 31) + this.x) * 31)) * 31) + this.A) * 31) + this.C) * 31) + this.D) * 31) + this.E) * 31) + this.F) * 31) + this.G) * 31) + this.H) * 31) + this.I) * 31) + this.K) * 31) + this.L) * 31) + this.M;
        }
        return this.N;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.m);
        sb.append(", ");
        sb.append(this.n);
        sb.append(", ");
        sb.append(this.k);
        sb.append(", ");
        sb.append(this.j);
        sb.append(", ");
        sb.append(this.d);
        sb.append(", [");
        sb.append(this.u);
        sb.append(", ");
        sb.append(this.v);
        sb.append(", ");
        sb.append(this.w);
        sb.append(", ");
        sb.append(this.B);
        sb.append("], [");
        sb.append(this.D);
        sb.append(", ");
        return js1.k(sb, "])", this.E);
    }
}
