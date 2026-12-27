package T2;

import I2.C;
import O.S;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.renderscript.R;
import java.util.WeakHashMap;
import m.P;

/* loaded from: classes.dex */
public final class y extends LinearLayout {

    /* renamed from: k, reason: collision with root package name */
    public final TextInputLayout f3292k;

    /* renamed from: l, reason: collision with root package name */
    public final P f3293l;

    /* renamed from: m, reason: collision with root package name */
    public CharSequence f3294m;

    /* renamed from: n, reason: collision with root package name */
    public final CheckableImageButton f3295n;

    /* renamed from: o, reason: collision with root package name */
    public ColorStateList f3296o;

    /* renamed from: p, reason: collision with root package name */
    public PorterDuff.Mode f3297p;

    /* renamed from: q, reason: collision with root package name */
    public View.OnLongClickListener f3298q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f3299r;

    public y(TextInputLayout textInputLayout, g2.e eVar) {
        super(textInputLayout.getContext());
        CharSequence text;
        this.f3292k = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.f3295n = checkableImageButton;
        P p5 = new P(getContext(), null);
        this.f3293l = p5;
        if (e5.b.B(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginEnd(0);
        }
        View.OnLongClickListener onLongClickListener = this.f3298q;
        checkableImageButton.setOnClickListener(null);
        e5.b.M(checkableImageButton, onLongClickListener);
        this.f3298q = null;
        checkableImageButton.setOnLongClickListener(null);
        e5.b.M(checkableImageButton, null);
        TypedArray typedArray = (TypedArray) eVar.f21498m;
        if (typedArray.hasValue(62)) {
            this.f3296o = e5.b.w(getContext(), eVar, 62);
        }
        if (typedArray.hasValue(63)) {
            this.f3297p = C.h(typedArray.getInt(63, -1), null);
        }
        if (typedArray.hasValue(61)) {
            a(eVar.t(61));
            if (typedArray.hasValue(60) && checkableImageButton.getContentDescription() != (text = typedArray.getText(60))) {
                checkableImageButton.setContentDescription(text);
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(59, true));
        }
        p5.setVisibility(8);
        p5.setId(R.id.textinput_prefix_text);
        p5.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        WeakHashMap weakHashMap = S.f2213a;
        p5.setAccessibilityLiveRegion(1);
        com.bumptech.glide.d.S(p5, typedArray.getResourceId(55, 0));
        if (typedArray.hasValue(56)) {
            p5.setTextColor(eVar.s(56));
        }
        CharSequence text2 = typedArray.getText(54);
        this.f3294m = TextUtils.isEmpty(text2) ? null : text2;
        p5.setText(text2);
        d();
        addView(checkableImageButton);
        addView(p5);
    }

    public final void a(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f3295n;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f3296o;
            PorterDuff.Mode mode = this.f3297p;
            TextInputLayout textInputLayout = this.f3292k;
            e5.b.d(textInputLayout, checkableImageButton, colorStateList, mode);
            b(true);
            e5.b.L(textInputLayout, checkableImageButton, this.f3296o);
            return;
        }
        b(false);
        View.OnLongClickListener onLongClickListener = this.f3298q;
        checkableImageButton.setOnClickListener(null);
        e5.b.M(checkableImageButton, onLongClickListener);
        this.f3298q = null;
        checkableImageButton.setOnLongClickListener(null);
        e5.b.M(checkableImageButton, null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription(null);
        }
    }

    public final void b(boolean z5) {
        boolean z6;
        CheckableImageButton checkableImageButton = this.f3295n;
        int i6 = 0;
        if (checkableImageButton.getVisibility() == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6 != z5) {
            if (!z5) {
                i6 = 8;
            }
            checkableImageButton.setVisibility(i6);
            c();
            d();
        }
    }

    public final void c() {
        int paddingStart;
        EditText editText = this.f3292k.f16403o;
        if (editText == null) {
            return;
        }
        if (this.f3295n.getVisibility() == 0) {
            paddingStart = 0;
        } else {
            WeakHashMap weakHashMap = S.f2213a;
            paddingStart = editText.getPaddingStart();
        }
        int compoundPaddingTop = editText.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = editText.getCompoundPaddingBottom();
        WeakHashMap weakHashMap2 = S.f2213a;
        this.f3293l.setPaddingRelative(paddingStart, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void d() {
        int i6;
        int i7 = 8;
        if (this.f3294m != null && !this.f3299r) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        if (this.f3295n.getVisibility() == 0 || i6 == 0) {
            i7 = 0;
        }
        setVisibility(i7);
        this.f3293l.setVisibility(i6);
        this.f3292k.o();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        c();
    }
}
