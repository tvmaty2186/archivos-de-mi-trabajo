package defpackage;

import com.google.common.reflect.TypeToken;
import com.google.common.reflect.a;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class nma extends t55 {
    public final Constructor c;
    public final /* synthetic */ TypeToken d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nma(TypeToken typeToken, Constructor constructor) {
        super(constructor);
        this.d = typeToken;
        this.c = constructor;
    }

    @Override // defpackage.t55
    public final TypeToken a() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0030  */
    public final String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder();
        TypeToken typeToken = this.d;
        sb.append(typeToken);
        sb.append("(");
        a53 a53Var = new a53(", ", 2);
        a invariantTypeResolver = typeToken.getInvariantTypeResolver();
        Constructor constructor = this.c;
        Type[] genericParameterTypes = constructor.getGenericParameterTypes();
        if (genericParameterTypes.length > 0) {
            Class declaringClass = constructor.getDeclaringClass();
            if (declaringClass.getEnclosingConstructor() == null) {
                Method enclosingMethod = declaringClass.getEnclosingMethod();
                if (enclosingMethod != null) {
                    z = !Modifier.isStatic(enclosingMethod.getModifiers());
                } else if (declaringClass.getEnclosingClass() == null || Modifier.isStatic(declaringClass.getModifiers())) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = true;
            }
            if (z) {
                Class<?>[] parameterTypes = constructor.getParameterTypes();
                if (genericParameterTypes.length == parameterTypes.length && parameterTypes[0] == this.b.getDeclaringClass().getEnclosingClass()) {
                    genericParameterTypes = (Type[]) Arrays.copyOfRange(genericParameterTypes, 1, genericParameterTypes.length);
                }
            }
        }
        invariantTypeResolver.getClass();
        for (int i2 = 0; i2 < genericParameterTypes.length; i2++) {
            genericParameterTypes[i2] = invariantTypeResolver.b(genericParameterTypes[i2]);
        }
        sb.append(a53Var.g(Arrays.asList(genericParameterTypes)));
        sb.append(")");
        return sb.toString();
    }
}
