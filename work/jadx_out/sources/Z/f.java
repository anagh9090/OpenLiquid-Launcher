package Z;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class f extends com.bumptech.glide.e {
    public final TextView e;

    /* renamed from: f, reason: collision with root package name */
    public final d f4160f;
    public boolean g = true;

    public f(TextView textView) {
        this.e = textView;
        this.f4160f = new d(textView);
    }

    @Override // com.bumptech.glide.e
    public final InputFilter[] H(InputFilter[] inputFilterArr) {
        if (!this.g) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i6 = 0; i6 < inputFilterArr.length; i6++) {
                InputFilter inputFilter = inputFilterArr[i6];
                if (inputFilter instanceof d) {
                    sparseArray.put(i6, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i7 = 0;
            for (int i8 = 0; i8 < length; i8++) {
                if (sparseArray.indexOfKey(i8) < 0) {
                    inputFilterArr2[i7] = inputFilterArr[i8];
                    i7++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i9 = 0;
        while (true) {
            d dVar = this.f4160f;
            if (i9 < length2) {
                if (inputFilterArr[i9] == dVar) {
                    return inputFilterArr;
                }
                i9++;
            } else {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = dVar;
                return inputFilterArr3;
            }
        }
    }

    @Override // com.bumptech.glide.e
    public final boolean N() {
        return this.g;
    }

    @Override // com.bumptech.glide.e
    public final void Q(boolean z5) {
        if (z5) {
            TextView textView = this.e;
            textView.setTransformationMethod(Y(textView.getTransformationMethod()));
        }
    }

    @Override // com.bumptech.glide.e
    public final void R(boolean z5) {
        this.g = z5;
        TextView textView = this.e;
        textView.setTransformationMethod(Y(textView.getTransformationMethod()));
        textView.setFilters(H(textView.getFilters()));
    }

    @Override // com.bumptech.glide.e
    public final TransformationMethod Y(TransformationMethod transformationMethod) {
        if (this.g) {
            if (transformationMethod instanceof j) {
                return transformationMethod;
            }
            if (transformationMethod instanceof PasswordTransformationMethod) {
                return transformationMethod;
            }
            return new j(transformationMethod);
        }
        if (transformationMethod instanceof j) {
            return ((j) transformationMethod).f4166a;
        }
        return transformationMethod;
    }
}
