package com.crazymaple.apm.crash.internal.engine;

import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001Bg\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010/\u001a\n 1*\u0004\u0018\u00010000H\u0000¢\u0006\u0002\b2R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR\u001e\u0010\n\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b#\u0010\u001d\"\u0004\b$\u0010\u001fR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b\u000b\u0010%\"\u0004\b&\u0010'R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0013\"\u0004\b.\u0010\u0015¨\u00063"}, d2 = {"Lcom/crazymaple/apm/crash/internal/engine/NativeStackframe;", "", TJAdUnitConstants.String.METHOD, "", "file", "lineNumber", "", "frameAddress", "", "symbolAddress", "loadAddress", "isPC", "", "type", "Lcom/crazymaple/apm/crash/internal/engine/ErrorType;", "codeIdentifier", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Lcom/crazymaple/apm/crash/internal/engine/ErrorType;Ljava/lang/String;)V", "getMethod", "()Ljava/lang/String;", "setMethod", "(Ljava/lang/String;)V", "getFile", "setFile", "getLineNumber", "()Ljava/lang/Number;", "setLineNumber", "(Ljava/lang/Number;)V", "getFrameAddress", "()Ljava/lang/Long;", "setFrameAddress", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getSymbolAddress", "setSymbolAddress", "getLoadAddress", "setLoadAddress", "()Ljava/lang/Boolean;", "setPC", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getType", "()Lcom/crazymaple/apm/crash/internal/engine/ErrorType;", "setType", "(Lcom/crazymaple/apm/crash/internal/engine/ErrorType;)V", "getCodeIdentifier", "setCodeIdentifier", "toJson", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "toJson$observability_crash", "observability-crash"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NativeStackframe {

    @Nullable
    private String codeIdentifier;

    @Nullable
    private String file;

    @Nullable
    private Long frameAddress;

    @Nullable
    private Boolean isPC;

    @Nullable
    private Number lineNumber;

    @Nullable
    private Long loadAddress;

    @Nullable
    private String method;

    @Nullable
    private Long symbolAddress;

    @Nullable
    private ErrorType type;

    public NativeStackframe(@Nullable String str, @Nullable String str2, @Nullable Number number, @Nullable Long l, @Nullable Long l2, @Nullable Long l3, @Nullable Boolean bool, @Nullable ErrorType errorType, @Nullable String str3) {
        this.method = str;
        this.file = str2;
        this.lineNumber = number;
        this.frameAddress = l;
        this.symbolAddress = l2;
        this.loadAddress = l3;
        this.isPC = bool;
        this.type = errorType;
        this.codeIdentifier = str3;
    }

    @Nullable
    public final String getCodeIdentifier() {
        return this.codeIdentifier;
    }

    @Nullable
    public final String getFile() {
        return this.file;
    }

    @Nullable
    public final Long getFrameAddress() {
        return this.frameAddress;
    }

    @Nullable
    public final Number getLineNumber() {
        return this.lineNumber;
    }

    @Nullable
    public final Long getLoadAddress() {
        return this.loadAddress;
    }

    @Nullable
    public final String getMethod() {
        return this.method;
    }

    @Nullable
    public final Long getSymbolAddress() {
        return this.symbolAddress;
    }

    @Nullable
    public final ErrorType getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: isPC, reason: from getter */
    public final Boolean getIsPC() {
        return this.isPC;
    }

    public final void setCodeIdentifier(@Nullable String str) {
        this.codeIdentifier = str;
    }

    public final void setFile(@Nullable String str) {
        this.file = str;
    }

    public final void setFrameAddress(@Nullable Long l) {
        this.frameAddress = l;
    }

    public final void setLineNumber(@Nullable Number number) {
        this.lineNumber = number;
    }

    public final void setLoadAddress(@Nullable Long l) {
        this.loadAddress = l;
    }

    public final void setMethod(@Nullable String str) {
        this.method = str;
    }

    public final void setPC(@Nullable Boolean bool) {
        this.isPC = bool;
    }

    public final void setSymbolAddress(@Nullable Long l) {
        this.symbolAddress = l;
    }

    public final void setType(@Nullable ErrorType errorType) {
        this.type = errorType;
    }

    public final JSONObject toJson$observability_crash() throws JSONException {
        String str;
        String str2;
        String str3;
        JSONObject jSONObjectPut = new JSONObject().put(TJAdUnitConstants.String.METHOD, this.method).put("file", this.file).put("lineNumber", this.lineNumber);
        Long l = this.frameAddress;
        if (l != null) {
            str = "0x" + Long.toHexString(l.longValue());
        } else {
            str = null;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("frameAddress", str);
        Long l2 = this.symbolAddress;
        if (l2 != null) {
            str2 = "0x" + Long.toHexString(l2.longValue());
        } else {
            str2 = null;
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("symbolAddress", str2);
        Long l3 = this.loadAddress;
        if (l3 != null) {
            str3 = "0x" + Long.toHexString(l3.longValue());
        } else {
            str3 = null;
        }
        JSONObject jSONObjectPut4 = jSONObjectPut3.put("loadAddress", str3).put("isPC", this.isPC);
        ErrorType errorType = this.type;
        return jSONObjectPut4.put("type", errorType != null ? errorType.getDesc() : null).put("codeIdentifier", this.codeIdentifier);
    }

    public /* synthetic */ NativeStackframe(String str, String str2, Number number, Long l, Long l2, Long l3, Boolean bool, ErrorType errorType, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, number, l, l2, l3, bool, (i2 & 128) != 0 ? null : errorType, (i2 & 256) != 0 ? null : str3);
    }
}
