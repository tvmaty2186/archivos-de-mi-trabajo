package defpackage;

import android.content.Context;
import android.graphics.Color;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ld1 extends hn {
    public final wv6 e;
    public final ReactApplicationContext f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3553h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3554i;
    public int j;
    public ReadableMap k;
    public boolean l;

    public ld1(ReadableMap readableMap, wv6 wv6Var, ReactApplicationContext reactApplicationContext) {
        readableMap.getClass();
        this.e = wv6Var;
        this.f = reactApplicationContext;
        f(readableMap);
    }

    @Override // defpackage.hn
    public final String c() {
        int i2 = this.d;
        int i3 = this.g;
        int i4 = this.f3553h;
        int i5 = this.f3554i;
        int i6 = this.j;
        StringBuilder sbM = jl5.m(i2, i3, "ColorAnimatedNode[", "]: r: ", "  g: ");
        dv9.r(i4, i5, " b: ", " a: ", sbM);
        sbM.append(i6);
        return sbM.toString();
    }

    public final int e() {
        g();
        int i2 = this.g;
        wv6 wv6Var = this.e;
        eza ezaVar = (eza) wv6Var.i(i2);
        eza ezaVar2 = (eza) wv6Var.i(this.f3553h);
        eza ezaVar3 = (eza) wv6Var.i(this.f3554i);
        eza ezaVar4 = (eza) wv6Var.i(this.j);
        return (Math.max(0, Math.min(255, m96.b((ezaVar4 != null ? ezaVar4.e : 0.0d) * 255.0d))) << 24) | (Math.max(0, Math.min(255, m96.b(ezaVar != null ? ezaVar.e : 0.0d))) << 16) | (Math.max(0, Math.min(255, m96.b(ezaVar2 != null ? ezaVar2.e : 0.0d))) << 8) | Math.max(0, Math.min(255, m96.b(ezaVar3 != null ? ezaVar3.e : 0.0d)));
    }

    public final void f(ReadableMap readableMap) {
        if (readableMap == null) {
            this.g = 0;
            this.f3553h = 0;
            this.f3554i = 0;
            this.j = 0;
            this.k = null;
            this.l = false;
            return;
        }
        this.g = readableMap.getInt("r");
        this.f3553h = readableMap.getInt("g");
        this.f3554i = readableMap.getInt("b");
        this.j = readableMap.getInt("a");
        this.k = readableMap.getMap("nativeColor");
        this.l = false;
        g();
    }

    public final void g() {
        Integer color;
        if (this.k == null || this.l) {
            return;
        }
        Context currentActivity = this.f.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = yk7.t(this);
        }
        if (currentActivity == null || (color = ColorPropConverter.getColor(this.k, currentActivity)) == null) {
            return;
        }
        int iIntValue = color.intValue();
        int i2 = this.g;
        wv6 wv6Var = this.e;
        eza ezaVar = (eza) wv6Var.i(i2);
        eza ezaVar2 = (eza) wv6Var.i(this.f3553h);
        eza ezaVar3 = (eza) wv6Var.i(this.f3554i);
        eza ezaVar4 = (eza) wv6Var.i(this.j);
        if (ezaVar != null) {
            ezaVar.e = Color.red(iIntValue);
        }
        if (ezaVar2 != null) {
            ezaVar2.e = Color.green(iIntValue);
        }
        if (ezaVar3 != null) {
            ezaVar3.e = Color.blue(iIntValue);
        }
        if (ezaVar4 != null) {
            ezaVar4.e = ((double) Color.alpha(iIntValue)) / 255.0d;
        }
        this.l = true;
    }
}
