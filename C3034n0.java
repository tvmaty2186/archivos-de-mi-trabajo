package io.adjoe.foundation;

import defpackage.cd1;
import defpackage.ki1;
import defpackage.l8c;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogConfig;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: io.adjoe.foundation.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3034n0 extends Lambda implements Function0 {
    public final /* synthetic */ C3041r0 a;
    public final /* synthetic */ LinkedHashMap b;
    public final /* synthetic */ C3038p0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3034n0(C3041r0 c3041r0, LinkedHashMap linkedHashMap, C3038p0 c3038p0) {
        super(0);
        this.a = c3041r0;
        this.b = linkedHashMap;
        this.c = c3038p0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Iterable iterableQ0;
        Unit unit;
        Unit unit2;
        Set setKeySet;
        C3041r0 c3041r0 = this.a;
        LinkedHashMap linkedHashMap = this.b;
        c3041r0.getClass();
        for (String str : linkedHashMap.keySet()) {
            c3041r0.d.getClass();
            str.getClass();
            String strU = kotlin.text.d.u(str, ".bin", ".sent", false);
            Map map = (Map) linkedHashMap.get(str);
            if (map == null || (setKeySet = map.keySet()) == null || (iterableQ0 = CollectionsKt.q0(setKeySet)) == null) {
                iterableQ0 = EmptyList.INSTANCE;
            }
            C0 c0 = c3041r0.b;
            synchronized (c0) {
                try {
                    iterableQ0.getClass();
                    String str2 = (String) c0.f.get(str);
                    if (str2 != null && str2.length() > 0) {
                        c0.a();
                    }
                    File file = new File(c0.a.getFilesDir(), str);
                    File file2 = new File(c0.a.getFilesDir(), strU);
                    Set setT0 = CollectionsKt.t0(iterableQ0);
                    ArrayList arrayList = new ArrayList();
                    try {
                        Charset charset = Charsets.UTF_8;
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset), 8192);
                        try {
                            List listN = kotlin.sequences.a.n(ki1.D(bufferedReader));
                            bufferedReader.close();
                            unit = null;
                            try {
                                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file2, true), charset), 8192);
                                try {
                                    int i2 = 0;
                                    for (Object obj : listN) {
                                        int i3 = i2 + 1;
                                        if (i2 < 0) {
                                            cd1.n();
                                            throw null;
                                        }
                                        String str3 = (String) obj;
                                        if (setT0.contains(Integer.valueOf(i2))) {
                                            bufferedWriter.write(str3);
                                            bufferedWriter.newLine();
                                        } else if (!StringsKt.V(str3)) {
                                            arrayList.add(str3);
                                        }
                                        i2 = i3;
                                    }
                                    Unit unit3 = Unit.a;
                                    bufferedWriter.close();
                                    if (arrayList.isEmpty()) {
                                        file.delete();
                                    } else {
                                        BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), Charsets.UTF_8), 8192);
                                        try {
                                            int size = arrayList.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj2 = arrayList.get(i4);
                                                i4++;
                                                bufferedWriter2.write((String) obj2);
                                                bufferedWriter2.newLine();
                                            }
                                            Unit unit4 = Unit.a;
                                            bufferedWriter2.close();
                                        } catch (Throwable th) {
                                            try {
                                                throw th;
                                            } catch (Throwable th2) {
                                                l8c.b(bufferedWriter2, th);
                                                throw th2;
                                            }
                                        }
                                    }
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        l8c.b(bufferedWriter, th3);
                                        throw th4;
                                    }
                                }
                            } catch (Exception e) {
                                e = e;
                                LogConfig logConfig = c0.d;
                                if (logConfig == null || logConfig.getLogger() == null) {
                                    unit2 = unit;
                                } else {
                                    JoeLogger.Log logError = c0.d.getLogger().error("Failed to merge log files: " + str + " to " + strU + '.');
                                    logError.withTag(c0.d.getLogTag());
                                    logError.withError(e);
                                    logError.log();
                                    unit2 = Unit.a;
                                }
                                if (unit2 == null) {
                                    e.printStackTrace();
                                }
                            }
                        } catch (Throwable th5) {
                            try {
                                throw th5;
                            } catch (Throwable th6) {
                                l8c.b(bufferedReader, th5);
                                throw th6;
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        unit = null;
                    }
                } catch (Throwable th7) {
                    throw th7;
                }
            }
        }
        this.c.invoke();
        return Unit.a;
    }
}
