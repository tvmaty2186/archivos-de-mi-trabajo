package defpackage;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.annotations.Expose;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class xg3 implements ExclusionStrategy {
    public final /* synthetic */ int a;

    @Override // com.google.gson.ExclusionStrategy
    public final boolean shouldSkipClass(Class cls) {
        int i2 = this.a;
        cls.getClass();
        return false;
    }

    @Override // com.google.gson.ExclusionStrategy
    public final boolean shouldSkipField(FieldAttributes fieldAttributes) {
        int i2 = this.a;
        fieldAttributes.getClass();
        switch (i2) {
            case 0:
                Expose expose = (Expose) fieldAttributes.getAnnotation(Expose.class);
                return (expose == null || expose.deserialize()) ? false : true;
            default:
                Expose expose2 = (Expose) fieldAttributes.getAnnotation(Expose.class);
                return (expose2 == null || expose2.serialize()) ? false : true;
        }
    }
}
