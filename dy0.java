package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.d;
import com.facebook.imagepipeline.memory.AshmemMemoryChunkPool;
import com.facebook.imagepipeline.memory.BufferMemoryChunkPool;
import com.facebook.imagepipeline.memory.NativeMemoryChunkPool;
import com.google.android.material.datepicker.MaterialCalendar;
import com.newleaf.app.android.victor.R;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class dy0 {
    public final Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f2649h;

    public dy0(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(tv.c0(context, R.attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()).data, pe8.B);
        this.a = cy0.b(typedArrayObtainStyledAttributes.getResourceId(4, 0), context);
        this.g = cy0.b(typedArrayObtainStyledAttributes.getResourceId(2, 0), context);
        this.b = cy0.b(typedArrayObtainStyledAttributes.getResourceId(3, 0), context);
        this.c = cy0.b(typedArrayObtainStyledAttributes.getResourceId(5, 0), context);
        ColorStateList colorStateListN = jr0.n(context, typedArrayObtainStyledAttributes, 7);
        this.d = cy0.b(typedArrayObtainStyledAttributes.getResourceId(9, 0), context);
        this.e = cy0.b(typedArrayObtainStyledAttributes.getResourceId(8, 0), context);
        this.f = cy0.b(typedArrayObtainStyledAttributes.getResourceId(10, 0), context);
        Paint paint = new Paint();
        this.f2649h = paint;
        paint.setColor(colorStateListN.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }

    public d a() {
        return new d(this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0079  */
    public ln0 b() {
        x28 x28Var = (x28) this.a;
        v57 v57Var = x28Var.b;
        u57 u57Var = x28Var.d;
        if (((ln0) this.c) == null) {
            String str = x28Var.f4543i;
            switch (str.hashCode()) {
                case -1868884870:
                    if (!str.equals("legacy_default_params")) {
                        this.c = new ws0(u57Var, x28Var.a, v57Var);
                    } else {
                        this.c = new ws0(u57Var, p62.a(), v57Var);
                    }
                    break;
                case -1106578487:
                    str.equals("legacy");
                    this.c = new ws0(u57Var, x28Var.a, v57Var);
                    break;
                case -404562712:
                    if (!str.equals("experimental")) {
                        this.c = new ws0(u57Var, x28Var.a, v57Var);
                    } else {
                        int i2 = x28Var.j;
                        v57 v57VarN = v57.n();
                        yu0 yu0Var = new yu0();
                        yu0Var.c = new j8c(17, false);
                        yu0Var.a = i2;
                        yu0Var.d = v57VarN;
                        this.c = yu0Var;
                    }
                    break;
                case -402149703:
                    if (!str.equals("dummy_with_tracking")) {
                        this.c = new ws0(u57Var, x28Var.a, v57Var);
                    } else {
                        this.c = new h9c(20);
                    }
                    break;
                case 95945896:
                    if (!str.equals("dummy")) {
                        this.c = new ws0(u57Var, x28Var.a, v57Var);
                    } else {
                        this.c = new y23();
                    }
                    break;
                default:
                    this.c = new ws0(u57Var, x28Var.a, v57Var);
                    break;
            }
        }
        return (ln0) this.c;
    }

    public ah6 c(int i2) {
        vg6 vg6Var;
        if (((ah6) this.f) == null) {
            x28 x28Var = (x28) this.a;
            v57 v57Var = x28Var.f;
            y28 y28Var = x28Var.e;
            u57 u57Var = x28Var.d;
            if (i2 == 0) {
                if (((vg6) this.e) == null) {
                    try {
                        this.e = (vg6) NativeMemoryChunkPool.class.getConstructor(dh6.class, y28.class, z28.class).newInstance(u57Var, y28Var, v57Var);
                    } catch (ClassNotFoundException e) {
                        xi3.g("PoolFactory", "", e);
                        this.e = null;
                    } catch (IllegalAccessException e2) {
                        xi3.g("PoolFactory", "", e2);
                        this.e = null;
                    } catch (InstantiationException e3) {
                        xi3.g("PoolFactory", "", e3);
                        this.e = null;
                    } catch (NoSuchMethodException e4) {
                        xi3.g("PoolFactory", "", e4);
                        this.e = null;
                    } catch (InvocationTargetException e5) {
                        xi3.g("PoolFactory", "", e5);
                        this.e = null;
                    }
                }
                vg6Var = (vg6) this.e;
            } else if (i2 == 1) {
                if (((vg6) this.d) == null) {
                    try {
                        this.d = (vg6) BufferMemoryChunkPool.class.getConstructor(dh6.class, y28.class, z28.class).newInstance(u57Var, y28Var, v57Var);
                    } catch (ClassNotFoundException unused) {
                        this.d = null;
                    } catch (IllegalAccessException unused2) {
                        this.d = null;
                    } catch (InstantiationException unused3) {
                        this.d = null;
                    } catch (NoSuchMethodException unused4) {
                        this.d = null;
                    } catch (InvocationTargetException unused5) {
                        this.d = null;
                    }
                }
                vg6Var = (vg6) this.d;
            } else {
                if (i2 != 2) {
                    zg0.p("Invalid MemoryChunkType");
                    return null;
                }
                if (((vg6) this.b) == null) {
                    try {
                        this.b = (vg6) AshmemMemoryChunkPool.class.getConstructor(dh6.class, y28.class, z28.class).newInstance(u57Var, y28Var, v57Var);
                    } catch (ClassNotFoundException unused6) {
                        this.b = null;
                    } catch (IllegalAccessException unused7) {
                        this.b = null;
                    } catch (InstantiationException unused8) {
                        this.b = null;
                    } catch (NoSuchMethodException unused9) {
                        this.b = null;
                    } catch (InvocationTargetException unused10) {
                        this.b = null;
                    }
                }
                vg6Var = (vg6) this.b;
            }
            gf8.l(vg6Var, "failed to get pool for chunk type: " + i2);
            this.f = new ah6(vg6Var, d());
        }
        return (ah6) this.f;
    }

    public m10 d() {
        if (((m10) this.g) == null) {
            if (((z64) this.f2649h) == null) {
                x28 x28Var = (x28) this.a;
                this.f2649h = new z64(x28Var.d, x28Var.g, x28Var.f4542h);
            }
            this.g = new m10((z64) this.f2649h);
        }
        return (m10) this.g;
    }

    public void e(rl7 rl7Var) {
        if (rl7Var != null) {
            this.f2649h = rl7Var;
        }
    }

    public dy0(x28 x28Var) {
        this.a = x28Var;
    }

    public dy0(Context context, tm1 tm1Var, vub vubVar, w78 w78Var, WorkDatabase workDatabase, evb evbVar, ArrayList arrayList) {
        context.getClass();
        this.a = tm1Var;
        this.b = vubVar;
        this.c = w78Var;
        this.d = workDatabase;
        this.e = evbVar;
        this.f = arrayList;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.g = applicationContext;
        this.f2649h = new rl7((byte) 0, 23);
    }
}
