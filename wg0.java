package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class wg0 implements Cloneable {
    public int a;
    public int d;
    public int e;
    public boolean j;
    public boolean o;
    public boolean p;
    public boolean r;
    public pv2 b = pv2.e;
    public Priority c = Priority.NORMAL;
    public boolean f = true;
    public int g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4489h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ll5 f4490i = n83.b;
    public boolean k = true;
    public ih7 l = new ih7();
    public ux0 m = new ux0(0);
    public Class n = Object.class;
    public boolean q = true;

    public static boolean n(int i2, int i3) {
        return (i2 & i3) != 0;
    }

    public final wg0 A(m31 m31Var) {
        uz2 uz2Var = uz2.e;
        if (this.p) {
            return clone().A(m31Var);
        }
        j(uz2Var);
        return B(m31Var);
    }

    public wg0 B(via viaVar) {
        return C(viaVar, true);
    }

    public final wg0 C(via viaVar, boolean z) {
        if (this.p) {
            return clone().C(viaVar, z);
        }
        v03 v03Var = new v03(viaVar, z);
        D(Bitmap.class, viaVar, z);
        D(Drawable.class, v03Var, z);
        D(BitmapDrawable.class, v03Var, z);
        D(q84.class, new s84(viaVar), z);
        w();
        return this;
    }

    public final wg0 D(Class cls, via viaVar, boolean z) {
        if (this.p) {
            return clone().D(cls, viaVar, z);
        }
        in7.p(viaVar);
        this.m.put(cls, viaVar);
        int i2 = this.a;
        this.k = true;
        this.a = 67584 | i2;
        this.q = false;
        if (z) {
            this.a = i2 | 198656;
            this.j = true;
        }
        w();
        return this;
    }

    public wg0 E(via... viaVarArr) {
        if (viaVarArr.length > 1) {
            return C(new kq6(viaVarArr), true);
        }
        if (viaVarArr.length == 1) {
            return B(viaVarArr[0]);
        }
        w();
        return this;
    }

    public wg0 F() {
        if (this.p) {
            return clone().F();
        }
        this.r = true;
        this.a |= ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
        w();
        return this;
    }

    public wg0 a(wg0 wg0Var) {
        if (this.p) {
            return clone().a(wg0Var);
        }
        int i2 = wg0Var.a;
        if (n(wg0Var.a, ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES)) {
            this.r = wg0Var.r;
        }
        if (n(wg0Var.a, 4)) {
            this.b = wg0Var.b;
        }
        if (n(wg0Var.a, 8)) {
            this.c = wg0Var.c;
        }
        if (n(wg0Var.a, 16)) {
            this.d = 0;
            this.a &= -33;
        }
        if (n(wg0Var.a, 32)) {
            this.d = wg0Var.d;
            this.a &= -17;
        }
        if (n(wg0Var.a, 64)) {
            this.e = 0;
            this.a &= -129;
        }
        if (n(wg0Var.a, 128)) {
            this.e = wg0Var.e;
            this.a &= -65;
        }
        if (n(wg0Var.a, 256)) {
            this.f = wg0Var.f;
        }
        if (n(wg0Var.a, 512)) {
            this.f4489h = wg0Var.f4489h;
            this.g = wg0Var.g;
        }
        if (n(wg0Var.a, 1024)) {
            this.f4490i = wg0Var.f4490i;
        }
        if (n(wg0Var.a, 4096)) {
            this.n = wg0Var.n;
        }
        if (n(wg0Var.a, 8192)) {
            this.a &= -16385;
        }
        if (n(wg0Var.a, 16384)) {
            this.a &= -8193;
        }
        if (n(wg0Var.a, 65536)) {
            this.k = wg0Var.k;
        }
        if (n(wg0Var.a, 131072)) {
            this.j = wg0Var.j;
        }
        if (n(wg0Var.a, VttCssStyle.STYLE_HAS_SHADOW_WIDTH)) {
            this.m.putAll(wg0Var.m);
            this.q = wg0Var.q;
        }
        if (!this.k) {
            this.m.clear();
            int i3 = this.a;
            this.j = false;
            this.a = i3 & (-133121);
            this.q = true;
        }
        this.a |= wg0Var.a;
        this.l.b.h(wg0Var.l.b);
        w();
        return this;
    }

    public wg0 b() {
        if (!this.o || this.p) {
            this.p = true;
            return o();
        }
        j2b.h("You cannot auto lock an already locked options object, try clone() first");
        return null;
    }

    public wg0 c() {
        uz2 uz2Var = uz2.b;
        return A(new m31());
    }

    @Override // 
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public wg0 clone() {
        try {
            wg0 wg0Var = (wg0) super.clone();
            ih7 ih7Var = new ih7();
            wg0Var.l = ih7Var;
            ih7Var.b.h(this.l.b);
            ux0 ux0Var = new ux0(0);
            wg0Var.m = ux0Var;
            ux0Var.putAll(this.m);
            wg0Var.o = false;
            wg0Var.p = false;
            return wg0Var;
        } catch (CloneNotSupportedException e) {
            kd4.k(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wg0)) {
            return false;
        }
        wg0 wg0Var = (wg0) obj;
        return Float.compare(1.0f, 1.0f) == 0 && this.d == wg0Var.d && this.e == wg0Var.e && this.f == wg0Var.f && this.g == wg0Var.g && this.f4489h == wg0Var.f4489h && this.j == wg0Var.j && this.k == wg0Var.k && this.b.equals(wg0Var.b) && this.c == wg0Var.c && this.l.equals(wg0Var.l) && this.m.equals(wg0Var.m) && this.n.equals(wg0Var.n) && hya.m(this.f4490i, wg0Var.f4490i);
    }

    public wg0 f(Class cls) {
        if (this.p) {
            return clone().f(cls);
        }
        this.n = cls;
        this.a |= 4096;
        w();
        return this;
    }

    public wg0 g() {
        return x(wz2.f4530i, Boolean.FALSE);
    }

    public wg0 h(pv2 pv2Var) {
        if (this.p) {
            return clone().h(pv2Var);
        }
        this.b = pv2Var;
        this.a |= 4;
        w();
        return this;
    }

    public final int hashCode() {
        return hya.Q(hya.Q(hya.Q(hya.Q(hya.Q(hya.Q(hya.Q(hya.P(0, hya.P(0, hya.P(this.k ? 1 : 0, hya.P(this.j ? 1 : 0, hya.P(this.f4489h, hya.P(this.g, hya.P(this.f ? 1 : 0, hya.Q(hya.P(0, hya.Q(hya.P(this.e, hya.Q(hya.P(this.d, hya.P(Float.floatToIntBits(1.0f), 17)), null)), null)), null)))))))), this.b), this.c), this.l), this.m), this.n), this.f4490i), null);
    }

    public wg0 i() {
        return x(z84.b, Boolean.TRUE);
    }

    public wg0 j(uz2 uz2Var) {
        return x(uz2.f4327h, uz2Var);
    }

    public wg0 k() {
        return x(ym0.b, 85);
    }

    public wg0 l(int i2) {
        if (this.p) {
            return clone().l(i2);
        }
        this.d = i2;
        this.a = (this.a | 32) & (-17);
        w();
        return this;
    }

    public wg0 m(DecodeFormat decodeFormat) {
        in7.p(decodeFormat);
        return x(wz2.f, decodeFormat).x(z84.a, decodeFormat);
    }

    public wg0 o() {
        this.o = true;
        return this;
    }

    public wg0 p() {
        return s(uz2.e, new m31());
    }

    public wg0 q() {
        wg0 wg0VarS = s(uz2.d, new n31());
        wg0VarS.q = true;
        return wg0VarS;
    }

    public wg0 r() {
        wg0 wg0VarS = s(uz2.c, new dp3());
        wg0VarS.q = true;
        return wg0VarS;
    }

    public final wg0 s(uz2 uz2Var, on0 on0Var) {
        if (this.p) {
            return clone().s(uz2Var, on0Var);
        }
        j(uz2Var);
        return C(on0Var, false);
    }

    public wg0 t(int i2, int i3) {
        if (this.p) {
            return clone().t(i2, i3);
        }
        this.f4489h = i2;
        this.g = i3;
        this.a |= 512;
        w();
        return this;
    }

    public wg0 u(int i2) {
        if (this.p) {
            return clone().u(i2);
        }
        this.e = i2;
        this.a = (this.a | 128) & (-65);
        w();
        return this;
    }

    public wg0 v(Priority priority) {
        if (this.p) {
            return clone().v(priority);
        }
        in7.q(priority, "Argument must not be null");
        this.c = priority;
        this.a |= 8;
        w();
        return this;
    }

    public final void w() {
        if (this.o) {
            j2b.h("You cannot modify locked T, consider clone()");
        }
    }

    public wg0 x(eh7 eh7Var, Object obj) {
        if (this.p) {
            return clone().x(eh7Var, obj);
        }
        in7.p(eh7Var);
        in7.p(obj);
        this.l.b.put(eh7Var, obj);
        w();
        return this;
    }

    public wg0 y(ll5 ll5Var) {
        if (this.p) {
            return clone().y(ll5Var);
        }
        this.f4490i = ll5Var;
        this.a |= 1024;
        w();
        return this;
    }

    public wg0 z(boolean z) {
        if (this.p) {
            return clone().z(true);
        }
        this.f = !z;
        this.a |= 256;
        w();
        return this;
    }
}
