package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ImageView;
import com.bumptech.glide.Priority;
import com.bumptech.glide.a;
import com.cicada.player.utils.webVtt.VttCssStyle;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class wu8 extends wg0 {
    public wu8 A;
    public final boolean B = true;
    public boolean C;
    public boolean D;
    public final Context s;
    public final mv8 t;
    public final Class u;
    public final h94 v;
    public j74 w;
    public Object x;
    public ArrayList y;
    public wu8 z;

    static {
    }

    public wu8(a aVar, mv8 mv8Var, Class cls, Context context) {
        rv8 rv8Var;
        this.t = mv8Var;
        this.u = cls;
        this.s = context;
        uy uyVar = mv8Var.a.c.f;
        j74 j74Var = (j74) uyVar.get(cls);
        if (j74Var == null) {
            for (Map.Entry entry : (oy) uyVar.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    j74Var = (j74) entry.getValue();
                }
            }
        }
        this.w = j74Var == null ? h94.k : j74Var;
        this.v = aVar.c;
        Iterator it = mv8Var.f3672i.iterator();
        while (it.hasNext()) {
            G((iv8) it.next());
        }
        synchronized (mv8Var) {
            rv8Var = mv8Var.j;
        }
        a(rv8Var);
    }

    public wu8 G(iv8 iv8Var) {
        if (this.p) {
            return clone().G(iv8Var);
        }
        if (iv8Var != null) {
            if (this.y == null) {
                this.y = new ArrayList();
            }
            this.y.add(iv8Var);
        }
        w();
        return this;
    }

    @Override // defpackage.wg0
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public wu8 a(wg0 wg0Var) {
        in7.p(wg0Var);
        return (wu8) super.a(wg0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final nu8 I(Object obj, q7a q7aVar, iv8 iv8Var, yu8 yu8Var, j74 j74Var, Priority priority, int i2, int i3, wg0 wg0Var, Executor executor) {
        yu8 yu8Var2;
        yu8 nb3Var;
        wg0 wg0Var2;
        nu8 aVar;
        Priority priority2;
        if (this.A != null) {
            nb3Var = new nb3(obj, yu8Var);
            yu8Var2 = nb3Var;
        } else {
            yu8Var2 = null;
            nb3Var = yu8Var;
        }
        wu8 wu8Var = this.z;
        if (wu8Var == null) {
            Context context = this.s;
            h94 h94Var = this.v;
            wg0Var2 = wg0Var;
            aVar = new com.bumptech.glide.request.a(context, h94Var, obj, this.x, this.u, wg0Var2, i2, i3, priority, q7aVar, iv8Var, this.y, nb3Var, h94Var.g, j74Var.a, executor);
        } else {
            if (this.D) {
                j2b.h("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
                return null;
            }
            j74 j74Var2 = wu8Var.B ? j74Var : wu8Var.w;
            if (wg0.n(wu8Var.a, 8)) {
                priority2 = this.z.c;
            } else {
                int i4 = uu8.b[priority.ordinal()];
                if (i4 == 1) {
                    priority2 = Priority.NORMAL;
                } else if (i4 == 2) {
                    priority2 = Priority.HIGH;
                } else {
                    if (i4 != 3 && i4 != 4) {
                        l2c.h(this.c, "unknown priority: ");
                        return null;
                    }
                    priority2 = Priority.IMMEDIATE;
                }
            }
            Priority priority3 = priority2;
            wu8 wu8Var2 = this.z;
            int i5 = wu8Var2.f4489h;
            int i6 = wu8Var2.g;
            if (hya.U(i2, i3)) {
                wu8 wu8Var3 = this.z;
                if (!hya.U(wu8Var3.f4489h, wu8Var3.g)) {
                    i5 = wg0Var.f4489h;
                    i6 = wg0Var.g;
                }
            }
            int i7 = i6;
            int i8 = i5;
            mca mcaVar = new mca(obj, nb3Var);
            Context context2 = this.s;
            h94 h94Var2 = this.v;
            com.bumptech.glide.request.a aVar2 = new com.bumptech.glide.request.a(context2, h94Var2, obj, this.x, this.u, wg0Var, i2, i3, priority, q7aVar, iv8Var, this.y, mcaVar, h94Var2.g, j74Var.a, executor);
            this.D = true;
            wu8 wu8Var4 = this.z;
            nu8 nu8VarI = wu8Var4.I(obj, q7aVar, iv8Var, mcaVar, j74Var2, priority3, i8, i7, wu8Var4, executor);
            this.D = false;
            mcaVar.c = aVar2;
            mcaVar.d = nu8VarI;
            wg0Var2 = wg0Var;
            aVar = mcaVar;
        }
        if (yu8Var2 == null) {
            return aVar;
        }
        wu8 wu8Var5 = this.A;
        int i9 = wu8Var5.f4489h;
        int i10 = wu8Var5.g;
        if (hya.U(i2, i3)) {
            wu8 wu8Var6 = this.A;
            if (!hya.U(wu8Var6.f4489h, wu8Var6.g)) {
                i9 = wg0Var2.f4489h;
                i10 = wg0Var2.g;
            }
        }
        wu8 wu8Var7 = this.A;
        nb3 nb3Var2 = yu8Var2;
        nu8 nu8VarI2 = wu8Var7.I(obj, q7aVar, iv8Var, nb3Var2, wu8Var7.w, wu8Var7.c, i9, i10, wu8Var7, executor);
        nb3Var2.c = aVar;
        nb3Var2.d = nu8VarI2;
        return nb3Var2;
    }

    @Override // defpackage.wg0
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public wu8 clone() {
        wu8 wu8Var = (wu8) super.clone();
        wu8Var.w = wu8Var.w.clone();
        if (wu8Var.y != null) {
            wu8Var.y = new ArrayList(wu8Var.y);
        }
        wu8 wu8Var2 = wu8Var.z;
        if (wu8Var2 != null) {
            wu8Var.z = wu8Var2.clone();
        }
        wu8 wu8Var3 = wu8Var.A;
        if (wu8Var3 != null) {
            wu8Var.A = wu8Var3.clone();
        }
        return wu8Var;
    }

    public wu8 K(wu8 wu8Var) {
        if (this.p) {
            return clone().K(wu8Var);
        }
        this.A = wu8Var;
        w();
        return this;
    }

    public final void L(q7a q7aVar, dv8 dv8Var, wg0 wg0Var, Executor executor) {
        in7.p(q7aVar);
        if (!this.C) {
            zg0.p("You must call #load() before calling #into()");
            return;
        }
        nu8 nu8VarI = I(new Object(), q7aVar, dv8Var, null, this.w, wg0Var.c, wg0Var.f4489h, wg0Var.g, wg0Var, executor);
        nu8 request = q7aVar.getRequest();
        if (nu8VarI.c(request) && (wg0Var.f || !request.e())) {
            in7.q(request, "Argument must not be null");
            if (request.isRunning()) {
                return;
            }
            request.j();
            return;
        }
        this.t.l(q7aVar);
        q7aVar.d(nu8VarI);
        mv8 mv8Var = this.t;
        synchronized (mv8Var) {
            mv8Var.f.a.add(q7aVar);
            hm9 hm9Var = mv8Var.d;
            ((Set) hm9Var.c).add(nu8VarI);
            if (hm9Var.b) {
                nu8VarI.clear();
                ((HashSet) hm9Var.d).add(nu8VarI);
            } else {
                nu8VarI.j();
            }
        }
    }

    public final void M(ImageView imageView) {
        wg0 wg0VarP;
        q7a en0Var;
        hya.k();
        in7.p(imageView);
        if (!wg0.n(this.a, VttCssStyle.STYLE_HAS_SHADOW_WIDTH) && this.k && imageView.getScaleType() != null) {
            switch (uu8.a[imageView.getScaleType().ordinal()]) {
                case 1:
                    wg0VarP = clone().p();
                    break;
                case 2:
                    wg0VarP = clone().q();
                    break;
                case 3:
                case 4:
                case 5:
                    wg0VarP = clone().r();
                    break;
                case 6:
                    wg0VarP = clone().q();
                    break;
                default:
                    wg0VarP = this;
                    break;
            }
        } else {
            wg0VarP = this;
        }
        this.v.c.getClass();
        Class cls = this.u;
        if (Bitmap.class.equals(cls)) {
            en0Var = new en0(imageView, 0);
        } else {
            if (!Drawable.class.isAssignableFrom(cls)) {
                my5.i("Unhandled class: ", cls, ", try .as*(Class).transcode(ResourceTranscoder)");
                return;
            }
            en0Var = new en0(imageView, 1);
        }
        L(en0Var, null, wg0VarP, lu0.g);
    }

    public wu8 N(iv8 iv8Var) {
        if (this.p) {
            return clone().N(iv8Var);
        }
        this.y = null;
        return G(iv8Var);
    }

    public wu8 O(Drawable drawable) {
        return T(drawable).a((rv8) new rv8().h(pv2.b));
    }

    public wu8 P(File file) {
        return T(file);
    }

    public wu8 Q(Integer num) {
        PackageInfo packageInfo;
        wu8 wu8VarT = T(num);
        ConcurrentHashMap concurrentHashMap = lx.a;
        Context context = this.s;
        String packageName = context.getPackageName();
        ConcurrentHashMap concurrentHashMap2 = lx.a;
        ll5 ll5Var = (ll5) concurrentHashMap2.get(packageName);
        if (ll5Var == null) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e);
                packageInfo = null;
            }
            tb7 tb7Var = new tb7(packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString());
            ll5 ll5Var2 = (ll5) concurrentHashMap2.putIfAbsent(packageName, tb7Var);
            ll5Var = ll5Var2 == null ? tb7Var : ll5Var2;
        }
        return wu8VarT.a((rv8) new rv8().y(new fm(context.getResources().getConfiguration().uiMode & 48, ll5Var)));
    }

    public wu8 R(Object obj) {
        return T(obj);
    }

    public wu8 S(String str) {
        return T(str);
    }

    public final wu8 T(Object obj) {
        if (this.p) {
            return clone().T(obj);
        }
        this.x = obj;
        this.C = true;
        w();
        return this;
    }

    public final dv8 U() {
        dv8 dv8Var = new dv8();
        L(dv8Var, dv8Var, this, lu0.f3599h);
        return dv8Var;
    }
}
