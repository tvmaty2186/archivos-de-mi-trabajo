package defpackage;

import java.text.CharacterIterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class s51 implements CharacterIterator {
    public final CharSequence a;
    public final int b;
    public int c;

    public s51(CharSequence charSequence, int i2) {
        charSequence.getClass();
        this.a = charSequence;
        this.b = i2;
        this.c = 0;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            Object objClone = super.clone();
            objClone.getClass();
            return objClone;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i2 = this.c;
        if (i2 == this.b) {
            return (char) 65535;
        }
        return this.a.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.c = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.b;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.c;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i2 = this.b;
        if (i2 == 0) {
            this.c = i2;
            return (char) 65535;
        }
        int i3 = i2 - 1;
        this.c = i3;
        return this.a.charAt(i3);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i2 = this.c + 1;
        this.c = i2;
        int i3 = this.b;
        if (i2 < i3) {
            return this.a.charAt(i2);
        }
        this.c = i3;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i2 = this.c;
        if (i2 <= 0) {
            return (char) 65535;
        }
        int i3 = i2 - 1;
        this.c = i3;
        return this.a.charAt(i3);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i2) {
        if (i2 > this.b || i2 < 0) {
            zg0.p("invalid position");
            return (char) 0;
        }
        this.c = i2;
        return current();
    }
}
