package defpackage;

import com.google.firebase.sessions.EventType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ef9 {
    public final EventType a;
    public final if9 b;
    public final kx c;

    public ef9(EventType eventType, if9 if9Var, kx kxVar) {
        eventType.getClass();
        this.a = eventType;
        this.b = if9Var;
        this.c = kxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ef9)) {
            return false;
        }
        ef9 ef9Var = (ef9) obj;
        return this.a == ef9Var.a && this.b.equals(ef9Var.b) && this.c.equals(ef9Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + this.a + ", sessionData=" + this.b + ", applicationInfo=" + this.c + ')';
    }
}
