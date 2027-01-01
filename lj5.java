package defpackage;

import com.google.firebase.encoders.EncodingException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class lj5 implements qb7 {
    public final /* synthetic */ int a;

    public /* synthetic */ lj5(int i2) {
        this.a = i2;
    }

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                rb7 rb7Var = (rb7) obj2;
                rb7Var.g(lb8.g, entry.getKey());
                rb7Var.g(lb8.f3550h, entry.getValue());
                return;
            default:
                throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
