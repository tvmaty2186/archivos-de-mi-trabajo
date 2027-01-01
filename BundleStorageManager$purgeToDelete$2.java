package com.newleaf.app.android.victor.cmsrn.bundle;

import com.tapjoy.TJKeyValueStorageKt;
import defpackage.ws1;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.bundle.BundleStorageManager$purgeToDelete$2", f = "BundleStorageManager.kt", i = {1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {266, 686, 704}, m = "invokeSuspend", n = {TJKeyValueStorageKt.KEY, "anyDeleted", "version", "$this$withLock_u24default$iv", "$i$f$withLock", TJKeyValueStorageKt.KEY, "anyDeleted", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {267, 687, 705}, s = {"L$0", "L$1", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "I$0"}, v = 2)
final class BundleStorageManager$purgeToDelete$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $biz;
    final /* synthetic */ String $entry;
    final /* synthetic */ Set<String> $versions;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BundleStorageManager$purgeToDelete$2(Set<String> set, String str, String str2, Continuation<? super BundleStorageManager$purgeToDelete$2> continuation) {
        super(2, continuation);
        this.$versions = set;
        this.$biz = str;
        this.$entry = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BundleStorageManager$purgeToDelete$2(this.$versions, this.$biz, this.$entry, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BundleStorageManager$purgeToDelete$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0081  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c3 A[Catch: all -> 0x00b2, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00b2, blocks: (B:28:0x00af, B:35:0x00c3), top: B:85:0x00af }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00da  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dc A[Catch: all -> 0x0113, TRY_LEAVE, TryCatch #1 {all -> 0x0113, blocks: (B:26:0x00a5, B:32:0x00b6, B:33:0x00bd, B:39:0x00d6, B:68:0x01f8, B:42:0x00dc, B:45:0x00e6, B:46:0x00f5, B:48:0x00fb, B:50:0x010d, B:54:0x0117, B:55:0x014a, B:57:0x015a, B:58:0x017c, B:60:0x0182, B:61:0x018f, B:63:0x0195, B:65:0x01a6, B:66:0x01aa, B:67:0x01d8), top: B:87:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e6 A[Catch: all -> 0x0113, TRY_ENTER, TryCatch #1 {all -> 0x0113, blocks: (B:26:0x00a5, B:32:0x00b6, B:33:0x00bd, B:39:0x00d6, B:68:0x01f8, B:42:0x00dc, B:45:0x00e6, B:46:0x00f5, B:48:0x00fb, B:50:0x010d, B:54:0x0117, B:55:0x014a, B:57:0x015a, B:58:0x017c, B:60:0x0182, B:61:0x018f, B:63:0x0195, B:65:0x01a6, B:66:0x01aa, B:67:0x01d8), top: B:87:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00fb A[Catch: all -> 0x0113, TryCatch #1 {all -> 0x0113, blocks: (B:26:0x00a5, B:32:0x00b6, B:33:0x00bd, B:39:0x00d6, B:68:0x01f8, B:42:0x00dc, B:45:0x00e6, B:46:0x00f5, B:48:0x00fb, B:50:0x010d, B:54:0x0117, B:55:0x014a, B:57:0x015a, B:58:0x017c, B:60:0x0182, B:61:0x018f, B:63:0x0195, B:65:0x01a6, B:66:0x01aa, B:67:0x01d8), top: B:87:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x010d A[Catch: all -> 0x0113, TryCatch #1 {all -> 0x0113, blocks: (B:26:0x00a5, B:32:0x00b6, B:33:0x00bd, B:39:0x00d6, B:68:0x01f8, B:42:0x00dc, B:45:0x00e6, B:46:0x00f5, B:48:0x00fb, B:50:0x010d, B:54:0x0117, B:55:0x014a, B:57:0x015a, B:58:0x017c, B:60:0x0182, B:61:0x018f, B:63:0x0195, B:65:0x01a6, B:66:0x01aa, B:67:0x01d8), top: B:87:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x014a A[Catch: all -> 0x0113, TryCatch #1 {all -> 0x0113, blocks: (B:26:0x00a5, B:32:0x00b6, B:33:0x00bd, B:39:0x00d6, B:68:0x01f8, B:42:0x00dc, B:45:0x00e6, B:46:0x00f5, B:48:0x00fb, B:50:0x010d, B:54:0x0117, B:55:0x014a, B:57:0x015a, B:58:0x017c, B:60:0x0182, B:61:0x018f, B:63:0x0195, B:65:0x01a6, B:66:0x01aa, B:67:0x01d8), top: B:87:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x015a A[Catch: all -> 0x0113, TryCatch #1 {all -> 0x0113, blocks: (B:26:0x00a5, B:32:0x00b6, B:33:0x00bd, B:39:0x00d6, B:68:0x01f8, B:42:0x00dc, B:45:0x00e6, B:46:0x00f5, B:48:0x00fb, B:50:0x010d, B:54:0x0117, B:55:0x014a, B:57:0x015a, B:58:0x017c, B:60:0x0182, B:61:0x018f, B:63:0x0195, B:65:0x01a6, B:66:0x01aa, B:67:0x01d8), top: B:87:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x017c A[Catch: all -> 0x0113, TryCatch #1 {all -> 0x0113, blocks: (B:26:0x00a5, B:32:0x00b6, B:33:0x00bd, B:39:0x00d6, B:68:0x01f8, B:42:0x00dc, B:45:0x00e6, B:46:0x00f5, B:48:0x00fb, B:50:0x010d, B:54:0x0117, B:55:0x014a, B:57:0x015a, B:58:0x017c, B:60:0x0182, B:61:0x018f, B:63:0x0195, B:65:0x01a6, B:66:0x01aa, B:67:0x01d8), top: B:87:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0182 A[Catch: all -> 0x0113, TryCatch #1 {all -> 0x0113, blocks: (B:26:0x00a5, B:32:0x00b6, B:33:0x00bd, B:39:0x00d6, B:68:0x01f8, B:42:0x00dc, B:45:0x00e6, B:46:0x00f5, B:48:0x00fb, B:50:0x010d, B:54:0x0117, B:55:0x014a, B:57:0x015a, B:58:0x017c, B:60:0x0182, B:61:0x018f, B:63:0x0195, B:65:0x01a6, B:66:0x01aa, B:67:0x01d8), top: B:87:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0195 A[Catch: all -> 0x0113, TryCatch #1 {all -> 0x0113, blocks: (B:26:0x00a5, B:32:0x00b6, B:33:0x00bd, B:39:0x00d6, B:68:0x01f8, B:42:0x00dc, B:45:0x00e6, B:46:0x00f5, B:48:0x00fb, B:50:0x010d, B:54:0x0117, B:55:0x014a, B:57:0x015a, B:58:0x017c, B:60:0x0182, B:61:0x018f, B:63:0x0195, B:65:0x01a6, B:66:0x01aa, B:67:0x01d8), top: B:87:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01d8 A[Catch: all -> 0x0113, TryCatch #1 {all -> 0x0113, blocks: (B:26:0x00a5, B:32:0x00b6, B:33:0x00bd, B:39:0x00d6, B:68:0x01f8, B:42:0x00dc, B:45:0x00e6, B:46:0x00f5, B:48:0x00fb, B:50:0x010d, B:54:0x0117, B:55:0x014a, B:57:0x015a, B:58:0x017c, B:60:0x0182, B:61:0x018f, B:63:0x0195, B:65:0x01a6, B:66:0x01aa, B:67:0x01d8), top: B:87:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x01a6 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00a3 -> B:87:0x00a5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 582
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.cmsrn.bundle.BundleStorageManager$purgeToDelete$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
