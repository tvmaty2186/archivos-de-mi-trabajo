package okhttp3.internal.http;

import defpackage.cg6;
import defpackage.kx8;
import defpackage.lt0;
import defpackage.xz8;
import java.util.regex.Pattern;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u000eR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, d2 = {"Lokhttp3/internal/http/RealResponseBody;", "Lkx8;", "", "contentTypeString", "", "contentLength", "Llt0;", "source", "<init>", "(Ljava/lang/String;JLlt0;)V", "()J", "Lcg6;", "contentType", "()Lcg6;", "()Llt0;", "Ljava/lang/String;", "J", "Llt0;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RealResponseBody extends kx8 {
    private final long contentLength;

    @Nullable
    private final String contentTypeString;

    @NotNull
    private final lt0 source;

    public RealResponseBody(@Nullable String str, long j, @NotNull lt0 lt0Var) {
        lt0Var.getClass();
        this.contentTypeString = str;
        this.contentLength = j;
        this.source = lt0Var;
    }

    @Override // defpackage.kx8
    /* JADX INFO: renamed from: contentLength, reason: from getter */
    public long getContentLength() {
        return this.contentLength;
    }

    @Override // defpackage.kx8
    @Nullable
    public cg6 contentType() {
        String str = this.contentTypeString;
        if (str != null) {
            Pattern pattern = cg6.e;
            try {
                return xz8.E(str);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    @Override // defpackage.kx8
    @NotNull
    /* JADX INFO: renamed from: source, reason: from getter */
    public lt0 getSource() {
        return this.source;
    }
}
