package com.explorestack.protobuf;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class t4 implements AbstractMessage.BuilderParent {
    public AbstractMessage.BuilderParent a;
    public List b;
    public boolean c;
    public ArrayList d;
    public boolean e;
    public r4 f;
    public q4 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s4 f878h;

    public t4(List list, boolean z, e3 e3Var, boolean z2) {
        this.b = list;
        this.c = z;
        this.a = e3Var;
        this.e = z2;
    }

    public final void a(Iterable iterable) {
        int size;
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            AbstractMessage abstractMessage = (AbstractMessage) it.next();
            Charset charset = w3.a;
            abstractMessage.getClass();
        }
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.isEmpty()) {
                return;
            } else {
                size = collection.size();
            }
        } else {
            size = -1;
        }
        i();
        if (size >= 0) {
            List list = this.b;
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            }
        }
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            e((AbstractMessage) it2.next());
        }
        q();
        p();
    }

    public final AbstractMessage.Builder b(int i2, GeneratedMessageV3 generatedMessageV3) {
        i();
        h();
        y4 y4Var = new y4(generatedMessageV3, this, this.e);
        this.b.add(i2, null);
        this.d.add(i2, y4Var);
        q();
        p();
        return y4Var.c();
    }

    public final AbstractMessage.Builder c(GeneratedMessageV3 generatedMessageV3) {
        i();
        h();
        y4 y4Var = new y4(generatedMessageV3, this, this.e);
        this.b.add(null);
        this.d.add(y4Var);
        q();
        p();
        return y4Var.c();
    }

    public final void d(int i2, AbstractMessage abstractMessage) {
        Charset charset = w3.a;
        abstractMessage.getClass();
        i();
        this.b.add(i2, abstractMessage);
        ArrayList arrayList = this.d;
        if (arrayList != null) {
            arrayList.add(i2, null);
        }
        q();
        p();
    }

    public final void e(AbstractMessage abstractMessage) {
        Charset charset = w3.a;
        abstractMessage.getClass();
        i();
        this.b.add(abstractMessage);
        ArrayList arrayList = this.d;
        if (arrayList != null) {
            arrayList.add(null);
        }
        q();
        p();
    }

    public final List f() {
        this.e = true;
        boolean z = this.c;
        if (!z && this.d == null) {
            return this.b;
        }
        if (!z) {
            int i2 = 0;
            while (true) {
                int size = this.b.size();
                List list = this.b;
                if (i2 >= size) {
                    return list;
                }
                Message message = (Message) list.get(i2);
                y4 y4Var = (y4) this.d.get(i2);
                if (y4Var != null && y4Var.a() != message) {
                    break;
                }
                i2++;
            }
        }
        i();
        int i3 = 0;
        while (true) {
            int size2 = this.b.size();
            List list2 = this.b;
            if (i3 >= size2) {
                List listUnmodifiableList = Collections.unmodifiableList(list2);
                this.b = listUnmodifiableList;
                this.c = false;
                return listUnmodifiableList;
            }
            list2.set(i3, l(i3, true));
            i3++;
        }
    }

    public final void g() {
        this.b = Collections.EMPTY_LIST;
        int i2 = 0;
        this.c = false;
        ArrayList arrayList = this.d;
        if (arrayList != null) {
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                y4 y4Var = (y4) obj;
                if (y4Var != null) {
                    y4Var.a = null;
                }
            }
            this.d = null;
        }
        q();
        p();
    }

    public final void h() {
        if (this.d == null) {
            this.d = new ArrayList(this.b.size());
            for (int i2 = 0; i2 < this.b.size(); i2++) {
                this.d.add(null);
            }
        }
    }

    public final void i() {
        if (this.c) {
            return;
        }
        this.b = new ArrayList(this.b);
        this.c = true;
    }

    public final AbstractMessage.Builder j(int i2) {
        h();
        y4 y4Var = (y4) this.d.get(i2);
        if (y4Var == null) {
            y4 y4Var2 = new y4((AbstractMessage) this.b.get(i2), this, this.e);
            this.d.set(i2, y4Var2);
            y4Var = y4Var2;
        }
        return y4Var.c();
    }

    public final q4 k() {
        if (this.g == null) {
            this.g = new q4(this);
        }
        return this.g;
    }

    public final AbstractMessage l(int i2, boolean z) {
        ArrayList arrayList = this.d;
        if (arrayList == null) {
            return (AbstractMessage) this.b.get(i2);
        }
        y4 y4Var = (y4) arrayList.get(i2);
        if (y4Var == null) {
            return (AbstractMessage) this.b.get(i2);
        }
        return z ? y4Var.a() : y4Var.d();
    }

    public final r4 m() {
        if (this.f == null) {
            this.f = new r4(this);
        }
        return this.f;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.BuilderParent
    public final void markDirty() {
        q();
    }

    public final MessageOrBuilder n(int i2) {
        ArrayList arrayList = this.d;
        if (arrayList == null) {
            return (MessageOrBuilder) this.b.get(i2);
        }
        y4 y4Var = (y4) arrayList.get(i2);
        return y4Var == null ? (MessageOrBuilder) this.b.get(i2) : y4Var.e();
    }

    public final s4 o() {
        if (this.f878h == null) {
            this.f878h = new s4(this);
        }
        return this.f878h;
    }

    public final void p() {
        r4 r4Var = this.f;
        if (r4Var != null) {
            r4Var.b();
        }
        q4 q4Var = this.g;
        if (q4Var != null) {
            q4Var.b();
        }
        s4 s4Var = this.f878h;
        if (s4Var != null) {
            s4Var.b();
        }
    }

    public final void q() {
        AbstractMessage.BuilderParent builderParent;
        if (!this.e || (builderParent = this.a) == null) {
            return;
        }
        builderParent.markDirty();
        this.e = false;
    }

    public final void r(int i2) {
        y4 y4Var;
        i();
        this.b.remove(i2);
        ArrayList arrayList = this.d;
        if (arrayList != null && (y4Var = (y4) arrayList.remove(i2)) != null) {
            y4Var.a = null;
        }
        q();
        p();
    }

    public final void s(int i2, AbstractMessage abstractMessage) {
        y4 y4Var;
        Charset charset = w3.a;
        abstractMessage.getClass();
        i();
        this.b.set(i2, abstractMessage);
        ArrayList arrayList = this.d;
        if (arrayList != null && (y4Var = (y4) arrayList.set(i2, null)) != null) {
            y4Var.a = null;
        }
        q();
        p();
    }
}
