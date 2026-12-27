package com.google.android.material.internal;

import E0.e;
import I2.C0058b;
import O.S;
import U.b;
import android.R;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import androidx.appcompat.widget.AppCompatImageButton;

/* loaded from: classes.dex */
public class CheckableImageButton extends AppCompatImageButton implements Checkable {

    /* renamed from: q, reason: collision with root package name */
    public static final int[] f16263q = {R.attr.state_checked};

    /* renamed from: n, reason: collision with root package name */
    public boolean f16264n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f16265o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f16266p;

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.google.android.renderscript.R.attr.imageButtonStyle);
        this.f16265o = true;
        this.f16266p = true;
        S.p(this, new e(1, this));
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f16264n;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i6) {
        if (this.f16264n) {
            return View.mergeDrawableStates(super.onCreateDrawableState(i6 + 1), f16263q);
        }
        return super.onCreateDrawableState(i6);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0058b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0058b c0058b = (C0058b) parcelable;
        super.onRestoreInstanceState(c0058b.f3533k);
        setChecked(c0058b.f1562m);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.os.Parcelable, U.b, I2.b] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? bVar = new b(super.onSaveInstanceState());
        bVar.f1562m = this.f16264n;
        return bVar;
    }

    public void setCheckable(boolean z5) {
        if (this.f16265o != z5) {
            this.f16265o = z5;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z5) {
        if (this.f16265o && this.f16264n != z5) {
            this.f16264n = z5;
            refreshDrawableState();
            sendAccessibilityEvent(2048);
        }
    }

    public void setPressable(boolean z5) {
        this.f16266p = z5;
    }

    @Override // android.view.View
    public void setPressed(boolean z5) {
        if (this.f16266p) {
            super.setPressed(z5);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f16264n);
    }
}
