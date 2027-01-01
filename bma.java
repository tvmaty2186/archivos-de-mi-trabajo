package defpackage;

import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KVariance;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class bma implements KTypeParameter {

    @NotNull
    public static final ama d = new ama(null);
    public final c81 a;
    public final KVariance b;
    public volatile List c;

    public bma(c81 c81Var, KVariance kVariance) {
        kVariance.getClass();
        this.a = c81Var;
        this.b = kVariance;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bma) {
            return this.a.equals(((bma) obj).a);
        }
        return false;
    }

    @Override // kotlin.reflect.KTypeParameter
    public final String getName() {
        return "PluginConfigT";
    }

    @Override // kotlin.reflect.KTypeParameter
    public final List getUpperBounds() {
        List list = this.c;
        if (list != null) {
            return list;
        }
        xq8 xq8Var = wq8.a;
        c81 c81VarA = wq8.a(Object.class);
        List list2 = Collections.EMPTY_LIST;
        xq8Var.getClass();
        List listB = a.b(new ema(c81VarA, list2, true));
        this.c = listB;
        return listB;
    }

    @Override // kotlin.reflect.KTypeParameter
    public final KVariance getVariance() {
        return this.b;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + 749883007;
    }

    @Override // kotlin.reflect.KTypeParameter
    public final boolean isReified() {
        return false;
    }

    public final String toString() {
        d.getClass();
        StringBuilder sb = new StringBuilder();
        int i2 = zla.$EnumSwitchMapping$0[this.b.ordinal()];
        if (i2 == 1) {
            Unit unit = Unit.a;
        } else if (i2 == 2) {
            sb.append("in ");
        } else {
            if (i2 != 3) {
                l2c.g();
                return null;
            }
            sb.append("out ");
        }
        sb.append("PluginConfigT");
        return sb.toString();
    }
}
