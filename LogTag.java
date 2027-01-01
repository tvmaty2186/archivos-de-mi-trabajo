package io.adjoe.logger;

import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0000¢\u0006\u0002\u0010\u0005R\u001b\u0010\u0006\u001a\u00020\u00038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0000¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/adjoe/logger/LogTag;", "", "label", "", "parent", "(Ljava/lang/String;Lio/adjoe/logger/LogTag;)V", "fullLabel", "getFullLabel", "()Ljava/lang/String;", "fullLabel$delegate", "Lkotlin/Lazy;", "getLabel", "getParent", "()Lio/adjoe/logger/LogTag;", "joelogger_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LogTag {

    /* JADX INFO: renamed from: fullLabel$delegate, reason: from kotlin metadata */
    private final Lazy fullLabel;
    private final String label;
    private final LogTag parent;

    public LogTag(String str, LogTag logTag) {
        str.getClass();
        this.label = str;
        this.parent = logTag;
        this.fullLabel = a.b(new Function0<String>() { // from class: io.adjoe.logger.LogTag$fullLabel$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                String fullLabel;
                StringBuilder sb = new StringBuilder();
                LogTag parent = this.this$0.getParent();
                sb.append((parent == null || (fullLabel = parent.getFullLabel()) == null) ? "" : fullLabel.concat("."));
                sb.append(this.this$0.getLabel());
                return sb.toString();
            }
        });
    }

    public final String getFullLabel() {
        return (String) this.fullLabel.getValue();
    }

    public final String getLabel() {
        return this.label;
    }

    public final LogTag getParent() {
        return this.parent;
    }

    public /* synthetic */ LogTag(String str, LogTag logTag, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : logTag);
    }
}
