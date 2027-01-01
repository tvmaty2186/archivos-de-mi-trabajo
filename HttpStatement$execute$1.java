package io.ktor.client.statement;

import defpackage.j2b;
import defpackage.m55;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.statement.HttpStatement", f = "HttpStatement.kt", i = {0, 1}, l = {54, 57, 59, 59}, m = "execute", n = {"block", "response"}, s = {"L$0", "L$0"})
final class HttpStatement$execute$1<T> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HttpStatement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpStatement$execute$1(HttpStatement httpStatement, Continuation<? super HttpStatement$execute$1> continuation) {
        super(continuation);
        this.this$0 = httpStatement;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0082  */
    /* JADX WARN: Code duplicated, block: B:39:0x0083 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2, types: [io.ktor.client.statement.HttpResponse] */
    /* JADX WARN: Type inference failed for: r2v5, types: [io.ktor.client.statement.HttpResponse] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v2, types: [io.ktor.client.statement.HttpStatement$execute$1, java.lang.Object, kotlin.coroutines.jvm.internal.ContinuationImpl] */
    /* JADX WARN: Type inference failed for: r8v5, types: [io.ktor.client.statement.HttpStatement$execute$1, kotlin.coroutines.jvm.internal.ContinuationImpl] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3, types: [io.ktor.client.statement.HttpStatement, java.lang.Object] */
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
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        ?? A;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        ?? r9 = this.this$0;
        r9.getClass();
        int i2 = this.label;
        if ((i2 & Integer.MIN_VALUE) != 0) {
            this.label = i2 - Integer.MIN_VALUE;
            this = this;
        } else {
            A = (HttpStatement$execute$1<T>) new HttpStatement$execute$1(r9, this);
        }
        Object objC = A.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        ?? r2 = A.label;
        ?? r3 = 0;
        try {
            try {
                if (r2 == 0) {
                    b.b(objC);
                    A.L$0 = null;
                    A.label = 1;
                    objC = r9.c(A);
                    if (objC == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (r2 == 1) {
                    Function2 function2 = (Function2) A.L$0;
                    b.b(objC);
                    r3 = function2;
                } else {
                    if (r2 != 2) {
                        if (r2 == 3) {
                            Object obj2 = A.L$0;
                            b.b(objC);
                            return obj2;
                        }
                        if (r2 != 4) {
                            j2b.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Throwable th = (Throwable) A.L$0;
                        b.b(objC);
                        throw th;
                    }
                    HttpResponse httpResponse = (HttpResponse) A.L$0;
                    b.b(objC);
                    r2 = httpResponse;
                }
                A.L$0 = objC;
                A.label = 3;
                A = r9.a(r2, A);
                if (A != coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objC;
                HttpResponse httpResponse2 = (HttpResponse) objC;
                A.L$0 = httpResponse2;
                A.label = 2;
                objC = r3.invoke(httpResponse2, A);
                r2 = httpResponse2;
                if (objC != coroutine_suspended) {
                    A.L$0 = objC;
                    A.label = 3;
                    A = r9.a(r2, A);
                    if (A != coroutine_suspended) {
                        return objC;
                    }
                }
            } catch (Throwable th2) {
                A.L$0 = th2;
                A.label = 4;
                if (r9.a(r2, A) != coroutine_suspended) {
                    throw th2;
                }
            }
            return coroutine_suspended;
        } catch (CancellationException e) {
            throw ExceptionUtilsJvmKt.a(e);
        }
    }
}
