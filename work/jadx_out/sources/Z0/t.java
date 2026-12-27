package Z0;

/* loaded from: classes.dex */
public final class t implements Appendable {

    /* renamed from: k, reason: collision with root package name */
    public final Appendable f4314k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f4315l = true;

    public t(Appendable appendable) {
        this.f4314k = appendable;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c6) {
        boolean z5 = this.f4315l;
        Appendable appendable = this.f4314k;
        if (z5) {
            this.f4315l = false;
            appendable.append("  ");
        }
        this.f4315l = c6 == '\n';
        appendable.append(c6);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i6, int i7) {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean z5 = this.f4315l;
        Appendable appendable = this.f4314k;
        boolean z6 = false;
        if (z5) {
            this.f4315l = false;
            appendable.append("  ");
        }
        if (charSequence.length() > 0 && charSequence.charAt(i7 - 1) == '\n') {
            z6 = true;
        }
        this.f4315l = z6;
        appendable.append(charSequence, i6, i7);
        return this;
    }
}
