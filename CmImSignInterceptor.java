package com.crazymaple.im.client;

import com.crazymaple.im.config.CmImConfig;
import com.crazymaple.im.config.CmImRequestSigner;
import com.newleaf.app.android.victor.util.SBUtil;
import com.tapjoy.TJAdUnitConstants;
import defpackage.do3;
import defpackage.dv9;
import defpackage.fx8;
import defpackage.lx3;
import defpackage.mu8;
import defpackage.n35;
import defpackage.ou8;
import defpackage.r35;
import defpackage.tu8;
import defpackage.vm4;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \r2\u00020\u0001:\u0001\rB+\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/crazymaple/im/client/CmImSignInterceptor;", "Lr35;", "", "normalSignKey", "", "commonParams", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "Ln35;", "chain", "Lfx8;", "intercept", "(Ln35;)Lfx8;", "Companion", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CmImSignInterceptor implements r35 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public final Map a;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001J#\u0010\u0005\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u0007\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00038\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00038\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/crazymaple/im/client/CmImSignInterceptor$Companion;", "", "", "", TJAdUnitConstants.String.BEACON_PARAMS, "composeSign", "(Ljava/util/Map;)Ljava/lang/String;", "composeSigningText", "SIGN_PARAM", "Ljava/lang/String;", "TAG", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static final String access$formatParams(Companion companion, final Map map) {
            companion.getClass();
            return CollectionsKt.U(CollectionsKt.h0(map.keySet()), null, "{", "}", new Function1<String, CharSequence>() { // from class: com.crazymaple.im.client.CmImSignInterceptor$Companion$formatParams$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final CharSequence invoke(@NotNull String str) {
                    str.getClass();
                    String str2 = map.get(str);
                    StringBuilder sbM = do3.m(str, '=');
                    if (str2 == null || str2.length() == 0) {
                        str2 = "<empty>";
                    }
                    sbM.append(str2);
                    return sbM.toString();
                }
            }, 25);
        }

        @NotNull
        public final String composeSign(@NotNull Map<String, String> params) {
            String strSign;
            params.getClass();
            String strComposeSigningText = composeSigningText(params);
            CmImRequestSigner cmImRequestSigner = CmImConfig.requestSigner;
            if (cmImRequestSigner != null && (strSign = cmImRequestSigner.sign(strComposeSigningText)) != null) {
                return strSign;
            }
            String strSha256Encrypt = SBUtil.sha256Encrypt(strComposeSigningText, SBUtil.normalSignKey);
            strSha256Encrypt.getClass();
            return strSha256Encrypt;
        }

        @NotNull
        public final String composeSigningText(@NotNull Map<String, String> params) {
            params.getClass();
            StringBuilder sb = new StringBuilder();
            Set<String> setKeySet = params.keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setKeySet) {
                if (!Intrinsics.b((String) obj, "sign")) {
                    arrayList.add(obj);
                }
            }
            for (String str : CollectionsKt.h0(arrayList)) {
                String str2 = params.get(str);
                if (str2 != null && str2.length() != 0) {
                    dv9.x(sb, str, "=", str2, "&");
                }
            }
            if (sb.length() > 0 && sb.charAt(sb.length() - 1) == '&') {
                sb.deleteCharAt(sb.length() - 1);
            }
            return sb.toString();
        }
    }

    public /* synthetic */ CmImSignInterceptor(String str, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? kotlin.collections.b.d() : map);
    }

    @NotNull
    public static final String composeSign(@NotNull Map<String, String> map) {
        return INSTANCE.composeSign(map);
    }

    @NotNull
    public static final String composeSigningText(@NotNull Map<String, String> map) {
        return INSTANCE.composeSigningText(map);
    }

    @Override // defpackage.r35
    @NotNull
    public fx8 intercept(@NotNull n35 chain) {
        chain.getClass();
        ou8 ou8VarRequest = chain.request();
        CmImTokenRequestTiming cmImTokenRequestTiming = (CmImTokenRequestTiming) CmImTokenRequestTiming.class.cast(ou8VarRequest.e.get(CmImTokenRequestTiming.class));
        long jNanoTime = cmImTokenRequestTiming == null ? 0L : System.nanoTime();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.a);
        Object objCast = CmImSignParams.class.cast(ou8VarRequest.e.get(CmImSignParams.class));
        String str = ou8VarRequest.b;
        vm4 vm4Var = ou8VarRequest.a;
        CmImSignParams cmImSignParams = (CmImSignParams) objCast;
        Map<String, String> params = cmImSignParams != null ? cmImSignParams.getParams() : null;
        if (params == null) {
            params = kotlin.collections.b.d();
        }
        linkedHashMap.putAll(params);
        for (String str2 : vm4Var.h()) {
            if (!Intrinsics.b(str2, "sign")) {
                String strG = vm4Var.g(str2);
                if (strG == null) {
                    strG = "";
                }
                linkedHashMap.put(str2, strG);
            }
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        if (upperCase.equals("POST")) {
            tu8 tu8Var = ou8VarRequest.d;
            if (tu8Var instanceof lx3) {
                lx3 lx3Var = (lx3) tu8Var;
                int size = lx3Var.c.size();
                for (int i2 = 0; i2 < size; i2++) {
                    String strA = lx3Var.a(i2);
                    if (!strA.equals("sign")) {
                        linkedHashMap.put(strA, lx3Var.b(i2));
                    }
                }
            }
        }
        Companion companion = INSTANCE;
        String strComposeSigningText = companion.composeSigningText(linkedHashMap);
        String strComposeSign = companion.composeSign(linkedHashMap);
        ClientLogger.d("CmImSignInterceptor", "signRequest method=" + str + ", url=" + vm4Var + ", rawParams=" + Companion.access$formatParams(companion, linkedHashMap) + ", signingText=" + strComposeSigningText + ", sign=" + strComposeSign);
        mu8 mu8VarB = ou8VarRequest.b();
        mu8VarB.e("sign", strComposeSign);
        ou8 ou8VarB = mu8VarB.b();
        if (cmImTokenRequestTiming != null) {
            cmImTokenRequestTiming.addSignDuration(System.nanoTime() - jNanoTime);
        }
        return chain.proceed(ou8VarB);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CmImSignInterceptor(@Nullable String str) {
        this(str, null, 2, 0 == true ? 1 : 0);
    }

    public CmImSignInterceptor(@Nullable String str, @NotNull Map<String, String> map) {
        map.getClass();
        this.a = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CmImSignInterceptor() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
