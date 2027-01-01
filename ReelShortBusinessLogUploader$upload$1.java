package com.newleaf.app.android.victor.performance;

import android.app.Application;
import android.os.Build;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.manager.g;
import com.newleaf.app.android.victor.upload.StsInfoBean;
import com.unity3d.services.core.di.ServiceProvider;
import defpackage.ci2;
import defpackage.gz5;
import defpackage.j2b;
import defpackage.lm4;
import defpackage.m55;
import defpackage.mq5;
import defpackage.t97;
import defpackage.vm3;
import defpackage.ws1;
import defpackage.xxa;
import defpackage.zy5;
import java.io.File;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.performance.ReelShortBusinessLogUploader$upload$1", f = "ReelShortBusinessLogUploader.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {47, 49}, m = "invokeSuspend", n = {"manager", "directory", ServiceProvider.DIAGNOSTICS_EVENT_SENDER, "exportError", "zipFile", "submitted", "cutoff", "manager", "directory", ServiceProvider.DIAGNOSTICS_EVENT_SENDER, "exportError", "zipFile", "sts", "submitted", "cutoff"}, nl = {68, 68}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "J$0"}, v = 2)
final class ReelShortBusinessLogUploader$upload$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    public ReelShortBusinessLogUploader$upload$1(Continuation<? super ReelShortBusinessLogUploader$upload$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReelShortBusinessLogUploader$upload$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ReelShortBusinessLogUploader$upload$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01f8 A[Catch: all -> 0x02ba, Exception -> 0x02be, CancellationException -> 0x02c1, TRY_ENTER, TRY_LEAVE, TryCatch #19 {CancellationException -> 0x02c1, Exception -> 0x02be, all -> 0x02ba, blocks: (B:93:0x01ca, B:106:0x01f8, B:114:0x0217, B:116:0x0259), top: B:188:0x01ca }] */
    /* JADX WARN: Code duplicated, block: B:108:0x01fe A[Catch: all -> 0x01e7, Exception -> 0x01ed, CancellationException -> 0x01f2, TRY_ENTER, TRY_LEAVE, TryCatch #29 {CancellationException -> 0x01f2, Exception -> 0x01ed, all -> 0x01e7, blocks: (B:95:0x01ce, B:108:0x01fe), top: B:179:0x01cc }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0202  */
    /* JADX WARN: Code duplicated, block: B:112:0x020b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0217 A[Catch: all -> 0x02ba, Exception -> 0x02be, CancellationException -> 0x02c1, TRY_ENTER, TRY_LEAVE, TryCatch #19 {CancellationException -> 0x02c1, Exception -> 0x02be, all -> 0x02ba, blocks: (B:93:0x01ca, B:106:0x01f8, B:114:0x0217, B:116:0x0259), top: B:188:0x01ca }] */
    /* JADX WARN: Code duplicated, block: B:121:0x028f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0294  */
    /* JADX WARN: Code duplicated, block: B:124:0x0296  */
    /* JADX WARN: Code duplicated, block: B:126:0x0299  */
    /* JADX WARN: Code duplicated, block: B:128:0x02a2 A[PHI: r3 r4
      0x02a2: PHI (r3v10 java.io.File) = (r3v9 java.io.File), (r3v11 java.io.File) binds: [B:161:0x02f4, B:127:0x02a0] A[DONT_GENERATE, DONT_INLINE]
      0x02a2: PHI (r4v11 com.newleaf.app.android.victor.upload.b) = (r4v10 com.newleaf.app.android.victor.upload.b), (r4v12 com.newleaf.app.android.victor.upload.b) binds: [B:161:0x02f4, B:127:0x02a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:160:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:167:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:169:0x0306  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ce A[Catch: all -> 0x01e7, Exception -> 0x01ed, CancellationException -> 0x01f2, TRY_ENTER, TRY_LEAVE, TryCatch #29 {CancellationException -> 0x01f2, Exception -> 0x01ed, all -> 0x01e7, blocks: (B:95:0x01ce, B:108:0x01fe), top: B:179:0x01cc }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:99:0x01db  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.newleaf.app.android.victor.upload.b bVar;
        File file;
        int i2;
        File[] fileArrListFiles;
        File file2;
        String simpleName;
        Object objA;
        File file3;
        String str;
        File file4;
        File file5;
        long j;
        int i3;
        File file6;
        StsInfoBean stsInfoBean;
        com.newleaf.app.android.victor.upload.b bVar2;
        Object objD;
        File file7;
        boolean z;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        int i5 = 2;
        File file8 = 0;
        File file9 = null;
        file8 = 0;
        file8 = 0;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    long j2 = this.J$0;
                    int i6 = this.I$0;
                    File file10 = (File) this.L$4;
                    String str2 = (String) this.L$3;
                    File file11 = (File) this.L$2;
                    File file12 = (File) this.L$1;
                    com.newleaf.app.android.victor.upload.b bVar3 = (com.newleaf.app.android.victor.upload.b) this.L$0;
                    try {
                        kotlin.b.b(obj);
                        file5 = file10;
                        j = j2;
                        file4 = file11;
                        i3 = i6;
                        bVar = bVar3;
                        file3 = file12;
                        str = str2;
                        objA = obj;
                        file6 = file4;
                        try {
                            stsInfoBean = (StsInfoBean) objA;
                            try {
                                if (stsInfoBean == null) {
                                    Unit unit = Unit.a;
                                    if (file6 != null) {
                                        Boxing.boxBoolean(file6.delete());
                                    }
                                    if (i3 == 0) {
                                        bVar.b();
                                        vm3.k(file3);
                                        a.a.set(false);
                                    }
                                    return unit;
                                }
                                if (!bVar.c(stsInfoBean)) {
                                    Unit unit2 = Unit.a;
                                    if (file6 != null) {
                                        Boxing.boxBoolean(file6.delete());
                                    }
                                    if (i3 == 0) {
                                        bVar.b();
                                        vm3.k(file3);
                                        a.a.set(false);
                                    }
                                    return unit2;
                                }
                                String name = file5.getName();
                                name.getClass();
                                try {
                                    File file13 = file5;
                                    String str3 = str;
                                    String str4 = "log/" + AppConstants.APPID + "/anr/" + mq5.g0(System.currentTimeMillis(), "yyyy-MM-dd") + "/" + xxa.a.z() + "/" + name;
                                    lm4 lm4Var = new lm4(7);
                                    t97 t97Var = new t97(18, bVar, file3);
                                    this.L$0 = bVar;
                                    this.L$1 = file3;
                                    this.L$2 = file6;
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(str3);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(file13);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(stsInfoBean);
                                    this.I$0 = i3;
                                    this.J$0 = j;
                                    this.label = 2;
                                    bVar2 = bVar;
                                    try {
                                        objD = bVar2.d(file13, str4, lm4Var, t97Var, this);
                                        if (objD != coroutine_suspended) {
                                            bVar = bVar2;
                                            file7 = file6;
                                            file = file3;
                                            if (objD != null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            if (file7 != null) {
                                                Boxing.boxBoolean(file7.delete());
                                            }
                                            if (!z) {
                                                bVar.b();
                                                vm3.k(file);
                                                a.a.set(false);
                                            }
                                        }
                                        return coroutine_suspended;
                                    } catch (CancellationException e) {
                                        e = e;
                                        throw e;
                                    } catch (Exception unused) {
                                        bVar = bVar2;
                                        i2 = i3;
                                        file8 = file6;
                                        file = file3;
                                        if (file8 != 0) {
                                            Boxing.boxBoolean(file8.delete());
                                        }
                                        if (i2 == 0) {
                                        }
                                        return Unit.a;
                                    } catch (Throwable th) {
                                        th = th;
                                        bVar = bVar2;
                                        i5 = i3;
                                        file8 = file6;
                                        file = file3;
                                        if (file8 != 0) {
                                            Boxing.boxBoolean(file8.delete());
                                        }
                                        if (i5 == 0) {
                                            bVar.b();
                                            vm3.k(file);
                                            a.a.set(false);
                                        }
                                        throw th;
                                    }
                                } catch (CancellationException e2) {
                                    e = e2;
                                    bVar2 = bVar;
                                } catch (Exception unused2) {
                                    bVar2 = bVar;
                                } catch (Throwable th2) {
                                    th = th2;
                                    bVar2 = bVar;
                                }
                            } catch (CancellationException e3) {
                                e = e3;
                            } catch (Exception unused3) {
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (CancellationException e4) {
                            e = e4;
                        } catch (Exception unused4) {
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        throw e;
                    } catch (CancellationException e5) {
                        throw e5;
                    } catch (Exception unused5) {
                        i2 = i6;
                        file8 = file11;
                        file = file12;
                        bVar = bVar3;
                    } catch (Throwable th5) {
                        th = th5;
                        i5 = i6;
                        file8 = file11;
                        file = file12;
                        bVar = bVar3;
                        if (file8 != 0) {
                            Boxing.boxBoolean(file8.delete());
                        }
                        if (i5 == 0) {
                            bVar.b();
                            vm3.k(file);
                            a.a.set(false);
                        }
                        throw th;
                    }
                } else {
                    if (i4 != 2) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i2 = this.I$0;
                    file8 = (File) this.L$2;
                    file = (File) this.L$1;
                    bVar = (com.newleaf.app.android.victor.upload.b) this.L$0;
                    try {
                        kotlin.b.b(obj);
                        objD = obj;
                        file7 = file8;
                        if (objD != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (file7 != null) {
                            Boxing.boxBoolean(file7.delete());
                        }
                        if (!z) {
                            bVar.b();
                            vm3.k(file);
                            a.a.set(false);
                        }
                    } catch (CancellationException e6) {
                        throw e6;
                    } catch (Exception unused6) {
                        if (file8 != 0) {
                            Boxing.boxBoolean(file8.delete());
                        }
                        if (i2 == 0) {
                        }
                        return Unit.a;
                    }
                }
                if (file8 != 0) {
                    Boxing.boxBoolean(file8.delete());
                }
                if (i2 == 0) {
                    bVar.b();
                    vm3.k(file);
                    a.a.set(false);
                }
            } else {
                kotlin.b.b(obj);
                bVar = new com.newleaf.app.android.victor.upload.b();
                file = new File(AppConfig.INSTANCE.getApplication().getCacheDir(), "im-log-retrieval/" + UUID.randomUUID());
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis() - 86400000;
                    File parentFile = file.getParentFile();
                    if (parentFile != null) {
                        try {
                            fileArrListFiles = parentFile.listFiles();
                        } catch (CancellationException e7) {
                            throw e7;
                        } catch (Exception unused7) {
                            i2 = 0;
                        } catch (Throwable th6) {
                            th = th6;
                            i5 = 0;
                            if (file8 != 0) {
                                Boxing.boxBoolean(file8.delete());
                            }
                            if (i5 == 0) {
                                bVar.b();
                                vm3.k(file);
                                a.a.set(false);
                            }
                            throw th;
                        }
                    } else {
                        fileArrListFiles = null;
                    }
                    if (fileArrListFiles == null) {
                        fileArrListFiles = new File[0];
                    }
                    ArrayList arrayList = new ArrayList();
                    int length = fileArrListFiles.length;
                    int i7 = 0;
                    while (i7 < length) {
                        try {
                            try {
                                File file14 = fileArrListFiles[i7];
                                if (file14.isDirectory()) {
                                    String name2 = file14.getName();
                                    name2.getClass();
                                    if (new Regex("[0-9a-f-]{36}").matches(name2) && file14.lastModified() < jCurrentTimeMillis) {
                                        arrayList.add(file14);
                                    }
                                }
                                i7++;
                                file9 = null;
                            } catch (Throwable th7) {
                                th = th7;
                                i5 = 0;
                                file8 = 0;
                                if (file8 != 0) {
                                    Boxing.boxBoolean(file8.delete());
                                }
                                if (i5 == 0) {
                                    bVar.b();
                                    vm3.k(file);
                                    a.a.set(false);
                                }
                                throw th;
                            }
                        } catch (CancellationException e8) {
                            e = e8;
                            throw e;
                        } catch (Exception unused8) {
                            i2 = 0;
                            file8 = 0;
                            if (file8 != 0) {
                                Boxing.boxBoolean(file8.delete());
                            }
                            if (i2 == 0) {
                                bVar.b();
                                vm3.k(file);
                                a.a.set(false);
                            }
                            return Unit.a;
                        }
                    }
                    int size = arrayList.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj2 = arrayList.get(i8);
                        i8++;
                        file9 = (File) obj2;
                        file9.getClass();
                        vm3.k(file9);
                    }
                    if (!file.mkdirs()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (!g.a.equals("")) {
                        if (g.a.length() < 4) {
                            file8 = file9;
                            file8 = file9;
                        } else {
                            gz5 gz5Var = g.e;
                            if (gz5Var != null) {
                                file8 = file9;
                                gz5Var.e();
                            }
                            file8 = file9;
                            zy5.a.f("LogManager", "LogManager flushLogData su");
                            file8 = "LogManager flushLogData su";
                        }
                    }
                    try {
                        try {
                            file8 = file9;
                            Application application = AppConfig.INSTANCE.getApplication();
                            File file15 = new File(file, "system-anr.zip");
                            ci2.b(application, file15);
                            try {
                                if (Build.VERSION.SDK_INT < 30) {
                                    simpleName = "unsupported_api";
                                    file2 = file15;
                                } else {
                                    file2 = file15;
                                    simpleName = null;
                                }
                            } catch (CancellationException e9) {
                                throw e9;
                            } catch (Exception e10) {
                                e = e10;
                                file2 = file15;
                                simpleName = e.getClass().getSimpleName();
                            } catch (Throwable th8) {
                                th = th8;
                                file8 = file15;
                                i5 = 0;
                                if (file8 != 0) {
                                    Boxing.boxBoolean(file8.delete());
                                }
                                if (i5 == 0) {
                                    bVar.b();
                                    vm3.k(file);
                                    a.a.set(false);
                                }
                                throw th;
                            }
                        } catch (CancellationException e11) {
                            throw e11;
                        } catch (Exception e12) {
                            e = e12;
                            file2 = null;
                        }
                        File file16 = new File(file, g.a());
                        b.a(file16, new File(g.d()), g.c(), file2, simpleName);
                        com.newleaf.app.android.victor.upload.a aVar = com.newleaf.app.android.victor.upload.b.e;
                        this.L$0 = bVar;
                        this.L$1 = file;
                        this.L$2 = file2;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(simpleName);
                        this.L$4 = file16;
                        this.I$0 = 0;
                        this.J$0 = jCurrentTimeMillis;
                        this.label = 1;
                        objA = aVar.a(this);
                        if (objA != coroutine_suspended) {
                            file3 = file;
                            str = simpleName;
                            file4 = file2;
                            file5 = file16;
                            j = jCurrentTimeMillis;
                            i3 = 0;
                            file6 = file4;
                            stsInfoBean = (StsInfoBean) objA;
                            if (stsInfoBean == null) {
                                Unit unit3 = Unit.a;
                                if (file6 != null) {
                                    Boxing.boxBoolean(file6.delete());
                                }
                                if (i3 == 0) {
                                    bVar.b();
                                    vm3.k(file3);
                                    a.a.set(false);
                                }
                                return unit3;
                            }
                            if (!bVar.c(stsInfoBean)) {
                                Unit unit4 = Unit.a;
                                if (file6 != null) {
                                    Boxing.boxBoolean(file6.delete());
                                }
                                if (i3 == 0) {
                                    bVar.b();
                                    vm3.k(file3);
                                    a.a.set(false);
                                }
                                return unit4;
                            }
                            String name3 = file5.getName();
                            name3.getClass();
                            File file17 = file5;
                            String str5 = str;
                            String str6 = "log/" + AppConstants.APPID + "/anr/" + mq5.g0(System.currentTimeMillis(), "yyyy-MM-dd") + "/" + xxa.a.z() + "/" + name3;
                            lm4 lm4Var2 = new lm4(7);
                            t97 t97Var2 = new t97(18, bVar, file3);
                            this.L$0 = bVar;
                            this.L$1 = file3;
                            this.L$2 = file6;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(str5);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(file17);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(stsInfoBean);
                            this.I$0 = i3;
                            this.J$0 = j;
                            this.label = 2;
                            bVar2 = bVar;
                            objD = bVar2.d(file17, str6, lm4Var2, t97Var2, this);
                            if (objD != coroutine_suspended) {
                                bVar = bVar2;
                                file7 = file6;
                                file = file3;
                                if (objD != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (file7 != null) {
                                    Boxing.boxBoolean(file7.delete());
                                }
                                if (!z) {
                                    bVar.b();
                                    vm3.k(file);
                                    a.a.set(false);
                                }
                            }
                            throw e;
                        }
                        return coroutine_suspended;
                    } catch (CancellationException e13) {
                        throw e13;
                    } catch (Exception unused9) {
                        i2 = 0;
                    } catch (Throwable th9) {
                        th = th9;
                        i5 = 0;
                        if (file8 != 0) {
                            Boxing.boxBoolean(file8.delete());
                        }
                        if (i5 == 0) {
                            bVar.b();
                            vm3.k(file);
                            a.a.set(false);
                        }
                        throw th;
                    }
                } catch (CancellationException e14) {
                    e = e14;
                } catch (Exception unused10) {
                    i2 = 0;
                } catch (Throwable th10) {
                    th = th10;
                    i5 = 0;
                }
            }
            return Unit.a;
        } catch (Throwable th11) {
            th = th11;
        }
    }
}
