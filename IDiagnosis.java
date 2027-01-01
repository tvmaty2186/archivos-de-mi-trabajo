package com.aliyun.sls.android.network_diagnosis;

import defpackage.aqa;
import defpackage.dq7;
import defpackage.k8a;
import defpackage.nx2;
import defpackage.qp6;
import defpackage.ul4;
import defpackage.xl4;
import defpackage.xy5;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface IDiagnosis {
    void disableExNetworkInfo();

    void enableDebug(boolean z);

    void init(String str, String str2, String str3, Map<String, String> map);

    void preInit(String str, String str2, String str3, Map<String, String> map);

    void registerHttpCredentialCallback(xl4 xl4Var);

    void registerLogger(Object obj, xy5 xy5Var);

    void setPolicyDomain(String str);

    void setUserTags(String[] strArr);

    void startDns(nx2 nx2Var);

    void startHttpPing(ul4 ul4Var);

    void startMtr(qp6 qp6Var);

    void startPing(dq7 dq7Var);

    void startTcpPing(k8a k8aVar);

    void startUdp(aqa aqaVar);

    void startWithTag(String str, INetworkDiagnosis.Callback2 callback2);

    void updateExtension(Map<String, String> map);
}
