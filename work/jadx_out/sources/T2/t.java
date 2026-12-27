package T2;

import O.S;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import m.P;
import t2.AbstractC2127a;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final Context f3265a;

    /* renamed from: b, reason: collision with root package name */
    public final TextInputLayout f3266b;

    /* renamed from: c, reason: collision with root package name */
    public LinearLayout f3267c;

    /* renamed from: d, reason: collision with root package name */
    public int f3268d;
    public FrameLayout e;

    /* renamed from: f, reason: collision with root package name */
    public AnimatorSet f3269f;
    public final float g;

    /* renamed from: h, reason: collision with root package name */
    public int f3270h;

    /* renamed from: i, reason: collision with root package name */
    public int f3271i;

    /* renamed from: j, reason: collision with root package name */
    public CharSequence f3272j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f3273k;

    /* renamed from: l, reason: collision with root package name */
    public P f3274l;

    /* renamed from: m, reason: collision with root package name */
    public CharSequence f3275m;

    /* renamed from: n, reason: collision with root package name */
    public int f3276n;

    /* renamed from: o, reason: collision with root package name */
    public ColorStateList f3277o;

    /* renamed from: p, reason: collision with root package name */
    public CharSequence f3278p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f3279q;

    /* renamed from: r, reason: collision with root package name */
    public P f3280r;

    /* renamed from: s, reason: collision with root package name */
    public int f3281s;

    /* renamed from: t, reason: collision with root package name */
    public ColorStateList f3282t;

    /* renamed from: u, reason: collision with root package name */
    public Typeface f3283u;

    public t(TextInputLayout textInputLayout) {
        this.f3265a = textInputLayout.getContext();
        this.f3266b = textInputLayout;
        this.g = r0.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
    }

    public final void a(P p5, int i6) {
        if (this.f3267c == null && this.e == null) {
            Context context = this.f3265a;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f3267c = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f3267c;
            TextInputLayout textInputLayout = this.f3266b;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.e = new FrameLayout(context);
            this.f3267c.addView(this.e, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i6 != 0 && i6 != 1) {
            this.f3267c.addView(p5, new LinearLayout.LayoutParams(-2, -2));
        } else {
            this.e.setVisibility(0);
            this.e.addView(p5);
        }
        this.f3267c.setVisibility(0);
        this.f3268d++;
    }

    public final void b() {
        if (this.f3267c != null) {
            TextInputLayout textInputLayout = this.f3266b;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f3265a;
                boolean B5 = e5.b.B(context);
                LinearLayout linearLayout = this.f3267c;
                WeakHashMap weakHashMap = S.f2213a;
                int paddingStart = editText.getPaddingStart();
                if (B5) {
                    paddingStart = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
                if (B5) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
                }
                int paddingEnd = editText.getPaddingEnd();
                if (B5) {
                    paddingEnd = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                linearLayout.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, 0);
            }
        }
    }

    public final void c() {
        AnimatorSet animatorSet = this.f3269f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void d(ArrayList arrayList, boolean z5, P p5, int i6, int i7, int i8) {
        float f6;
        if (p5 != null && z5) {
            if (i6 == i8 || i6 == i7) {
                if (i8 == i6) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(p5, (Property<P, Float>) View.ALPHA, f6);
                ofFloat.setDuration(167L);
                ofFloat.setInterpolator(AbstractC2127a.f24107a);
                arrayList.add(ofFloat);
                if (i8 == i6) {
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(p5, (Property<P, Float>) View.TRANSLATION_Y, -this.g, 0.0f);
                    ofFloat2.setDuration(217L);
                    ofFloat2.setInterpolator(AbstractC2127a.f24110d);
                    arrayList.add(ofFloat2);
                }
            }
        }
    }

    public final boolean e() {
        if (this.f3271i == 1 && this.f3274l != null && !TextUtils.isEmpty(this.f3272j)) {
            return true;
        }
        return false;
    }

    public final TextView f(int i6) {
        if (i6 != 1) {
            if (i6 != 2) {
                return null;
            }
            return this.f3280r;
        }
        return this.f3274l;
    }

    public final void g() {
        this.f3272j = null;
        c();
        if (this.f3270h == 1) {
            if (this.f3279q && !TextUtils.isEmpty(this.f3278p)) {
                this.f3271i = 2;
            } else {
                this.f3271i = 0;
            }
        }
        j(this.f3270h, this.f3271i, i(this.f3274l, ""));
    }

    public final void h(P p5, int i6) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f3267c;
        if (linearLayout != null) {
            if ((i6 == 0 || i6 == 1) && (frameLayout = this.e) != null) {
                frameLayout.removeView(p5);
            } else {
                linearLayout.removeView(p5);
            }
            int i7 = this.f3268d - 1;
            this.f3268d = i7;
            LinearLayout linearLayout2 = this.f3267c;
            if (i7 == 0) {
                linearLayout2.setVisibility(8);
            }
        }
    }

    public final boolean i(P p5, CharSequence charSequence) {
        WeakHashMap weakHashMap = S.f2213a;
        TextInputLayout textInputLayout = this.f3266b;
        if (textInputLayout.isLaidOut() && textInputLayout.isEnabled()) {
            if (this.f3271i != this.f3270h || p5 == null || !TextUtils.equals(p5.getText(), charSequence)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void j(int i6, int i7, boolean z5) {
        TextView f6;
        TextView f7;
        if (i6 == i7) {
            return;
        }
        if (z5) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f3269f = animatorSet;
            ArrayList arrayList = new ArrayList();
            d(arrayList, this.f3279q, this.f3280r, 2, i6, i7);
            d(arrayList, this.f3273k, this.f3274l, 1, i6, i7);
            com.bumptech.glide.d.L(animatorSet, arrayList);
            animatorSet.addListener(new r(this, i7, f(i6), i6, f(i7)));
            animatorSet.start();
        } else if (i6 != i7) {
            if (i7 != 0 && (f7 = f(i7)) != null) {
                f7.setVisibility(0);
                f7.setAlpha(1.0f);
            }
            if (i6 != 0 && (f6 = f(i6)) != null) {
                f6.setVisibility(4);
                if (i6 == 1) {
                    f6.setText((CharSequence) null);
                }
            }
            this.f3270h = i7;
        }
        TextInputLayout textInputLayout = this.f3266b;
        textInputLayout.p();
        textInputLayout.t(z5, false);
        textInputLayout.y();
    }
}
