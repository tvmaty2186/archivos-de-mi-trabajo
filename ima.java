package defpackage;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ima extends ph6 {
    public final /* synthetic */ TypeVariable c;
    public final /* synthetic */ ph6 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ima(TypeVariable typeVariable, ph6 ph6Var) {
        super(24);
        this.c = typeVariable;
        this.d = ph6Var;
    }

    @Override // defpackage.ph6
    public final Type i(TypeVariable typeVariable, ima imaVar) {
        return typeVariable.getGenericDeclaration().equals(this.c.getGenericDeclaration()) ? typeVariable : this.d.i(typeVariable, imaVar);
    }
}
