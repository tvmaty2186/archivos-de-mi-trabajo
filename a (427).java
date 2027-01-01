package com.newleaf.app.android.victor.player.ad;

import android.os.SystemClock;
import defpackage.aj1;
import defpackage.c0;
import defpackage.cb;
import defpackage.j2b;
import defpackage.m55;
import defpackage.oz;
import defpackage.r32;
import defpackage.zi1;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Lazy;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static Long b;
    public static final a a = new a();
    public static final kotlinx.coroutines.channels.a c = r32.a(Integer.MAX_VALUE, 6, null);

    static {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new AlgorithmAdStrategyStore$1(null));
    }

    public static File a(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        return new File(com.newleaf.app.android.victor.manager.e.b(), oz.E(bArrDigest, "", new cb(7), 30).concat(".json"));
    }

    public static void b() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l = b;
        if (l == null || jElapsedRealtime - l.longValue() >= 3600000) {
            b = Long.valueOf(jElapsedRealtime);
            File[] fileArrListFiles = com.newleaf.app.android.victor.manager.e.b().listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    if (file.isFile() && System.currentTimeMillis() - file.lastModified() >= 86400000) {
                        file.getName();
                        file.delete();
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, ContinuationImpl continuationImpl) {
        AlgorithmAdStrategyStore$read$1 algorithmAdStrategyStore$read$1;
        String str2;
        zi1 zi1Var;
        if (continuationImpl instanceof AlgorithmAdStrategyStore$read$1) {
            algorithmAdStrategyStore$read$1 = (AlgorithmAdStrategyStore$read$1) continuationImpl;
            int i2 = algorithmAdStrategyStore$read$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                algorithmAdStrategyStore$read$1.label = i2 - Integer.MIN_VALUE;
            } else {
                algorithmAdStrategyStore$read$1 = new AlgorithmAdStrategyStore$read$1(this, continuationImpl);
            }
        } else {
            algorithmAdStrategyStore$read$1 = new AlgorithmAdStrategyStore$read$1(this, continuationImpl);
        }
        Object obj = algorithmAdStrategyStore$read$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = algorithmAdStrategyStore$read$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            aj1 aj1Var = new aj1();
            c0 c0Var = new c0(6, aj1Var, str);
            algorithmAdStrategyStore$read$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            algorithmAdStrategyStore$read$1.L$1 = aj1Var;
            algorithmAdStrategyStore$read$1.label = 1;
            if (c.x(c0Var, algorithmAdStrategyStore$read$1) != coroutine_suspended) {
                str2 = str;
                zi1Var = aj1Var;
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            return obj;
        }
        zi1Var = (zi1) algorithmAdStrategyStore$read$1.L$1;
        str2 = (String) algorithmAdStrategyStore$read$1.L$0;
        kotlin.b.b(obj);
        algorithmAdStrategyStore$read$1.L$0 = SpillingKt.nullOutSpilledVariable(str2);
        algorithmAdStrategyStore$read$1.L$1 = SpillingKt.nullOutSpilledVariable(zi1Var);
        algorithmAdStrategyStore$read$1.label = 2;
        Object objM = ((aj1) zi1Var).m(algorithmAdStrategyStore$read$1);
        return objM == coroutine_suspended ? coroutine_suspended : objM;
    }
}
