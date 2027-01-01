package defpackage;

import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.WireFormat$FieldType;
import androidx.datastore.preferences.protobuf.l;
import androidx.datastore.preferences.protobuf.n;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class cl3 {
    public static final /* synthetic */ int c = 0;
    public final un9 a = un9.f();
    public boolean b;

    static {
        new cl3(0);
    }

    public cl3(int i2) {
        a();
        a();
    }

    public static void b(l lVar, WireFormat$FieldType wireFormat$FieldType, int i2, Object obj) {
        if (wireFormat$FieldType == WireFormat$FieldType.GROUP) {
            lVar.z(i2, 3);
            ((n) ((gj6) obj)).k(lVar);
            lVar.z(i2, 4);
        }
        lVar.z(i2, wireFormat$FieldType.getWireType());
        switch (bl3.b[wireFormat$FieldType.ordinal()]) {
            case 1:
                lVar.s(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 2:
                lVar.q(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 3:
                lVar.D(((Long) obj).longValue());
                break;
            case 4:
                lVar.D(((Long) obj).longValue());
                break;
            case 5:
                lVar.u(((Integer) obj).intValue());
                break;
            case 6:
                lVar.s(((Long) obj).longValue());
                break;
            case 7:
                lVar.q(((Integer) obj).intValue());
                break;
            case 8:
                lVar.k(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 9:
                ((n) ((gj6) obj)).k(lVar);
                break;
            case 10:
                lVar.w((gj6) obj);
                break;
            case 11:
                if (!(obj instanceof ByteString)) {
                    lVar.y((String) obj);
                } else {
                    lVar.o((ByteString) obj);
                }
                break;
            case 12:
                if (!(obj instanceof ByteString)) {
                    byte[] bArr = (byte[]) obj;
                    lVar.m(bArr.length, bArr);
                } else {
                    lVar.o((ByteString) obj);
                }
                break;
            case 13:
                lVar.B(((Integer) obj).intValue());
                break;
            case 14:
                lVar.q(((Integer) obj).intValue());
                break;
            case 15:
                lVar.s(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                lVar.B((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                lVar.D((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 18:
                if (!(obj instanceof v35)) {
                    lVar.u(((Integer) obj).intValue());
                } else {
                    lVar.u(((v35) obj).getNumber());
                }
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        un9 un9Var = this.a;
        int size = un9Var.a.size();
        for (int i2 = 0; i2 < size; i2++) {
            Map.Entry entryC = un9Var.c(i2);
            if (entryC.getValue() instanceof n) {
                n nVar = (n) entryC.getValue();
                nVar.getClass();
                ib8 ib8Var = ib8.c;
                ib8Var.getClass();
                ib8Var.a(nVar.getClass()).b(nVar);
                nVar.g();
            }
        }
        if (!un9Var.c) {
            if (un9Var.a.size() > 0) {
                yz0.o(un9Var.c(0).getKey());
                throw null;
            }
            Iterator it = un9Var.d().iterator();
            if (it.hasNext()) {
                yz0.o(((Map.Entry) it.next()).getKey());
                throw null;
            }
        }
        if (!un9Var.c) {
            un9Var.b = un9Var.b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(un9Var.b);
            un9Var.e = un9Var.e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(un9Var.e);
            un9Var.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        cl3 cl3Var = new cl3();
        un9 un9Var = this.a;
        if (un9Var.a.size() > 0) {
            Map.Entry entryC = un9Var.c(0);
            yz0.o(entryC.getKey());
            entryC.getValue();
            throw null;
        }
        Iterator it = un9Var.d().iterator();
        if (!it.hasNext()) {
            return cl3Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        yz0.o(entry.getKey());
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cl3) {
            return this.a.equals(((cl3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public cl3() {
    }
}
