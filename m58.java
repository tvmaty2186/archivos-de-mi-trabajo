package defpackage;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.MapFieldLite;
import androidx.datastore.preferences.protobuf.UninitializedMessageException;
import androidx.datastore.preferences.protobuf.g;
import androidx.datastore.preferences.protobuf.i;
import androidx.datastore.preferences.protobuf.n;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class m58 extends n {
    private static final m58 DEFAULT_INSTANCE;
    private static volatile jl7 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private MapFieldLite<String, q58> preferences_ = MapFieldLite.emptyMapField();

    static {
        m58 m58Var = new m58();
        DEFAULT_INSTANCE = m58Var;
        n.i(m58.class, m58Var);
    }

    public static MapFieldLite l(m58 m58Var) {
        if (!m58Var.preferences_.isMutable()) {
            m58Var.preferences_ = m58Var.preferences_.mutableCopy();
        }
        return m58Var.preferences_;
    }

    public static k58 n() {
        m58 m58Var = DEFAULT_INSTANCE;
        m58Var.getClass();
        return (k58) ((s64) m58Var.b(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER));
    }

    public static m58 o(FileInputStream fileInputStream) {
        m58 m58Var = DEFAULT_INSTANCE;
        g gVar = new g(fileInputStream);
        lh3 lh3VarA = lh3.a();
        n nVarH = m58Var.h();
        try {
            ib8 ib8Var = ib8.c;
            ib8Var.getClass();
            p69 p69VarA = ib8Var.a(nVarH.getClass());
            i iVar = gVar.b;
            if (iVar == null) {
                iVar = new i(gVar);
            }
            p69VarA.h(nVarH, iVar, lh3VarA);
            p69VarA.b(nVarH);
            if (n.e(nVarH, true)) {
                return (m58) nVarH;
            }
            throw new UninitializedMessageException(nVarH).asInvalidProtocolBufferException().setUnfinishedMessage(nVarH);
        } catch (InvalidProtocolBufferException e) {
            e = e;
            if (e.getThrownFromInputStream()) {
                e = new InvalidProtocolBufferException((IOException) e);
            }
            throw e.setUnfinishedMessage(nVarH);
        } catch (UninitializedMessageException e2) {
            throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(nVarH);
        } catch (IOException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(nVarH);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e4.getCause());
            }
            throw e4;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.n
    public final Object b(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        jl7 t64Var;
        switch (j58.a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new m58();
            case 2:
                return new k58(DEFAULT_INSTANCE);
            case 3:
                return new og8(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", l58.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                jl7 jl7Var = PARSER;
                if (jl7Var != null) {
                    return jl7Var;
                }
                synchronized (m58.class) {
                    try {
                        t64Var = PARSER;
                        if (t64Var == null) {
                            t64Var = new t64();
                            PARSER = t64Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return t64Var;
            case 6:
                return (byte) 1;
            default:
                cp.g();
            case 7:
                return null;
        }
    }

    public final Map m() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
