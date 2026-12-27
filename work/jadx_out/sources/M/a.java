package M;

/* loaded from: classes.dex */
public final class a {
    public static final byte[] e = new byte[1792];

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f2075a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2076b;

    /* renamed from: c, reason: collision with root package name */
    public int f2077c;

    /* renamed from: d, reason: collision with root package name */
    public char f2078d;

    static {
        for (int i6 = 0; i6 < 1792; i6++) {
            e[i6] = Character.getDirectionality(i6);
        }
    }

    public a(CharSequence charSequence) {
        this.f2075a = charSequence;
        this.f2076b = charSequence.length();
    }

    public final byte a() {
        int i6 = this.f2077c - 1;
        CharSequence charSequence = this.f2075a;
        char charAt = charSequence.charAt(i6);
        this.f2078d = charAt;
        if (Character.isLowSurrogate(charAt)) {
            int codePointBefore = Character.codePointBefore(charSequence, this.f2077c);
            this.f2077c -= Character.charCount(codePointBefore);
            return Character.getDirectionality(codePointBefore);
        }
        this.f2077c--;
        char c6 = this.f2078d;
        if (c6 < 1792) {
            return e[c6];
        }
        return Character.getDirectionality(c6);
    }
}
