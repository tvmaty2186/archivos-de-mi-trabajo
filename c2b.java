package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c2b {
    public final uy a;
    public final uy b;
    public final uy c;

    public c2b(uy uyVar, uy uyVar2, uy uyVar3) {
        this.a = uyVar;
        this.b = uyVar2;
        this.c = uyVar3;
    }

    public abstract d2b a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        uy uyVar = this.c;
        Class cls2 = (Class) uyVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(dv9.k(cls.getPackage().getName(), ".", cls.getSimpleName(), "Parcelizer"), false, cls.getClassLoader());
        uyVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException {
        uy uyVar = this.a;
        Method method = (Method) uyVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, c2b.class.getClassLoader()).getDeclaredMethod("read", c2b.class);
        uyVar.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        uy uyVar = this.b;
        Method method = (Method) uyVar.get(name);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, c2b.class);
        uyVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i2);

    public final int f(int i2, int i3) {
        return !e(i3) ? i2 : ((d2b) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i2) {
        if (!e(i2)) {
            return parcelable;
        }
        return ((d2b) this).e.readParcelable(d2b.class.getClassLoader());
    }

    public final e2b h() {
        String string = ((d2b) this).e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (e2b) c(string).invoke(null, a());
        } catch (ClassNotFoundException e) {
            x7c.o("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            x7c.o("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            x7c.o("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            x7c.o("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void i(int i2);

    public final void j(int i2, int i3) {
        i(i3);
        ((d2b) this).e.writeInt(i2);
    }

    public final void k(Parcelable parcelable, int i2) {
        i(i2);
        ((d2b) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(e2b e2bVar) {
        if (e2bVar == null) {
            ((d2b) this).e.writeString(null);
            return;
        }
        try {
            ((d2b) this).e.writeString(b(e2bVar.getClass()).getName());
            d2b d2bVarA = a();
            try {
                d(e2bVar.getClass()).invoke(null, e2bVar, d2bVarA);
                Parcel parcel = d2bVarA.e;
                int i2 = d2bVarA.f2587i;
                if (i2 >= 0) {
                    int i3 = d2bVarA.d.get(i2);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i3);
                    parcel.writeInt(iDataPosition - i3);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                x7c.o("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                x7c.o("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                x7c.o("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                x7c.o("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            x7c.o(e2bVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
