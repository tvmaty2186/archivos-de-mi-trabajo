package defpackage;

import com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis;
import com.aliyun.sls.android.network_diagnosis.NetworkDiagnosisFeature;
import com.aliyun.sls.android.network_diagnosis.trace.TraceNode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kz6 implements ah2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ INetworkDiagnosis.Callback2 b;
    public final /* synthetic */ TraceNode c;

    public /* synthetic */ kz6(INetworkDiagnosis.Callback2 callback2, TraceNode traceNode, int i2) {
        this.a = i2;
        this.b = callback2;
        this.c = traceNode;
    }

    @Override // defpackage.ah2
    public final int w(Object obj, String str) {
        int i2 = this.a;
        TraceNode traceNode = this.c;
        INetworkDiagnosis.Callback2 callback2 = this.b;
        switch (i2) {
            case 0:
                return NetworkDiagnosisFeature.lambda$tcpPing$7(callback2, traceNode, obj, str);
            case 1:
                return NetworkDiagnosisFeature.lambda$udp$12(callback2, traceNode, obj, str);
            case 2:
                return NetworkDiagnosisFeature.lambda$http$3(callback2, traceNode, obj, str);
            case 3:
                return NetworkDiagnosisFeature.lambda$ping$5(callback2, traceNode, obj, str);
            case 4:
                return NetworkDiagnosisFeature.lambda$mtr$9(callback2, traceNode, obj, str);
            default:
                return NetworkDiagnosisFeature.lambda$dns$11(callback2, traceNode, obj, str);
        }
    }
}
