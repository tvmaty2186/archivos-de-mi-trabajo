package defpackage;

import com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis;
import com.aliyun.sls.android.network_diagnosis.NetworkDiagnosisFeature;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jz6 implements INetworkDiagnosis.Callback2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ INetworkDiagnosis.Callback b;

    public /* synthetic */ jz6(INetworkDiagnosis.Callback callback, int i2) {
        this.a = i2;
        this.b = callback;
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis.Callback2
    public final void onComplete(INetworkDiagnosis.Response response) {
        int i2 = this.a;
        INetworkDiagnosis.Callback callback = this.b;
        switch (i2) {
            case 0:
                NetworkDiagnosisFeature.lambda$registerCallback$0(callback, response);
                break;
            case 1:
                NetworkDiagnosisFeature.lambda$mtr$8(callback, response);
                break;
            case 2:
                NetworkDiagnosisFeature.lambda$dns$10(callback, response);
                break;
            case 3:
                NetworkDiagnosisFeature.lambda$http$2(callback, response);
                break;
            case 4:
                NetworkDiagnosisFeature.lambda$tcpPing$6(callback, response);
                break;
            default:
                NetworkDiagnosisFeature.lambda$ping$4(callback, response);
                break;
        }
    }
}
