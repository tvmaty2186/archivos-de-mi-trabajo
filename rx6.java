package defpackage;

import android.content.Context;
import android.view.SubMenu;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rx6 extends hh6 {
    public final int A;
    public final Class z;

    public rx6(Context context, Class cls, int i2) {
        super(context);
        this.z = cls;
        this.A = i2;
    }

    @Override // defpackage.hh6
    public final qh6 a(int i2, int i3, int i4, CharSequence charSequence) {
        int size = this.f.size() + 1;
        int i5 = this.A;
        if (size > i5) {
            String simpleName = this.z.getSimpleName();
            zg0.p(dv9.l(v10.l(i5, "Maximum number of items supported by ", simpleName, " is ", ". Limit can be checked with "), simpleName, "#getMaxItemCount()"));
            return null;
        }
        B();
        qh6 qh6VarA = super.a(i2, i3, i4, charSequence);
        qh6VarA.f(true);
        A();
        return qh6VarA;
    }

    @Override // defpackage.hh6, android.view.Menu
    public final SubMenu addSubMenu(int i2, int i3, int i4, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.z.getSimpleName().concat(" does not support submenus"));
    }
}
