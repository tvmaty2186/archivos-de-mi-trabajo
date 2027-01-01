package io.ktor.http;

import defpackage.dv9;
import defpackage.ff2;
import defpackage.gc9;
import defpackage.gha;
import defpackage.la4;
import defpackage.vr9;
import io.ktor.http.Url;
import io.ktor.utils.io.DefaultJvmSerializerReplacement;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@gc9(with = UrlSerializer.class)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b:\b\u0007\u0018\u0000 P2\u00060\u0001j\u0002`\u0002:\u0001PBe\b\u0000\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u001cR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\r\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b&\u0010\u0016R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b'\u0010\u0016R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b(\u0010\u0016R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010\u0012\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001fR&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010,\u0012\u0004\b/\u00100\u001a\u0004\b-\u0010.R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0006¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u0010.R!\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010.R\u0019\u00107\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00108\u001a\u0004\b;\u0010:R\u0011\u0010=\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b<\u0010\u001cR\u001b\u0010@\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b>\u00104\u001a\u0004\b?\u0010\u0016R\u001b\u0010C\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bA\u00104\u001a\u0004\bB\u0010\u0016R\u001b\u0010F\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bD\u00104\u001a\u0004\bE\u0010\u0016R\u001d\u0010I\u001a\u0004\u0018\u00010\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bG\u00104\u001a\u0004\bH\u0010\u0016R\u001d\u0010L\u001a\u0004\u0018\u00010\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bJ\u00104\u001a\u0004\bK\u0010\u0016R\u001b\u0010O\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bM\u00104\u001a\u0004\bN\u0010\u0016¨\u0006Q"}, d2 = {"Lio/ktor/http/Url;", "Ljava/io/Serializable;", "Lio/ktor/utils/io/JvmSerializable;", "Lio/ktor/http/URLProtocol;", "protocol", "", "host", "", "specifiedPort", "", "pathSegments", "Lio/ktor/http/Parameters;", "parameters", "fragment", "user", "password", "", "trailingQuery", "urlString", "<init>", "(Lio/ktor/http/URLProtocol;Ljava/lang/String;ILjava/util/List;Lio/ktor/http/Parameters;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "writeReplace", "()Ljava/lang/Object;", "Ljava/lang/String;", "getHost", "I", "getSpecifiedPort", "Lio/ktor/http/Parameters;", "getParameters", "()Lio/ktor/http/Parameters;", "getFragment", "getUser", "getPassword", "Z", "getTrailingQuery", "()Z", "Ljava/util/List;", "getPathSegments", "()Ljava/util/List;", "getPathSegments$annotations", "()V", "rawSegments", "getRawSegments", "segments$delegate", "Lkotlin/Lazy;", "getSegments", "segments", "protocolOrNull", "Lio/ktor/http/URLProtocol;", "getProtocolOrNull", "()Lio/ktor/http/URLProtocol;", "getProtocol", "getPort", "port", "encodedPath$delegate", "getEncodedPath", "encodedPath", "encodedQuery$delegate", "getEncodedQuery", "encodedQuery", "encodedPathAndQuery$delegate", "getEncodedPathAndQuery", "encodedPathAndQuery", "encodedUser$delegate", "getEncodedUser", "encodedUser", "encodedPassword$delegate", "getEncodedPassword", "encodedPassword", "encodedFragment$delegate", "getEncodedFragment", "encodedFragment", "Companion", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Url implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    /* JADX INFO: renamed from: encodedFragment$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy encodedFragment;

    /* JADX INFO: renamed from: encodedPassword$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy encodedPassword;

    /* JADX INFO: renamed from: encodedPath$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy encodedPath;

    /* JADX INFO: renamed from: encodedPathAndQuery$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy encodedPathAndQuery;

    /* JADX INFO: renamed from: encodedQuery$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy encodedQuery;

    /* JADX INFO: renamed from: encodedUser$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy encodedUser;

    @NotNull
    private final String fragment;

    @NotNull
    private final String host;

    @NotNull
    private final Parameters parameters;

    @Nullable
    private final String password;

    @NotNull
    private final List<String> pathSegments;

    @NotNull
    private final URLProtocol protocol;

    @Nullable
    private final URLProtocol protocolOrNull;

    @NotNull
    private final List<String> rawSegments;

    /* JADX INFO: renamed from: segments$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy segments;
    private final int specifiedPort;
    private final boolean trailingQuery;

    @NotNull
    private final String urlString;

    @Nullable
    private final String user;

    public Url(@Nullable URLProtocol uRLProtocol, @NotNull String str, int i2, @NotNull List<String> list, @NotNull Parameters parameters, @NotNull String str2, @Nullable String str3, @Nullable String str4, boolean z, @NotNull String str5) {
        str.getClass();
        list.getClass();
        parameters.getClass();
        str2.getClass();
        str5.getClass();
        this.host = str;
        this.specifiedPort = i2;
        this.parameters = parameters;
        this.fragment = str2;
        this.user = str3;
        this.password = str4;
        this.trailingQuery = z;
        this.urlString = str5;
        if (i2 < 0 || i2 >= 65536) {
            gha.i(dv9.h("Port must be between 0 and 65535, or 0 if not set. Provided: ", i2));
            throw null;
        }
        this.pathSegments = list;
        this.rawSegments = list;
        final int i3 = 3;
        this.segments = a.b(new la4(list, i3));
        this.protocolOrNull = uRLProtocol;
        if (uRLProtocol == null) {
            URLProtocol.INSTANCE.getClass();
            uRLProtocol = URLProtocol.HTTP;
        }
        this.protocol = uRLProtocol;
        this.encodedPath = a.b(new vr9(10, list, this));
        final int i4 = 0;
        this.encodedQuery = a.b(new Function0(this) { // from class: rwa
            public final /* synthetic */ Url b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                Url url = this.b;
                switch (i5) {
                    case 0:
                        return Url.encodedQuery_delegate$lambda$4(url);
                    case 1:
                        return Url.encodedPathAndQuery_delegate$lambda$5(url);
                    case 2:
                        return Url.encodedUser_delegate$lambda$6(url);
                    case 3:
                        return Url.encodedPassword_delegate$lambda$7(url);
                    default:
                        return Url.encodedFragment_delegate$lambda$8(url);
                }
            }
        });
        final int i5 = 1;
        this.encodedPathAndQuery = a.b(new Function0(this) { // from class: rwa
            public final /* synthetic */ Url b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                Url url = this.b;
                switch (i6) {
                    case 0:
                        return Url.encodedQuery_delegate$lambda$4(url);
                    case 1:
                        return Url.encodedPathAndQuery_delegate$lambda$5(url);
                    case 2:
                        return Url.encodedUser_delegate$lambda$6(url);
                    case 3:
                        return Url.encodedPassword_delegate$lambda$7(url);
                    default:
                        return Url.encodedFragment_delegate$lambda$8(url);
                }
            }
        });
        final int i6 = 2;
        this.encodedUser = a.b(new Function0(this) { // from class: rwa
            public final /* synthetic */ Url b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                Url url = this.b;
                switch (i7) {
                    case 0:
                        return Url.encodedQuery_delegate$lambda$4(url);
                    case 1:
                        return Url.encodedPathAndQuery_delegate$lambda$5(url);
                    case 2:
                        return Url.encodedUser_delegate$lambda$6(url);
                    case 3:
                        return Url.encodedPassword_delegate$lambda$7(url);
                    default:
                        return Url.encodedFragment_delegate$lambda$8(url);
                }
            }
        });
        this.encodedPassword = a.b(new Function0(this) { // from class: rwa
            public final /* synthetic */ Url b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i3;
                Url url = this.b;
                switch (i7) {
                    case 0:
                        return Url.encodedQuery_delegate$lambda$4(url);
                    case 1:
                        return Url.encodedPathAndQuery_delegate$lambda$5(url);
                    case 2:
                        return Url.encodedUser_delegate$lambda$6(url);
                    case 3:
                        return Url.encodedPassword_delegate$lambda$7(url);
                    default:
                        return Url.encodedFragment_delegate$lambda$8(url);
                }
            }
        });
        final int i7 = 4;
        this.encodedFragment = a.b(new Function0(this) { // from class: rwa
            public final /* synthetic */ Url b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                Url url = this.b;
                switch (i8) {
                    case 0:
                        return Url.encodedQuery_delegate$lambda$4(url);
                    case 1:
                        return Url.encodedPathAndQuery_delegate$lambda$5(url);
                    case 2:
                        return Url.encodedUser_delegate$lambda$6(url);
                    case 3:
                        return Url.encodedPassword_delegate$lambda$7(url);
                    default:
                        return Url.encodedFragment_delegate$lambda$8(url);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedFragment_delegate$lambda$8(Url url) {
        int iS = StringsKt.S(url.urlString, '#', 0, 6) + 1;
        return iS == 0 ? "" : url.urlString.substring(iS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedPassword_delegate$lambda$7(Url url) {
        String str = url.password;
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return "";
        }
        return url.urlString.substring(StringsKt.S(url.urlString, ':', url.protocol.getName().length() + 3, 4) + 1, StringsKt.S(url.urlString, '@', 0, 6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedPathAndQuery_delegate$lambda$5(Url url) {
        int iS = StringsKt.S(url.urlString, '/', url.protocol.getName().length() + 3, 4);
        if (iS == -1) {
            return "";
        }
        int iS2 = StringsKt.S(url.urlString, '#', iS, 4);
        String str = url.urlString;
        return iS2 == -1 ? str.substring(iS) : str.substring(iS, iS2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedPath_delegate$lambda$3(List list, Url url) {
        int iS;
        if (list.isEmpty() || (iS = StringsKt.S(url.urlString, '/', url.protocol.getName().length() + 3, 4)) == -1) {
            return "";
        }
        int iB = StringsKt__StringsKt.B(url.urlString, new char[]{'?', '#'}, iS, false);
        String str = url.urlString;
        return iB == -1 ? str.substring(iS) : str.substring(iS, iB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedQuery_delegate$lambda$4(Url url) {
        int iS = StringsKt.S(url.urlString, '?', 0, 6) + 1;
        if (iS == 0) {
            return "";
        }
        int iS2 = StringsKt.S(url.urlString, '#', iS, 4);
        String str = url.urlString;
        return iS2 == -1 ? str.substring(iS) : str.substring(iS, iS2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedUser_delegate$lambda$6(Url url) {
        String str = url.user;
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return "";
        }
        int length = url.protocol.getName().length() + 3;
        return url.urlString.substring(length, StringsKt__StringsKt.B(url.urlString, new char[]{':', '@'}, length, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List segments_delegate$lambda$1(List list) {
        if (list.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        return list.subList((((CharSequence) CollectionsKt.P(list)).length() != 0 || list.size() <= 1) ? 0 : 1, ((CharSequence) CollectionsKt.V(list)).length() == 0 ? list.size() - 1 : list.size());
    }

    private final Object writeReplace() {
        UrlJvmSerializer urlJvmSerializer = UrlJvmSerializer.INSTANCE;
        urlJvmSerializer.getClass();
        return new DefaultJvmSerializerReplacement(urlJvmSerializer, this);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || Url.class != other.getClass()) {
            return false;
        }
        return Intrinsics.b(this.urlString, ((Url) other).urlString);
    }

    @NotNull
    public final String getEncodedFragment() {
        return (String) this.encodedFragment.getValue();
    }

    @Nullable
    public final String getEncodedPassword() {
        return (String) this.encodedPassword.getValue();
    }

    @NotNull
    public final String getEncodedPath() {
        return (String) this.encodedPath.getValue();
    }

    @NotNull
    public final String getEncodedPathAndQuery() {
        return (String) this.encodedPathAndQuery.getValue();
    }

    @NotNull
    public final String getEncodedQuery() {
        return (String) this.encodedQuery.getValue();
    }

    @Nullable
    public final String getEncodedUser() {
        return (String) this.encodedUser.getValue();
    }

    @NotNull
    public final String getFragment() {
        return this.fragment;
    }

    @NotNull
    public final String getHost() {
        return this.host;
    }

    @NotNull
    public final Parameters getParameters() {
        return this.parameters;
    }

    @Nullable
    public final String getPassword() {
        return this.password;
    }

    @NotNull
    public final List<String> getPathSegments() {
        return this.pathSegments;
    }

    public final int getPort() {
        Integer numValueOf = Integer.valueOf(this.specifiedPort);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : this.protocol.getDefaultPort();
    }

    @NotNull
    public final URLProtocol getProtocol() {
        return this.protocol;
    }

    @Nullable
    public final URLProtocol getProtocolOrNull() {
        return this.protocolOrNull;
    }

    @NotNull
    public final List<String> getRawSegments() {
        return this.rawSegments;
    }

    @NotNull
    public final List<String> getSegments() {
        return (List) this.segments.getValue();
    }

    public final int getSpecifiedPort() {
        return this.specifiedPort;
    }

    public final boolean getTrailingQuery() {
        return this.trailingQuery;
    }

    @Nullable
    public final String getUser() {
        return this.user;
    }

    public int hashCode() {
        return this.urlString.hashCode();
    }

    @NotNull
    /* JADX INFO: renamed from: toString, reason: from getter */
    public String getUrlString() {
        return this.urlString;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/ktor/http/Url$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lio/ktor/http/Url;", "serializer", "()Lkotlinx/serialization/KSerializer;", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return UrlSerializer.a;
        }

        private Companion() {
        }
    }

    @ff2
    public static /* synthetic */ void getPathSegments$annotations() {
    }
}
