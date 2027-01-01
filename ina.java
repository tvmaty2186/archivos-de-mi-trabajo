package defpackage;

import com.google.common.reflect.c;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ina extends ve {
    public final /* synthetic */ AtomicReference c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ina(AtomicReference atomicReference) {
        super(10);
        this.c = atomicReference;
    }

    @Override // defpackage.ve
    public final void A(Class cls) {
        this.c.set(cls.getComponentType());
    }

    @Override // defpackage.ve
    public final void B(GenericArrayType genericArrayType) {
        this.c.set(genericArrayType.getGenericComponentType());
    }

    @Override // defpackage.ve
    public final void D(TypeVariable typeVariable) {
        this.c.set(c.a(typeVariable.getBounds()));
    }

    @Override // defpackage.ve
    public final void F(WildcardType wildcardType) {
        this.c.set(c.a(wildcardType.getUpperBounds()));
    }
}
