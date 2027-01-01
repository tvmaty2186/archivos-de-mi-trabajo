package com.tiktok.open.sdk.auth.utils;

import defpackage.dd1;
import defpackage.e05;
import defpackage.oz;
import defpackage.r51;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\bJ\u0006\u0010\t\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/tiktok/open/sdk/auth/utils/PKCEUtils;", "", "()V", "BYTE_ARRAY_SIZE", "", "generateCodeChallenge", "", "codeVerifier", "generateCodeChallenge$tiktok_open_sdk_auth_release", "generateCodeVerifier", "tiktok-open-sdk-auth_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PKCEUtils {
    private static final int BYTE_ARRAY_SIZE = 32;

    @NotNull
    public static final PKCEUtils INSTANCE = new PKCEUtils();

    private PKCEUtils() {
    }

    @NotNull
    public final String generateCodeChallenge$tiktok_open_sdk_auth_release(@NotNull String codeVerifier) throws NoSuchAlgorithmException {
        codeVerifier.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = codeVerifier.getBytes(Charsets.UTF_8);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        return oz.E(bArrDigest, "", new Function1<Byte, CharSequence>() { // from class: com.tiktok.open.sdk.auth.utils.PKCEUtils$generateCodeChallenge$1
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

    @NotNull
    public final String generateCodeVerifier() {
        ArrayList arrayListB0 = CollectionsKt.b0(new r51('0', '9'), CollectionsKt.a0(new r51('a', 'z'), new r51('A', 'Z')));
        SecureRandom secureRandom = new SecureRandom();
        IntRange intRange = new IntRange(1, 32, 1);
        ArrayList arrayList = new ArrayList(dd1.o(intRange, 10));
        e05 it = intRange.iterator();
        while (it.c) {
            it.nextInt();
            Character ch = (Character) arrayListB0.get(secureRandom.nextInt(arrayListB0.size()));
            ch.getClass();
            arrayList.add(ch);
        }
        return CollectionsKt.U(arrayList, "", null, null, null, 62);
    }
}
