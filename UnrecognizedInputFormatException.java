package io.bidmachine.media3.exoplayer.source;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import defpackage.mp9;
import io.bidmachine.media3.common.ParserException;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class UnrecognizedInputFormatException extends ParserException {
    public final ImmutableList<mp9> sniffFailures;
    public final Uri uri;

    public UnrecognizedInputFormatException(String str, Uri uri, List<? extends mp9> list) {
        super(str, null, false, 1);
        this.uri = uri;
        this.sniffFailures = ImmutableList.copyOf((Collection) list);
    }

    @Deprecated
    public UnrecognizedInputFormatException(String str, Uri uri) {
        this(str, uri, ImmutableList.of());
    }
}
