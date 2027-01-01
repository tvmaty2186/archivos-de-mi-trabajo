package com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport;

import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import com.facebook.appevents.m;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.moloco.sdk.internal.MolocoLogger;
import defpackage.evb;
import defpackage.hf7;
import defpackage.if7;
import defpackage.k07;
import defpackage.l02;
import defpackage.oo1;
import io.ktor.http.ContentType;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements c {
    public final g a;

    public f(g gVar) {
        this.a = gVar;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.c
    public final void a(String str, byte[] bArr, ContentType contentType, String str2) {
        str.getClass();
        bArr.getClass();
        contentType.getClass();
        if (m.m(str)) {
            try {
                Pair[] pairArr = {new Pair("url", str), new Pair(TtmlNode.TAG_BODY, bArr), new Pair("contentType", contentType.toString()), new Pair("contentEncoding", str2)};
                l02 l02Var = new l02(0);
                for (int i2 = 0; i2 < 4; i2++) {
                    Pair pair = pairArr[i2];
                    l02Var.b((String) pair.getFirst(), pair.getSecond());
                }
                androidx.work.a aVarA = l02Var.a();
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "PersistentHttpRequest", "Enqueuing request to ".concat(str), null, false, 12, null);
                hf7 hf7Var = new hf7(UrlPostRequestWorker.class);
                NetworkType networkType = NetworkType.NOT_REQUIRED;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                NetworkType networkType2 = NetworkType.CONNECTED;
                networkType2.getClass();
                ((evb) hf7Var.c).j = new oo1(new k07(null), networkType2, false, false, false, false, -1L, -1L, CollectionsKt.t0(linkedHashSet));
                this.a.a.a((if7) ((hf7) ((hf7) hf7Var.i(BackoffPolicy.LINEAR, 10000L, TimeUnit.MILLISECONDS)).k(aVarA)).c()).getClass();
            } catch (Exception e) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "PersistentHttpRequest", "Failed to enqueue persistent request for url: ".concat(str), e, false, 8, null);
            }
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.c
    public final void a(String str) {
        androidx.work.a aVarA;
        str.getClass();
        if (m.m(str)) {
            try {
                Pair[] pairArr = {new Pair("url", str)};
                l02 l02Var = new l02(0);
                Pair pair = pairArr[0];
                l02Var.b((String) pair.getFirst(), pair.getSecond());
                aVarA = l02Var.a();
            } catch (Exception e) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "PersistentHttpRequest", e.getMessage() + ". Url: " + str, null, false, 12, null);
                aVarA = null;
            }
            if (aVarA == null) {
                return;
            }
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "PersistentHttpRequest", "Enqueuing request to ".concat(str), null, false, 12, null);
            hf7 hf7Var = new hf7(UrlGetRequestWorker.class);
            NetworkType networkType = NetworkType.NOT_REQUIRED;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            NetworkType networkType2 = NetworkType.CONNECTED;
            networkType2.getClass();
            ((evb) hf7Var.c).j = new oo1(new k07(null), networkType2, false, false, false, false, -1L, -1L, CollectionsKt.t0(linkedHashSet));
            this.a.a.a((if7) ((hf7) ((hf7) hf7Var.i(BackoffPolicy.LINEAR, 10000L, TimeUnit.MILLISECONDS)).k(aVarA)).c()).getClass();
        }
    }
}
