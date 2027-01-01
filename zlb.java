package defpackage;

import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import io.bidmachine.protobuf.Waterfall;
import java.net.URLConnection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class zlb extends d07 {
    @Override // defpackage.d07
    public final Object createSuccessResult(j07 j07Var, URLConnection uRLConnection, byte[] bArr) {
        return Waterfall.parseFrom(bArr).getResponse();
    }

    @Override // defpackage.d07
    public final byte[] obtainData(j07 j07Var, URLConnection uRLConnection, Object obj) {
        return Waterfall.newBuilder().setRequest((Waterfall.Result) obj).build().toByteArray();
    }

    @Override // defpackage.d07
    public final void prepareHeaders(j07 j07Var, URLConnection uRLConnection) {
        uRLConnection.setRequestProperty("Content-Type", CommonGatewayClient.HEADER_PROTOBUF);
    }
}
