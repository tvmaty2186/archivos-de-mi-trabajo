package com.newleaf.app.android.victor.cmsrn.bundle;

import android.os.SystemClock;
import defpackage.au0;
import defpackage.bh7;
import defpackage.iz4;
import defpackage.j2b;
import defpackage.jz4;
import defpackage.m55;
import defpackage.px8;
import defpackage.rv;
import defpackage.vm3;
import defpackage.ws1;
import defpackage.yzb;
import defpackage.zt0;
import defpackage.zy5;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Ljz4;", "<anonymous>", "(Lws1;)Ljz4;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.bundle.BundleInstaller$install$2", f = "BundleInstaller.kt", i = {0, 0, 0}, l = {128}, m = "invokeSuspend", n = {"$this$withContext", "lock", "result"}, nl = {129}, s = {"L$0", "L$1", "L$2"}, v = 2)
final class BundleInstaller$install$2 extends SuspendLambda implements Function2<ws1, Continuation<? super jz4>, Object> {
    final /* synthetic */ String $expectedJsMd5;
    final /* synthetic */ String $expectedZipMd5;
    final /* synthetic */ au0 $key;
    final /* synthetic */ File $zipFile;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BundleInstaller$install$2(au0 au0Var, String str, String str2, File file, Continuation<? super BundleInstaller$install$2> continuation) {
        super(2, continuation);
        this.$key = au0Var;
        this.$expectedJsMd5 = str;
        this.$expectedZipMd5 = str2;
        this.$zipFile = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BundleInstaller$install$2 bundleInstaller$install$2 = new BundleInstaller$install$2(this.$key, this.$expectedJsMd5, this.$expectedZipMd5, this.$zipFile, continuation);
        bundleInstaller$install$2.L$0 = obj;
        return bundleInstaller$install$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super jz4> continuation) {
        return ((BundleInstaller$install$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00e5 A[Catch: all -> 0x00e2, TRY_ENTER, TryCatch #0 {all -> 0x00e2, blocks: (B:20:0x0069, B:22:0x0073, B:28:0x007f, B:31:0x008b, B:39:0x00a3, B:34:0x0095, B:37:0x009d, B:47:0x00e5, B:49:0x00eb, B:57:0x0106, B:52:0x00f5, B:55:0x0100, B:60:0x0111, B:65:0x0158, B:68:0x0168, B:71:0x0181, B:73:0x0194, B:76:0x01a4, B:79:0x01ac, B:81:0x01b2, B:85:0x01c4, B:87:0x01ca, B:90:0x01d7, B:92:0x01dd, B:95:0x01ea, B:64:0x014d, B:98:0x0224, B:61:0x0140), top: B:111:0x0069, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00eb A[Catch: all -> 0x00e2, TryCatch #0 {all -> 0x00e2, blocks: (B:20:0x0069, B:22:0x0073, B:28:0x007f, B:31:0x008b, B:39:0x00a3, B:34:0x0095, B:37:0x009d, B:47:0x00e5, B:49:0x00eb, B:57:0x0106, B:52:0x00f5, B:55:0x0100, B:60:0x0111, B:65:0x0158, B:68:0x0168, B:71:0x0181, B:73:0x0194, B:76:0x01a4, B:79:0x01ac, B:81:0x01b2, B:85:0x01c4, B:87:0x01ca, B:90:0x01d7, B:92:0x01dd, B:95:0x01ea, B:64:0x014d, B:98:0x0224, B:61:0x0140), top: B:111:0x0069, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f5 A[Catch: all -> 0x00e2, TryCatch #0 {all -> 0x00e2, blocks: (B:20:0x0069, B:22:0x0073, B:28:0x007f, B:31:0x008b, B:39:0x00a3, B:34:0x0095, B:37:0x009d, B:47:0x00e5, B:49:0x00eb, B:57:0x0106, B:52:0x00f5, B:55:0x0100, B:60:0x0111, B:65:0x0158, B:68:0x0168, B:71:0x0181, B:73:0x0194, B:76:0x01a4, B:79:0x01ac, B:81:0x01b2, B:85:0x01c4, B:87:0x01ca, B:90:0x01d7, B:92:0x01dd, B:95:0x01ea, B:64:0x014d, B:98:0x0224, B:61:0x0140), top: B:111:0x0069, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:55:0x0100 A[Catch: all -> 0x00e2, TryCatch #0 {all -> 0x00e2, blocks: (B:20:0x0069, B:22:0x0073, B:28:0x007f, B:31:0x008b, B:39:0x00a3, B:34:0x0095, B:37:0x009d, B:47:0x00e5, B:49:0x00eb, B:57:0x0106, B:52:0x00f5, B:55:0x0100, B:60:0x0111, B:65:0x0158, B:68:0x0168, B:71:0x0181, B:73:0x0194, B:76:0x01a4, B:79:0x01ac, B:81:0x01b2, B:85:0x01c4, B:87:0x01ca, B:90:0x01d7, B:92:0x01dd, B:95:0x01ea, B:64:0x014d, B:98:0x0224, B:61:0x0140), top: B:111:0x0069, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0106 A[Catch: all -> 0x00e2, TRY_LEAVE, TryCatch #0 {all -> 0x00e2, blocks: (B:20:0x0069, B:22:0x0073, B:28:0x007f, B:31:0x008b, B:39:0x00a3, B:34:0x0095, B:37:0x009d, B:47:0x00e5, B:49:0x00eb, B:57:0x0106, B:52:0x00f5, B:55:0x0100, B:60:0x0111, B:65:0x0158, B:68:0x0168, B:71:0x0181, B:73:0x0194, B:76:0x01a4, B:79:0x01ac, B:81:0x01b2, B:85:0x01c4, B:87:0x01ca, B:90:0x01d7, B:92:0x01dd, B:95:0x01ea, B:64:0x014d, B:98:0x0224, B:61:0x0140), top: B:111:0x0069, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0111 A[Catch: all -> 0x00e2, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00e2, blocks: (B:20:0x0069, B:22:0x0073, B:28:0x007f, B:31:0x008b, B:39:0x00a3, B:34:0x0095, B:37:0x009d, B:47:0x00e5, B:49:0x00eb, B:57:0x0106, B:52:0x00f5, B:55:0x0100, B:60:0x0111, B:65:0x0158, B:68:0x0168, B:71:0x0181, B:73:0x0194, B:76:0x01a4, B:79:0x01ac, B:81:0x01b2, B:85:0x01c4, B:87:0x01ca, B:90:0x01d7, B:92:0x01dd, B:95:0x01ea, B:64:0x014d, B:98:0x0224, B:61:0x0140), top: B:111:0x0069, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0168 A[Catch: all -> 0x00e2, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00e2, blocks: (B:20:0x0069, B:22:0x0073, B:28:0x007f, B:31:0x008b, B:39:0x00a3, B:34:0x0095, B:37:0x009d, B:47:0x00e5, B:49:0x00eb, B:57:0x0106, B:52:0x00f5, B:55:0x0100, B:60:0x0111, B:65:0x0158, B:68:0x0168, B:71:0x0181, B:73:0x0194, B:76:0x01a4, B:79:0x01ac, B:81:0x01b2, B:85:0x01c4, B:87:0x01ca, B:90:0x01d7, B:92:0x01dd, B:95:0x01ea, B:64:0x014d, B:98:0x0224, B:61:0x0140), top: B:111:0x0069, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0181 A[Catch: all -> 0x00e2, TRY_ENTER, TryCatch #0 {all -> 0x00e2, blocks: (B:20:0x0069, B:22:0x0073, B:28:0x007f, B:31:0x008b, B:39:0x00a3, B:34:0x0095, B:37:0x009d, B:47:0x00e5, B:49:0x00eb, B:57:0x0106, B:52:0x00f5, B:55:0x0100, B:60:0x0111, B:65:0x0158, B:68:0x0168, B:71:0x0181, B:73:0x0194, B:76:0x01a4, B:79:0x01ac, B:81:0x01b2, B:85:0x01c4, B:87:0x01ca, B:90:0x01d7, B:92:0x01dd, B:95:0x01ea, B:64:0x014d, B:98:0x0224, B:61:0x0140), top: B:111:0x0069, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0194 A[Catch: all -> 0x00e2, TRY_LEAVE, TryCatch #0 {all -> 0x00e2, blocks: (B:20:0x0069, B:22:0x0073, B:28:0x007f, B:31:0x008b, B:39:0x00a3, B:34:0x0095, B:37:0x009d, B:47:0x00e5, B:49:0x00eb, B:57:0x0106, B:52:0x00f5, B:55:0x0100, B:60:0x0111, B:65:0x0158, B:68:0x0168, B:71:0x0181, B:73:0x0194, B:76:0x01a4, B:79:0x01ac, B:81:0x01b2, B:85:0x01c4, B:87:0x01ca, B:90:0x01d7, B:92:0x01dd, B:95:0x01ea, B:64:0x014d, B:98:0x0224, B:61:0x0140), top: B:111:0x0069, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01a4 A[Catch: all -> 0x00e2, TRY_ENTER, TryCatch #0 {all -> 0x00e2, blocks: (B:20:0x0069, B:22:0x0073, B:28:0x007f, B:31:0x008b, B:39:0x00a3, B:34:0x0095, B:37:0x009d, B:47:0x00e5, B:49:0x00eb, B:57:0x0106, B:52:0x00f5, B:55:0x0100, B:60:0x0111, B:65:0x0158, B:68:0x0168, B:71:0x0181, B:73:0x0194, B:76:0x01a4, B:79:0x01ac, B:81:0x01b2, B:85:0x01c4, B:87:0x01ca, B:90:0x01d7, B:92:0x01dd, B:95:0x01ea, B:64:0x014d, B:98:0x0224, B:61:0x0140), top: B:111:0x0069, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b2 A[Catch: all -> 0x00e2, TRY_LEAVE, TryCatch #0 {all -> 0x00e2, blocks: (B:20:0x0069, B:22:0x0073, B:28:0x007f, B:31:0x008b, B:39:0x00a3, B:34:0x0095, B:37:0x009d, B:47:0x00e5, B:49:0x00eb, B:57:0x0106, B:52:0x00f5, B:55:0x0100, B:60:0x0111, B:65:0x0158, B:68:0x0168, B:71:0x0181, B:73:0x0194, B:76:0x01a4, B:79:0x01ac, B:81:0x01b2, B:85:0x01c4, B:87:0x01ca, B:90:0x01d7, B:92:0x01dd, B:95:0x01ea, B:64:0x014d, B:98:0x0224, B:61:0x0140), top: B:111:0x0069, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c4 A[Catch: all -> 0x00e2, TRY_ENTER, TryCatch #0 {all -> 0x00e2, blocks: (B:20:0x0069, B:22:0x0073, B:28:0x007f, B:31:0x008b, B:39:0x00a3, B:34:0x0095, B:37:0x009d, B:47:0x00e5, B:49:0x00eb, B:57:0x0106, B:52:0x00f5, B:55:0x0100, B:60:0x0111, B:65:0x0158, B:68:0x0168, B:71:0x0181, B:73:0x0194, B:76:0x01a4, B:79:0x01ac, B:81:0x01b2, B:85:0x01c4, B:87:0x01ca, B:90:0x01d7, B:92:0x01dd, B:95:0x01ea, B:64:0x014d, B:98:0x0224, B:61:0x0140), top: B:111:0x0069, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01d7 A[Catch: all -> 0x00e2, TRY_ENTER, TryCatch #0 {all -> 0x00e2, blocks: (B:20:0x0069, B:22:0x0073, B:28:0x007f, B:31:0x008b, B:39:0x00a3, B:34:0x0095, B:37:0x009d, B:47:0x00e5, B:49:0x00eb, B:57:0x0106, B:52:0x00f5, B:55:0x0100, B:60:0x0111, B:65:0x0158, B:68:0x0168, B:71:0x0181, B:73:0x0194, B:76:0x01a4, B:79:0x01ac, B:81:0x01b2, B:85:0x01c4, B:87:0x01ca, B:90:0x01d7, B:92:0x01dd, B:95:0x01ea, B:64:0x014d, B:98:0x0224, B:61:0x0140), top: B:111:0x0069, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01dd A[Catch: all -> 0x00e2, TRY_LEAVE, TryCatch #0 {all -> 0x00e2, blocks: (B:20:0x0069, B:22:0x0073, B:28:0x007f, B:31:0x008b, B:39:0x00a3, B:34:0x0095, B:37:0x009d, B:47:0x00e5, B:49:0x00eb, B:57:0x0106, B:52:0x00f5, B:55:0x0100, B:60:0x0111, B:65:0x0158, B:68:0x0168, B:71:0x0181, B:73:0x0194, B:76:0x01a4, B:79:0x01ac, B:81:0x01b2, B:85:0x01c4, B:87:0x01ca, B:90:0x01d7, B:92:0x01dd, B:95:0x01ea, B:64:0x014d, B:98:0x0224, B:61:0x0140), top: B:111:0x0069, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01ea A[Catch: all -> 0x00e2, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00e2, blocks: (B:20:0x0069, B:22:0x0073, B:28:0x007f, B:31:0x008b, B:39:0x00a3, B:34:0x0095, B:37:0x009d, B:47:0x00e5, B:49:0x00eb, B:57:0x0106, B:52:0x00f5, B:55:0x0100, B:60:0x0111, B:65:0x0158, B:68:0x0168, B:71:0x0181, B:73:0x0194, B:76:0x01a4, B:79:0x01ac, B:81:0x01b2, B:85:0x01c4, B:87:0x01ca, B:90:0x01d7, B:92:0x01dd, B:95:0x01ea, B:64:0x014d, B:98:0x0224, B:61:0x0140), top: B:111:0x0069, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0224 A[Catch: all -> 0x00e2, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00e2, blocks: (B:20:0x0069, B:22:0x0073, B:28:0x007f, B:31:0x008b, B:39:0x00a3, B:34:0x0095, B:37:0x009d, B:47:0x00e5, B:49:0x00eb, B:57:0x0106, B:52:0x00f5, B:55:0x0100, B:60:0x0111, B:65:0x0158, B:68:0x0168, B:71:0x0181, B:73:0x0194, B:76:0x01a4, B:79:0x01ac, B:81:0x01b2, B:85:0x01c4, B:87:0x01ca, B:90:0x01d7, B:92:0x01dd, B:95:0x01ea, B:64:0x014d, B:98:0x0224, B:61:0x0140), top: B:111:0x0069, outer: #2, inners: #1 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:95:0x01ea, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zExists;
        File fileI;
        Object objM806constructorimpl;
        long jElapsedRealtime;
        Object obj2;
        File file;
        String strZ;
        Object iz4Var;
        File fileI2;
        String strZ2;
        boolean zEqualsIgnoreCase;
        boolean zEqualsIgnoreCase2;
        Object objPutIfAbsent;
        ws1 ws1Var = (ws1) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jz4 jz4Var = (jz4) this.L$2;
            kotlin.b.b(obj);
            return jz4Var;
        }
        kotlin.b.b(obj);
        if (!this.$key.a()) {
            ConcurrentHashMap concurrentHashMap = d.a;
            return d.d(this.$key, "ROUTE_PARAM_INVALID", "invalid bundle identity", null);
        }
        ConcurrentHashMap concurrentHashMap2 = d.a;
        au0 au0Var = this.$key;
        Object reentrantLock = concurrentHashMap2.get(au0Var);
        if (reentrantLock == null && (objPutIfAbsent = concurrentHashMap2.putIfAbsent(au0Var, (reentrantLock = new ReentrantLock()))) != null) {
            reentrantLock = objPutIfAbsent;
        }
        ReentrantLock reentrantLock2 = (ReentrantLock) reentrantLock;
        String str = this.$expectedJsMd5;
        au0 au0Var2 = this.$key;
        String str2 = this.$expectedZipMd5;
        File file2 = this.$zipFile;
        reentrantLock2.lock();
        if (str != null) {
            try {
                try {
                    String string = StringsKt.x0(str).toString();
                    if (string == null) {
                        ConcurrentHashMap concurrentHashMap3 = d.a;
                        iz4Var = d.d(au0Var2, "BUNDLE_MD5_MISMATCH", "expected js md5 required", null);
                        fileI2 = f.i(au0Var2);
                    } else {
                        if (string.length() <= 0) {
                            string = null;
                        }
                        if (string == null) {
                            ConcurrentHashMap concurrentHashMap4 = d.a;
                            iz4Var = d.d(au0Var2, "BUNDLE_MD5_MISMATCH", "expected js md5 required", null);
                            fileI2 = f.i(au0Var2);
                        } else {
                            File fileA = f.a(au0Var2);
                            if (fileA.exists()) {
                                ConcurrentHashMap concurrentHashMap5 = d.a;
                                if (StringsKt.V(string)) {
                                    zEqualsIgnoreCase2 = true;
                                } else {
                                    String strZ3 = bh7.z(fileA);
                                    zEqualsIgnoreCase2 = strZ3 == null ? false : strZ3.equalsIgnoreCase(string);
                                }
                                if (zEqualsIgnoreCase2) {
                                    zt0 zt0Var = new zt0(System.currentTimeMillis(), fileA.length(), au0Var2.b(), au0Var2.c, string);
                                    d.f(au0Var2);
                                    zy5.a.f("CMSRN-Installer", "install idempotent short-circuit " + au0Var2);
                                    iz4Var = new iz4(zt0Var);
                                    fileI2 = f.i(au0Var2);
                                } else {
                                    zExists = fileA.exists();
                                    if (str2 != null) {
                                        ConcurrentHashMap concurrentHashMap6 = d.a;
                                        if (StringsKt.V(str2)) {
                                            zEqualsIgnoreCase = true;
                                        } else {
                                            file2.getClass();
                                            strZ2 = bh7.z(file2);
                                            if (strZ2 == null) {
                                                zEqualsIgnoreCase = false;
                                            } else {
                                                zEqualsIgnoreCase = strZ2.equalsIgnoreCase(str2);
                                            }
                                        }
                                        if (zEqualsIgnoreCase) {
                                            yzb.F("rn_bundle_unzip_count", kotlin.collections.b.h(new Pair("bundleName", au0Var2.b()), new Pair("bundleVersion", au0Var2.c)));
                                            fileI = f.i(au0Var2);
                                            vm3.k(fileI);
                                            fileI.mkdirs();
                                            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                            try {
                                                px8 px8Var = Result.Companion;
                                                rv.u0(file2, fileI);
                                                objM806constructorimpl = Result.m806constructorimpl(Unit.a);
                                            } catch (Throwable th) {
                                                px8 px8Var2 = Result.Companion;
                                                objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
                                            }
                                            jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                                            obj2 = objM806constructorimpl;
                                            if (Result.m812isFailureimpl(objM806constructorimpl)) {
                                                ConcurrentHashMap concurrentHashMap7 = d.a;
                                                d.b(au0Var2, false, jElapsedRealtime);
                                                vm3.k(fileI);
                                                iz4Var = d.d(au0Var2, "BUNDLE_EXTRACT_FAILED", "unzip failed", Result.m809exceptionOrNullimpl(obj2));
                                                fileI2 = f.i(au0Var2);
                                            } else {
                                                ConcurrentHashMap concurrentHashMap8 = d.a;
                                                d.b(au0Var2, true, jElapsedRealtime);
                                                file = new File(fileI, "index.bundle");
                                                if (file.exists()) {
                                                    strZ = bh7.z(file);
                                                    if (strZ == null) {
                                                        strZ = "";
                                                    }
                                                    if (!strZ.equalsIgnoreCase(string)) {
                                                        vm3.k(fileI);
                                                        iz4Var = d.d(au0Var2, "BUNDLE_MD5_MISMATCH", "js md5 mismatch", null);
                                                        fileI2 = f.i(au0Var2);
                                                    } else if (!zExists && !f.d(au0Var2)) {
                                                        iz4Var = d.d(au0Var2, "BUNDLE_EXTRACT_FAILED", "delete corrupt target failed", null);
                                                        fileI2 = f.i(au0Var2);
                                                    } else if (f.c(au0Var2, fileI)) {
                                                        zt0 zt0Var2 = new zt0(System.currentTimeMillis(), f.a(au0Var2).length(), au0Var2.b(), au0Var2.c, strZ);
                                                        d.f(au0Var2);
                                                        zy5.a.f("CMSRN-Installer", "install success " + au0Var2);
                                                        iz4Var = new iz4(zt0Var2);
                                                        fileI2 = f.i(au0Var2);
                                                    } else {
                                                        iz4Var = d.d(au0Var2, "BUNDLE_EXTRACT_FAILED", "commit failed", null);
                                                        fileI2 = f.i(au0Var2);
                                                    }
                                                } else {
                                                    vm3.k(fileI);
                                                    iz4Var = d.d(au0Var2, "BUNDLE_EXTRACT_FAILED", "missing index.bundle", null);
                                                    fileI2 = f.i(au0Var2);
                                                }
                                            }
                                        } else {
                                            iz4Var = d.d(au0Var2, "BUNDLE_MD5_MISMATCH", "zip md5 mismatch", null);
                                            fileI2 = f.i(au0Var2);
                                        }
                                    } else {
                                        yzb.F("rn_bundle_unzip_count", kotlin.collections.b.h(new Pair("bundleName", au0Var2.b()), new Pair("bundleVersion", au0Var2.c)));
                                        fileI = f.i(au0Var2);
                                        vm3.k(fileI);
                                        fileI.mkdirs();
                                        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                                        px8 px8Var3 = Result.Companion;
                                        rv.u0(file2, fileI);
                                        objM806constructorimpl = Result.m806constructorimpl(Unit.a);
                                        jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime3;
                                        obj2 = objM806constructorimpl;
                                        if (Result.m812isFailureimpl(objM806constructorimpl)) {
                                            ConcurrentHashMap concurrentHashMap9 = d.a;
                                            d.b(au0Var2, false, jElapsedRealtime);
                                            vm3.k(fileI);
                                            iz4Var = d.d(au0Var2, "BUNDLE_EXTRACT_FAILED", "unzip failed", Result.m809exceptionOrNullimpl(obj2));
                                            fileI2 = f.i(au0Var2);
                                        } else {
                                            ConcurrentHashMap concurrentHashMap10 = d.a;
                                            d.b(au0Var2, true, jElapsedRealtime);
                                            file = new File(fileI, "index.bundle");
                                            if (file.exists()) {
                                                vm3.k(fileI);
                                                iz4Var = d.d(au0Var2, "BUNDLE_EXTRACT_FAILED", "missing index.bundle", null);
                                                fileI2 = f.i(au0Var2);
                                            } else {
                                                strZ = bh7.z(file);
                                                if (strZ == null) {
                                                    strZ = "";
                                                }
                                                if (!strZ.equalsIgnoreCase(string)) {
                                                    vm3.k(fileI);
                                                    iz4Var = d.d(au0Var2, "BUNDLE_MD5_MISMATCH", "js md5 mismatch", null);
                                                    fileI2 = f.i(au0Var2);
                                                } else if (!zExists) {
                                                    if (f.c(au0Var2, fileI)) {
                                                        iz4Var = d.d(au0Var2, "BUNDLE_EXTRACT_FAILED", "commit failed", null);
                                                        fileI2 = f.i(au0Var2);
                                                    } else {
                                                        zt0 zt0Var3 = new zt0(System.currentTimeMillis(), f.a(au0Var2).length(), au0Var2.b(), au0Var2.c, strZ);
                                                        d.f(au0Var2);
                                                        zy5.a.f("CMSRN-Installer", "install success " + au0Var2);
                                                        iz4Var = new iz4(zt0Var3);
                                                        fileI2 = f.i(au0Var2);
                                                    }
                                                } else if (f.c(au0Var2, fileI)) {
                                                    iz4Var = d.d(au0Var2, "BUNDLE_EXTRACT_FAILED", "commit failed", null);
                                                    fileI2 = f.i(au0Var2);
                                                } else {
                                                    zt0 zt0Var4 = new zt0(System.currentTimeMillis(), f.a(au0Var2).length(), au0Var2.b(), au0Var2.c, strZ);
                                                    d.f(au0Var2);
                                                    zy5.a.f("CMSRN-Installer", "install success " + au0Var2);
                                                    iz4Var = new iz4(zt0Var4);
                                                    fileI2 = f.i(au0Var2);
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                zExists = fileA.exists();
                                if (str2 != null) {
                                    ConcurrentHashMap concurrentHashMap11 = d.a;
                                    if (StringsKt.V(str2)) {
                                        zEqualsIgnoreCase = true;
                                    } else {
                                        file2.getClass();
                                        strZ2 = bh7.z(file2);
                                        if (strZ2 == null) {
                                            zEqualsIgnoreCase = false;
                                        } else {
                                            zEqualsIgnoreCase = strZ2.equalsIgnoreCase(str2);
                                        }
                                    }
                                    if (zEqualsIgnoreCase) {
                                        iz4Var = d.d(au0Var2, "BUNDLE_MD5_MISMATCH", "zip md5 mismatch", null);
                                        fileI2 = f.i(au0Var2);
                                    } else {
                                        yzb.F("rn_bundle_unzip_count", kotlin.collections.b.h(new Pair("bundleName", au0Var2.b()), new Pair("bundleVersion", au0Var2.c)));
                                        fileI = f.i(au0Var2);
                                        vm3.k(fileI);
                                        fileI.mkdirs();
                                        long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                                        px8 px8Var4 = Result.Companion;
                                        rv.u0(file2, fileI);
                                        objM806constructorimpl = Result.m806constructorimpl(Unit.a);
                                        jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime4;
                                        obj2 = objM806constructorimpl;
                                        if (Result.m812isFailureimpl(objM806constructorimpl)) {
                                            ConcurrentHashMap concurrentHashMap12 = d.a;
                                            d.b(au0Var2, false, jElapsedRealtime);
                                            vm3.k(fileI);
                                            iz4Var = d.d(au0Var2, "BUNDLE_EXTRACT_FAILED", "unzip failed", Result.m809exceptionOrNullimpl(obj2));
                                            fileI2 = f.i(au0Var2);
                                        } else {
                                            ConcurrentHashMap concurrentHashMap13 = d.a;
                                            d.b(au0Var2, true, jElapsedRealtime);
                                            file = new File(fileI, "index.bundle");
                                            if (file.exists()) {
                                                vm3.k(fileI);
                                                iz4Var = d.d(au0Var2, "BUNDLE_EXTRACT_FAILED", "missing index.bundle", null);
                                                fileI2 = f.i(au0Var2);
                                            } else {
                                                strZ = bh7.z(file);
                                                if (strZ == null) {
                                                    strZ = "";
                                                }
                                                if (!strZ.equalsIgnoreCase(string)) {
                                                    vm3.k(fileI);
                                                    iz4Var = d.d(au0Var2, "BUNDLE_MD5_MISMATCH", "js md5 mismatch", null);
                                                    fileI2 = f.i(au0Var2);
                                                } else if (!zExists) {
                                                    if (f.c(au0Var2, fileI)) {
                                                        iz4Var = d.d(au0Var2, "BUNDLE_EXTRACT_FAILED", "commit failed", null);
                                                        fileI2 = f.i(au0Var2);
                                                    } else {
                                                        zt0 zt0Var5 = new zt0(System.currentTimeMillis(), f.a(au0Var2).length(), au0Var2.b(), au0Var2.c, strZ);
                                                        d.f(au0Var2);
                                                        zy5.a.f("CMSRN-Installer", "install success " + au0Var2);
                                                        iz4Var = new iz4(zt0Var5);
                                                        fileI2 = f.i(au0Var2);
                                                    }
                                                } else if (f.c(au0Var2, fileI)) {
                                                    iz4Var = d.d(au0Var2, "BUNDLE_EXTRACT_FAILED", "commit failed", null);
                                                    fileI2 = f.i(au0Var2);
                                                } else {
                                                    zt0 zt0Var6 = new zt0(System.currentTimeMillis(), f.a(au0Var2).length(), au0Var2.b(), au0Var2.c, strZ);
                                                    d.f(au0Var2);
                                                    zy5.a.f("CMSRN-Installer", "install success " + au0Var2);
                                                    iz4Var = new iz4(zt0Var6);
                                                    fileI2 = f.i(au0Var2);
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    yzb.F("rn_bundle_unzip_count", kotlin.collections.b.h(new Pair("bundleName", au0Var2.b()), new Pair("bundleVersion", au0Var2.c)));
                                    fileI = f.i(au0Var2);
                                    vm3.k(fileI);
                                    fileI.mkdirs();
                                    long jElapsedRealtime5 = SystemClock.elapsedRealtime();
                                    px8 px8Var5 = Result.Companion;
                                    rv.u0(file2, fileI);
                                    objM806constructorimpl = Result.m806constructorimpl(Unit.a);
                                    jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime5;
                                    obj2 = objM806constructorimpl;
                                    if (Result.m812isFailureimpl(objM806constructorimpl)) {
                                        ConcurrentHashMap concurrentHashMap14 = d.a;
                                        d.b(au0Var2, false, jElapsedRealtime);
                                        vm3.k(fileI);
                                        iz4Var = d.d(au0Var2, "BUNDLE_EXTRACT_FAILED", "unzip failed", Result.m809exceptionOrNullimpl(obj2));
                                        fileI2 = f.i(au0Var2);
                                    } else {
                                        ConcurrentHashMap concurrentHashMap15 = d.a;
                                        d.b(au0Var2, true, jElapsedRealtime);
                                        file = new File(fileI, "index.bundle");
                                        if (file.exists()) {
                                            vm3.k(fileI);
                                            iz4Var = d.d(au0Var2, "BUNDLE_EXTRACT_FAILED", "missing index.bundle", null);
                                            fileI2 = f.i(au0Var2);
                                        } else {
                                            strZ = bh7.z(file);
                                            if (strZ == null) {
                                                strZ = "";
                                            }
                                            if (!strZ.equalsIgnoreCase(string)) {
                                                vm3.k(fileI);
                                                iz4Var = d.d(au0Var2, "BUNDLE_MD5_MISMATCH", "js md5 mismatch", null);
                                                fileI2 = f.i(au0Var2);
                                            } else if (!zExists) {
                                                if (f.c(au0Var2, fileI)) {
                                                    iz4Var = d.d(au0Var2, "BUNDLE_EXTRACT_FAILED", "commit failed", null);
                                                    fileI2 = f.i(au0Var2);
                                                } else {
                                                    zt0 zt0Var7 = new zt0(System.currentTimeMillis(), f.a(au0Var2).length(), au0Var2.b(), au0Var2.c, strZ);
                                                    d.f(au0Var2);
                                                    zy5.a.f("CMSRN-Installer", "install success " + au0Var2);
                                                    iz4Var = new iz4(zt0Var7);
                                                    fileI2 = f.i(au0Var2);
                                                }
                                            } else if (f.c(au0Var2, fileI)) {
                                                iz4Var = d.d(au0Var2, "BUNDLE_EXTRACT_FAILED", "commit failed", null);
                                                fileI2 = f.i(au0Var2);
                                            } else {
                                                zt0 zt0Var8 = new zt0(System.currentTimeMillis(), f.a(au0Var2).length(), au0Var2.b(), au0Var2.c, strZ);
                                                d.f(au0Var2);
                                                zy5.a.f("CMSRN-Installer", "install success " + au0Var2);
                                                iz4Var = new iz4(zt0Var8);
                                                fileI2 = f.i(au0Var2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    vm3.k(f.i(au0Var2));
                    ConcurrentHashMap concurrentHashMap16 = d.a;
                    d.a(au0Var2, file2);
                    throw th2;
                }
            } catch (Throwable th3) {
                reentrantLock2.unlock();
                throw th3;
            }
        } else {
            ConcurrentHashMap concurrentHashMap17 = d.a;
            iz4Var = d.d(au0Var2, "BUNDLE_MD5_MISMATCH", "expected js md5 required", null);
            fileI2 = f.i(au0Var2);
        }
        vm3.k(fileI2);
        d.a(au0Var2, file2);
        reentrantLock2.unlock();
        if (!(iz4Var instanceof iz4)) {
            return iz4Var;
        }
        i iVar = i.a;
        zt0 zt0Var9 = ((iz4) iz4Var).a;
        this.L$0 = SpillingKt.nullOutSpilledVariable(ws1Var);
        this.L$1 = SpillingKt.nullOutSpilledVariable(reentrantLock2);
        this.L$2 = iz4Var;
        this.label = 1;
        return iVar.n(zt0Var9, this) == coroutine_suspended ? coroutine_suspended : iz4Var;
    }
}
