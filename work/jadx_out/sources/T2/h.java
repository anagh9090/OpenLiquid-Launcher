package T2;

import android.graphics.drawable.Drawable;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes.dex */
public final class h extends q {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(TextInputLayout textInputLayout, int i6, int i7) {
        super(textInputLayout, i6);
        this.e = i7;
    }

    @Override // T2.q
    public final void a() {
        switch (this.e) {
            case 0:
                int i6 = this.f3258d;
                TextInputLayout textInputLayout = this.f3255a;
                textInputLayout.setEndIconDrawable(i6);
                textInputLayout.setEndIconOnClickListener(null);
                textInputLayout.setEndIconOnLongClickListener(null);
                return;
            default:
                TextInputLayout textInputLayout2 = this.f3255a;
                textInputLayout2.setEndIconOnClickListener(null);
                textInputLayout2.setEndIconDrawable((Drawable) null);
                textInputLayout2.setEndIconContentDescription((CharSequence) null);
                return;
        }
    }
}
