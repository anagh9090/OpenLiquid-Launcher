package Z;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class d implements InputFilter {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f4156a;

    /* renamed from: b, reason: collision with root package name */
    public c f4157b;

    public d(TextView textView) {
        this.f4156a = textView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i6, int i7, Spanned spanned, int i8, int i9) {
        TextView textView = this.f4156a;
        if (!textView.isInEditMode()) {
            int b2 = androidx.emoji2.text.h.a().b();
            if (b2 != 0) {
                if (b2 != 1) {
                    if (b2 != 3) {
                        return charSequence;
                    }
                } else {
                    if ((i9 != 0 || i8 != 0 || spanned.length() != 0 || charSequence != textView.getText()) && charSequence != null) {
                        if (i6 != 0 || i7 != charSequence.length()) {
                            charSequence = charSequence.subSequence(i6, i7);
                        }
                        return androidx.emoji2.text.h.a().e(charSequence, 0, charSequence.length());
                    }
                    return charSequence;
                }
            }
            androidx.emoji2.text.h a6 = androidx.emoji2.text.h.a();
            if (this.f4157b == null) {
                this.f4157b = new c(textView, this);
            }
            a6.f(this.f4157b);
            return charSequence;
        }
        return charSequence;
    }
}
