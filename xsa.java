package defpackage;

import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.a2;
import com.explorestack.protobuf.i5;
import com.explorestack.protobuf.j;
import com.explorestack.protobuf.k5;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class xsa extends g2 {
    @Override // defpackage.il7
    public final Object parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        i5 i5VarB = k5.b();
        try {
            i5VarB.h(jVar);
            return i5VarB.build();
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(i5VarB.build());
        } catch (IOException e2) {
            throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(i5VarB.build());
        }
    }
}
