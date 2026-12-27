package Z;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class g extends com.bumptech.glide.e {
    public final f e;

    public g(TextView textView) {
        this.e = new f(textView);
    }

    @Override // com.bumptech.glide.e
    public final InputFilter[] H(InputFilter[] inputFilterArr) {
        boolean z5;
        if (androidx.emoji2.text.h.f5959j != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            return inputFilterArr;
        }
        return this.e.H(inputFilterArr);
    }

    @Override // com.bumptech.glide.e
    public final boolean N() {
        return this.e.g;
    }

    @Override // com.bumptech.glide.e
    public final void Q(boolean z5) {
        boolean z6;
        if (androidx.emoji2.text.h.f5959j != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (!z6) {
            return;
        }
        this.e.Q(z5);
    }

    @Override // com.bumptech.glide.e
    public final void R(boolean z5) {
        boolean z6;
        if (androidx.emoji2.text.h.f5959j != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        f fVar = this.e;
        if (!z6) {
            fVar.g = z5;
        } else {
            fVar.R(z5);
        }
    }

    @Override // com.bumptech.glide.e
    public final TransformationMethod Y(TransformationMethod transformationMethod) {
        boolean z5;
        if (androidx.emoji2.text.h.f5959j != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            return transformationMethod;
        }
        return this.e.Y(transformationMethod);
    }
}
