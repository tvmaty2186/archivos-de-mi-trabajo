package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class jr4 extends ofa {
    public static final Pattern l = Pattern.compile("(.+?)='(.*?)';", 32);
    public final CharsetDecoder j = StandardCharsets.UTF_8.newDecoder();
    public final CharsetDecoder k = StandardCharsets.ISO_8859_1.newDecoder();

    @Override // defpackage.ofa
    public final uj6 h(yj6 yj6Var, ByteBuffer byteBuffer) {
        String string;
        CharsetDecoder charsetDecoder = this.k;
        CharsetDecoder charsetDecoder2 = this.j;
        String str = null;
        try {
            string = charsetDecoder2.decode(byteBuffer).toString();
            charsetDecoder2.reset();
            byteBuffer.rewind();
        } catch (CharacterCodingException unused) {
            charsetDecoder2.reset();
            byteBuffer.rewind();
            try {
                String string2 = charsetDecoder.decode(byteBuffer).toString();
                charsetDecoder.reset();
                byteBuffer.rewind();
                string = string2;
            } catch (CharacterCodingException unused2) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                string = null;
            } catch (Throwable th) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                throw th;
            }
        } catch (Throwable th2) {
            charsetDecoder2.reset();
            byteBuffer.rewind();
            throw th2;
        }
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        if (string == null) {
            return new uj6(new mr4(bArr, null, null));
        }
        Matcher matcher = l.matcher(string);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strD0 = ofa.d0(strGroup);
                strD0.getClass();
                if (strD0.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strD0.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new uj6(new mr4(bArr, str, str2));
    }
}
