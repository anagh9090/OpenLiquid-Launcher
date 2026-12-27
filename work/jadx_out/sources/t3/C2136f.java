package t3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.i;
import android.text.TextUtils;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.util.TextViewCustomFont;

/* renamed from: t3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2136f extends LinearLayout {

    /* renamed from: k, reason: collision with root package name */
    public final AppCompatImageView f24185k;

    /* renamed from: l, reason: collision with root package name */
    public final TextViewCustomFont f24186l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f24187m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f24188n;

    public C2136f(Context context, boolean z5, boolean z6) {
        super(context);
        this.f24187m = z6;
        this.f24188n = z5;
        setClickable(true);
        setFocusable(true);
        setOrientation(0);
        setGravity(16);
        setBackgroundResource(R.drawable.item_button_state);
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        this.f24185k = appCompatImageView;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.shortcut_info_icon_size);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.shortcut_info_item_margin);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
        layoutParams.setMargins(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        addView(appCompatImageView, layoutParams);
        TextViewCustomFont textViewCustomFont = new TextViewCustomFont(context);
        this.f24186l = textViewCustomFont;
        textViewCustomFont.setLines(1);
        textViewCustomFont.setGravity(8388627);
        textViewCustomFont.setEllipsize(TextUtils.TruncateAt.END);
        textViewCustomFont.setTextColor(getResolvedContentColor());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams2.leftMargin = dimensionPixelSize;
        addView(textViewCustomFont, layoutParams2);
    }

    private int getResolvedContentColor() {
        if (this.f24187m) {
            return -65536;
        }
        boolean z5 = Launcher.isUseLiquidGlass;
        if (!this.f24188n && !z5) {
            return -16777216;
        }
        return -1;
    }

    public final void a(boolean z5) {
        this.f24188n = z5;
        this.f24187m = false;
        setAlpha(1.0f);
        setTranslationY(0.0f);
        this.f24186l.setTextColor(getResolvedContentColor());
        AppCompatImageView appCompatImageView = this.f24185k;
        i.H(appCompatImageView, null);
        appCompatImageView.setImageDrawable(null);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return isPressed();
    }

    public void setDarkMode(boolean z5) {
        this.f24188n = z5;
        int resolvedContentColor = getResolvedContentColor();
        this.f24186l.setTextColor(resolvedContentColor);
        i.H(this.f24185k, ColorStateList.valueOf(resolvedContentColor));
    }

    public void setIcon(int i6) {
        AppCompatImageView appCompatImageView = this.f24185k;
        appCompatImageView.setImageResource(i6);
        i.H(appCompatImageView, ColorStateList.valueOf(getResolvedContentColor()));
    }

    public void setText(int i6) {
        this.f24186l.setText(i6);
    }

    public void setText(CharSequence charSequence) {
        this.f24186l.setText(charSequence);
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            this.f24185k.setImageDrawable(drawable);
        }
    }
}
