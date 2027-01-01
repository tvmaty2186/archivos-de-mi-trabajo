package com.crazymaple.apm.transport;

import android.os.Build;
import defpackage.hq;
import defpackage.pr;
import defpackage.vp;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ApmConnectionConfig$Companion$forAndroid$2 extends FunctionReferenceImpl implements Function0<hq> {
    public ApmConnectionConfig$Companion$forAndroid$2(Object obj) {
        super(0, obj, vp.class, "client", "client()Lcom/crazymaple/apm/transport/ApmClientMetadata;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final hq invoke() {
        vp vpVar = (vp) this.receiver;
        pr prVar = (pr) vpVar.a.invoke();
        String str = prVar.a;
        String str2 = prVar.f;
        if (str2 == null) {
            str2 = (String) vpVar.d.getValue();
        }
        Build.VERSION.RELEASE.getClass();
        String str3 = prVar.b;
        String language = prVar.l;
        if (language == null) {
            language = Locale.getDefault().getLanguage();
        }
        language.getClass();
        return new hq(str, str2, str3, language);
    }
}
