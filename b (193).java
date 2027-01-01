package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import com.appsflyer.AppsFlyerProperties;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.r;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import defpackage.e88;
import defpackage.vc7;
import defpackage.ws1;
import defpackage.yg4;
import io.ktor.client.plugins.HttpRetryModifyRequestContext;
import io.ktor.client.request.HttpRequestBuilder;
import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.ChunkedMediaDownloaderImpl", f = "ChunkedMediaDownloader.kt", i = {0, 0, 0, 1, 1, 1}, l = {294, 294}, m = "downloadFullFile", n = {"this", "dstFile", "response", "this", "dstFile", "response"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    public final class a extends ContinuationImpl {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.c e;
        public int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.c cVar, Continuation<? super a> continuation) {
            super(continuation);
            this.e = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.c.c(this.e, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.ChunkedMediaDownloaderImpl$downloadMedia$2", f = "ChunkedMediaDownloader.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {95, 106, 138, 149}, m = "invokeSuspend", n = {"previousEtag", "maxRange", "remainingBytes", "previousBytes", "chunk", "previousEtag", "maxRange", "remainingBytes", "previousBytes", "chunk", "previousEtag", "maxRange", "hasMoreData", "remainingBytes", "previousBytes", "chunk", "previousEtag", "maxRange", "remainingBytes", "previousBytes", "chunk"}, s = {"L$0", "I$0", "I$1", "J$0", "I$2", "L$0", "I$0", "I$1", "J$0", "I$2", "L$0", "I$0", "I$1", "I$2", "J$0", "I$3", "L$0", "I$0", "I$1", "J$0", "I$2"})
    public final class C0335b extends SuspendLambda implements Function2<ws1, Continuation<? super h>, Object> {
        public int a;
        public int b;
        public int c;
        public int d;
        public long e;
        public Object f;
        public int g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.c f1730h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f1731i;
        public final /* synthetic */ File j;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a k;
        public final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0335b(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.c cVar, String str, File file, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a aVar, String str2, Continuation<? super C0335b> continuation) {
            super(2, continuation);
            this.f1730h = cVar;
            this.f1731i = str;
            this.j = file;
            this.k = aVar;
            this.l = str2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super h> continuation) {
            return ((C0335b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0335b(this.f1730h, this.f1731i, this.j, this.k, this.l, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0397 A[Catch: Exception -> 0x0047, TryCatch #1 {Exception -> 0x0047, blocks: (B:9:0x0031, B:57:0x01a4, B:61:0x01c2, B:63:0x01ca, B:65:0x01ce, B:67:0x01d9, B:71:0x0226, B:74:0x0237, B:77:0x0290, B:79:0x02df, B:82:0x02ed, B:88:0x031c, B:92:0x0353, B:96:0x0374, B:98:0x0378, B:100:0x0397, B:103:0x03a3, B:104:0x03ba, B:87:0x0309, B:107:0x03df, B:108:0x03e4, B:109:0x03e5, B:114:0x0442, B:16:0x005f, B:19:0x007c, B:22:0x0095, B:25:0x00a2, B:26:0x00c4, B:28:0x00d5, B:31:0x00df, B:33:0x00e9, B:35:0x00f1, B:41:0x011e, B:43:0x0122, B:45:0x0136, B:46:0x0139, B:49:0x0166, B:51:0x0183, B:53:0x0192, B:39:0x00f9), top: B:122:0x001b, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:101:0x039b  */
        /* JADX WARN: Code duplicated, block: B:103:0x03a3 A[Catch: Exception -> 0x0047, TryCatch #1 {Exception -> 0x0047, blocks: (B:9:0x0031, B:57:0x01a4, B:61:0x01c2, B:63:0x01ca, B:65:0x01ce, B:67:0x01d9, B:71:0x0226, B:74:0x0237, B:77:0x0290, B:79:0x02df, B:82:0x02ed, B:88:0x031c, B:92:0x0353, B:96:0x0374, B:98:0x0378, B:100:0x0397, B:103:0x03a3, B:104:0x03ba, B:87:0x0309, B:107:0x03df, B:108:0x03e4, B:109:0x03e5, B:114:0x0442, B:16:0x005f, B:19:0x007c, B:22:0x0095, B:25:0x00a2, B:26:0x00c4, B:28:0x00d5, B:31:0x00df, B:33:0x00e9, B:35:0x00f1, B:41:0x011e, B:43:0x0122, B:45:0x0136, B:46:0x0139, B:49:0x0166, B:51:0x0183, B:53:0x0192, B:39:0x00f9), top: B:122:0x001b, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:104:0x03ba A[Catch: Exception -> 0x0047, TryCatch #1 {Exception -> 0x0047, blocks: (B:9:0x0031, B:57:0x01a4, B:61:0x01c2, B:63:0x01ca, B:65:0x01ce, B:67:0x01d9, B:71:0x0226, B:74:0x0237, B:77:0x0290, B:79:0x02df, B:82:0x02ed, B:88:0x031c, B:92:0x0353, B:96:0x0374, B:98:0x0378, B:100:0x0397, B:103:0x03a3, B:104:0x03ba, B:87:0x0309, B:107:0x03df, B:108:0x03e4, B:109:0x03e5, B:114:0x0442, B:16:0x005f, B:19:0x007c, B:22:0x0095, B:25:0x00a2, B:26:0x00c4, B:28:0x00d5, B:31:0x00df, B:33:0x00e9, B:35:0x00f1, B:41:0x011e, B:43:0x0122, B:45:0x0136, B:46:0x0139, B:49:0x0166, B:51:0x0183, B:53:0x0192, B:39:0x00f9), top: B:122:0x001b, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:107:0x03df A[Catch: Exception -> 0x0047, TryCatch #1 {Exception -> 0x0047, blocks: (B:9:0x0031, B:57:0x01a4, B:61:0x01c2, B:63:0x01ca, B:65:0x01ce, B:67:0x01d9, B:71:0x0226, B:74:0x0237, B:77:0x0290, B:79:0x02df, B:82:0x02ed, B:88:0x031c, B:92:0x0353, B:96:0x0374, B:98:0x0378, B:100:0x0397, B:103:0x03a3, B:104:0x03ba, B:87:0x0309, B:107:0x03df, B:108:0x03e4, B:109:0x03e5, B:114:0x0442, B:16:0x005f, B:19:0x007c, B:22:0x0095, B:25:0x00a2, B:26:0x00c4, B:28:0x00d5, B:31:0x00df, B:33:0x00e9, B:35:0x00f1, B:41:0x011e, B:43:0x0122, B:45:0x0136, B:46:0x0139, B:49:0x0166, B:51:0x0183, B:53:0x0192, B:39:0x00f9), top: B:122:0x001b, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x01a4 A[Catch: Exception -> 0x0047, TRY_ENTER, TryCatch #1 {Exception -> 0x0047, blocks: (B:9:0x0031, B:57:0x01a4, B:61:0x01c2, B:63:0x01ca, B:65:0x01ce, B:67:0x01d9, B:71:0x0226, B:74:0x0237, B:77:0x0290, B:79:0x02df, B:82:0x02ed, B:88:0x031c, B:92:0x0353, B:96:0x0374, B:98:0x0378, B:100:0x0397, B:103:0x03a3, B:104:0x03ba, B:87:0x0309, B:107:0x03df, B:108:0x03e4, B:109:0x03e5, B:114:0x0442, B:16:0x005f, B:19:0x007c, B:22:0x0095, B:25:0x00a2, B:26:0x00c4, B:28:0x00d5, B:31:0x00df, B:33:0x00e9, B:35:0x00f1, B:41:0x011e, B:43:0x0122, B:45:0x0136, B:46:0x0139, B:49:0x0166, B:51:0x0183, B:53:0x0192, B:39:0x00f9), top: B:122:0x001b, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:59:0x01bd  */
        /* JADX WARN: Code duplicated, block: B:60:0x01bf  */
        /* JADX WARN: Code duplicated, block: B:63:0x01ca A[Catch: Exception -> 0x0047, TryCatch #1 {Exception -> 0x0047, blocks: (B:9:0x0031, B:57:0x01a4, B:61:0x01c2, B:63:0x01ca, B:65:0x01ce, B:67:0x01d9, B:71:0x0226, B:74:0x0237, B:77:0x0290, B:79:0x02df, B:82:0x02ed, B:88:0x031c, B:92:0x0353, B:96:0x0374, B:98:0x0378, B:100:0x0397, B:103:0x03a3, B:104:0x03ba, B:87:0x0309, B:107:0x03df, B:108:0x03e4, B:109:0x03e5, B:114:0x0442, B:16:0x005f, B:19:0x007c, B:22:0x0095, B:25:0x00a2, B:26:0x00c4, B:28:0x00d5, B:31:0x00df, B:33:0x00e9, B:35:0x00f1, B:41:0x011e, B:43:0x0122, B:45:0x0136, B:46:0x0139, B:49:0x0166, B:51:0x0183, B:53:0x0192, B:39:0x00f9), top: B:122:0x001b, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:65:0x01ce A[Catch: Exception -> 0x0047, TryCatch #1 {Exception -> 0x0047, blocks: (B:9:0x0031, B:57:0x01a4, B:61:0x01c2, B:63:0x01ca, B:65:0x01ce, B:67:0x01d9, B:71:0x0226, B:74:0x0237, B:77:0x0290, B:79:0x02df, B:82:0x02ed, B:88:0x031c, B:92:0x0353, B:96:0x0374, B:98:0x0378, B:100:0x0397, B:103:0x03a3, B:104:0x03ba, B:87:0x0309, B:107:0x03df, B:108:0x03e4, B:109:0x03e5, B:114:0x0442, B:16:0x005f, B:19:0x007c, B:22:0x0095, B:25:0x00a2, B:26:0x00c4, B:28:0x00d5, B:31:0x00df, B:33:0x00e9, B:35:0x00f1, B:41:0x011e, B:43:0x0122, B:45:0x0136, B:46:0x0139, B:49:0x0166, B:51:0x0183, B:53:0x0192, B:39:0x00f9), top: B:122:0x001b, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:67:0x01d9 A[Catch: Exception -> 0x0047, TryCatch #1 {Exception -> 0x0047, blocks: (B:9:0x0031, B:57:0x01a4, B:61:0x01c2, B:63:0x01ca, B:65:0x01ce, B:67:0x01d9, B:71:0x0226, B:74:0x0237, B:77:0x0290, B:79:0x02df, B:82:0x02ed, B:88:0x031c, B:92:0x0353, B:96:0x0374, B:98:0x0378, B:100:0x0397, B:103:0x03a3, B:104:0x03ba, B:87:0x0309, B:107:0x03df, B:108:0x03e4, B:109:0x03e5, B:114:0x0442, B:16:0x005f, B:19:0x007c, B:22:0x0095, B:25:0x00a2, B:26:0x00c4, B:28:0x00d5, B:31:0x00df, B:33:0x00e9, B:35:0x00f1, B:41:0x011e, B:43:0x0122, B:45:0x0136, B:46:0x0139, B:49:0x0166, B:51:0x0183, B:53:0x0192, B:39:0x00f9), top: B:122:0x001b, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:69:0x0222  */
        /* JADX WARN: Code duplicated, block: B:70:0x0224  */
        /* JADX WARN: Code duplicated, block: B:73:0x0236 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:74:0x0237 A[Catch: Exception -> 0x0047, TRY_LEAVE, TryCatch #1 {Exception -> 0x0047, blocks: (B:9:0x0031, B:57:0x01a4, B:61:0x01c2, B:63:0x01ca, B:65:0x01ce, B:67:0x01d9, B:71:0x0226, B:74:0x0237, B:77:0x0290, B:79:0x02df, B:82:0x02ed, B:88:0x031c, B:92:0x0353, B:96:0x0374, B:98:0x0378, B:100:0x0397, B:103:0x03a3, B:104:0x03ba, B:87:0x0309, B:107:0x03df, B:108:0x03e4, B:109:0x03e5, B:114:0x0442, B:16:0x005f, B:19:0x007c, B:22:0x0095, B:25:0x00a2, B:26:0x00c4, B:28:0x00d5, B:31:0x00df, B:33:0x00e9, B:35:0x00f1, B:41:0x011e, B:43:0x0122, B:45:0x0136, B:46:0x0139, B:49:0x0166, B:51:0x0183, B:53:0x0192, B:39:0x00f9), top: B:122:0x001b, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:77:0x0290 A[Catch: Exception -> 0x0047, TRY_ENTER, TryCatch #1 {Exception -> 0x0047, blocks: (B:9:0x0031, B:57:0x01a4, B:61:0x01c2, B:63:0x01ca, B:65:0x01ce, B:67:0x01d9, B:71:0x0226, B:74:0x0237, B:77:0x0290, B:79:0x02df, B:82:0x02ed, B:88:0x031c, B:92:0x0353, B:96:0x0374, B:98:0x0378, B:100:0x0397, B:103:0x03a3, B:104:0x03ba, B:87:0x0309, B:107:0x03df, B:108:0x03e4, B:109:0x03e5, B:114:0x0442, B:16:0x005f, B:19:0x007c, B:22:0x0095, B:25:0x00a2, B:26:0x00c4, B:28:0x00d5, B:31:0x00df, B:33:0x00e9, B:35:0x00f1, B:41:0x011e, B:43:0x0122, B:45:0x0136, B:46:0x0139, B:49:0x0166, B:51:0x0183, B:53:0x0192, B:39:0x00f9), top: B:122:0x001b, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:79:0x02df A[Catch: Exception -> 0x0047, TryCatch #1 {Exception -> 0x0047, blocks: (B:9:0x0031, B:57:0x01a4, B:61:0x01c2, B:63:0x01ca, B:65:0x01ce, B:67:0x01d9, B:71:0x0226, B:74:0x0237, B:77:0x0290, B:79:0x02df, B:82:0x02ed, B:88:0x031c, B:92:0x0353, B:96:0x0374, B:98:0x0378, B:100:0x0397, B:103:0x03a3, B:104:0x03ba, B:87:0x0309, B:107:0x03df, B:108:0x03e4, B:109:0x03e5, B:114:0x0442, B:16:0x005f, B:19:0x007c, B:22:0x0095, B:25:0x00a2, B:26:0x00c4, B:28:0x00d5, B:31:0x00df, B:33:0x00e9, B:35:0x00f1, B:41:0x011e, B:43:0x0122, B:45:0x0136, B:46:0x0139, B:49:0x0166, B:51:0x0183, B:53:0x0192, B:39:0x00f9), top: B:122:0x001b, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:81:0x02ea  */
        /* JADX WARN: Code duplicated, block: B:84:0x0303  */
        /* JADX WARN: Code duplicated, block: B:85:0x0306  */
        /* JADX WARN: Code duplicated, block: B:87:0x0309 A[Catch: Exception -> 0x0047, TryCatch #1 {Exception -> 0x0047, blocks: (B:9:0x0031, B:57:0x01a4, B:61:0x01c2, B:63:0x01ca, B:65:0x01ce, B:67:0x01d9, B:71:0x0226, B:74:0x0237, B:77:0x0290, B:79:0x02df, B:82:0x02ed, B:88:0x031c, B:92:0x0353, B:96:0x0374, B:98:0x0378, B:100:0x0397, B:103:0x03a3, B:104:0x03ba, B:87:0x0309, B:107:0x03df, B:108:0x03e4, B:109:0x03e5, B:114:0x0442, B:16:0x005f, B:19:0x007c, B:22:0x0095, B:25:0x00a2, B:26:0x00c4, B:28:0x00d5, B:31:0x00df, B:33:0x00e9, B:35:0x00f1, B:41:0x011e, B:43:0x0122, B:45:0x0136, B:46:0x0139, B:49:0x0166, B:51:0x0183, B:53:0x0192, B:39:0x00f9), top: B:122:0x001b, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:90:0x034f  */
        /* JADX WARN: Code duplicated, block: B:91:0x0352  */
        /* JADX WARN: Code duplicated, block: B:94:0x036d  */
        /* JADX WARN: Code duplicated, block: B:95:0x036f  */
        /* JADX WARN: Code duplicated, block: B:98:0x0378 A[Catch: Exception -> 0x0047, TryCatch #1 {Exception -> 0x0047, blocks: (B:9:0x0031, B:57:0x01a4, B:61:0x01c2, B:63:0x01ca, B:65:0x01ce, B:67:0x01d9, B:71:0x0226, B:74:0x0237, B:77:0x0290, B:79:0x02df, B:82:0x02ed, B:88:0x031c, B:92:0x0353, B:96:0x0374, B:98:0x0378, B:100:0x0397, B:103:0x03a3, B:104:0x03ba, B:87:0x0309, B:107:0x03df, B:108:0x03e4, B:109:0x03e5, B:114:0x0442, B:16:0x005f, B:19:0x007c, B:22:0x0095, B:25:0x00a2, B:26:0x00c4, B:28:0x00d5, B:31:0x00df, B:33:0x00e9, B:35:0x00f1, B:41:0x011e, B:43:0x0122, B:45:0x0136, B:46:0x0139, B:49:0x0166, B:51:0x0183, B:53:0x0192, B:39:0x00f9), top: B:122:0x001b, inners: #0 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x043a -> B:113:0x043c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r38) {
            /*
                Method dump skipped, instruction units count: 1158
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b.C0335b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.ChunkedMediaDownloaderImpl", f = "ChunkedMediaDownloader.kt", i = {0, 0, 1, 1, 1}, l = {276, 278}, m = "writeChunkToFile", n = {"this", "dstFile", "this", "dstFile", AppsFlyerProperties.CHANNEL}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    public final class c extends ContinuationImpl {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.c e;
        public int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.c cVar, Continuation<? super c> continuation) {
            super(continuation);
            this.e = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.c.f(this.e, null, null, this);
        }
    }

    public /* synthetic */ b(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.a;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                HttpRetryModifyRequestContext httpRetryModifyRequestContext = (HttpRetryModifyRequestContext) obj;
                httpRetryModifyRequestContext.getClass();
                ((HttpRequestBuilder) obj2).getClass();
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.c) obj3).getClass();
                MolocoLogger.info$default(molocoLogger, "ChunkedMediaDownloader", "Retry attempt #" + httpRetryModifyRequestContext.b + " for " + httpRetryModifyRequestContext.a.a, null, false, 12, null);
                return Unit.a;
            case 1:
                HttpRetryModifyRequestContext httpRetryModifyRequestContext2 = (HttpRetryModifyRequestContext) obj;
                httpRetryModifyRequestContext2.getClass();
                ((HttpRequestBuilder) obj2).getClass();
                MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
                ((d) obj3).getClass();
                MolocoLogger.info$default(molocoLogger2, "LegacyMediaDownloader", "Retry attempt #" + httpRetryModifyRequestContext2.b + " for " + httpRetryModifyRequestContext2.a.a, null, false, 12, null);
                return Unit.a;
            case 2:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b.a.a((e88) obj3, (File) obj, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.g) obj2);
            case 3:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.a.b.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j) obj3, (vc7) obj, (vc7) obj2);
            case 4:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.b bVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.b) obj3;
                com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f fVar = (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f) obj;
                yg4 yg4Var = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.b.f;
                fVar.getClass();
                ((com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f) obj2).getClass();
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.g gVar = bVar.a;
                gVar.getClass();
                gVar.f1829i = fVar;
                if (bVar.d instanceof r) {
                    Function0 function0 = bVar.b;
                    if (function0 != null) {
                        function0.invoke();
                    } else {
                        gVar.d(fVar);
                    }
                }
                return Unit.a;
            default:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f fVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f) obj3;
                com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c cVar = (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c) obj;
                a$a$c$a a_a_c_a = (a$a$c$a) obj2;
                cVar.getClass();
                a_a_c_a.getClass();
                fVar2.h(cVar);
                fVar2.g(a_a_c_a);
                return Unit.a;
        }
    }
}
