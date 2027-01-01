package com.crazymaple.eventtracking.internal;

import android.util.Base64;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.dg9;
import defpackage.dv9;
import defpackage.hs;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.js1;
import defpackage.kd4;
import defpackage.oz;
import defpackage.ti1;
import defpackage.vm4;
import defpackage.yz0;
import defpackage.zg0;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0013B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/crazymaple/eventtracking/internal/ApmRequestSigner;", "", "", "keyId", "secretBase64Url", "Lkotlin/Function0;", "", "currentTimeSeconds", "nonceGenerator", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", TJAdUnitConstants.String.METHOD, "Lvm4;", "url", "", "headers", "Lcom/crazymaple/eventtracking/internal/ApmAuthorization;", "sign", "(Ljava/lang/String;Lvm4;Ljava/util/Map;)Lcom/crazymaple/eventtracking/internal/ApmAuthorization;", "hs", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ApmRequestSigner {

    @Deprecated
    @NotNull
    public static final String HEADER_NONCE = "X-APM-Nonce";

    @Deprecated
    @NotNull
    public static final String HEADER_TIMESTAMP = "X-APM-Timestamp";
    public static final hs e = new hs();
    public static final Regex f = new Regex("[\\t ]+");
    public static final Set g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final LinkedHashSet f760h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final SecureRandom f761i;
    public final String a;
    public final String b;
    public final Function0 c;
    public final Function0 d;

    static {
        Set setQ = oz.Q(new String[]{"content-type", "x-apm-app-id", "x-apm-nonce", "x-apm-timestamp"});
        g = setQ;
        f760h = dg9.e(setQ, oz.Q(new String[]{"channelid", "clientver", "sdkversion", "ostype", "deviceversion", "devid", Keys.WebAuth.QUERY_LANGUAGE, "clienttraceid", "x-apm-event-id", "x-apm-file-type"}));
        f761i = new SecureRandom();
    }

    public ApmRequestSigner(@NotNull String str, @NotNull String str2, @NotNull Function0<Long> function0, @NotNull Function0<String> function1) {
        str.getClass();
        str2.getClass();
        function0.getClass();
        function1.getClass();
        this.a = str;
        this.b = str2;
        this.c = function0;
        this.d = function1;
    }

    @NotNull
    public final ApmAuthorization sign(@NotNull String method, @NotNull vm4 url, @NotNull Map<String, String> headers) {
        ApmAuthorization apmAuthorization;
        String strU;
        String str;
        String str2;
        CharSequence charSequence;
        method.getClass();
        url.getClass();
        List list = url.g;
        headers.getClass();
        String strValueOf = String.valueOf(((Number) this.c.invoke()).longValue());
        String str3 = (String) this.d.invoke();
        LinkedHashMap linkedHashMap = new LinkedHashMap(headers);
        linkedHashMap.put("X-APM-Timestamp", strValueOf);
        linkedHashMap.put("X-APM-Nonce", str3);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str4 = (String) entry.getKey();
            String str5 = (String) entry.getValue();
            String lowerCase = StringsKt.x0(str4).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (f760h.contains(lowerCase) && !StringsKt.V(str5)) {
                linkedHashMap2.put(lowerCase, f.replace(StringsKt.y0(str5, ' ', '\t'), " "));
            }
        }
        Iterator it = g.iterator();
        do {
            ApmAuthorization apmAuthorization2 = null;
            if (!it.hasNext()) {
                Set setEntrySet = linkedHashMap2.entrySet();
                setEntrySet.getClass();
                List<Map.Entry> listI0 = CollectionsKt.i0(setEntrySet, new Comparator() { // from class: com.crazymaple.eventtracking.internal.ApmRequestSigner$buildCanonicalHeaders$$inlined$sortedBy$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ti1.b((String) ((Map.Entry) t).getKey(), (String) ((Map.Entry) t2).getKey());
                    }
                });
                ArrayList arrayList = new ArrayList(dd1.o(listI0, 10));
                for (Map.Entry entry2 : listI0) {
                    entry2.getClass();
                    arrayList.add(new Pair(entry2.getKey(), entry2.getValue()));
                }
                String strU2 = CollectionsKt.U(arrayList, ";", null, null, new Function1<Pair<? extends String, ? extends String>, CharSequence>() { // from class: com.crazymaple.eventtracking.internal.ApmRequestSigner$sign$signedHeaders$1
                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final CharSequence invoke(@NotNull Pair<String, String> pair) {
                        pair.getClass();
                        return pair.getFirst();
                    }
                }, 30);
                String upperCase = method.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                String strB = url.b();
                int i2 = 0;
                if ((list != null ? list.size() / 2 : 0) == 0) {
                    apmAuthorization = null;
                    strU = "";
                    str = strU;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    int size = list != null ? list.size() / 2 : 0;
                    while (i2 < size) {
                        if (list == null) {
                            ApmAuthorization apmAuthorization3 = apmAuthorization2;
                            kd4.l();
                            return apmAuthorization3;
                        }
                        Object obj = list.get(i2 * 2);
                        obj.getClass();
                        String str6 = (String) obj;
                        String strI = url.i(i2);
                        ApmAuthorization apmAuthorization4 = apmAuthorization2;
                        arrayList2.add(new Pair(str6, strI == null ? "" : strI));
                        i2++;
                        apmAuthorization2 = apmAuthorization4;
                    }
                    apmAuthorization = apmAuthorization2;
                    final Comparator comparator = new Comparator() { // from class: com.crazymaple.eventtracking.internal.ApmRequestSigner$canonicalQueryString$$inlined$compareBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ti1.b((Comparable) ((Pair) t).getFirst(), (Comparable) ((Pair) t2).getFirst());
                        }
                    };
                    strU = CollectionsKt.U(CollectionsKt.i0(arrayList2, new Comparator() { // from class: com.crazymaple.eventtracking.internal.ApmRequestSigner$canonicalQueryString$$inlined$thenBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            int iCompare = comparator.compare(t, t2);
                            return iCompare != 0 ? iCompare : ti1.b((Comparable) ((Pair) t).getSecond(), (Comparable) ((Pair) t2).getSecond());
                        }
                    }), "&", null, null, new Function1<Pair<? extends String, ? extends String>, CharSequence>() { // from class: com.crazymaple.eventtracking.internal.ApmRequestSigner$canonicalQueryString$3
                        @Override // kotlin.jvm.functions.Function1
                        @NotNull
                        public final CharSequence invoke(@NotNull Pair<String, String> pair) {
                            pair.getClass();
                            return yz0.f('=', pair.component1(), pair.component2());
                        }
                    }, 30);
                    str = "";
                }
                String strU3 = CollectionsKt.U(cd1.i(upperCase, strB, strU, CollectionsKt.U(arrayList, "\n", null, null, new Function1<Pair<? extends String, ? extends String>, CharSequence>() { // from class: com.crazymaple.eventtracking.internal.ApmRequestSigner$sign$canonicalRequest$1
                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final CharSequence invoke(@NotNull Pair<String, String> pair) {
                        pair.getClass();
                        return yz0.f(':', pair.component1(), pair.component2());
                    }
                }, 30), strU2), "\n", null, null, null, 62);
                Charset charset = Charsets.UTF_8;
                byte[] bytes = strU3.getBytes(charset);
                bytes.getClass();
                byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bytes);
                bArrDigest.getClass();
                ApmRequestSigner$toHexString$1 apmRequestSigner$toHexString$1 = new Function1<Byte, CharSequence>() { // from class: com.crazymaple.eventtracking.internal.ApmRequestSigner$toHexString$1
                    @NotNull
                    public final CharSequence invoke(byte b) {
                        return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        return invoke(((Number) obj2).byteValue());
                    }
                };
                String str7 = "APM-HMAC-SHA256\n" + strValueOf + '\n' + oz.E(bArrDigest, str, apmRequestSigner$toHexString$1, 30);
                String string = StringsKt.x0(this.b).toString();
                if (string.length() <= 0) {
                    j2b.h("APM secret must not be blank");
                    return apmAuthorization;
                }
                int length = (4 - (string.length() % 4)) % 4;
                StringBuilder sbN = js1.n(string);
                sbN.append(d.t(length, "="));
                byte[] bArrDecode = Base64.decode(sbN.toString(), 10);
                bArrDecode.getClass();
                Mac mac = Mac.getInstance("HmacSHA256");
                mac.init(new SecretKeySpec(bArrDecode, "HmacSHA256"));
                byte[] bytes2 = str7.getBytes(charset);
                bytes2.getClass();
                byte[] bArrDoFinal = mac.doFinal(bytes2);
                bArrDoFinal.getClass();
                String strE = oz.E(bArrDoFinal, str, apmRequestSigner$toHexString$1, 30);
                StringBuilder sb = new StringBuilder("APM-HMAC-SHA256 Credential=");
                dv9.x(sb, this.a, ",SignedHeaders=", strU2, ",Signature=");
                sb.append(strE);
                return new ApmAuthorization(strValueOf, str3, sb.toString());
            }
            str2 = (String) it.next();
            charSequence = (CharSequence) linkedHashMap2.get(str2);
            if (charSequence == null) {
                break;
            }
        } while (!StringsKt.V(charSequence));
        zg0.u(jl5.h("Missing required signed header: ", str2));
        return null;
    }

    public /* synthetic */ ApmRequestSigner(String str, String str2, Function0 function0, Function0 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? new Function0<Long>() { // from class: com.crazymaple.eventtracking.internal.ApmRequestSigner.1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Long invoke() {
                return Long.valueOf(System.currentTimeMillis() / 1000);
            }
        } : function0, (i2 & 8) != 0 ? new Function0<String>() { // from class: com.crazymaple.eventtracking.internal.ApmRequestSigner.2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                ApmRequestSigner.e.getClass();
                byte[] bArr = new byte[16];
                ApmRequestSigner.f761i.nextBytes(bArr);
                return oz.E(bArr, "", new Function1<Byte, CharSequence>() { // from class: com.crazymaple.eventtracking.internal.ApmRequestSigner$Companion$generateNonce$1
                    @NotNull
                    public final CharSequence invoke(byte b) {
                        return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Number) obj).byteValue());
                    }
                }, 30);
            }
        } : function1);
    }
}
