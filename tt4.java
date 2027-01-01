package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.widget.ImageView;
import coil.request.CachePolicy;
import coil.size.Precision;
import coil.size.Scale;
import coil.size.a;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class tt4 {
    public final Context a;
    public ma2 b;
    public Object c;
    public r7a d;
    public Precision e;
    public final List f;
    public final yh4 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f4229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4230i;
    public Boolean j;
    public final boolean k;
    public final si5 l;
    public rm9 m;
    public Scale n;
    public qr5 o;
    public rm9 p;
    public Scale q;

    public tt4(vt4 vt4Var, Context context) {
        this.a = context;
        this.b = vt4Var.z;
        this.c = vt4Var.b;
        this.d = vt4Var.c;
        pc2 pc2Var = vt4Var.y;
        this.e = pc2Var.c;
        this.f = vt4Var.f;
        this.g = vt4Var.f4416h.i();
        this.f4229h = b.r(vt4Var.f4417i.a);
        this.f4230i = vt4Var.j;
        this.j = pc2Var.d;
        this.k = vt4Var.m;
        vk7 vk7Var = vt4Var.x;
        vk7Var.getClass();
        this.l = new si5(vk7Var);
        this.m = pc2Var.a;
        this.n = pc2Var.b;
        if (vt4Var.a == context) {
            this.o = vt4Var.u;
            this.p = vt4Var.v;
            this.q = vt4Var.w;
        } else {
            this.o = null;
            this.p = null;
            this.q = null;
        }
    }

    public final vt4 a() {
        ns1 ns1Var;
        Object obj;
        ImageView imageView;
        Object obj2 = this.c;
        if (obj2 == null) {
            obj2 = nl4.c;
        }
        Object obj3 = obj2;
        r7a r7aVar = this.d;
        ma2 ma2Var = this.b;
        Bitmap.Config config = ma2Var.g;
        Precision precision = this.e;
        if (precision == null) {
            precision = ma2Var.f;
        }
        Precision precision2 = precision;
        c67 c67Var = ma2Var.e;
        yh4 yh4Var = this.g;
        zh4 zh4VarE = yh4Var != null ? yh4Var.e() : null;
        if (zh4VarE == null) {
            zh4VarE = i.c;
        } else {
            Bitmap.Config[] configArr = i.a;
        }
        zh4 zh4Var = zh4VarE;
        LinkedHashMap linkedHashMap = this.f4229h;
        m7a m7aVar = linkedHashMap != null ? new m7a(d94.T(linkedHashMap)) : null;
        if (m7aVar == null) {
            m7aVar = m7a.b;
        }
        m7a m7aVar2 = m7aVar;
        Boolean bool = this.j;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.b.f3627h;
        this.b.getClass();
        ma2 ma2Var2 = this.b;
        CachePolicy cachePolicy = ma2Var2.f3628i;
        CachePolicy cachePolicy2 = ma2Var2.j;
        CachePolicy cachePolicy3 = ma2Var2.k;
        ns1 ns1Var2 = ma2Var2.a;
        ns1 ns1Var3 = ma2Var2.b;
        ns1 ns1Var4 = ma2Var2.c;
        ns1 ns1Var5 = ma2Var2.d;
        qr5 lifecycle = this.o;
        Context context = this.a;
        if (lifecycle == null) {
            r7a r7aVar2 = this.d;
            ns1Var = ns1Var5;
            Object context2 = r7aVar2 instanceof qu4 ? ((qu4) r7aVar2).b.getContext() : context;
            while (true) {
                if (context2 instanceof ds5) {
                    lifecycle = ((ds5) context2).getLifecycle();
                    break;
                }
                if (!(context2 instanceof ContextWrapper)) {
                    lifecycle = null;
                    break;
                }
                context2 = ((ContextWrapper) context2).getBaseContext();
            }
            if (lifecycle == null) {
                lifecycle = ca4.b;
            }
        } else {
            ns1Var = ns1Var5;
        }
        qr5 qr5Var = lifecycle;
        rm9 vw2Var = this.m;
        if (vw2Var == null && (vw2Var = this.p) == null) {
            r7a r7aVar3 = this.d;
            if (r7aVar3 instanceof qu4) {
                ImageView imageView2 = ((qu4) r7aVar3).b;
                ImageView.ScaleType scaleType = imageView2.getScaleType();
                obj = obj3;
                if (scaleType == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.MATRIX) {
                    jm9 jm9Var = jm9.c;
                    vw2Var = new mn8();
                } else {
                    vw2Var = new a(imageView2);
                }
            } else {
                obj = obj3;
                vw2Var = new vw2(context);
            }
        } else {
            obj = obj3;
        }
        rm9 rm9Var = vw2Var;
        Scale scale = this.n;
        if (scale == null && (scale = this.q) == null) {
            rm9 rm9Var2 = this.m;
            vdb vdbVar = rm9Var2 instanceof vdb ? (vdb) rm9Var2 : null;
            if (vdbVar != null) {
                imageView = ((a) vdbVar).a;
            } else {
                r7a r7aVar4 = this.d;
                qu4 qu4Var = r7aVar4 instanceof qu4 ? (qu4) r7aVar4 : null;
                imageView = qu4Var != null ? qu4Var.b : null;
            }
            if (imageView != null) {
                Bitmap.Config[] configArr2 = i.a;
                ImageView.ScaleType scaleType2 = imageView.getScaleType();
                int i2 = scaleType2 == null ? -1 : h.$EnumSwitchMapping$1[scaleType2.ordinal()];
                scale = (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) ? Scale.FIT : Scale.FILL;
            } else {
                scale = Scale.FIT;
            }
        }
        Scale scale2 = scale;
        si5 si5Var = this.l;
        vk7 vk7Var = si5Var != null ? new vk7(d94.T((LinkedHashMap) si5Var.b)) : null;
        if (vk7Var == null) {
            vk7Var = vk7.b;
        }
        return new vt4(context, obj, r7aVar, config, precision2, this.f, c67Var, zh4Var, m7aVar2, this.f4230i, zBooleanValue, false, this.k, cachePolicy, cachePolicy2, cachePolicy3, ns1Var2, ns1Var3, ns1Var4, ns1Var, qr5Var, rm9Var, scale2, vk7Var, new pc2(this.m, this.n, this.e, this.j), this.b);
    }

    public tt4(Context context) {
        this.a = context;
        this.b = g.a;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = EmptyList.INSTANCE;
        this.g = null;
        this.f4229h = null;
        this.f4230i = true;
        this.j = null;
        this.k = true;
        this.l = null;
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = null;
    }
}
