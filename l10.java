package defpackage;

import com.google.firebase.encoders.proto.Protobuf$IntEncoding;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class l10 implements gb8 {
    public final int b;
    public final Protobuf$IntEncoding c;

    public l10(int i2, Protobuf$IntEncoding protobuf$IntEncoding) {
        this.b = i2;
        this.c = protobuf$IntEncoding;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return gb8.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gb8)) {
            return false;
        }
        gb8 gb8Var = (gb8) obj;
        return this.b == gb8Var.tag() && this.c.equals(gb8Var.intEncoding());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (14552422 ^ this.b) + (this.c.hashCode() ^ 2041407134);
    }

    @Override // defpackage.gb8
    public final Protobuf$IntEncoding intEncoding() {
        return this.c;
    }

    @Override // defpackage.gb8
    public final int tag() {
        return this.b;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.b + "intEncoding=" + this.c + ')';
    }
}
