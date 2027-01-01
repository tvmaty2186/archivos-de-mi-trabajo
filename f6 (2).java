package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.internal.InitType;
import io.adjoe.logger.JoeLogger;
import io.adjoe.protection.AdjoeProtectionNativeException;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.PlaytimeParams;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f6 extends Lambda implements Function0 {
    public final /* synthetic */ h6 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ PlaytimeOptions c;
    public final /* synthetic */ String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(h6 h6Var, boolean z, PlaytimeOptions playtimeOptions, String str) {
        super(0);
        this.a = h6Var;
        this.b = z;
        this.c = playtimeOptions;
        this.d = str;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x01e3 A[Catch: Exception -> 0x001a, d1 -> 0x001d, AdjoeProtectionNativeException -> 0x0020, TryCatch #3 {d1 -> 0x001d, blocks: (B:3:0x0003, B:15:0x0029, B:17:0x004b, B:19:0x004f, B:21:0x0064, B:24:0x006b, B:26:0x0084, B:27:0x0093, B:29:0x0097, B:31:0x009d, B:33:0x00a8, B:35:0x00ae, B:37:0x00b9, B:39:0x00db, B:41:0x00e1, B:42:0x00e6, B:44:0x0124, B:45:0x0135, B:49:0x0148, B:51:0x0156, B:63:0x0188, B:65:0x019e, B:67:0x01a8, B:70:0x01ba, B:72:0x01d0, B:74:0x01d6, B:75:0x01db, B:77:0x01e3, B:79:0x01e9, B:80:0x01ee, B:82:0x01f4, B:84:0x01fc, B:86:0x0202, B:87:0x0207), top: B:104:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01e8  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PlaytimeOptions playtimeOptions;
        PlaytimeParams params;
        try {
            try {
                cf cfVar = this.a.b;
                cfVar.getClass();
                boolean z = cfVar.a.get("FirstInitFinished", false);
                String str = this.b ? "auto_init_started" : "init_started";
                if (!z) {
                    str = "first_init_started";
                }
                io.adjoe.sdk.internal.o.v(this.a.a);
                c9 c9Var = new c9(str, d9.SYSTEM, new HashMap(), new HashMap(), (PlaytimeParams) null, 48);
                h6 h6Var = this.a;
                PlaytimeOptions playtimeOptions2 = this.c;
                h6.a(h6Var, playtimeOptions2 != null ? playtimeOptions2.wrapper : null);
                vg.b(this.a.a);
                h6.a(this.a, this.c);
                String str2 = this.d;
                if (str2 != null && str2.length() != 0) {
                    String str3 = this.d;
                    cf cfVar2 = this.a.b;
                    cfVar2.getClass();
                    if (!Intrinsics.b(str3, cfVar2.a.get("h", ""))) {
                        c1 c1VarB = z3.b();
                        String str4 = this.d;
                        c1VarB.b = str4;
                        this.a.b.a(str4);
                    }
                }
                PlaytimeOptions playtimeOptions3 = this.c;
                w.a(playtimeOptions3 != null ? playtimeOptions3.getParams() : null);
                cf cfVar3 = this.a.b;
                PlaytimeOptions playtimeOptions4 = this.c;
                cfVar3.a(playtimeOptions4 != null ? playtimeOptions4.getExtensions() : null);
                if (d6.c.get()) {
                    JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Already initialized.");
                    logInfo.withTag(f7.p);
                    logInfo.log();
                    h6 h6Var2 = this.a;
                    Context context = h6Var2.a;
                    PlaytimeOptions playtimeOptions5 = this.c;
                    h6Var2.a(context, playtimeOptions5 != null ? playtimeOptions5.getParams() : null, false);
                } else {
                    JoeLogger.Log logInfo2 = ((JoeLogger) e7.a.getValue()).info("Initializing SDK with PlaytimeOptions");
                    logInfo2.withTag(f7.p);
                    logInfo2.withData("options", this.c);
                    logInfo2.log();
                    ((z4) z3.G.getValue()).a(this.a.a, c9Var);
                    if (this.a.b.a() == 0) {
                        this.a.b.a("bg", Long.valueOf(System.currentTimeMillis()));
                    }
                    h6 h6Var3 = this.a;
                    h6.a(h6Var3, h6Var3.a);
                    h6 h6Var4 = this.a;
                    boolean z2 = h6Var4.c == InitType.AUTO;
                    Boolean bool = (Boolean) h6Var4.b.a("i", Boolean.TYPE, Boolean.FALSE);
                    boolean z3 = z2 && !(bool != null ? bool.booleanValue() : false);
                    try {
                        if (z3) {
                            z3.b().a(this.c, this.a.f);
                        } else {
                            c1 c1VarB2 = z3.b();
                            h6 h6Var5 = this.a;
                            c1VarB2.a(h6Var5.a, this.c, false, h6Var5.f, h6Var5.c);
                        }
                        io.adjoe.sdk.internal.o.a(this.a.a, z3);
                        cf cfVar4 = this.a.b;
                        cfVar4.getClass();
                        if (cfVar4.a.get("i", false)) {
                            if (!io.adjoe.sdk.internal.o.t(this.a.a)) {
                                cf cfVar5 = this.a.b;
                                cfVar5.getClass();
                                if (!cfVar5.a.get("bl", false)) {
                                    h6 h6Var6 = this.a;
                                    Context context2 = h6Var6.a;
                                    playtimeOptions = this.c;
                                    if (playtimeOptions != null) {
                                        params = playtimeOptions.getParams();
                                    } else {
                                        params = null;
                                    }
                                    h6Var6.a(context2, params, true);
                                }
                            }
                            io.adjoe.sdk.internal.o.a(this.a.a);
                            t4.a(this.a.a);
                            h6 h6Var7 = this.a;
                            Context context3 = h6Var7.a;
                            PlaytimeOptions playtimeOptions6 = this.c;
                            h6Var7.a(context3, playtimeOptions6 != null ? playtimeOptions6.getParams() : null, true);
                        } else {
                            h6 h6Var8 = this.a;
                            Context context4 = h6Var8.a;
                            playtimeOptions = this.c;
                            if (playtimeOptions != null) {
                                params = playtimeOptions.getParams();
                            } else {
                                params = null;
                            }
                            h6Var8.a(context4, params, true);
                        }
                    } catch (d1 e) {
                        if (e.a != 406) {
                            throw e;
                        }
                        h6 h6Var9 = this.a;
                        Context context5 = h6Var9.a;
                        PlaytimeOptions playtimeOptions7 = this.c;
                        h6Var9.a(context5, playtimeOptions7 != null ? playtimeOptions7.getParams() : null, true);
                    }
                }
            } catch (d1 e2) {
                int i2 = e2.a;
                PlaytimeException playtimeExceptionA = e1.a(e2);
                JoeLogger.Log logInfo3 = ((JoeLogger) e7.a.getValue()).info("Initialization failed with backend exception. Status code: " + i2);
                logInfo3.withTag(f7.p);
                logInfo3.log();
                e2.printStackTrace();
                h6 h6Var10 = this.a;
                Context context6 = h6Var10.a;
                PlaytimeOptions playtimeOptions8 = this.c;
                h6.a(h6Var10, context6, playtimeExceptionA, playtimeOptions8 != null ? playtimeOptions8.getParams() : null);
            }
        } catch (AdjoeProtectionNativeException e3) {
            JoeLogger.Log logInfo4 = ((JoeLogger) e7.a.getValue()).info("An internal service error related to this build occurred.");
            logInfo4.withTag(f7.p);
            logInfo4.log();
            e3.printStackTrace();
            h6 h6Var11 = this.a;
            Context context7 = h6Var11.a;
            PlaytimeException playtimeExceptionM671getThrowable = PlaytimeException.Errors.INTERNAL_ERROR.m671getThrowable((Throwable) e3);
            PlaytimeOptions playtimeOptions9 = this.c;
            h6.a(h6Var11, context7, playtimeExceptionM671getThrowable, playtimeOptions9 != null ? playtimeOptions9.getParams() : null);
        } catch (Exception e4) {
            JoeLogger.Log logInfo5 = ((JoeLogger) e7.a.getValue()).info("Initialization failed with exception");
            logInfo5.withTag(f7.p);
            logInfo5.withData("reason", e4.getMessage());
            logInfo5.log();
            e4.printStackTrace();
            h6 h6Var12 = this.a;
            Context context8 = h6Var12.a;
            PlaytimeException playtimeException = new PlaytimeException(e4);
            PlaytimeOptions playtimeOptions10 = this.c;
            h6.a(h6Var12, context8, playtimeException, playtimeOptions10 != null ? playtimeOptions10.getParams() : null);
        }
        return Unit.a;
    }
}
