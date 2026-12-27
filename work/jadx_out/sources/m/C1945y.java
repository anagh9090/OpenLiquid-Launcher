package m;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;
import f.AbstractC1735a;

/* renamed from: m.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1945y {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f22659a;

    /* renamed from: b, reason: collision with root package name */
    public final I0.j f22660b;

    public C1945y(TextView textView) {
        this.f22659a = textView;
        this.f22660b = new I0.j(textView);
    }

    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return ((com.bumptech.glide.e) this.f22660b.f1536l).H(inputFilterArr);
    }

    public final void b(AttributeSet attributeSet, int i6) {
        TypedArray obtainStyledAttributes = this.f22659a.getContext().obtainStyledAttributes(attributeSet, AbstractC1735a.f21335j, i6, 0);
        try {
            boolean z5 = true;
            if (obtainStyledAttributes.hasValue(14)) {
                z5 = obtainStyledAttributes.getBoolean(14, true);
            }
            obtainStyledAttributes.recycle();
            d(z5);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void c(boolean z5) {
        ((com.bumptech.glide.e) this.f22660b.f1536l).Q(z5);
    }

    public final void d(boolean z5) {
        ((com.bumptech.glide.e) this.f22660b.f1536l).R(z5);
    }
}
