package io.ktor.client.plugins;

import defpackage.cz5;
import defpackage.fz5;
import defpackage.oz;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.events.EventDefinition;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpRedirectKt {
    public static final Set a;
    public static final cz5 b;
    public static final EventDefinition c;
    public static final ClientPlugin d;

    static {
        HttpMethod.Companion companion = HttpMethod.b;
        companion.getClass();
        HttpMethod httpMethod = HttpMethod.c;
        companion.getClass();
        a = oz.Q(new HttpMethod[]{httpMethod, HttpMethod.e});
        cz5 cz5VarB = fz5.b("io.ktor.client.plugins.HttpRedirect");
        cz5VarB.getClass();
        b = cz5VarB;
        c = new EventDefinition();
        d = CreatePluginUtilsKt.a("HttpRedirect", HttpRedirectKt$HttpRedirect$1.INSTANCE, new a(5));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0165  */
    /* JADX WARN: Code duplicated, block: B:36:0x016a  */
    /* JADX WARN: Code duplicated, block: B:44:0x019d  */
    /* JADX WARN: Code duplicated, block: B:47:0x01dc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:51:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:53:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v7, types: [io.ktor.client.plugins.Sender] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v9, types: [T, io.ktor.client.request.HttpRequestBuilder] */
    /* JADX WARN: Type inference failed for: r19v0, types: [T, io.ktor.client.call.HttpClientCall, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v11, types: [T] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r6v0, types: [T] */
    /* JADX WARN: Type inference failed for: r6v1, types: [io.ktor.client.request.HttpRequestBuilder, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x01dd -> B:49:0x01e4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(io.ktor.client.plugins.api.Send.Sender r17, io.ktor.client.request.HttpRequestBuilder r18, io.ktor.client.call.HttpClientCall r19, boolean r20, io.ktor.client.HttpClient r21, kotlin.coroutines.jvm.internal.ContinuationImpl r22) {
        /*
            Method dump skipped, instruction units count: 514
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.HttpRedirectKt.a(io.ktor.client.plugins.api.Send$Sender, io.ktor.client.request.HttpRequestBuilder, io.ktor.client.call.HttpClientCall, boolean, io.ktor.client.HttpClient, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final boolean b(HttpStatusCode httpStatusCode) {
        int i2 = httpStatusCode.a;
        HttpStatusCode.Companion companion = HttpStatusCode.c;
        companion.getClass();
        if (i2 == HttpStatusCode.g.a) {
            return true;
        }
        companion.getClass();
        if (i2 == HttpStatusCode.f3301h.a) {
            return true;
        }
        companion.getClass();
        if (i2 == HttpStatusCode.k.a) {
            return true;
        }
        companion.getClass();
        if (i2 == HttpStatusCode.l.a) {
            return true;
        }
        companion.getClass();
        return i2 == HttpStatusCode.f3302i.a;
    }
}
