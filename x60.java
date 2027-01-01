package defpackage;

import com.google.android.datatransport.cct.internal.ClientInfo$ClientType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class x60 extends w91 {
    public final ClientInfo$ClientType a;
    public final tk b;

    public x60(ClientInfo$ClientType clientInfo$ClientType, t60 t60Var) {
        this.a = clientInfo$ClientType;
        this.b = t60Var;
    }

    @Override // defpackage.w91
    public final tk b() {
        return this.b;
    }

    @Override // defpackage.w91
    public final ClientInfo$ClientType c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w91) {
            w91 w91Var = (w91) obj;
            ClientInfo$ClientType clientInfo$ClientType = this.a;
            if (clientInfo$ClientType != null ? clientInfo$ClientType.equals(((x60) w91Var).a) : ((x60) w91Var).a == null) {
                tk tkVar = this.b;
                if (tkVar != null ? tkVar.equals(((x60) w91Var).b) : ((x60) w91Var).b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        ClientInfo$ClientType clientInfo$ClientType = this.a;
        int iHashCode = ((clientInfo$ClientType == null ? 0 : clientInfo$ClientType.hashCode()) ^ 1000003) * 1000003;
        tk tkVar = this.b;
        return iHashCode ^ (tkVar != null ? tkVar.hashCode() : 0);
    }

    public final String toString() {
        return "ClientInfo{clientType=" + this.a + ", androidClientInfo=" + this.b + "}";
    }
}
