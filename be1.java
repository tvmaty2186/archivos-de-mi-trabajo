package defpackage;

import androidx.compose.ui.text.style.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class be1 implements a {
    public final long a;

    public be1(long j) {
        this.a = j;
        if (j != kd1.f3479i) {
            return;
        }
        zg0.p("ColorStyle value must be specified, use TextDrawStyle.Unspecified instead.");
        throw null;
    }

    @Override // androidx.compose.ui.text.style.a
    public final long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof be1) && kd1.b(this.a, ((be1) obj).a);
    }

    public final int hashCode() {
        int i2 = kd1.j;
        ipa ipaVar = jpa.b;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) kd1.h(this.a)) + ')';
    }
}
