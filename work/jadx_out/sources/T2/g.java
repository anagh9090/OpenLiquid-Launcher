package T2;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.renderscript.R;
import java.util.LinkedHashSet;
import t2.AbstractC2127a;

/* loaded from: classes.dex */
public final class g extends q {
    public final B3.s e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewOnFocusChangeListenerC0118a f3228f;
    public final C0119b g;

    /* renamed from: h, reason: collision with root package name */
    public final c f3229h;

    /* renamed from: i, reason: collision with root package name */
    public AnimatorSet f3230i;

    /* renamed from: j, reason: collision with root package name */
    public ValueAnimator f3231j;

    public g(TextInputLayout textInputLayout, int i6) {
        super(textInputLayout, i6);
        this.e = new B3.s(2, this);
        int i7 = 0;
        this.f3228f = new ViewOnFocusChangeListenerC0118a(i7, this);
        this.g = new C0119b(this, i7);
        this.f3229h = new c(this, 0);
    }

    public static boolean d(g gVar) {
        EditText editText = gVar.f3255a.getEditText();
        if (editText != null) {
            if ((editText.hasFocus() || gVar.f3257c.hasFocus()) && editText.getText().length() > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // T2.q
    public final void a() {
        int i6 = 1;
        int i7 = 0;
        int i8 = this.f3258d;
        if (i8 == 0) {
            i8 = R.drawable.mtrl_ic_cancel;
        }
        TextInputLayout textInputLayout = this.f3255a;
        textInputLayout.setEndIconDrawable(i8);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.clear_text_end_icon_content_description));
        textInputLayout.setEndIconCheckable(false);
        textInputLayout.setEndIconOnClickListener(new d(this));
        LinkedHashSet linkedHashSet = textInputLayout.f16398l0;
        C0119b c0119b = this.g;
        linkedHashSet.add(c0119b);
        if (textInputLayout.f16403o != null) {
            c0119b.a(textInputLayout);
        }
        textInputLayout.f16406p0.add(this.f3229h);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        ofFloat.setInterpolator(AbstractC2127a.f24110d);
        ofFloat.setDuration(150L);
        ofFloat.addUpdateListener(new f(this, 1));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        LinearInterpolator linearInterpolator = AbstractC2127a.f24107a;
        ofFloat2.setInterpolator(linearInterpolator);
        ofFloat2.setDuration(100L);
        ofFloat2.addUpdateListener(new f(this, 0));
        AnimatorSet animatorSet = new AnimatorSet();
        this.f3230i = animatorSet;
        animatorSet.playTogether(ofFloat, ofFloat2);
        this.f3230i.addListener(new e(this, i7));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat3.setInterpolator(linearInterpolator);
        ofFloat3.setDuration(100L);
        ofFloat3.addUpdateListener(new f(this, 0));
        this.f3231j = ofFloat3;
        ofFloat3.addListener(new e(this, i6));
    }

    @Override // T2.q
    public final void c(boolean z5) {
        if (this.f3255a.getSuffixText() == null) {
            return;
        }
        e(z5);
    }

    public final void e(boolean z5) {
        boolean z6;
        if (this.f3255a.g() == z5) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z5 && !this.f3230i.isRunning()) {
            this.f3231j.cancel();
            this.f3230i.start();
            if (z6) {
                this.f3230i.end();
                return;
            }
            return;
        }
        if (!z5) {
            this.f3230i.cancel();
            this.f3231j.start();
            if (z6) {
                this.f3231j.end();
            }
        }
    }
}
