package defpackage;

import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class a30 {
    public final ImmutableList a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public boolean d;

    public a30(ImmutableList immutableList) {
        this.a = immutableList;
        c30 c30Var = c30.e;
        this.d = false;
    }

    public final void a() {
        ArrayList arrayList = this.b;
        arrayList.clear();
        this.d = false;
        int i2 = 0;
        while (true) {
            ImmutableList immutableList = this.a;
            if (i2 >= immutableList.size()) {
                break;
            }
            e30 e30Var = (e30) immutableList.get(i2);
            e30Var.flush();
            if (e30Var.isActive()) {
                arrayList.add(e30Var);
            }
            i2++;
        }
        this.c = new ByteBuffer[arrayList.size()];
        for (int i3 = 0; i3 <= b(); i3++) {
            this.c[i3] = ((e30) arrayList.get(i3)).getOutput();
        }
    }

    public final int b() {
        return this.c.length - 1;
    }

    public final boolean c() {
        return this.d && ((e30) this.b.get(b())).isEnded() && !this.c[b()].hasRemaining();
    }

    public final boolean d() {
        return !this.b.isEmpty();
    }

    public final void e(ByteBuffer byteBuffer) {
        boolean z;
        for (boolean z2 = true; z2; z2 = z) {
            z = false;
            for (int i2 = 0; i2 <= b(); i2++) {
                if (!this.c[i2].hasRemaining()) {
                    ArrayList arrayList = this.b;
                    e30 e30Var = (e30) arrayList.get(i2);
                    if (!e30Var.isEnded()) {
                        ByteBuffer byteBuffer2 = i2 > 0 ? this.c[i2 - 1] : byteBuffer.hasRemaining() ? byteBuffer : e30.a;
                        long jRemaining = byteBuffer2.remaining();
                        e30Var.queueInput(byteBuffer2);
                        this.c[i2] = e30Var.getOutput();
                        z |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.c[i2].hasRemaining();
                    } else if (!this.c[i2].hasRemaining() && i2 < b()) {
                        ((e30) arrayList.get(i2 + 1)).queueEndOfStream();
                    }
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a30)) {
            return false;
        }
        ImmutableList immutableList = ((a30) obj).a;
        ImmutableList immutableList2 = this.a;
        if (immutableList2.size() != immutableList.size()) {
            return false;
        }
        for (int i2 = 0; i2 < immutableList2.size(); i2++) {
            if (immutableList2.get(i2) != immutableList.get(i2)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
