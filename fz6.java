package defpackage;

import com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis;
import com.aliyun.sls.android.network_diagnosis.NetworkDiagnosisFeature;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fz6 implements c7a, INetworkDiagnosis.Callback2 {
    public final /* synthetic */ INetworkDiagnosis.Callback2 a;

    public /* synthetic */ fz6(INetworkDiagnosis.Callback2 callback2) {
        this.a = callback2;
    }

    @Override // com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis.Callback2
    public void onComplete(INetworkDiagnosis.Response response) {
        NetworkDiagnosisFeature.lambda$tag$13(this.a, response);
    }
}
