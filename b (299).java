package com.newleaf.app.android.victor.upload;

import com.alibaba.sdk.android.oss.ClientConfiguration;
import com.alibaba.sdk.android.oss.OSSClient;
import com.alibaba.sdk.android.oss.common.auth.OSSStsTokenCredentialProvider;
import com.crazymaple.common.base.AppConfig;
import defpackage.i93;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.lm4;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.rv;
import defpackage.t97;
import defpackage.u82;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b {
    public static final a e = new a();
    public StsInfoBean b;
    public i93 c;
    public final String a = b.class.getSimpleName();
    public final LocalMediaEx d = new LocalMediaEx();

    public static final void a(b bVar, AtomicBoolean atomicBoolean, boolean z, Function1 function1) {
        bVar.getClass();
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                function1.invoke(Boolean.valueOf(z));
            } catch (Exception e2) {
                jl5.t("upload result callback failed: ", e2.getMessage(), bVar.a);
            }
        }
    }

    public final void b() {
        this.b = null;
        this.c = null;
    }

    public final boolean c(StsInfoBean stsInfoBean) {
        stsInfoBean.getClass();
        if (!StringsKt.V(stsInfoBean.getAccessKeyId()) && !StringsKt.V(stsInfoBean.getAccessKeySecret()) && !StringsKt.V(stsInfoBean.getSecurityToken()) && !StringsKt.V(stsInfoBean.getBucket()) && !StringsKt.V(stsInfoBean.getEndPoint())) {
            try {
                OSSStsTokenCredentialProvider oSSStsTokenCredentialProvider = new OSSStsTokenCredentialProvider(stsInfoBean.getAccessKeyId(), stsInfoBean.getAccessKeySecret(), stsInfoBean.getSecurityToken());
                ClientConfiguration clientConfiguration = new ClientConfiguration();
                clientConfiguration.setConnectionTimeout(60000);
                clientConfiguration.setSocketTimeout(60000);
                clientConfiguration.setMaxConcurrentRequest(8);
                clientConfiguration.setMaxErrorRetry(2);
                clientConfiguration.setHttpDnsEnable(false);
                OSSClient oSSClient = new OSSClient(AppConfig.INSTANCE.getApplication(), stsInfoBean.getEndPoint(), oSSStsTokenCredentialProvider, clientConfiguration);
                this.b = stsInfoBean;
                String bucket = stsInfoBean.getBucket();
                i93 i93Var = new i93(29);
                i93Var.b = oSSClient;
                i93Var.c = bucket;
                i93Var.d = this;
                this.c = i93Var;
                return true;
            } catch (Exception e2) {
                rv.C(this.a, "initOss failed: " + e2.getMessage());
                b();
            }
        }
        return false;
    }

    public final Object d(File file, String str, lm4 lm4Var, t97 t97Var, Continuation continuation) {
        pa2 pa2Var = ow2.a;
        return ki1.S(u82.b, new UploadManager$uploadLogFile$2(file, str, this, lm4Var, t97Var, null), continuation);
    }
}
