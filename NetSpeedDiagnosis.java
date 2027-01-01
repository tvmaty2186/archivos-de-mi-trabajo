package com.aliyun.sls.android.network_diagnosis;

import com.alibaba.netspeed.network.Diagnosis;
import defpackage.aqa;
import defpackage.dq7;
import defpackage.fz6;
import defpackage.k8a;
import defpackage.nx2;
import defpackage.qp6;
import defpackage.ul4;
import defpackage.xl4;
import defpackage.xy5;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class NetSpeedDiagnosis implements IDiagnosis {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$startWithTag$0(INetworkDiagnosis.Callback2 callback2, String str, Object obj, String str2) {
        if (callback2 == null) {
            return 0;
        }
        callback2.onComplete(INetworkDiagnosis.Response.response(obj, INetworkDiagnosis.Type.TAG, str2));
        return 0;
    }

    @Override // com.aliyun.sls.android.network_diagnosis.IDiagnosis
    public void disableExNetworkInfo() {
        Diagnosis.disableExNetworkInfo();
    }

    @Override // com.aliyun.sls.android.network_diagnosis.IDiagnosis
    public void enableDebug(boolean z) {
        Diagnosis.enableDebug(z);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.IDiagnosis
    public void init(String str, String str2, String str3, Map<String, String> map) {
        Diagnosis.init(str, str2, str3, map);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.IDiagnosis
    public void preInit(String str, String str2, String str3, Map<String, String> map) {
        Diagnosis.preInit(str, str2, str3, map);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.IDiagnosis
    public void registerHttpCredentialCallback(xl4 xl4Var) {
        Diagnosis.registerHttpCredentialCallback(xl4Var);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.IDiagnosis
    public void registerLogger(Object obj, xy5 xy5Var) {
        Diagnosis.registerLogger(obj, xy5Var);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.IDiagnosis
    public void setPolicyDomain(String str) {
        Diagnosis.setPolicyDomain(str);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.IDiagnosis
    public void setUserTags(String[] strArr) {
        Diagnosis.setUserTags(strArr);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.IDiagnosis
    public void startDns(nx2 nx2Var) {
        Diagnosis.startDns(nx2Var);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.IDiagnosis
    public void startHttpPing(ul4 ul4Var) {
        Diagnosis.startHttpPing(ul4Var);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.IDiagnosis
    public void startMtr(qp6 qp6Var) {
        Diagnosis.startMtr(qp6Var);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.IDiagnosis
    public void startPing(dq7 dq7Var) {
        Diagnosis.startPing(dq7Var);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.IDiagnosis
    public void startTcpPing(k8a k8aVar) {
        Diagnosis.startTcpPing(k8aVar);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.IDiagnosis
    public void startUdp(aqa aqaVar) {
        Diagnosis.startUdpDetect(aqaVar);
    }

    @Override // com.aliyun.sls.android.network_diagnosis.IDiagnosis
    public void startWithTag(String str, INetworkDiagnosis.Callback2 callback2) {
        Diagnosis.detectWithTag(str, null, new fz6(callback2));
    }

    @Override // com.aliyun.sls.android.network_diagnosis.IDiagnosis
    public void updateExtension(Map<String, String> map) {
        Diagnosis.updateExtension(map);
    }
}
