package defpackage;

import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.vorbis.VorbisComment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ajb {
    public static Metadata a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str = (String) list.get(i2);
            int i3 = iya.a;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                "Failed to parse Vorbis comment: ".concat(str);
                hw6.u0();
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(PictureFrame.fromPictureBlock(new hl7(Base64.decode(strArrSplit[1], 0))));
                } catch (RuntimeException e) {
                    hw6.v0("Failed to parse vorbis picture", e);
                }
            } else {
                arrayList.add(new VorbisComment(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static si5 b(hl7 hl7Var, boolean z, boolean z2) throws ParserException {
        if (z) {
            c(3, hl7Var, false);
        }
        hl7Var.o((int) hl7Var.h(), w51.c);
        long jH = hl7Var.h();
        String[] strArr = new String[(int) jH];
        for (int i2 = 0; i2 < jH; i2++) {
            strArr[i2] = hl7Var.o((int) hl7Var.h(), w51.c);
        }
        if (z2 && (hl7Var.q() & 1) == 0) {
            throw ParserException.createForMalformedContainer("framing bit expected to be set", null);
        }
        return new si5(strArr, 29);
    }

    public static boolean c(int i2, hl7 hl7Var, boolean z) {
        if (hl7Var.a() < 7) {
            if (z) {
                return false;
            }
            throw ParserException.createForMalformedContainer("too short header: " + hl7Var.a(), null);
        }
        if (hl7Var.q() != i2) {
            if (z) {
                return false;
            }
            throw ParserException.createForMalformedContainer("expected header type " + Integer.toHexString(i2), null);
        }
        if (hl7Var.q() == 118 && hl7Var.q() == 111 && hl7Var.q() == 114 && hl7Var.q() == 98 && hl7Var.q() == 105 && hl7Var.q() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw ParserException.createForMalformedContainer("expected characters 'vorbis'", null);
    }
}
