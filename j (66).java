package com.google.firebase.sessions;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import defpackage.abc;
import defpackage.af9;
import defpackage.c33;
import defpackage.d33;
import defpackage.df9;
import defpackage.go3;
import defpackage.hf9;
import defpackage.ki1;
import defpackage.rv;
import defpackage.xe9;
import defpackage.xo3;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends Handler {
    public boolean a;
    public long b;
    public final ArrayList c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Looper looper) {
        super(looper);
        looper.getClass();
        this.c = new ArrayList();
    }

    public final void a(Messenger messenger) {
        if (this.a) {
            Object objB = go3.c().b(f.class);
            objB.getClass();
            df9 df9Var = ((f) objB).e;
            if (df9Var != null) {
                c(messenger, df9Var.a);
                return;
            } else {
                Intrinsics.h("currentSession");
                throw null;
            }
        }
        Object objB2 = go3.c().b(af9.class);
        objB2.getClass();
        xo3 xo3Var = (xo3) ((d) ((af9) objB2)).c.get();
        String str = xo3Var != null ? xo3Var.a : null;
        if (str != null) {
            c(messenger, str);
        }
    }

    public final void b() {
        Object objB = go3.c().b(f.class);
        objB.getClass();
        f fVar = (f) objB;
        int i2 = fVar.d + 1;
        fVar.d = i2;
        String strA = i2 == 0 ? fVar.c : fVar.a();
        String str = fVar.c;
        int i3 = fVar.d;
        fVar.a.getClass();
        fVar.e = new df9(i3, System.currentTimeMillis() * 1000, strA, str);
        Object objB2 = go3.c().b(hf9.class);
        objB2.getClass();
        hf9 hf9Var = (hf9) objB2;
        Object objB3 = go3.c().b(f.class);
        objB3.getClass();
        df9 df9Var = ((f) objB3).e;
        if (df9Var == null) {
            Intrinsics.h("currentSession");
            throw null;
        }
        e eVar = (e) hf9Var;
        ki1.C(abc.b(eVar.e), null, null, new SessionFirelogPublisherImpl$logSession$1(eVar, df9Var, null), 3);
        ArrayList arrayList = new ArrayList(this.c);
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            Messenger messenger = (Messenger) obj;
            messenger.getClass();
            a(messenger);
        }
        Object objB4 = go3.c().b(af9.class);
        objB4.getClass();
        af9 af9Var = (af9) objB4;
        Object objB5 = go3.c().b(f.class);
        objB5.getClass();
        df9 df9Var2 = ((f) objB5).e;
        if (df9Var2 == null) {
            Intrinsics.h("currentSession");
            throw null;
        }
        String str2 = df9Var2.a;
        d dVar = (d) af9Var;
        str2.getClass();
        ki1.C(abc.b(dVar.b), null, null, new SessionDatastoreImpl$updateSessionId$1(dVar, str2, null), 3);
    }

    public final void c(Messenger messenger, String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("SessionUpdateExtra", str);
            Message messageObtain = Message.obtain(null, 3, 0, 0);
            messageObtain.setData(bundle);
            messenger.send(messageObtain);
        } catch (DeadObjectException unused) {
            Objects.toString(messenger);
            this.c.remove(messenger);
        } catch (Exception unused2) {
            Objects.toString(messenger);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f1  */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        xe9 xe9Var;
        Integer num;
        long jP0;
        message.getClass();
        if (this.b > message.getWhen()) {
            message.getWhen();
            return;
        }
        int i2 = message.what;
        if (i2 != 1) {
            if (i2 == 2) {
                message.getWhen();
                this.b = message.getWhen();
                return;
            }
            if (i2 != 4) {
                message.toString();
                super.handleMessage(message);
                return;
            }
            Messenger messenger = message.replyTo;
            ArrayList arrayList = this.c;
            arrayList.add(messenger);
            Messenger messenger2 = message.replyTo;
            messenger2.getClass();
            a(messenger2);
            Objects.toString(message.replyTo);
            message.getWhen();
            arrayList.size();
            return;
        }
        message.getWhen();
        if (this.a) {
            long when = message.getWhen() - this.b;
            com.google.firebase.sessions.settings.b.c.getClass();
            Object objB = go3.c().b(com.google.firebase.sessions.settings.b.class);
            objB.getClass();
            com.google.firebase.sessions.settings.b bVar = (com.google.firebase.sessions.settings.b) objB;
            Bundle bundle = (Bundle) bVar.a.b;
            d33 d33Var = null;
            d33 d33Var2 = bundle.containsKey("firebase_sessions_sessions_restart_timeout") ? new d33(rv.p0(bundle.getInt("firebase_sessions_sessions_restart_timeout"), DurationUnit.SECONDS)) : null;
            if (d33Var2 != null) {
                jP0 = d33Var2.a;
                c33 c33Var = d33.b;
                if (jP0 <= 0 || d33.h(jP0)) {
                    xe9Var = bVar.b.b().b;
                    if (xe9Var != null) {
                        Intrinsics.h("sessionConfigs");
                        throw null;
                    }
                    num = xe9Var.c;
                    if (num != null) {
                        c33 c33Var2 = d33.b;
                        d33Var = new d33(rv.p0(num.intValue(), DurationUnit.SECONDS));
                    }
                    if (d33Var != null) {
                        jP0 = d33Var.a;
                        c33 c33Var3 = d33.b;
                        if (jP0 > 0 || d33.h(jP0)) {
                            c33 c33Var4 = d33.b;
                            jP0 = rv.p0(30, DurationUnit.MINUTES);
                        }
                    } else {
                        c33 c33Var5 = d33.b;
                        jP0 = rv.p0(30, DurationUnit.MINUTES);
                    }
                }
            } else {
                xe9Var = bVar.b.b().b;
                if (xe9Var != null) {
                    Intrinsics.h("sessionConfigs");
                    throw null;
                }
                num = xe9Var.c;
                if (num != null) {
                    c33 c33Var6 = d33.b;
                    d33Var = new d33(rv.p0(num.intValue(), DurationUnit.SECONDS));
                }
                if (d33Var != null) {
                    jP0 = d33Var.a;
                    c33 c33Var7 = d33.b;
                    if (jP0 > 0) {
                        c33 c33Var8 = d33.b;
                        jP0 = rv.p0(30, DurationUnit.MINUTES);
                    } else {
                        c33 c33Var9 = d33.b;
                        jP0 = rv.p0(30, DurationUnit.MINUTES);
                    }
                } else {
                    c33 c33Var10 = d33.b;
                    jP0 = rv.p0(30, DurationUnit.MINUTES);
                }
            }
            if (when > d33.f(jP0)) {
                b();
            }
        } else {
            this.a = true;
            b();
        }
        this.b = message.getWhen();
    }
}
