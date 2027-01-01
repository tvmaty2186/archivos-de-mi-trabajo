package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import android.util.Xml;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.e0;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import java.io.Closeable;
import java.io.StringReader;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class q {
    /* JADX WARN: Code duplicated, block: B:26:0x0066 A[Catch: all -> 0x002e, TryCatch #2 {all -> 0x002e, blocks: (B:12:0x002a, B:24:0x0062, B:26:0x0066, B:27:0x006c), top: B:42:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006c A[Catch: all -> 0x002e, TRY_LEAVE, TryCatch #2 {all -> 0x002e, blocks: (B:12:0x002a, B:24:0x0062, B:26:0x0066, B:27:0x006c), top: B:42:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, ContinuationImpl continuationImpl) {
        j.a aVar;
        Closeable closeable;
        Throwable th;
        e0 e0Var;
        Object l0Var;
        if (continuationImpl instanceof j.a) {
            aVar = (j.a) continuationImpl;
            int i2 = aVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.d = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new j.a(this, continuationImpl);
            }
        } else {
            aVar = new j.a(this, continuationImpl);
        }
        Object obj = aVar.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = aVar.d;
        if (i3 != 0) {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            closeable = (Closeable) aVar.a;
            try {
                kotlin.b.b(obj);
                e0Var = (e0) obj;
                if (e0Var != null) {
                    l0Var = new m0(e0Var);
                } else {
                    l0Var = new l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_NO_XML_TAG_ERROR);
                }
                l8c.b(closeable, null);
                return l0Var;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    l8c.b(closeable, th);
                    throw th3;
                }
            }
        }
        kotlin.b.b(obj);
        try {
            StringReader stringReader = new StringReader(str);
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
                xmlPullParserNewPullParser.setInput(stringReader);
                aVar.a = stringReader;
                aVar.d = 1;
                pa2 pa2Var = ow2.a;
                Object objS = ki1.S(u82.b, new k.R(xmlPullParserNewPullParser, null), aVar);
                if (objS == coroutine_suspended) {
                    return coroutine_suspended;
                }
                closeable = stringReader;
                obj = objS;
                e0Var = (e0) obj;
                if (e0Var != null) {
                    l0Var = new m0(e0Var);
                } else {
                    l0Var = new l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_NO_XML_TAG_ERROR);
                }
                l8c.b(closeable, null);
                return l0Var;
            } catch (Throwable th4) {
                closeable = stringReader;
                th = th4;
                throw th;
            }
        } catch (Exception unused) {
            return new l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_XML_PARSE_ERROR);
        }
    }
}
