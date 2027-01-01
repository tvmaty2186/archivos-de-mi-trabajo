package defpackage;

import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.UninitializedMessageException;
import com.explorestack.protobuf.a2;
import com.explorestack.protobuf.b;
import com.explorestack.protobuf.f;
import com.explorestack.protobuf.j;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g2 implements il7 {
    private static final a2 EMPTY_REGISTRY = a2.a();

    public static void a(MessageLite messageLite) throws InvalidProtocolBufferException {
        if (messageLite == null || messageLite.isInitialized()) {
        } else {
            throw (messageLite instanceof b ? ((b) messageLite).newUninitializedMessageException() : new UninitializedMessageException(messageLite)).asInvalidProtocolBufferException().setUnfinishedMessage(messageLite);
        }
    }

    @Override // defpackage.il7
    public MessageLite parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws InvalidProtocolBufferException {
        MessageLite messageLiteM568parsePartialDelimitedFrom = m568parsePartialDelimitedFrom(inputStream, a2Var);
        a(messageLiteM568parsePartialDelimitedFrom);
        return messageLiteM568parsePartialDelimitedFrom;
    }

    @Override // defpackage.il7
    public MessageLite parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        j jVarI = j.i(byteBuffer, false);
        MessageLite messageLite = (MessageLite) parsePartialFrom(jVarI, a2Var);
        try {
            jVarI.a(0);
            a(messageLite);
            return messageLite;
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(messageLite);
        }
    }

    /* JADX INFO: renamed from: parsePartialDelimitedFrom, reason: merged with bridge method [inline-methods] */
    public MessageLite m568parsePartialDelimitedFrom(InputStream inputStream, a2 a2Var) throws InvalidProtocolBufferException {
        try {
            int i2 = inputStream.read();
            if (i2 == -1) {
                return null;
            }
            return m573parsePartialFrom((InputStream) new t1(inputStream, j.y(i2, inputStream)), a2Var);
        } catch (IOException e) {
            throw new InvalidProtocolBufferException(e);
        }
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageLite m570parsePartialFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        j jVarNewCodedInput = byteString.newCodedInput();
        MessageLite messageLite = (MessageLite) parsePartialFrom(jVarNewCodedInput, a2Var);
        try {
            jVarNewCodedInput.a(0);
            return messageLite;
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(messageLite);
        }
    }

    @Override // defpackage.il7
    public MessageLite parseDelimitedFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return parseDelimitedFrom(inputStream, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageLite m571parsePartialFrom(j jVar) throws InvalidProtocolBufferException {
        return (MessageLite) parsePartialFrom(jVar, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageLite m569parsePartialFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return m570parsePartialFrom(byteString, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialDelimitedFrom, reason: merged with bridge method [inline-methods] */
    public MessageLite m567parsePartialDelimitedFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return m568parsePartialDelimitedFrom(inputStream, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageLite m576parsePartialFrom(byte[] bArr, int i2, int i3, a2 a2Var) throws InvalidProtocolBufferException {
        f fVarG = j.g(bArr, i2, i3, false);
        MessageLite messageLite = (MessageLite) parsePartialFrom(fVarG, a2Var);
        try {
            fVarG.a(0);
            return messageLite;
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(messageLite);
        }
    }

    @Override // defpackage.il7
    public MessageLite parseFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        MessageLite messageLite = (MessageLite) parsePartialFrom(jVar, a2Var);
        a(messageLite);
        return messageLite;
    }

    @Override // defpackage.il7
    public MessageLite parseFrom(j jVar) throws InvalidProtocolBufferException {
        return parseFrom(jVar, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageLite m575parsePartialFrom(byte[] bArr, int i2, int i3) throws InvalidProtocolBufferException {
        return m576parsePartialFrom(bArr, i2, i3, EMPTY_REGISTRY);
    }

    @Override // defpackage.il7
    public MessageLite parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        MessageLite messageLiteM570parsePartialFrom = m570parsePartialFrom(byteString, a2Var);
        a(messageLiteM570parsePartialFrom);
        return messageLiteM570parsePartialFrom;
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageLite m577parsePartialFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return m576parsePartialFrom(bArr, 0, bArr.length, a2Var);
    }

    @Override // defpackage.il7
    public MessageLite parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return parseFrom(byteString, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageLite m574parsePartialFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return m576parsePartialFrom(bArr, 0, bArr.length, EMPTY_REGISTRY);
    }

    @Override // defpackage.il7
    public MessageLite parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return parseFrom(byteBuffer, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageLite m573parsePartialFrom(InputStream inputStream, a2 a2Var) throws InvalidProtocolBufferException {
        j jVarH = j.h(inputStream);
        MessageLite messageLite = (MessageLite) parsePartialFrom(jVarH, a2Var);
        try {
            jVarH.a(0);
            return messageLite;
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(messageLite);
        }
    }

    /* JADX INFO: renamed from: parseFrom, reason: merged with bridge method [inline-methods] */
    public MessageLite m566parseFrom(byte[] bArr, int i2, int i3, a2 a2Var) throws InvalidProtocolBufferException {
        MessageLite messageLiteM576parsePartialFrom = m576parsePartialFrom(bArr, i2, i3, a2Var);
        a(messageLiteM576parsePartialFrom);
        return messageLiteM576parsePartialFrom;
    }

    /* JADX INFO: renamed from: parseFrom, reason: merged with bridge method [inline-methods] */
    public MessageLite m565parseFrom(byte[] bArr, int i2, int i3) throws InvalidProtocolBufferException {
        return m566parseFrom(bArr, i2, i3, EMPTY_REGISTRY);
    }

    @Override // defpackage.il7
    public MessageLite parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return m566parseFrom(bArr, 0, bArr.length, a2Var);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
    public MessageLite m572parsePartialFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return m573parsePartialFrom(inputStream, EMPTY_REGISTRY);
    }

    @Override // defpackage.il7
    public MessageLite parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return parseFrom(bArr, EMPTY_REGISTRY);
    }

    @Override // defpackage.il7
    public MessageLite parseFrom(InputStream inputStream, a2 a2Var) throws InvalidProtocolBufferException {
        MessageLite messageLiteM573parsePartialFrom = m573parsePartialFrom(inputStream, a2Var);
        a(messageLiteM573parsePartialFrom);
        return messageLiteM573parsePartialFrom;
    }

    @Override // defpackage.il7
    public MessageLite parseFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return parseFrom(inputStream, EMPTY_REGISTRY);
    }
}
