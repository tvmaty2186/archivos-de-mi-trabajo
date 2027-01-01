package defpackage;

import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class gk6 {
    public static final String[] a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    public static TextInformationFrame a(int i2, hl7 hl7Var, String str) {
        int iD = hl7Var.d();
        if (hl7Var.d() == 1684108385 && iD >= 22) {
            hl7Var.B(10);
            int iV = hl7Var.v();
            if (iV > 0) {
                String strH = dv9.h("", iV);
                int iV2 = hl7Var.v();
                if (iV2 > 0) {
                    strH = do3.e(iV2, strH, "/");
                }
                return new TextInformationFrame(str, null, strH);
            }
        }
        "Failed to parse index/count attribute: ".concat(p10.b(i2));
        hw6.u0();
        return null;
    }

    public static TextInformationFrame b(int i2, hl7 hl7Var, String str) {
        int iD = hl7Var.d();
        if (hl7Var.d() == 1684108385) {
            hl7Var.B(8);
            return new TextInformationFrame(str, null, hl7Var.m(iD - 16));
        }
        "Failed to parse text attribute: ".concat(p10.b(i2));
        hw6.u0();
        return null;
    }

    public static Id3Frame c(int i2, String str, hl7 hl7Var, boolean z, boolean z2) {
        int iD = d(hl7Var);
        if (z2) {
            iD = Math.min(1, iD);
        }
        if (iD >= 0) {
            return z ? new TextInformationFrame(str, null, Integer.toString(iD)) : new CommentFrame(C.LANGUAGE_UNDETERMINED, str, Integer.toString(iD));
        }
        "Failed to parse uint8 attribute: ".concat(p10.b(i2));
        hw6.u0();
        return null;
    }

    public static int d(hl7 hl7Var) {
        hl7Var.B(4);
        if (hl7Var.d() == 1684108385) {
            hl7Var.B(8);
            return hl7Var.q();
        }
        hw6.u0();
        return -1;
    }
}
