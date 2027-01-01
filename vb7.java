package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.common.zzb;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class vb7 extends zzb implements lp4 {
    public final Object a;

    public vb7(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper");
        this.a = obj;
    }

    public static lp4 F(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        return iInterfaceQueryLocalInterface instanceof lp4 ? (lp4) iInterfaceQueryLocalInterface : new zac(iBinder, "com.google.android.gms.dynamic.IObjectWrapper");
    }

    public static Object G(lp4 lp4Var) {
        if (lp4Var instanceof vb7) {
            return ((vb7) lp4Var).a;
        }
        IBinder iBinderAsBinder = lp4Var.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i2 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i2++;
                field = field2;
            }
        }
        if (i2 != 1) {
            int length = declaredFields.length;
            zg0.p(jl5.j(new StringBuilder(String.valueOf(length).length() + 53), "Unexpected number of IObjectWrapper declared fields: ", length));
            return null;
        }
        Preconditions.checkNotNull(field);
        if (field.isAccessible()) {
            zg0.p("IObjectWrapper declared field not private!");
            return null;
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e) {
            l2c.l("Could not access the field in remoteBinder.", e);
            return null;
        } catch (NullPointerException e2) {
            l2c.l("Binder object is null.", e2);
            return null;
        }
    }
}
