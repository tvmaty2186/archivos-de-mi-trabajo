package io.bidmachine.rendering.internal.event;

import defpackage.ed3;
import defpackage.fd3;
import defpackage.x5c;
import io.bidmachine.rendering.model.EventType;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class a implements x5c {
    public final /* synthetic */ int a;
    public final /* synthetic */ b b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ EventType d;
    public final /* synthetic */ List e;

    public /* synthetic */ a(b bVar, EventType eventType, fd3 fd3Var, List list) {
        this.a = 4;
        this.b = bVar;
        this.d = eventType;
        this.c = fd3Var;
        this.e = list;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0218 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v48 */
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
    @Override // defpackage.x5c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(defpackage.e1b r13) {
        /*
            Method dump skipped, instruction units count: 664
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.event.a.a(e1b):void");
    }

    public /* synthetic */ a(b bVar, ed3 ed3Var, EventType eventType, List list, int i2) {
        this.a = i2;
        this.b = bVar;
        this.c = ed3Var;
        this.d = eventType;
        this.e = list;
    }
}
